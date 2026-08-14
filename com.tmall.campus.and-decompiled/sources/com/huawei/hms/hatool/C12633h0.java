package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import com.ubixnow.ooooo.oOO000o;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.hatool.h0 */
/* JADX INFO: loaded from: classes5.dex */
public class C12633h0 {

    /* JADX INFO: renamed from: b */
    public static C12633h0 f53304b;

    /* JADX INFO: renamed from: a */
    public Context f53305a;

    static {
        new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static C12633h0 m56816a() {
        return m56817b();
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C12633h0 m56817b() {
        try {
            if (f53304b == null) {
                f53304b = new C12633h0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f53304b;
    }

    /* JADX INFO: renamed from: a */
    public void m56818a(Context context) {
        this.f53305a = context;
        m56823b(context);
        C12635i.m56831c().m56836b().m56907e(AbstractC12626f.m56773a());
    }

    /* JADX INFO: renamed from: a */
    public void m56819a(String str, int i) {
        if (this.f53305a == null) {
            C12672y.m57059e("hmsSdk", "onReport() null context or SDK was not init.");
        } else {
            C12672y.m57055c("hmsSdk", "onReport: Before calling runtaskhandler()");
            m56822a(str, AbstractC12661s0.m56991a(i), AbstractC12614b.m56700d());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m56820a(String str, int i, String str2, JSONObject jSONObject) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (2 == i) {
            jCurrentTimeMillis = AbstractC12661s0.m56989a(oOO000o.OooO00o, jCurrentTimeMillis);
        }
        C12651n0.m56942b().m56943a(new C12639j0(str2, jSONObject, str, AbstractC12661s0.m56991a(i), jCurrentTimeMillis));
    }

    /* JADX INFO: renamed from: a */
    public void m56821a(String str, String str2) {
        if (!AbstractC12617c.m56714a(str, str2)) {
            C12672y.m57055c("hmsSdk", "auto report is closed tag:" + str);
            return;
        }
        long jM56723j = AbstractC12617c.m56723j(str, str2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jM56723j <= 30000) {
            C12672y.m57060f("hmsSdk", "autoReport timeout. interval < 30s ");
            return;
        }
        C12672y.m57049a("hmsSdk", "begin to call onReport!");
        AbstractC12617c.m56713a(str, str2, jCurrentTimeMillis);
        m56822a(str, str2, AbstractC12614b.m56700d());
    }

    /* JADX INFO: renamed from: a */
    public void m56822a(String str, String str2, String str3) {
        Context context = this.f53305a;
        if (context == null) {
            C12672y.m57059e("hmsSdk", "onReport() null context or SDK was not init.");
            return;
        }
        String strM56815a = C12632h.m56815a(context);
        if (AbstractC12617c.m56718e(str, str2) && !"WIFI".equals(strM56815a)) {
            C12672y.m57055c("hmsSdk", "strNetworkType is :" + strM56815a);
            return;
        }
        if (TextUtils.isEmpty(strM56815a) || "2G".equals(strM56815a)) {
            C12672y.m57059e("hmsSdk", "The network is bad.");
        } else {
            C12651n0.m56942b().m56943a(new C12642k0(str, str2, str3));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m56823b(Context context) {
        String str;
        String strM56780d = AbstractC12626f.m56780d(context);
        AbstractC12614b.m56695a(strM56780d);
        if (C12665u0.m57007b().m57008a()) {
            String strM56800a = C12630g0.m56800a(context, "global_v2", "app_ver", "");
            C12630g0.m56805b(context, "global_v2", "app_ver", strM56780d);
            AbstractC12614b.m56697b(strM56800a);
            if (!TextUtils.isEmpty(strM56800a)) {
                if (strM56800a.equals(strM56780d)) {
                    return;
                }
                C12672y.m57055c("hmsSdk", "the appVers are different!");
                m56816a().m56822a("", "alltype", strM56800a);
                return;
            }
            str = "app ver is first save!";
        } else {
            str = "userManager.isUserUnlocked() == false";
        }
        C12672y.m57055c("hmsSdk", str);
    }
}
