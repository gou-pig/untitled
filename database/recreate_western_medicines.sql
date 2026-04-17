USE yibao;

-- 删除现有的西药药材表
DROP TABLE IF EXISTS western_medicines;

-- 重新创建西药药材表
CREATE TABLE IF NOT EXISTS western_medicines (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    medicine_code VARCHAR(100) COMMENT '药品代码',
    original_medicine_code VARCHAR(100) COMMENT '原药品代码',
    data_source VARCHAR(100) COMMENT '数据来源',
    registered_name VARCHAR(200) COMMENT '注册名称',
    commercial_name VARCHAR(200) COMMENT '商品名称',
    registered_dosage_form VARCHAR(100) COMMENT '注册剂型',
    actual_dosage_form VARCHAR(100) COMMENT '实际剂型',
    registered_specification VARCHAR(200) COMMENT '注册规格',
    actual_specification VARCHAR(200) COMMENT '实际规格',
    packaging_material VARCHAR(200) COMMENT '包装材质',
    minimum_packaging_quantity INT COMMENT '最小包装数量',
    minimum_preparation_unit VARCHAR(100) COMMENT '最小制剂单位',
    minimum_packaging_unit VARCHAR(100) COMMENT '最小包装单位',
    medicine_enterprise VARCHAR(200) COMMENT '药品企业',
    marketing_holder VARCHAR(200) COMMENT '上市药品持有人',
    approval_number VARCHAR(100) COMMENT '批准文号',
    original_approval_number VARCHAR(100) COMMENT '原批准文号',
    medicine_standard_code VARCHAR(100) COMMENT '药品本位码',
    repackaging_enterprise_name VARCHAR(200) COMMENT '分包装企业名称',
    production_enterprise VARCHAR(200) COMMENT '生产企业',
    market_status VARCHAR(50) COMMENT '市场状态',
    medical_insurance_medicine_name VARCHAR(200) COMMENT '医保药品名称',
    category_2025 VARCHAR(100) COMMENT '二0二五版甲乙类',
    medical_insurance_dosage_form VARCHAR(100) COMMENT '医保剂型',
    number VARCHAR(50) COMMENT '编号',
    remark TEXT COMMENT '备注',
    medical_insurance_payment_standard DECIMAL(10, 2) COMMENT '医保支付标准',
    dual_channel_management_medicine VARCHAR(50) COMMENT '双通道管理药品',
    is_national_talk_medicine VARCHAR(10) COMMENT '是否国谈药',
    INDEX idx_registered_name (registered_name),
    INDEX idx_medicine_code (medicine_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='西药药材表';

-- 插入示例数据
INSERT INTO western_medicines (registered_name, commercial_name, registered_dosage_form, registered_specification, production_enterprise, medical_insurance_medicine_name, medical_insurance_payment_standard) VALUES
('阿莫西林胶囊', '阿莫西林', '胶囊剂', '0.25g*24粒', '某制药有限公司', '阿莫西林', 15.80),
('布洛芬缓释胶囊', '芬必得', '缓释胶囊', '0.3g*20粒', '某制药公司', '布洛芬', 22.50);

-- 查看表结构
DESCRIBE western_medicines;