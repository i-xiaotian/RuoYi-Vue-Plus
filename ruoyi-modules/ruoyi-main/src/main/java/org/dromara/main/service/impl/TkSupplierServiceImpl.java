package org.dromara.main.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.main.domain.bo.TkSupplierBo;
import org.dromara.main.domain.vo.TkSupplierVo;
import org.dromara.main.domain.TkSupplier;
import org.dromara.main.mapper.TkSupplierMapper;
import org.dromara.main.service.ITkSupplierService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 钛戟供应商Service业务层处理
 *
 * @author Lion Li
 * @date 2025-09-10
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class TkSupplierServiceImpl implements ITkSupplierService {

    private final TkSupplierMapper baseMapper;

    /**
     * 查询钛戟供应商
     *
     * @param id 主键
     * @return 钛戟供应商
     */
    @Override
    public TkSupplierVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询钛戟供应商列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 钛戟供应商分页列表
     */
    @Override
    public TableDataInfo<TkSupplierVo> queryPageList(TkSupplierBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<TkSupplier> lqw = buildQueryWrapper(bo);
        Page<TkSupplierVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的钛戟供应商列表
     *
     * @param bo 查询条件
     * @return 钛戟供应商列表
     */
    @Override
    public List<TkSupplierVo> queryList(TkSupplierBo bo) {
        LambdaQueryWrapper<TkSupplier> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<TkSupplier> buildQueryWrapper(TkSupplierBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<TkSupplier> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(TkSupplier::getId);
        lqw.like(StringUtils.isNotBlank(bo.getSupplierName()), TkSupplier::getSupplierName, bo.getSupplierName());
        lqw.like(StringUtils.isNotBlank(bo.getContactName()), TkSupplier::getContactName, bo.getContactName());
        lqw.eq(StringUtils.isNotBlank(bo.getPhoneNumber()), TkSupplier::getPhoneNumber, bo.getPhoneNumber());
        lqw.eq(StringUtils.isNotBlank(bo.getAddress()), TkSupplier::getAddress, bo.getAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getSupplierType()), TkSupplier::getSupplierType, bo.getSupplierType());
        lqw.eq(StringUtils.isNotBlank(bo.getProductType()), TkSupplier::getProductType, bo.getProductType());
        lqw.eq(StringUtils.isNotBlank(bo.getProductImg()), TkSupplier::getProductImg, bo.getProductImg());
        lqw.eq(StringUtils.isNotBlank(bo.getContactImg()), TkSupplier::getContactImg, bo.getContactImg());
        lqw.eq(StringUtils.isNotBlank(bo.getOtherImg()), TkSupplier::getOtherImg, bo.getOtherImg());
        lqw.eq(bo.getSupplierRating() != null, TkSupplier::getSupplierRating, bo.getSupplierRating());
        lqw.eq(bo.getProductionCapacity() != null, TkSupplier::getProductionCapacity, bo.getProductionCapacity());
        lqw.eq(bo.getQualitySystem() != null, TkSupplier::getQualitySystem, bo.getQualitySystem());
        lqw.eq(bo.getRdCapacity() != null, TkSupplier::getRdCapacity, bo.getRdCapacity());
        lqw.eq(bo.getAutomationLevel() != null, TkSupplier::getAutomationLevel, bo.getAutomationLevel());
        lqw.eq(bo.getHasCooperation() != null, TkSupplier::getHasCooperation, bo.getHasCooperation());
        lqw.eq(bo.getCooperationIntentLevel() != null, TkSupplier::getCooperationIntentLevel, bo.getCooperationIntentLevel());
        lqw.eq(StringUtils.isNotBlank(bo.getUncooperationReason()), TkSupplier::getUncooperationReason, bo.getUncooperationReason());
        return lqw;
    }

    /**
     * 新增钛戟供应商
     *
     * @param bo 钛戟供应商
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(TkSupplierBo bo) {
        TkSupplier add = MapstructUtils.convert(bo, TkSupplier.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改钛戟供应商
     *
     * @param bo 钛戟供应商
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(TkSupplierBo bo) {
        TkSupplier update = MapstructUtils.convert(bo, TkSupplier.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(TkSupplier entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除钛戟供应商信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
