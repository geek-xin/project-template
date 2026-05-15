package ${package}.web.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import ${package}.web.model.vo.${entity}Vo;
import ${package}.web.model.vm.${entity}Vm;

/**
 * ${entity} 服务接口。
 *
 * @author geek
 * @version 1.0.0
 */
public interface ${entity}Service {

    /**
     * 新增${entity}。
     *
     * @param vm 入参
     * @return 创建后的视图对象
     */
    ${entity}Vo create(${entity}Vm vm);

    /**
     * 全量更新${entity}。
     *
     * @param id 主键
     * @param vm 入参
     * @return 更新后的视图对象
     */
    ${entity}Vo update(Long id, ${entity}Vm vm);

    /**
     * 逻辑删除${entity}。
     *
     * @param id 主键
     */
    void deleteById(Long id);

    /**
     * 根据主键查询${entity}。
     *
     * @param id 主键
     * @return 视图对象，不存在则抛 {@link ${package}.common.exception.BusinessException}
     */
    ${entity}Vo getById(Long id);

    /**
     * 分页查询${entity}列表。
     *
     * @param page    页码（从 1 开始）
     * @param size    每页记录数
     * @param keyword 搜索关键词（可选）
     * @return 分页结果
     */
    IPage<${entity}Vo> page(int page, int size, String keyword);
}
