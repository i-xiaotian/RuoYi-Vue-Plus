package org.dromara.main.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.main.domain.vo.TkSupplierVo;
import org.dromara.main.domain.bo.TkSupplierBo;
import org.dromara.main.service.ITkSupplierService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 钛戟供应商
 *
 * @author Lion Li
 * @date 2025-09-10
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/main/TkSupplier")
public class TkSupplierController extends BaseController {

    private final ITkSupplierService tkSupplierService;

    /**
     * 查询钛戟供应商列表
     */
    @SaCheckPermission("main:TkSupplier:list")
    @GetMapping("/list")
    public TableDataInfo<TkSupplierVo> list(TkSupplierBo bo, PageQuery pageQuery) {
        return tkSupplierService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出钛戟供应商列表
     */
    @SaCheckPermission("main:TkSupplier:export")
    @Log(title = "钛戟供应商", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(TkSupplierBo bo, HttpServletResponse response) {
        List<TkSupplierVo> list = tkSupplierService.queryList(bo);
        ExcelUtil.exportExcel(list, "钛戟供应商", TkSupplierVo.class, response);
    }

    /**
     * 获取钛戟供应商详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("main:TkSupplier:query")
    @GetMapping("/{id}")
    public R<TkSupplierVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long id) {
        return R.ok(tkSupplierService.queryById(id));
    }

    /**
     * 新增钛戟供应商
     */
    @SaCheckPermission("main:TkSupplier:add")
    @Log(title = "钛戟供应商", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody TkSupplierBo bo) {
        return toAjax(tkSupplierService.insertByBo(bo));
    }

    /**
     * 修改钛戟供应商
     */
    @SaCheckPermission("main:TkSupplier:edit")
    @Log(title = "钛戟供应商", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody TkSupplierBo bo) {
        return toAjax(tkSupplierService.updateByBo(bo));
    }

    /**
     * 删除钛戟供应商
     *
     * @param ids 主键串
     */
    @SaCheckPermission("main:TkSupplier:remove")
    @Log(title = "钛戟供应商", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] ids) {
        return toAjax(tkSupplierService.deleteWithValidByIds(List.of(ids), true));
    }
}
