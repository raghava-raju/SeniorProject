package org.jspiders.ToDoApp.utils;


import org.jspiders.ToDoApp.data.dto.CommonResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseUtil {

    public static ResponseEntity<CommonResponse> getOkResponse(String message,Object data){

        CommonResponse commonResponse=new CommonResponse();

        commonResponse.setHttpStatus(HttpStatus.OK);
        commonResponse.setMessage(message);
        commonResponse.setStatusCode(HttpStatus.OK.value());
        commonResponse.setSuccess(true);
        commonResponse.setData(data);

        return ResponseEntity.ok(commonResponse);

    }

    public static ResponseEntity<CommonResponse> getErrorResponse(String message,Object data){
        CommonResponse commonResponse = new CommonResponse();
        commonResponse.setHttpStatus(HttpStatus.NOT_FOUND);
        commonResponse.setSuccess(false);
        commonResponse.setStatusCode(HttpStatus.NOT_FOUND.value());

        commonResponse.setMessage(message);
        commonResponse.setData(data);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(commonResponse);

    }
}
