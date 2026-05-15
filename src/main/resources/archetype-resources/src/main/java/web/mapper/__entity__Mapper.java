package ${package}.web.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import ${package}.web.model.entity.${entity}Entity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * ${entity} Mapper 接口。
 *
 * @author geek
 * @version 1.0.0
 */
@Mapper
public interface ${entity}Mapper extends BaseMapper<${entity}Entity> {

    /**
     * 分页查询 ${entity}，支持关键词模糊搜索。
     *
     * @param page    分页参数
     * @param keyword 搜索关键词（可选）
     * @return 分页结果
     */
    IPage<${entity}Entity> selectPage(Page<${entity}Entity> page, @Param("keyword") String keyword);
}
