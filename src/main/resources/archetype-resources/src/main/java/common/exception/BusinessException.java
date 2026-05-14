package ${package}.common.exception;

import ${package}.common.enums.ErrorCodeEnum;
import lombok.Getter;

import java.io.Serializable;

/**
 * 业务异常，统一由 {@link GlobalExceptionHandler} 捕获处理。
 * Service 层遇到业务错误须抛出此异常，禁止静默吞异常。
 *
 * @author geek
 * @version 1.0.0
 */
@Getter
public class BusinessException extends RuntimeException implements Serializable {

    /** 错误码。 */
    private final int code;

    /** 错误消息。 */
    private final String message;

    /**
     * 使用错误码枚举构造业务异常。
     *
     * @param errorCode 错误码枚举
     */
    public BusinessException(ErrorCodeEnum errorCode) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
        this.message = errorCode.getMessage();
    }

    /**
     * 使用错误码枚举和自定义详情构造业务异常。
     *
     * @param errorCode 错误码枚举
     * @param detail    错误详情
     */
    public BusinessException(ErrorCodeEnum errorCode, String detail) {
        super(detail);
        this.code = errorCode.getCode();
        this.message = errorCode.getMessage();
    }
}
