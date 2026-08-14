package com.nlf.calendar.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class LunarUtil {
    public static final String[] XUN = {"甲子", "甲戌", "甲申", "甲午", "甲辰", "甲寅"};
    public static final String[] XUN_KONG = {"戌亥", "申酉", "午未", "辰巳", "寅卯", "子丑"};
    public static final String[] LIU_YAO = {"先胜", "友引", "先负", "佛灭", "大安", "赤口"};
    public static final String[] HOU = {"初候", "二候", "三候"};
    public static final String[] WU_HOU = {"蚯蚓结", "麋角解", "水泉动", "雁北乡", "鹊始巢", "雉始雊", "鸡始乳", "征鸟厉疾", "水泽腹坚", "东风解冻", "蛰虫始振", "鱼陟负冰", "獭祭鱼", "候雁北", "草木萌动", "桃始华", "仓庚鸣", "鹰化为鸠", "玄鸟至", "雷乃发声", "始电", "桐始华", "田鼠化为鴽", "虹始见", "萍始生", "鸣鸠拂奇羽", "戴胜降于桑", "蝼蝈鸣", "蚯蚓出", "王瓜生", "苦菜秀", "靡草死", "麦秋至", "螳螂生", "鵙始鸣", "反舌无声", "鹿角解", "蜩始鸣", "半夏生", "温风至", "蟋蟀居壁", "鹰始挚", "腐草为萤", "土润溽暑", "大雨行时", "凉风至", "白露降", "寒蝉鸣", "鹰乃祭鸟", "天地始肃", "禾乃登", "鸿雁来", "玄鸟归", "群鸟养羞", "雷始收声", "蛰虫坯户", "水始涸", "鸿雁来宾", "雀入大水为蛤", "菊有黄花", "豺乃祭兽", "草木黄落", "蛰虫咸俯", "水始冰", "地始冻", "雉入大水为蜃", "虹藏不见", "天气上升地气下降", "闭塞而成冬", "鹖鴠不鸣", "虎始交", "荔挺出"};
    public static final String[] GAN = {"", "甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸"};
    public static final String[] POSITION_XI = {"", "艮", "乾", "坤", "离", "巽", "艮", "乾", "坤", "离", "巽"};
    public static final String[] POSITION_YANG_GUI = {"", "坤", "坤", "兑", "乾", "艮", "坎", "离", "艮", "震", "巽"};
    public static final String[] POSITION_YIN_GUI = {"", "艮", "坎", "乾", "兑", "坤", "坤", "艮", "离", "巽", "震"};
    public static final String[] POSITION_FU = {"", "巽", "巽", "震", "震", "坎", "离", "坤", "坤", "乾", "兑"};
    public static final String[] POSITION_FU_2 = {"", "坎", "坤", "乾", "巽", "艮", "坎", "坤", "乾", "巽", "艮"};
    public static final String[] POSITION_CAI = {"", "艮", "艮", "坤", "坤", "坎", "坎", "震", "震", "离", "离"};
    public static final String[] POSITION_TAI_SUI_YEAR = {"坎", "艮", "艮", "震", "巽", "巽", "离", "坤", "坤", "兑", "坎", "坎"};
    public static final String[] POSITION_GAN = {"震", "震", "离", "离", "中", "中", "兑", "兑", "坎", "坎"};
    public static final String[] POSITION_ZHI = {"坎", "中", "震", "震", "中", "离", "离", "中", "兑", "兑", "中", "坎"};
    public static final String[] POSITION_TAI_DAY = {"占门碓 外东南", "碓磨厕 外东南", "厨灶炉 外正南", "仓库门 外正南", "房床栖 外正南", "占门床 外正南", "占碓磨 外正南", "厨灶厕 外西南", "仓库炉 外西南", "房床门 外西南", "占门栖 外西南", "碓磨床 外西南", "厨灶碓 外西南", "仓库厕 外正西", "房床炉 外正西", "占大门 外正西", "碓磨栖 外正西", "厨灶床 外正西", "仓库碓 外西北", "房床厕 外西北", "占门炉 外西北", "碓磨门 外西北", "厨灶栖 外西北", "仓库床 外西北", "房床碓 外正北", "占门厕 外正北", "碓磨炉 外正北", "厨灶门 外正北", "仓库栖 外正北", "占房床 房内北", "占门碓 房内北", "碓磨厕 房内北", "厨灶炉 房内北", "仓库门 房内北", "房床栖 房内中", "占门床 房内中", "占碓磨 房内南", "厨灶厕 房内南", "仓库炉 房内南", "房床门 房内西", "占门栖 房内东", "碓磨床 房内东", "厨灶碓 房内东", "仓库厕 房内东", "房床炉 房内中", "占大门 外东北", "碓磨栖 外东北", "厨灶床 外东北", "仓库碓 外东北", "房床厕 外东北", "占门炉 外东北", "碓磨门 外正东", "厨灶栖 外正东", "仓库床 外正东", "房床碓 外正东", "占门厕 外正东", "碓磨炉 外东南", "厨灶门 外东南", "仓库栖 外东南", "占房床 外东南"};
    public static final String[] POSITION_TAI_MONTH = {"占房床", "占户窗", "占门堂", "占厨灶", "占房床", "占床仓", "占碓磨", "占厕户", "占门房", "占房床", "占灶炉", "占房床"};
    public static final String[] ZHI = {"", "子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥"};
    public static final String[] JIA_ZI = {"甲子", "乙丑", "丙寅", "丁卯", "戊辰", "己巳", "庚午", "辛未", "壬申", "癸酉", "甲戌", "乙亥", "丙子", "丁丑", "戊寅", "己卯", "庚辰", "辛巳", "壬午", "癸未", "甲申", "乙酉", "丙戌", "丁亥", "戊子", "己丑", "庚寅", "辛卯", "壬辰", "癸巳", "甲午", "乙未", "丙申", "丁酉", "戊戌", "己亥", "庚子", "辛丑", "壬寅", "癸卯", "甲辰", "乙巳", "丙午", "丁未", "戊申", "己酉", "庚戌", "辛亥", "壬子", "癸丑", "甲寅", "乙卯", "丙辰", "丁巳", "戊午", "己未", "庚申", "辛酉", "壬戌", "癸亥"};
    public static final String[] ZHI_XING = {"", "建", "除", "满", "平", "定", "执", "破", "危", "成", "收", "开", "闭"};
    public static final String[] TIAN_SHEN = {"", "青龙", "明堂", "天刑", "朱雀", "金匮", "天德", "白虎", "玉堂", "天牢", "玄武", "司命", "勾陈"};
    public static final String[] YI_JI = {"祭祀", "祈福", "求嗣", "开光", "塑绘", "齐醮", "斋醮", "沐浴", "酬神", "造庙", "祀灶", "焚香", "谢土", "出火", "雕刻", "嫁娶", "订婚", "纳采", "问名", "纳婿", "归宁", "安床", "合帐", "冠笄", "订盟", "进人口", "裁衣", "挽面", "开容", "修坟", "启钻", "破土", "安葬", "立碑", "成服", "除服", "开生坟", "合寿木", "入殓", "移柩", "普渡", "入宅", "安香", "安门", "修造", "起基", "动土", "上梁", "竖柱", "开井开池", "作陂放水", "拆卸", "破屋", "坏垣", "补垣", "伐木做梁", "作灶", "解除", "开柱眼", "穿屏扇架", "盖屋合脊", "开厕", "造仓", "塞穴", "平治道涂", "造桥", "作厕", "筑堤", "开池", "伐木", "开渠", "掘井", "扫舍", "放水", "造屋", "合脊", "造畜稠", "修门", "定磉", "作梁", "修饰垣墙", "架马", "开市", "挂匾", "纳财", "求财", "开仓", "买车", "置产", "雇佣", "出货财", "安机械", "造车器", "经络", "酝酿", "作染", "鼓铸", "造船", "割蜜", "栽种", "取渔", "结网", "牧养", "安碓磑", "习艺", "入学", "理发", "探病", "见贵", "乘船", "渡水", "针灸", "出行", "移徙", "分居", "剃头", "整手足甲", "纳畜", "捕捉", "畋猎", "教牛马", "会亲友", "赴任", "求医", "治病", "词讼", "起基动土", "破屋坏垣", "盖屋", "造仓库", "立券交易", "交易", "立券", "安机", "会友", "求医疗病", "诸事不宜", "馀事勿取", "行丧", "断蚁", "归岫", "无"};
    public static final String[] SHEN_SHA = {"无", "天恩", "母仓", "时阳", "生气", "益后", "青龙", "灾煞", "天火", "四忌", "八龙", "复日", "续世", "明堂", "月煞", "月虚", "血支", "天贼", "五虚", "土符", "归忌", "血忌", "月德", "月恩", "四相", "王日", "天仓", "不将", "要安", "五合", "鸣吠对", "月建", "小时", "土府", "往亡", "天刑", "天德", "官日", "吉期", "玉宇", "大时", "大败", "咸池", "朱雀", "守日", "天巫", "福德", "六仪", "金堂", "金匮", "厌对", "招摇", "九空", "九坎", "九焦", "相日", "宝光", "天罡", "死神", "月刑", "月害", "游祸", "重日", "时德", "民日", "三合", "临日", "天马", "时阴", "鸣吠", "死气", "地囊", "白虎", "月德合", "敬安", "玉堂", "普护", "解神", "小耗", "天德合", "月空", "驿马", "天后", "除神", "月破", "大耗", "五离", "天牢", "阴德", "福生", "天吏", "致死", "元武", "阳德", "天喜", "天医", "司命", "月厌", "地火", "四击", "大煞", "大会", "天愿", "六合", "五富", "圣心", "河魁", "劫煞", "四穷", "勾陈", "触水龙", "八风", "天赦", "五墓", "八专", "阴错", "四耗", "阳错", "四废", "三阴", "小会", "阴道冲阳", "单阴", "孤辰", "阴位", "行狠", "了戾", "绝阴", "纯阳", "七鸟", "岁薄", "阴阳交破", "阴阳俱错", "阴阳击冲", "逐阵", "阳错阴冲", "七符", "天狗", "九虎", "成日", "天符", "孤阳", "绝阳", "纯阴", "六蛇", "阴神", "解除", "阳破阴冲"};
    public static final Map<String, Integer> ZHI_TIAN_SHEN_OFFSET = new HashMap<String, Integer>() { // from class: com.nlf.calendar.util.LunarUtil.1
        private static final long serialVersionUID = -1;

        {
            put("子", 4);
            put("丑", 2);
            put("寅", 0);
            put("卯", 10);
            put("辰", 8);
            put("巳", 6);
            put("午", 4);
            put("未", 2);
            put("申", 0);
            put("酉", 10);
            put("戌", 8);
            put("亥", 6);
        }
    };
    public static final Map<String, String> TIAN_SHEN_TYPE = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.2
        private static final long serialVersionUID = -1;

        {
            put("青龙", "黄道");
            put("明堂", "黄道");
            put("金匮", "黄道");
            put("天德", "黄道");
            put("玉堂", "黄道");
            put("司命", "黄道");
            put("天刑", "黑道");
            put("朱雀", "黑道");
            put("白虎", "黑道");
            put("天牢", "黑道");
            put("玄武", "黑道");
            put("勾陈", "黑道");
        }
    };
    public static final Map<String, String> TIAN_SHEN_TYPE_LUCK = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.3
        private static final long serialVersionUID = -1;

        {
            put("黄道", "吉");
            put("黑道", "凶");
        }
    };
    public static final String[] PENGZU_GAN = {"", "甲不开仓财物耗散", "乙不栽植千株不长", "丙不修灶必见灾殃", "丁不剃头头必生疮", "戊不受田田主不祥", "己不破券二比并亡", "庚不经络织机虚张", "辛不合酱主人不尝", "壬不泱水更难提防", "癸不词讼理弱敌强"};
    public static final String[] PENGZU_ZHI = {"", "子不问卜自惹祸殃", "丑不冠带主不还乡", "寅不祭祀神鬼不尝", "卯不穿井水泉不香", "辰不哭泣必主重丧", "巳不远行财物伏藏", "午不苫盖屋主更张", "未不服药毒气入肠", "申不安床鬼祟入房", "酉不会客醉坐颠狂", "戌不吃犬作怪上床", "亥不嫁娶不利新郎"};
    public static final String[] NUMBER = {"〇", "一", "二", "三", "四", "五", "六", "七", "八", "九", "十", "十一", "十二"};
    public static final String[] MONTH = {"", "正", "二", "三", "四", "五", "六", "七", "八", "九", "十", "冬", "腊"};
    public static final String[] SEASON = {"", "孟春", "仲春", "季春", "孟夏", "仲夏", "季夏", "孟秋", "仲秋", "季秋", "孟冬", "仲冬", "季冬"};
    public static final String[] SHENGXIAO = {"", "鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊", "猴", "鸡", "狗", "猪"};
    public static final String[] DAY = {"", "初一", "初二", "初三", "初四", "初五", "初六", "初七", "初八", "初九", "初十", "十一", "十二", "十三", "十四", "十五", "十六", "十七", "十八", "十九", "二十", "廿一", "廿二", "廿三", "廿四", "廿五", "廿六", "廿七", "廿八", "廿九", "三十"};
    public static final String[] YUE_XIANG = {"", "朔", "既朔", "蛾眉新", "蛾眉新", "蛾眉", "夕", "上弦", "上弦", "九夜", "宵", "宵", "宵", "渐盈凸", "小望", "望", "既望", "立待", "居待", "寝待", "更待", "渐亏凸", "下弦", "下弦", "有明", "有明", "蛾眉残", "蛾眉残", "残", "晓", "晦"};
    public static final Map<String, String> FESTIVAL = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.4
        private static final long serialVersionUID = -1;

        {
            put("1-1", "春节");
            put("1-15", "元宵节");
            put("2-2", "龙头节");
            put("5-5", "端午节");
            put("7-7", "七夕节");
            put("8-15", "中秋节");
            put("9-9", "重阳节");
            put("12-8", "腊八节");
        }
    };
    public static final Map<String, List<String>> OTHER_FESTIVAL = new HashMap<String, List<String>>() { // from class: com.nlf.calendar.util.LunarUtil.5
        private static final long serialVersionUID = -1;

        {
            put("1-4", Collections.nCopies(1, "接神日"));
            put("1-5", Collections.nCopies(1, "隔开日"));
            put("1-7", Collections.nCopies(1, "人日"));
            put("1-8", Arrays.asList("谷日", "顺星节"));
            put("1-9", Collections.nCopies(1, "天日"));
            put("1-10", Collections.nCopies(1, "地日"));
            put("1-20", Collections.nCopies(1, "天穿节"));
            put("1-25", Collections.nCopies(1, "填仓节"));
            put("1-30", Collections.nCopies(1, "正月晦"));
            put("2-1", Collections.nCopies(1, "中和节"));
            put("2-2", Collections.nCopies(1, "社日节"));
            put("3-3", Collections.nCopies(1, "上巳节"));
            put("5-20", Collections.nCopies(1, "分龙节"));
            put("5-25", Collections.nCopies(1, "会龙节"));
            put("6-6", Collections.nCopies(1, "天贶节"));
            put("6-24", Collections.nCopies(1, "观莲节"));
            put("6-25", Collections.nCopies(1, "五谷母节"));
            put("7-15", Collections.nCopies(1, "中元节"));
            put("7-22", Collections.nCopies(1, "财神节"));
            put("7-29", Collections.nCopies(1, "地藏节"));
            put("8-1", Collections.nCopies(1, "天灸日"));
            put("10-1", Collections.nCopies(1, "寒衣节"));
            put("10-10", Collections.nCopies(1, "十成节"));
            put("10-15", Collections.nCopies(1, "下元节"));
            put("12-7", Collections.nCopies(1, "驱傩日"));
            put("12-16", Collections.nCopies(1, "尾牙"));
            put("12-24", Collections.nCopies(1, "祭灶日"));
        }
    };
    public static final Map<String, String> XIU = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.6
        private static final long serialVersionUID = -1;

        {
            put("申1", "毕");
            put("申2", "翼");
            put("申3", "箕");
            put("申4", "奎");
            put("申5", "鬼");
            put("申6", "氐");
            put("申0", "虚");
            put("子1", "毕");
            put("子2", "翼");
            put("子3", "箕");
            put("子4", "奎");
            put("子5", "鬼");
            put("子6", "氐");
            put("子0", "虚");
            put("辰1", "毕");
            put("辰2", "翼");
            put("辰3", "箕");
            put("辰4", "奎");
            put("辰5", "鬼");
            put("辰6", "氐");
            put("辰0", "虚");
            put("巳1", "危");
            put("巳2", "觜");
            put("巳3", "轸");
            put("巳4", "斗");
            put("巳5", "娄");
            put("巳6", "柳");
            put("巳0", "房");
            put("酉1", "危");
            put("酉2", "觜");
            put("酉3", "轸");
            put("酉4", "斗");
            put("酉5", "娄");
            put("酉6", "柳");
            put("酉0", "房");
            put("丑1", "危");
            put("丑2", "觜");
            put("丑3", "轸");
            put("丑4", "斗");
            put("丑5", "娄");
            put("丑6", "柳");
            put("丑0", "房");
            put("寅1", "心");
            put("寅2", "室");
            put("寅3", "参");
            put("寅4", "角");
            put("寅5", "牛");
            put("寅6", "胃");
            put("寅0", "星");
            put("午1", "心");
            put("午2", "室");
            put("午3", "参");
            put("午4", "角");
            put("午5", "牛");
            put("午6", "胃");
            put("午0", "星");
            put("戌1", "心");
            put("戌2", "室");
            put("戌3", "参");
            put("戌4", "角");
            put("戌5", "牛");
            put("戌6", "胃");
            put("戌0", "星");
            put("亥1", "张");
            put("亥2", "尾");
            put("亥3", "壁");
            put("亥4", "井");
            put("亥5", "亢");
            put("亥6", "女");
            put("亥0", "昴");
            put("卯1", "张");
            put("卯2", "尾");
            put("卯3", "壁");
            put("卯4", "井");
            put("卯5", "亢");
            put("卯6", "女");
            put("卯0", "昴");
            put("未1", "张");
            put("未2", "尾");
            put("未3", "壁");
            put("未4", "井");
            put("未5", "亢");
            put("未6", "女");
            put("未0", "昴");
        }
    };
    public static final Map<String, String> XIU_LUCK = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.7
        private static final long serialVersionUID = -1;

        {
            put("角", "吉");
            put("亢", "凶");
            put("氐", "凶");
            put("房", "吉");
            put("心", "凶");
            put("尾", "吉");
            put("箕", "吉");
            put("斗", "吉");
            put("牛", "凶");
            put("女", "凶");
            put("虚", "凶");
            put("危", "凶");
            put("室", "吉");
            put("壁", "吉");
            put("奎", "凶");
            put("娄", "吉");
            put("胃", "吉");
            put("昴", "凶");
            put("毕", "吉");
            put("觜", "凶");
            put("参", "吉");
            put("井", "吉");
            put("鬼", "凶");
            put("柳", "凶");
            put("星", "凶");
            put("张", "吉");
            put("翼", "凶");
            put("轸", "吉");
        }
    };
    public static final Map<String, String> XIU_SONG = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.8
        private static final long serialVersionUID = -1;

        {
            put("角", "角星造作主荣昌，外进田财及女郎，嫁娶婚姻出贵子，文人及第见君王，惟有埋葬不可用，三年之后主瘟疫，起工修筑坟基地，堂前立见主人凶。");
            put("亢", "亢星造作长房当，十日之中主有殃，田地消磨官失职，接运定是虎狼伤，嫁娶婚姻用此日，儿孙新妇守空房，埋葬若还用此日，当时害祸主重伤。");
            put("氐", "氐星造作主灾凶，费尽田园仓库空，埋葬不可用此日，悬绳吊颈祸重重，若是婚姻离别散，夜招浪子入房中，行船必定遭沉没，更生聋哑子孙穷。");
            put("房", "房星造作田园进，钱财牛马遍山岗，更招外处田庄宅，荣华富贵福禄康，埋葬若然用此日，高官进职拜君王，嫁娶嫦娥至月殿，三年抱子至朝堂。");
            put("心", "心星造作大为凶，更遭刑讼狱囚中，忤逆官非宅产退，埋葬卒暴死相从，婚姻若是用此日，子死儿亡泪满胸，三年之内连遭祸，事事教君没始终。");
            put("尾", "尾星造作主天恩，富贵荣华福禄增，招财进宝兴家宅，和合婚姻贵子孙，埋葬若能依此日，男清女正子孙兴，开门放水招田宅，代代公侯远播名。");
            put("箕", "箕星造作主高强，岁岁年年大吉昌，埋葬修坟大吉利，田蚕牛马遍山岗，开门放水招田宅，箧满金银谷满仓，福荫高官加禄位，六亲丰禄乐安康。");
            put("斗", "斗星造作主招财，文武官员位鼎台，田宅家财千万进，坟堂修筑贵富来，开门放水招牛马，旺蚕男女主和谐，遇此吉宿来照护，时支福庆永无灾。");
            put("牛", "牛星造作主灾危，九横三灾不可推，家宅不安人口退，田蚕不利主人衰，嫁娶婚姻皆自损，金银财谷渐无之，若是开门并放水，牛猪羊马亦伤悲。");
            put("女", "女星造作损婆娘，兄弟相嫌似虎狼，埋葬生灾逢鬼怪，颠邪疾病主瘟惶，为事遭官财失散，泻利留连不可当，开门放水用此日，全家财散主离乡。");
            put("虚", "虚星造作主灾殃，男女孤眠不一双，内乱风声无礼节，儿孙媳妇伴人床，开门放水遭灾祸，虎咬蛇伤又卒亡，三三五五连年病，家破人亡不可当。");
            put("危", "危星不可造高楼，自遭刑吊见血光，三年孩子遭水厄，后生出外永不还，埋葬若还逢此日，周年百日取高堂，三年两载一悲伤，开门放水到官堂。");
            put("室", "室星修造进田牛，儿孙代代近王侯，家贵荣华天上至，寿如彭祖八千秋，开门放水招财帛，和合婚姻生贵儿，埋葬若能依此日，门庭兴旺福无休。");
            put("壁", "壁星造作主增财，丝蚕大熟福滔天，奴婢自来人口进，开门放水出英贤，埋葬招财官品进，家中诸事乐陶然，婚姻吉利主贵子，早播名誉著祖鞭。");
            put("奎", "奎星造作得祯祥，家内荣和大吉昌，若是埋葬阴卒死，当年定主两三伤，看看军令刑伤到，重重官事主瘟惶，开门放水遭灾祸，三年两次损儿郎。");
            put("娄", "娄星修造起门庭，财旺家和事事兴，外进钱财百日进，一家兄弟播高名，婚姻进益生贵子，玉帛金银箱满盈，放水开门皆吉利，男荣女贵寿康宁。");
            put("胃", "胃星造作事如何，家贵荣华喜气多，埋葬贵临官禄位，夫妇齐眉永保康，婚姻遇此家富贵，三灾九祸不逢他，从此门前多吉庆，儿孙代代拜金阶。");
            put("昴", "昴星造作进田牛，埋葬官灾不得休，重丧二日三人死，尽卖田园不记增，开门放水招灾祸，三岁孩儿白了头，婚姻不可逢此日，死别生离是可愁。");
            put("毕", "毕星造作主光前，买得田园有余钱，埋葬此日添官职，田蚕大熟永丰年，开门放水多吉庆，合家人口得安然，婚姻若得逢此日，生得孩儿福寿全。");
            put("觜", "觜星造作有徒刑，三年必定主伶丁，埋葬卒死多因此，取定寅年使杀人，三丧不止皆由此，一人药毒二人身，家门田地皆退败，仓库金银化作尘。");
            put("参", "参星造作旺人家，文星照耀大光华，只因造作田财旺，埋葬招疾哭黄沙，开门放水加官职，房房子孙见田加，婚姻许遁遭刑克，男女朝开幕落花。");
            put("井", "井星造作旺蚕田，金榜题名第一光，埋葬须防惊卒死，狂颠风疾入黄泉，开门放水招财帛，牛马猪羊旺莫言，贵人田塘来入宅，儿孙兴旺有余钱。");
            put("鬼", "鬼星起造卒人亡，堂前不见主人郎，埋葬此日官禄至，儿孙代代近君王，开门放水须伤死，嫁娶夫妻不久长，修土筑墙伤产女，手扶双女泪汪汪。");
            put("柳", "柳星造作主遭官，昼夜偷闭不暂安，埋葬瘟惶多疾病，田园退尽守冬寒，开门放水遭聋瞎，腰驼背曲似弓弯，更有棒刑宜谨慎，妇人随客走盘桓。");
            put("星", "星宿日好造新房，进职加官近帝王，不可埋葬并放水，凶星临位女人亡，生离死别无心恋，要自归休别嫁郎，孔子九曲殊难度，放水开门天命伤。");
            put("张", "张星日好造龙轩，年年并见进庄田，埋葬不久升官职，代代为官近帝前，开门放水招财帛，婚姻和合福绵绵，田蚕人满仓库满，百般顺意自安然。");
            put("翼", "翼星不利架高堂，三年二载见瘟惶，埋葬若还逢此日，子孙必定走他乡，婚姻此日不宜利，归家定是不相当，开门放水家须破，少女恋花贪外郎。");
            put("轸", "轸星临水造龙宫，代代为官受皇封，富贵荣华增寿禄，库满仓盈自昌隆，埋葬文昌来照助，宅舍安宁不见凶，更有为官沾帝宠，婚姻龙子入龙宫。");
        }
    };
    public static final Map<String, String> SHOU = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.9
        private static final long serialVersionUID = -1;

        {
            put("东", "青龙");
            put("南", "朱雀");
            put("西", "白虎");
            put("北", "玄武");
        }
    };
    public static final String[] CHONG = {"午", "未", "申", "酉", "戌", "亥", "子", "丑", "寅", "卯", "辰", "巳"};
    public static final String[] CHONG_GAN = {"戊", "己", "庚", "辛", "壬", "癸", "甲", "乙", "丙", "丁"};
    public static final String[] CHONG_GAN_TIE = {"己", "戊", "辛", "庚", "癸", "壬", "乙", "甲", "丁", "丙"};
    public static final String[] CHONG_GAN_4 = {"庚", "辛", "壬", "癸", "", "", "甲", "乙", "丙", "丁"};
    public static final String[] HE_GAN_5 = {"己", "庚", "辛", "壬", "癸", "甲", "乙", "丙", "丁", "戊"};
    public static final String[] HE_ZHI_6 = {"丑", "子", "亥", "戌", "酉", "申", "未", "午", "巳", "辰", "卯", "寅"};
    public static final Map<String, String> SHA = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.10
        private static final long serialVersionUID = -1;

        {
            put("子", "南");
            put("丑", "东");
            put("寅", "北");
            put("卯", "西");
            put("辰", "南");
            put("巳", "东");
            put("午", "北");
            put("未", "西");
            put("申", "南");
            put("酉", "东");
            put("戌", "北");
            put("亥", "西");
        }
    };
    public static final Map<String, String> POSITION_DESC = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.11
        private static final long serialVersionUID = -1;

        {
            put("坎", "正北");
            put("艮", "东北");
            put("震", "正东");
            put("巽", "东南");
            put("离", "正南");
            put("坤", "西南");
            put("兑", "正西");
            put("乾", "西北");
            put("中", "中宫");
        }
    };
    public static final Map<String, String> GONG = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.12
        private static final long serialVersionUID = -1;

        {
            put("角", "东");
            put("井", "南");
            put("奎", "西");
            put("斗", "北");
            put("亢", "东");
            put("鬼", "南");
            put("娄", "西");
            put("牛", "北");
            put("氐", "东");
            put("柳", "南");
            put("胃", "西");
            put("女", "北");
            put("房", "东");
            put("星", "南");
            put("昴", "西");
            put("虚", "北");
            put("心", "东");
            put("张", "南");
            put("毕", "西");
            put("危", "北");
            put("尾", "东");
            put("翼", "南");
            put("觜", "西");
            put("室", "北");
            put("箕", "东");
            put("轸", "南");
            put("参", "西");
            put("壁", "北");
        }
    };
    public static final Map<String, String> ZHENG = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.13
        private static final long serialVersionUID = -1;

        {
            put("角", "木");
            put("井", "木");
            put("奎", "木");
            put("斗", "木");
            put("亢", "金");
            put("鬼", "金");
            put("娄", "金");
            put("牛", "金");
            put("氐", "土");
            put("柳", "土");
            put("胃", "土");
            put("女", "土");
            put("房", "日");
            put("星", "日");
            put("昴", "日");
            put("虚", "日");
            put("心", "月");
            put("张", "月");
            put("毕", "月");
            put("危", "月");
            put("尾", "火");
            put("翼", "火");
            put("觜", "火");
            put("室", "火");
            put("箕", "水");
            put("轸", "水");
            put("参", "水");
            put("壁", "水");
        }
    };
    public static final Map<String, String> ANIMAL = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.14
        private static final long serialVersionUID = -1;

        {
            put("角", "蛟");
            put("斗", "獬");
            put("奎", "狼");
            put("井", "犴");
            put("亢", "龙");
            put("牛", "牛");
            put("娄", "狗");
            put("鬼", "羊");
            put("女", "蝠");
            put("氐", "貉");
            put("胃", "彘");
            put("柳", "獐");
            put("房", "兔");
            put("虚", "鼠");
            put("昴", "鸡");
            put("星", "马");
            put("心", "狐");
            put("危", "燕");
            put("毕", "乌");
            put("张", "鹿");
            put("尾", "虎");
            put("室", "猪");
            put("觜", "猴");
            put("翼", "蛇");
            put("箕", "豹");
            put("壁", "獝");
            put("参", "猿");
            put("轸", "蚓");
        }
    };
    public static final Map<String, String> WU_XING_GAN = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.15
        private static final long serialVersionUID = -1;

        {
            put("甲", "木");
            put("乙", "木");
            put("丙", "火");
            put("丁", "火");
            put("戊", "土");
            put("己", "土");
            put("庚", "金");
            put("辛", "金");
            put("壬", "水");
            put("癸", "水");
        }
    };
    public static final Map<String, String> WU_XING_ZHI = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.16
        private static final long serialVersionUID = -1;

        {
            put("寅", "木");
            put("卯", "木");
            put("巳", "火");
            put("午", "火");
            put("辰", "土");
            put("丑", "土");
            put("戌", "土");
            put("未", "土");
            put("申", "金");
            put("酉", "金");
            put("亥", "水");
            put("子", "水");
        }
    };
    public static final Map<String, String> NAYIN = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.17
        private static final long serialVersionUID = -1;

        {
            put("甲子", "海中金");
            put("甲午", "沙中金");
            put("丙寅", "炉中火");
            put("丙申", "山下火");
            put("戊辰", "大林木");
            put("戊戌", "平地木");
            put("庚午", "路旁土");
            put("庚子", "壁上土");
            put("壬申", "剑锋金");
            put("壬寅", "金箔金");
            put("甲戌", "山头火");
            put("甲辰", "覆灯火");
            put("丙子", "涧下水");
            put("丙午", "天河水");
            put("戊寅", "城头土");
            put("戊申", "大驿土");
            put("庚辰", "白蜡金");
            put("庚戌", "钗钏金");
            put("壬午", "杨柳木");
            put("壬子", "桑柘木");
            put("甲申", "泉中水");
            put("甲寅", "大溪水");
            put("丙戌", "屋上土");
            put("丙辰", "沙中土");
            put("戊子", "霹雳火");
            put("戊午", "天上火");
            put("庚寅", "松柏木");
            put("庚申", "石榴木");
            put("壬辰", "长流水");
            put("壬戌", "大海水");
            put("乙丑", "海中金");
            put("乙未", "沙中金");
            put("丁卯", "炉中火");
            put("丁酉", "山下火");
            put("己巳", "大林木");
            put("己亥", "平地木");
            put("辛未", "路旁土");
            put("辛丑", "壁上土");
            put("癸酉", "剑锋金");
            put("癸卯", "金箔金");
            put("乙亥", "山头火");
            put("乙巳", "覆灯火");
            put("丁丑", "涧下水");
            put("丁未", "天河水");
            put("己卯", "城头土");
            put("己酉", "大驿土");
            put("辛巳", "白蜡金");
            put("辛亥", "钗钏金");
            put("癸未", "杨柳木");
            put("癸丑", "桑柘木");
            put("乙酉", "泉中水");
            put("乙卯", "大溪水");
            put("丁亥", "屋上土");
            put("丁巳", "沙中土");
            put("己丑", "霹雳火");
            put("己未", "天上火");
            put("辛卯", "松柏木");
            put("辛酉", "石榴木");
            put("癸巳", "长流水");
            put("癸亥", "大海水");
        }
    };
    public static final Map<String, String> SHI_SHEN = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.18
        private static final long serialVersionUID = -1;

        {
            put("甲甲", "比肩");
            put("甲乙", "劫财");
            put("甲丙", "食神");
            put("甲丁", "伤官");
            put("甲戊", "偏财");
            put("甲己", "正财");
            put("甲庚", "七杀");
            put("甲辛", "正官");
            put("甲壬", "偏印");
            put("甲癸", "正印");
            put("乙乙", "比肩");
            put("乙甲", "劫财");
            put("乙丁", "食神");
            put("乙丙", "伤官");
            put("乙己", "偏财");
            put("乙戊", "正财");
            put("乙辛", "七杀");
            put("乙庚", "正官");
            put("乙癸", "偏印");
            put("乙壬", "正印");
            put("丙丙", "比肩");
            put("丙丁", "劫财");
            put("丙戊", "食神");
            put("丙己", "伤官");
            put("丙庚", "偏财");
            put("丙辛", "正财");
            put("丙壬", "七杀");
            put("丙癸", "正官");
            put("丙甲", "偏印");
            put("丙乙", "正印");
            put("丁丁", "比肩");
            put("丁丙", "劫财");
            put("丁己", "食神");
            put("丁戊", "伤官");
            put("丁辛", "偏财");
            put("丁庚", "正财");
            put("丁癸", "七杀");
            put("丁壬", "正官");
            put("丁乙", "偏印");
            put("丁甲", "正印");
            put("戊戊", "比肩");
            put("戊己", "劫财");
            put("戊庚", "食神");
            put("戊辛", "伤官");
            put("戊壬", "偏财");
            put("戊癸", "正财");
            put("戊甲", "七杀");
            put("戊乙", "正官");
            put("戊丙", "偏印");
            put("戊丁", "正印");
            put("己己", "比肩");
            put("己戊", "劫财");
            put("己辛", "食神");
            put("己庚", "伤官");
            put("己癸", "偏财");
            put("己壬", "正财");
            put("己乙", "七杀");
            put("己甲", "正官");
            put("己丁", "偏印");
            put("己丙", "正印");
            put("庚庚", "比肩");
            put("庚辛", "劫财");
            put("庚壬", "食神");
            put("庚癸", "伤官");
            put("庚甲", "偏财");
            put("庚乙", "正财");
            put("庚丙", "七杀");
            put("庚丁", "正官");
            put("庚戊", "偏印");
            put("庚己", "正印");
            put("辛辛", "比肩");
            put("辛庚", "劫财");
            put("辛癸", "食神");
            put("辛壬", "伤官");
            put("辛乙", "偏财");
            put("辛甲", "正财");
            put("辛丁", "七杀");
            put("辛丙", "正官");
            put("辛己", "偏印");
            put("辛戊", "正印");
            put("壬壬", "比肩");
            put("壬癸", "劫财");
            put("壬甲", "食神");
            put("壬乙", "伤官");
            put("壬丙", "偏财");
            put("壬丁", "正财");
            put("壬戊", "七杀");
            put("壬己", "正官");
            put("壬庚", "偏印");
            put("壬辛", "正印");
            put("癸癸", "比肩");
            put("癸壬", "劫财");
            put("癸乙", "食神");
            put("癸甲", "伤官");
            put("癸丁", "偏财");
            put("癸丙", "正财");
            put("癸己", "七杀");
            put("癸戊", "正官");
            put("癸辛", "偏印");
            put("癸庚", "正印");
        }
    };
    public static final Map<String, List<String>> ZHI_HIDE_GAN = new HashMap<String, List<String>>() { // from class: com.nlf.calendar.util.LunarUtil.19
        private static final long serialVersionUID = -1;

        {
            put("子", Collections.nCopies(1, "癸"));
            put("丑", Arrays.asList("己", "癸", "辛"));
            put("寅", Arrays.asList("甲", "丙", "戊"));
            put("卯", Collections.nCopies(1, "乙"));
            put("辰", Arrays.asList("戊", "乙", "癸"));
            put("巳", Arrays.asList("丙", "庚", "戊"));
            put("午", Arrays.asList("丁", "己"));
            put("未", Arrays.asList("己", "丁", "乙"));
            put("申", Arrays.asList("庚", "壬", "戊"));
            put("酉", Collections.nCopies(1, "辛"));
            put("戌", Arrays.asList("戊", "辛", "丁"));
            put("亥", Arrays.asList("壬", "甲"));
        }
    };

    /* JADX INFO: renamed from: LU */
    public static final Map<String, String> f62246LU = new HashMap<String, String>() { // from class: com.nlf.calendar.util.LunarUtil.20
        private static final long serialVersionUID = -1;

        {
            put("甲", "寅");
            put("乙", "卯");
            put("丙", "巳");
            put("丁", "午");
            put("戊", "巳");
            put("己", "午");
            put("庚", "申");
            put("辛", "酉");
            put("壬", "亥");
            put("癸", "子");
            put("寅", "甲");
            put("卯", "乙");
            put("巳", "丙,戊");
            put("午", "丁,己");
            put("申", "庚");
            put("酉", "辛");
            put("亥", "壬");
            put("子", "癸");
        }
    };

    public static int getTimeZhiIndex(String str) {
        if (str == null) {
            return 0;
        }
        if (str.length() > 5) {
            str = str.substring(0, 5);
        }
        int i = 1;
        int i2 = 1;
        while (i < 22) {
            StringBuilder sb = new StringBuilder();
            sb.append(i < 10 ? "0" : "");
            sb.append(i);
            sb.append(":00");
            if (str.compareTo(sb.toString()) >= 0) {
                StringBuilder sb2 = new StringBuilder();
                int i3 = i + 1;
                sb2.append(i3 < 10 ? "0" : "");
                sb2.append(i3);
                sb2.append(":59");
                if (str.compareTo(sb2.toString()) <= 0) {
                    return i2;
                }
            }
            i2++;
            i += 2;
        }
        return 0;
    }
}
