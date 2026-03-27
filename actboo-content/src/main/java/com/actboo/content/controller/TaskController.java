package com.actboo.content.controller;

import com.actboo.common.exception.BusinessException;
import com.actboo.common.result.PageResult;
import com.actboo.common.result.R;
import com.actboo.common.utils.UserContext;
import com.actboo.content.entity.*;
import com.actboo.content.mapper.*;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Tag(name = "任务接口")
@RestController
@RequestMapping("/api/task")
public class TaskController {
    public TaskController(ContentTaskMapper taskMapper, UserTaskOrderMapper orderMapper) {
        this.taskMapper = taskMapper;
        this.orderMapper = orderMapper;
    }


    private final ContentTaskMapper taskMapper;
    private final UserTaskOrderMapper orderMapper;

    @Operation(summary = "任务列表")
    @GetMapping("/list")
    public R<PageResult<Map<String, Object>>> list(
            @RequestParam(required = false) Integer status,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "20") Integer pageSize) {
        Long uid = UserContext.getUserId();
        LambdaQueryWrapper<ContentTask> w = new LambdaQueryWrapper<ContentTask>()
            .eq(ContentTask::getDeleted, 0)
            .eq(status != null, ContentTask::getStatus, status)
            .orderByDesc(ContentTask::getCreatedAt);
        Page<ContentTask> page = taskMapper.selectPage(new Page<>(pageNum, pageSize), w);
        List<Map<String, Object>> list = page.getRecords().stream().map(t -> {
            Map<String, Object> m = new java.util.LinkedHashMap<>();
            m.put("id", t.getId()); m.put("title", t.getTitle());
            m.put("description", t.getDescription()); m.put("advertiser", t.getAdvertiser());
            m.put("reward", t.getReward()); m.put("quota", t.getQuota());
            m.put("acceptedCount", t.getAcceptedCount()); m.put("requiredLevel", t.getRequiredLevel());
            m.put("status", t.getStatus()); m.put("deadline", t.getDeadline());
            UserTaskOrder order = orderMapper.selectOne(new LambdaQueryWrapper<UserTaskOrder>()
                .eq(UserTaskOrder::getUserId, uid).eq(UserTaskOrder::getTaskId, t.getId())
                .eq(UserTaskOrder::getDeleted, 0));
            m.put("myOrder", order);
            return m;
        }).collect(Collectors.toList());
        return R.ok(PageResult.of(page.getTotal(), pageNum, pageSize, list));
    }

    @Operation(summary = "发布任务（OMS）")
    @PostMapping("/publish")
    public R<Long> publish(@RequestBody Map<String, Object> body) {
        ContentTask t = new ContentTask();
        t.setTitle((String) body.get("title"));
        t.setDescription((String) body.get("description"));
        t.setAdvertiser((String) body.get("advertiser"));
        t.setReward(new java.math.BigDecimal(body.getOrDefault("reward","0").toString()));
        t.setRequiredLevel(Integer.parseInt(body.getOrDefault("requiredLevel","1").toString()));
        t.setQuota(Integer.parseInt(body.getOrDefault("quota","0").toString()));
        t.setAcceptedCount(0); t.setStatus(1);
        t.setPublishedAt(LocalDateTime.now()); t.setDeleted(0);
        taskMapper.insert(t);
        return R.ok("发布成功", t.getId());
    }

    @Operation(summary = "接单")
    @PostMapping("/{tid}/accept")
    public R<Void> accept(@PathVariable Long tid) {
        Long uid = UserContext.getUserId();
        ContentTask task = taskMapper.selectById(tid);
        if (task == null || task.getDeleted() == 1) throw new BusinessException("任务不存在");
        if (task.getStatus() != 1) throw new BusinessException("任务未开放接单");
        if (task.getQuota() > 0 && task.getAcceptedCount() >= task.getQuota()) throw new BusinessException("名额已满");
        UserTaskOrder exists = orderMapper.selectOne(new LambdaQueryWrapper<UserTaskOrder>()
            .eq(UserTaskOrder::getUserId, uid).eq(UserTaskOrder::getTaskId, tid).eq(UserTaskOrder::getDeleted, 0));
        if (exists != null) throw new BusinessException("已接过此任务");
        UserTaskOrder order = new UserTaskOrder();
        order.setUserId(uid); order.setTaskId(tid); order.setStatus(0);
        order.setReward(task.getReward()); order.setDeleted(0);
        orderMapper.insert(order);
        task.setAcceptedCount(task.getAcceptedCount() + 1);
        taskMapper.updateById(task);
        return R.ok("接单成功", null);
    }

    @Operation(summary = "提交完成")
    @PostMapping("/{tid}/submit")
    public R<Void> submit(@PathVariable Long tid, @RequestBody(required = false) Map<String, String> body) {
        Long uid = UserContext.getUserId();
        UserTaskOrder order = orderMapper.selectOne(new LambdaQueryWrapper<UserTaskOrder>()
            .eq(UserTaskOrder::getUserId, uid).eq(UserTaskOrder::getTaskId, tid).eq(UserTaskOrder::getDeleted, 0));
        if (order == null) throw new BusinessException("请先接单");
        if (order.getStatus() == 1) throw new BusinessException("已提交完成");
        order.setStatus(1); order.setFinishedAt(LocalDateTime.now());
        if (body != null) order.setProof(body.get("proof"));
        orderMapper.updateById(order);
        return R.ok("提交成功，酬劳已到账", null);
    }

    @Operation(summary = "我的任务")
    @GetMapping("/my")
    public R<List<Map<String, Object>>> myTasks(@RequestParam(required = false) Integer status) {
        Long uid = UserContext.getUserId();
        LambdaQueryWrapper<UserTaskOrder> w = new LambdaQueryWrapper<UserTaskOrder>()
            .eq(UserTaskOrder::getUserId, uid).eq(UserTaskOrder::getDeleted, 0)
            .eq(status != null, UserTaskOrder::getStatus, status)
            .orderByDesc(UserTaskOrder::getAcceptedAt);
        List<UserTaskOrder> orders = orderMapper.selectList(w);
        return R.ok(orders.stream().map(o -> {
            Map<String, Object> m = new java.util.LinkedHashMap<>();
            m.put("id", o.getId()); m.put("taskId", o.getTaskId());
            m.put("status", o.getStatus()); m.put("reward", o.getReward());
            m.put("acceptedAt", o.getAcceptedAt()); m.put("finishedAt", o.getFinishedAt());
            ContentTask t = taskMapper.selectById(o.getTaskId());
            if (t != null) { m.put("title", t.getTitle()); m.put("advertiser", t.getAdvertiser()); }
            return m;
        }).collect(Collectors.toList()));
    }
}
