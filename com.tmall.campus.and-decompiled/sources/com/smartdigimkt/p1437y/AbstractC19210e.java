package com.smartdigimkt.p1437y;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.anythink.core.basead.p104a.C4468e;
import com.anythink.core.common.p202v.C5201o;
import com.byazt.p549nr.BaseConstants;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.C18082k;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.C19059g;
import com.smartdigimkt.p1419v.C19061h;
import com.smartdigimkt.p1419v.C19063i;
import com.smartdigimkt.p1419v.C19064j;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19259w;
import com.smartdigimkt.p1448z4.AbstractC19311f;
import com.smartdigimkt.sdk.api.SDMSDK;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.y.e */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19210e {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f70802a = 0;

    /* JADX INFO: renamed from: a */
    public static C18082k m78175a(Context context, String str, AbstractC18074c abstractC18074c) {
        C18082k c18082k = new C18082k();
        c18082k.f67090c = !str.startsWith("http");
        c18082k.f67091d = str;
        boolean z = false;
        c18082k.f67092e = false;
        if (m78183a(str, abstractC18074c != null ? abstractC18074c.f66791w : null)) {
            c18082k.f67092e = true;
        } else {
            String str2 = abstractC18074c != null ? abstractC18074c.f66772d0 : "";
            if (m78186c(str)) {
                c18082k.f67091d = str;
                C19229g.m78213f().getClass();
                C19059g c19059g = new C19059g();
                c19059g.f70269a = str;
                c19059g.f70270b = false;
                c19059g.f70271c = str2;
                c19059g.f70273e = abstractC18074c != null && abstractC18074c.m77084i();
                if (m78181a(context, new C19061h(c19059g))) {
                    c18082k.f67089b = true;
                    c18082k.f67088a = 4;
                } else {
                    C19059g c19059g2 = new C19059g();
                    c19059g2.f70269a = str;
                    c19059g2.f70270b = false;
                    c19059g2.f70271c = str2;
                    if (abstractC18074c != null && abstractC18074c.m77084i()) {
                        z = true;
                    }
                    c19059g2.f70273e = z;
                    if (m78181a(context, new C19061h(c19059g2))) {
                        c18082k.f67089b = true;
                        c18082k.f67088a = 4;
                    }
                }
                return c18082k;
            }
            if (!str.startsWith("http")) {
                c18082k.f67091d = str;
                C19059g c19059g3 = new C19059g();
                c19059g3.f70269a = str;
                c19059g3.f70270b = false;
                c19059g3.f70271c = str2;
                if (abstractC18074c != null && abstractC18074c.m77084i()) {
                    z = true;
                }
                c19059g3.f70273e = z;
                if (m78181a(context, new C19061h(c19059g3))) {
                    c18082k.f67089b = true;
                    c18082k.f67088a = 5;
                }
                return c18082k;
            }
            if (m78185b(str)) {
                String strM78180a = m78180a(str);
                c18082k.f67090c = true;
                c18082k.f67091d = strM78180a;
                C19059g c19059g4 = new C19059g();
                c19059g4.f70269a = strM78180a;
                c19059g4.f70270b = true;
                c19059g4.f70271c = str2;
                c19059g4.f70273e = abstractC18074c != null && abstractC18074c.m77084i();
                if (m78181a(context, new C19061h(c19059g4))) {
                    c18082k.f67089b = true;
                    c18082k.f67088a = 1;
                } else {
                    C19059g c19059g5 = new C19059g();
                    c19059g5.f70269a = strM78180a;
                    c19059g5.f70270b = false;
                    c19059g5.f70271c = str2;
                    if (abstractC18074c != null && abstractC18074c.m77084i()) {
                        z = true;
                    }
                    c19059g5.f70273e = z;
                    if (m78181a(context, new C19061h(c19059g5))) {
                        c18082k.f67089b = true;
                        c18082k.f67088a = 2;
                    }
                }
                return c18082k;
            }
        }
        return c18082k;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m78185b(String str) {
        Uri uri;
        try {
            if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && uri.getHost() != null) {
                if (!uri.getHost().equals(C4468e.f10424a)) {
                    if (!uri.getHost().equals(C4468e.f10425b)) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m78186c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return Uri.parse(str).getScheme().equals("market");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C18082k m78187d(String str) {
        C18082k c18082k = new C18082k();
        c18082k.f67088a = 8;
        c18082k.f67090c = false;
        c18082k.f67089b = true;
        c18082k.f67091d = str;
        try {
            if (Uri.parse(str).getScheme().equals(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK)) {
                Intent uri = Intent.parseUri(str, 1);
                uri.addCategory("android.intent.category.BROWSABLE");
                uri.setComponent(null);
                uri.setSelector(null);
                String stringExtra = uri.getStringExtra("browser_fallback_url");
                if (!TextUtils.isEmpty(stringExtra) && stringExtra.startsWith("http")) {
                    c18082k.f67088a = 10;
                    c18082k.f67091d = stringExtra;
                    return c18082k;
                }
            }
        } catch (Throwable unused) {
        }
        if (m78186c(str)) {
            try {
                str = "https://play.google.com/store/apps/details?id=" + str.replace(BaseConstants.MARKET_PREFIX, "");
            } catch (Throwable unused2) {
            }
            c18082k.f67088a = 9;
            c18082k.f67091d = str;
        }
        return c18082k;
    }

    /* JADX INFO: renamed from: b */
    public static C19064j m78184b(Context context, C19061h c19061h) {
        String strM78178a;
        Intent uri;
        ResolveInfo resolveInfoResolveActivity;
        Intent intentCreateChooser;
        String strM78179a = "";
        int i = 1;
        try {
            Uri uri2 = Uri.parse(c19061h.f70276a);
            strM78178a = c19061h.f70279d;
            if (uri2.getScheme().equals(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK)) {
                uri = Intent.parseUri(c19061h.f70276a, 1);
                uri.addCategory("android.intent.category.BROWSABLE");
                uri.setComponent(null);
                uri.setSelector(null);
            } else if (uri2.getScheme().equals("android-app")) {
                uri = Intent.parseUri(c19061h.f70276a, 2);
                uri.setComponent(null);
                uri.setSelector(null);
            } else {
                Intent intent = new Intent("android.intent.action.VIEW", uri2);
                intent.setData(uri2);
                uri = intent;
            }
            if (TextUtils.isEmpty(uri.getPackage())) {
                if (c19061h.f70277b) {
                    strM78179a = C5201o.a.f17775a;
                    uri.setPackage(C5201o.a.f17775a);
                } else if (m78186c(c19061h.f70276a)) {
                    strM78179a = m78179a(context, uri, c19061h.f70278c);
                    if (!TextUtils.isEmpty(strM78179a)) {
                        uri.setPackage(strM78179a);
                    }
                }
            }
            uri.addFlags(268435456);
            resolveInfoResolveActivity = context.getPackageManager().resolveActivity(uri, 65536);
            String strM78293p = AbstractC19244h.m78293p(context);
            if (!TextUtils.isEmpty(strM78293p)) {
                uri.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://" + strM78293p));
                uri.putExtra("android.intent.extra.REFERRER_NAME", "android-app://" + strM78293p);
            }
        } catch (Throwable unused) {
            Objects.toString(null);
            if (0 != 0) {
                i = 3;
            }
        }
        if (c19061h.f70280e) {
            if (!AbstractC19207b.m78169a("oppo") && !AbstractC19207b.m78169a("oneplus") && !AbstractC19207b.m78169a("realme")) {
                if (AbstractC19207b.m78169a("honor")) {
                    if (TextUtils.isEmpty(strM78178a)) {
                        strM78178a = m78178a(context, uri);
                    }
                    if (!TextUtils.isEmpty(strM78178a)) {
                        String str = c19061h.f70276a;
                        String str2 = AbstractC19206a.f70791a;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(AbstractC19206a.f70792b, str);
                        jSONObject.put(AbstractC19206a.f70793c, strM78178a);
                        if (AbstractC19206a.m78168a(context, jSONObject.toString())) {
                            C19063i c19063i = new C19063i();
                            c19063i.f70284a = 0;
                            c19063i.f70285b = strM78179a;
                            return new C19064j(c19063i);
                        }
                    }
                    uri.addFlags(268435456);
                } else {
                    String str3 = AbstractC19206a.f70791a;
                    uri.setFlags(805339136);
                    intentCreateChooser = Intent.createChooser(uri, "chooser");
                    uri = intentCreateChooser;
                    uri.addFlags(268435456);
                }
            } else {
                String str4 = AbstractC19206a.f70791a;
                try {
                    Method method = uri.getClass().getMethod(AbstractC19206a.f70791a, Integer.class);
                    if (!method.isAccessible()) {
                        method.setAccessible(true);
                    }
                    method.invoke(uri, 131072);
                    uri.addFlags(268435456);
                } catch (Throwable unused2) {
                    uri.setFlags(805339136);
                    intentCreateChooser = Intent.createChooser(uri, "chooser");
                    uri = intentCreateChooser;
                }
                uri.addFlags(268435456);
            }
            C19063i c19063i2 = new C19063i();
            c19063i2.f70284a = i;
            c19063i2.f70285b = strM78179a;
            return new C19064j(c19063i2);
        }
        if (resolveInfoResolveActivity != null) {
            context.startActivity(uri);
            i = 0;
        }
        C19063i c19063i22 = new C19063i();
        c19063i22.f70284a = i;
        c19063i22.f70285b = strM78179a;
        return new C19064j(c19063i22);
    }

    /* JADX INFO: renamed from: a */
    public static C19064j m78176a(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, String str) {
        int i;
        if (m78183a(str, c18016a != null ? c18016a.f66605r : null)) {
            AbstractC19029h.m77923a(abstractC18074c, c18016a, 1, false, 0, "");
            if (abstractC18074c != null && TextUtils.isEmpty(abstractC18074c.f66780l)) {
                AbstractC19029h.m77912a(2, c18016a, abstractC18074c);
            }
            C19063i c19063i = new C19063i();
            c19063i.f70284a = 4;
            return new C19064j(c19063i);
        }
        String str2 = "";
        String str3 = abstractC18074c != null ? abstractC18074c.f66772d0 : "";
        if (abstractC18074c != null && ((i = abstractC18074c.f66783o) == 2 || i == 3)) {
            if (!TextUtils.isEmpty(abstractC18074c.f66781m)) {
                str2 = abstractC18074c.f66781m;
            } else {
                str2 = abstractC18074c.f66753O;
            }
        }
        C19064j c19064jM78177a = m78177a(context, str, str3, str2, abstractC18074c != null && abstractC18074c.m77084i());
        if (c19064jM78177a.f70286a != 0 && abstractC18074c != null && TextUtils.isEmpty(abstractC18074c.f66780l)) {
            AbstractC19029h.m77912a(1, c18016a, abstractC18074c);
        }
        return c19064jM78177a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78183a(String str, AbstractC18075d abstractC18075d) {
        List list;
        if (!TextUtils.isEmpty(str) && abstractC18075d != null && (list = abstractC18075d.f66927s1) != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                String str2 = (String) list.get(i);
                if (!TextUtils.isEmpty(str2)) {
                    if (str.startsWith(str2)) {
                        String str3 = "needFilterDeeplinkByScheme url:" + str + ",and scheme:" + str2;
                        ThreadPoolExecutor threadPoolExecutor = AbstractC19259w.f71040a;
                        if (SDMSDK.getInstance().isNetworkLogDebug()) {
                            AbstractC19259w.m78358a(0, "sdm_".concat("OfferUrlHandler"), str3);
                        }
                        return true;
                    }
                    if (str.startsWith("intent://")) {
                        try {
                            String scheme = Intent.parseUri(str, 1).getScheme();
                            if (TextUtils.isEmpty(scheme)) {
                                continue;
                            } else {
                                if ((scheme + "://").startsWith(str2)) {
                                    String str4 = "needFilterDeeplinkByScheme [Intent Wrapped] url:" + str + ", matched detectScheme:" + str2;
                                    ThreadPoolExecutor threadPoolExecutor2 = AbstractC19259w.f71040a;
                                    if (SDMSDK.getInstance().isNetworkLogDebug()) {
                                        AbstractC19259w.m78358a(0, "sdm_".concat("OfferUrlHandler"), str4);
                                    }
                                    return true;
                                }
                                continue;
                            }
                        } catch (Throwable unused) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static C19064j m78177a(Context context, String str, String str2, String str3, boolean z) {
        if (m78185b(str)) {
            String strM78180a = m78180a(str);
            C19059g c19059g = new C19059g();
            c19059g.f70269a = strM78180a;
            c19059g.f70270b = true;
            c19059g.f70271c = str2;
            c19059g.f70272d = str3;
            c19059g.f70273e = z;
            return m78184b(context, new C19061h(c19059g));
        }
        String scheme = Uri.parse(str).getScheme();
        if (scheme != null && !scheme.startsWith("http")) {
            C19229g.m78213f().getClass();
            C19059g c19059g2 = new C19059g();
            c19059g2.f70269a = str;
            c19059g2.f70270b = false;
            c19059g2.f70271c = str2;
            c19059g2.f70272d = str3;
            c19059g2.f70273e = z;
            return m78184b(context, new C19061h(c19059g2));
        }
        C19063i c19063i = new C19063i();
        c19063i.f70284a = 2;
        return new C19064j(c19063i);
    }

    /* JADX INFO: renamed from: a */
    public static String m78180a(String str) {
        try {
            return C4468e.f10428e + str.substring(str.indexOf(C4468e.f10426c));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78181a(Context context, C19061h c19061h) {
        return m78184b(context, c19061h).f70286a == 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78182a(Context context, String str) {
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
    public static String m78179a(Context context, Intent intent, String str) {
        String str2 = "";
        if (context != null) {
            C19181a c19181aM78058a = C19111d.m78055c().m78058a();
            if (!c19181aM78058a.f70662f && c19181aM78058a.f70667h0 != 1) {
                if (TextUtils.isEmpty(str)) {
                    C17795b c17795bM78226e = C19229g.m78213f().m78226e();
                    if (c17795bM78226e != null) {
                        str = c17795bM78226e.getDefaultMarketSchemePackageName();
                    } else {
                        C19229g.m78213f().getClass();
                    }
                }
                List listM78414a = AbstractC19311f.m78414a(context, intent);
                if (listM78414a != null && listM78414a.size() > 1) {
                    str2 = ((ResolveInfo) listM78414a.get(0)).activityInfo.packageName;
                    for (int i = 0; i < listM78414a.size(); i++) {
                        String str3 = ((ResolveInfo) listM78414a.get(i)).activityInfo.packageName;
                        if (TextUtils.equals(str, ((ResolveInfo) listM78414a.get(i)).activityInfo.packageName)) {
                            return str;
                        }
                    }
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public static String m78178a(Context context, Intent intent) {
        List listM78414a;
        if (context != null) {
            C19181a c19181aM78058a = C19111d.m78055c().m78058a();
            if (!c19181aM78058a.f70662f && c19181aM78058a.f70667h0 != 1 && (listM78414a = AbstractC19311f.m78414a(context, intent)) != null && listM78414a.size() > 0) {
                for (int i = 0; i < listM78414a.size(); i++) {
                    String str = ((ResolveInfo) listM78414a.get(i)).activityInfo.packageName;
                    if (!TextUtils.isEmpty(((ResolveInfo) listM78414a.get(i)).activityInfo.packageName)) {
                        return ((ResolveInfo) listM78414a.get(i)).activityInfo.packageName;
                    }
                }
            }
        }
        return "";
    }
}
