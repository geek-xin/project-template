package ${package}.web.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import ${package}.common.enums.ErrorCodeEnum;
import ${package}.common.exception.BusinessException;
import ${package}.web.mapper.${entity}Mapper;
import ${package}.web.model.entity.${entity}Entity;
import ${package}.web.model.vo.${entity}Vo;
import ${package}.web.model.vm.${entity}Vm;
import ${package}.web.service.impl.${entity}ServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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
    private ${entity}Vm vm;

    @BeforeEach
    void setUp() {
        entity = new ${entity}Entity();
        entity.setId(1L);
        entity.setName("测试名称");
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());

        vm = new ${entity}Vm();
        vm.setName("测试名称");
        vm.setBizTime(LocalDateTime.now());
    }

    // ==================== create ====================

    @Nested
    @DisplayName("创建${entity}")
    class Create {

        @Test
        @DisplayName("正常创建返回 VO")
        void shouldReturnVo() {
            when(mapper.insert(any(${entity}Entity.class))).thenReturn(1);

            ${entity}Vo result = service.create(vm);

            assertThat(result).isNotNull();
            assertThat(result.getName()).isEqualTo(vm.getName());
            verify(mapper).insert(any(${entity}Entity.class));
        }
    }

    // ==================== update ====================

    @Nested
    @DisplayName("更新${entity}")
    class Update {

        @Test
        @DisplayName("正常更新返回 VO")
        void shouldReturnVo() {
            when(mapper.selectById(1L)).thenReturn(entity);
            when(mapper.updateById(any(${entity}Entity.class))).thenReturn(1);

            ${entity}Vo result = service.update(1L, vm);

            assertThat(result).isNotNull();
            assertThat(result.getId()).isEqualTo(1L);
            verify(mapper).updateById(any(${entity}Entity.class));
        }

        @Test
        @DisplayName("记录不存在抛 BusinessException")
        void shouldThrowWhenNotFound() {
            when(mapper.selectById(999L)).thenReturn(null);

            assertThatThrownBy(() -> service.update(999L, vm))
                    .isInstanceOf(BusinessException.class)
                    .extracting("code")
                    .isEqualTo(ErrorCodeEnum.NOT_FOUND.getCode());
        }
    }

    // ==================== deleteById ====================

    @Nested
    @DisplayName("删除${entity}")
    class DeleteById {

        @Test
        @DisplayName("正常删除")
        void shouldDelete() {
            when(mapper.selectById(1L)).thenReturn(entity);

            service.deleteById(1L);

            verify(mapper).selectById(1L);
            verify(mapper).deleteById(1L);
        }

        @Test
        @DisplayName("记录不存在抛 BusinessException")
        void shouldThrowWhenNotFound() {
            when(mapper.selectById(999L)).thenReturn(null);

            assertThatThrownBy(() -> service.deleteById(999L))
                    .isInstanceOf(BusinessException.class)
                    .extracting("code")
                    .isEqualTo(ErrorCodeEnum.NOT_FOUND.getCode());
        }
    }

    // ==================== getById ====================

    @Nested
    @DisplayName("查询${entity}")
    class GetById {

        @Test
        @DisplayName("正常查询返回 VO")
        void shouldReturnVo() {
            when(mapper.selectById(1L)).thenReturn(entity);

            ${entity}Vo result = service.getById(1L);

            assertThat(result).isNotNull();
            assertThat(result.getId()).isEqualTo(1L);
        }

        @Test
        @DisplayName("记录不存在抛 BusinessException")
        void shouldThrowWhenNotFound() {
            when(mapper.selectById(999L)).thenReturn(null);

            assertThatThrownBy(() -> service.getById(999L))
                    .isInstanceOf(BusinessException.class)
                    .extracting("code")
                    .isEqualTo(ErrorCodeEnum.NOT_FOUND.getCode());
        }
    }

    // ==================== page ====================

    @Nested
    @DisplayName("分页查询${entity}")
    class PageQuery {

        @Test
        @DisplayName("有数据时返回分页结果")
        void shouldReturnPage() {
            Page<${entity}Entity> entityPage = new Page<>(1, 20);
            entityPage.setRecords(List.of(entity));
            entityPage.setTotal(1);
            when(mapper.selectPage(any(Page.class), eq("测试"))).thenReturn(entityPage);

            IPage<${entity}Vo> result = service.page(1, 20, "测试");

            assertThat(result).isNotNull();
            assertThat(result.getTotal()).isEqualTo(1);
            assertThat(result.getRecords()).hasSize(1);
            assertThat(result.getRecords().get(0).getId()).isEqualTo(1L);
        }

        @Test
        @DisplayName("无关键词时返回空分页")
        void shouldReturnEmptyPage() {
            Page<${entity}Entity> entityPage = new Page<>(1, 20);
            entityPage.setRecords(List.of());
            entityPage.setTotal(0);
            when(mapper.selectPage(any(Page.class), eq(""))).thenReturn(entityPage);

            IPage<${entity}Vo> result = service.page(1, 20, "");

            assertThat(result).isNotNull();
            assertThat(result.getTotal()).isEqualTo(0);
            assertThat(result.getRecords()).isEmpty();
        }
    }
}
