package ${package}.common.result;

import com.fasterxml.jackson.annotation.JsonInclude;
import ${package}.common.enums.ErrorCodeEnum;
import lombok.Data;

import java.io.Serializable;

/**
 * 统一响应体，所有 REST 接口返回值必须包装为此类型。
 *
 * @param <T> 响应数据类型
 * @author geek
 * @version 1.0.0
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Result<T> implements Serializable {

    /** 操作是否成功。 */
    private boolean success;

    /** 业务状态码。 */
    private int code;

    /** 提示消息。 */
    private String message;

    /** 响应数据。 */
    private T data;

    /** 元数据（分页信息等）。 */
    private Object meta;

    /** 错误详情。 */
    private Object error;

    /** 服务器时间戳。 */
    private long timestamp;

    private Result() {
        this.timestamp = System.currentTimeMillis();
    }

    /**
     * 操作成功，返回数据。
     *
     * @param data 响应数据
     * @param <T>  数据类型
     * @return 成功响应
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.success = true;
        result.code = ErrorCodeEnum.SUCCESS.getCode();
        result.message = ErrorCodeEnum.SUCCESS.getMessage();
        result.data = data;
        return result;
    }

    /**
     * 操作成功，无返回数据。
     *
     * @param <T> 数据类型
     * @return 成功响应
     */
    public static <T> Result<T> success() {
        return success(null);
    }

    /**
     * 操作失败，使用错误码枚举。
     *
     * @param errorCode 错误码枚举
     * @param <T>       数据类型
     * @return 失败响应
     */
    public static <T> Result<T> fail(ErrorCodeEnum errorCode) {
        Result<T> result = new Result<>();
        result.success = false;
        result.code = errorCode.getCode();
        result.message = errorCode.getMessage();
        return result;
    }

    /**
     * 操作失败，使用自定义错误码和消息。
     *
     * @param code    错误码
     * @param message 错误消息
     * @param <T>     数据类型
     * @return 失败响应
     */
    public static <T> Result<T> fail(int code, String message) {
        Result<T> result = new Result<>();
        result.success = false;
        result.code = code;
        result.message = message;
        return result;
    }
}
