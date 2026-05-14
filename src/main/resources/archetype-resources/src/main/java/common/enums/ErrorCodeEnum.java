package ${package}.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 统一错误码枚举，替代魔法值，覆盖常见业务错误场景。
 *
 * @author geek
 * @version 1.0.0
 */
@Getter
@AllArgsConstructor
public enum ErrorCodeEnum {

    /** 操作成功。 */
    SUCCESS(200, "操作成功"),

    /** 参数校验失败。 */
    PARAM_ERROR(40001, "参数校验失败"),

    /** 未认证。 */
    UNAUTHORIZED(40101, "未认证，请先登录"),

    /** 无权限。 */
    FORBIDDEN(40301, "无权限访问该资源"),

    /** 资源不存在。 */
    NOT_FOUND(40401, "请求的资源不存在"),

    /** 服务器内部错误。 */
    INTERNAL_ERROR(50001, "服务器内部错误");

    /** 错误码。 */
    private final int code;

    /** 错误描述。 */
    private final String message;
}
