package com.ubix.ssp.p1504ad.p1509e.p1525s;

import android.os.Build;
import android.text.TextUtils;
import com.ubix.ssp.open.UBiXInitManger;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23330u;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.f */
/* JADX INFO: loaded from: classes7.dex */
public class C23239f {
    /* JADX INFO: renamed from: a */
    public static String m79634a() {
        try {
            String strM80234d = C23330u.m80234d(C23312c.m80008e(), "ubix_sp_tower", "server_replace_url");
            System.out.println("------sNetEnvironment: " + UBiXInitManger.f73742b);
            return UBiXInitManger.f73742b == UBiXInitManger.EnumC23451a.ONLINE ? TextUtils.isEmpty(strM80234d) ? "https://tx-cfg-u1.ubixioe.com/mob/sdk/" : strM80234d : TextUtils.isEmpty(strM80234d) ? "http://entry-test.ubixioe.com/mob/sdk/" : strM80234d;
        } catch (Exception unused) {
            return "https://tx-cfg-u1.ubixioe.com/mob/sdk/";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m79635a(String str) {
        return m79634a() + "v3/init?sv=2.6.3&aid=" + str + "&dt=1&os=android&br=" + Build.MANUFACTURER + "&ov=" + Build.VERSION.RELEASE;
    }

    /* JADX INFO: renamed from: b */
    public static String m79636b() {
        try {
            String strM80234d = C23330u.m80234d(C23312c.m80008e(), "ubix_sp_tower", "collection_server_url");
            return UBiXInitManger.f73742b == UBiXInitManger.EnumC23451a.ONLINE ? TextUtils.isEmpty(strM80234d) ? "https://tx-data-u1.ubixioe.com/tx" : strM80234d : "http://tx-data-u1-test.ubixioe.com/tx";
        } catch (Exception unused) {
            return "https://tx-data-u1.ubixioe.com/tx";
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m79637c() {
        return m79634a() + "v2/endpoint";
    }
}
