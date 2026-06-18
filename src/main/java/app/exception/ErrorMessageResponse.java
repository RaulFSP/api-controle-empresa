package app.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;

public class ErrorMessageResponse {
  private String path, method, statusText, message;
  private int status;

  @JsonInclude(JsonInclude.Include.NON_NULL)
  private Map<String, String> errors;

  public ErrorMessageResponse(
    HttpServletRequest request,
    HttpStatus status,
    String message
  ) {
    this.path = request.getRequestURI();
    this.method = request.getMethod();
    this.status = status.value();
    this.statusText = status.getReasonPhrase();
    this.message = message;
  }

  public ErrorMessageResponse(
    HttpServletRequest request,
    HttpStatus status,
    String message,
    BindingResult result
  ) {
    this.path = request.getRequestURI();
    this.method = request.getMethod();
    this.status = status.value();
    this.statusText = status.getReasonPhrase();
    this.message = message;
    addErrors(result);
  }

  private void addErrors(BindingResult result) {
    for (var e : result.getFieldErrors()) {
      this.errors.put(e.getField(), e.getDefaultMessage());
    }
  }

  public String getPath() {
    return path;
  }

  public void setPath(String path) {
    this.path = path;
  }

  public String getMethod() {
    return method;
  }

  public void setMethod(String method) {
    this.method = method;
  }

  public String getStatusText() {
    return statusText;
  }

  public void setStatusText(String statusText) {
    this.statusText = statusText;
  }

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public int getStatus() {
    return status;
  }

  public void setStatus(int status) {
    this.status = status;
  }

  public Map<String, String> getErrors() {
    return errors;
  }

  public void setErrors(Map<String, String> errors) {
    this.errors = errors;
  }
}
