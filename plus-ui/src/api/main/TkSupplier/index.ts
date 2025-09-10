import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { TkSupplierVO, TkSupplierForm, TkSupplierQuery } from '@/api/main/TkSupplier/types';

/**
 * 查询钛戟供应商列表
 * @param query
 * @returns {*}
 */

export const listTkSupplier = (query?: TkSupplierQuery): AxiosPromise<TkSupplierVO[]> => {
  return request({
    url: '/main/TkSupplier/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询钛戟供应商详细
 * @param id
 */
export const getTkSupplier = (id: string | number): AxiosPromise<TkSupplierVO> => {
  return request({
    url: '/main/TkSupplier/' + id,
    method: 'get'
  });
};

/**
 * 新增钛戟供应商
 * @param data
 */
export const addTkSupplier = (data: TkSupplierForm) => {
  return request({
    url: '/main/TkSupplier',
    method: 'post',
    data: data
  });
};

/**
 * 修改钛戟供应商
 * @param data
 */
export const updateTkSupplier = (data: TkSupplierForm) => {
  return request({
    url: '/main/TkSupplier',
    method: 'put',
    data: data
  });
};

/**
 * 删除钛戟供应商
 * @param id
 */
export const delTkSupplier = (id: string | number | Array<string | number>) => {
  return request({
    url: '/main/TkSupplier/' + id,
    method: 'delete'
  });
};
