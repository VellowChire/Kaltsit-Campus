package com.meishu.sdk.core.utils;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meishu.sdk.core.loader.aac;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.v1 */
/* JADX INFO: compiled from: bq.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16128v1 {
    /* JADX INFO: renamed from: a */
    public static Intent m71996a(String str, Context context) {
        String strM71891b;
        String strM71891b2;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Intent uri = Intent.parseUri(str, 0);
            uri.addCategory("android.intent.category.BROWSABLE");
            uri.setComponent(null);
            uri.setSelector(null);
            uri.setFlags(268435456);
            if (context != null && uri.resolveActivity(context.getPackageManager()) == null) {
                return null;
            }
            C16065ah c16065ah = new C16065ah();
            try {
                strM71891b = C16083g1.m71891b(aac.f59875dd);
            } catch (Exception e) {
                e.printStackTrace();
                strM71891b = "";
            }
            c16065ah.m71689d(strM71891b);
            try {
                strM71891b2 = C16083g1.m71891b(aac.f59876df);
            } catch (Exception e2) {
                e2.printStackTrace();
                strM71891b2 = "";
            }
            return (Intent) c16065ah.m71829c(uri, strM71891b2, "");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
