FROM openjdk:17-jdk-slim
WORKDIR /app
COPY Fibonacci.java .
RUN javac Fibonacci.java
CMD ["java", "Fibonacci"]

