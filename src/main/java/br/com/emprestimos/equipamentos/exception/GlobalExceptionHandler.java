package br.com.emprestimos.equipamentos.exception;

import br.com.emprestimos.equipamentos.web.ApiDtos.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private ResponseEntity<ErrorResponse> response(HttpStatus status,String message,HttpServletRequest req){return ResponseEntity.status(status).body(new ErrorResponse(Instant.now(),status.value(),status.getReasonPhrase(),message,req.getRequestURI()));}
    @ExceptionHandler(ApiExceptions.NotFound.class) ResponseEntity<ErrorResponse> notFound(ApiExceptions.NotFound e,HttpServletRequest r){return response(HttpStatus.NOT_FOUND,e.getMessage(),r);}
    @ExceptionHandler(ApiExceptions.Conflict.class) ResponseEntity<ErrorResponse> conflict(ApiExceptions.Conflict e,HttpServletRequest r){return response(HttpStatus.CONFLICT,e.getMessage(),r);}
    @ExceptionHandler(ApiExceptions.Forbidden.class) ResponseEntity<ErrorResponse> forbidden(ApiExceptions.Forbidden e,HttpServletRequest r){return response(HttpStatus.FORBIDDEN,e.getMessage(),r);}
    @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<ErrorResponse> invalid(MethodArgumentNotValidException e,HttpServletRequest r){
        String message=e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).collect(Collectors.joining("; ")); return response(HttpStatus.BAD_REQUEST,message,r);
    }
    @ExceptionHandler(IllegalArgumentException.class) ResponseEntity<ErrorResponse> badRequest(IllegalArgumentException e,HttpServletRequest r){return response(HttpStatus.BAD_REQUEST,e.getMessage(),r);}
}
