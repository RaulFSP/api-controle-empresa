package app.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(PessoaNaoEncontradaException.class)
  public ResponseEntity<ErrorMessageResponse> handlePessoaNaoEncontradaException(
    PessoaNaoEncontradaException e,
    HttpServletRequest request
  ) {
    HttpStatus status = HttpStatus.BAD_REQUEST;
    MediaType type = MediaType.APPLICATION_JSON;
    return ResponseEntity
      .status(status)
      .contentType(type)
      .body(new ErrorMessageResponse(request, status, e.getMessage()));
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorMessageResponse> handleMethodArgumentNotValidException(
    MethodArgumentNotValidException e,
    HttpServletRequest request
  ) {
    HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY;
    MediaType type = MediaType.APPLICATION_JSON;
    return ResponseEntity
      .status(status)
      .contentType(type)
      .body(new ErrorMessageResponse(request, status, e.getMessage()));
  }
}
