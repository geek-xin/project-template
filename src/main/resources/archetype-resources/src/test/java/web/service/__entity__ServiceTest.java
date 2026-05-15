package ${package}.web.service;

import ${package}.web.mapper.${entity}Mapper;
import ${package}.web.model.entity.${entity}Entity;
import ${package}.web.model.vo.${entity}Vo;
import ${package}.web.model.vm.${entity}Vm;
import ${package}.web.service.impl.${entity}ServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * ${entity}Service 单元测试。
 *
 * @author geek
 * @version 1.0.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("${entity}Service 单元测试")
class ${entity}ServiceTest {

    @Mock
    private ${entity}Mapper mapper;

    @InjectMocks
    private ${entity}ServiceImpl service;

    private ${entity}Entity entity;

    @BeforeEach
    void setUp() {
        entity = new ${entity}Entity();
        entity.setId(1L);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
    }

    @Test
    @DisplayName("根据 ID 查询返回 VO")
    void getById_shouldReturnVo() {
        when(mapper.selectById(1L)).thenReturn(entity);

        ${entity}Vo result = service.getById(1L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        verify(mapper).selectById(1L);
    }

    @Test
    @DisplayName("删除前校验记录存在")
    void deleteById_shouldVerifyExistence() {
        when(mapper.selectById(1L)).thenReturn(entity);

        service.deleteById(1L);

        verify(mapper).selectById(1L);
        verify(mapper).deleteById(1L);
    }
}
