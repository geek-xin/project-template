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

    IPage<${entity}Entity> selectPage(Page<${entity}Entity> page, @Param("keyword") String keyword);
}
