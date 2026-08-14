package com.nlf.calendar.util;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SolarUtil {
    public static final String[] WEEK = {"日", "一", "二", "三", "四", "五", "六"};
    public static final int[] DAYS_OF_MONTH = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    public static final String[] XINGZUO = {"白羊", "金牛", "双子", "巨蟹", "狮子", "处女", "天秤", "天蝎", "射手", "摩羯", "水瓶", "双鱼"};
    public static final Map<String, String> FESTIVAL = new HashMap<String, String>() { // from class: com.nlf.calendar.util.SolarUtil.1
        private static final long serialVersionUID = -1;

        {
            put("1-1", "元旦节");
            put("2-14", "情人节");
            put("3-8", "妇女节");
            put("3-12", "植树节");
            put("3-15", "消费者权益日");
            put("4-1", "愚人节");
            put("5-1", "劳动节");
            put("5-4", "青年节");
            put("6-1", "儿童节");
            put("7-1", "建党节");
            put("8-1", "建军节");
            put("9-10", "教师节");
            put("10-1", "国庆节");
            put("10-31", "万圣节前夜");
            put("11-1", "万圣节");
            put("12-24", "平安夜");
            put("12-25", "圣诞节");
        }
    };
    public static final Map<String, String> WEEK_FESTIVAL = new HashMap<String, String>() { // from class: com.nlf.calendar.util.SolarUtil.2
        private static final long serialVersionUID = -1;

        {
            put("3-0-1", "全国中小学生安全教育日");
            put("5-2-0", "母亲节");
            put("6-3-0", "父亲节");
            put("11-4-4", "感恩节");
        }
    };
    public static final Map<String, List<String>> OTHER_FESTIVAL = new HashMap<String, List<String>>() { // from class: com.nlf.calendar.util.SolarUtil.3
        private static final long serialVersionUID = -1;

        {
            put("1-8", Collections.nCopies(1, "周恩来逝世纪念日"));
            put("1-10", Collections.nCopies(1, "中国人民警察节"));
            put("1-14", Collections.nCopies(1, "日记情人节"));
            put("1-21", Collections.nCopies(1, "列宁逝世纪念日"));
            put("1-26", Collections.nCopies(1, "国际海关日"));
            put("1-27", Collections.nCopies(1, "国际大屠杀纪念日"));
            put("2-2", Collections.nCopies(1, "世界湿地日"));
            put("2-4", Collections.nCopies(1, "世界抗癌日"));
            put("2-7", Collections.nCopies(1, "京汉铁路罢工纪念日"));
            put("2-10", Collections.nCopies(1, "国际气象节"));
            put("2-19", Collections.nCopies(1, "邓小平逝世纪念日"));
            put("2-20", Collections.nCopies(1, "世界社会公正日"));
            put("2-21", Collections.nCopies(1, "国际母语日"));
            put("2-24", Collections.nCopies(1, "第三世界青年日"));
            put("3-1", Collections.nCopies(1, "国际海豹日"));
            put("3-3", Arrays.asList("世界野生动植物日", "全国爱耳日"));
            put("3-5", Arrays.asList("周恩来诞辰纪念日", "中国青年志愿者服务日"));
            put("3-6", Collections.nCopies(1, "世界青光眼日"));
            put("3-7", Collections.nCopies(1, "女生节"));
            put("3-12", Collections.nCopies(1, "孙中山逝世纪念日"));
            put("3-14", Arrays.asList("马克思逝世纪念日", "白色情人节"));
            put("3-17", Collections.nCopies(1, "国际航海日"));
            put("3-18", Arrays.asList("全国科技人才活动日", "全国爱肝日"));
            put("3-20", Collections.nCopies(1, "国际幸福日"));
            put("3-21", Arrays.asList("世界森林日", "世界睡眠日", "国际消除种族歧视日"));
            put("3-22", Collections.nCopies(1, "世界水日"));
            put("3-23", Collections.nCopies(1, "世界气象日"));
            put("3-24", Collections.nCopies(1, "世界防治结核病日"));
            put("3-29", Collections.nCopies(1, "中国黄花岗七十二烈士殉难纪念日"));
            put("4-2", Arrays.asList("国际儿童图书日", "世界自闭症日"));
            put("4-4", Collections.nCopies(1, "国际地雷行动日"));
            put("4-7", Collections.nCopies(1, "世界卫生日"));
            put("4-8", Collections.nCopies(1, "国际珍稀动物保护日"));
            put("4-12", Collections.nCopies(1, "世界航天日"));
            put("4-14", Collections.nCopies(1, "黑色情人节"));
            put("4-15", Collections.nCopies(1, "全民国家安全教育日"));
            put("4-22", Arrays.asList("世界地球日", "列宁诞辰纪念日"));
            put("4-23", Collections.nCopies(1, "世界读书日"));
            put("4-24", Collections.nCopies(1, "中国航天日"));
            put("4-25", Collections.nCopies(1, "儿童预防接种宣传日"));
            put("4-26", Arrays.asList("世界知识产权日", "全国疟疾日"));
            put("4-28", Collections.nCopies(1, "世界安全生产与健康日"));
            put("4-30", Collections.nCopies(1, "全国交通安全反思日"));
            put("5-2", Collections.nCopies(1, "世界金枪鱼日"));
            put("5-3", Collections.nCopies(1, "世界新闻自由日"));
            put("5-5", Collections.nCopies(1, "马克思诞辰纪念日"));
            put("5-8", Collections.nCopies(1, "世界红十字日"));
            put("5-11", Collections.nCopies(1, "世界肥胖日"));
            put("5-12", Arrays.asList("全国防灾减灾日", "护士节"));
            put("5-14", Collections.nCopies(1, "玫瑰情人节"));
            put("5-15", Collections.nCopies(1, "国际家庭日"));
            put("5-19", Collections.nCopies(1, "中国旅游日"));
            put("5-20", Collections.nCopies(1, "网络情人节"));
            put("5-22", Collections.nCopies(1, "国际生物多样性日"));
            put("5-25", Collections.nCopies(1, "525心理健康节"));
            put("5-27", Collections.nCopies(1, "上海解放日"));
            put("5-29", Collections.nCopies(1, "国际维和人员日"));
            put("5-30", Collections.nCopies(1, "中国五卅运动纪念日"));
            put("5-31", Collections.nCopies(1, "世界无烟日"));
            put("6-3", Collections.nCopies(1, "世界自行车日"));
            put("6-5", Collections.nCopies(1, "世界环境日"));
            put("6-6", Collections.nCopies(1, "全国爱眼日"));
            put("6-8", Collections.nCopies(1, "世界海洋日"));
            put("6-11", Collections.nCopies(1, "中国人口日"));
            put("6-14", Arrays.asList("世界献血日", "亲亲情人节"));
            put("6-17", Collections.nCopies(1, "世界防治荒漠化与干旱日"));
            put("6-20", Collections.nCopies(1, "世界难民日"));
            put("6-21", Collections.nCopies(1, "国际瑜伽日"));
            put("6-25", Collections.nCopies(1, "全国土地日"));
            put("6-26", Arrays.asList("国际禁毒日", "联合国宪章日"));
            put("7-1", Collections.nCopies(1, "香港回归纪念日"));
            put("7-6", Arrays.asList("国际接吻日", "朱德逝世纪念日"));
            put("7-7", Collections.nCopies(1, "七七事变纪念日"));
            put("7-11", Arrays.asList("世界人口日", "中国航海日"));
            put("7-14", Collections.nCopies(1, "银色情人节"));
            put("7-18", Collections.nCopies(1, "曼德拉国际日"));
            put("7-30", Collections.nCopies(1, "国际友谊日"));
            put("8-3", Collections.nCopies(1, "男人节"));
            put("8-5", Collections.nCopies(1, "恩格斯逝世纪念日"));
            put("8-6", Collections.nCopies(1, "国际电影节"));
            put("8-8", Collections.nCopies(1, "全民健身日"));
            put("8-9", Collections.nCopies(1, "国际土著人日"));
            put("8-12", Collections.nCopies(1, "国际青年节"));
            put("8-14", Collections.nCopies(1, "绿色情人节"));
            put("8-19", Arrays.asList("世界人道主义日", "中国医师节"));
            put("8-22", Collections.nCopies(1, "邓小平诞辰纪念日"));
            put("8-29", Collections.nCopies(1, "全国测绘法宣传日"));
            put("9-3", Collections.nCopies(1, "中国抗日战争胜利纪念日"));
            put("9-5", Collections.nCopies(1, "中华慈善日"));
            put("9-8", Collections.nCopies(1, "世界扫盲日"));
            put("9-9", Arrays.asList("毛泽东逝世纪念日", "全国拒绝酒驾日"));
            put("9-14", Arrays.asList("世界清洁地球日", "相片情人节"));
            put("9-15", Collections.nCopies(1, "国际民主日"));
            put("9-16", Collections.nCopies(1, "国际臭氧层保护日"));
            put("9-17", Collections.nCopies(1, "世界骑行日"));
            put("9-18", Collections.nCopies(1, "九一八事变纪念日"));
            put("9-20", Collections.nCopies(1, "全国爱牙日"));
            put("9-21", Collections.nCopies(1, "国际和平日"));
            put("9-27", Collections.nCopies(1, "世界旅游日"));
            put("9-30", Collections.nCopies(1, "中国烈士纪念日"));
            put("10-1", Collections.nCopies(1, "国际老年人日"));
            put("10-2", Collections.nCopies(1, "国际非暴力日"));
            put("10-4", Collections.nCopies(1, "世界动物日"));
            put("10-11", Collections.nCopies(1, "国际女童日"));
            put("10-10", Collections.nCopies(1, "辛亥革命纪念日"));
            put("10-13", Arrays.asList("国际减轻自然灾害日", "中国少年先锋队诞辰日"));
            put("10-14", Collections.nCopies(1, "葡萄酒情人节"));
            put("10-16", Collections.nCopies(1, "世界粮食日"));
            put("10-17", Collections.nCopies(1, "全国扶贫日"));
            put("10-20", Collections.nCopies(1, "世界统计日"));
            put("10-24", Arrays.asList("世界发展信息日", "程序员节"));
            put("10-25", Collections.nCopies(1, "抗美援朝纪念日"));
            put("11-5", Collections.nCopies(1, "世界海啸日"));
            put("11-8", Collections.nCopies(1, "记者节"));
            put("11-9", Collections.nCopies(1, "全国消防日"));
            put("11-11", Collections.nCopies(1, "光棍节"));
            put("11-12", Collections.nCopies(1, "孙中山诞辰纪念日"));
            put("11-14", Collections.nCopies(1, "电影情人节"));
            put("11-16", Collections.nCopies(1, "国际宽容日"));
            put("11-17", Collections.nCopies(1, "国际大学生节"));
            put("11-19", Collections.nCopies(1, "世界厕所日"));
            put("11-28", Collections.nCopies(1, "恩格斯诞辰纪念日"));
            put("11-29", Collections.nCopies(1, "国际声援巴勒斯坦人民日"));
            put("12-1", Collections.nCopies(1, "世界艾滋病日"));
            put("12-2", Collections.nCopies(1, "全国交通安全日"));
            put("12-3", Collections.nCopies(1, "世界残疾人日"));
            put("12-4", Collections.nCopies(1, "全国法制宣传日"));
            put("12-5", Arrays.asList("世界弱能人士日", "国际志愿人员日"));
            put("12-7", Collections.nCopies(1, "国际民航日"));
            put("12-9", Arrays.asList("世界足球日", "国际反腐败日"));
            put("12-10", Collections.nCopies(1, "世界人权日"));
            put("12-11", Collections.nCopies(1, "国际山岳日"));
            put("12-12", Collections.nCopies(1, "西安事变纪念日"));
            put("12-13", Collections.nCopies(1, "国家公祭日"));
            put("12-14", Collections.nCopies(1, "拥抱情人节"));
            put("12-18", Collections.nCopies(1, "国际移徙者日"));
            put("12-26", Collections.nCopies(1, "毛泽东诞辰纪念日"));
        }
    };

    public static boolean isLeapYear(int i) {
        return i < 1600 ? i % 4 == 0 : (i % 4 == 0 && i % 100 != 0) || i % 400 == 0;
    }

    public static int getDaysOfYear(int i) {
        if (1582 == i) {
            return MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT;
        }
        if (isLeapYear(i)) {
            return MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DECODE_TIME;
        }
        return 365;
    }

    public static int getDaysOfMonth(int i, int i2) {
        if (1582 == i && 10 == i2) {
            return 21;
        }
        int i3 = i2 - 1;
        int i4 = DAYS_OF_MONTH[i3];
        return (i3 == 1 && isLeapYear(i)) ? i4 + 1 : i4;
    }

    public static int getDaysInYear(int i, int i2, int i3) {
        int daysOfMonth = 0;
        for (int i4 = 1; i4 < i2; i4++) {
            daysOfMonth += getDaysOfMonth(i, i4);
        }
        if (1582 == i && 10 == i2) {
            if (i3 >= 15) {
                i3 -= 10;
            } else if (i3 > 4) {
                throw new IllegalArgumentException(String.format("wrong solar year %d month %d day %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
            }
        }
        return daysOfMonth + i3;
    }

    public static int getDaysBetween(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i == i4) {
            return getDaysInYear(i4, i5, i6) - getDaysInYear(i, i2, i3);
        }
        if (i > i4) {
            int daysOfYear = getDaysOfYear(i4) - getDaysInYear(i4, i5, i6);
            while (true) {
                i4++;
                if (i4 < i) {
                    daysOfYear += getDaysOfYear(i4);
                } else {
                    return -(daysOfYear + getDaysInYear(i, i2, i3));
                }
            }
        } else {
            int daysOfYear2 = getDaysOfYear(i) - getDaysInYear(i, i2, i3);
            while (true) {
                i++;
                if (i < i4) {
                    daysOfYear2 += getDaysOfYear(i);
                } else {
                    return daysOfYear2 + getDaysInYear(i4, i5, i6);
                }
            }
        }
    }
}
