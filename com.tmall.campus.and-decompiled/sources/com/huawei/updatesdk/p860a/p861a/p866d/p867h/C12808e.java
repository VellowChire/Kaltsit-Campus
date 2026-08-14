package com.huawei.updatesdk.p860a.p861a.p866d.p867h;

import android.text.TextUtils;
import com.huawei.updatesdk.p860a.p861a.C12793a;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.h.e */
/* JADX INFO: loaded from: classes5.dex */
public class C12808e {

    /* JADX INFO: renamed from: a */
    private static String f53995a = "";

    /* JADX INFO: renamed from: a */
    public static boolean m57710a() {
        if ("KidWatch".equals(f53995a)) {
            return true;
        }
        String strM57687a = C12806c.m57687a("ro.vendor.market.type", "");
        f53995a = strM57687a;
        C12793a.m57627b("WearDeviceUtil", "Children watch property value is " + strM57687a);
        if (TextUtils.isEmpty(strM57687a)) {
            return false;
        }
        return "KidWatch".equals(strM57687a);
    }
}
