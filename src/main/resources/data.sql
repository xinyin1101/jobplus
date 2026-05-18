-- JobPlus 初始化数据 - 完整版（覆盖所有查询条件）

-- ============================================
-- 1. 用户数据（3种角色）
-- ============================================

-- 管理员用户 (密码: admin123)
INSERT INTO users (username, password, email, phone, real_name, role, status, created_at, updated_at) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EO', 'admin@jobplus.com', '13800138000', '管理员', 'ADMIN', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 求职者用户 (密码: user123)
INSERT INTO users (username, password, email, phone, real_name, role, status, created_at, updated_at) VALUES
('jobseeker', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EO', 'jobseeker@jobplus.com', '13800138001', '张三', 'JOB_SEEKER', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 招聘方用户 (密码: user123)
INSERT INTO users (username, password, email, phone, real_name, role, status, created_at, updated_at) VALUES
('employer', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EO', 'employer@jobplus.com', '13800138002', '李四', 'EMPLOYER', 'ACTIVE', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ============================================
-- 2. 公司数据（覆盖多个城市、行业、规模）
-- ============================================

INSERT INTO companies (name, description, industry, scale, website, address, city, logo, user_id, created_at, updated_at) VALUES
('阿里巴巴', '全球领先的电子商务公司', '互联网/电商', '10000人以上', 'https://www.alibaba.com', '杭州市余杭区文一西路969号', '杭州', '/images/company/alibaba.png', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO companies (name, description, industry, scale, website, address, city, logo, user_id, created_at, updated_at) VALUES
('腾讯科技', '中国领先的互联网增值服务提供商', '互联网/游戏', '10000人以上', 'https://www.tencent.com', '深圳市南山区科技园', '深圳', '/images/company/tencent.png', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO companies (name, description, industry, scale, website, address, city, logo, user_id, created_at, updated_at) VALUES
('字节跳动', '全球领先的移动互联网公司', '互联网/媒体', '10000人以上', 'https://www.bytedance.com', '北京市海淀区中关村', '北京', '/images/company/bytedance.png', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO companies (name, description, industry, scale, website, address, city, logo, user_id, created_at, updated_at) VALUES
('美团点评', '中国领先的生活服务电商平台', '互联网/本地生活', '10000人以上', 'https://www.meituan.com', '北京市朝阳区望京东路', '北京', '/images/company/meituan.png', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO companies (name, description, industry, scale, website, address, city, logo, user_id, created_at, updated_at) VALUES
('京东集团', '中国领先的自营式电商企业', '互联网/电商', '10000人以上', 'https://www.jd.com', '北京市亦庄经济技术开发区', '北京', '/images/company/jd.png', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO companies (name, description, industry, scale, website, address, city, logo, user_id, created_at, updated_at) VALUES
('华为技术', '全球领先的ICT基础设施和智能终端提供商', '通信/硬件', '10000人以上', 'https://www.huawei.com', '深圳市龙岗区坂田华为基地', '深圳', '/images/company/huawei.png', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO companies (name, description, industry, scale, website, address, city, logo, user_id, created_at, updated_at) VALUES
('小红书', '中国领先的生活方式分享平台', '互联网/社交媒体', '1000-9999人', 'https://www.xiaohongshu.com', '上海市黄浦区新天地', '上海', '/images/company/xiaohongshu.png', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO companies (name, description, industry, scale, website, address, city, logo, user_id, created_at, updated_at) VALUES
('网易公司', '中国领先的互联网技术公司', '互联网/游戏', '5000-10000人', 'https://www.163.com', '广州市天河区科韵路', '广州', '/images/company/netease.png', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO companies (name, description, industry, scale, website, address, city, logo, user_id, created_at, updated_at) VALUES
('滴滴出行', '中国领先的出行平台', '互联网/出行', '5000-10000人', 'https://www.didiglobal.com', '北京市海淀区上地西路', '北京', '/images/company/didi.png', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO companies (name, description, industry, scale, website, address, city, logo, user_id, created_at, updated_at) VALUES
('小米科技', '以手机、智能硬件和IoT平台为核心的互联网公司', '互联网/硬件', '10000人以上', 'https://www.mi.com', '北京市海淀区清河中街', '北京', '/images/company/xiaomi.png', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ============================================
-- 3. 职位数据（覆盖所有查询维度）
-- ============================================

-- 3.1 技术开发类 - 各城市、各经验段
INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('高级Java架构师', '技术开发', '负责系统架构设计和技术选型', '1. 5年以上Java开发经验
2. 精通分布式系统设计
3. 有大型项目架构经验', 35000.00, 50000.00, '35K-50K', '全职', '5-10年', '本科', '杭州', '杭州市余杭区', 1, 3, 'ACTIVE', '2024-12-31', 200, 15, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('Java开发工程师', '技术开发', '负责公司核心系统的开发和维护', '1. 精通Java编程
2. 熟悉Spring框架
3. 有3年以上开发经验', 15000.00, 25000.00, '15K-25K', '全职', '3-5年', '本科', '杭州', '杭州市余杭区', 1, 3, 'ACTIVE', '2024-12-31', 100, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('初级Java开发', '技术开发', '参与系统开发和维护工作', '1. 熟悉Java基础
2. 了解Spring Boot
3. 有项目经验优先', 8000.00, 15000.00, '8K-15K', '全职', '1-3年', '大专', '杭州', '杭州市余杭区', 1, 3, 'ACTIVE', '2024-12-31', 80, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('Java开发实习生', '技术开发', '面向应届生的Java开发岗位', '1. 计算机相关专业
2. 熟悉Java基础
3. 有学习热情', 6000.00, 10000.00, '6K-10K', '全职', '应届生', '本科', '杭州', '杭州市余杭区', 1, 3, 'ACTIVE', '2024-12-31', 50, 10, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('资深前端工程师', '技术开发', '负责前端架构和性能优化', '1. 5年以上前端经验
2. 精通Vue/React
3. 有团队管理经验', 25000.00, 40000.00, '25K-40K', '全职', '5-10年', '本科', '深圳', '深圳市南山区', 2, 3, 'ACTIVE', '2024-12-31', 150, 12, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('前端开发工程师', '技术开发', '负责Web前端开发', '1. 精通HTML/CSS/JavaScript
2. 熟悉Vue或React
3. 有2年以上经验', 12000.00, 20000.00, '12K-20K', '全职', '1-3年', '本科', '深圳', '深圳市南山区', 2, 3, 'ACTIVE', '2024-12-31', 80, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('前端开发实习生', '技术开发', '招聘前端实习生', '1. 熟悉HTML/CSS/JS
2. 了解Vue或React
3. 2024届应届生', 7000.00, 10000.00, '7K-10K', '全职', '应届生', '本科', '深圳', '深圳市南山区', 2, 3, 'ACTIVE', '2024-12-31', 45, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('Python后端工程师', '技术开发', '负责后端服务开发', '1. 精通Python
2. 熟悉Django/Flask
3. 有3年以上经验', 18000.00, 30000.00, '18K-30K', '全职', '3-5年', '本科', '北京', '北京市海淀区', 3, 3, 'ACTIVE', '2024-12-31', 90, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('Go语言开发', '技术开发', '负责高性能后端服务', '1. 精通Go语言
2. 熟悉微服务架构
3. 有2年以上经验', 20000.00, 35000.00, '20K-35K', '全职', '3-5年', '本科', '上海', '上海市黄浦区', 7, 3, 'ACTIVE', '2024-12-31', 70, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('C++开发工程师', '技术开发', '负责底层系统开发', '1. 精通C++
2. 熟悉Linux系统
3. 有3年以上经验', 22000.00, 38000.00, '22K-38K', '全职', '3-5年', '本科', '深圳', '深圳市龙岗区', 6, 3, 'ACTIVE', '2024-12-31', 60, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 3.2 产品类 - 各城市、各经验段
INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('高级产品经理', '产品', '负责核心产品规划和团队管理', '1. 5年以上产品经验
2. 有成功产品案例
3. 优秀的领导力', 30000.00, 50000.00, '30K-50K', '全职', '5-10年', '本科', '北京', '北京市海淀区', 3, 3, 'ACTIVE', '2024-12-31', 180, 10, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('产品经理', '产品', '负责产品规划和需求分析', '1. 有3年以上产品经验
2. 熟悉互联网产品设计
3. 良好的沟通能力', 18000.00, 30000.00, '18K-30K', '全职', '3-5年', '本科', '北京', '北京市海淀区', 3, 3, 'ACTIVE', '2024-12-31', 120, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('产品助理', '产品', '面向应届毕业生的产品岗位', '1. 本科及以上学历
2. 对产品有热情
3. 良好的逻辑思维', 9000.00, 14000.00, '9K-14K', '全职', '应届生', '本科', '北京', '北京市海淀区', 3, 3, 'ACTIVE', '2024-12-31', 60, 12, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('数据产品经理', '产品', '负责数据产品规划和设计', '1. 3年以上产品经验
2. 熟悉数据分析
3. 有数据产品经验', 25000.00, 40000.00, '25K-40K', '全职', '3-5年', '本科', '上海', '上海市黄浦区', 7, 3, 'ACTIVE', '2024-12-31', 85, 7, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 3.3 设计类
INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('设计总监', '设计', '负责设计团队管理和设计体系搭建', '1. 8年以上设计经验
2. 有团队管理经验
3. 优秀的设计能力', 35000.00, 55000.00, '35K-55K', '全职', '5-10年', '本科', '北京', '北京市朝阳区', 4, 3, 'ACTIVE', '2024-12-31', 120, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('UI设计师', '设计', '负责产品界面设计', '1. 精通设计工具
2. 有良好的审美
3. 有2年以上经验', 10000.00, 18000.00, '10K-18K', '全职', '1-3年', '本科', '杭州', '杭州市余杭区', 1, 3, 'ACTIVE', '2024-12-31', 60, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('UX设计师', '设计', '负责用户体验设计', '1. 熟悉UX设计方法
2. 有用户研究经验
3. 良好的沟通能力', 15000.00, 25000.00, '15K-25K', '全职', '3-5年', '本科', '深圳', '深圳市南山区', 2, 3, 'ACTIVE', '2024-12-31', 70, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('视觉设计师', '设计', '负责视觉设计和创意工作', '1. 精通PS/AI
2. 有创意能力
3. 1年以上经验', 8000.00, 15000.00, '8K-15K', '全职', '1-3年', '大专', '广州', '广州市天河区', 8, 3, 'ACTIVE', '2024-12-31', 50, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 3.4 数据类
INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('数据科学家', '数据', '负责机器学习模型开发', '1. 精通机器学习算法
2. 有深度学习经验
3. 硕士及以上学历', 35000.00, 60000.00, '35K-60K', '全职', '5-10年', '硕士', '北京', '北京市海淀区', 3, 3, 'ACTIVE', '2024-12-31', 200, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('数据分析师', '数据', '负责业务数据分析', '1. 精通SQL
2. 熟悉Python/R
3. 有分析经验', 15000.00, 25000.00, '15K-25K', '全职', '1-3年', '本科', '北京', '北京市海淀区', 3, 3, 'ACTIVE', '2024-12-31', 90, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('数据工程师', '数据', '负责数据平台建设', '1. 精通大数据技术
2. 熟悉Hadoop/Spark
3. 有3年以上经验', 20000.00, 35000.00, '20K-35K', '全职', '3-5年', '本科', '上海', '上海市黄浦区', 7, 3, 'ACTIVE', '2024-12-31', 80, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 3.5 运营类
INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('运营总监', '运营', '负责运营团队管理和策略制定', '1. 8年以上运营经验
2. 有团队管理经验
3. 优秀的数据分析能力', 30000.00, 50000.00, '30K-50K', '全职', '5-10年', '本科', '北京', '北京市朝阳区', 4, 3, 'ACTIVE', '2024-12-31', 100, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('运营经理', '运营', '负责产品运营工作', '1. 5年以上运营经验
2. 熟悉用户运营
3. 数据敏感', 20000.00, 35000.00, '20K-35K', '全职', '3-5年', '本科', '上海', '上海市黄浦区', 7, 3, 'ACTIVE', '2024-12-31', 75, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('新媒体运营', '运营', '负责新媒体内容运营', '1. 熟悉社交媒体
2. 有创意能力
3. 1年以上经验', 8000.00, 15000.00, '8K-15K', '全职', '1-3年', '大专', '上海', '上海市黄浦区', 7, 3, 'ACTIVE', '2024-12-31', 60, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('运营专员', '运营', '招聘运营专员', '1. 2024届毕业生
2. 熟悉社交媒体
3. 善于沟通', 6000.00, 9000.00, '6K-9K', '全职', '应届生', '本科', '上海', '上海市浦东新区', 1, 3, 'ACTIVE', '2024-12-31', 40, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 3.6 市场/销售类
INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('市场总监', '市场', '负责市场战略制定和团队管理', '1. 8年以上市场经验
2. 有成功案例
3. 优秀的领导力', 35000.00, 60000.00, '35K-60K', '全职', '5-10年', '本科', '北京', '北京市朝阳区', 4, 3, 'ACTIVE', '2024-12-31', 90, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('市场营销经理', '市场', '负责市场营销活动策划', '1. 5年以上市场经验
2. 熟悉数字营销
3. 创意能力强', 18000.00, 30000.00, '18K-30K', '全职', '3-5年', '本科', '广州', '广州市天河区', 8, 3, 'ACTIVE', '2024-12-31', 65, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('销售经理', '销售', '负责销售团队管理和业绩达成', '1. 5年以上销售经验
2. 有团队管理经验
3. 优秀的沟通能力', 20000.00, 40000.00, '20K-40K+提成', '全职', '3-5年', '大专', '深圳', '深圳市南山区', 2, 3, 'ACTIVE', '2024-12-31', 70, 7, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 3.7 测试/运维类
INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('测试开发工程师', '测试', '负责自动化测试框架开发', '1. 精通自动化测试
2. 熟悉Python/Java
3. 有3年以上经验', 18000.00, 30000.00, '18K-30K', '全职', '3-5年', '本科', '杭州', '杭州市余杭区', 1, 3, 'ACTIVE', '2024-12-31', 55, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('运维工程师', '运维', '负责系统运维和稳定性保障', '1. 熟悉Linux系统
2. 了解Docker/K8s
3. 有2年以上经验', 12000.00, 20000.00, '12K-20K', '全职', '1-3年', '大专', '北京', '北京市海淀区', 5, 3, 'ACTIVE', '2024-12-31', 50, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('DevOps工程师', '运维', '负责CI/CD流程和自动化部署', '1. 熟悉Jenkins/GitLab CI
2. 了解云原生技术
3. 有3年以上经验', 20000.00, 35000.00, '20K-35K', '全职', '3-5年', '本科', '上海', '上海市黄浦区', 7, 3, 'ACTIVE', '2024-12-31', 60, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 3.8 职能类
INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('HRBP', '职能', '负责业务团队人力资源支持', '1. 5年以上HR经验
2. 熟悉互联网业务
3. 良好的沟通能力', 15000.00, 25000.00, '15K-25K', '全职', '3-5年', '本科', '北京', '北京市朝阳区', 4, 3, 'ACTIVE', '2024-12-31', 45, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('财务经理', '职能', '负责财务管理和报表分析', '1. 5年以上财务经验
2. 有CPA/中级职称
3. 熟悉互联网财务', 20000.00, 35000.00, '20K-35K', '全职', '3-5年', '本科', '上海', '上海市黄浦区', 7, 3, 'ACTIVE', '2024-12-31', 40, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 3.9 不同学历要求的职位
INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('算法工程师（博士）', '技术开发', '负责核心算法研究和开发', '1. 计算机/数学博士
2. 精通机器学习
3. 有顶会论文', 40000.00, 70000.00, '40K-70K', '全职', '应届生', '博士', '北京', '北京市海淀区', 3, 3, 'ACTIVE', '2024-12-31', 150, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO jobs (title, category, description, requirements, min_salary, max_salary, salary_range, work_type, experience, education, city, address, company_id, user_id, status, deadline, view_count, apply_count, created_at, updated_at) VALUES
('技术支持工程师', '技术支持', '负责客户技术支持', '1. 大专及以上学历
2. 良好的沟通能力
3. 有服务意识', 6000.00, 10000.00, '6K-10K', '全职', '应届生', '大专', '广州', '广州市天河区', 8, 3, 'ACTIVE', '2024-12-31', 35, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ============================================
-- 4. 简历数据（覆盖各经验段、各城市）
-- ============================================

INSERT INTO resumes (title, user_id, real_name, gender, birth_date, phone, email, address, city, work_experience, education, school, major, self_evaluation, work_history, project_experience, skills, expected_position, expected_city, expected_salary, status, is_default, created_at, updated_at) VALUES
('张三的简历', 2, '张三', '男', '1995-05-15', '13800138001', 'jobseeker@jobplus.com', '北京市朝阳区', '北京', '3-5年', '本科', '北京大学', '计算机科学', '热爱编程，有3年Java开发经验', '2019-2022 某互联网公司 Java开发工程师', '参与开发电商系统，负责订单模块', 'Java, Spring, MySQL, Redis', 'Java开发工程师', '北京', '20K-30K', 'PUBLIC', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO resumes (title, user_id, real_name, gender, birth_date, phone, email, address, city, work_experience, education, school, major, self_evaluation, work_history, project_experience, skills, expected_position, expected_city, expected_salary, status, is_default, created_at, updated_at) VALUES
('李四的简历', 2, '李四', '女', '2002-03-10', '13800138002', 'jobseeker2@jobplus.com', '杭州市西湖区', '杭州', '应届生', '本科', '浙江大学', '软件工程', '2024届应届生，熟悉Java和Python', '无', '毕业设计：基于Spring Boot的电商系统', 'Java, Python, MySQL, Spring Boot', 'Java开发工程师', '杭州', '8K-12K', 'PUBLIC', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO resumes (title, user_id, real_name, gender, birth_date, phone, email, address, city, work_experience, education, school, major, self_evaluation, work_history, project_experience, skills, expected_position, expected_city, expected_salary, status, is_default, created_at, updated_at) VALUES
('王五的简历', 2, '王五', '男', '1992-08-20', '13800138003', 'jobseeker3@jobplus.com', '深圳市南山区', '深圳', '5-10年', '硕士', '清华大学', '计算机技术', '8年后端开发经验，精通分布式系统', '2015-2023 某大厂 高级Java工程师', '主导设计千万级用户系统架构', 'Java, Spring Cloud, Kafka, Redis, K8s', '架构师/技术专家', '深圳', '40K-60K', 'PUBLIC', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO resumes (title, user_id, real_name, gender, birth_date, phone, email, address, city, work_experience, education, school, major, self_evaluation, work_history, project_experience, skills, expected_position, expected_city, expected_salary, status, is_default, created_at, updated_at) VALUES
('赵六的简历', 2, '赵六', '女', '1998-12-05', '13800138004', 'jobseeker4@jobplus.com', '上海市浦东新区', '上海', '1-3年', '本科', '复旦大学', '信息管理与信息系统', '2年前端开发经验，熟悉Vue生态', '2021-2023 某创业公司 前端工程师', '开发企业官网和管理后台', 'Vue, React, TypeScript, Node.js', '前端开发工程师', '上海', '15K-25K', 'PUBLIC', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO resumes (title, user_id, real_name, gender, birth_date, phone, email, address, city, work_experience, education, school, major, self_evaluation, work_history, project_experience, skills, expected_position, expected_city, expected_salary, status, is_default, created_at, updated_at) VALUES
('钱七的简历', 2, '钱七', '男', '2000-06-18', '13800138005', 'jobseeker5@jobplus.com', '广州市天河区', '广州', '应届生', '大专', '广东工业大学', '计算机网络', '2024届毕业生，有实习经验', '2023 某软件公司 测试实习生', '参与功能测试和自动化测试脚本编写', 'Python, Selenium, JMeter, 功能测试', '测试工程师', '广州', '6K-10K', 'PUBLIC', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO resumes (title, user_id, real_name, gender, birth_date, phone, email, address, city, work_experience, education, school, major, self_evaluation, work_history, project_experience, skills, expected_position, expected_city, expected_salary, status, is_default, created_at, updated_at) VALUES
('孙八的简历', 2, '孙八', '女', '1993-04-22', '13800138006', 'jobseeker6@jobplus.com', '北京市海淀区', '北京', '5-10年', '硕士', '北京航空航天大学', '软件工程', '6年产品经理经验，主导多个成功产品', '2017-2023 某互联网公司 产品经理', '主导DAU千万级产品从0到1', '产品设计, 用户研究, 数据分析, 项目管理', '高级产品经理', '北京', '30K-50K', 'PUBLIC', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO resumes (title, user_id, real_name, gender, birth_date, phone, email, address, city, work_experience, education, school, major, self_evaluation, work_history, project_experience, skills, expected_position, expected_city, expected_salary, status, is_default, created_at, updated_at) VALUES
('周九的简历', 2, '周九', '男', '1996-09-30', '13800138007', 'jobseeker7@jobplus.com', '成都市高新区', '成都', '3-5年', '本科', '电子科技大学', '通信工程', '4年运维经验，熟悉云原生技术栈', '2019-2023 某云服务商 DevOps工程师', '搭建公司CI/CD流程和监控体系', 'Linux, Docker, K8s, Jenkins, Prometheus', 'DevOps工程师', '成都', '20K-35K', 'PUBLIC', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO resumes (title, user_id, real_name, gender, birth_date, phone, email, address, city, work_experience, education, school, major, self_evaluation, work_history, project_experience, skills, expected_position, expected_city, expected_salary, status, is_default, created_at, updated_at) VALUES
('吴十的简历', 2, '吴十', '女', '1999-11-08', '13800138008', 'jobseeker8@jobplus.com', '武汉市洪山区', '武汉', '1-3年', '本科', '武汉大学', '视觉传达设计', '2年UI设计经验，擅长移动端设计', '2021-2023 某设计公司 UI设计师', '设计多个APP和Web产品界面', 'Figma, Sketch, PS, AI, 动效设计', 'UI/UX设计师', '武汉', '12K-20K', 'PUBLIC', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ============================================
-- 5. 求职申请数据
-- ============================================

INSERT INTO job_applications (job_id, resume_id, user_id, status, cover_letter, created_at, updated_at) VALUES
(1, 1, 2, 'PENDING', '我对这个职位非常感兴趣，希望能有机会面试。', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO job_applications (job_id, resume_id, user_id, status, cover_letter, created_at, updated_at) VALUES
(3, 1, 2, 'REVIEWING', '我有丰富的Java开发经验，希望能加入贵公司。', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO job_applications (job_id, resume_id, user_id, status, cover_letter, created_at, updated_at) VALUES
(6, 2, 2, 'PENDING', '我是2024届应届生，对前端开发充满热情。', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO job_applications (job_id, resume_id, user_id, status, cover_letter, created_at, updated_at) VALUES
(10, 3, 2, 'ACCEPTED', '我有8年后端经验，希望能担任架构师职位。', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO job_applications (job_id, resume_id, user_id, status, cover_letter, created_at, updated_at) VALUES
(12, 4, 2, 'REJECTED', '希望能有机会加入贵公司。', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
