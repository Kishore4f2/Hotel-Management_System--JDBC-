# Use an official Tomcat runtime as a parent image
FROM tomcat:9.0-jdk8-openjdk

# Remove default webapps to keep it clean
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy the WAR file to the webapps directory
# Note: We rename it to ROOT.war so it's available at the root URL (optional, or keep HotelSystem.war)
COPY target/HotelSystem.war /usr/local/tomcat/webapps/ROOT.war

# Expose port 8080
EXPOSE 8080

# Start Tomcat
CMD ["catalina.sh", "run"]
