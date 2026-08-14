package com.anythink.core.basead.p104a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.anythink.core.basead.p104a.C4466c;
import com.anythink.core.basead.p104a.C4467d;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4656ca;
import com.anythink.core.common.p121h.C4660ce;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5198l;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5210x;
import com.anythink.core.p215e.C5265d;
import com.byazt.p549nr.BaseConstants;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import com.tencent.p1478mm.opensdk.modelbase.BaseReq;
import com.tencent.p1478mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.p1478mm.opensdk.openapi.IWXAPI;
import java.util.List;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.anythink.core.basead.a.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4468e {

    /* JADX INFO: renamed from: a */
    public static final String f10424a = "play.google.com";

    /* JADX INFO: renamed from: b */
    public static final String f10425b = "market.android.com";

    /* JADX INFO: renamed from: c */
    public static final String f10426c = "details?";

    /* JADX INFO: renamed from: d */
    public static final String f10427d = "market";

    /* JADX INFO: renamed from: e */
    public static final String f10428e = "market://";

    /* JADX INFO: renamed from: f */
    private static final String f10429f = "e";

    /* JADX INFO: renamed from: a */
    public static C4660ce m7426a(String str) {
        C4660ce c4660ce = new C4660ce();
        c4660ce.f13193l = 8;
        c4660ce.f13195n = false;
        c4660ce.f13194m = true;
        c4660ce.f13196o = str;
        try {
            if (Uri.parse(str).getScheme().equals(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK)) {
                Intent uri = Intent.parseUri(str, 1);
                uri.addCategory("android.intent.category.BROWSABLE");
                uri.setComponent(null);
                uri.setSelector(null);
                String stringExtra = uri.getStringExtra("browser_fallback_url");
                if (!TextUtils.isEmpty(stringExtra) && stringExtra.startsWith("http")) {
                    c4660ce.f13193l = 10;
                    c4660ce.f13196o = stringExtra;
                    return c4660ce;
                }
            }
        } catch (Throwable unused) {
        }
        if (m7441d(str)) {
            String strM7442e = m7442e(str);
            c4660ce.f13193l = 9;
            c4660ce.f13196o = strM7442e;
        }
        return c4660ce;
    }

    /* JADX INFO: renamed from: a */
    public static C4660ce m7425a(Context context, String str, AbstractC4681w abstractC4681w) {
        C4660ce c4660ce = new C4660ce();
        c4660ce.f13195n = !str.startsWith("http");
        c4660ce.f13196o = str;
        c4660ce.f13197p = false;
        if (!m7434a(str, abstractC4681w != null ? abstractC4681w.m10490g() : null)) {
            String strM10470O = abstractC4681w != null ? abstractC4681w.m10470O() : "";
            if (m7441d(str)) {
                c4660ce.f13196o = str;
                C4569s.m8182b();
                if (m7430a(context, new C4466c.a().m7414a(str).m7415a(false).m7417b(strM10470O).m7416a()) || m7430a(context, new C4466c.a().m7414a(str).m7415a(false).m7417b(strM10470O).m7416a())) {
                    c4660ce.f13194m = true;
                    c4660ce.f13193l = 4;
                }
                return c4660ce;
            }
            if (!str.startsWith("http")) {
                c4660ce.f13196o = str;
                if (m7430a(context, new C4466c.a().m7414a(str).m7415a(false).m7417b(strM10470O).m7416a())) {
                    c4660ce.f13194m = true;
                    c4660ce.f13193l = 5;
                }
                return c4660ce;
            }
            if (m7440c(str)) {
                String strM7443f = m7443f(str);
                c4660ce.f13195n = true;
                c4660ce.f13196o = strM7443f;
                if (m7430a(context, new C4466c.a().m7414a(strM7443f).m7415a(true).m7417b(strM10470O).m7416a())) {
                    c4660ce.f13194m = true;
                    c4660ce.f13193l = 1;
                } else if (m7430a(context, new C4466c.a().m7414a(strM7443f).m7415a(false).m7417b(strM10470O).m7416a())) {
                    c4660ce.f13194m = true;
                    c4660ce.f13193l = 2;
                }
                return c4660ce;
            }
        } else {
            c4660ce.f13197p = true;
        }
        return c4660ce;
    }

    /* JADX INFO: renamed from: b */
    private static C4467d m7436b(Context context, String str, AbstractC4681w abstractC4681w, C4682x c4682x) {
        if (m7434a(str, c4682x != null ? c4682x.f13661t : null)) {
            C5160f.m14102a(abstractC4681w, c4682x, 1, false, 0, "");
            if (abstractC4681w != null && TextUtils.isEmpty(abstractC4681w.m10523s())) {
                C5160f.m14099a(abstractC4681w, c4682x, 2);
            }
            return new C4467d.a().m7422a(4).m7424a();
        }
        C4467d c4467dM7437b = m7437b(context, str, abstractC4681w != null ? abstractC4681w.m10470O() : "");
        if (c4467dM7437b.m7419a() != 0 && abstractC4681w != null && TextUtils.isEmpty(abstractC4681w.m10523s())) {
            C5160f.m14099a(abstractC4681w, c4682x, 1);
        }
        return c4467dM7437b;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m7434a(String str, AbstractC4683y abstractC4683y) {
        List<String> listM10674V;
        if (!TextUtils.isEmpty(str) && abstractC4683y != null && (listM10674V = abstractC4683y.m10674V()) != null && !listM10674V.isEmpty()) {
            for (int i = 0; i < listM10674V.size(); i++) {
                String str2 = listM10674V.get(i);
                if (!TextUtils.isEmpty(str2) && str.startsWith(str2)) {
                    C5170aa.m14277a("OfferUrlHandler", "needFilterDeeplinkByScheme url:" + str + ",and scheme:" + str2);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m7432a(Context context, String str, String str2) {
        return m7437b(context, str, str2).m7419a() == 0;
    }

    /* JADX INFO: renamed from: b */
    private static C4467d m7437b(Context context, String str, String str2) {
        if (m7440c(str)) {
            return m7435b(context, new C4466c.a().m7414a(m7443f(str)).m7415a(true).m7417b(str2).m7416a());
        }
        String scheme = Uri.parse(str).getScheme();
        if (scheme == null || scheme.startsWith("http")) {
            return new C4467d.a().m7422a(2).m7424a();
        }
        C4569s.m8182b();
        return m7435b(context, new C4466c.a().m7414a(str).m7415a(false).m7417b(str2).m7416a());
    }

    /* JADX INFO: renamed from: b */
    public static void m7438b(String str) {
        C5210x.m14757a(str);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m7440c(String str) {
        Uri uri;
        try {
            if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && uri.getHost() != null) {
                if (uri.getHost().equals(f10424a)) {
                    return true;
                }
                return uri.getHost().equals(f10425b);
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m7441d(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return Uri.parse(str).getScheme().equals("market");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m7429a() {
        C4569s.m8182b();
        return false;
    }

    /* JADX INFO: renamed from: e */
    private static String m7442e(String str) {
        try {
            return "https://play.google.com/store/apps/details?id=".concat(String.valueOf(str.replace(BaseConstants.MARKET_PREFIX, "")));
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: f */
    private static String m7443f(String str) {
        try {
            return f10428e.concat(String.valueOf(str.substring(str.indexOf(f10426c))));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m7430a(Context context, C4466c c4466c) {
        return m7435b(context, c4466c).m7419a() == 0;
    }

    /* JADX INFO: renamed from: b */
    private static C4467d m7435b(Context context, C4466c c4466c) {
        Intent uri;
        String strM7427a = "";
        int i = 1;
        ResolveInfo resolveInfoResolveActivity = null;
        try {
            Uri uri2 = Uri.parse(c4466c.m7408a());
            if (uri2.getScheme().equals(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK)) {
                uri = Intent.parseUri(c4466c.m7408a(), 1);
                uri.addCategory("android.intent.category.BROWSABLE");
                uri.setComponent(null);
                uri.setSelector(null);
            } else if (uri2.getScheme().equals("android-app")) {
                uri = Intent.parseUri(c4466c.m7408a(), 2);
                uri.setComponent(null);
                uri.setSelector(null);
            } else {
                Intent intent = new Intent("android.intent.action.VIEW", uri2);
                intent.setData(uri2);
                uri = intent;
            }
            if (TextUtils.isEmpty(uri.getPackage())) {
                if (c4466c.m7409b()) {
                    strM7427a = C5201o.a.f17775a;
                    uri.setPackage(C5201o.a.f17775a);
                } else if (m7441d(c4466c.m7408a())) {
                    strM7427a = m7427a(context, uri, c4466c.m7410c());
                    if (!TextUtils.isEmpty(strM7427a)) {
                        uri.setPackage(strM7427a);
                    }
                }
            }
            uri.addFlags(268435456);
            resolveInfoResolveActivity = context.getPackageManager().resolveActivity(uri, 65536);
            context.startActivity(uri);
            i = 0;
        } catch (Throwable unused) {
            if (resolveInfoResolveActivity != null) {
                i = 3;
            }
        }
        return new C4467d.a().m7422a(i).m7423a(strM7427a).m7424a();
    }

    /* JADX INFO: renamed from: a */
    private static void m7428a(Context context, String str) {
        if (str == null || context == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
            if (resolveInfoResolveActivity != null) {
                ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                intent.setClassName(activityInfo.packageName, activityInfo.name);
            }
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent2.addFlags(268435456);
                context.startActivity(intent2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m7439b(Context context, String str) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage == null) {
                return false;
            }
            launchIntentForPackage.setFlags(268435456);
            context.startActivity(launchIntentForPackage);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m7433a(AbstractC4681w abstractC4681w, C4682x c4682x) {
        if (abstractC4681w == null || c4682x == null) {
            return false;
        }
        C4656ca c4656caM8242T = C4569s.m8182b().m8242T();
        boolean z = c4656caM8242T.m9874b() == 1;
        boolean z2 = c4656caM8242T.m9872a() == 1;
        String strM14554n = C5198l.m14554n();
        if (TextUtils.isEmpty(strM14554n)) {
            C5160f.m14113a(c4682x, abstractC4681w, 5);
            return false;
        }
        if (!z) {
            C5160f.m14113a(c4682x, abstractC4681w, 3);
            return false;
        }
        if (!z2) {
            C5160f.m14113a(c4682x, abstractC4681w, 1);
            return false;
        }
        String strM10478c = abstractC4681w.m10478c();
        String strM10481d = abstractC4681w.m10481d();
        if (TextUtils.isEmpty(strM10478c)) {
            C5160f.m14113a(c4682x, abstractC4681w, 4);
            return false;
        }
        try {
            Object objM14522c = C5198l.m14522c(strM14554n);
            Object objNewInstance = WXLaunchMiniProgram.Req.class.newInstance();
            WXLaunchMiniProgram.Req.class.getField(DMRequester.KEY_USER_NAME).set(objNewInstance, strM10478c);
            if (!TextUtils.isEmpty(strM10481d)) {
                WXLaunchMiniProgram.Req.class.getField(FileProvider.ATTR_PATH).set(objNewInstance, strM10481d);
            }
            WXLaunchMiniProgram.Req.class.getField("miniprogramType").set(objNewInstance, WXLaunchMiniProgram.Req.class.getField("MINIPTOGRAM_TYPE_RELEASE").get(null));
            IWXAPI.class.getMethod("sendReq", BaseReq.class).invoke(objM14522c, objNewInstance);
            C5160f.m14113a(c4682x, abstractC4681w, 0);
            return true;
        } catch (Throwable th) {
            th.getMessage();
            C5160f.m14113a(c4682x, abstractC4681w, 2);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m7427a(Context context, Intent intent, String str) {
        String str2 = "";
        if (context != null && intent != null && C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p()).m15223aR()) {
            if (TextUtils.isEmpty(str)) {
                C4568r c4568rM8298c = C4569s.m8182b().m8298c();
                if (c4568rM8298c != null) {
                    str = c4568rM8298c.getDefaultMarketSchemePackageName();
                } else {
                    C4569s.m8182b();
                }
            }
            List<ResolveInfo> listM14755a = C5210x.m14755a(context, intent);
            if (listM14755a != null && listM14755a.size() > 1) {
                str2 = listM14755a.get(0).activityInfo.packageName;
                for (int i = 0; i < listM14755a.size(); i++) {
                    if (TextUtils.equals(str, listM14755a.get(i).activityInfo.packageName)) {
                        return str;
                    }
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m7431a(Context context, String str, AbstractC4681w abstractC4681w, C4682x c4682x) {
        C4467d c4467dM7437b;
        if (m7434a(str, c4682x != null ? c4682x.f13661t : null)) {
            C5160f.m14102a(abstractC4681w, c4682x, 1, false, 0, "");
            if (abstractC4681w != null && TextUtils.isEmpty(abstractC4681w.m10523s())) {
                C5160f.m14099a(abstractC4681w, c4682x, 2);
            }
            c4467dM7437b = new C4467d.a().m7422a(4).m7424a();
        } else {
            c4467dM7437b = m7437b(context, str, abstractC4681w != null ? abstractC4681w.m10470O() : "");
            if (c4467dM7437b.m7419a() != 0 && abstractC4681w != null && TextUtils.isEmpty(abstractC4681w.m10523s())) {
                C5160f.m14099a(abstractC4681w, c4682x, 1);
            }
        }
        return c4467dM7437b.m7419a() == 0;
    }
}
