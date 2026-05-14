package ${package}.web.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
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

    @Operation(summary = "新增${entity}")
    @PostMapping
    public Result<${entity}Vo> create(@Valid @RequestBody ${entity}Vm vm) {
        return Result.success(service.create(vm));
    }

    @Operation(summary = "更新${entity}")
    @PutMapping("/{id}")
    public Result<${entity}Vo> update(@PathVariable Long id, @Valid @RequestBody ${entity}Vm vm) {
        return Result.success(service.update(id, vm));
    }

    @Operation(summary = "删除${entity}")
    @DeleteMapping("/{id}")
    public Result<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return Result.success();
    }

    @Operation(summary = "查询${entity}")
    @GetMapping("/{id}")
    public Result<${entity}Vo> getById(@PathVariable Long id) {
        return Result.success(service.getById(id));
    }

    @Operation(summary = "分页查询${entity}")
    @GetMapping
    public Result<PageResult<${entity}Vo>> page(
            @RequestParam(defaultValue = "1") @Min(1) int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size,
            @RequestParam(required = false) String keyword) {
        IPage<${entity}Vo> voPage = service.page(page, size, keyword);
        return Result.success(PageResult.of(voPage));
    }
}
