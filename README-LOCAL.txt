ACTBOO Platform - Local Java Deploy
====================================

MySQL:  root / yuner0814
Port:   3306 (your existing MySQL)
Redis:  6379 (auto-start via Docker if not running)

FIXED PORTS (never change):
  Gateway:  8080
  Auth:     8081
  User:     8082
  SaaS:     8083
  Content:  8085
  Finance:  8086

QUICK START (3 steps):
  1. Make sure MySQL is running on port 3306
  2. Double-click: scripts\start-all.bat
  3. Open browser: http://localhost:8081/doc.html

DEFAULT ACCOUNTS:
  demo_optimizer  / 123456   (personal optimizer)
  demo_org        / 123456   (organization)
  superadmin      / Actboo@2026  (admin)

SCRIPTS:
  scripts\start-all.bat   <- ONE-CLICK START (use this)
  scripts\db_init.bat     <- init DB only
  scripts\check_status.bat <- check port status

TROUBLESHOOTING:
  Q: Build fails?
  A: Run scripts\fix_maven_mirror.bat first (aliyun mirror)

  Q: MySQL connect error?
  A: Make sure MySQL is started and password is yuner0814

  Q: Redis not available?
  A: Install Docker Desktop, it will auto-start Redis

AFTER BUILD - NEXT TIME:
  Just run scripts\start-all.bat again
  It skips rebuild if JARs already exist
