package org.dromara.main.domain.vo;

import org.dromara.main.domain.TkSupplier;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 钛戟供应商视图对象 tk_supplier
 *
 * @author Lion Li
 * @date 2025-09-10
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TkSupplier.class)
public class TkSupplierVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 供应商名称
     */
    @ExcelProperty(value = "供应商名称")
    private String supplierName;

    /**
     * 联络人
     */
    @ExcelProperty(value = "联络人")
    private String contactName;

    /**
     * 联系电话
     */
    @ExcelProperty(value = "联系电话")
    private String phoneNumber;

    /**
     * 厂家地址
     */
    @ExcelProperty(value = "厂家地址")
    private String address;

    /**
     * 供应商类型
     */
    @ExcelProperty(value = "供应商类型")
    private String supplierType;

    /**
     * 厂家产品类型
     */
    @ExcelProperty(value = "厂家产品类型")
    private String productType;

    /**
     * 产品照片
     */
    @ExcelProperty(value = "产品照片")
    private String productImg;

    /**
     * 联络人照片
     */
    @ExcelProperty(value = "联络人照片")
    private String contactImg;

    /**
     * 其他照片
     */
    @ExcelProperty(value = "其他照片")
    private String otherImg;

    /**
     * 厂家评价(备注)
     */
    @ExcelProperty(value = "厂家评价(备注)")
    private String remark;

    /**
     * 供应商评级
     */
    @ExcelProperty(value = "供应商评级")
    private Long supplierRating;

    /**
     * 厂家产能
     */
    @ExcelProperty(value = "厂家产能")
    private Long productionCapacity;

    /**
     * 是否有质量体系 0-否 1-是
     */
    @ExcelProperty(value = "是否有质量体系 0-否 1-是")
    private Long qualitySystem;

    /**
     * 研发能力
     */
    @ExcelProperty(value = "研发能力")
    private Long rdCapacity;

    /**
     * 自动化程度
     */
    @ExcelProperty(value = "自动化程度")
    private Long automationLevel;

    /**
     * 合作状态 0-否 1-是
     */
    @ExcelProperty(value = "合作状态 0-否 1-是")
    private Long hasCooperation;

    /**
     * 合作意向度
     */
    @ExcelProperty(value = "合作意向度")
    private Long cooperationIntentLevel;

    /**
     * 未合作原因
     */
    @ExcelProperty(value = "未合作原因")
    private String uncooperationReason;


}
