package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.huawei.hms.hatool.g */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12629g {
    /* JADX INFO: renamed from: a */
    public static String m56795a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(AbstractC12611a.m56676a(str, str2))) {
            return AbstractC12611a.m56676a(str, str2);
        }
        C12672y.m57055c("hmsSdk", "getAndroidId(): to getConfigByType()");
        return m56797c(context, str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static String m56796b(Context context, String str, String str2) {
        if (!str2.equals("oper") && !str2.equals("maint") && !str2.equals("diffprivacy") && !str2.equals("preins")) {
            C12672y.m57060f("hmsSdk", "getChannel(): Invalid type: " + str2);
            return "";
        }
        return m56798d(context, str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static String m56797c(Context context, String str, String str2) {
        if (!AbstractC12611a.m56677b(str, str2)) {
            return "";
        }
        if (TextUtils.isEmpty(AbstractC12614b.m56696b())) {
            C12635i.m56831c().m56836b().m56901b(AbstractC12626f.m56774a(context));
        }
        return AbstractC12614b.m56696b();
    }

    /* JADX INFO: renamed from: d */
    public static String m56798d(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(AbstractC12617c.m56717d(str, str2))) {
            return AbstractC12617c.m56717d(str, str2);
        }
        C12644l c12644lM56836b = C12635i.m56831c().m56836b();
        if (TextUtils.isEmpty(c12644lM56836b.m56910g())) {
            String strM56778b = AbstractC12626f.m56778b(context);
            if (!C12657q0.m56974a("channel", strM56778b, 256)) {
                strM56778b = "";
            }
            c12644lM56836b.m56905d(strM56778b);
        }
        return c12644lM56836b.m56910g();
    }
}
