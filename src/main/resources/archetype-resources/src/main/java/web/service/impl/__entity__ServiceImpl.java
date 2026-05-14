package ${package}.web.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import ${package}.common.enums.ErrorCodeEnum;
import ${package}.common.exception.BusinessException;
import ${package}.web.mapper.${entity}Mapper;
import ${package}.web.model.entity.${entity}Entity;
import ${package}.web.model.vo.${entity}Vo;
import ${package}.web.model.vm.${entity}Vm;
import ${package}.web.service.${entity}Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ${entity} 服务实现。
 *
 * @author geek
 * @version 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ${entity}ServiceImpl implements ${entity}Service {

    private final ${entity}Mapper mapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ${entity}Vo create(${entity}Vm vm) {
        ${entity}Entity entity = new ${entity}Entity();
        BeanUtils.copyProperties(vm, entity);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        mapper.insert(entity);
        log.info("创建${entity}成功: id={}", entity.getId());
        return toVo(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ${entity}Vo update(Long id, ${entity}Vm vm) {
        ${entity}Entity entity = mapper.selectById(id);
        if (entity == null) {
            throw new BusinessException(ErrorCodeEnum.NOT_FOUND, "${entity}不存在: id=" + id);
        }
        BeanUtils.copyProperties(vm, entity, "id", "createdAt");
        entity.setUpdatedAt(LocalDateTime.now());
        mapper.updateById(entity);
        log.info("更新${entity}成功: id={}", id);
        return toVo(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteById(Long id) {
        ${entity}Entity entity = mapper.selectById(id);
        if (entity == null) {
            throw new BusinessException(ErrorCodeEnum.NOT_FOUND, "${entity}不存在: id=" + id);
        }
        mapper.deleteById(id);
        log.info("删除${entity}成功: id={}", id);
    }

    @Override
    public ${entity}Vo getById(Long id) {
        ${entity}Entity entity = mapper.selectById(id);
        if (entity == null) {
            throw new BusinessException(ErrorCodeEnum.NOT_FOUND, "${entity}不存在: id=" + id);
        }
        return toVo(entity);
    }

    @Override
    public IPage<${entity}Vo> page(int page, int size, String keyword) {
        Page<${entity}Entity> pageParam = new Page<>(page, size);
        IPage<${entity}Entity> entityPage = mapper.selectPage(pageParam, keyword);
        List<${entity}Vo> records = entityPage.getRecords().stream()
                .map(this::toVo)
                .collect(Collectors.toList());
        IPage<${entity}Vo> voPage = new Page<>(page, size, entityPage.getTotal());
        voPage.setRecords(records);
        return voPage;
    }

    private ${entity}Vo toVo(${entity}Entity entity) {
        ${entity}Vo vo = new ${entity}Vo();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }
}
