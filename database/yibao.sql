-- 创建数据库
CREATE DATABASE IF NOT EXISTS yibao DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE yibao;

-- 耗材表
CREATE TABLE IF NOT EXISTS consumables (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    product_id VARCHAR(100),
    goods_id VARCHAR(100),
    regcard_id VARCHAR(100),
    medical_insurance_code VARCHAR(100),
    first_category VARCHAR(100),
    second_category VARCHAR(100),
    third_category VARCHAR(100),
    medical_insurance_name VARCHAR(200),
    material VARCHAR(200),
    feature TEXT,
    registration_number VARCHAR(100),
    original_registration_number VARCHAR(100),
    registration_product_name VARCHAR(200),
    single_product_name VARCHAR(200),
    consumable_enterprise VARCHAR(200),
    registrant VARCHAR(200),
    specification VARCHAR(200),
    model VARCHAR(100),
    udi VARCHAR(200),
    original_27_code VARCHAR(100),
    original_code_status VARCHAR(50),
    new_27_code VARCHAR(100),
    type VARCHAR(50),
    origin VARCHAR(100),
    medical_insurance_payment_type VARCHAR(50),
    medical_insurance_payment_standard DECIMAL(10, 2),
    remark TEXT,
    update_content TEXT,
    INDEX idx_medical_insurance_name (medical_insurance_name),
    INDEX idx_single_product_name (single_product_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='耗材表';

-- 中医药材表
CREATE TABLE IF NOT EXISTS chinese_medicines (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    chinese_medicine_code VARCHAR(100),
    chinese_medicine_name VARCHAR(200),
    specification VARCHAR(200),
    package_specification VARCHAR(200),
    chinese_medicine_standard VARCHAR(200),
    execution_standard VARCHAR(200),
    shelf_life VARCHAR(100),
    minimum_pricing_unit VARCHAR(100),
    adverse_reaction_monitoring TEXT,
    listing_filing_number VARCHAR(100),
    listing_filing_date VARCHAR(100),
    listing_filing_status VARCHAR(50),
    listing_filing_province VARCHAR(100),
    manufacturer VARCHAR(200),
    production_address TEXT,
    sales_provinces TEXT,
    chinese_herbal_piece_code VARCHAR(100),
    chinese_herbal_piece_name VARCHAR(200),
    chinese_herbal_piece_standard VARCHAR(200),
    medical_insurance_payment_type VARCHAR(50),
    historical_version_code VARCHAR(100),
    medical_insurance_payment_standard DECIMAL(10, 2),
    INDEX idx_chinese_medicine_name (chinese_medicine_name),
    INDEX idx_chinese_medicine_code (chinese_medicine_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='中医药材表';

-- 西药药材表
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

-- 政策表
CREATE TABLE IF NOT EXISTS policies (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    policy_number VARCHAR(100),
    policy_name VARCHAR(200),
    financial_classification VARCHAR(100),
    national_project_code VARCHAR(100),
    project_code VARCHAR(100),
    project_name VARCHAR(200),
    project_name_english VARCHAR(200),
    project_connotation TEXT,
    required_consumables TEXT,
    optional_consumables TEXT,
    low_value_consumables_grade VARCHAR(50),
    basic_manpower_consumption TEXT,
    technical_difficulty VARCHAR(50),
    risk_level VARCHAR(50),
    human_resource_consumption TEXT,
    service_output TEXT,
    excluded_content TEXT,
    price_composition TEXT,
    additional_charges TEXT,
    extension_items TEXT,
    pricing_unit VARCHAR(50),
    price DECIMAL(10, 2),
    pricing_instructions TEXT,
    medical_insurance_attribute VARCHAR(50),
    special_case_adjustment_coefficient VARCHAR(50),
    charge_bill_classification VARCHAR(50),
    accounting_subject_classification VARCHAR(50),
    medical_record_cost_classification VARCHAR(50),
    release_date DATE,
    effective_date DATE,
    policy_content LONGTEXT,
    applicable_scope TEXT,
    remark TEXT,
    INDEX idx_policy_name (policy_name),
    INDEX idx_policy_number (policy_number)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='政策表';

-- 病例表
CREATE TABLE IF NOT EXISTS cases (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    case_number VARCHAR(100),
    patient_name VARCHAR(100),
    gender VARCHAR(10),
    age INT,
    diagnosis_result TEXT,
    treatment_plan TEXT,
    medicines_used TEXT,
    consumables_used TEXT,
    medical_expenses DECIMAL(10, 2),
    medical_insurance_reimbursement DECIMAL(10, 2),
    remark TEXT,
    INDEX idx_case_number (case_number),
    INDEX idx_patient_name (patient_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='病例表';

-- 服务表
CREATE TABLE IF NOT EXISTS services (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    service_code VARCHAR(100),
    service_name VARCHAR(200),
    service_category VARCHAR(100),
    service_price DECIMAL(10, 2),
    medical_insurance_payment_type VARCHAR(50),
    medical_insurance_payment_standard DECIMAL(10, 2),
    remark TEXT,
    INDEX idx_service_name (service_name),
    INDEX idx_service_code (service_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='服务表';

-- 插入示例数据（可选）
INSERT INTO consumables (medical_insurance_name, single_product_name, specification, material, consumable_enterprise, medical_insurance_payment_type, medical_insurance_payment_standard) VALUES
('一次性注射器', '一次性使用无菌注射器', '5ml', '聚丙烯', '某医疗器械有限公司', '甲类', 2.50),
('医用口罩', '一次性医用外科口罩', '17.5cm×9.5cm', '无纺布', '某防护用品公司', '乙类', 1.20);

INSERT INTO chinese_medicines (chinese_medicine_name, chinese_medicine_code, specification, manufacturer, medical_insurance_payment_type, medical_insurance_payment_standard) VALUES
('黄芪', 'ZY001', '100g/袋', '某中药制药有限公司', '甲类', 45.00),
('当归', 'ZY002', '100g/袋', '某中药材公司', '甲类', 38.00);

INSERT INTO western_medicines (registered_name, commercial_name, registered_dosage_form, registered_specification, production_enterprise, medical_insurance_medicine_name, medical_insurance_payment_standard) VALUES
('阿莫西林胶囊', '阿莫西林', '胶囊剂', '0.25g*24粒', '某制药有限公司', '阿莫西林', 15.80),
('布洛芬缓释胶囊', '芬必得', '缓释胶囊', '0.3g*20粒', '某制药公司', '布洛芬', 22.50);

INSERT INTO policies (policy_name, policy_number, project_name, price, pricing_unit, policy_content) VALUES
('基本医疗保险诊疗项目目录', 'YB2024001', '普通门诊诊查费', 10.00, '次', '包含一般医疗服务、一般检查治疗等'),
('医用耗材医保支付标准', 'YB2024002', '心脏支架植入术', 8500.00, '次', '冠状动脉支架植入及相关服务');

INSERT INTO cases (case_number, patient_name, gender, age, diagnosis_result, treatment_plan, medical_expenses, medical_insurance_reimbursement) VALUES
('CASE20240001', '张三', '男', 45, '高血压二级', '药物治疗+生活方式干预', 1200.00, 800.00),
('CASE20240002', '李四', '女', 62, '2型糖尿病', '胰岛素治疗+饮食控制', 3500.00, 2800.00);

INSERT INTO services (service_name, service_code, service_category, service_price, medical_insurance_payment_type, medical_insurance_payment_standard) VALUES
('普通门诊诊查费', 'SV001', '诊查费', 10.00, '甲类', 10.00),
('急诊诊查费', 'SV002', '诊查费', 30.00, '甲类', 30.00);
