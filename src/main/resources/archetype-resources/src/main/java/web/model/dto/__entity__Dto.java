package ${package}.web.model.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * ${entity} 数据传输对象。
 *
 * @author geek
 * @version 1.0.0
 */
@Data
public class ${entity}Dto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键。 */
    private Long id;

    /** 名称。 */
    private String name;

    // TODO 在此处添加业务字段

    /** 创建时间。 */
    private LocalDateTime createdAt;

    /** 更新时间。 */
    private LocalDateTime updatedAt;
}
