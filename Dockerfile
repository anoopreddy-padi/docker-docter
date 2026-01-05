FROM amazoncorretto:17-alpine-jdk
LABEL maintainer="anoop anoopreddy.padi@gmail.com"
COPY target/doctor-0.0.1-SNAPSHOT.jar doctor-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java","-jar","/doctor-0.0.1-SNAPSHOT.jar"]