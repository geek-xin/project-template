package ${package}.common.exception;

import ${package}.common.enums.ErrorCodeEnum;
import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;

/**
 * 业务异常，统一由 {@link GlobalExceptionHandler} 捕获处理。
 * Service 层遇到业务错误须抛出此异常，禁止静默吞异常。
 *
 * @author geek
 * @version 1.0.0
 */
public class BusinessException extends RuntimeException implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 错误码。 */
    @Getter
    private final int code;

    /**
     * 使用错误码枚举构造业务异常。
     *
     * @param errorCode 错误码枚举
     */
    public BusinessException(ErrorCodeEnum errorCode) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
    }

    /**
     * 使用错误码枚举和自定义详情构造业务异常。
     * getMessage() 返回格式："{errorCode消息}: {detail}"。
     *
     * @param errorCode 错误码枚举
     * @param detail    自定义错误详情
     */
    public BusinessException(ErrorCodeEnum errorCode, String detail) {
        super(errorCode.getMessage() + ": " + detail);
        this.code = errorCode.getCode();
    }
}
