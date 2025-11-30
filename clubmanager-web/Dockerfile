# 使用多阶段构建优化镜像大小

# 阶段1: 构建阶段
FROM maven:3.8.6-eclipse-temurin-17 AS builder

# 设置工作目录
WORKDIR /app

# 复制父POM和所有子模块POM
COPY pom.xml .
COPY clubmanager-common/pom.xml clubmanager-common/
COPY clubmanager-entity/pom.xml clubmanager-entity/
COPY clubmanager-mapper/pom.xml clubmanager-mapper/
COPY clubmanager-service/pom.xml clubmanager-service/
COPY clubmanager-web/pom.xml clubmanager-web/

# 下载依赖（利用Docker缓存）
RUN mvn dependency:go-offline -B

# 复制源代码
COPY clubmanager-common/src clubmanager-common/src
COPY clubmanager-entity/src clubmanager-entity/src
COPY clubmanager-mapper/src clubmanager-mapper/src
COPY clubmanager-service/src clubmanager-service/src
COPY clubmanager-web/src clubmanager-web/src

# 构建应用
RUN mvn clean package -DskipTests -pl clubmanager-web -am

# 阶段2: 运行阶段
FROM eclipse-temurin:17-jre-alpine

# 设置工作目录
WORKDIR /app

# 安装字体支持（可选）
RUN apk add --no-cache fontconfig ttf-dejavu

# 从构建阶段复制JAR文件
COPY --from=builder /app/clubmanager-web/target/*.jar app.jar

# 设置时区
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

# 暴露端口
EXPOSE 8080

# 设置JVM参数
ENV JAVA_OPTS="-Xms512m -Xmx1024m -XX:+UseG1GC"

# 启动应用
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -Djava.security.egd=file:/dev/./urandom -jar app.jar"]
