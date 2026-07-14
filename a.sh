#!/bin/bash
SERVER="kumosaki@124.221.89.152"
JAR_LOCAL="iot-platform/target/iot-platform-0.0.1-SNAPSHOT.jar"
JAR_REMOTE="/opt/iot-platform/iot-platform.jar"
FRONTEND_LOCAL="front/dist"
FRONTEND_REMOTE="/var/www/iot/dist"

echo "=== 开始部署 ==="

scp $JAR_LOCAL $SERVER:$JAR_REMOTE
scp -r $FRONTEND_LOCAL/* $SERVER:$FRONTEND_REMOTE
ssh $SERVER "sudo systemctl restart iot-platform && sleep 3 && sudo systemctl status iot-platform --no-pager"
echo "=== 部署完成 ==="
