package p007cj.mobile;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.doodle.Doodle;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.tracking.ActionTrackManager;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.p012fw.activity.PtgWebActivity;

/* JADX INFO: loaded from: classes.dex */
public final class _fj {

    /* JADX INFO: renamed from: _a */
    public AdSlot f995_a;

    /* JADX INFO: renamed from: _b */
    public C1522_f f996_b;

    /* JADX INFO: renamed from: _c */
    public String f997_c;

    /* JADX INFO: renamed from: _d */
    public boolean f998_d;

    /* JADX INFO: renamed from: _e */
    public boolean f999_e;

    /* JADX INFO: renamed from: _f */
    public boolean f1000_f = true;

    /* JADX INFO: renamed from: _g */
    public int f1001_g = 0;

    /* JADX INFO: renamed from: _h */
    public boolean f1002_h = false;

    /* JADX INFO: renamed from: _i */
    public int f1003_i = -1;

    /* JADX INFO: renamed from: _j */
    public int f1004_j = -1;

    /* JADX INFO: renamed from: _k */
    public final AtomicBoolean f1005_k = new AtomicBoolean();

    /* JADX INFO: renamed from: _l */
    public String f1006_l = "M09oIE5lNg9lPFVpPFUiMUB4N0ZjIFgiGm5BFw==";

    /* JADX INFO: renamed from: _m */
    public String f1007_m = "M09oIE5lNg9lPFVpPFUiM0J4O05ifGxNG28=";

    /* JADX INFO: renamed from: _n */
    public String f1008_n = "OlV4Ig==";

    /* JADX INFO: renamed from: _o */
    public String f1009_o = "OlV4IlI=";

    /* JADX INFO: renamed from: _p */
    public String f1010_p = "Jkh4PkQ=";

    /* JADX INFO: renamed from: _q */
    public String f1011_q = "M0VoFE1tNVI=";

    /* JADX INFO: renamed from: _r */
    public String f1012_r = "IVVtIFVNMVVlJEh4O0R/";

    /* JADX INFO: renamed from: _s */
    public String f1013_s = "MVNpM1VpEUljPVJpIA==";

    /* JADX INFO: renamed from: _t */
    public String f1014_t = "IVVtIFVNMVVlJEh4Kw==";

    /* JADX INFO: renamed from: _u */
    public final AtomicBoolean f1015_u = new AtomicBoolean();

    /* JADX INFO: renamed from: _a */
    public static void m670_a(C1522_f c1522_f, Intent intent) {
        if (c1522_f != null) {
            try {
                String str = c1522_f.f896_e;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                intent.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://" + str));
                intent.putExtra("android.intent.extra.REFERRER_NAME", "android-app://" + str);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m671_a(String str) {
        try {
            String str2 = (String) Class.forName(_ln.m895_a("M09oIE5lNg9jIQ9OJ0hgNg==")).getField(_ln.m895_a("EHNNHGU=")).get(null);
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            return str2.equalsIgnoreCase(_ln.m895_a(str));
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m675_a(Activity activity, Intent intent, boolean z) {
        try {
            if (z) {
                if (this.f1001_g == 3) {
                    this.f1002_h = true;
                }
                this.f1001_g = 1;
                if (m677_a(activity, intent)) {
                    return;
                } else {
                    this.f1001_g = 2;
                }
            } else {
                this.f1001_g = 0;
            }
            intent.addFlags(268468224);
            activity.startActivity(intent);
            this.f1004_j = -200;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m676_a(C1522_f c1522_f, AdSlot adSlot) {
        this.f995_a = adSlot;
        this.f996_b = c1522_f;
    }

    /* JADX INFO: renamed from: _b */
    public final void m679_b(Activity activity) {
        try {
            C1522_f c1522_f = this.f996_b;
            String str = c1522_f != null ? c1522_f.f895_d : "";
            if (TextUtils.isEmpty(str)) {
                this.f1004_j = -4102;
                m673_a(activity);
                return;
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            ResolveInfo resolveInfoResolveActivity = activity.getPackageManager().resolveActivity(intent, 65536);
            if (resolveInfoResolveActivity == null) {
                this.f1004_j = -4103;
                m673_a(activity);
                return;
            }
            ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
            if (activityInfo != null) {
                this.f997_c = activityInfo.packageName;
            }
            m670_a(this.f996_b, intent);
            C1522_f c1522_f2 = this.f996_b;
            C1692_s c1692_s = new C1692_s();
            c1692_s.f2369_c = str;
            if (c1522_f2 != null) {
                c1692_s.f2374_h = c1522_f2.f914_w;
            }
            if (c1522_f2 != null) {
                c1692_s.f2370_d = "1".equals(c1522_f2.f882_N);
                c1692_s.f2372_f = c1522_f2.f896_e;
                c1692_s.f2368_b = c1522_f2.m652_p();
                c1692_s.f2371_e = c1522_f2.f883_O;
                c1692_s.f2375_i = c1522_f2.f891_W;
            }
            if (!c1692_s.f2370_d || TextUtils.isEmpty(c1692_s.f2371_e)) {
                m675_a(activity, intent, this.f996_b.m652_p());
            } else {
                m680_b(activity, intent, c1692_s);
            }
        } catch (Exception unused) {
            if (activity.isFinishing()) {
                return;
            }
            activity.finish();
        }
    }

    /* JADX INFO: renamed from: _c */
    public final void m681_c(Activity activity) {
        try {
            Window window = activity.getWindow();
            try {
                window.requestFeature(1);
            } catch (Exception unused) {
            }
            ActionBar actionBar = activity.getActionBar();
            if (actionBar != null) {
                actionBar.hide();
            }
            window.addFlags(TTAdConstant.KEY_CLICK_AREA);
            window.addFlags(AMapEngineUtils.HALF_MAX_P20_WIDTH);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
            window.setGravity(51);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.x = 0;
            attributes.y = 0;
            attributes.height = 1;
            attributes.width = 1;
            window.setAttributes(attributes);
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m673_a(Activity activity) {
        try {
            m672_a();
            C1522_f c1522_f = this.f996_b;
            if (c1522_f != null && c1522_f.m654_r()) {
                this.f1000_f = false;
                C1522_f c1522_f2 = this.f996_b;
                if (c1522_f2 != null && !TextUtils.isEmpty(c1522_f2.f900_i)) {
                    PtgWebActivity.m1244_a(activity, this.f996_b);
                }
            }
            if (activity.isFinishing()) {
                return;
            }
            activity.finish();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m674_a(Activity activity, Intent intent, C1692_s c1692_s) {
        if (c1692_s == null) {
            return;
        }
        try {
            if (activity.getPackageManager().resolveActivity(intent, 65536) == null) {
                return;
            }
            if (c1692_s.f2370_d && !TextUtils.isEmpty(c1692_s.f2371_e)) {
                m680_b(activity, intent, c1692_s);
            } else {
                m675_a(activity, intent, c1692_s.f2368_b);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m677_a(Context context, Intent intent) {
        if (context != null) {
            try {
                String action = intent.getAction();
                Set<String> categories = intent.getCategories();
                if (categories != null && categories.contains(_ln.m895_a(this.f1006_l)) && _ln.m895_a(this.f1007_m).equals(action)) {
                    return false;
                }
                Uri data = intent.getData();
                String scheme = data != null ? data.getScheme() : "";
                if (!_ln.m895_a(this.f1008_n).equals(scheme) && !_ln.m895_a(this.f1009_o).equals(scheme)) {
                    if (!m671_a("OlRtJURl") && !m671_a("Ok5iPVM=") && !m671_a("PVF8PQ==") && !m671_a("JEh6PQ==") && (m671_a("KkhtPUxl") || m671_a("IERoP0g="))) {
                        try {
                            Intent.class.getMethod(_ln.m895_a(this.f1011_q), Integer.TYPE).invoke(intent, 268468224);
                            Array.set(Array.newInstance((Class<?>) Intent.class, 1), 0, intent);
                            Context.class.getMethod(_ln.m895_a(this.f1012_r), Intent[].class).invoke(context, new Intent[]{intent});
                            this.f1004_j = -200;
                            return true;
                        } catch (Exception unused) {
                            return false;
                        }
                    }
                    Intent intent2 = (Intent) Intent.class.getMethod(_ln.m895_a(this.f1013_s), Intent.class, CharSequence.class).invoke(null, intent, _ln.m895_a(this.f1010_p));
                    Intent.class.getMethod(_ln.m895_a(this.f1011_q), Integer.TYPE).invoke(intent2, 268468224);
                    Context.class.getMethod(_ln.m895_a(this.f1014_t), Intent.class).invoke(context, intent2);
                    this.f1004_j = -200;
                    return true;
                }
            } catch (Exception unused2) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: _a */
    public final void m672_a() {
        AdSlot adSlot;
        _ci _ciVarMo1127_i;
        C1522_f c1522_f = this.f996_b;
        if (c1522_f == null || !c1522_f.f884_P || (adSlot = this.f995_a) == null || (_ciVarMo1127_i = adSlot.mo1127_i()) == null || !this.f1015_u.compareAndSet(false, true)) {
            return;
        }
        try {
            _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), this.f995_a);
            _okVar.f2260_c = "dps";
            _oj _ojVarM1053_b = _okVar.m1053_b();
            _ojVarM1053_b.m1040_i(PtgAdSdk.getConfig().getMediaId());
            _ojVarM1053_b.m1035_f(_ciVarMo1127_i.f529_c);
            _ojVarM1053_b.m1033_e(_ciVarMo1127_i.m515_e());
            _ojVarM1053_b.m1026_b(_ciVarMo1127_i.f534_h);
            _ojVarM1053_b.m1022_a(_ciVarMo1127_i.f535_i);
            _ojVarM1053_b.m1045_n(this.f995_a.getUserID());
            _ojVarM1053_b.m1044_m(this.f995_a.getPtgSlotID());
            _ojVarM1053_b.m1028_c(_ciVarMo1127_i.f525_S);
            _ojVarM1053_b.m1030_d(_ciVarMo1127_i.f531_e);
            int i = this.f1001_g;
            boolean z = this.f1002_h;
            int i2 = this.f1003_i;
            int i3 = this.f1004_j;
            try {
                synchronized (_ojVarM1053_b.f2256_a) {
                    _ojVarM1053_b.f2256_a.put("linkMode", i);
                    _ojVarM1053_b.f2256_a.put("backToOld", z);
                    _ojVarM1053_b.f2256_a.put("newLinkCode", i2);
                    _ojVarM1053_b.f2256_a.put("linkCode", i3);
                }
            } catch (Exception e) {
                Error error = _ojVarM1053_b.f2257_b;
                if (error != null) {
                    error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
                }
            }
            String strM899_a = _lt.m899_a(PtgAdSdk.config.getBaseTrackingUrl(), _okVar);
            if (TextUtil.isNotEmpty(strM899_a)) {
                NetUtils.m1156_a(strM899_a);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m680_b(Activity activity, Intent intent, C1692_s c1692_s) {
        int iCheckLink;
        if (activity == null || c1692_s == null) {
            return;
        }
        if (!c1692_s.f2368_b) {
            try {
                this.f1001_g = 0;
                this.f1004_j = -200;
                intent.addFlags(268468224);
                activity.startActivity(intent);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        this.f1001_g = 3;
        try {
            Context applicationContext = activity.getApplicationContext();
            String[] strArr = {c1692_s.f2369_c, c1692_s.f2371_e, c1692_s.f2372_f, c1692_s.f2375_i};
            try {
                _cl.m527_b();
                if (_cl.f624_b) {
                    String[] strArr2 = new String[4];
                    for (int i = 0; i < 4; i++) {
                        String str = strArr[i];
                        if (str == null) {
                            str = "";
                        }
                        strArr2[i] = str;
                    }
                    iCheckLink = Doodle.checkLink(applicationContext, strArr2);
                } else {
                    iCheckLink = -3;
                }
            } catch (Throwable unused2) {
                iCheckLink = -4;
            }
            this.f1003_i = iCheckLink;
        } catch (Throwable unused3) {
        }
        StringBuilder sbM779_a = _ib.m779_a("newCode: ");
        sbM779_a.append(this.f1003_i);
        Log.d("LaunchMangerTag", sbM779_a.toString());
        if (this.f1003_i != 0) {
            m675_a(activity, intent, c1692_s.f2368_b);
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m678_b() {
        _ci _ciVarMo1127_i;
        _oj _ojVar;
        List<String> list;
        try {
            if (this.f996_b.f869_A && this.f1005_k.compareAndSet(false, true)) {
                AdSlot adSlot = this.f995_a;
                if (adSlot != null && adSlot.mo1137_t() != null && adSlot.mo1127_i() != null && adSlot.mo1127_i().m516_f() != null && (!adSlot.mo1127_i().m516_f().isEmpty()) && (_ciVarMo1127_i = this.f995_a.mo1127_i()) != null) {
                    _ok _okVarMo1137_t = this.f995_a.mo1137_t();
                    if (_okVarMo1137_t != null && (_ojVar = _okVarMo1137_t.f2277_t) != null) {
                        int i = this.f1001_g;
                        boolean z = this.f1002_h;
                        int i2 = this.f1003_i;
                        int i3 = this.f1004_j;
                        try {
                            synchronized (_ojVar.f2256_a) {
                                _ojVar.f2256_a.put("linkMode", i);
                                _ojVar.f2256_a.put("backToOld", z);
                                _ojVar.f2256_a.put("newLinkCode", i2);
                                _ojVar.f2256_a.put("linkCode", i3);
                            }
                        } catch (Exception e) {
                            Error error = _ojVar.f2257_b;
                            if (error != null) {
                                error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
                            }
                        }
                    }
                    _om.m1056_a().m1057_a(_ciVarMo1127_i.m516_f(), "", this.f995_a.mo1137_t(), null);
                }
                C1522_f c1522_f = this.f996_b;
                if (c1522_f != null && (list = c1522_f.f897_f) != null && !list.isEmpty()) {
                    List<String> list2 = c1522_f.f897_f;
                    HashMap map = new HashMap();
                    if (!TextUtils.isEmpty(c1522_f.f909_r)) {
                        map.put(RequestParamsUtils.USER_AGENT_KEY, c1522_f.f909_r);
                        map.put("Referer", "");
                    }
                    NetUtils.m1157_a(list2, (HashMap<String, String>) map);
                    Logger.m1204d("PtgAdTrackManager", "AdTrackManager do clk ", c1522_f.f897_f);
                }
                ActionTrackManager actionTrackManagerM1198_a = ActionTrackManager.m1198_a();
                String strM757_a = _hr.m757_a(this.f996_b);
                String str = this.f997_c;
                actionTrackManagerM1198_a.getClass();
                C1976_d.m1230_b(new RunnableC1477_c(actionTrackManagerM1198_a, strM757_a, str));
                m672_a();
            }
        } catch (Exception unused) {
        }
    }
}
