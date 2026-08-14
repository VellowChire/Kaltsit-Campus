package com.byazt.p817zn;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import com.anythink.core.p212d.p214b.C5255e;
import com.baidu.mobads.sdk.internal.C5781d;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.byazt.cxp.C7461dt;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7080gt;
import com.byazt.p271az.C7082hz;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7115tn;
import com.byazt.p271az.C7119w;
import com.byazt.p271az.C7120wh;
import com.byazt.p271az.C7123xj;
import com.byazt.p334dt.C7555a;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8065dt;
import com.byazt.p427hz.C8192dt;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8806c;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p552nu.C9252vf;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9407ot;
import com.byazt.p575oy.C9412s;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9416vf;
import com.byazt.p575oy.C9420y;
import com.byazt.p579pc.C9439a;
import com.byazt.p579pc.C9440dt;
import com.byazt.p579pc.C9441i;
import com.byazt.p579pc.C9442t;
import com.byazt.p579pc.C9443vf;
import com.byazt.p606qi.C9588a;
import com.byazt.p606qi.C9589cz;
import com.byazt.p606qi.C9590dt;
import com.byazt.p606qi.C9591fo;
import com.byazt.p606qi.C9592g;
import com.byazt.p606qi.C9593h;
import com.byazt.p606qi.C9594i;
import com.byazt.p606qi.C9595jq;
import com.byazt.p606qi.C9596ju;
import com.byazt.p606qi.C9597l;
import com.byazt.p606qi.C9598lg;
import com.byazt.p606qi.C9599mj;
import com.byazt.p606qi.C9600qa;
import com.byazt.p606qi.C9601t;
import com.byazt.p606qi.C9602vf;
import com.byazt.p606qi.C9603w;
import com.byazt.p606qi.C9604y;
import com.byazt.p606qi.C9605z;
import com.byazt.p610qo.C9619dt;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p763xd.C10674z;
import com.byazt.p767xh.C10726dt;
import com.byazt.p806zc.C11051dt;
import com.byazt.wft.C10438t;
import com.byazt.wuu.C10556t;
import com.byazt.xjb.C10735vf;
import com.byazt.xlh.InterfaceC10751t;
import com.bytedance.component.sdk.annotation.HungeonFlag;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.sopatch.common.Constants;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.module.builtin.stream.WXStreamModule;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.ooooo.oO00OOOo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.po */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 1459})
public class C11136po {

    /* JADX INFO: renamed from: a */
    public static volatile int f51055a = 0;

    /* JADX INFO: renamed from: dt */
    public static volatile String f51057dt = null;

    /* JADX INFO: renamed from: i */
    public static volatile long f51061i = 0;

    /* JADX INFO: renamed from: ju */
    public static volatile int f51063ju = 0;

    /* JADX INFO: renamed from: l */
    public static volatile boolean f51064l = false;

    /* JADX INFO: renamed from: lg */
    public static String f51065lg = null;

    /* JADX INFO: renamed from: mj */
    public static volatile long f51066mj = 0;

    /* JADX INFO: renamed from: t */
    public static volatile int f51068t = 0;

    /* JADX INFO: renamed from: vf */
    public static volatile int f51069vf = 0;

    /* JADX INFO: renamed from: w */
    public static volatile long f51070w = 0;

    /* JADX INFO: renamed from: y */
    public static volatile int f51071y = -1;

    /* JADX INFO: renamed from: z */
    public static long f51072z = -1;

    /* JADX INFO: renamed from: h */
    public static final AtomicBoolean f51060h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: qa */
    public static volatile String f51067qa = null;

    /* JADX INFO: renamed from: cz */
    public static volatile String f51056cz = null;

    /* JADX INFO: renamed from: jq */
    public static volatile String f51062jq = null;

    /* JADX INFO: renamed from: g */
    public static String f51059g = null;

    /* JADX INFO: renamed from: fo */
    public static String f51058fo = null;

    /* JADX INFO: renamed from: i */
    public static int m54504i(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return (i == 3 || i == 4 || i == 7 || i == 8) ? 5 : 3;
        }
        return 4;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54570vf(Context context, String str) {
        Intent intentM54469a;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                if (!m54579ww()) {
                    Intent intentM54469a2 = m54469a(context, str);
                    if (intentM54469a2 == null) {
                        return false;
                    }
                    intentM54469a2.putExtra("START_ONLY_FOR_ANDROID", true);
                    context.startActivity(intentM54469a2);
                    return true;
                }
                if (!m54478a(str) || (intentM54469a = m54469a(context, str)) == null) {
                    return false;
                }
                intentM54469a.putExtra("START_ONLY_FOR_ANDROID", true);
                C8805a.m40974vf(context, intentM54469a, null);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static String m54556vf(String str) {
        Uri uri;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null) {
            return "";
        }
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) ? "" : scheme.toLowerCase(Locale.US);
    }

    /* JADX INFO: renamed from: a */
    public static Intent m54469a(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 33 && !launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54478a(String str) {
        Context context = C9390c.getContext();
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        if (m54579ww()) {
            try {
                return context.getPackageManager().getPackageInfo(str, 0) != null;
            } catch (Throwable unused) {
                return false;
            }
        }
        if (C9390c.m44357a().m52294ig()) {
            return m54541t(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m54541t(String str) {
        String[] strArr = {"data", "media", "obb"};
        for (int i = 0; i < 3; i++) {
            if (m54551vf(strArr[i], str).exists()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static File m54551vf(String str, String str2) {
        if (f51065lg == null) {
            String str3 = System.getenv("EXTERNAL_STORAGE");
            f51065lg = str3;
            if (str3 == null) {
                f51065lg = "/sdcard";
            }
        }
        return new File(f51065lg, "Android/" + str + "/" + str2);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54572vf(Intent intent, boolean z) {
        if (intent != null && m54579ww()) {
            return m54477a(intent, z);
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54571vf(Intent intent) {
        if (intent != null && m54579ww()) {
            return m54477a(intent, false);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54477a(Intent intent, boolean z) {
        Boolean boolM54682vf;
        Uri data = intent.getData();
        if (data == null) {
            return false;
        }
        String strM54683vf = C11146ww.m54683vf(data);
        if (z && (boolM54682vf = C11146ww.m54682vf(strM54683vf, 86400000L)) != null) {
            return boolM54682vf.booleanValue();
        }
        boolean zM54490dt = m54490dt(intent);
        C11146ww.m54686vf(strM54683vf, Boolean.valueOf(zM54490dt));
        return zM54490dt;
    }

    /* JADX INFO: renamed from: vf */
    public static List<String> m54560vf() {
        ArrayList arrayList = new ArrayList();
        if (C9390c.m44357a().m52295il() && C9420y.m44864qa().m44880cz().alist()) {
            Iterator<ResolveInfo> it = C11148y.m54693vf(new Intent("android.intent.action.MAIN"), 131072).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null) {
                    String str = activityInfo.packageName;
                    if (!TextUtils.isEmpty(str) && !arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54476a() {
        try {
            PackageInfo packageInfo = C9390c.getContext().getPackageManager().getPackageInfo(C9390c.getContext().getPackageName(), 0);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ROOT);
            return simpleDateFormat.format(Long.valueOf(System.currentTimeMillis())).compareTo(simpleDateFormat.format(Long.valueOf(packageInfo.firstInstallTime))) > 0;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: dt */
    private static boolean m54490dt(Intent intent) {
        try {
            List<ResolveInfo> listM54693vf = C11148y.m54693vf(intent, 65536);
            if (listM54693vf != null) {
                if (listM54693vf.size() > 0) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static void m54538t() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.zn.po.1
                @Override // java.lang.Runnable
                public void run() {
                    C11136po.m54524n();
                }
            });
        } else {
            m54524n();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m54547vf(C7088k c7088k) {
        int iM52249e = C9390c.m44357a().m52249e();
        int iIntValue = 0;
        if (iM52249e != -1) {
            return (iM52249e == 0 || iM52249e != 1) ? 0 : 1;
        }
        try {
            C7080gt c7080gtM28058mj = C7084if.m28058mj(c7088k);
            C7082hz c7082hzM28068w = C7084if.m28068w(c7088k);
            if (c7080gtM28058mj != null) {
                String strM27998w = c7080gtM28058mj.m27998w();
                if (!TextUtils.isEmpty(strM27998w)) {
                    iIntValue = Integer.valueOf(strM27998w).intValue();
                }
            } else if (c7082hzM28068w != null) {
                String strM28020l = c7082hzM28068w.m28020l();
                if (!TextUtils.isEmpty(strM28020l)) {
                    iIntValue = Integer.valueOf(strM28020l).intValue();
                }
            }
            return iIntValue;
        } catch (Exception e) {
            C8826qa.m41125dt("tl", e.getMessage());
            return iIntValue;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static void m54524n() {
        List<String> listM52430yk;
        C10674z c10674zM44357a = C9390c.m44357a();
        if (C9420y.m44864qa().m44890em()) {
            C9420y.m44864qa().m44897g(false);
            return;
        }
        if (c10674zM44357a.m52401ut() || (listM52430yk = c10674zM44357a.m52430yk()) == null) {
            return;
        }
        int iM52225bm = c10674zM44357a.m52225bm();
        for (int i = 0; i < iM52225bm && i < listM52430yk.size(); i++) {
            Uri uri = Uri.parse(listM52430yk.get(i));
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            m54572vf(intent, true);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m54489dt() {
        return (C9420y.m44864qa() == null || C9420y.m44864qa().m44954vf()) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public static String m54552vf(int i) {
        switch (i) {
            case 1:
                return "embeded_ad_landingpage";
            case 2:
                return "banner_ad_landingpage";
            case 3:
                return "interaction_landingpage";
            case 4:
                return "splash_ad_landingpage";
            case 5:
                return "fullscreen_interstitial_ad_landingpage";
            case 6:
                return "draw_ad_landingpage";
            case 7:
                return "rewarded_video_landingpage";
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: dt */
    public static int m54487dt(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return 2;
            case "rewarded_video":
                return 7;
            case "fullscreen_interstitial_ad":
                return 5;
            case "splash_ad":
            case "cache_splash_ad":
                return 4;
            case "interaction":
                return 3;
            case "draw_ad":
                return 6;
            default:
                return 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m54471a(int i) {
        switch (i) {
            case 1:
                return C7555a.AD_TAG_BANNER;
            case 2:
                return "interaction";
            case 3:
            case 4:
                return "splash_ad";
            case 5:
            default:
                return C7555a.AD_TAG_FEED;
            case 6:
                return WXStreamModule.MODULE_NAME;
            case 7:
                return "rewarded_video";
            case 8:
                return "fullscreen_interstitial_ad";
            case 9:
                return "draw_ad";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m54473a(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        try {
            return m54471a(m54586z(c7088k));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static JSONObject m54506i(String str) {
        if (TextUtils.isEmpty(str) || str == null || str.isEmpty()) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m54540t(C7088k c7088k) {
        return c7088k != null && m54586z(c7088k) == 9;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m54491dt(C7088k c7088k) {
        if (c7088k != null) {
            boolean z = m54586z(c7088k) == 5;
            if (C7084if.m28049a(c7088k) == 7 && z) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m54507i(C7088k c7088k) {
        int iM54586z = m54586z(c7088k);
        return (iM54586z == 9 || iM54586z == 8 || iM54586z == 7) && !TextUtils.isEmpty(C7104ox.m28725vf(c7088k));
    }

    /* JADX INFO: renamed from: w */
    public static boolean m54578w(C7088k c7088k) {
        int iM54586z = m54586z(c7088k);
        return iM54586z == 3 || iM54586z == 4 || iM54586z == 9 || iM54586z == 7 || iM54586z == 8;
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m54523mj(C7088k c7088k) {
        if (c7088k == null) {
            return false;
        }
        int iM54586z = m54586z(c7088k);
        return iM54586z == 5 || iM54586z == 1 || iM54586z == 2;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m54583y(C7088k c7088k) {
        if (c7088k == null) {
            return false;
        }
        int iM54586z = m54586z(c7088k);
        return iM54586z == 3 || iM54586z == 4;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m54499g(C7088k c7088k) {
        JSONObject jSONObjectMo28351q_;
        if (c7088k == null || (jSONObjectMo28351q_ = c7088k.mo28351q_()) == null) {
            return false;
        }
        try {
            int iOptInt = new JSONObject(jSONObjectMo28351q_.optString("compliance_data")).optJSONObject("ad").optInt("pricing_type");
            return iOptInt == 3 || iOptInt == 6;
        } catch (Exception e) {
            C8826qa.m41125dt("ToolUtils", "error:" + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: fo */
    public static String m54495fo(C7088k c7088k) {
        C7065cz c7065czMo28227h;
        if (c7088k == null || (c7065czMo28227h = c7088k.mo28227h()) == null) {
            return null;
        }
        return c7065czMo28227h.m27665a();
    }

    /* JADX INFO: renamed from: z */
    public static int m54586z(C7088k c7088k) {
        JSONObject jSONObjectMo28351q_;
        if (c7088k == null || (jSONObjectMo28351q_ = c7088k.mo28351q_()) == null) {
            return 0;
        }
        return jSONObjectMo28351q_.optInt("ad_slot_type", 0);
    }

    /* JADX INFO: renamed from: l */
    public static int m54514l(C7088k c7088k) {
        JSONObject jSONObjectMo28351q_;
        if (c7088k == null || (jSONObjectMo28351q_ = c7088k.mo28351q_()) == null) {
            return 0;
        }
        return jSONObjectMo28351q_.optInt("rit", 0);
    }

    /* JADX INFO: renamed from: ju */
    public static String m54512ju(C7088k c7088k) {
        JSONObject jSONObjectMo28351q_ = c7088k.mo28351q_();
        return jSONObjectMo28351q_ != null ? jSONObjectMo28351q_.optString("origin_req_id", "") : "";
    }

    /* JADX INFO: renamed from: h */
    public static String m54502h(C7088k c7088k) {
        JSONObject jSONObjectMo28351q_ = c7088k.mo28351q_();
        return jSONObjectMo28351q_ != null ? jSONObjectMo28351q_.optString("customer_id", "") : "";
    }

    /* JADX INFO: renamed from: w */
    public static long m54576w(String str) {
        return m54549vf(m54506i(str));
    }

    /* JADX INFO: renamed from: vf */
    private static long m54549vf(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optLong("uid", 0L);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: mj */
    public static int m54521mj(String str) {
        return m54467a(m54506i(str));
    }

    /* JADX INFO: renamed from: a */
    private static int m54467a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("ut", 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: y */
    public static double m54581y(String str) {
        return m54535t(m54506i(str));
    }

    /* JADX INFO: renamed from: lg */
    public static double m54517lg(C7088k c7088k) {
        return m54535t(c7088k.mo28351q_());
    }

    /* JADX INFO: renamed from: t */
    private static double m54535t(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: i */
    public static long m54505i() {
        return f51072z;
    }

    /* JADX INFO: renamed from: qa */
    public static String m54533qa(C7088k c7088k) {
        JSONObject jSONObjectMo28351q_ = c7088k.mo28351q_();
        return jSONObjectMo28351q_ != null ? jSONObjectMo28351q_.optString("req_id", "") : "";
    }

    /* JADX INFO: renamed from: vf */
    public static String m54554vf(C7088k c7088k, String str) {
        JSONObject jSONObjectMo28351q_ = c7088k.mo28351q_();
        return jSONObjectMo28351q_ != null ? jSONObjectMo28351q_.optString("rit", str) : str;
    }

    /* JADX INFO: renamed from: cz */
    public static int m54483cz(C7088k c7088k) {
        JSONObject jSONObjectMo28351q_ = c7088k.mo28351q_();
        if (jSONObjectMo28351q_ != null) {
            return jSONObjectMo28351q_.optInt("pricing", 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: jq */
    public static int m54508jq(C7088k c7088k) {
        JSONObject jSONObjectMo28351q_ = c7088k.mo28351q_();
        if (jSONObjectMo28351q_ != null) {
            return jSONObjectMo28351q_.optInt(C5255e.a.f18114h, 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: tn */
    public static String m54545tn(C7088k c7088k) {
        if (c7088k == null) {
            return "";
        }
        C7083i c7083iMo28284lg = c7088k.mo28284lg();
        String strM28034a = c7083iMo28284lg != null ? c7083iMo28284lg.m28034a() : null;
        return TextUtils.isEmpty(strM28034a) ? c7088k.m28524yq() : strM28034a;
    }

    /* JADX INFO: renamed from: c */
    public static String m54480c(C7088k c7088k) {
        if (c7088k.mo28284lg() != null && !TextUtils.isEmpty(c7088k.mo28284lg().m28041t())) {
            return c7088k.mo28284lg().m28041t();
        }
        if (!TextUtils.isEmpty(c7088k.m28340pe())) {
            return c7088k.m28340pe();
        }
        if (!TextUtils.isEmpty(c7088k.mo28422v_())) {
            return c7088k.mo28422v_();
        }
        return "";
    }

    /* JADX INFO: renamed from: ot */
    public static String m54526ot(C7088k c7088k) {
        if (!TextUtils.isEmpty(c7088k.mo28422v_())) {
            return c7088k.mo28422v_();
        }
        if (!TextUtils.isEmpty(c7088k.m28345pr())) {
            return c7088k.m28345pr();
        }
        return "";
    }

    /* JADX INFO: renamed from: w */
    public static void m54577w() {
        if (C9414td.m44755dt()) {
            ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getWebViewUA(true);
        }
    }

    /* JADX INFO: renamed from: mj */
    public static String m54522mj() {
        return UUID.randomUUID().toString();
    }

    /* JADX INFO: renamed from: vf */
    public static String m54555vf(C7762a c7762a) {
        String strDecryptWithCBC;
        try {
            JSONObject jSONObject = new JSONObject(c7762a.mo28821ot());
            int iOptInt = jSONObject.optInt("cypher");
            String strOptString = jSONObject.optString("message");
            if (iOptInt == 3) {
                strDecryptWithCBC = C8831vf.m41161t(strOptString);
            } else if (iOptInt == 4) {
                InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
                strDecryptWithCBC = interfaceC9809iM54313a == null ? "" : interfaceC9809iM54313a.decryptWithCBC(strOptString);
                if (strDecryptWithCBC == null) {
                    strDecryptWithCBC = "";
                }
            } else {
                strDecryptWithCBC = null;
            }
            JSONArray jSONArrayOptJSONArray = new JSONObject(strDecryptWithCBC).optJSONArray("creatives");
            StringBuilder sb = new StringBuilder();
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString2 = ((JSONObject) jSONArrayOptJSONArray.get(i)).optString("material_key");
                    if (i != 0) {
                        sb.append(SymbolExpUtil.SYMBOL_COMMA + strOptString2);
                    } else {
                        sb.append(strOptString2);
                    }
                }
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    @HungeonFlag
    /* JADX INFO: renamed from: y */
    public static String m54582y() {
        if (!TextUtils.isEmpty(f51062jq)) {
            return f51062jq;
        }
        if (C9390c.getContext() != null) {
            try {
                f51062jq = C9390c.getContext().getPackageName();
            } catch (Throwable th) {
                C8826qa.m41128t("ToolUtils", "ToolUtils getPackageName throws exception :", th);
            }
        }
        return f51062jq;
    }

    /* JADX INFO: renamed from: g */
    public static String m54497g() {
        if (TextUtils.isEmpty(f51067qa) && C9390c.getContext() != null) {
            try {
                PackageInfo packageInfo = C9390c.getContext().getPackageManager().getPackageInfo(m54582y(), 0);
                f51067qa = String.valueOf(packageInfo.versionCode);
                f51056cz = packageInfo.versionName;
            } catch (Throwable th) {
                C8826qa.m41128t("ToolUtils", "ToolUtils getVersionCode throws exception :", th);
            }
        }
        return f51067qa;
    }

    /* JADX INFO: renamed from: fo */
    public static String m54494fo() {
        if (TextUtils.isEmpty(f51056cz) && C9390c.getContext() != null) {
            try {
                PackageInfo packageInfo = C9390c.getContext().getPackageManager().getPackageInfo(m54582y(), 0);
                f51067qa = String.valueOf(packageInfo.versionCode);
                f51056cz = packageInfo.versionName;
            } catch (Throwable th) {
                C8826qa.m41128t("ToolUtils", "ToolUtils getVersionName throws exception :", th);
            }
        }
        return f51056cz;
    }

    /* JADX INFO: renamed from: z */
    public static String m54587z() {
        if (!TextUtils.isEmpty(f51057dt) && !f51057dt.equals("0")) {
            return f51057dt;
        }
        String strM31671a = C7461dt.m31667vf().m31671a("total_memory", "0");
        f51057dt = strM31671a;
        return strM31671a;
    }

    /* JADX INFO: renamed from: l */
    public static String m54515l() {
        return String.valueOf(Long.parseLong(m54587z()) * 1024);
    }

    /* JADX INFO: renamed from: g */
    public static String m54498g(String str) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String line;
        try {
            fileReader = new FileReader("/proc/meminfo");
            try {
                bufferedReader = new BufferedReader(fileReader, 4096);
                do {
                    try {
                        line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            C8826qa.m41139vf(th);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused) {
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        } finally {
                        }
                    }
                } while (!line.contains(str));
                if (line == null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                    try {
                        fileReader.close();
                    } catch (Exception unused4) {
                    }
                    return null;
                }
                String str2 = line.split("\\s+")[1];
                try {
                    bufferedReader.close();
                } catch (Exception unused5) {
                }
                try {
                    fileReader.close();
                } catch (Exception unused6) {
                }
                return str2;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
            bufferedReader = null;
        }
    }

    /* JADX INFO: renamed from: ju */
    public static int m54511ju() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 0);
    }

    /* JADX INFO: renamed from: com.byazt.zn.po$2, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 104, 1377})
    public static class AnonymousClass2 implements FilenameFilter {

        /* JADX INFO: renamed from: vf */
        public Pattern f51073vf = Pattern.compile("^cpu[0-9]+$");

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.f51073vf.matcher(str).matches();
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m54501h() {
        if (f51069vf > 0) {
            return f51069vf;
        }
        int iM31668a = C7461dt.m31667vf().m31668a("cpu_cnt", 0);
        f51069vf = iM31668a;
        return iM31668a;
    }

    /* JADX INFO: renamed from: lg */
    public static int m54518lg() {
        if (f51055a > 0) {
            return f51055a;
        }
        int iM31668a = C7461dt.m31667vf().m31668a("cpu_max_freq", 0);
        f51055a = iM31668a;
        return iM31668a;
    }

    /* JADX INFO: renamed from: qa */
    public static int m54531qa() {
        if (f51068t > 0) {
            return f51068t;
        }
        int iM31668a = C7461dt.m31667vf().m31668a("cpu_min_freq", 0);
        f51068t = iM31668a;
        return iM31668a;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057 A[Catch: Exception -> 0x005a, DONT_GENERATE, TRY_LEAVE, TryCatch #1 {Exception -> 0x005a, blocks: (B:20:0x0052, B:22:0x0057), top: B:36:0x0052 }] */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m54536t(int i) {
        BufferedReader bufferedReader;
        Throwable th;
        int i2 = 0;
        FileReader fileReader = null;
        BufferedReader bufferedReader2 = null;
        while (true) {
            i--;
            if (i < 0) {
                return i2;
            }
            try {
                FileReader fileReader2 = new FileReader("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq");
                try {
                    BufferedReader bufferedReader3 = new BufferedReader(fileReader2);
                    try {
                        int i3 = Integer.parseInt(bufferedReader3.readLine());
                        if (i3 > i2) {
                            i2 = i3;
                        }
                        try {
                            bufferedReader3.close();
                            fileReader2.close();
                        } catch (Exception unused) {
                        }
                        bufferedReader2 = bufferedReader3;
                        fileReader = fileReader2;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader3;
                        fileReader = fileReader2;
                        try {
                            C8826qa.m41125dt("ToolUtils", th.getMessage());
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused2) {
                                    bufferedReader2 = bufferedReader;
                                }
                                bufferedReader2 = bufferedReader;
                            } else {
                                bufferedReader2 = bufferedReader;
                            }
                        } finally {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception unused3) {
                                }
                            }
                            if (fileReader != null) {
                                fileReader.close();
                            }
                        }
                    }
                } catch (Throwable th3) {
                    BufferedReader bufferedReader4 = bufferedReader2;
                    th = th3;
                    fileReader = fileReader2;
                    bufferedReader = bufferedReader4;
                }
            } catch (Throwable th4) {
                bufferedReader = bufferedReader2;
                th = th4;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005a A[Catch: Exception -> 0x005d, DONT_GENERATE, TRY_LEAVE, TryCatch #1 {Exception -> 0x005d, blocks: (B:22:0x0055, B:24:0x005a), top: B:38:0x0055 }] */
    /* JADX INFO: renamed from: dt */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m54486dt(int i) {
        BufferedReader bufferedReader;
        Throwable th;
        FileReader fileReader;
        BufferedReader bufferedReader2;
        int i2 = 0;
        FileReader fileReader2 = null;
        BufferedReader bufferedReader3 = null;
        while (true) {
            i--;
            if (i < 0) {
                return i2;
            }
            try {
                fileReader = new FileReader("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_min_freq");
                try {
                    bufferedReader2 = new BufferedReader(fileReader);
                } catch (Throwable th2) {
                    BufferedReader bufferedReader4 = bufferedReader3;
                    th = th2;
                    fileReader2 = fileReader;
                    bufferedReader = bufferedReader4;
                }
            } catch (Throwable th3) {
                bufferedReader = bufferedReader3;
                th = th3;
            }
            try {
                int i3 = Integer.parseInt(bufferedReader2.readLine());
                if (i3 < i2 || i2 == 0) {
                    i2 = i3;
                }
                try {
                    bufferedReader2.close();
                    fileReader.close();
                } catch (Exception unused) {
                }
                bufferedReader3 = bufferedReader2;
                fileReader2 = fileReader;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = bufferedReader2;
                fileReader2 = fileReader;
                try {
                    C8826qa.m41125dt("ToolUtils", th.getMessage());
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused2) {
                            bufferedReader3 = bufferedReader;
                        }
                        bufferedReader3 = bufferedReader;
                    } else {
                        bufferedReader3 = bufferedReader;
                    }
                } finally {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused3) {
                        }
                    }
                    if (fileReader2 != null) {
                        fileReader2.close();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: cz */
    public static long m54484cz() {
        if (f51061i > 0) {
            return f51061i;
        }
        long jM31669a = C7461dt.m31667vf().m31669a("internal_storage", 0L);
        f51061i = jM31669a;
        return jM31669a;
    }

    /* JADX INFO: renamed from: jq */
    public static long m54509jq() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: tn */
    public static long m54544tn() {
        if (f51070w > 0) {
            return f51070w;
        }
        long jM31669a = C7461dt.m31667vf().m31669a("free_storage", 0L);
        f51070w = jM31669a;
        return jM31669a;
    }

    /* JADX INFO: renamed from: c */
    public static long m54479c() {
        if (f51066mj > 0) {
            return f51066mj;
        }
        long jM31669a = C7461dt.m31667vf().m31669a("sdcard_storage", 0L);
        f51066mj = jM31669a;
        return jM31669a;
    }

    /* JADX INFO: renamed from: ot */
    public static long m54525ot() {
        try {
            if (!m54534r()) {
                return 0L;
            }
            StatFs statFs = new StatFs(C8821mj.m41057t(C9390c.getContext(), false, null).getPath());
            return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        } catch (Throwable th) {
            C8826qa.m41125dt("ToolUtils", th.getMessage());
            return 0L;
        }
    }

    /* JADX INFO: renamed from: r */
    private static boolean m54534r() {
        try {
            return "mounted".equals(C8065dt.m36149vf());
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: cp */
    public static int m54481cp() {
        if (f51071y >= 0) {
            return f51071y;
        }
        int iM31668a = C7461dt.m31667vf().m31668a("is_root", -1);
        f51071y = iM31668a;
        return iM31668a;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m54527p() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Map<String, Object> m54561vf(long j, C7088k c7088k, InterfaceC9641mj interfaceC9641mj) {
        HashMap map = new HashMap();
        map.put("video_start_duration", Long.valueOf(j));
        if (c7088k != null) {
            if (!TextUtils.isEmpty(c7088k.mo28171dt())) {
                map.put("creative_id", c7088k.mo28171dt());
            }
            C8192dt c8192dtM28719lg = C7104ox.m28719lg(c7088k);
            if (c8192dtM28719lg != null) {
                map.put("video_resolution", c8192dtM28719lg.getResolution());
                map.put("video_size", Long.valueOf(c8192dtM28719lg.getSize()));
            }
        }
        m54567vf(map, interfaceC9641mj);
        return map;
    }

    /* JADX INFO: renamed from: vf */
    public static Map<String, Object> m54563vf(boolean z, C7088k c7088k, long j, long j2, String str) {
        HashMap map = new HashMap();
        map.put("creative_id", c7088k.mo28171dt());
        map.put(C5781d.f21545b, Long.valueOf(j));
        C8192dt c8192dtM28719lg = C7104ox.m28719lg(c7088k);
        if (c8192dtM28719lg != null) {
            map.put("video_size", Long.valueOf(c8192dtM28719lg.getSize()));
            map.put("video_resolution", c8192dtM28719lg.getResolution());
            map.put("video_preload_size", Long.valueOf(c8192dtM28719lg.getVideoPreloadSize()));
        }
        if (!z) {
            map.put("error_code", Long.valueOf(j2));
            if (TextUtils.isEmpty(str)) {
                str = "unknown";
            }
            map.put("error_message", str);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, Object> m54475a(boolean z, C7088k c7088k, long j, long j2, String str) {
        HashMap map = new HashMap();
        map.put("creative_id", c7088k.mo28171dt());
        map.put(C5781d.f21545b, Long.valueOf(j));
        if (!z) {
            map.put("error_code", Long.valueOf(j2));
            if (TextUtils.isEmpty(str)) {
                str = "unknown";
            }
            map.put("error_message", str);
        }
        return map;
    }

    /* JADX INFO: renamed from: vf */
    public static Map<String, Object> m54562vf(C7088k c7088k, long j, InterfaceC9641mj interfaceC9641mj) {
        HashMap map = new HashMap();
        map.put("creative_id", c7088k.mo28171dt());
        map.put("buffers_time", Long.valueOf(j));
        C8192dt c8192dtM28719lg = C7104ox.m28719lg(c7088k);
        if (c8192dtM28719lg != null) {
            map.put("video_size", Long.valueOf(c8192dtM28719lg.getSize()));
            map.put("video_resolution", c8192dtM28719lg.getResolution());
        }
        m54567vf(map, interfaceC9641mj);
        return map;
    }

    /* JADX INFO: renamed from: vf */
    private static void m54567vf(Map<String, Object> map, InterfaceC9641mj interfaceC9641mj) {
        if (map.containsKey("video_resolution") || interfaceC9641mj == null) {
            return;
        }
        try {
            map.put("video_resolution", String.format(Locale.getDefault(), "%d×%d", Integer.valueOf(interfaceC9641mj.getVideoWidth()), Integer.valueOf(interfaceC9641mj.getVideoHeight())));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: cp */
    public static JSONObject m54482cp(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.mo28351q_();
    }

    /* JADX INFO: renamed from: fo */
    public static boolean m54496fo(String str) {
        try {
            return Pattern.compile("[一-龥]").matcher(str).find();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m54553vf(Context context) {
        try {
            return context.getResources().getConfiguration().getLocales().get(0).getLanguage();
        } catch (Exception e) {
            C8826qa.m41125dt("ToolUtils", e.toString());
            return "";
        }
    }

    /* JADX INFO: renamed from: p */
    public static boolean m54528p(C7088k c7088k) {
        if (c7088k == null || C7115tn.m28849dt(c7088k)) {
            return false;
        }
        int iM28244if = c7088k.m28244if();
        return iM28244if == 5 || iM28244if == 4;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54575vf(boolean z, C7088k c7088k, String str, boolean z2) {
        if (z || c7088k == null) {
            return false;
        }
        try {
            C7065cz c7065czMo28227h = c7088k.mo28227h();
            boolean z3 = c7065czMo28227h != null && c7065czMo28227h.m27670t() == 2 && !c7065czMo28227h.m27676vf() && C9389a.m44356vf().get("dpl_reject_by_dialog", false);
            if (!c7088k.mo28500x_() && !z3) {
                return false;
            }
            String strMo28513y = c7088k.mo28513y();
            if (TextUtils.isEmpty(strMo28513y) && c7065czMo28227h != null && c7065czMo28227h.m27668i() == 1 && !TextUtils.isEmpty(c7065czMo28227h.m27667dt())) {
                strMo28513y = c7065czMo28227h.m27667dt();
            }
            if (!TextUtils.isEmpty(strMo28513y)) {
                C9412s.m44727vf(strMo28513y, c7088k, str, z2);
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m54493e(C7088k c7088k) {
        if (c7088k == null) {
            return true;
        }
        int iM52411w = C9390c.m44357a().m52411w(m54514l(c7088k));
        if (iM52411w == 1) {
            return C8816jq.m41017dt(C9390c.getContext());
        }
        if (iM52411w == 2) {
            return C8816jq.m41018i(C9390c.getContext()) || C8816jq.m41017dt(C9390c.getContext()) || C8816jq.m41023w(C9390c.getContext());
        }
        if (iM52411w != 3) {
            return iM52411w != 5 || C8816jq.m41017dt(C9390c.getContext()) || C8816jq.m41023w(C9390c.getContext());
        }
        return false;
    }

    /* JADX INFO: renamed from: cz */
    private static String m54485cz(String str) {
        if (TextUtils.isEmpty(str)) {
            f51059g = DXRecyclerLayout.LOAD_MORE_EMPTY;
            return "api-access.pangolin-sdk-toutiao1.com";
        }
        if (!str.contains("api-access")) {
            f51059g = str;
            return "api-access.pangolin-sdk-toutiao1.com";
        }
        f51059g = null;
        return str;
    }

    /* JADX INFO: renamed from: jq */
    private static String m54510jq(String str) {
        if (TextUtils.isEmpty(str)) {
            f51058fo = DXRecyclerLayout.LOAD_MORE_EMPTY;
            return "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/";
        }
        if (!str.contains("service/2/app_log")) {
            f51058fo = str;
            return "log-api.pangolin-sdk-toutiao-b.com/service/2/app_log/";
        }
        f51058fo = null;
        return str;
    }

    /* JADX INFO: renamed from: z */
    public static String m54588z(String str) {
        return m54558vf(str, false, 0);
    }

    /* JADX INFO: renamed from: l */
    public static String m54516l(String str) {
        return m54558vf(str, false, 1);
    }

    /* JADX INFO: renamed from: vf */
    public static String m54557vf(String str, boolean z) {
        return m54558vf(str, z, 0);
    }

    /* JADX INFO: renamed from: vf */
    private static String m54558vf(String str, boolean z, int i) {
        String strM52393tn = i == 0 ? C9390c.m44357a().m52393tn() : m54485cz(C9390c.m44357a().m52389td());
        String str2 = "/ad_union_qa/sdk/get_ads";
        if (C10438t.m50963vf() && C9420y.m44864qa().m44936tc() && TextUtils.equals(str, "/api/ad/union/sdk/get_ads/")) {
            strM52393tn = C9420y.m44864qa().m44883dg();
            str = "/ad_union_qa/sdk/get_ads";
        }
        if (C9420y.m44864qa().m44884dh() != null && m54582y().equals("com.pangolin_demo.toutiao") && TextUtils.equals(str, "/api/ad/union/sdk/get_ads/")) {
            strM52393tn = C9420y.m44864qa().m44883dg();
        } else {
            str2 = str;
        }
        String strM54344vf = String.format("https://%s%s", strM52393tn, str2);
        if (C11119fj.m54346vf()) {
            if (!z) {
                strM54344vf = C11119fj.m54341a(strM54344vf);
            }
            String strM54343vf = C11119fj.m54343vf("testIp.txt");
            if (strM54343vf != null) {
                strM54344vf = C11119fj.m54344vf(strM54344vf, strM54343vf);
            }
        }
        return z ? m54546tn(strM54344vf) : strM54344vf;
    }

    /* JADX INFO: renamed from: tn */
    private static String m54546tn(String str) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter(oO00OOOo.OooO0OO, "1371").appendQueryParameter("device_platform", "android").appendQueryParameter("version_code", m54497g()).toString();
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m54492e() {
        String str = String.format("https://%s", m54510jq(C9390c.m44357a().m52334n()));
        return C11119fj.m54341a(Uri.parse(str).buildUpon().appendQueryParameter(MUSConstants.DATETIME, new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date(new Long(System.currentTimeMillis()).longValue()))).toString());
    }

    /* JADX INFO: renamed from: pw */
    public static String m54529pw() {
        return C11119fj.m54341a(String.format("https://%s", "applog.bytedance.net/service/2/app_log_test/"));
    }

    /* JADX INFO: renamed from: ju */
    public static String m54513ju(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("KLLK")) {
            return str.replace("KLLK", "OPPO");
        }
        return str.contains("kllk") ? str.replace("kllk", "oppo") : "";
    }

    /* JADX INFO: renamed from: pw */
    public static boolean m54530pw(C7088k c7088k) {
        return c7088k != null && c7088k.m28388sz() == 1;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54569vf(long j, long j2) {
        long j3 = j2 - j;
        return j3 < 86400000 && j3 > -86400000 && m54548vf(j) == m54548vf(j2);
    }

    /* JADX INFO: renamed from: vf */
    public static long m54548vf(long j) {
        return (j + ((long) TimeZone.getDefault().getOffset(j))) / 86400000;
    }

    /* JADX INFO: renamed from: ww */
    public static boolean m54580ww(C7088k c7088k) {
        return c7088k != null && TextUtils.equals(c7088k.mo28335p(), c7088k.mo28171dt()) && c7088k.mo28209g() == 3 && !TextUtils.isEmpty(m54543td(c7088k));
    }

    /* JADX INFO: renamed from: td */
    public static String m54543td(C7088k c7088k) {
        Object obj;
        String string = "";
        if (c7088k == null) {
            return "";
        }
        C7119w c7119wMo28259jq = c7088k.mo28259jq();
        if (c7119wMo28259jq != null) {
            string = c7119wMo28259jq.m28936ju();
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        C7083i c7083iMo28284lg = c7088k.mo28284lg();
        if (c7083iMo28284lg != null) {
            string = c7083iMo28284lg.m28037dt();
        }
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        Map<String, Object> mapM28372rm = c7088k.m28372rm();
        if (mapM28372rm != null && (obj = mapM28372rm.get("ad_package_name")) != null) {
            string = obj.toString();
        }
        return !TextUtils.isEmpty(string) ? string : c7088k.m28255jc();
    }

    /* JADX INFO: renamed from: ww */
    public static boolean m54579ww() {
        Context context = C9390c.getContext();
        if (context == null) {
            C8826qa.m41126t("params context is null");
            return false;
        }
        boolean z = context.getApplicationInfo().targetSdkVersion >= 30 && Build.VERSION.SDK_INT >= 30 && context.checkSelfPermission("android.permission.QUERY_ALL_PACKAGES") != 0;
        StringBuilder sb = new StringBuilder("can query all package = ");
        sb.append(!z);
        C8826qa.m41136vf("ToolUtils", sb.toString());
        return !z;
    }

    /* JADX INFO: renamed from: vf */
    public static void m54565vf(C7088k c7088k, JSONObject jSONObject) {
        Uri uri;
        int i;
        try {
            String strM54495fo = m54495fo(c7088k);
            int i2 = 3;
            if (TextUtils.isEmpty(strM54495fo)) {
                i = 3;
                uri = null;
            } else {
                uri = Uri.parse(strM54495fo);
                i = 0;
            }
            boolean zM54579ww = m54579ww();
            if (zM54579ww && uri != null) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(uri);
                i = m54477a(intent, false) ? 1 : 2;
            }
            jSONObject.putOpt("scheme_status", Integer.valueOf(i));
            String strM54584yz = m54584yz(c7088k);
            if (!TextUtils.isEmpty(strM54584yz)) {
                i2 = m54541t(strM54584yz) ? 1 : 2;
            }
            jSONObject.put("hit_status", i2);
            jSONObject.putOpt("alist", Boolean.valueOf(C9420y.m44864qa().m44880cz().alist()));
            jSONObject.putOpt("query_auth", Integer.valueOf(zM54579ww ? 1 : 0));
            jSONObject.putOpt(NativeModel.JSON_KEY_SCHEME, uri != null ? C11146ww.m54683vf(uri) : null);
            jSONObject.putOpt("hit_pkg", strM54584yz);
        } catch (Throwable th) {
            C8826qa.m41129t("ToolUtils", th);
        }
    }

    /* JADX INFO: renamed from: yz */
    public static String m54584yz(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        JSONObject jSONObjectM28283lf = c7088k.m28283lf();
        String strOptString = jSONObjectM28283lf != null ? jSONObjectM28283lf.optString("pkg") : null;
        return TextUtils.isEmpty(strOptString) ? m54543td(c7088k) : strOptString;
    }

    /* JADX INFO: renamed from: a */
    public static String m54472a(long j, long j2) {
        return String.valueOf(((int) (Math.abs(j2 - j) / 86400000)) + 1);
    }

    /* JADX INFO: renamed from: a */
    public static int m54466a(C7762a c7762a) {
        if (c7762a == null) {
            return 0;
        }
        try {
            return Integer.parseInt(c7762a.mo28810dt());
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: td */
    public static String m54542td() {
        return m54582y() + ".openadsdk.permission.TT_PANGOLIN";
    }

    /* JADX INFO: renamed from: a */
    public static long m54468a(Context context) {
        int i;
        try {
            i = context.getApplicationInfo().targetSdkVersion;
            try {
                C8826qa.m41138vf("ToolUtils", "targetSdkVersion = ", Integer.valueOf(i));
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            i = -1;
        }
        return i;
    }

    /* JADX INFO: renamed from: t */
    public static long m54537t(Context context) {
        int i;
        try {
            i = context.getApplicationInfo().minSdkVersion;
            try {
                C8826qa.m41138vf("ToolUtils", "minSdkVersion = ", Integer.valueOf(i));
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            i = -1;
        }
        return i;
    }

    /* JADX INFO: renamed from: vf */
    public static Bundle m54550vf(int i, Bundle bundle) {
        int i2 = bundle.getInt("callback_extra_key_reward_amount");
        String string = bundle.getString("callback_extra_key_reward_name");
        int i3 = bundle.getInt("callback_extra_key_error_code");
        String string2 = bundle.getString("callback_extra_key_error_msg");
        float f = bundle.getFloat("callback_extra_key_reward_propose");
        boolean z = bundle.getBoolean("callback_extra_key_video_complete_reward");
        boolean z2 = bundle.getBoolean("callback_extra_key_is_server_verify");
        Bundle bundle2 = new Bundle();
        bundle2.putInt("reward_extra_key_error_code", i3);
        bundle2.putString("reward_extra_key_error_msg", string2);
        bundle2.putString("reward_extra_key_reward_name", string);
        bundle2.putInt("reward_extra_key_reward_amount", i2);
        bundle2.putFloat("reward_extra_key_reward_propose", f);
        bundle2.putBoolean("reward_extra_key_is_server_verify", z2);
        if (i == 0) {
            bundle2.putBoolean("reward_extra_key_has_video_complete_reward", z);
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: vf */
    public static String m54559vf(int[] iArr) {
        if (iArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iArr.length; i++) {
            if (i < iArr.length - 1) {
                sb.append(iArr[i] + SymbolExpUtil.SYMBOL_COMMA);
            } else {
                sb.append(iArr[i]);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: h */
    public static int[] m54503h(String str) {
        if (TextUtils.isEmpty(str)) {
            return new int[0];
        }
        String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
        int[] iArr = new int[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                iArr[i] = Integer.parseInt(strArrSplit[i]);
            } catch (Exception unused) {
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: vf */
    public static void m54564vf(Intent intent, C7088k c7088k) {
        if (c7088k == null) {
            return;
        }
        if (!C9390c.m44357a().m52366rc()) {
            intent.putExtra("multi_process_materialmeta", c7088k.m28288ll().toString());
            return;
        }
        String strMo28330ot = c7088k.mo28330ot();
        intent.putExtra("multi_process_materialmeta_key", strMo28330ot);
        if (C8806c.m40980vf(C9390c.getContext()) && !C9414td.m44755dt()) {
            C9407ot.m44700vf(strMo28330ot, c7088k, C7088k.class);
        } else {
            C10726dt.m52709vf(C10735vf.m52726dt(), "sp_meta").put(strMo28330ot, C8831vf.m41160a(c7088k.m28288ll().toString()));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54568vf(Map<String, Object> map, JSONObject jSONObject, String str) {
        if (jSONObject == null || map == null) {
            return;
        }
        if (!C9390c.m44357a().m52366rc()) {
            map.put("multi_process_materialmeta", jSONObject.toString());
            return;
        }
        map.put("multi_process_materialmeta_key", str);
        if (C8806c.m40980vf(C9390c.getContext())) {
            C9407ot.m44700vf(str, C9416vf.m44827vf(jSONObject), C7088k.class);
        } else {
            C11133n.m54445vf("sp_meta").put(str, C8831vf.m41160a(jSONObject.toString()));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m54566vf(Map<String, Object> map, C7088k c7088k) {
        if (c7088k == null || map == null) {
            return;
        }
        if (!C9390c.m44357a().m52366rc()) {
            map.put("multi_process_materialmeta", c7088k.m28288ll().toString());
            return;
        }
        String strMo28330ot = c7088k.mo28330ot();
        map.put("multi_process_materialmeta_key", strMo28330ot);
        if (C8806c.m40980vf(C9390c.getContext()) && !C9414td.m44755dt()) {
            C9407ot.m44700vf(strMo28330ot, c7088k, C7088k.class);
        } else {
            C10726dt.m52709vf(C10735vf.m52726dt(), "sp_meta").put(strMo28330ot, C8831vf.m41160a(c7088k.m28288ll().toString()));
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7088k m54470a(Intent intent) {
        if (intent == null) {
            return null;
        }
        try {
            String stringExtra = intent.getStringExtra("multi_process_materialmeta");
            if (!TextUtils.isEmpty(stringExtra)) {
                C7088k c7088kM44827vf = C9416vf.m44827vf(new JSONObject(stringExtra));
                if (c7088kM44827vf != null) {
                    return c7088kM44827vf;
                }
            }
        } catch (Exception e) {
            C8826qa.m41128t("ToolUtils", "getMaterialMeta from intent failed", e);
        }
        String stringExtra2 = intent.getStringExtra("multi_process_materialmeta_key");
        C7088k c7088k = (C7088k) C9407ot.m44695a(stringExtra2, C7088k.class);
        if (c7088k != null) {
            return c7088k;
        }
        InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(C10735vf.m52726dt(), "sp_meta");
        String strM41161t = C8831vf.m41161t(interfaceC10751tM52709vf.get(stringExtra2, ""));
        try {
            if (TextUtils.isEmpty(strM41161t)) {
                C8826qa.m41125dt("ToolUtils", "getMaterialMeta from keva failed , md5" + stringExtra2);
                return null;
            }
            return C9416vf.m44827vf(new JSONObject(strM41161t));
        } catch (Exception e2) {
            C8826qa.m41139vf(e2);
            C8826qa.m41128t("ToolUtils", "getMaterialMeta from keva failed", e2);
            return null;
        } finally {
            interfaceC10751tM52709vf.remove(stringExtra2);
        }
    }

    /* JADX INFO: renamed from: yz */
    public static void m54585yz() {
        if (f51064l && f51063ju == C10556t.m51570vf()) {
            return;
        }
        f51064l = true;
        f51063ju = C10556t.m51570vf();
        C9252vf c9252vfM43644vf = C9252vf.m43644vf();
        if (C10556t.m51557a()) {
            c9252vfM43644vf.m43646vf("open_live_saas", new C9442t());
            c9252vfM43644vf.m43646vf("open_miniapp", new C9440dt());
            c9252vfM43644vf.m43646vf("open_landing_page", new C9439a());
            c9252vfM43644vf.m43646vf(Constants.Stage.DOWNLOAD, new C9443vf());
            c9252vfM43644vf.m43646vf("open_scheme", new C9441i());
        } else {
            c9252vfM43644vf.m43646vf("open_sass_live", new C9605z());
            c9252vfM43644vf.m43646vf("open_miniapp", new C9597l());
            c9252vfM43644vf.m43646vf("open_landing_page", new C9591fo());
            c9252vfM43644vf.m43646vf(Constants.Stage.DOWNLOAD, new C9599mj());
            c9252vfM43644vf.m43646vf("open_scheme", new C9596ju());
        }
        c9252vfM43644vf.m43646vf("open_policy", new C9593h());
        c9252vfM43644vf.m43646vf("end_card", new C9592g());
        c9252vfM43644vf.m43646vf("common_popup", new C9602vf());
        c9252vfM43644vf.m43646vf("desc_popup", new C9588a());
        c9252vfM43644vf.m43646vf("permission_popup", new C9601t());
        c9252vfM43644vf.m43646vf("privacy_popup", new C9590dt());
        c9252vfM43644vf.m43646vf("registration_pop", new C9594i());
        c9252vfM43644vf.m43646vf("dislike_popup", new C9603w());
        c9252vfM43644vf.m43646vf("download_popup", new C9604y());
        c9252vfM43644vf.m43646vf("reward_again", new C9595jq());
        c9252vfM43644vf.m43646vf("reward_continue", new C9595jq());
        c9252vfM43644vf.m43646vf("close_reward", new C9589cz());
        c9252vfM43644vf.m43646vf("report_event", new C9598lg());
        c9252vfM43644vf.m43646vf("report_stats", new C9600qa());
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54573vf(String str, C7088k c7088k, Context context) {
        if (TextUtils.isEmpty(str) || c7088k == null || context == null) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("material_meta", c7088k);
        map.put(AtomString.ATOM_EXT_context, context);
        C10556t.m51584vf(str, c7088k.m28288ll(), map);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static String m54474a(C7088k c7088k, String str) {
        C7120wh c7120whMo28112A_;
        if (c7088k == null || (c7120whMo28112A_ = c7088k.mo28112A_()) == null || c7120whMo28112A_.m28953a() != 1 || TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        if (str.indexOf("?") != -1) {
            sb.append("&");
        } else {
            sb.append("?");
        }
        sb.append("open_method=");
        if (!C11051dt.m53921t().m53928vf()) {
            sb.append(2);
            return sb.toString();
        }
        sb.append(c7120whMo28112A_.m28968w());
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m54574vf(String str, AtomicInteger atomicInteger) {
        if (TextUtils.isEmpty(str) || atomicInteger == null) {
            return true;
        }
        if (atomicInteger.get() == 1) {
            return false;
        }
        if (str.startsWith("bytedance") || str.startsWith("nativeapp")) {
            return true;
        }
        if (!str.startsWith("https:") && !str.startsWith("http:")) {
            return true;
        }
        Set<String> set = C7123xj.f29672vf;
        if (set.isEmpty()) {
            m54520mg();
        }
        String host = Uri.parse(str).getHost();
        if (TextUtils.isEmpty(host) || set.isEmpty()) {
            return true;
        }
        for (String str2 : set) {
            if (!TextUtils.isEmpty(str2) && host.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: mg */
    public static void m54520mg() {
        String strM52311kl = C9390c.m44357a().m52311kl();
        try {
            Matcher matcher = Pattern.compile("\\|\\|([a-zA-Z0-9.-]+)\\^").matcher(strM52311kl);
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                if (!TextUtils.isEmpty(strGroup)) {
                    C7123xj.f29672vf.add(strGroup);
                }
            }
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(strM52311kl)) {
            return;
        }
        Set<String> set = C7123xj.f29672vf;
        if (set.isEmpty()) {
            set.add(DXRecyclerLayout.LOAD_MORE_EMPTY);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m54539t(Intent intent) {
        if (intent == null) {
            return;
        }
        Uri data = intent.getData();
        if (data == null) {
            intent.addFlags(268435456);
        } else if (C9390c.m44357a().m52304jq(data.getScheme())) {
            intent.addFlags(805339136);
        } else {
            intent.addFlags(268435456);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static String m54488dt(Context context) {
        try {
            return context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: lg */
    public static boolean m54519lg(String str) {
        long jM54532qa = m54532qa(str);
        return jM54532qa != 0 && System.currentTimeMillis() - (jM54532qa * 1000) > 0;
    }

    /* JADX INFO: renamed from: qa */
    public static long m54532qa(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        Matcher matcher = Pattern.compile("/([^/]+)/video/tos/cn").matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(1);
            if (TextUtils.isEmpty(strGroup)) {
                return 0L;
            }
            try {
                long j = Long.parseLong(strGroup, 16);
                return str.contains("v3-be-pack") ? j + 10800 : j;
            } catch (Exception unused) {
            }
        }
        return 0L;
    }
}
