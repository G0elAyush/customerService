# customerService
1. Start with creating the profile for dev
       add the property to the application .properties
        spring.profiles.active=${SPRING_PROFILES_ACTIVE:dev}
        create a new properties file application-dev.propeties
2. Configure Banner
        Create a banner.txt file in the resource/files
        add the property in the parent application to use the custom banner
        spring.banner.location=files/banner.txt
3. Apache Log4j2 configuration 
        - add dependency management to exclude default log4j 

                             <dependencyManagement>
                                <dependencies>
                                    <dependency>
                                        <groupId>ch.qos.logback</groupId>
                                        <artifactId>logback-classic</artifactId>
                                        <version>1.5.18</version>
                                        <scope>test</scope>
                                    </dependency>
                                    <dependency>
                                        <groupId>org.apache.logging.log4j</groupId>
                                        <artifactId>log4j-to-slf4j</artifactId>
                                        <version>2.24.3</version>
                                        <scope>test</scope>
                                    </dependency>
                                </dependencies>
                            </dependencyManagement>

        - Add log4j2 dependency with spring web

                            <!-- Add spring web -->
                                <dependency>
                                        <groupId>org.springframework.boot</groupId>
                                        <artifactId>spring-boot-starter-webmvc</artifactId>
                                </dependency>
                
                                <!-- Apache Log4j2 -->
                                <dependency>
                                        <groupId>org.springframework.boot</groupId>
                                        <artifactId>spring-boot-starter-log4j2</artifactId>
                                </dependency>

        - Add loG4J2 XML file in the resource custom directory and add specify the absolute path in property 
                logging.config=file:/Users/g0elayush/data/learningProjects/customerService/src/main/resources/files/log4j2-spring.xml
        - Add the Appenders and loggers in the xml file
        - Add the logs directory path in the property
                logging.file.path=log4j2
