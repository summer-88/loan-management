FROM openjdk:21-jdk-slim
ARG PROFILE_ACTIVE
ENV TZ Africa/Nairobi
ENV WORK_DIR /usr/local/lipalater
COPY ./target/loan-management.jar ${WORK_DIR}/loan-management.jar
RUN ln -snf /usr/share/zoneinfo/${TZ}/etc/localtime && echo ${TZ} > /etc/timezone && mkdir -p /home/temp/
WORKDIR ${WORK_DIR}
VOLUME [ "/home/lipalater/logs/loan-management"]
EXPOSE 8080
#容器启动时候启动命令Dockerfile
ENTRYPOINT java -Dspring.profiles.active=${PROFILE_ACTIVE} -jar loan-management.jar --server.port=8080