package com.huawei.updatesdk.p874b.p884h;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p053c.C3657a;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p861a.p866d.p867h.C12806c;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.h.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12851a {

    /* JADX INFO: renamed from: b */
    private static final Map<Integer, String> f54069b;

    /* JADX INFO: renamed from: c */
    private static C12851a f54070c;

    /* JADX INFO: renamed from: a */
    private int f54071a;

    static {
        HashMap map = new HashMap();
        f54069b = map;
        f54070c = new C12851a();
        map.put(1, "1.0");
        map.put(2, "1.5");
        map.put(3, "1.6");
        map.put(4, "2.0");
        map.put(5, "2.0");
        map.put(6, "2.3");
        map.put(7, DXMonitorConstant.DX_MONITOR_VERSION);
        map.put(8, "3.0.5");
        map.put(8, "3.1");
        map.put(9, "4.0");
        map.put(10, "4.1");
        map.put(11, "5.0");
        map.put(12, "5.1");
    }

    private C12851a() {
        this.f54071a = 0;
        int iM57881c = m57881c();
        this.f54071a = iM57881c;
        if (iM57881c == 0) {
            this.f54071a = m57880b();
        }
        C12796a.m57640a("EMUISupportUtil", "emuiVersion:" + this.f54071a);
    }

    /* JADX INFO: renamed from: a */
    private String m57879a(String str) {
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("_");
            if (strArrSplit.length == 2) {
                return strArrSplit[1];
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    private int m57880b() {
        String strM57879a = m57879a(C12806c.m57687a(C3657a.f4932a, ""));
        if (TextUtils.isEmpty(strM57879a)) {
            return 0;
        }
        for (Map.Entry<Integer, String> entry : f54069b.entrySet()) {
            if (strM57879a.equals(entry.getValue())) {
                return entry.getKey().intValue();
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    private int m57881c() {
        return C12806c.m57684a("ro.build.hw_emui_api_level", 0);
    }

    /* JADX INFO: renamed from: d */
    public static C12851a m57882d() {
        return f54070c;
    }

    /* JADX INFO: renamed from: a */
    public int m57883a() {
        return this.f54071a;
    }
}
