package com.meishu.sdk.core.utils;

import com.google.gson.Gson;
import com.meishu.sdk.core.AdSdk;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.v0 */
/* JADX INFO: compiled from: RecordUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16127v0 {

    /* JADX INFO: renamed from: a */
    public static HashMap<String, a> f60328a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public static final Gson f60329b = new Gson();

    /* JADX INFO: renamed from: c */
    public static HashMap<String, HashMap<String, RecordBean>> f60330c;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.v0$a */
    /* JADX INFO: compiled from: RecordUtil.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public boolean f60331a;

        /* JADX INFO: renamed from: b */
        public boolean f60332b;
    }

    /* JADX INFO: renamed from: a */
    public static void m71994a(String str, int i) {
        try {
            HashMap<String, RecordBean> mapM71993a = m71993a();
            if (mapM71993a == null) {
                mapM71993a = new HashMap<>();
            }
            RecordBean recordBean = mapM71993a.get(str);
            if (recordBean == null) {
                recordBean = new RecordBean();
            }
            recordBean.setPid(str);
            switch (i) {
                case 1:
                    recordBean.setLoadNum(recordBean.getLoadNum() + 1);
                    break;
                case 2:
                    recordBean.setLoadSucc(recordBean.getLoadSucc() + 1);
                    break;
                case 3:
                    recordBean.setExposureNum(recordBean.getExposureNum() + 1);
                    break;
                case 4:
                    recordBean.setClickNum(recordBean.getClickNum() + 1);
                    break;
                case 5:
                    recordBean.setDynamicClickNum(recordBean.getDynamicClickNum() + 1);
                    break;
                case 6:
                    recordBean.setLastDynamicLoadedTime(System.currentTimeMillis());
                    break;
                case 7:
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    recordBean.setLastDynamicClickTime(jCurrentTimeMillis);
                    recordBean.setLastClickTime(jCurrentTimeMillis);
                    C16114r.m71956a().m71963b("last_dynamic_time", jCurrentTimeMillis);
                    C16114r.m71956a().m71963b("last_click_time", jCurrentTimeMillis);
                    break;
                case 8:
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    recordBean.setLastClickTime(jCurrentTimeMillis2);
                    C16114r.m71956a().m71963b("last_click_time", jCurrentTimeMillis2);
                    break;
            }
            mapM71993a.put(str, recordBean);
            m71995a(mapM71993a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71995a(HashMap<String, RecordBean> map) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(oOO000o.OooO00o, Locale.CHINESE);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8:00"));
            String str = simpleDateFormat.format(new Date(jCurrentTimeMillis));
            if (f60330c == null) {
                f60330c = new HashMap<>();
            }
            f60330c.put(str, map);
            RecordMapBean recordMapBean = new RecordMapBean();
            recordMapBean.setDateRecordMap(f60330c);
            C16114r.m71956a().m71964b("record_data", f60329b.toJson(recordMapBean));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, RecordBean> m71993a() {
        try {
            RecordMapBean recordMapBean = (RecordMapBean) f60329b.fromJson(C16114r.m71956a().m71960a("record_data") ? C16114r.m71956a().m71959a("record_data", "") : AdSdk.getSharedPreferences().getString("record_data", ""), RecordMapBean.class);
            if (recordMapBean == null) {
                return null;
            }
            HashMap<String, HashMap<String, RecordBean>> dateRecordMap = recordMapBean.getDateRecordMap();
            if (dateRecordMap == null) {
                dateRecordMap = new HashMap<>();
            }
            Calendar calendar = Calendar.getInstance();
            return dateRecordMap.get(String.format("%04d-%02d-%02d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5))));
        } catch (Throwable unused) {
            return null;
        }
    }
}
