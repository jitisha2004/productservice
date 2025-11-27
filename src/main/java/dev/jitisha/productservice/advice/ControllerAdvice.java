package dev.jitisha.productservice.advice;

import dev.jitisha.productservice.dtos.ErrorDTO;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
@org.springframework.web.bind.annotation.ControllerAdvice
public class ControllerAdvice {
    public ResponseEntity<ErrorDTO> NullPointerException(){
        ErrorDTO errorDTO=new ErrorDTO();
        errorDTO.setMessage("Error occured");
        ResponseEntity<ErrorDTO> responseEntity=new ResponseEntity<>(errorDTO, HttpStatusCode.valueOf(404));
        return responseEntity;
    }
}
