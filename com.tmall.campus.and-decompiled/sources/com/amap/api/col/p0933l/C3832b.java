package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.amap.api.services.district.DistrictSearchQuery;
import com.autonavi.aps.amapapi.trans.C5622b;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.3l.b */
/* JADX INFO: compiled from: GeoFenceNetManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3832b {

    /* JADX INFO: renamed from: a */
    public C4012ht f6031a;

    public C3832b(Context context) {
        this.f6031a = null;
        try {
            C3950fl.m4452a().m4457a(context);
        } catch (Throwable unused) {
        }
        this.f6031a = C4012ht.m4964a();
    }

    /* JADX INFO: renamed from: a */
    public final String m3479a(Context context, String str, String str2, String str3, String str4, String str5) {
        Map<String, String> mapM3477b = m3477b(context, str2, str3, str4, str5, null, null, null);
        mapM3477b.put("children", "1");
        mapM3477b.put(UTDataCollectorNodeColumn.PAGE, "1");
        mapM3477b.put("extensions", "base");
        return m3481a(context, str, mapM3477b);
    }

    /* JADX INFO: renamed from: a */
    public final String m3480a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Map<String, String> mapM3477b = m3477b(context, str2, str3, null, str4, str5, str6, str7);
        mapM3477b.put("children", "1");
        mapM3477b.put(UTDataCollectorNodeColumn.PAGE, "1");
        mapM3477b.put("extensions", "base");
        return m3481a(context, str, mapM3477b);
    }

    /* JADX INFO: renamed from: a */
    public final String m3478a(Context context, String str, String str2) {
        Map<String, String> mapM3477b = m3477b(context, str2, null, null, null, null, null, null);
        mapM3477b.put("extensions", "all");
        mapM3477b.put("subdistrict", "0");
        return m3481a(context, str, mapM3477b);
    }

    /* JADX INFO: renamed from: a */
    public final String m3481a(Context context, String str, Map<String, String> map) {
        try {
            HashMap map2 = new HashMap(16);
            C5622b c5622b = new C5622b();
            map2.clear();
            map2.put("Content-Type", "application/x-www-form-urlencoded");
            map2.put("Connection", "Keep-Alive");
            map2.put(RequestParamsUtils.USER_AGENT_KEY, "AMAP_Location_SDK_Android 6.2.0");
            String strM4359a = C3947fi.m4359a();
            String strM4361a = C3947fi.m4361a(context, strM4359a, C3957fs.m4540b(map));
            map.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, strM4359a);
            map.put("scode", strM4361a);
            c5622b.m17572b(map);
            c5622b.m17569a(map2);
            c5622b.m17568a(str);
            c5622b.setProxy(C3955fq.m4500a(context));
            c5622b.setConnectionTimeout(C5628b.f20864i);
            c5622b.setSoTimeout(C5628b.f20864i);
            try {
                return new String(C4012ht.m4966a(c5622b).f7381a, SymbolExpUtil.CHARSET_UTF8);
            } catch (Throwable th) {
                C5628b.m17647a(th, "GeoFenceNetManager", TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST);
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Map<String, String> m3477b(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        HashMap map = new HashMap(16);
        map.put("key", C3945fg.m4293f(context));
        if (!TextUtils.isEmpty(str)) {
            map.put("keywords", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("types", str2);
        }
        if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
            map.put("location", str6 + SymbolExpUtil.SYMBOL_COMMA + str5);
        }
        if (!TextUtils.isEmpty(str3)) {
            map.put(DistrictSearchQuery.KEYWORDS_CITY, str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            map.put(TypedValues.CycleType.S_WAVE_OFFSET, str4);
        }
        if (!TextUtils.isEmpty(str7)) {
            map.put(BQCCameraParam.FOCUS_AREA_RADIUS, str7);
        }
        return map;
    }
}
