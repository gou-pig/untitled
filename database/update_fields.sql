USE yibao;

-- 修改西药药材表字段名为中文
ALTER TABLE western_medicines CHANGE COLUMN medicine_code `药品代码` VARCHAR(100) COMMENT '药品代码';
ALTER TABLE western_medicines CHANGE COLUMN original_medicine_code `原药品代码` VARCHAR(100) COMMENT '原药品代码';
ALTER TABLE western_medicines CHANGE COLUMN data_source `数据来源` VARCHAR(100) COMMENT '数据来源';
ALTER TABLE western_medicines CHANGE COLUMN registered_name `注册名称` VARCHAR(200) COMMENT '注册名称';
ALTER TABLE western_medicines CHANGE COLUMN commercial_name `商品名称` VARCHAR(200) COMMENT '商品名称';
ALTER TABLE western_medicines CHANGE COLUMN registered_dosage_form `注册剂型` VARCHAR(100) COMMENT '注册剂型';
ALTER TABLE western_medicines CHANGE COLUMN actual_dosage_form `实际剂型` VARCHAR(100) COMMENT '实际剂型';
ALTER TABLE western_medicines CHANGE COLUMN registered_specification `注册规格` VARCHAR(200) COMMENT '注册规格';
ALTER TABLE western_medicines CHANGE COLUMN actual_specification `实际规格` VARCHAR(200) COMMENT '实际规格';
ALTER TABLE western_medicines CHANGE COLUMN packaging_material `包装材质` VARCHAR(200) COMMENT '包装材质';
ALTER TABLE western_medicines CHANGE COLUMN minimum_packaging_quantity `最小包装数量` INT COMMENT '最小包装数量';
ALTER TABLE western_medicines CHANGE COLUMN minimum_preparation_unit `最小制剂单位` VARCHAR(100) COMMENT '最小制剂单位';
ALTER TABLE western_medicines CHANGE COLUMN minimum_packaging_unit `最小包装单位` VARCHAR(100) COMMENT '最小包装单位';
ALTER TABLE western_medicines CHANGE COLUMN medicine_enterprise `药品企业` VARCHAR(200) COMMENT '药品企业';
ALTER TABLE western_medicines CHANGE COLUMN marketing_holder `上市药品持有人` VARCHAR(200) COMMENT '上市药品持有人';
ALTER TABLE western_medicines CHANGE COLUMN approval_number `批准文号` VARCHAR(100) COMMENT '批准文号';
ALTER TABLE western_medicines CHANGE COLUMN original_approval_number `原批准文号` VARCHAR(100) COMMENT '原批准文号';
ALTER TABLE western_medicines CHANGE COLUMN medicine_standard_code `药品本位码` VARCHAR(100) COMMENT '药品本位码';
ALTER TABLE western_medicines CHANGE COLUMN repackaging_enterprise_name `分包装企业名称` VARCHAR(200) COMMENT '分包装企业名称';
ALTER TABLE western_medicines CHANGE COLUMN production_enterprise `生产企业` VARCHAR(200) COMMENT '生产企业';
ALTER TABLE western_medicines CHANGE COLUMN market_status `市场状态` VARCHAR(50) COMMENT '市场状态';
ALTER TABLE western_medicines CHANGE COLUMN medical_insurance_medicine_name `医保药品名称` VARCHAR(200) COMMENT '医保药品名称';
ALTER TABLE western_medicines CHANGE COLUMN category_2025 `二0二五版甲乙类` VARCHAR(100) COMMENT '二0二五版甲乙类';
ALTER TABLE western_medicines CHANGE COLUMN medical_insurance_dosage_form `医保剂型` VARCHAR(100) COMMENT '医保剂型';
ALTER TABLE western_medicines CHANGE COLUMN number `编号` VARCHAR(50) COMMENT '编号';
ALTER TABLE western_medicines CHANGE COLUMN remark `备注` TEXT COMMENT '备注';
ALTER TABLE western_medicines CHANGE COLUMN medical_insurance_payment_standard `医保支付标准` DECIMAL(10, 2) COMMENT '医保支付标准';
ALTER TABLE western_medicines CHANGE COLUMN dual_channel_management_medicine `双通道管理药品` VARCHAR(50) COMMENT '双通道管理药品';
ALTER TABLE western_medicines CHANGE COLUMN is_national_talk_medicine `是否国谈药` VARCHAR(10) COMMENT '是否国谈药';

-- 查看修改后的字段名
SELECT COLUMN_NAME, COLUMN_COMMENT FROM information_schema.COLUMNS WHERE TABLE_SCHEMA = 'yibao' AND TABLE_NAME = 'western_medicines';