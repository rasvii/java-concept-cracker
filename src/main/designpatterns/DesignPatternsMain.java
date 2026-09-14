package src.main.designpatterns;

import src.main.designpatterns.builder.User;

public class DesignPatternsMain {

    public static void main(String[] args) {
       User user = new User.UserBuilder().setUserId("12").setUserName("rajamb").setUserName("rasvi24@gmail.com").build();
    }
}
