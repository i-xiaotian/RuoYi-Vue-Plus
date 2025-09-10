package org.dromara.main.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 钛戟供应商对象 tk_supplier
 *
 * @author Lion Li
 * @since 2025-09-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("tk_supplier")
public class TkSupplier extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 供应商名称
     */
    private String supplierName;

    /**
     * 联络人
     */
    private String contactName;

    /**
     * 联系电话
     */
    private String phoneNumber;

    /**
     * 厂家地址
     */
    private String address;

    /**
     * 供应商类型
     */
    private String supplierType;

    /**
     * 厂家产品类型
     */
    private String productType;

    /**
     * 产品照片
     */
    private String productImg;

    /**
     * 联络人照片
     */
    private String contactImg;

    /**
     * 其他照片
     */
    private String otherImg;

    /**
     * 厂家评价(备注)
     */
    private String remark;

    /**
     * 供应商评级
     */
    private Long supplierRating;

    /**
     * 厂家产能
     */
    private Long productionCapacity;

    /**
     * 是否有质量体系 0-否 1-是
     */
    private Long qualitySystem;

    /**
     * 研发能力
     */
    private Long rdCapacity;

    /**
     * 自动化程度
     */
    private Long automationLevel;

    /**
     * 合作状态 0-否 1-是
     */
    private Long hasCooperation;

    /**
     * 合作意向度
     */
    private Long cooperationIntentLevel;

    /**
     * 未合作原因
     */
    private String uncooperationReason;

    /**
     *
     */
    @TableLogic
    private Long delFlag;


}
