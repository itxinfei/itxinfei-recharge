# 运行镜像与 pom 对齐：JDK 25（java.version=25 / maven.compiler.release=25）
FROM eclipse-temurin:25-jre-jammy
ENV VERSION 1.0-SNAPSHOT \
    TZ=Asia/Shanghai
RUN apt-get update -qq \
    && apt-get install -y -qq --no-install-recommends procps curl tzdata \
    && ln -snf /usr/share/zoneinfo/$TZ /etc/localtime \
    && echo $TZ > /etc/timezone \
    && rm -rf /var/lib/apt/lists/*
WORKDIR /app
ADD itxinfei-recharge-server-${VERSION}.jar app.jar
RUN touch /app/app.jar
EXPOSE 56085
ENV JAVA_OPTS=""
ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar /app/app.jar"]
