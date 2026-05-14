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

    ${entity}Vo create(${entity}Vm vm);
    ${entity}Vo update(Long id, ${entity}Vm vm);
    void deleteById(Long id);
    ${entity}Vo getById(Long id);
    IPage<${entity}Vo> page(int page, int size, String keyword);
}
