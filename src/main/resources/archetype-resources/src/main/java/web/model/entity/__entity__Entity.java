package ${package}.web.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * ${entity} 数据库实体。
 *
 * @author geek
 * @version 1.0.0
 */
@Data
@TableName("${tableName}")
public class ${entity}Entity implements Serializable {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    // --- 业务字段 ---
    // TODO 在此处添加业务字段

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @TableLogic
    private Integer isDeleted;
}
