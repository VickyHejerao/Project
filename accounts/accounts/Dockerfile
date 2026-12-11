#Starts with a base iamge containing the Java Runtime Environment (JRE)
FROM eclipse-temurin:25-jre
#Information about the maintainer of the image
LABEL maintainer="Vicky Hejerao"
#Add the application's jar to the container
COPY target/accounts-0.0.1-SNAPSHOT.jar accounts-0.0.1-SNAPSHOT.jar
#Execute the application
ENTRYPOINT ["java", "-jar", "accounts-0.0.1-SNAPSHOT.jar"]