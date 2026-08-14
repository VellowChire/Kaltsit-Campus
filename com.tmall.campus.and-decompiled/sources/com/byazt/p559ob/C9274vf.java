package com.byazt.p559ob;

import android.text.TextUtils;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p622rc.C9709a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p767xh.C10726dt;
import com.byazt.xlh.InterfaceC10751t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.ubixnow.ooooo.oOO000o;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.Period;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ob.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 103, 16})
public class C9274vf {

    /* JADX INFO: renamed from: vf */
    public static final InterfaceC10751t f41183vf = C10726dt.m52709vf(C8157vf.m36867l().m36892ju(), "gm_tt_user_live_day_time");

    /* JADX INFO: renamed from: a */
    public static final SimpleDateFormat f41181a = new SimpleDateFormat(oOO000o.OooO00o);

    /* JADX INFO: renamed from: t */
    public static final Calendar f41182t = Calendar.getInstance();

    /* JADX INFO: renamed from: vf */
    public static void m43828vf() {
        C8651a.m40000a("AdLoadDynamicParamHandler", "recordUserLiveDay start => enableDynamicPolicy:" + C8155a.m36855a().m41542yq());
        if (C8155a.m36855a().m41542yq()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strM43821mj = m43821mj();
            C8651a.m40000a("AdLoadDynamicParamHandler", "当前日期(key)：".concat(String.valueOf(strM43821mj)));
            InterfaceC10751t interfaceC10751t = f41183vf;
            if (interfaceC10751t.getBoolean(strM43821mj, false)) {
                C8651a.m40000a("AdLoadDynamicParamHandler", "key=" + strM43821mj + "，同一天，不再重新记录");
                return;
            }
            if (TextUtils.isEmpty(interfaceC10751t.getString("start_index", null))) {
                interfaceC10751t.put("start_index", strM43821mj);
                C8651a.m40000a("AdLoadDynamicParamHandler", "START_INDEX=".concat(String.valueOf(strM43821mj)));
            }
            interfaceC10751t.put(strM43821mj, true);
            interfaceC10751t.put("user_live_times", interfaceC10751t.getInt("user_live_times", 0) + 1);
            String string = interfaceC10751t.getString("start_index", null);
            if (!TextUtils.equals(string, strM43821mj)) {
                try {
                    SimpleDateFormat simpleDateFormat = f41181a;
                    Date date = simpleDateFormat.parse(string);
                    Date date2 = simpleDateFormat.parse(strM43821mj);
                    if (date2 == null) {
                        date2 = new Date();
                    }
                    if (date != null) {
                        int iM43825vf = m43825vf(date.getTime(), date2.getTime());
                        int iM41469dg = C8155a.m36855a().m41469dg();
                        if (iM41469dg - iM43825vf < 0) {
                            int i = iM43825vf - iM41469dg;
                            String strM43827vf = m43827vf(date, i);
                            if (!TextUtils.isEmpty(strM43827vf)) {
                                interfaceC10751t.put("start_index", strM43827vf);
                                m43831vf(string, date, i);
                            }
                            C8651a.m40000a("AdLoadDynamicParamHandler", "old-startIndex:" + string + ",diff=" + i + ",new-startIndex:" + strM43827vf);
                        }
                    }
                } catch (ParseException e) {
                    C8651a.m40003dt("AdLoadDynamicParamHandler", "计算生成日期出错：" + e.getMessage());
                }
            } else {
                C8651a.m40000a("AdLoadDynamicParamHandler", "startDay:" + string + ",key=" + strM43821mj + "，同一天，不处理");
            }
            C8651a.m40000a("AdLoadDynamicParamHandler", "recordUserLiveDay方法，执行耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m43831vf(String str, Date date, int i) {
        if (i == 1) {
            InterfaceC10751t interfaceC10751t = f41183vf;
            if (interfaceC10751t.getBoolean(str, false)) {
                interfaceC10751t.put("user_live_times", Math.max(interfaceC10751t.getInt("user_live_times", 0) - 1, 0));
            }
            interfaceC10751t.remove(str);
            return;
        }
        int i2 = 0;
        while (i2 < i) {
            i2++;
            String strM43827vf = m43827vf(date, i2);
            InterfaceC10751t interfaceC10751t2 = f41183vf;
            if (interfaceC10751t2.getBoolean(strM43827vf, false)) {
                interfaceC10751t2.put("user_live_times", Math.max(interfaceC10751t2.getInt("user_live_times", 0) - 1, 0));
            }
            interfaceC10751t2.remove(strM43827vf);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m43813a() {
        if (C8155a.m36855a().m41542yq()) {
            return f41183vf.getInt("user_live_times", 0);
        }
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public static void m43829vf(String str) {
        if (!C8155a.m36855a().m41542yq() || str == null) {
            return;
        }
        m43830vf(str, "_dislike_count_");
    }

    /* JADX INFO: renamed from: a */
    public static int m43814a(String str) {
        if (!C8155a.m36855a().m41542yq() || str == null) {
            return -1;
        }
        return m43818g(f41183vf.getString(m43815a(str, "_dislike_count_"), ""));
    }

    /* JADX INFO: renamed from: t */
    public static void m43824t(String str) {
        if (!C8155a.m36855a().m41542yq() || str == null) {
            return;
        }
        m43830vf(str, "_show_count_");
    }

    /* JADX INFO: renamed from: dt */
    public static int m43817dt(String str) {
        if (!C8155a.m36855a().m41542yq() || str == null) {
            return -1;
        }
        return m43818g(f41183vf.getString(m43815a(str, "_show_count_"), null));
    }

    /* JADX INFO: renamed from: i */
    public static void m43820i(String str) {
        if (!C8155a.m36855a().m41542yq() || str == null) {
            return;
        }
        m43830vf(str, "_click_count_");
    }

    /* JADX INFO: renamed from: w */
    public static int m43833w(String str) {
        if (!C8155a.m36855a().m41542yq() || str == null) {
            return -1;
        }
        return m43818g(f41183vf.getString(m43815a(str, "_click_count_"), null));
    }

    /* JADX INFO: renamed from: t */
    public static void m43823t() {
        C8651a.m40000a("AdLoadDynamicParamHandler", "recordSameDaySdkStartTimes start => enableDynamicPolicy:" + C8155a.m36855a().m41542yq());
        if (C8155a.m36855a().m41542yq()) {
            m43830vf((String) null, "tt_sdk_start_count_");
        }
    }

    /* JADX INFO: renamed from: dt */
    public static int m43816dt() {
        if (C8155a.m36855a().m41542yq()) {
            return m43818g(f41183vf.getString("tt_sdk_start_count_", null));
        }
        return -1;
    }

    /* JADX INFO: renamed from: mj */
    public static void m43822mj(String str) {
        if (!C8155a.m36855a().m41542yq() || str == null) {
            return;
        }
        String strM43815a = m43815a(str, "_show_current_time_");
        String strM43815a2 = m43815a(str, "_show_last_time_");
        InterfaceC10751t interfaceC10751t = f41183vf;
        String string = interfaceC10751t.getString("_show_gap_time_day", null);
        String strM43821mj = m43821mj();
        C8651a.m40000a("AdLoadDynamicParamHandler", "recordSameDayTwoAdIntervalTime curKey:" + strM43815a + ",lastKey :" + strM43815a2 + ",today:" + strM43821mj + ",recordDate:" + string);
        if (!TextUtils.equals(string, strM43821mj)) {
            interfaceC10751t.put(strM43815a2, 0L);
            interfaceC10751t.put(strM43815a, System.currentTimeMillis());
            interfaceC10751t.put("_show_gap_time_day", strM43821mj);
        } else {
            interfaceC10751t.put(strM43815a2, interfaceC10751t.getLong(strM43815a, 0L));
            interfaceC10751t.put(strM43815a, System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: y */
    public static long m43835y(String str) {
        if (!C8155a.m36855a().m41542yq() || str == null) {
            return -1L;
        }
        String strM43815a = m43815a(str, "_show_current_time_");
        String strM43815a2 = m43815a(str, "_show_last_time_");
        InterfaceC10751t interfaceC10751t = f41183vf;
        if (!TextUtils.equals(interfaceC10751t.getString("_show_gap_time_day", null), m43821mj())) {
            return 0L;
        }
        long j = interfaceC10751t.getLong(strM43815a2, 0L);
        if (j == 0) {
            return 0L;
        }
        if (interfaceC10751t.getLong(strM43815a, 0L) - j < 0) {
            return 0L;
        }
        return Math.round(r0 / 1000.0f);
    }

    /* JADX INFO: renamed from: i */
    public static int m43819i() {
        if (C8155a.m36855a().m41542yq()) {
            return m43825vf(C8157vf.m36867l().m36906t(), System.currentTimeMillis());
        }
        return -1;
    }

    /* JADX INFO: renamed from: w */
    public static long m43834w() {
        if (!C8155a.m36855a().m41542yq()) {
            return -1L;
        }
        float fM36888i = C8157vf.m36867l().m36888i() / 60000.0f;
        if (fM36888i <= 0.0f || fM36888i >= 1.0f) {
            return Math.round(fM36888i);
        }
        return 1L;
    }

    /* JADX INFO: renamed from: vf */
    private static void m43830vf(String str, String str2) {
        String strM43815a = m43815a(str, str2);
        String strM43821mj = m43821mj();
        InterfaceC10751t interfaceC10751t = f41183vf;
        String string = interfaceC10751t.getString(strM43815a, null);
        C8651a.m40000a("AdLoadDynamicParamHandler", "saveTomGlobalStorageByAction key:" + strM43815a + ",old value:" + string);
        int i = 1;
        if (!TextUtils.isEmpty(string)) {
            String[] strArrSplit = string.split("_");
            if (strArrSplit.length == 2) {
                String str3 = strArrSplit[0];
                if (!TextUtils.isEmpty(str3) && TextUtils.equals(strM43821mj, str3)) {
                    i = 1 + Integer.parseInt(strArrSplit[1]);
                    strM43821mj = str3;
                }
                string = m43826vf(strM43821mj, i);
            }
            C8651a.m40000a("AdLoadDynamicParamHandler", "saveTomGlobalStorageByAction key:" + strM43815a + "，new value：" + string);
            interfaceC10751t.put(strM43815a, string);
            return;
        }
        interfaceC10751t.put(strM43815a, m43826vf(strM43821mj, 1));
        C8651a.m40000a("AdLoadDynamicParamHandler", "saveTomGlobalStorageByAction 首次记录 key:" + strM43815a + "，new value：" + m43826vf(strM43821mj, 1));
    }

    /* JADX INFO: renamed from: vf */
    private static String m43826vf(String str, int i) {
        return str + "_" + i;
    }

    /* JADX INFO: renamed from: g */
    private static int m43818g(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length != 2 || (str2 = strArrSplit[1]) == null) {
            return 0;
        }
        return Integer.parseInt(str2);
    }

    /* JADX INFO: renamed from: vf */
    private static int m43825vf(long j, long j2) {
        return Period.between(Instant.ofEpochMilli(j).atZone(ZoneId.systemDefault()).toLocalDate(), Instant.ofEpochMilli(j2).atZone(ZoneId.systemDefault()).toLocalDate()).getDays();
    }

    /* JADX INFO: renamed from: a */
    private static String m43815a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str + str2;
    }

    /* JADX INFO: renamed from: mj */
    private static String m43821mj() {
        return f41181a.format(new Date());
    }

    /* JADX INFO: renamed from: vf */
    private static String m43827vf(Date date, int i) {
        if (date == null) {
            return null;
        }
        Calendar calendar = f41182t;
        calendar.setTime(date);
        calendar.add(5, i);
        return f41181a.format(calendar.getTime());
    }

    /* JADX INFO: renamed from: vf */
    public static void m43832vf(List<AbstractC10288t> list, C9709a c9709a) {
        if (!C8155a.m36855a().m41542yq() || list == null || c9709a == null) {
            return;
        }
        for (AbstractC10288t abstractC10288t : list) {
            if (abstractC10288t != null) {
                abstractC10288t.getMediaExtraInfo().put(MediationConstant.KEY_GM_PRIME_RIT, c9709a.m46629po());
            }
        }
    }
}
