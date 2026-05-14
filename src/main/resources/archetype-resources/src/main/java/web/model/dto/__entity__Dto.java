package ${package}.web.model.dto;

import lombok.Data;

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

    private Long id;
    // TODO 在此处添加业务字段
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
