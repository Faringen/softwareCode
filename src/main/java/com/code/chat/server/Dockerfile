FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY ChatServer.java .
RUN javac ChatServer.java
EXPOSE 5000
CMD ["java", "ChatServer"]
