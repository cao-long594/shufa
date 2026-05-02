/*
 Navicat Premium Data Transfer

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 80011
 Source Host           : localhost:3306
 Source Schema         : shufa_db

 Target Server Type    : MySQL
 Target Server Version : 80011
 File Encoding         : 65001

 Date: 02/12/2025 11:34:53
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for banner
-- ----------------------------
DROP TABLE IF EXISTS `banner`;
CREATE TABLE `banner`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '轮播图ID',
  `image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '图片地址',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '标题',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '描述',
  `link` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '跳转链接',
  `sort` int(11) NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint(4) NULL DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '轮播图表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of banner
-- ----------------------------
INSERT INTO `banner` VALUES (1, '/uploads/banner/2025/12/02/fd2529cafb854deeb28801b9209a491b.png', '墨韵千年·书法艺术展', '探索中华书法之美', '/detail/1', 1, 1, '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `banner` VALUES (2, '/uploads/banner/2025/12/02/a889c16348fd4d9c9d2842ab44201344.png', '名家真迹·经典传承', '品鉴历代书法大师杰作', '/detail/2', 2, 1, '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `banner` VALUES (3, '/uploads/banner/2025/12/02/5fa470483de649ce818e3ac40bbe7257.png', '笔墨丹青·翰墨飘香', '感受传统文化魅力', '/detail/3', 3, 1, '2025-12-01 16:38:43', '2025-12-01 16:38:43');

-- ----------------------------
-- Table structure for calligrapher
-- ----------------------------
DROP TABLE IF EXISTS `calligrapher`;
CREATE TABLE `calligrapher`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '书法家ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '姓名',
  `dynasty` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '朝代',
  `birth_year` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '出生年份',
  `death_year` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '逝世年份',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '称号',
  `styles` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '擅长书体，逗号分隔',
  `introduction` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '简介',
  `achievements` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '主要成就，JSON格式',
  `quote` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '名言',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '书法家表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of calligrapher
-- ----------------------------
INSERT INTO `calligrapher` VALUES (1, '王羲之', '东晋', '303年', '361年', '/uploads/avatar/2025/12/02/a9db559b71434009aceb42b18f675292.png', '书圣', '行书,楷书,草书', '王羲之，字逸少，琅琊临沂人，东晋时期著名书法家，有\"书圣\"之称。其书法兼善隶、草、楷、行各体，精研体势，心摹手追，广采众长，备精诸体，冶于一炉，摆脱了汉魏笔风，自成一家，影响深远。', '[\"被后世尊称为\\\"书圣\\\"\",\"《兰亭集序》被誉为\\\"天下第一行书\\\"\",\"开创了妍美流便的书风\",\"对后世书法发展影响深远\"]', '飘若浮云，矫若惊龙', '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `calligrapher` VALUES (2, '颜真卿', '唐代', '709年', '784年', '/uploads/avatar/2025/12/02/f72e7361e4bd4716bfbd1000a5fa5e64.png', '颜鲁公', '楷书,行书', '颜真卿，字清臣，京兆万年人，唐代著名书法家、政治家。其书法初学褚遂良，后从张旭得笔法，创\"颜体\"楷书，与柳公权并称\"颜柳\"，有\"颜筋柳骨\"之誉。', '[\"创立\\\"颜体\\\"楷书，影响深远\",\"《祭侄文稿》被誉为\\\"天下第二行书\\\"\",\"《多宝塔碑》为楷书经典\",\"与柳公权并称\\\"颜柳\\\"\"]', '学书当学颜', '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `calligrapher` VALUES (3, '苏轼', '北宋', '1037年', '1101年', '/uploads/avatar/2025/12/02/5d3dc186c5dc47c3bc11b99d7b6d2448.png', '东坡居士', '行书,楷书', '苏轼，字子瞻，号东坡居士，眉州眉山人，北宋著名文学家、书法家、画家。其书法与黄庭坚、米芾、蔡襄并称\"宋四家\"，擅长行书、楷书，取法李邕、徐浩、颜真卿等，而能自创新意。', '[\"与黄庭坚、米芾、蔡襄并称\\\"宋四家\\\"\",\"《寒食帖》被誉为\\\"天下第三行书\\\"\",\"诗书画三绝\",\"开创豪放派词风\"]', '我书意造本无法，点画信手烦推求', '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `calligrapher` VALUES (4, '欧阳询', '唐代', '557年', '641年', '/uploads/avatar/2025/12/02/6b5a0c451fab469a894dd1175dce3119.png', '欧阳率更', '楷书,行书', '欧阳询，字信本，潭州临湘人，唐代著名书法家。其书法成就以楷书为最，笔力险劲，结构独异，后人称为\"欧体\"，与颜真卿、柳公权、赵孟頫并称\"楷书四大家\"。', '[\"与颜真卿、柳公权、赵孟頫并称\\\"楷书四大家\\\"\",\"《九成宫醴泉铭》被誉为\\\"楷书之极则\\\"\",\"创立\\\"欧体\\\"楷书\",\"对唐代楷书发展贡献巨大\"]', '险劲瘦硬，法度森严', '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `calligrapher` VALUES (5, '柳公权', '唐代', '778年', '865年', '/uploads/avatar/2025/12/02/eb0f77d82224425cb8693a20aede80a1.png', '柳少师', '楷书', '柳公权，字诚悬，京兆华原人，唐代著名书法家。其书法以楷书著称，初学王羲之，后遍阅近代书法，学颜真卿而能自出新意，创\"柳体\"，与颜真卿并称\"颜柳\"。', '[\"与颜真卿并称\\\"颜柳\\\"，有\\\"颜筋柳骨\\\"之誉\",\"《玄秘塔碑》为柳体代表作\",\"创立\\\"柳体\\\"楷书\",\"唐代楷书集大成者\"]', '心正则笔正', '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `calligrapher` VALUES (6, '怀素', '唐代', '737年', '799年', '/uploads/avatar/2025/12/02/c5e97ad2516a46a18dd83d087150da76.png', '草圣', '草书', '怀素，字藏真，俗姓钱，永州零陵人，唐代著名书法家，以\"狂草\"名世。其草书与张旭齐名，合称\"颠张狂素\"。怀素草书笔法瘦劲，飞动自然，如骤雨旋风，随手万变。', '[\"与张旭并称\\\"颠张狂素\\\"\",\"《自叙帖》被誉为\\\"天下第一草书\\\"\",\"狂草艺术的巅峰代表\",\"对后世草书影响深远\"]', '醉来信手两三行，醒后却书书不得', '2025-12-01 16:38:43', '2025-12-01 16:38:43');

-- ----------------------------
-- Table structure for calligraphy_history
-- ----------------------------
DROP TABLE IF EXISTS `calligraphy_history`;
CREATE TABLE `calligraphy_history`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `dynasty` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '朝代',
  `period` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '时期',
  `scripts` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '主要书体，逗号分隔',
  `features` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '特点描述',
  `representatives` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '代表人物，逗号分隔',
  `sort` int(11) NULL DEFAULT 0 COMMENT '排序',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '书法历史朝代表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of calligraphy_history
-- ----------------------------
INSERT INTO `calligraphy_history` VALUES (1, '先秦', '约前1600年-前221年', '甲骨文,金文,大篆', '甲骨文是中国最早的成熟文字，刻于龟甲兽骨之上，笔画瘦硬挺拔。金文铸于青铜器上，笔画圆润浑厚。大篆字形繁复，结构严谨。', '史籀', 1, '2025-12-01 16:38:43');
INSERT INTO `calligraphy_history` VALUES (2, '秦代', '前221年-前207年', '小篆,隶书', '秦始皇统一文字，李斯创制小篆，字形匀称整齐，笔画圆转流畅。同时隶书开始萌芽，为汉代隶书的成熟奠定基础。', '李斯', 2, '2025-12-01 16:38:43');
INSERT INTO `calligraphy_history` VALUES (3, '汉代', '前206年-220年', '隶书,草书,楷书萌芽', '隶书达到鼎盛，笔画有明显的波磔，蚕头燕尾。草书逐渐形成，章草规范整齐。楷书开始萌芽发展。', '蔡邕,张芝,钟繇', 3, '2025-12-01 16:38:43');
INSERT INTO `calligraphy_history` VALUES (4, '魏晋南北朝', '220年-589年', '楷书,行书,草书', '书法艺术自觉时代，楷书、行书、草书全面成熟。书法从实用走向艺术，追求个性表达，风格多样。', '王羲之,王献之,钟繇', 4, '2025-12-01 16:38:43');
INSERT INTO `calligraphy_history` VALUES (5, '隋唐', '581年-907年', '楷书,行书,草书', '楷书发展到巅峰，法度严谨，出现\"楷书四大家\"中的欧、颜、柳。草书狂放不羁，张旭、怀素将草书推向极致。', '欧阳询,颜真卿,柳公权,张旭,怀素', 5, '2025-12-01 16:38:43');
INSERT INTO `calligraphy_history` VALUES (6, '宋代', '960年-1279年', '行书,楷书', '崇尚意趣，追求个性。\"宋四家\"苏黄米蔡各具特色，强调书法的文人气质和情感表达。', '苏轼,黄庭坚,米芾,蔡襄', 6, '2025-12-01 16:38:43');
INSERT INTO `calligraphy_history` VALUES (7, '元代', '1271年-1368年', '楷书,行书', '复古之风盛行，赵孟頫倡导回归晋唐，书风秀美圆润，对后世影响深远。', '赵孟頫,鲜于枢', 7, '2025-12-01 16:38:43');
INSERT INTO `calligraphy_history` VALUES (8, '明清', '1368年-1912年', '各体兼备', '明代台阁体盛行，清代碑学兴起，书法家开始从金石碑刻中汲取营养，篆隶复兴，风格雄强朴拙。', '董其昌,王铎,邓石如,何绍基', 8, '2025-12-01 16:38:43');

-- ----------------------------
-- Table structure for calligraphy_work
-- ----------------------------
DROP TABLE IF EXISTS `calligraphy_work`;
CREATE TABLE `calligraphy_work`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '作品ID',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '作品名称',
  `author` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '作者',
  `calligrapher_id` int(11) NULL DEFAULT NULL COMMENT '书法家ID',
  `dynasty` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '朝代',
  `style` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '书体：楷书、行书、草书、隶书、篆书',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '作品描述',
  `image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '作品图片',
  `thumbnail` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '缩略图',
  `create_year` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创作年代',
  `collect_count` int(11) NULL DEFAULT 0 COMMENT '收藏数',
  `view_count` int(11) NULL DEFAULT 0 COMMENT '浏览数',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_calligrapher_id`(`calligrapher_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '书法作品表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of calligraphy_work
-- ----------------------------
INSERT INTO `calligraphy_work` VALUES (1, '兰亭集序', '王羲之', 1, '东晋', '行书', '《兰亭集序》是中国晋代书法家王羲之所作，被誉为\"天下第一行书\"。此作品笔法精妙，气韵生动，是中国书法艺术的巅峰之作。', '/uploads/work/2025/12/02/3fe7fdb8283d434a8bd4fec93050a133.png', '/uploads/work/2025/12/02/3fe7fdb8283d434a8bd4fec93050a133.png', '公元353年', 2855, 15682, '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `calligraphy_work` VALUES (2, '祭侄文稿', '颜真卿', 2, '唐代', '行书', '《祭侄文稿》是唐代书法家颜真卿为祭奠侄子颜季明所写的祭文草稿，被誉为\"天下第二行书\"，情感真挚，笔力雄浑。', '/uploads/work/2025/12/02/6a0e742665ef4a3ab204d8d2f8dfde11.png', '/uploads/work/2025/12/02/6a0e742665ef4a3ab204d8d2f8dfde11.png', '公元758年', 1922, 12456, '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `calligraphy_work` VALUES (3, '寒食帖', '苏轼', 3, '北宋', '行书', '《寒食帖》是苏轼被贬黄州第三年寒食节所作，被誉为\"天下第三行书\"，诗书合一，意境深远。', '/uploads/work/2025/12/02/b370f8e1bce349b789795d6ab0fb29ae.png', '/uploads/work/2025/12/02/b370f8e1bce349b789795d6ab0fb29ae.png', '公元1082年', 1755, 10892, '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `calligraphy_work` VALUES (4, '九成宫醴泉铭', '欧阳询', 4, '唐代', '楷书', '《九成宫醴泉铭》是欧阳询的楷书代表作，结构严谨，法度森严，被誉为\"楷书之极则\"。', '/uploads/work/2025/12/02/de83feb7e06646e39b5eaf3ee5686a3a.png', '/uploads/work/2025/12/02/de83feb7e06646e39b5eaf3ee5686a3a.png', '公元632年', 1534, 9877, '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `calligraphy_work` VALUES (5, '多宝塔碑', '颜真卿', 2, '唐代', '楷书', '《多宝塔碑》是颜真卿44岁时所书，是其早期楷书代表作，端庄雄伟，气势磅礴。', '/uploads/work/2025/12/02/101bd47c8167477fab7bad2672eb569e.png', '/uploads/work/2025/12/02/101bd47c8167477fab7bad2672eb569e.png', '公元752年', 1423, 8765, '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `calligraphy_work` VALUES (6, '玄秘塔碑', '柳公权', 5, '唐代', '楷书', '《玄秘塔碑》是柳公权的楷书代表作，骨力遒劲，结构严整，与颜真卿并称\"颜筋柳骨\"。', '/uploads/work/2025/12/02/fee6ccb8dae445a3b3457b506b1636a5.png', '/uploads/work/2025/12/02/fee6ccb8dae445a3b3457b506b1636a5.png', '公元841年', 1298, 7654, '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `calligraphy_work` VALUES (7, '草书千字文', '怀素', 6, '唐代', '草书', '怀素的《草书千字文》笔走龙蛇，气势奔放，是狂草艺术的巅峰之作。', '/uploads/work/2025/12/02/8069989a59d74359acb46f633ec0835a.png', '/uploads/work/2025/12/02/8069989a59d74359acb46f633ec0835a.png', '公元799年', 1187, 6543, '2025-12-01 16:38:43', '2025-12-01 16:38:43');
INSERT INTO `calligraphy_work` VALUES (8, '自叙帖', '怀素', 6, '唐代', '草书', '《自叙帖》是怀素草书的代表作，通篇气势磅礴，一气呵成，被誉为\"天下第一草书\"。', '/uploads/work/2025/12/02/28fcf77639c64854bdc8a276767c7c6c.png', '/uploads/work/2025/12/02/28fcf77639c64854bdc8a276767c7c6c.png', '公元777年', 1456, 8901, '2025-12-01 16:38:43', '2025-12-01 16:38:43');

-- ----------------------------
-- Table structure for forum_category
-- ----------------------------
DROP TABLE IF EXISTS `forum_category`;
CREATE TABLE `forum_category`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `sort` int(11) NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint(4) NULL DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '论坛分类表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of forum_category
-- ----------------------------
INSERT INTO `forum_category` VALUES (1, '书法入门', 1, 1, '2025-12-01 16:38:43');
INSERT INTO `forum_category` VALUES (2, '学习心得', 2, 1, '2025-12-01 16:38:43');
INSERT INTO `forum_category` VALUES (3, '作品赏析', 3, 1, '2025-12-01 16:38:43');
INSERT INTO `forum_category` VALUES (4, '工具技巧', 4, 1, '2025-12-01 16:38:43');
INSERT INTO `forum_category` VALUES (5, '书法文化', 5, 1, '2025-12-01 16:38:43');

-- ----------------------------
-- Table structure for forum_comment
-- ----------------------------
DROP TABLE IF EXISTS `forum_comment`;
CREATE TABLE `forum_comment`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '评论ID',
  `post_id` int(11) NOT NULL COMMENT '帖子ID',
  `user_id` int(11) NOT NULL COMMENT '评论用户ID',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '评论内容',
  `like_count` int(11) NULL DEFAULT 0 COMMENT '点赞数',
  `status` tinyint(4) NULL DEFAULT 1 COMMENT '状态：0-删除，1-正常',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_post_id`(`post_id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '论坛评论表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of forum_comment
-- ----------------------------
INSERT INTO `forum_comment` VALUES (1, 1, 3, '建议从楷书入门，可以先练习颜真卿的《多宝塔碑》，结构端正，适合初学者。', 12, 1, '2024-01-15 15:00:00');
INSERT INTO `forum_comment` VALUES (2, 1, 4, '我也是初学者，目前在练欧阳询的《九成宫》，感觉很有收获。', 8, 1, '2024-01-15 16:30:00');
INSERT INTO `forum_comment` VALUES (3, 1, 5, '楷书是基础，练好楷书再学其他字体会事半功倍。推荐田英章老师的楷书教程。', 15, 1, '2024-01-15 18:00:00');
INSERT INTO `forum_comment` VALUES (4, 2, 2, '写得很好！临摹确实需要耐心，三个月能有这样的进步很不错了。', 6, 1, '2024-01-14 11:00:00');
INSERT INTO `forum_comment` VALUES (5, 2, 6, '请问你用的是什么毛笔和宣纸？想参考一下。', 3, 1, '2024-01-14 12:30:00');
INSERT INTO `forum_comment` VALUES (6, 3, 3, '分析得很透彻！《祭侄文稿》确实是情感与技法的完美结合。', 9, 1, '2024-01-13 17:30:00');

-- ----------------------------
-- Table structure for forum_post
-- ----------------------------
DROP TABLE IF EXISTS `forum_post`;
CREATE TABLE `forum_post`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '帖子ID',
  `title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '内容',
  `user_id` int(11) NOT NULL COMMENT '发帖用户ID',
  `category_id` int(11) NULL DEFAULT NULL COMMENT '分类ID',
  `category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '分类名称',
  `tags` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '标签，逗号分隔',
  `view_count` int(11) NULL DEFAULT 0 COMMENT '浏览数',
  `like_count` int(11) NULL DEFAULT 0 COMMENT '点赞数',
  `comment_count` int(11) NULL DEFAULT 0 COMMENT '评论数',
  `is_top` tinyint(4) NULL DEFAULT 0 COMMENT '是否置顶：0-否，1-是',
  `is_hot` tinyint(4) NULL DEFAULT 0 COMMENT '是否热门：0-否，1-是',
  `status` tinyint(4) NULL DEFAULT 1 COMMENT '状态：0-删除，1-正常',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_category_id`(`category_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '论坛帖子表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of forum_post
-- ----------------------------
INSERT INTO `forum_post` VALUES (1, '初学书法，请问从哪种字体入门比较好？', '最近对书法产生了浓厚的兴趣，想要开始学习，但不知道应该从楷书、行书还是隶书开始入门。请各位前辈指点迷津，分享一下自己的学习经验。另外，有没有推荐的入门字帖？', 2, 1, '书法入门', '入门,字体选择,求助', 257, 45, 3, 1, 1, 1, '2024-01-15 14:30:00', '2025-12-01 16:38:43');
INSERT INTO `forum_post` VALUES (2, '分享：临摹《兰亭集序》三个月的心得体会', '从三个月前开始临摹王羲之的《兰亭集序》，从最初的生涩到现在略有小成，想和大家分享一下我的学习心得。首先是用笔方面，要注意提按转折的变化；其次是结构，每个字都要仔细观察其间架结构...', 3, 2, '学习心得', '临摹,兰亭集序,心得分享', 189, 38, 2, 0, 1, 1, '2024-01-14 10:20:00', '2025-12-01 16:38:43');
INSERT INTO `forum_post` VALUES (3, '颜真卿《祭侄文稿》的情感表达探析', '《祭侄文稿》被誉为天下第二行书，其最大的特点就是情感的真挚流露。颜真卿在书写时，悲愤交加，笔墨之间尽显其对侄子的哀思。本文将从用笔、结构、章法三个方面分析这幅作品的情感表达...', 4, 3, '作品赏析', '颜真卿,祭侄文稿,作品分析', 312, 56, 1, 1, 0, 1, '2024-01-13 16:45:00', '2025-12-01 16:38:43');
INSERT INTO `forum_post` VALUES (4, '毛笔的选择与保养技巧', '好的毛笔是书法创作的重要工具。今天来和大家聊聊毛笔的选择标准：尖、齐、圆、健。以及日常保养的注意事项，如何让一支好笔使用更长久...', 5, 4, '工具技巧', '毛笔,工具,保养', 145, 28, 0, 0, 0, 1, '2024-01-12 09:15:00', '2025-12-01 16:38:43');
INSERT INTO `forum_post` VALUES (5, '楷书四大家风格对比分析', '欧阳询、颜真卿、柳公权、赵孟頫被称为楷书四大家，他们各自的书法风格有何特点？本文将从笔法、结构、气韵等方面进行详细对比分析，帮助书法爱好者更好地理解和学习...', 6, 3, '作品赏析', '楷书,四大家,风格对比', 278, 52, 0, 0, 1, 1, '2024-01-11 20:30:00', '2025-12-01 16:38:43');
INSERT INTO `forum_post` VALUES (6, '草书学习的困惑与突破', '学习草书已经半年了，感觉遇到了瓶颈。草书的连笔和简化让我很难把握，经常写出来自己都不认识。请问各位前辈，学习草书有什么好的方法和建议吗？', 7, 1, '书法入门', '草书,学习困惑,求助', 167, 23, 0, 0, 0, 1, '2024-01-10 15:00:00', '2025-12-01 16:38:43');
INSERT INTO `forum_post` VALUES (7, '宣纸的种类与选用指南', '宣纸是书法创作的重要载体，不同的宣纸有不同的特性。生宣吸墨性强，适合写意；熟宣不易渗墨，适合工笔。本文详细介绍各类宣纸的特点和适用场景...', 8, 4, '工具技巧', '宣纸,工具,选购指南', 134, 19, 0, 0, 0, 1, '2024-01-09 11:20:00', '2025-12-01 16:38:43');
INSERT INTO `forum_post` VALUES (8, '书法与禅意：论书法中的静心之道', '书法不仅是一门艺术，更是一种修行。在书写的过程中，我们需要静心凝神，排除杂念。本文探讨书法与禅意的关系，以及如何通过书法达到心灵的平静...', 9, 5, '书法文化', '禅意,书法文化,修行', 223, 41, 0, 0, 1, 1, '2024-01-08 18:45:00', '2025-12-01 16:38:43');

-- ----------------------------
-- Table structure for sys_admin
-- ----------------------------
DROP TABLE IF EXISTS `sys_admin`;
CREATE TABLE `sys_admin`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '管理员ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `nickname` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '昵称',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '手机号',
  `status` tinyint(4) NULL DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '管理员表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_admin
-- ----------------------------
INSERT INTO `sys_admin` VALUES (1, 'admin', '123456', '超级管理员', '/uploads/avatar/2025/12/02/b564d2df6bfe42bd9a3a560870cf1bb5.jpg', 'admin@qq.com', '13800000000', 1, '2025-12-01 16:38:43', '2025-12-02 10:51:16');

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `nickname` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '昵称',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '手机号',
  `signature` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '个性签名',
  `status` tinyint(4) NULL DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'xiaosongshu', '123456', '小松鼠', '/uploads/avatar/2025/12/01/2d54cdc89b454b348a940e26165aee17.png', 'xiaosongshui@qq.com', '13800138000', '笔墨纸砚，书写人生', 1, '2025-12-01 16:38:43', '2025-12-01 17:51:23');
INSERT INTO `user` VALUES (2, 'moxiang', '123456', '墨香初学者', '/uploads/avatar/2025/12/02/b01e43620cdd4b5fa9a81675f613550c.jpg', 'moxiang@qq.com', '13800138001', '书法入门中', 1, '2025-12-01 16:38:43', '2025-12-02 10:29:10');
INSERT INTO `user` VALUES (3, 'hanmo', '123456', '翰墨丹青', '/uploads/avatar/2025/12/02/b01e43620cdd4b5fa9a81675f613550c.jpg', 'hanmo@qq.com', '13800138002', '临摹是最好的老师', 1, '2025-12-01 16:38:43', '2025-12-02 10:29:43');
INSERT INTO `user` VALUES (4, 'yanjiu', '123456', '书法研究者', '/uploads/avatar/2025/12/02/b01e43620cdd4b5fa9a81675f613550c.jpg', 'yanjiu@qq.com', '13800138003', '探索书法之美', 1, '2025-12-01 16:38:43', '2025-12-02 10:29:43');
INSERT INTO `user` VALUES (5, 'wenfang', '123456', '文房四宝', '/uploads/avatar/2025/12/02/b01e43620cdd4b5fa9a81675f613550c.jpg', 'wenfang@qq.com', '13800138004', '工欲善其事必先利其器', 1, '2025-12-01 16:38:43', '2025-12-02 10:29:43');
INSERT INTO `user` VALUES (6, 'gumoxuan', '123456', '古墨轩主', '/uploads/avatar/2025/12/02/b01e43620cdd4b5fa9a81675f613550c.jpg', 'gumoxuan@qq.com', '13800138005', '传承经典', 1, '2025-12-01 16:38:43', '2025-12-02 10:29:43');
INSERT INTO `user` VALUES (7, 'zhumo', '123456', '逐墨人', '/uploads/avatar/2025/12/02/b01e43620cdd4b5fa9a81675f613550c.jpg', 'zhumo@qq.com', '13800138006', '草书爱好者', 1, '2025-12-01 16:38:43', '2025-12-02 10:29:43');
INSERT INTO `user` VALUES (8, 'zhimo', '123456', '纸墨缘', '/uploads/avatar/2025/12/02/b01e43620cdd4b5fa9a81675f613550c.jpg', 'zhimo@qq.com', '13800138007', '宣纸收藏家', 1, '2025-12-01 16:38:43', '2025-12-02 10:29:43');
INSERT INTO `user` VALUES (9, 'qingxin', '123456', '清心居士', '/uploads/avatar/2025/12/02/b01e43620cdd4b5fa9a81675f613550c.jpg', 'qingxin@qq.com', '13800138008', '书法与禅意', 1, '2025-12-01 16:38:43', '2025-12-02 10:29:43');

-- ----------------------------
-- Table structure for user_collect
-- ----------------------------
DROP TABLE IF EXISTS `user_collect`;
CREATE TABLE `user_collect`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '收藏ID',
  `user_id` int(11) NOT NULL COMMENT '用户ID',
  `work_id` int(11) NOT NULL COMMENT '作品ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_user_work`(`user_id`, `work_id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_work_id`(`work_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户收藏表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_collect
-- ----------------------------
INSERT INTO `user_collect` VALUES (4, 2, 1, '2025-12-01 16:38:43');
INSERT INTO `user_collect` VALUES (5, 2, 4, '2025-12-01 16:38:43');
INSERT INTO `user_collect` VALUES (6, 3, 2, '2025-12-01 16:38:43');
INSERT INTO `user_collect` VALUES (7, 3, 5, '2025-12-01 16:38:43');
INSERT INTO `user_collect` VALUES (8, 3, 6, '2025-12-01 16:38:43');
INSERT INTO `user_collect` VALUES (9, 4, 1, '2025-12-01 16:38:43');
INSERT INTO `user_collect` VALUES (10, 4, 7, '2025-12-01 16:38:43');
INSERT INTO `user_collect` VALUES (11, 4, 8, '2025-12-01 16:38:43');
INSERT INTO `user_collect` VALUES (12, 1, 9, '2025-12-02 11:03:10');

SET FOREIGN_KEY_CHECKS = 1;
