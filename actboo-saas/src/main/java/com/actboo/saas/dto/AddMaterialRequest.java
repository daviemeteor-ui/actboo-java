package com.actboo.saas.dto;
import jakarta.validation.constraints.*;
import java.util.List;
public class AddMaterialRequest {
    @NotBlank(message="素材名称不能为空") private String name;
    private Integer type = 0; private String url; private String thumbUrl; private List<String> tags;
    public String getName(){return name;} public void setName(String v){name=v;}
    public Integer getType(){return type;} public void setType(Integer v){type=v;}
    public String getUrl(){return url;} public void setUrl(String v){url=v;}
    public String getThumbUrl(){return thumbUrl;} public void setThumbUrl(String v){thumbUrl=v;}
    public List<String> getTags(){return tags;} public void setTags(List<String> v){tags=v;}
}
