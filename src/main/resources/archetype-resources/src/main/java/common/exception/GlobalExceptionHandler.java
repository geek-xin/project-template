package ${package}.common.exception;

import ${package}.common.enums.ErrorCodeEnum;
import ${package}.common.result.Result;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 全局异常处理器，统一拦截并转换异常为 {@link Result} 响应。
 *
 * @author geek
 * @version 1.0.0
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理业务异常，根据错误码前缀自动设置 HTTP 状态码。
     *
     * @param e        业务异常
     * @param response HTTP 响应
     * @return 统一错误响应
     */
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusinessException(BusinessException e, HttpServletResponse response) {
        log.warn("业务异常: code={}, message={}", e.getCode(), e.getMessage());
        response.setStatus(e.getCode() / 100);
        return Result.fail(e.getCode(), e.getMessage());
    }

    /**
     * 处理 JSR-303 参数校验异常（@Valid 触发）。
     *
     * @param e 参数校验异常
     * @return 参数校验错误响应
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handleValidationException(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(fieldError -> errors.put(fieldError.getField(), fieldError.getDefaultMessage()));
        log.warn("参数校验失败: {}", errors);
        Result<Void> result = Result.fail(ErrorCodeEnum.PARAM_ERROR);
        result.setError(Map.of("type", "VALIDATION_ERROR", "details", errors));
        return result;
    }

    /**
     * 处理约束违反异常（如 @RequestParam @Min 校验失败）。
     *
     * @param e 约束违反异常
     * @return 参数错误响应，含违反详情
     */
    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handleConstraintViolationException(ConstraintViolationException e) {
        Map<String, String> errors = e.getConstraintViolations().stream()
                .collect(Collectors.toMap(
                        v -> v.getPropertyPath().toString(),
                        ConstraintViolation::getMessage,
                        (a, b) -> a));
        log.warn("约束校验失败: {}", errors);
        Result<Void> result = Result.fail(ErrorCodeEnum.PARAM_ERROR);
        result.setError(Map.of("type", "CONSTRAINT_VIOLATION", "details", errors));
        return result;
    }

    /**
     * 处理其他未捕获异常（兜底）。
     *
     * @param e 未预期异常
     * @return 服务器内部错误响应
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<Void> handleException(Exception e) {
        log.error("未预期异常: ", e);
        return Result.fail(ErrorCodeEnum.INTERNAL_ERROR);
    }
}
