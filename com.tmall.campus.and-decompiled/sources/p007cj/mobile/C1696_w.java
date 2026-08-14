package p007cj.mobile;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.anythink.core.p212d.p214b.C5255e;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.model.PtgAdLoadType;

/* JADX INFO: renamed from: cj.mobile._w */
/* JADX INFO: loaded from: classes.dex */
public class C1696_w implements AdSlot {

    /* JADX INFO: renamed from: _A */
    public long f2389_A;

    /* JADX INFO: renamed from: _D */
    public long f2392_D;

    /* JADX INFO: renamed from: _E */
    public _c7 f2393_E;

    /* JADX INFO: renamed from: _J */
    public boolean f2398_J;

    /* JADX INFO: renamed from: _K */
    public int f2399_K;

    /* JADX INFO: renamed from: _L */
    public _au f2400_L;

    /* JADX INFO: renamed from: _Q */
    public String f2405_Q;

    /* JADX INFO: renamed from: _a */
    public String f2409_a;

    /* JADX INFO: renamed from: _b */
    public String f2410_b;

    /* JADX INFO: renamed from: _c */
    public String f2411_c;

    /* JADX INFO: renamed from: _d */
    public int f2412_d;

    /* JADX INFO: renamed from: _e */
    public int f2413_e;

    /* JADX INFO: renamed from: _i */
    public int f2417_i;

    /* JADX INFO: renamed from: _j */
    public int f2418_j;

    /* JADX INFO: renamed from: _m */
    public _ci f2421_m;

    /* JADX INFO: renamed from: _n */
    public WeakReference<ViewGroup> f2422_n;

    /* JADX INFO: renamed from: _o */
    public WeakReference<ViewGroup> f2423_o;

    /* JADX INFO: renamed from: _p */
    public long f2424_p;

    /* JADX INFO: renamed from: _q */
    public int f2425_q;

    /* JADX INFO: renamed from: _r */
    public List<View> f2426_r;

    /* JADX INFO: renamed from: _s */
    public List<View> f2427_s;

    /* JADX INFO: renamed from: _t */
    public int f2428_t;

    /* JADX INFO: renamed from: _u */
    public _ok f2429_u;

    /* JADX INFO: renamed from: _v */
    public int f2430_v;

    /* JADX INFO: renamed from: _w */
    public boolean f2431_w;

    /* JADX INFO: renamed from: _x */
    public boolean f2432_x;

    /* JADX INFO: renamed from: _y */
    public int f2433_y;

    /* JADX INFO: renamed from: _f */
    public float f2414_f = 0.0f;

    /* JADX INFO: renamed from: _g */
    public float f2415_g = 0.0f;

    /* JADX INFO: renamed from: _l */
    public boolean f2420_l = true;

    /* JADX INFO: renamed from: _z */
    public int f2434_z = 1;

    /* JADX INFO: renamed from: _B */
    public PtgAdLoadType f2390_B = PtgAdLoadType.UNKNOWN;

    /* JADX INFO: renamed from: _C */
    public boolean f2391_C = true;

    /* JADX INFO: renamed from: _F */
    public String f2394_F = "";

    /* JADX INFO: renamed from: _G */
    public int f2395_G = 0;

    /* JADX INFO: renamed from: _H */
    public String f2396_H = "";

    /* JADX INFO: renamed from: _I */
    public String f2397_I = "";

    /* JADX INFO: renamed from: _M */
    public float f2401_M = 10.0f;

    /* JADX INFO: renamed from: _N */
    public float f2402_N = 10.0f;

    /* JADX INFO: renamed from: _O */
    public float f2403_O = 10.0f;

    /* JADX INFO: renamed from: _P */
    public float f2404_P = 10.0f;

    /* JADX INFO: renamed from: _R */
    public int f2406_R = 0;

    /* JADX INFO: renamed from: _S */
    public String f2407_S = "";

    /* JADX INFO: renamed from: _T */
    public long f2408_T = 0;

    /* JADX INFO: renamed from: _h */
    public int f2416_h = 1;

    /* JADX INFO: renamed from: _k */
    public boolean f2419_k = true;

    public C1696_w() {
    }

    public C1696_w(int i) {
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _a */
    public final ViewGroup mo1104_a() {
        WeakReference<ViewGroup> weakReference = this.f2422_n;
        return weakReference == null ? mo1136_s() : weakReference.get();
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _a */
    public AdSlot mo1105_a(AdSlot adSlot) {
        if (adSlot instanceof C1696_w) {
            C1696_w c1696_w = (C1696_w) adSlot;
            c1696_w.f2409_a = this.f2409_a;
            c1696_w.f2410_b = this.f2410_b;
            c1696_w.f2411_c = this.f2411_c;
            c1696_w.f2412_d = this.f2412_d;
            c1696_w.f2413_e = this.f2413_e;
            c1696_w.f2414_f = this.f2414_f;
            c1696_w.f2415_g = this.f2415_g;
            c1696_w.f2416_h = this.f2416_h;
            c1696_w.f2394_F = this.f2394_F;
            c1696_w.f2395_G = this.f2395_G;
            c1696_w.f2396_H = this.f2396_H;
            c1696_w.f2397_I = this.f2397_I;
            c1696_w.f2417_i = this.f2417_i;
            c1696_w.f2418_j = this.f2418_j;
            c1696_w.f2419_k = this.f2419_k;
            c1696_w.f2420_l = this.f2420_l;
            _ci _ciVar = this.f2421_m;
            c1696_w.f2421_m = _ciVar;
            c1696_w.f2422_n = this.f2422_n;
            c1696_w.f2423_o = this.f2423_o;
            c1696_w.f2424_p = this.f2424_p;
            c1696_w.f2425_q = this.f2425_q;
            c1696_w.f2426_r = this.f2426_r;
            c1696_w.f2427_s = this.f2427_s;
            c1696_w.f2428_t = this.f2428_t;
            c1696_w.f2429_u = this.f2429_u;
            c1696_w.f2430_v = this.f2430_v;
            c1696_w.f2431_w = this.f2431_w;
            c1696_w.f2432_x = this.f2432_x;
            c1696_w.f2433_y = this.f2433_y;
            c1696_w.f2434_z = this.f2434_z;
            c1696_w.f2393_E = this.f2393_E;
            c1696_w.f2389_A = this.f2389_A;
            c1696_w.f2399_K = this.f2399_K;
            c1696_w.f2390_B = this.f2390_B;
            c1696_w.f2391_C = this.f2391_C;
            c1696_w.f2392_D = this.f2392_D;
            c1696_w.f2400_L = this.f2400_L;
            c1696_w.f2401_M = this.f2401_M;
            c1696_w.f2402_N = this.f2402_N;
            c1696_w.f2403_O = this.f2403_O;
            c1696_w.f2404_P = this.f2404_P;
            c1696_w.f2405_Q = this.f2405_Q;
            c1696_w.f2406_R = this.f2406_R;
            c1696_w.f2407_S = this.f2407_S;
            c1696_w.f2408_T = this.f2408_T;
            if (_ciVar != null) {
                c1696_w.mo1110_a(_ciVar);
            }
        }
        return adSlot;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _a */
    public final void mo1106_a(int i) {
        this.f2430_v = i;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _a */
    public final void mo1107_a(long j) {
        this.f2424_p = j;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _a */
    public final void mo1108_a(FrameLayout frameLayout) {
        this.f2422_n = new WeakReference<>(frameLayout);
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _a */
    public final void mo1109_a(_c7 _c7Var) {
        if (_c7Var != null) {
            _mw.f2030_a = _c7Var;
        }
        this.f2393_E = _c7Var;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _a */
    public final void mo1110_a(_ci _ciVar) {
        mo1119_c(_ciVar);
        this.f2423_o = new WeakReference<>(mo1104_a());
        this.f2410_b = _ciVar.f521_O;
        this.f2411_c = _ciVar.m515_e();
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _a */
    public final void mo1111_a(_ok _okVar) {
        this.f2429_u = _okVar;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _a */
    public final void mo1112_a(String str) {
        this.f2407_S = str;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _b */
    public AdSlot mo1113_b(_ci _ciVar) {
        AdSlot adSlotMo1105_a = mo1105_a(new _bw(this));
        adSlotMo1105_a.mo1110_a(_ciVar);
        return adSlotMo1105_a;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _b */
    public final void mo1114_b() {
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _b */
    public final void mo1115_b(int i) {
        this.f2425_q = i;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _b */
    public final void mo1116_b(long j) {
        this.f2408_T = j;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _c */
    public final _au mo1117_c() {
        return this.f2400_L;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _c */
    public final void mo1118_c(int i) {
        _ci _ciVar = this.f2421_m;
        if (_ciVar != null) {
            long j = i;
            _ciVar.f534_h = (long) (j * _ciVar.f533_g);
            _ciVar.f535_i = j;
        }
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _d */
    public final String mo1120_d() {
        return this.f2407_S;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _d */
    public final void mo1121_d(int i) {
        this.f2434_z = i;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _e */
    public final int mo1122_e() {
        return this.f2434_z;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _e */
    public final void mo1123_e(int i) {
        this.f2399_K = i;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _f */
    public final boolean mo1124_f() {
        return this.f2398_J;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _g */
    public final long mo1125_g() {
        return this.f2424_p;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _h */
    public final void mo1126_h() {
        this.f2398_J = true;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _i */
    public final _ci mo1127_i() {
        return this.f2421_m;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _j */
    public final int mo1128_j() {
        return this.f2428_t;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _k */
    public final void mo1129_k() {
        this.f2428_t = 1;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _l */
    public final String mo1130_l() {
        _ok _okVar = this.f2429_u;
        return _okVar != null ? _okVar.f2265_h : "";
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _m */
    public final _c7 mo1131_m() {
        return this.f2393_E;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _n */
    public final int mo1132_n() {
        return this.f2433_y;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _o */
    public final void mo1133_o() {
        this.f2431_w = true;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _p */
    public final String mo1134_p() {
        return this.f2410_b;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _q */
    public final long mo1135_q() {
        return this.f2408_T;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _s */
    public final ViewGroup mo1136_s() {
        WeakReference<ViewGroup> weakReference = this.f2423_o;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _t */
    public final _ok mo1137_t() {
        return this.f2429_u;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _u */
    public final int mo1138_u() {
        return this.f2399_K;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _v */
    public final int mo1139_v() {
        return this.f2425_q;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _w */
    public final int mo1140_w() {
        return this.f2430_v;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _x */
    public final boolean mo1141_x() {
        return this.f2431_w;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final int getAdCount() {
        return this.f2416_h;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final PtgAdLoadType getAdLoadType() {
        return this.f2390_B;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final long getBasePrice() {
        return this.f2389_A;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final List<View> getClickView() {
        return this.f2426_r;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final String getCodeId() {
        return this.f2411_c;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final long getCountdownTime() {
        return this.f2392_D;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final List<View> getCreativeView() {
        return this.f2427_s;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final float getExpressViewAcceptedHeight() {
        return this.f2415_g;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final float getExpressViewAcceptedWidth() {
        return this.f2414_f;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final String getExpressViewColor() {
        return this.f2405_Q;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final float getExpressViewPaddingBottom() {
        return this.f2404_P;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final float getExpressViewPaddingLeft() {
        return this.f2401_M;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final float getExpressViewPaddingRight() {
        return this.f2403_O;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final float getExpressViewPaddingTop() {
        return this.f2402_N;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final int getImgAcceptedHeight() {
        return this.f2413_e;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final int getImgAcceptedWidth() {
        return this.f2412_d;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final String getMediaExtra() {
        return this.f2396_H;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final String getPtgSlotID() {
        return this.f2409_a;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final int getRewardAmount() {
        return this.f2395_G;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final String getRewardName() {
        return this.f2394_F;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final int getTimeoutMs() {
        return this.f2406_R;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final String getUserID() {
        return this.f2397_I;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final boolean isAutoPlay() {
        return this.f2419_k;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final boolean isCountdownVisibility() {
        return this.f2391_C;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final boolean isPlayMuted() {
        return this.f2420_l;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final boolean isSelfRender() {
        return this.f2432_x;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final void setAdCount(int i) {
        this.f2416_h = i;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final void setAdLoadType(PtgAdLoadType ptgAdLoadType) {
        this.f2390_B = ptgAdLoadType;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final void setBasePrice(long j) {
        this.f2389_A = j;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final void setCodeID(String str) {
        this.f2411_c = str;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final void setCountdownTime(long j) {
        this.f2392_D = j;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final void setCountdownVisibility(boolean z) {
        this.f2391_C = z;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final void setExpressViewColor(String str) {
        this.f2405_Q = str;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final void setTimeoutMs(int i) {
        this.f2406_R = i;
    }

    public final String toString() {
        StringBuilder sbM798_a = C1597_j.m798_a(_ib.m779_a("AdSlot{mCodeId='"), this.f2411_c, DinamicTokenizer.TokenSQ, ", mImgAcceptedWidth=");
        sbM798_a.append(this.f2412_d);
        sbM798_a.append(", mImgAcceptedHeight=");
        sbM798_a.append(this.f2413_e);
        sbM798_a.append(", mExpressViewAcceptedWidth=");
        sbM798_a.append(this.f2414_f);
        sbM798_a.append(", mExpressViewAcceptedHeight=");
        sbM798_a.append(this.f2415_g);
        sbM798_a.append(", mAdCount=");
        sbM798_a.append(this.f2416_h);
        sbM798_a.append(", mRewardName='");
        StringBuilder sbM798_a2 = C1597_j.m798_a(sbM798_a, this.f2394_F, DinamicTokenizer.TokenSQ, ", mRewardAmount=");
        sbM798_a2.append(this.f2395_G);
        sbM798_a2.append(", mMediaExtra='");
        StringBuilder sbM798_a3 = C1597_j.m798_a(C1597_j.m798_a(sbM798_a2, this.f2396_H, DinamicTokenizer.TokenSQ, ", mUserID='"), this.f2397_I, DinamicTokenizer.TokenSQ, ", mOrientation=");
        sbM798_a3.append(this.f2417_i);
        sbM798_a3.append(", mNativeAdType=");
        sbM798_a3.append(this.f2418_j);
        sbM798_a3.append(", mIsAutoPlay=");
        sbM798_a3.append(this.f2419_k);
        sbM798_a3.append(DinamicTokenizer.TokenRBR);
        return sbM798_a3.toString();
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    public final void withBid(String str) {
        _au _auVar;
        if (TextUtils.isEmpty(str)) {
            _auVar = null;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                _auVar = new _au();
                _auVar.f318_a = jSONObject.optString("reqid");
                _auVar.f320_c = jSONObject.optString(C5255e.a.f18114h);
                _auVar.f319_b = jSONObject.optString("data");
            } catch (Exception unused) {
                _auVar = null;
            }
        }
        this.f2400_L = _auVar;
    }

    @Override // p007cj.mobile.adsdk.lib.model.AdSlot
    /* JADX INFO: renamed from: _c */
    public final void mo1119_c(_ci _ciVar) {
        this.f2421_m = _ciVar;
        this.f2410_b = _ciVar.f521_O;
        this.f2411_c = _ciVar.m515_e();
    }
}
