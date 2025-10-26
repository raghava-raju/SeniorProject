package org.jspiders.ToDoApp.errors;

import org.jspiders.ToDoApp.data.dto.CommonResponse;
import org.jspiders.ToDoApp.utils.ResponseUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.NoSuchElementException;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<CommonResponse> noSuchElementExceptionHandler
            (Exception ex)
    {
        return ResponseUtil.getErrorResponse("Something Went Wrong"+ex.getMessage(),null);
    }

    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<CommonResponse> userNotFoundHandler(UserNotFound userNotFound){
        return ResponseUtil.getErrorResponse("user not found ",null);
    }
}
