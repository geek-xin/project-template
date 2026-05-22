package ${package}.web.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import ${package}.common.constants.CommonConstants;
import ${package}.common.result.PageResult;
import ${package}.common.result.Result;
import ${package}.web.model.vo.${entity}Vo;
import ${package}.web.model.vm.${entity}Vm;
import ${package}.web.service.${entity}Service;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * ${entity} REST 控制器。
 *
 * @author geek
 * @version 1.0.0
 */
@Tag(name = "${entity}管理")
@RestController
@RequestMapping("/api/v1/${resource}")
@RequiredArgsConstructor
@Validated
public class ${entity}Controller {

    private final ${entity}Service service;

    /**
     * 新增${entity}。
     *
     * @param vm 入参（经 JSR-303 校验）
     * @return 创建后的视图对象
     */
    @Operation(summary = "新增${entity}")
    @PostMapping
    public Result<${entity}Vo> create(@Valid @RequestBody ${entity}Vm vm) {
        return Result.success(service.create(vm));
    }

    /**
     * 全量更新${entity}。
     *
     * @param id 主键
     * @param vm 入参
     * @return 更新后的视图对象
     */
    @Operation(summary = "更新${entity}")
    @PutMapping("/{id}")
    public Result<${entity}Vo> update(@Parameter(description = "主键ID") @PathVariable Long id,
                                      @Valid @RequestBody ${entity}Vm vm) {
        return Result.success(service.update(id, vm));
    }

    /**
     * 逻辑删除${entity}。
     *
     * @param id 主键
     * @return 操作结果
     */
    @Operation(summary = "删除${entity}")
    @DeleteMapping("/{id}")
    public Result<Void> deleteById(@Parameter(description = "主键ID") @PathVariable Long id) {
        service.deleteById(id);
        return Result.success();
    }

    /**
     * 根据主键查询${entity}。
     *
     * @param id 主键
     * @return 视图对象
     */
    @Operation(summary = "查询${entity}")
    @GetMapping("/{id}")
    public Result<${entity}Vo> getById(@Parameter(description = "主键ID") @PathVariable Long id) {
        return Result.success(service.getById(id));
    }

    /**
     * 分页查询${entity}列表。
     * 注意：defaultValue 与 {@link CommonConstants#DEFAULT_PAGE} / {@link CommonConstants#DEFAULT_SIZE} 保持一致。
     *
     * @param page    页码（从 1 开始，默认 1）
     * @param size    每页记录数（默认 20，最大 100）
     * @param keyword 搜索关键词（可选）
     * @return 分页结果
     */
    @Operation(summary = "分页查询${entity}")
    @GetMapping
    public Result<PageResult<${entity}Vo>> page(
            @RequestParam(defaultValue = "1") @Min(1) @Parameter(description = "页码（从 1 开始）") int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(CommonConstants.MAX_SIZE) @Parameter(description = "每页记录数") int size,
            @Parameter(description = "搜索关键词") @RequestParam(required = false) String keyword) {
        IPage<${entity}Vo> voPage = service.page(page, size, keyword);
        return Result.success(PageResult.of(voPage));
    }
}
