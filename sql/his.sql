-- ==========================================================
-- HIS 云医院数据库初始化脚本
-- 适用：MySQL 8
-- ==========================================================

CREATE DATABASE IF NOT EXISTS his DEFAULT CHARACTER SET utf8mb4;

USE his;

-- ------------------------------
-- 1. department 科室表
-- ------------------------------
DROP TABLE IF EXISTS department;
CREATE TABLE department (
    id          INT          AUTO_INCREMENT PRIMARY KEY,
    dept_code   VARCHAR(20)  NOT NULL,
    dept_name   VARCHAR(50)  NOT NULL,
    dept_type   VARCHAR(20)  NOT NULL COMMENT '门诊/住院/医技等',
    delmark     TINYINT      NOT NULL DEFAULT 1 COMMENT '1有效 0已删除'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------
-- 2. regist_level 挂号级别表
-- ------------------------------
DROP TABLE IF EXISTS regist_level;
CREATE TABLE regist_level (
    id          INT          AUTO_INCREMENT PRIMARY KEY,
    regist_code VARCHAR(20)  NOT NULL,
    regist_name VARCHAR(50)  NOT NULL COMMENT '普通号/专家号等',
    regist_fee  DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    regist_quota INT         NOT NULL DEFAULT 20 COMMENT '号额',
    sequence_no INT          NOT NULL DEFAULT 0 COMMENT '排序号',
    delmark     TINYINT      NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------
-- 3. scheduling 排班表
-- ------------------------------
DROP TABLE IF EXISTS scheduling;
CREATE TABLE scheduling (
    id          INT          AUTO_INCREMENT PRIMARY KEY,
    week_rule   CHAR(14)     NOT NULL DEFAULT '11111111111111' COMMENT '14位(7天上午+下午),1出诊0不出诊'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------
-- 4. employee 员工表
-- ------------------------------
DROP TABLE IF EXISTS employee;
CREATE TABLE employee (
    id              INT          AUTO_INCREMENT PRIMARY KEY,
    realname        VARCHAR(50)  NOT NULL,
    password        VARCHAR(100) NOT NULL,
    deptment_id     INT          NOT NULL,
    regist_level_id INT          NOT NULL,
    scheduling_id   INT          NOT NULL,
    delmark         TINYINT      NOT NULL DEFAULT 1,
    FOREIGN KEY (deptment_id)     REFERENCES department(id),
    FOREIGN KEY (regist_level_id) REFERENCES regist_level(id),
    FOREIGN KEY (scheduling_id)   REFERENCES scheduling(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------
-- 5. register 挂号表
-- ------------------------------
DROP TABLE IF EXISTS register;
CREATE TABLE register (
    id                  INT          AUTO_INCREMENT PRIMARY KEY,
    case_number         VARCHAR(50)  NOT NULL,
    real_name           VARCHAR(50)  NOT NULL,
    gender              VARCHAR(10)  DEFAULT NULL,
    age                 VARCHAR(10)  DEFAULT NULL,
    age_type            VARCHAR(10)  DEFAULT NULL,
    birthday            VARCHAR(20)  DEFAULT NULL,
    card_number         VARCHAR(20)  DEFAULT NULL,
    home_address        VARCHAR(200) DEFAULT NULL,
    settle_category_id  VARCHAR(10)  DEFAULT NULL,
    visit_date          VARCHAR(50)  DEFAULT NULL,
    noon                VARCHAR(10)  DEFAULT NULL,
    deptment_id         INT          DEFAULT NULL,
    regist_level_id     INT          DEFAULT NULL,
    employee_id         INT          DEFAULT NULL,
    is_book             VARCHAR(10)  DEFAULT NULL,
    regist_money        VARCHAR(20)  DEFAULT NULL,
    regist_method       VARCHAR(20)  DEFAULT NULL,
    visit_state         INT          NOT NULL DEFAULT 1 COMMENT '1已挂号 2已看诊 3已发药 4已退号'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------
-- 6. medical_record 病历首页表
-- ------------------------------
DROP TABLE IF EXISTS medical_record;
CREATE TABLE medical_record (
    id            INT          AUTO_INCREMENT PRIMARY KEY,
    register_id   INT          NOT NULL,
    readme        VARCHAR(500) DEFAULT NULL COMMENT '主诉',
    present       VARCHAR(500) DEFAULT NULL COMMENT '现病史',
    present_treat VARCHAR(500) DEFAULT NULL COMMENT '现治疗情况',
    history       VARCHAR(500) DEFAULT NULL COMMENT '既往史',
    allergy       VARCHAR(500) DEFAULT NULL COMMENT '过敏史',
    physique      VARCHAR(500) DEFAULT NULL COMMENT '体格检查',
    proposal      VARCHAR(500) DEFAULT NULL COMMENT '处理意见',
    careful       VARCHAR(500) DEFAULT NULL COMMENT '注意事项',
    diagnosis     VARCHAR(500) DEFAULT NULL COMMENT '诊断',
    cure          VARCHAR(500) DEFAULT NULL COMMENT '治疗方案',
    FOREIGN KEY (register_id) REFERENCES register(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------
-- 7. disease 疾病表
-- ------------------------------
DROP TABLE IF EXISTS disease;
CREATE TABLE disease (
    id               INT          AUTO_INCREMENT PRIMARY KEY,
    disease_code     VARCHAR(20)  NOT NULL,
    disease_name     VARCHAR(100) NOT NULL,
    diseaseICD       VARCHAR(20)  DEFAULT NULL,
    disease_category VARCHAR(50)  DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------
-- 8. medical_record_disease 病历-疾病关联表
-- ------------------------------
DROP TABLE IF EXISTS medical_record_disease;
CREATE TABLE medical_record_disease (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    disease_id        INT NOT NULL,
    medical_record_id INT NOT NULL,
    disease_type      INT NOT NULL DEFAULT 1 COMMENT '1诊断',
    FOREIGN KEY (disease_id)        REFERENCES disease(id),
    FOREIGN KEY (medical_record_id) REFERENCES medical_record(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------
-- 9. drug_info 药品信息表
-- ------------------------------
DROP TABLE IF EXISTS drug_info;
CREATE TABLE drug_info (
    id            INT          AUTO_INCREMENT PRIMARY KEY,
    drug_code     VARCHAR(20)  NOT NULL,
    drug_name     VARCHAR(100) NOT NULL,
    drug_format   VARCHAR(50)  DEFAULT NULL COMMENT '规格',
    drug_unit     VARCHAR(20)  DEFAULT NULL COMMENT '单位',
    manufacturer  VARCHAR(100) DEFAULT NULL COMMENT '生产厂家',
    drug_dosage   VARCHAR(50)  DEFAULT NULL COMMENT '剂型',
    drug_type     VARCHAR(50)  DEFAULT NULL COMMENT '药品类型',
    drug_price    DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    mnemonic_code VARCHAR(20)  DEFAULT NULL COMMENT '助记码'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ------------------------------
-- 10. prescription 处方表
-- ------------------------------
DROP TABLE IF EXISTS prescription;
CREATE TABLE prescription (
    id            INT          AUTO_INCREMENT PRIMARY KEY,
    drug_id       INT          NOT NULL,
    register_id   INT          NOT NULL,
    drug_usage    VARCHAR(200) DEFAULT NULL COMMENT '用法',
    drug_number   INT          NOT NULL DEFAULT 1 COMMENT '数量',
    creation_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    drug_state    VARCHAR(20)  DEFAULT '已开立' COMMENT '已开立/已发药',
    FOREIGN KEY (drug_id)     REFERENCES drug_info(id),
    FOREIGN KEY (register_id) REFERENCES register(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 存储函数：生成病历号 get_regist_case_number()
-- ============================================
DROP FUNCTION IF EXISTS get_regist_case_number;
DELIMITER $$
CREATE FUNCTION get_regist_case_number() RETURNS VARCHAR(50)
    DETERMINISTIC
BEGIN
    DECLARE case_num VARCHAR(50);
    SELECT CONCAT(DATE_FORMAT(CURDATE(), '%Y%m%d'), LPAD(FLOOR(RAND() * 99999), 5, '0'))
    INTO case_num;
    RETURN case_num;
END$$
DELIMITER ;

-- ============================================
-- 最小测试数据
-- ============================================

-- department
INSERT INTO department (dept_code, dept_name, dept_type) VALUES
('NK',   '内科',  '门诊'),
('GK',   '骨科',  '门诊'),
('EK',   '儿科',  '门诊');

-- regist_level
INSERT INTO regist_level (regist_code, regist_name, regist_fee, regist_quota, sequence_no) VALUES
('PT', '普通号', 5.00,  50, 1),
('ZJ', '专家号', 15.00, 20, 2);

-- scheduling (14位全1 = 每天上下午都出诊)
INSERT INTO scheduling (week_rule) VALUES
('11111111111111'),
('11111111111111');

-- employee（admin / 123456）
INSERT INTO employee (realname, password, deptment_id, regist_level_id, scheduling_id) VALUES
('admin',   '123456', 1, 1, 1),
('张医生', '123456', 1, 1, 2);

-- disease
INSERT INTO disease (disease_code, disease_name, diseaseICD, disease_category) VALUES
('J00',    '急性鼻咽炎(普通感冒)', 'J00', '呼吸系统疾病'),
('J02.9',  '急性咽炎',            'J02.9', '呼吸系统疾病'),
('J20.9',  '急性支气管炎',        'J20.9', '呼吸系统疾病'),
('K29.5',  '慢性胃炎',            'K29.5', '消化系统疾病'),
('K29.7',  '未特指的胃炎',        'K29.7', '消化系统疾病'),
('I10',    '原发性高血压',        'I10',   '循环系统疾病'),
('I25.1',  '冠状动脉粥样硬化',    'I25.1', '循环系统疾病'),
('E11',    '2型糖尿病',           'E11',   '内分泌系统疾病'),
('M17.9',  '膝关节病',            'M17.9', '骨骼肌肉系统疾病'),
('M54.5',  '腰痛',                'M54.5', '骨骼肌肉系统疾病');

-- drug_info
INSERT INTO drug_info (drug_code, drug_name, drug_format, drug_unit, manufacturer, drug_dosage, drug_type, drug_price, mnemonic_code) VALUES
('Y001', '阿莫西林胶囊',   '0.25g*24粒',  '盒',  '哈药集团',   '胶囊剂', '西药',  12.50, 'AMXL'),
('Y002', '布洛芬缓释胶囊', '0.3g*20粒',   '盒',  '中美史克',   '胶囊剂', '西药',  18.00, 'BLF'),
('Y003', '对乙酰氨基酚片', '0.5g*12片',   '盒',  '强生制药',   '片剂',   '西药',  8.50,  'DYX'),
('Y004', '藿香正气水',     '10ml*10支',   '盒',  '同仁堂',     '口服液', '中成药',15.00, 'HXZ'),
('Y005', '板蓝根颗粒',     '10g*20袋',    '盒',  '白云山',     '颗粒剂', '中成药',12.00, 'BLG'),
('Y006', '阿司匹林肠溶片', '100mg*30片',  '盒',  '拜耳医药',   '片剂',   '西药',  15.00, 'ASPL'),
('Y007', '硝苯地平控释片', '30mg*7片',    '盒',  '拜耳医药',   '片剂',   '西药',  28.00, 'XBD'),
('Y008', '二甲双胍片',     '0.5g*30片',   '盒',  '中美史克',   '片剂',   '西药',  22.00, 'EJS');

-- 查看建表结果
SELECT '=== 数据库初始化完成 ===' AS message;
SELECT 'department'        AS table_name, COUNT(*) AS row_count FROM department
UNION ALL SELECT 'regist_level',  COUNT(*) FROM regist_level
UNION ALL SELECT 'scheduling',    COUNT(*) FROM scheduling
UNION ALL SELECT 'employee',      COUNT(*) FROM employee
UNION ALL SELECT 'register',      COUNT(*) FROM register
UNION ALL SELECT 'medical_record',COUNT(*) FROM medical_record
UNION ALL SELECT 'disease',       COUNT(*) FROM disease
UNION ALL SELECT 'medical_record_disease', COUNT(*) FROM medical_record_disease
UNION ALL SELECT 'drug_info',     COUNT(*) FROM drug_info
UNION ALL SELECT 'prescription',  COUNT(*) FROM prescription;