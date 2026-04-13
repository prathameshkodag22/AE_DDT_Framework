package com.utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {
    Properties prop;

    String path = "C:\\Users\\prath\\IdeaProjects\\Automation Exercise\\configurations\\config.properties";
    //Constructor
    public ReadConfig() {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream(path);
            prop.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getBaseUrl() {
        String value =  prop.getProperty("baseUrl");
        if(value != null){
            return value;
        }else {
            throw new RuntimeException("url not specified in config.properties");
        }
    }
    public String getBrowser() {
        String value =  prop.getProperty("browser");
        if(value != null){
            return value;
        }else {
            throw new RuntimeException("browser not specified in config.properties");
        }
    }
    public String getUser() {
        String user =  prop.getProperty("email");
        if(user != null){
            return user;
        }else {
            throw new RuntimeException("email not specified in config.properties");
        }
    }
    public String getPassword() {
        String pass =  prop.getProperty("password");
        if(pass != null){
            return pass;
        }else {
            throw new RuntimeException("password not specified in config.properties");
        }
    }

}
