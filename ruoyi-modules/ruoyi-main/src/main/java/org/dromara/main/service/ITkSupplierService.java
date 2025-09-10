package org.dromara.main.service;

import org.dromara.main.domain.vo.TkSupplierVo;
import org.dromara.main.domain.bo.TkSupplierBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 钛戟供应商Service接口
 *
 * @author Lion Li
 * @date 2025-09-10
 */
public interface ITkSupplierService {

    /**
     * 查询钛戟供应商
     *
     * @param id 主键
     * @return 钛戟供应商
     */
    TkSupplierVo queryById(Long id);

    /**
     * 分页查询钛戟供应商列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 钛戟供应商分页列表
     */
    TableDataInfo<TkSupplierVo> queryPageList(TkSupplierBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的钛戟供应商列表
     *
     * @param bo 查询条件
     * @return 钛戟供应商列表
     */
    List<TkSupplierVo> queryList(TkSupplierBo bo);

    /**
     * 新增钛戟供应商
     *
     * @param bo 钛戟供应商
     * @return 是否新增成功
     */
    Boolean insertByBo(TkSupplierBo bo);

    /**
     * 修改钛戟供应商
     *
     * @param bo 钛戟供应商
     * @return 是否修改成功
     */
    Boolean updateByBo(TkSupplierBo bo);

    /**
     * 校验并批量删除钛戟供应商信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
