package ${package}.web.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * ${entity} 视图对象。
 *
 * @author geek
 * @version 1.0.0
 */
@Data
@Schema(description = "${entity}返回对象")
public class ${entity}Vo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键。 */
    @Schema(description = "ID")
    private Long id;

    /** 名称。 */
    @Schema(description = "名称")
    private String name;

    // TODO 在此处添加业务字段

    /** 创建时间。 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    /** 更新时间。 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;
}
