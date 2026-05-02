// 模拟书法作品数据
export const calligraphyWorks = [
  {
    id: 1,
    title: '兰亭集序',
    author: '王羲之',
    dynasty: '东晋',
    style: '行书',
    description: '《兰亭集序》是中国晋代书法家王羲之所作，被誉为"天下第一行书"。此作品笔法精妙，气韵生动，是中国书法艺术的巅峰之作。',
    image: '/images/1.png',
    thumbnail: '/images/1.png',
    createTime: '公元353年',
    collectCount: 2856,
    viewCount: 15680
  },
  {
    id: 2,
    title: '祭侄文稿',
    author: '颜真卿',
    dynasty: '唐代',
    style: '行书',
    description: '《祭侄文稿》是唐代书法家颜真卿为祭奠侄子颜季明所写的祭文草稿，被誉为"天下第二行书"，情感真挚，笔力雄浑。',
    image: '/images/2.png',
    thumbnail: '/images/2.png',
    createTime: '公元758年',
    collectCount: 1923,
    viewCount: 12450
  },
  {
    id: 3,
    title: '寒食帖',
    author: '苏轼',
    dynasty: '北宋',
    style: '行书',
    description: '《寒食帖》是苏轼被贬黄州第三年寒食节所作，被誉为"天下第三行书"，诗书合一，意境深远。',
    image: '/images/3.png',
    thumbnail: '/images/3.png',
    createTime: '公元1082年',
    collectCount: 1756,
    viewCount: 10890
  },
  {
    id: 4,
    title: '九成宫醴泉铭',
    author: '欧阳询',
    dynasty: '唐代',
    style: '楷书',
    description: '《九成宫醴泉铭》是欧阳询的楷书代表作，结构严谨，法度森严，被誉为"楷书之极则"。',
    image: '/images/4.png',
    thumbnail: '/images/4.png',
    createTime: '公元632年',
    collectCount: 1534,
    viewCount: 9876
  },
  {
    id: 5,
    title: '多宝塔碑',
    author: '颜真卿',
    dynasty: '唐代',
    style: '楷书',
    description: '《多宝塔碑》是颜真卿44岁时所书，是其早期楷书代表作，端庄雄伟，气势磅礴。',
    image: '/images/5.png',
    thumbnail: '/images/5.png',
    createTime: '公元752年',
    collectCount: 1423,
    viewCount: 8765
  },
  {
    id: 6,
    title: '玄秘塔碑',
    author: '柳公权',
    dynasty: '唐代',
    style: '楷书',
    description: '《玄秘塔碑》是柳公权的楷书代表作，骨力遒劲，结构严整，与颜真卿并称"颜筋柳骨"。',
    image: '/images/6.png',
    thumbnail: '/images/6.png',
    createTime: '公元841年',
    collectCount: 1298,
    viewCount: 7654
  },
  {
    id: 7,
    title: '草书千字文',
    author: '怀素',
    dynasty: '唐代',
    style: '草书',
    description: '怀素的《草书千字文》笔走龙蛇，气势奔放，是狂草艺术的巅峰之作。',
    image: '/images/7.png',
    thumbnail: '/images/7.png',
    createTime: '公元799年',
    collectCount: 1187,
    viewCount: 6543
  },
  {
    id: 8,
    title: '自叙帖',
    author: '怀素',
    dynasty: '唐代',
    style: '草书',
    description: '《自叙帖》是怀素草书的代表作，通篇气势磅礴，一气呵成，被誉为"天下第一草书"。',
    image: '/images/8.png',
    thumbnail: '/images/8.png',
    createTime: '公元777年',
    collectCount: 1456,
    viewCount: 8901
  }
]

// 书法家数据
export const calligraphers = [
  {
    id: 1,
    name: '王羲之',
    dynasty: '东晋',
    birthYear: '303年',
    deathYear: '361年',
    avatar: '/images/people/1.png',
    title: '书圣',
    styles: ['行书', '楷书', '草书'],
    introduction: '王羲之，字逸少，琅琊临沂人，东晋时期著名书法家，有"书圣"之称。其书法兼善隶、草、楷、行各体，精研体势，心摹手追，广采众长，备精诸体，冶于一炉，摆脱了汉魏笔风，自成一家，影响深远。',
    achievements: [
      '被后世尊称为"书圣"',
      '《兰亭集序》被誉为"天下第一行书"',
      '开创了妍美流便的书风',
      '对后世书法发展影响深远'
    ],
    quote: '飘若浮云，矫若惊龙'
  },
  {
    id: 2,
    name: '颜真卿',
    dynasty: '唐代',
    birthYear: '709年',
    deathYear: '784年',
    avatar: '/images/people/2.png',
    title: '颜鲁公',
    styles: ['楷书', '行书'],
    introduction: '颜真卿，字清臣，京兆万年人，唐代著名书法家、政治家。其书法初学褚遂良，后从张旭得笔法，创"颜体"楷书，与柳公权并称"颜柳"，有"颜筋柳骨"之誉。',
    achievements: [
      '创立"颜体"楷书，影响深远',
      '《祭侄文稿》被誉为"天下第二行书"',
      '《多宝塔碑》为楷书经典',
      '与柳公权并称"颜柳"'
    ],
    quote: '学书当学颜'
  },
  {
    id: 3,
    name: '苏轼',
    dynasty: '北宋',
    birthYear: '1037年',
    deathYear: '1101年',
    avatar: '/images/people/3.png',
    title: '东坡居士',
    styles: ['行书', '楷书'],
    introduction: '苏轼，字子瞻，号东坡居士，眉州眉山人，北宋著名文学家、书法家、画家。其书法与黄庭坚、米芾、蔡襄并称"宋四家"，擅长行书、楷书，取法李邕、徐浩、颜真卿等，而能自创新意。',
    achievements: [
      '与黄庭坚、米芾、蔡襄并称"宋四家"',
      '《寒食帖》被誉为"天下第三行书"',
      '诗书画三绝',
      '开创豪放派词风'
    ],
    quote: '我书意造本无法，点画信手烦推求'
  },
  {
    id: 4,
    name: '欧阳询',
    dynasty: '唐代',
    birthYear: '557年',
    deathYear: '641年',
    avatar: '/images/people/4.png',
    title: '欧阳率更',
    styles: ['楷书', '行书'],
    introduction: '欧阳询，字信本，潭州临湘人，唐代著名书法家。其书法成就以楷书为最，笔力险劲，结构独异，后人称为"欧体"，与颜真卿、柳公权、赵孟頫并称"楷书四大家"。',
    achievements: [
      '与颜真卿、柳公权、赵孟頫并称"楷书四大家"',
      '《九成宫醴泉铭》被誉为"楷书之极则"',
      '创立"欧体"楷书',
      '对唐代楷书发展贡献巨大'
    ],
    quote: '险劲瘦硬，法度森严'
  },
  {
    id: 5,
    name: '柳公权',
    dynasty: '唐代',
    birthYear: '778年',
    deathYear: '865年',
    avatar: '/images/people/5.png',
    title: '柳少师',
    styles: ['楷书'],
    introduction: '柳公权，字诚悬，京兆华原人，唐代著名书法家。其书法以楷书著称，初学王羲之，后遍阅近代书法，学颜真卿而能自出新意，创"柳体"，与颜真卿并称"颜柳"。',
    achievements: [
      '与颜真卿并称"颜柳"，有"颜筋柳骨"之誉',
      '《玄秘塔碑》为柳体代表作',
      '创立"柳体"楷书',
      '唐代楷书集大成者'
    ],
    quote: '心正则笔正'
  },
  {
    id: 6,
    name: '怀素',
    dynasty: '唐代',
    birthYear: '737年',
    deathYear: '799年',
    avatar: '/images/people/6.png',
    title: '草圣',
    styles: ['草书'],
    introduction: '怀素，字藏真，俗姓钱，永州零陵人，唐代著名书法家，以"狂草"名世。其草书与张旭齐名，合称"颠张狂素"。怀素草书笔法瘦劲，飞动自然，如骤雨旋风，随手万变。',
    achievements: [
      '与张旭并称"颠张狂素"',
      '《自叙帖》被誉为"天下第一草书"',
      '狂草艺术的巅峰代表',
      '对后世草书影响深远'
    ],
    quote: '醉来信手两三行，醒后却书书不得'
  }
]

// 轮播图数据
export const bannerList = [
  {
    id: 1,
    image: '/images/banner/1.png',
    title: '墨韵千年·书法艺术展',
    description: '探索中华书法之美'
  },
  {
    id: 2,
    image: '/images/banner/2.png',
    title: '名家真迹·经典传承',
    description: '品鉴历代书法大师杰作'
  },
  {
    id: 3,
    image: '/images/banner/3.png',
    title: '笔墨丹青·翰墨飘香',
    description: '感受传统文化魅力'
  }
]

// 模拟用户数据
export const mockUsers = [
  {
    id: 1,
    username: 'xiaosongshu',
    password: '123456',
    nickname: '小松鼠',
    avatar: '/images/avatar.png',
    email: 'xiaosongshui@qq.com',
    phone: '13800138000',
    signature: '笔墨纸砚，书写人生'
  }
]

// 论坛帖子数据
export const forumPosts = [
  {
    id: 1,
    title: '初学书法，请问从哪种字体入门比较好？',
    content: '最近对书法产生了浓厚的兴趣，想要开始学习，但不知道应该从楷书、行书还是隶书开始入门。请各位前辈指点迷津，分享一下自己的学习经验。另外，有没有推荐的入门字帖？',
    author: {
      id: 1,
      nickname: '墨香初学者',
      avatar: '/images/avatar.png'
    },
    category: '书法入门',
    createTime: '2024-01-15 14:30:00',
    viewCount: 0,
    likeCount: 0,
    commentCount: 3,
    isTop: true,
    isHot: true,
    tags: ['入门', '字体选择', '求助']
  },
  {
    id: 2,
    title: '分享：临摹《兰亭集序》三个月的心得体会',
    content: '从三个月前开始临摹王羲之的《兰亭集序》，从最初的生涩到现在略有小成，想和大家分享一下我的学习心得。首先是用笔方面，要注意提按转折的变化；其次是结构，每个字都要仔细观察其间架结构...',
    author: {
      id: 2,
      nickname: '翰墨丹青',
      avatar: '/images/avatar.png'
    },
    category: '学习心得',
    createTime: '2024-01-14 10:20:00',
    viewCount: 0,
    likeCount: 0,
    commentCount: 2,
    isTop: false,
    isHot: true,
    tags: ['临摹', '兰亭集序', '心得分享']
  },
  {
    id: 3,
    title: '颜真卿《祭侄文稿》的情感表达探析',
    content: '《祭侄文稿》被誉为天下第二行书，其最大的特点就是情感的真挚流露。颜真卿在书写时，悲愤交加，笔墨之间尽显其对侄子的哀思。本文将从用笔、结构、章法三个方面分析这幅作品的情感表达...',
    author: {
      id: 3,
      nickname: '书法研究者',
      avatar: '/images/avatar.png'
    },
    category: '作品赏析',
    createTime: '2024-01-13 16:45:00',
    viewCount: 0,
    likeCount: 0,
    commentCount: 1,
    isTop: true,
    isHot: false,
    tags: ['颜真卿', '祭侄文稿', '作品分析']
  },
  {
    id: 4,
    title: '毛笔的选择与保养技巧',
    content: '好的毛笔是书法创作的重要工具。今天来和大家聊聊毛笔的选择标准：尖、齐、圆、健。以及日常保养的注意事项，如何让一支好笔使用更长久...',
    author: {
      id: 4,
      nickname: '文房四宝',
      avatar: '/images/avatar.png'
    },
    category: '工具技巧',
    createTime: '2024-01-12 09:15:00',
    viewCount: 0,
    likeCount: 0,
    commentCount: 0,
    isTop: false,
    isHot: false,
    tags: ['毛笔', '工具', '保养']
  },
  {
    id: 5,
    title: '楷书四大家风格对比分析',
    content: '欧阳询、颜真卿、柳公权、赵孟頫被称为楷书四大家，他们各自的书法风格有何特点？本文将从笔法、结构、气韵等方面进行详细对比分析，帮助书法爱好者更好地理解和学习...',
    author: {
      id: 5,
      nickname: '古墨轩主',
      avatar: '/images/avatar.png'
    },
    category: '作品赏析',
    createTime: '2024-01-11 20:30:00',
    viewCount: 0,
    likeCount: 0,
    commentCount: 0,
    isTop: false,
    isHot: true,
    tags: ['楷书', '四大家', '风格对比']
  },
  {
    id: 6,
    title: '草书学习的困惑与突破',
    content: '学习草书已经半年了，感觉遇到了瓶颈。草书的连笔和简化让我很难把握，经常写出来自己都不认识。请问各位前辈，学习草书有什么好的方法和建议吗？',
    author: {
      id: 6,
      nickname: '逐墨人',
      avatar: '/images/avatar.png'
    },
    category: '书法入门',
    createTime: '2024-01-10 15:00:00',
    viewCount: 0,
    likeCount: 0,
    commentCount: 0,
    isTop: false,
    isHot: false,
    tags: ['草书', '学习困惑', '求助']
  },
  {
    id: 7,
    title: '宣纸的种类与选用指南',
    content: '宣纸是书法创作的重要载体，不同的宣纸有不同的特性。生宣吸墨性强，适合写意；熟宣不易渗墨，适合工笔。本文详细介绍各类宣纸的特点和适用场景...',
    author: {
      id: 7,
      nickname: '纸墨缘',
      avatar: '/images/avatar.png'
    },
    category: '工具技巧',
    createTime: '2024-01-09 11:20:00',
    viewCount: 0,
    likeCount: 0,
    commentCount: 0,
    isTop: false,
    isHot: false,
    tags: ['宣纸', '工具', '选购指南']
  },
  {
    id: 8,
    title: '书法与禅意：论书法中的静心之道',
    content: '书法不仅是一门艺术，更是一种修行。在书写的过程中，我们需要静心凝神，排除杂念。本文探讨书法与禅意的关系，以及如何通过书法达到心灵的平静...',
    author: {
      id: 8,
      nickname: '清心居士',
      avatar: '/images/avatar.png'
    },
    category: '书法文化',
    createTime: '2024-01-08 18:45:00',
    viewCount: 0,
    likeCount: 0,
    commentCount: 0,
    isTop: false,
    isHot: true,
    tags: ['禅意', '书法文化', '修行']
  }
]

// 论坛评论数据
export const forumComments = [
  {
    id: 1,
    postId: 1,
    content: '建议从楷书入门，可以先练习颜真卿的《多宝塔碑》，结构端正，适合初学者。',
    author: {
      id: 2,
      nickname: '翰墨丹青',
      avatar: '/images/avatar.png'
    },
    createTime: '2024-01-15 15:00:00',
    likeCount: 0
  },
  {
    id: 2,
    postId: 1,
    content: '我也是初学者，目前在练欧阳询的《九成宫》，感觉很有收获。',
    author: {
      id: 3,
      nickname: '书法研究者',
      avatar: '/images/avatar.png'
    },
    createTime: '2024-01-15 16:30:00',
    likeCount: 0
  },
  {
    id: 3,
    postId: 1,
    content: '楷书是基础，练好楷书再学其他字体会事半功倍。推荐田英章老师的楷书教程。',
    author: {
      id: 4,
      nickname: '文房四宝',
      avatar: '/images/avatar.png'
    },
    createTime: '2024-01-15 18:00:00',
    likeCount: 0
  },
  {
    id: 4,
    postId: 2,
    content: '写得很好！临摹确实需要耐心，三个月能有这样的进步很不错了。',
    author: {
      id: 1,
      nickname: '墨香初学者',
      avatar: '/images/avatar.png'
    },
    createTime: '2024-01-14 11:00:00',
    likeCount: 0
  },
  {
    id: 5,
    postId: 2,
    content: '请问你用的是什么毛笔和宣纸？想参考一下。',
    author: {
      id: 5,
      nickname: '古墨轩主',
      avatar: '/images/avatar.png'
    },
    createTime: '2024-01-14 12:30:00',
    likeCount: 0
  },
  {
    id: 6,
    postId: 3,
    content: '分析得很透彻！《祭侄文稿》确实是情感与技法的完美结合。',
    author: {
      id: 2,
      nickname: '翰墨丹青',
      avatar: '/images/avatar.png'
    },
    createTime: '2024-01-13 17:30:00',
    likeCount: 0
  }
]

// 书法历史朝代数据
export const calligraphyHistory = [
  {
    id: 1,
    dynasty: '先秦',
    period: '约前1600年-前221年',
    scripts: ['甲骨文', '金文', '大篆'],
    features: '甲骨文是中国最早的成熟文字，刻于龟甲兽骨之上，笔画瘦硬挺拔。金文铸于青铜器上，笔画圆润浑厚。大篆字形繁复，结构严谨。',
    representatives: ['史籀']
  },
  {
    id: 2,
    dynasty: '秦代',
    period: '前221年-前207年',
    scripts: ['小篆', '隶书'],
    features: '秦始皇统一文字，李斯创制小篆，字形匀称整齐，笔画圆转流畅。同时隶书开始萌芽，为汉代隶书的成熟奠定基础。',
    representatives: ['李斯']
  },
  {
    id: 3,
    dynasty: '汉代',
    period: '前206年-220年',
    scripts: ['隶书', '草书', '楷书萌芽'],
    features: '隶书达到鼎盛，笔画有明显的波磔，蚕头燕尾。草书逐渐形成，章草规范整齐。楷书开始萌芽发展。',
    representatives: ['蔡邕', '张芝', '钟繇']
  },
  {
    id: 4,
    dynasty: '魏晋南北朝',
    period: '220年-589年',
    scripts: ['楷书', '行书', '草书'],
    features: '书法艺术自觉时代，楷书、行书、草书全面成熟。书法从实用走向艺术，追求个性表达，风格多样。',
    representatives: ['王羲之', '王献之', '钟繇']
  },
  {
    id: 5,
    dynasty: '隋唐',
    period: '581年-907年',
    scripts: ['楷书', '行书', '草书'],
    features: '楷书发展到巅峰，法度严谨，出现"楷书四大家"中的欧、颜、柳。草书狂放不羁，张旭、怀素将草书推向极致。',
    representatives: ['欧阳询', '颜真卿', '柳公权', '张旭', '怀素']
  },
  {
    id: 6,
    dynasty: '宋代',
    period: '960年-1279年',
    scripts: ['行书', '楷书'],
    features: '崇尚意趣，追求个性。"宋四家"苏黄米蔡各具特色，强调书法的文人气质和情感表达。',
    representatives: ['苏轼', '黄庭坚', '米芾', '蔡襄']
  },
  {
    id: 7,
    dynasty: '元代',
    period: '1271年-1368年',
    scripts: ['楷书', '行书'],
    features: '复古之风盛行，赵孟頫倡导回归晋唐，书风秀美圆润，对后世影响深远。',
    representatives: ['赵孟頫', '鲜于枢']
  },
  {
    id: 8,
    dynasty: '明清',
    period: '1368年-1912年',
    scripts: ['各体兼备'],
    features: '明代台阁体盛行，清代碑学兴起，书法家开始从金石碑刻中汲取营养，篆隶复兴，风格雄强朴拙。',
    representatives: ['董其昌', '王铎', '邓石如', '何绍基']
  }
]

// 论坛分类
export const forumCategories = [
  { id: 1, name: '全部', value: '' },
  { id: 2, name: '书法入门', value: '书法入门' },
  { id: 3, name: '学习心得', value: '学习心得' },
  { id: 4, name: '作品赏析', value: '作品赏析' },
  { id: 5, name: '工具技巧', value: '工具技巧' },
  { id: 6, name: '书法文化', value: '书法文化' }
]
