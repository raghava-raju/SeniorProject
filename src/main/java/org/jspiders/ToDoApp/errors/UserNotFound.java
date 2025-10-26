package org.jspiders.ToDoApp.errors;


public class UserNotFound extends Exception {
    UserNotFound(String s){
        super(s);
    }
}
