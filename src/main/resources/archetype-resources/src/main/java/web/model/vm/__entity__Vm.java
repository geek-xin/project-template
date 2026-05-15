package ${package}.web.model.vm;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * ${entity} 入参视图模型。
 *
 * @author geek
 * @version 1.0.0
 */
@Data
@Schema(description = "${entity}新增/编辑入参")
public class ${entity}Vm implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 名称。 */
    @NotBlank(message = "名称不能为空")
    @Schema(description = "名称", example = "示例名称")
    private String name;

    /** 业务时间。 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "业务时间")
    private LocalDateTime bizTime;
}
