export interface TkSupplierVO {
  /**
   * 
   */
  id: string | number;

  /**
   * 供应商名称
   */
  supplierName: string;

  /**
   * 联络人
   */
  contactName: string;

  /**
   * 联系电话
   */
  phoneNumber: string;

  /**
   * 厂家地址
   */
  address: string;

  /**
   * 供应商类型
   */
  supplierType: string;

  /**
   * 厂家产品类型
   */
  productType: string;

  /**
   * 产品照片
   */
  productImg: string;

  /**
   * 联络人照片
   */
  contactImg: string;

  /**
   * 其他照片
   */
  otherImg: string;

  /**
   * 厂家评价(备注)
   */
  remark: string;

  /**
   * 供应商评级
   */
  supplierRating: number;

  /**
   * 厂家产能
   */
  productionCapacity: number;

  /**
   * 是否有质量体系 0-否 1-是
   */
  qualitySystem: number;

  /**
   * 研发能力
   */
  rdCapacity: number;

  /**
   * 自动化程度
   */
  automationLevel: number;

  /**
   * 合作状态 0-否 1-是
   */
  hasCooperation: number;

  /**
   * 合作意向度
   */
  cooperationIntentLevel: number;

  /**
   * 未合作原因
   */
  uncooperationReason: string;

}

export interface TkSupplierForm extends BaseEntity {
  /**
   * 
   */
  id?: string | number;

  /**
   * 供应商名称
   */
  supplierName?: string;

  /**
   * 联络人
   */
  contactName?: string;

  /**
   * 联系电话
   */
  phoneNumber?: string;

  /**
   * 厂家地址
   */
  address?: string;

  /**
   * 供应商类型
   */
  supplierType?: string;

  /**
   * 厂家产品类型
   */
  productType?: string;

  /**
   * 产品照片
   */
  productImg?: string;

  /**
   * 联络人照片
   */
  contactImg?: string;

  /**
   * 其他照片
   */
  otherImg?: string;

  /**
   * 厂家评价(备注)
   */
  remark?: string;

  /**
   * 供应商评级
   */
  supplierRating?: number;

  /**
   * 厂家产能
   */
  productionCapacity?: number;

  /**
   * 是否有质量体系 0-否 1-是
   */
  qualitySystem?: number;

  /**
   * 研发能力
   */
  rdCapacity?: number;

  /**
   * 自动化程度
   */
  automationLevel?: number;

  /**
   * 合作状态 0-否 1-是
   */
  hasCooperation?: number;

  /**
   * 合作意向度
   */
  cooperationIntentLevel?: number;

  /**
   * 未合作原因
   */
  uncooperationReason?: string;

}

export interface TkSupplierQuery extends PageQuery {

  /**
   * 供应商名称
   */
  supplierName?: string;

  /**
   * 联络人
   */
  contactName?: string;

  /**
   * 联系电话
   */
  phoneNumber?: string;

  /**
   * 厂家地址
   */
  address?: string;

  /**
   * 供应商类型
   */
  supplierType?: string;

  /**
   * 厂家产品类型
   */
  productType?: string;

  /**
   * 产品照片
   */
  productImg?: string;

  /**
   * 联络人照片
   */
  contactImg?: string;

  /**
   * 其他照片
   */
  otherImg?: string;

  /**
   * 供应商评级
   */
  supplierRating?: number;

  /**
   * 厂家产能
   */
  productionCapacity?: number;

  /**
   * 是否有质量体系 0-否 1-是
   */
  qualitySystem?: number;

  /**
   * 研发能力
   */
  rdCapacity?: number;

  /**
   * 自动化程度
   */
  automationLevel?: number;

  /**
   * 合作状态 0-否 1-是
   */
  hasCooperation?: number;

  /**
   * 合作意向度
   */
  cooperationIntentLevel?: number;

  /**
   * 未合作原因
   */
  uncooperationReason?: string;

    /**
     * 日期范围参数
     */
    params?: any;
}



