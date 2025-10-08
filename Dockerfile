FROM openjdk:17
EXPOSE 8080
ADD app/build/libs/food-delivery-microservicss.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]

