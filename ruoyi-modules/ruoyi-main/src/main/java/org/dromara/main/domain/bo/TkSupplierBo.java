package org.dromara.main.domain.bo;

import org.dromara.main.domain.TkSupplier;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 钛戟供应商业务对象 tk_supplier
 *
 * @author Lion Li
 * @date 2025-09-10
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = TkSupplier.class, reverseConvertGenerate = false)
public class TkSupplierBo extends BaseEntity {

    /**
     * 
     */
    private Long id;

    /**
     * 供应商名称
     */
    @NotBlank(message = "供应商名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String supplierName;

    /**
     * 联络人
     */
    @NotBlank(message = "联络人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contactName;

    /**
     * 联系电话
     */
    @NotBlank(message = "联系电话不能为空", groups = { AddGroup.class, EditGroup.class })
    private String phoneNumber;

    /**
     * 厂家地址
     */
    @NotBlank(message = "厂家地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String address;

    /**
     * 供应商类型
     */
    @NotBlank(message = "供应商类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String supplierType;

    /**
     * 厂家产品类型
     */
    @NotBlank(message = "厂家产品类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productType;

    /**
     * 产品照片
     */
    @NotBlank(message = "产品照片不能为空", groups = { AddGroup.class, EditGroup.class })
    private String productImg;

    /**
     * 联络人照片
     */
    @NotBlank(message = "联络人照片不能为空", groups = { AddGroup.class, EditGroup.class })
    private String contactImg;

    /**
     * 其他照片
     */
    @NotBlank(message = "其他照片不能为空", groups = { AddGroup.class, EditGroup.class })
    private String otherImg;

    /**
     * 厂家评价(备注)
     */
    @NotBlank(message = "厂家评价(备注)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 供应商评级
     */
    @NotNull(message = "供应商评级不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long supplierRating;

    /**
     * 厂家产能
     */
    @NotNull(message = "厂家产能不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long productionCapacity;

    /**
     * 是否有质量体系 0-否 1-是
     */
    @NotNull(message = "是否有质量体系 0-否 1-是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long qualitySystem;

    /**
     * 研发能力
     */
    @NotNull(message = "研发能力不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long rdCapacity;

    /**
     * 自动化程度
     */
    @NotNull(message = "自动化程度不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long automationLevel;

    /**
     * 合作状态 0-否 1-是
     */
    @NotNull(message = "合作状态 0-否 1-是不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long hasCooperation;

    /**
     * 合作意向度
     */
    @NotNull(message = "合作意向度不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long cooperationIntentLevel;

    /**
     * 未合作原因
     */
    @NotBlank(message = "未合作原因不能为空", groups = { AddGroup.class, EditGroup.class })
    private String uncooperationReason;


}
