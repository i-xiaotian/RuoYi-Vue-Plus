<template>
  <div class="p-2">
    <transition :enter-active-class="proxy?.animate.searchAnimate.enter" :leave-active-class="proxy?.animate.searchAnimate.leave">
      <div v-show="showSearch" class="mb-[10px]">
        <el-card shadow="hover">
          <el-form ref="queryFormRef" :model="queryParams" :inline="true">
            <el-form-item label="供应商名称" prop="supplierName">
              <el-input v-model="queryParams.supplierName" placeholder="请输入供应商名称" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="联络人" prop="contactName">
              <el-input v-model="queryParams.contactName" placeholder="请输入联络人" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="联系电话" prop="phoneNumber">
              <el-input v-model="queryParams.phoneNumber" placeholder="请输入联系电话" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="厂家地址" prop="address">
              <el-input v-model="queryParams.address" placeholder="请输入厂家地址" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="供应商评级" prop="supplierRating">
              <el-input v-model="queryParams.supplierRating" placeholder="请输入供应商评级" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="厂家产能" prop="productionCapacity">
              <el-input v-model="queryParams.productionCapacity" placeholder="请输入厂家产能" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="是否有质量体系 0-否 1-是" prop="qualitySystem">
              <el-input v-model="queryParams.qualitySystem" placeholder="请输入是否有质量体系 0-否 1-是" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="研发能力" prop="rdCapacity">
              <el-input v-model="queryParams.rdCapacity" placeholder="请输入研发能力" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="自动化程度" prop="automationLevel">
              <el-input v-model="queryParams.automationLevel" placeholder="请输入自动化程度" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="合作状态 0-否 1-是" prop="hasCooperation">
              <el-input v-model="queryParams.hasCooperation" placeholder="请输入合作状态 0-否 1-是" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="合作意向度" prop="cooperationIntentLevel">
              <el-input v-model="queryParams.cooperationIntentLevel" placeholder="请输入合作意向度" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item label="未合作原因" prop="uncooperationReason">
              <el-input v-model="queryParams.uncooperationReason" placeholder="请输入未合作原因" clearable @keyup.enter="handleQuery" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
              <el-button icon="Refresh" @click="resetQuery">重置</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </div>
    </transition>

    <el-card shadow="never">
      <template #header>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['main:TkSupplier:add']">新增</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate()" v-hasPermi="['main:TkSupplier:edit']">修改</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete()" v-hasPermi="['main:TkSupplier:remove']">删除</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="warning" plain icon="Download" @click="handleExport" v-hasPermi="['main:TkSupplier:export']">导出</el-button>
          </el-col>
          <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
        </el-row>
      </template>

      <el-table v-loading="loading" border :data="TkSupplierList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="" align="center" prop="id" v-if="true" />
        <el-table-column label="供应商名称" align="center" prop="supplierName" />
        <el-table-column label="联络人" align="center" prop="contactName" />
        <el-table-column label="联系电话" align="center" prop="phoneNumber" />
        <el-table-column label="厂家地址" align="center" prop="address" />
        <el-table-column label="供应商类型" align="center" prop="supplierType" />
        <el-table-column label="厂家产品类型" align="center" prop="productType" />
        <el-table-column label="产品照片" align="center" prop="productImg" />
        <el-table-column label="联络人照片" align="center" prop="contactImg" />
        <el-table-column label="其他照片" align="center" prop="otherImg" />
        <el-table-column label="厂家评价(备注)" align="center" prop="remark" />
        <el-table-column label="供应商评级" align="center" prop="supplierRating" />
        <el-table-column label="厂家产能" align="center" prop="productionCapacity" />
        <el-table-column label="是否有质量体系 0-否 1-是" align="center" prop="qualitySystem" />
        <el-table-column label="研发能力" align="center" prop="rdCapacity" />
        <el-table-column label="自动化程度" align="center" prop="automationLevel" />
        <el-table-column label="合作状态 0-否 1-是" align="center" prop="hasCooperation" />
        <el-table-column label="合作意向度" align="center" prop="cooperationIntentLevel" />
        <el-table-column label="未合作原因" align="center" prop="uncooperationReason" />
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-tooltip content="修改" placement="top">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['main:TkSupplier:edit']"></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['main:TkSupplier:remove']"></el-button>
            </el-tooltip>
          </template>
        </el-table-column>
      </el-table>

      <pagination v-show="total > 0" :total="total" v-model:page="queryParams.pageNum" v-model:limit="queryParams.pageSize" @pagination="getList" />
    </el-card>
    <!-- 添加或修改钛戟供应商对话框 -->
    <el-dialog :title="dialog.title" v-model="dialog.visible" width="500px" append-to-body>
      <el-form ref="TkSupplierFormRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="供应商名称" prop="supplierName">
          <el-input v-model="form.supplierName" placeholder="请输入供应商名称" />
        </el-form-item>
        <el-form-item label="联络人" prop="contactName">
          <el-input v-model="form.contactName" placeholder="请输入联络人" />
        </el-form-item>
        <el-form-item label="联系电话" prop="phoneNumber">
          <el-input v-model="form.phoneNumber" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item label="厂家地址" prop="address">
            <el-input v-model="form.address" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="厂家评价(备注)" prop="remark">
          <el-input v-model="form.remark" placeholder="请输入厂家评价(备注)" />
        </el-form-item>
        <el-form-item label="供应商评级" prop="supplierRating">
          <el-input v-model="form.supplierRating" placeholder="请输入供应商评级" />
        </el-form-item>
        <el-form-item label="厂家产能" prop="productionCapacity">
          <el-input v-model="form.productionCapacity" placeholder="请输入厂家产能" />
        </el-form-item>
        <el-form-item label="是否有质量体系 0-否 1-是" prop="qualitySystem">
          <el-input v-model="form.qualitySystem" placeholder="请输入是否有质量体系 0-否 1-是" />
        </el-form-item>
        <el-form-item label="研发能力" prop="rdCapacity">
          <el-input v-model="form.rdCapacity" placeholder="请输入研发能力" />
        </el-form-item>
        <el-form-item label="自动化程度" prop="automationLevel">
          <el-input v-model="form.automationLevel" placeholder="请输入自动化程度" />
        </el-form-item>
        <el-form-item label="合作状态 0-否 1-是" prop="hasCooperation">
          <el-input v-model="form.hasCooperation" placeholder="请输入合作状态 0-否 1-是" />
        </el-form-item>
        <el-form-item label="合作意向度" prop="cooperationIntentLevel">
          <el-input v-model="form.cooperationIntentLevel" placeholder="请输入合作意向度" />
        </el-form-item>
        <el-form-item label="未合作原因" prop="uncooperationReason">
          <el-input v-model="form.uncooperationReason" placeholder="请输入未合作原因" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="TkSupplier" lang="ts">
import { listTkSupplier, getTkSupplier, delTkSupplier, addTkSupplier, updateTkSupplier } from '@/api/main/TkSupplier';
import { TkSupplierVO, TkSupplierQuery, TkSupplierForm } from '@/api/main/TkSupplier/types';

const { proxy } = getCurrentInstance() as ComponentInternalInstance;

const TkSupplierList = ref<TkSupplierVO[]>([]);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref<Array<string | number>>([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);

const queryFormRef = ref<ElFormInstance>();
const TkSupplierFormRef = ref<ElFormInstance>();

const dialog = reactive<DialogOption>({
  visible: false,
  title: ''
});

const initFormData: TkSupplierForm = {
  id: undefined,
  supplierName: undefined,
  contactName: undefined,
  phoneNumber: undefined,
  address: undefined,
  supplierType: undefined,
  productType: undefined,
  productImg: undefined,
  contactImg: undefined,
  otherImg: undefined,
  remark: undefined,
  supplierRating: undefined,
  productionCapacity: undefined,
  qualitySystem: undefined,
  rdCapacity: undefined,
  automationLevel: undefined,
  hasCooperation: undefined,
  cooperationIntentLevel: undefined,
  uncooperationReason: undefined,
}
const data = reactive<PageData<TkSupplierForm, TkSupplierQuery>>({
  form: {...initFormData},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    supplierName: undefined,
    contactName: undefined,
    phoneNumber: undefined,
    address: undefined,
    supplierType: undefined,
    productType: undefined,
    productImg: undefined,
    contactImg: undefined,
    otherImg: undefined,
    supplierRating: undefined,
    productionCapacity: undefined,
    qualitySystem: undefined,
    rdCapacity: undefined,
    automationLevel: undefined,
    hasCooperation: undefined,
    cooperationIntentLevel: undefined,
    uncooperationReason: undefined,
    params: {
    }
  },
  rules: {
    supplierName: [
      { required: true, message: "供应商名称不能为空", trigger: "blur" }
    ],
    contactName: [
      { required: true, message: "联络人不能为空", trigger: "blur" }
    ],
    phoneNumber: [
      { required: true, message: "联系电话不能为空", trigger: "blur" }
    ],
    address: [
      { required: true, message: "厂家地址不能为空", trigger: "blur" }
    ],
    supplierType: [
      { required: true, message: "供应商类型不能为空", trigger: "change" }
    ],
    productType: [
      { required: true, message: "厂家产品类型不能为空", trigger: "change" }
    ],
    productImg: [
      { required: true, message: "产品照片不能为空", trigger: "blur" }
    ],
    contactImg: [
      { required: true, message: "联络人照片不能为空", trigger: "blur" }
    ],
    otherImg: [
      { required: true, message: "其他照片不能为空", trigger: "blur" }
    ],
    remark: [
      { required: true, message: "厂家评价(备注)不能为空", trigger: "blur" }
    ],
    supplierRating: [
      { required: true, message: "供应商评级不能为空", trigger: "blur" }
    ],
    productionCapacity: [
      { required: true, message: "厂家产能不能为空", trigger: "blur" }
    ],
    qualitySystem: [
      { required: true, message: "是否有质量体系 0-否 1-是不能为空", trigger: "blur" }
    ],
    rdCapacity: [
      { required: true, message: "研发能力不能为空", trigger: "blur" }
    ],
    automationLevel: [
      { required: true, message: "自动化程度不能为空", trigger: "blur" }
    ],
    hasCooperation: [
      { required: true, message: "合作状态 0-否 1-是不能为空", trigger: "blur" }
    ],
    cooperationIntentLevel: [
      { required: true, message: "合作意向度不能为空", trigger: "blur" }
    ],
    uncooperationReason: [
      { required: true, message: "未合作原因不能为空", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询钛戟供应商列表 */
const getList = async () => {
  loading.value = true;
  const res = await listTkSupplier(queryParams.value);
  TkSupplierList.value = res.rows;
  total.value = res.total;
  loading.value = false;
}

/** 取消按钮 */
const cancel = () => {
  reset();
  dialog.visible = false;
}

/** 表单重置 */
const reset = () => {
  form.value = {...initFormData};
  TkSupplierFormRef.value?.resetFields();
}

/** 搜索按钮操作 */
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
const resetQuery = () => {
  queryFormRef.value?.resetFields();
  handleQuery();
}

/** 多选框选中数据 */
const handleSelectionChange = (selection: TkSupplierVO[]) => {
  ids.value = selection.map(item => item.id);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
const handleAdd = () => {
  reset();
  dialog.visible = true;
  dialog.title = "添加钛戟供应商";
}

/** 修改按钮操作 */
const handleUpdate = async (row?: TkSupplierVO) => {
  reset();
  const _id = row?.id || ids.value[0]
  const res = await getTkSupplier(_id);
  Object.assign(form.value, res.data);
  dialog.visible = true;
  dialog.title = "修改钛戟供应商";
}

/** 提交按钮 */
const submitForm = () => {
  TkSupplierFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.id) {
        await updateTkSupplier(form.value).finally(() =>  buttonLoading.value = false);
      } else {
        await addTkSupplier(form.value).finally(() =>  buttonLoading.value = false);
      }
      proxy?.$modal.msgSuccess("操作成功");
      dialog.visible = false;
      await getList();
    }
  });
}

/** 删除按钮操作 */
const handleDelete = async (row?: TkSupplierVO) => {
  const _ids = row?.id || ids.value;
  await proxy?.$modal.confirm('是否确认删除钛戟供应商编号为"' + _ids + '"的数据项？').finally(() => loading.value = false);
  await delTkSupplier(_ids);
  proxy?.$modal.msgSuccess("删除成功");
  await getList();
}

/** 导出按钮操作 */
const handleExport = () => {
  proxy?.download('main/TkSupplier/export', {
    ...queryParams.value
  }, `TkSupplier_${new Date().getTime()}.xlsx`)
}

onMounted(() => {
  getList();
});
</script>
