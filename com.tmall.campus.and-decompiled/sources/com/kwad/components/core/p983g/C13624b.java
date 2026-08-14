package com.kwad.components.core.p983g;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.C15014e;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1157k.p1158a.C15377d;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15579be;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.utils.C15631s;
import com.kwad.sdk.utils.SystemUtil;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.g.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13624b extends AbstractC14472a {

    /* JADX INFO: renamed from: Sb */
    public int f58769Sb;

    /* JADX INFO: renamed from: Sc */
    public boolean f58770Sc;

    /* JADX INFO: renamed from: Sd */
    public boolean f58771Sd;

    /* JADX INFO: renamed from: Sf */
    public boolean f58773Sf;

    /* JADX INFO: renamed from: Sg */
    public String f58774Sg;

    /* JADX INFO: renamed from: Sh */
    public boolean f58775Sh;

    /* JADX INFO: renamed from: Sj */
    public long f58777Sj;

    /* JADX INFO: renamed from: Sk */
    public double f58778Sk;

    /* JADX INFO: renamed from: Sl */
    public boolean f58779Sl;

    /* JADX INFO: renamed from: Sm */
    public List<String> f58780Sm;

    /* JADX INFO: renamed from: Sn */
    public double f58781Sn;

    /* JADX INFO: renamed from: So */
    public int f58782So;

    /* JADX INFO: renamed from: Sp */
    public int f58783Sp;

    /* JADX INFO: renamed from: Sq */
    public int f58784Sq;

    /* JADX INFO: renamed from: Sr */
    public int f58785Sr;
    public int defaultType;

    /* JADX INFO: renamed from: Se */
    public int f58772Se = -1;

    /* JADX INFO: renamed from: Si */
    public int f58776Si = -1;

    /* JADX INFO: renamed from: Ss */
    private boolean f58786Ss = false;

    /* JADX INFO: renamed from: St */
    private boolean f58787St = false;

    /* JADX INFO: renamed from: Su */
    private boolean f58788Su = false;
    private Context mContext = ServiceProvider.m70651Ud();

    private C13624b() {
    }

    /* JADX INFO: renamed from: qV */
    public static C13624b m63391qV() {
        C13624b c13624b = new C13624b();
        c13624b.f58769Sb = C15594bt.m71254es(c13624b.mContext);
        c13624b.f58774Sg = m63386ap(c13624b.mContext);
        c13624b.f58772Se = m63389as(c13624b.mContext);
        c13624b.f58775Sh = m63392qW();
        c13624b.f58776Si = SystemUtil.m70677er(c13624b.mContext);
        c13624b.f58777Sj = C15594bt.m71255et(c13624b.mContext);
        c13624b.f58778Sk = SystemUtil.m70676eq(c13624b.mContext);
        c13624b.f58785Sr = m63387aq(c13624b.mContext);
        c13624b.f58783Sp = getScreenHeight(c13624b.mContext);
        c13624b.f58784Sq = getScreenWidth(c13624b.mContext);
        m63384a(c13624b);
        c13624b.defaultType = 1;
        return c13624b;
    }

    /* JADX INFO: renamed from: a */
    private static void m63384a(C13624b c13624b) {
        try {
            String strM68163KO = C14969e.m68163KO();
            if (TextUtils.isEmpty(strM68163KO)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM68163KO);
            if (jSONObject.optBoolean("enableSlidingTrajectory", false)) {
                Pair<List<String>, Double> pairM68441IJ = C15014e.m68441IJ();
                c13624b.f58780Sm = (List) pairM68441IJ.first;
                c13624b.f58781Sn = ((Double) pairM68441IJ.second).doubleValue();
                c13624b.f58786Ss = true;
            }
            if (jSONObject.optBoolean("enableAccessibility", false)) {
                c13624b.f58770Sc = ((Boolean) C15594bt.m71252eF(c13624b.mContext).first).booleanValue();
                c13624b.f58771Sd = ((Boolean) C15594bt.m71252eF(c13624b.mContext).second).booleanValue();
                c13624b.f58787St = true;
            }
            if (jSONObject.optBoolean("enableKeyguardSecure", false)) {
                c13624b.f58779Sl = m63388ar(c13624b.mContext);
                c13624b.f58788Su = true;
            }
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
    }

    /* JADX INFO: renamed from: ap */
    private static String m63386ap(Context context) {
        int iM70995e = C15562aq.m70995e(context, C15580bf.m71108dT(context), C15579be.useNetworkStateDisable());
        if (iM70995e == 1) {
            return Constant.CMCC;
        }
        if (iM70995e == 2) {
            return Constant.CTCC;
        }
        if (iM70995e == 3) {
            return Constant.CUCC;
        }
        return "unknown";
    }

    private static int getScreenWidth(Context context) {
        if (context == null) {
            return 0;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    private static int getScreenHeight(Context context) {
        if (context == null) {
            return 0;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* JADX INFO: renamed from: aq */
    private static int m63387aq(Context context) {
        if (context == null) {
            return -1;
        }
        return context.getResources().getDisplayMetrics().densityDpi;
    }

    /* JADX INFO: renamed from: ar */
    private static boolean m63388ar(Context context) {
        try {
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (keyguardManager != null) {
                return keyguardManager.isKeyguardSecure();
            }
            return false;
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: qW */
    private static boolean m63392qW() {
        C15377d c15377dM71416UE = C15631s.m71416UE();
        return c15377dM71416UE != null && c15377dM71416UE.bmw == 1;
    }

    /* JADX INFO: renamed from: aI */
    public final C13624b m63393aI(boolean z) {
        this.f58773Sf = z;
        return this;
    }

    /* JADX INFO: renamed from: aU */
    public final C13624b m63394aU(int i) {
        this.f58782So = i;
        return this;
    }

    /* JADX INFO: renamed from: as */
    private static int m63389as(@NonNull Context context) {
        if (C14969e.m68211ao(512L)) {
            return -1;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, intentFilter);
            if (intentRegisterReceiver == null) {
                return -1;
            }
            int intExtra = intentRegisterReceiver.getIntExtra("plugged", -1);
            int i = 2;
            if (intExtra != 2) {
                i = 1;
                if (intExtra != 1) {
                    i = 4;
                    if (intExtra != 4) {
                        return intExtra == 0 ? 0 : -1;
                    }
                }
            }
            return i;
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            return -1;
        }
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        return m63390b(this);
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m63390b(C13624b c13624b) {
        JSONObject jSONObject = new JSONObject();
        try {
            C15548ac.putValue(jSONObject, "c_batterylevel", c13624b.f58769Sb);
            C15548ac.putValue(jSONObject, "c_charging", c13624b.f58772Se);
            C15548ac.putValue(jSONObject, "is_cheat_user", c13624b.f58773Sf);
            C15548ac.putValue(jSONObject, "c_operator", c13624b.f58774Sg);
            C15548ac.putValue(jSONObject, "t_root", c13624b.f58775Sh);
            C15548ac.putValue(jSONObject, "c_screenlight", c13624b.f58776Si);
            C15548ac.putValue(jSONObject, "c_total_memory", c13624b.f58777Sj);
            C15548ac.putValue(jSONObject, "c_volume", c13624b.f58778Sk);
            C15548ac.putValue(jSONObject, "c_screen_height", c13624b.f58783Sp);
            C15548ac.putValue(jSONObject, "c_screen_width", c13624b.f58784Sq);
            C15548ac.putValue(jSONObject, "density_dpi", c13624b.f58785Sr);
            C15548ac.putValue(jSONObject, "default_type", c13624b.defaultType);
            if (c13624b.f58786Ss) {
                if (!c13624b.f58780Sm.isEmpty()) {
                    C15548ac.putValue(jSONObject, "s_origin_points", c13624b.f58780Sm);
                }
                double d = c13624b.f58781Sn;
                if (d != 0.0d) {
                    C15548ac.putValue(jSONObject, "s_swipe_max_curvature", d);
                }
            }
            if (c13624b.f58787St) {
                C15548ac.putValue(jSONObject, "t_accessibility_enabled", c13624b.f58770Sc);
                C15548ac.putValue(jSONObject, "t_accessibility_service_existed", c13624b.f58771Sd);
            }
            if (c13624b.f58788Su) {
                C15548ac.putValue(jSONObject, "t_is_keyguard_secure", c13624b.f58779Sl);
            }
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        m63385a(this, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m63385a(C13624b c13624b, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                c13624b.f58769Sb = jSONObject.optInt("c_batterylevel");
                c13624b.f58770Sc = jSONObject.optBoolean("t_accessibility_enabled");
                c13624b.f58771Sd = jSONObject.optBoolean("t_accessibility_service_existed");
                c13624b.f58772Se = jSONObject.optInt("c_charging");
                c13624b.f58773Sf = jSONObject.optBoolean("is_cheat_user");
                c13624b.f58774Sg = jSONObject.optString("c_operator");
                c13624b.f58775Sh = jSONObject.optBoolean("t_root");
                c13624b.f58776Si = jSONObject.optInt("c_screenlight");
                c13624b.f58777Sj = jSONObject.optLong("c_total_memory");
                c13624b.f58778Sk = jSONObject.optDouble("c_volume");
                c13624b.f58779Sl = jSONObject.optBoolean("t_is_keyguard_secure");
                c13624b.f58780Sm = C15548ac.m70819h(jSONObject.optJSONArray("s_origin_points"));
                c13624b.f58781Sn = jSONObject.optDouble("s_swipe_max_curvature");
                c13624b.f58785Sr = jSONObject.optInt("density_dpi");
                c13624b.f58783Sp = jSONObject.optInt("c_screen_height");
                c13624b.f58784Sq = jSONObject.optInt("c_screen_width");
                c13624b.defaultType = jSONObject.optInt("default_type");
            } catch (Throwable th) {
                C14994c.printStackTrace(th);
            }
        }
    }
}
