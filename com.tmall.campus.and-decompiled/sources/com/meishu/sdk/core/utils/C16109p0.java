package com.meishu.sdk.core.utils;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meishu.sdk.activity.MeishuOpenDeepLinkActivity;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.MSAdConfig;
import com.meishu.sdk.core.service.C16043d;
import java.net.URISyntaxException;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.p0 */
/* JADX INFO: compiled from: OpenDeepLinkUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16109p0 {

    /* JADX INFO: renamed from: a */
    public a f60245a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.p0$a */
    /* JADX INFO: compiled from: OpenDeepLinkUtil.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo71879a(boolean z);
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.p0$b */
    /* JADX INFO: compiled from: OpenDeepLinkUtil.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final C16109p0 f60246a = new C16109p0();
    }

    /* JADX INFO: renamed from: a */
    public static void m71944a(boolean z) {
        try {
            C16109p0 c16109p0 = b.f60246a;
            a aVar = c16109p0.f60245a;
            if (aVar != null) {
                aVar.mo71879a(z);
                c16109p0.f60245a = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71943a(Context context, String str, String str2, String[] strArr, String str3, String[] strArr2, boolean z) {
        Intent intentM71941a;
        if (z) {
            MeishuOpenDeepLinkActivity.startOpenDeepLinkActivity(context, str, str2, strArr, str3);
            return;
        }
        C16043d.m71785a(new C16100m0(-1L));
        try {
            try {
            } catch (Throwable th) {
                C16110p1.m71951a(strArr2, str, th);
                th.printStackTrace();
            }
            if (TextUtils.isEmpty(str3)) {
                intentM71941a = null;
            } else {
                String strM71999a = C16131w1.m71999a(str3, str);
                if (TextUtils.isEmpty(strM71999a)) {
                    strM71999a = str;
                }
                intentM71941a = Intent.parseUri(strM71999a, 0);
            }
            if (intentM71941a != null && intentM71941a.resolveActivity(AdSdk.getContext().getPackageManager()) != null) {
                m71945a(strArr, 1);
            } else {
                intentM71941a = m71941a(context, str, str2, strArr, strArr2);
            }
            if (C16115r0.f60271f != null) {
                C16078f.m71863a(str, intentM71941a);
            }
            context.startActivity(intentM71941a);
        } catch (Throwable th2) {
            LogUtil.m71801d("ClickHandler", "jumpDeepLink2 error");
            C16110p1.m71951a(strArr2, str, th2);
            th2.printStackTrace();
            m71944a(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Intent m71941a(Context context, String str, String str2, String[] strArr, String[] strArr2) {
        byte[] bArrDigest;
        try {
            if (!TextUtils.isEmpty(str2)) {
                try {
                    byte[] bArrM71890a = C16083g1.m71890a(str2);
                    if (bArrM71890a != null && bArrM71890a.length > 0) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        AdSdk.adConfig();
                        sb.append(MSAdConfig.initUUID());
                        try {
                            bArrDigest = MessageDigest.getInstance("SHA-256").digest(sb.toString().getBytes("UTF-8"));
                        } catch (Exception unused) {
                            bArrDigest = null;
                        }
                        if (Arrays.equals(bArrM71890a, bArrDigest)) {
                            Intent intentM71996a = C16128v1.m71996a(str, context);
                            if (intentM71996a != null && intentM71996a.resolveActivity(AdSdk.getContext().getPackageManager()) != null) {
                                m71945a(strArr, 1);
                                return intentM71996a;
                            }
                            m71945a(strArr, 3);
                            return m71942a(str);
                        }
                    }
                    m71945a(strArr, 2);
                    Intent intentM71996a2 = C16128v1.m71996a(str, context);
                    return (intentM71996a2 == null || intentM71996a2.resolveActivity(AdSdk.getContext().getPackageManager()) == null) ? m71942a(str) : intentM71996a2;
                } catch (Throwable unused2) {
                    m71945a(strArr, 3);
                    return m71942a(str);
                }
            }
            m71945a(strArr, 4);
            return m71942a(str);
        } catch (Throwable th) {
            C16110p1.m71951a(strArr2, str, th);
            try {
                m71945a(strArr, 3);
                return m71942a(str);
            } catch (Throwable th2) {
                th2.printStackTrace();
                th.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71945a(String[] strArr, int i) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        C16078f.m71865a(C16088i0.m71915b(strArr, i));
    }

    /* JADX INFO: renamed from: a */
    public static Intent m71942a(String str) throws URISyntaxException {
        Intent uri = Intent.parseUri(str, 0);
        uri.addCategory("android.intent.category.BROWSABLE");
        uri.setComponent(null);
        uri.setSelector(null);
        uri.setFlags(268435456);
        return uri;
    }
}
