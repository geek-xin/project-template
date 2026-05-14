package ${package}.web.model.vm;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * ${entity} 入参视图模型。
 *
 * @author geek
 * @version 1.0.0
 */
@Data
@Schema(description = "${entity}新增/编辑入参")
public class ${entity}Vm implements Serializable {

    // --- 业务字段 ---
    // TODO 根据实际业务添加字段及校验注解
}
