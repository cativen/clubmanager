#!/bin/bash

# ========================================
# 社团管理系统 - 本地启动脚本
# ========================================

echo "========================================="
echo "  社团管理系统 - 启动脚本"
echo "========================================="

# 检查MySQL是否运行
echo ""
echo "[1/5] 检查MySQL服务..."
if ! command -v mysql &> /dev/null; then
    echo "❌ MySQL未安装，请先安装MySQL 8.0+"
    exit 1
fi

# 检查数据库是否存在
echo ""
echo "[2/5] 检查数据库..."
mysql -uroot -proot -e "CREATE DATABASE IF NOT EXISTS clubmanager_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;" 2>/dev/null
if [ $? -eq 0 ]; then
    echo "✅ 数据库检查完成"
else
    echo "❌ 数据库连接失败，请检查MySQL配置"
    exit 1
fi

# 导入数据库表结构
echo ""
echo "[3/5] 导入数据库表结构..."
mysql -uroot -proot clubmanager_db < sql/schema.sql 2>/dev/null
if [ $? -eq 0 ]; then
    echo "✅ 数据库表创建成功"
else
    echo "⚠️  数据库表可能已存在，跳过导入"
fi

# 启动后端服务
echo ""
echo "[4/5] 启动后端服务..."
cd clubmanager-web
mvn spring-boot:run -Dspring-boot.run.profiles=dev &
BACKEND_PID=$!
echo "✅ 后端服务启动中... (PID: $BACKEND_PID)"

# 等待后端启动
echo "等待后端服务启动（最多60秒）..."
for i in {1..60}; do
    if curl -s http://localhost:8080/api/test/health > /dev/null 2>&1; then
        echo "✅ 后端服务启动成功！"
        break
    fi
    if [ $i -eq 60 ]; then
        echo "❌ 后端服务启动超时"
        kill $BACKEND_PID
        exit 1
    fi
    sleep 1
done

# 启动前端服务
echo ""
echo "[5/5] 启动前端服务..."
cd ../clubmanager-frontend
npm run dev &
FRONTEND_PID=$!
echo "✅ 前端服务启动中... (PID: $FRONTEND_PID)"

echo ""
echo "========================================="
echo "  🎉 社团管理系统启动完成！"
echo "========================================="
echo ""
echo "📌 访问地址："
echo "   前端地址: http://localhost:5173"
echo "   后端地址: http://localhost:8080"
echo "   接口文档: http://localhost:8080/doc.html"
echo ""
echo "📌 默认账号："
echo "   管理员: admin / admin123"
echo "   学生: student / student123"
echo ""
echo "⚠️  按 Ctrl+C 停止服务"
echo "========================================="

# 等待用户中断
wait
