package p007cj.mobile;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import com.meishu.sdk.core.view.DownloadView;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile._ja;
import p007cj.mobile._lh;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.constants.PtgRewardConstant;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.model.AppInfo;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;
import p007cj.mobile.p012fw.activity.PtgBaseVideoActivity;
import p007cj.mobile.p012fw.activity.PtgRewardVideoPortraitActivity;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;
import p007cj.mobile.p012fw.widget.web.AdTemplateWebView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _mm implements _m6 {

    /* JADX INFO: renamed from: _A */
    public boolean f1966_A;

    /* JADX INFO: renamed from: _B */
    public AtomicBoolean f1967_B;

    /* JADX INFO: renamed from: _a */
    public _lh f1970_a;

    /* JADX INFO: renamed from: _b */
    public C1522_f f1971_b;

    /* JADX INFO: renamed from: _c */
    public AdSlot f1972_c;

    /* JADX INFO: renamed from: _d */
    public _f0 f1973_d;

    /* JADX INFO: renamed from: _e */
    public String f1974_e;

    /* JADX INFO: renamed from: _g */
    public String f1976_g;

    /* JADX INFO: renamed from: _h */
    public String f1977_h;

    /* JADX INFO: renamed from: _i */
    public int f1978_i;

    /* JADX INFO: renamed from: _j */
    public int f1979_j;

    /* JADX INFO: renamed from: _m */
    public WeakReference<PtgBaseVideoActivity> f1982_m;

    /* JADX INFO: renamed from: _n */
    public FrameLayout f1983_n;

    /* JADX INFO: renamed from: _o */
    public ProgressBar f1984_o;

    /* JADX INFO: renamed from: _q */
    public boolean f1986_q;

    /* JADX INFO: renamed from: _r */
    public boolean f1987_r;

    /* JADX INFO: renamed from: _s */
    public FrameLayout f1988_s;

    /* JADX INFO: renamed from: _t */
    public _ja f1989_t;

    /* JADX INFO: renamed from: _u */
    public boolean f1990_u;

    /* JADX INFO: renamed from: _x */
    public _ky f1993_x;

    /* JADX INFO: renamed from: _f */
    public boolean f1975_f = false;

    /* JADX INFO: renamed from: _k */
    public boolean f1980_k = false;

    /* JADX INFO: renamed from: _l */
    public boolean f1981_l = false;

    /* JADX INFO: renamed from: _p */
    public int f1985_p = -1;

    /* JADX INFO: renamed from: _v */
    public final AtomicBoolean f1991_v = new AtomicBoolean();

    /* JADX INFO: renamed from: _w */
    public final AtomicBoolean f1992_w = new AtomicBoolean();

    /* JADX INFO: renamed from: _y */
    public boolean f1994_y = false;

    /* JADX INFO: renamed from: _z */
    public Handler f1995_z = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: _C */
    public final C1661_a f1968_C = new C1661_a();

    /* JADX INFO: renamed from: _D */
    public final C1662_b f1969_D = new C1662_b();

    /* JADX INFO: renamed from: cj.mobile._mm$_a */
    public class C1661_a implements _ja.InterfaceC1602_b {
        public C1661_a() {
        }

        @Override // p007cj.mobile._ja.InterfaceC1602_b
        /* JADX INFO: renamed from: _a */
        public final void mo663_a(View view, int i, _ob _obVar) {
            _mm.this.m963_a(view, i, _obVar, false);
        }

        @Override // p007cj.mobile._ja.InterfaceC1602_b
        /* JADX INFO: renamed from: _b */
        public final void mo665_b(View view, int i, _ob _obVar) {
            _mm.this.m964_a("onShakeTriggered", null);
            _mm _mmVar = _mm.this;
            _mmVar.m963_a(view, i, _obVar, true);
            FrameLayout frameLayout = _mmVar.f1988_s;
            if (frameLayout != null) {
                _mt.m975_a(frameLayout, view, (View) null);
            }
        }

        @Override // p007cj.mobile._ja.InterfaceC1602_b
        /* JADX INFO: renamed from: _a */
        public final void mo664_a(boolean z) {
            _mm _mmVar = _mm.this;
            Object[][] objArr = {new Object[]{"visible", Boolean.valueOf(z)}};
            _mmVar.getClass();
            _mmVar.m964_a("onShakeViewChange", _mm.m958_a(objArr));
        }
    }

    /* JADX INFO: renamed from: cj.mobile._mm$_b */
    public class C1662_b implements PtgAppDownloadListener {
        public C1662_b() {
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onDownloadActive(long j, long j2, String str) {
            _m1.m922_a().m926_a(_mm.this.f1974_e, j, j2, str);
            if (j > 0) {
                _mm _mmVar = _mm.this;
                Object[][] objArr = {new Object[]{"progress", Float.valueOf((float) ((j2 * 100.0d) / j))}};
                _mmVar.getClass();
                _mmVar.m964_a("onDownloadProgressUpdate", _mm.m958_a(objArr));
            }
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onDownloadCancel() {
            _m1.m922_a().m932_c(_mm.this.f1974_e);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onDownloadFailed(String str) {
            _m1.m922_a().m928_a(_mm.this.f1974_e, str);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onDownloadFinished(String str) {
            _m1.m922_a().m931_b(_mm.this.f1974_e, str);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onDownloadPaused(long j, long j2, String str) {
            _m1.m922_a().m930_b(_mm.this.f1974_e, j, j2, str);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onIdle() {
            _m1.m922_a().m934_d(_mm.this.f1974_e);
        }

        @Override // p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener
        public final void onInstalled(String str) {
            _m1.m922_a().m933_c(_mm.this.f1974_e, str);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._mm$_c */
    public class C1663_c implements _b4<Boolean> {
        public C1663_c() {
        }

        @Override // p007cj.mobile._b4
        /* JADX INFO: renamed from: _a */
        public final void mo369_a(Boolean bool) {
            _mm _mmVar;
            String msg;
            boolean z;
            int code;
            _mm.this.f1981_l = false;
            if (bool.booleanValue()) {
                _mmVar = _mm.this;
                PtgRewardConstant.ServerErr serverErr = PtgRewardConstant.ServerErr.SUC;
                code = serverErr.getCode();
                msg = serverErr.getMsg();
                z = true;
            } else {
                _mmVar = _mm.this;
                PtgRewardConstant.ServerErr serverErr2 = PtgRewardConstant.ServerErr.SUC_ERR;
                int code2 = serverErr2.getCode();
                msg = serverErr2.getMsg();
                z = false;
                code = code2;
            }
            _mmVar.m962_a(code, msg, z);
        }

        @Override // p007cj.mobile._b4
        public final void onError(AdError adError) {
            _mm _mmVar = _mm.this;
            _mmVar.f1981_l = false;
            _mmVar.m962_a(adError.getErrorCode(), adError.getMessage(), false);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._mm$_e */
    public class C1665_e implements _lh.InterfaceC1639_c {
        public C1665_e() {
        }

        /* JADX INFO: renamed from: _a */
        public final void m967_a(String str) {
            _mm _mmVar = _mm.this;
            String[][] strArr = {new String[]{"state", "error"}, new String[]{"timestamp", String.valueOf(System.currentTimeMillis())}};
            _mmVar.getClass();
            _mmVar.m964_a("onVideoStateChanged", _mm.m958_a(strArr));
            _mm _mmVar2 = _mm.this;
            _mmVar2.f1966_A = true;
            ProgressBar progressBar = _mmVar2.f1984_o;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            _mmVar2.m965_e();
            _m1.m922_a().m925_a(_mmVar2.f1974_e, PtgErrorCode.SDK_RESOURCE_ERROR, str);
            PtgBaseVideoActivity ptgBaseVideoActivity = _mmVar2.f1982_m.get();
            WeakReference<Toast> weakReference = _of.f2253_a;
            Context applicationContext = ptgBaseVideoActivity.getApplicationContext();
            Toast toast = _of.f2253_a.get();
            if (toast != null) {
                toast.cancel();
            }
            Toast toastMakeText = Toast.makeText(applicationContext, "领取奖励成功", 1);
            toastMakeText.show();
            _of.f2253_a = new WeakReference<>(toastMakeText);
            if (_mmVar2.f1982_m.get() != null) {
                _mmVar2.f1982_m.get().mo1239_a();
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static String m958_a(Object[][] objArr) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Object[] objArr2 : objArr) {
                if (objArr2 != null && objArr2.length >= 2) {
                    Object obj = objArr2[0];
                    if (obj instanceof String) {
                        String str = (String) obj;
                        Object objValueOf = objArr2[1];
                        if (objValueOf == null) {
                            objValueOf = JSONObject.NULL;
                        } else if (!(objValueOf instanceof Number) && !(objValueOf instanceof Boolean) && !(objValueOf instanceof JSONObject) && !(objValueOf instanceof JSONArray)) {
                            objValueOf = String.valueOf(objValueOf);
                        }
                        jSONObject.put(str, objValueOf);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: _a */
    public static void m960_a(_mm _mmVar, int i, JSONObject jSONObject) {
        PtgBaseVideoActivity ptgBaseVideoActivity = _mmVar.f1982_m.get();
        if (ptgBaseVideoActivity == null) {
            return;
        }
        if (i == 2) {
            ptgBaseVideoActivity.mo1239_a();
            return;
        }
        if (i == 5) {
            String strOptString = jSONObject.optString("feedbackUrl", null);
            if (TextUtil.isNotEmpty(strOptString)) {
                _di _diVar = new _di(ptgBaseVideoActivity);
                _diVar.setWebViewBridgeListener(new _mo(_mmVar, _diVar, ptgBaseVideoActivity));
                _diVar.m565_a(strOptString, _mmVar.f1983_n);
                return;
            }
            return;
        }
        Object tag = _mmVar.f1988_s.getTag(C1244R.id.fw_native_view_tag);
        if (tag instanceof _oc) {
            _oc _ocVar = (_oc) tag;
            int iOptInt = jSONObject.optInt("dx", -1);
            int iOptInt2 = jSONObject.optInt("dy", -1);
            int iOptInt3 = jSONObject.optInt("ux", -1);
            int iOptInt4 = jSONObject.optInt("uy", -1);
            long jOptLong = jSONObject.optLong("time", -1L);
            if (iOptInt != -1 && iOptInt2 != -1 && iOptInt3 != -1 && iOptInt4 != -1 && jOptLong != -1) {
                _ocVar.f2236_a = iOptInt;
                _ocVar.f2237_b = iOptInt2;
                _ocVar.f2239_d = iOptInt3;
                _ocVar.f2240_e = iOptInt4;
                _ocVar.f2241_f = System.currentTimeMillis();
                _ocVar.f2238_c = System.currentTimeMillis();
            }
        }
        _mmVar.m963_a(_mmVar.f1988_s, i != 6 ? i == 1 ? 4 : 0 : 6, null, false);
    }

    /* JADX INFO: renamed from: _b */
    public static void m961_b(_mm _mmVar) {
        C1522_f c1522_f;
        if (_mmVar.f1975_f) {
            if (!_mmVar.f1986_q || !_mmVar.f1987_r) {
                return;
            }
        } else if (!_mmVar.f1986_q) {
            return;
        }
        if (_mmVar.f1991_v.compareAndSet(false, true)) {
            _mt.m976_a(_mmVar.f1983_n, _mmVar.f1971_b);
            AtomicBoolean atomicBoolean = _mmVar.f1967_B;
            if (atomicBoolean != null && atomicBoolean.compareAndSet(false, true)) {
                _m1.m922_a().m924_a(_mmVar.f1974_e);
            }
            WeakReference<PtgBaseVideoActivity> weakReference = _mmVar.f1982_m;
            PtgBaseVideoActivity ptgBaseVideoActivity = weakReference != null ? weakReference.get() : null;
            if (ptgBaseVideoActivity == null || (c1522_f = _mmVar.f1971_b) == null || _mmVar.f1989_t == null || _mmVar.f1990_u) {
                return;
            }
            _mmVar.f1990_u = true;
            c1522_f.f879_K = System.currentTimeMillis();
            _mmVar.f1989_t.m808_a(ptgBaseVideoActivity);
        }
    }

    @Override // p007cj.mobile._m6
    /* JADX INFO: renamed from: _a */
    public final void mo939_a() {
        _ja _jaVar = this.f1989_t;
        if (_jaVar != null) {
            _jaVar.m809_a(this.f1994_y);
        }
        m964_a("onPageVisibilityChanged", m958_a(new Object[][]{new Object[]{"hidden", Boolean.FALSE}}));
        _cv.m541_a(PtgAdSdk.getContext(), this.f1971_b);
    }

    @Override // p007cj.mobile._m6
    /* JADX INFO: renamed from: _b */
    public final void mo941_b() {
    }

    @Override // p007cj.mobile._m6
    /* JADX INFO: renamed from: _c */
    public final void mo942_c() {
        _ja _jaVar = this.f1989_t;
        if (_jaVar != null) {
            _n8.m999_a(_jaVar.f1468_b);
        }
        m964_a("onPageVisibilityChanged", m958_a(new Object[][]{new Object[]{"hidden", Boolean.TRUE}}));
    }

    @Override // p007cj.mobile._m6
    /* JADX INFO: renamed from: _d */
    public final void mo943_d() {
        _lh _lhVar = this.f1970_a;
        if (_lhVar != null) {
            NiceVideoPlayer niceVideoPlayer = _lhVar.f1778_a;
            if (niceVideoPlayer != null) {
                niceVideoPlayer.m1259_c();
                _lhVar.f1778_a = null;
            }
            if (_lhVar.f1779_b != null) {
                _lhVar.f1779_b = null;
            }
            AdTemplateWebView adTemplateWebView = _lhVar.f1780_c;
            if (adTemplateWebView != null) {
                adTemplateWebView.destroy();
                _lhVar.f1780_c = null;
            }
            ImageView imageView = _lhVar.f1781_d;
            if (imageView != null) {
                imageView.setImageBitmap(null);
                _lhVar.f1781_d = null;
            }
            _lhVar.f1783_f = null;
            this.f1970_a = null;
        }
        Handler handler = this.f1995_z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f1995_z = null;
        }
        _ja _jaVar = this.f1989_t;
        if (_jaVar != null) {
            _jaVar.m812_c();
            _jaVar.f1469_c = null;
            _jaVar.f1470_d = null;
            _jaVar.f1481_o = null;
            this.f1989_t = null;
        }
        WeakReference<PtgBaseVideoActivity> weakReference = this.f1982_m;
        if (weakReference != null) {
            weakReference.clear();
            this.f1982_m = null;
        }
        C1522_f c1522_f = this.f1971_b;
        if (c1522_f != null && c1522_f.f892_a == 0) {
            String str = c1522_f.f900_i;
            HashMap map = _cv.f649_a;
            if (!TextUtils.isEmpty(str)) {
                _cv.f649_a.remove(C1973_a.m1220_c(str));
            }
        }
        _m1 _m1VarM922_a = _m1.m922_a();
        String str2 = this.f1974_e;
        if (str2 == null) {
            _m1VarM922_a.getClass();
        } else {
            List list = (List) _m1VarM922_a.f1856_c.get(str2);
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onAdClose();
                }
            }
        }
        _m1.m922_a().m929_b(this.f1974_e);
    }

    /* JADX INFO: renamed from: _e */
    public final void m965_e() {
        int rewardAmount;
        if (this.f1980_k || this.f1981_l) {
            return;
        }
        _f0 _f0Var = this.f1973_d;
        if (_f0Var.f923_f != 1) {
            PtgRewardConstant.ServerErr serverErr = PtgRewardConstant.ServerErr.DEF;
            m962_a(serverErr.getCode(), serverErr.getMsg(), true);
            return;
        }
        this.f1981_l = true;
        AdSlot adSlot = this.f1972_c;
        String rewardName = (adSlot == null || TextUtils.isEmpty(adSlot.getRewardName())) ? !TextUtils.isEmpty(_f0Var.f921_d) ? _f0Var.f921_d : "" : adSlot.getRewardName();
        AdSlot adSlot2 = this.f1972_c;
        _f0 _f0Var2 = this.f1973_d;
        if (adSlot2 != null && adSlot2.getRewardAmount() > 0) {
            rewardAmount = adSlot2.getRewardAmount();
        } else if (_f0Var2 == null || (rewardAmount = _f0Var2.f922_e) <= 0) {
            rewardAmount = 0;
        }
        _m0.m921_a(this.f1973_d.f924_g, this.f1972_c, rewardName, rewardAmount, new C1663_c());
    }

    /* JADX INFO: renamed from: _f */
    public final String m966_f() {
        _f0 _f0Var;
        List<Integer> list;
        C1522_f c1522_f = this.f1971_b;
        if (c1522_f == null || TextUtil.isEmpty(c1522_f.f881_M) || this.f1982_m.get() == null || (_f0Var = this.f1971_b.f873_E) == null || _f0Var.f925_h == null) {
            return "";
        }
        PtgBaseVideoActivity ptgBaseVideoActivity = this.f1982_m.get();
        String strReplace = this.f1971_b.f881_M;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", ScreenUtils.getScreenWidth(ptgBaseVideoActivity));
            jSONObject.put("height", ScreenUtils.getScreenHeight(ptgBaseVideoActivity));
            jSONObject.put("safeBottom", ScreenUtils.dpToPx(ptgBaseVideoActivity, 9.0f));
            jSONObject.put("hideAdFeedBack", this.f1971_b.f890_V);
            C1587_i c1587_i = this.f1971_b.f910_s;
            if (c1587_i != null) {
                jSONObject.put("showShake", c1587_i.m767_c());
            }
            strReplace = strReplace.replace("__E__", jSONObject.toString());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("source", this.f1971_b.m646_j());
            jSONObject2.put("time", this.f1975_f ? this.f1971_b.m641_e() : 10);
            boolean z = false;
            jSONObject2.put("muted", this.f1973_d.f919_b == 1);
            jSONObject2.put("taskSubedTime", this.f1971_b.f873_E.f925_h.f927_b);
            jSONObject2.put("taskWindowShowTime", this.f1971_b.f873_E.f925_h.f926_a);
            jSONObject2.put("taskType", this.f1971_b.f892_a == 0 ? 2 : 1);
            C1587_i c1587_i2 = this.f1971_b.f910_s;
            jSONObject2.put("isFullCli", c1587_i2 != null && c1587_i2.m769_d() && (list = c1587_i2.f1347_g) != null && list.contains(2));
            C1587_i c1587_i3 = this.f1971_b.f910_s;
            if (c1587_i3 != null && c1587_i3.m765_b()) {
                z = true;
            }
            jSONObject2.put("isFc", z);
            C1587_i c1587_i4 = this.f1971_b.f910_s;
            jSONObject2.put("fcDly", c1587_i4 != null ? c1587_i4.m763_a() : 0L);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("url", this.f1976_g);
            jSONObject3.put("w", this.f1978_i);
            jSONObject3.put(IAdInterListener.AdReqParam.HEIGHT, this.f1979_j);
            if (this.f1971_b.m656_t()) {
                jSONObject2.put("video", jSONObject3);
            } else {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject3);
                jSONObject2.put(AtomString.ATOM_EXT_img, jSONArray);
            }
            AppInfo appInfo = this.f1971_b.f894_c;
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("title", this.f1971_b.m648_l());
            jSONObject4.put("desc", this.f1971_b.m640_d());
            jSONObject4.put("logo", this.f1971_b.m645_i());
            if (appInfo != null) {
                jSONObject4.put("name", appInfo.getName());
                jSONObject4.put("desc_url", appInfo.getFunctionDescUrl());
                jSONObject4.put("package_name", appInfo.getPackage_name());
                jSONObject4.put(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION, appInfo.getPermissionProtocolUrl());
                jSONObject4.put("developer", appInfo.getDevelopers());
                jSONObject4.put("version", appInfo.getAppVersion());
                jSONObject4.put(DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PRIVACY, appInfo.getPrivacyProtocolUrl());
            }
            jSONObject2.put("appInfo", jSONObject4);
            return strReplace.replace("__C__", jSONObject2.toString());
        } catch (JSONException unused) {
            return strReplace;
        }
    }

    @Override // p007cj.mobile._m6
    public final void onWindowFocusChanged(boolean z) {
        _lh _lhVar;
        _lh _lhVar2;
        if (!z) {
            if (!this.f1975_f || (_lhVar = this.f1970_a) == null) {
                return;
            }
            NiceVideoPlayer niceVideoPlayer = _lhVar.f1778_a;
            niceVideoPlayer.getClass();
            NiceVideoPlayer.m1256_a(new _hd(niceVideoPlayer));
            return;
        }
        if (!this.f1975_f || (_lhVar2 = this.f1970_a) == null) {
            return;
        }
        NiceVideoPlayer niceVideoPlayer2 = _lhVar2.f1778_a;
        if (niceVideoPlayer2.f2806_i == 7) {
            return;
        }
        NiceVideoPlayer.m1256_a(new _he(niceVideoPlayer2));
    }

    /* JADX INFO: renamed from: cj.mobile._mm$_d */
    public class C1664_d implements _eq {
        public C1664_d() {
        }

        @Override // p007cj.mobile._eq
        /* JADX INFO: renamed from: _a */
        public final void mo626_a() {
        }

        @Override // p007cj.mobile._eq
        /* JADX INFO: renamed from: _a */
        public final void mo627_a(int i) {
            if (-1 == i) {
                _mm _mmVar = _mm.this;
                Object[][] objArr = {new Object[]{UpdateKey.MARKET_DLD_STATUS, 1}};
                _mmVar.getClass();
                _mmVar.m964_a("onDownloadStatusChange", _mm.m958_a(objArr));
            }
            _mm _mmVar2 = _mm.this;
            _ja _jaVar = _mmVar2.f1989_t;
            if (_jaVar != null) {
                _jaVar.m809_a(_mmVar2.f1994_y);
            }
        }

        @Override // p007cj.mobile._eq
        /* JADX INFO: renamed from: _b */
        public final void mo629_b() {
            _mm _mmVar = _mm.this;
            Object[][] objArr = {new Object[]{UpdateKey.MARKET_DLD_STATUS, 1}};
            _mmVar.getClass();
            _mmVar.m964_a("onDownloadStatusChange", _mm.m958_a(objArr));
        }

        @Override // p007cj.mobile._eq
        /* JADX INFO: renamed from: _a */
        public final void mo628_a(String str) {
            _m1.m922_a().m925_a(_mm.this.f1974_e, PtgErrorCode.SDK_RESOURCE_ERROR, str);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m959_a(_mm _mmVar) {
        if (_mmVar.f1992_w.compareAndSet(false, true)) {
            ProgressBar progressBar = _mmVar.f1984_o;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            WeakReference<PtgBaseVideoActivity> weakReference = _mmVar.f1982_m;
            PtgBaseVideoActivity ptgBaseVideoActivity = weakReference != null ? weakReference.get() : null;
            if (ptgBaseVideoActivity instanceof PtgRewardVideoPortraitActivity) {
                PtgRewardVideoPortraitActivity ptgRewardVideoPortraitActivity = (PtgRewardVideoPortraitActivity) ptgBaseVideoActivity;
                if (ptgRewardVideoPortraitActivity.isFinishing() || !ptgRewardVideoPortraitActivity.f2747_L.compareAndSet(false, true)) {
                    return;
                }
                ptgRewardVideoPortraitActivity.runOnUiThread(new _kf(ptgRewardVideoPortraitActivity));
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m964_a(String str, String str2) {
        AdTemplateWebView adTemplateWebView;
        _lh _lhVar = this.f1970_a;
        if (_lhVar == null || (adTemplateWebView = _lhVar.f1780_c) == null) {
            return;
        }
        adTemplateWebView.post(new RunnableC1441_2(adTemplateWebView, str, str2));
    }

    /* JADX INFO: renamed from: _a */
    public final void m962_a(int i, String str, boolean z) {
        int rewardAmount;
        String rewardName;
        _m1 _m1VarM922_a = _m1.m922_a();
        String str2 = this.f1974_e;
        Bundle bundle = new Bundle();
        bundle.putInt(PtgRewardConstant.REWARD_PARAMS.SERVER_CODE, i);
        bundle.putString(PtgRewardConstant.REWARD_PARAMS.SERVER_MSG, str);
        AdSlot adSlot = this.f1972_c;
        _f0 _f0Var = this.f1973_d;
        if (adSlot != null && adSlot.getRewardAmount() > 0) {
            rewardAmount = adSlot.getRewardAmount();
        } else if (_f0Var == null || (rewardAmount = _f0Var.f922_e) <= 0) {
            rewardAmount = 0;
        }
        bundle.putInt("reward_amount", rewardAmount);
        AdSlot adSlot2 = this.f1972_c;
        _f0 _f0Var2 = this.f1973_d;
        if (adSlot2 == null || TextUtils.isEmpty(adSlot2.getRewardName())) {
            rewardName = (_f0Var2 == null || TextUtils.isEmpty(_f0Var2.f921_d)) ? "" : _f0Var2.f921_d;
        } else {
            rewardName = adSlot2.getRewardName();
        }
        bundle.putString("reward_name", rewardName);
        bundle.putInt("reward_type", this.f1966_A ? 3 : this.f1985_p > 0 ? 2 : 1);
        AdSlot adSlot3 = this.f1972_c;
        if (adSlot3 != null) {
            bundle.putString("extra", adSlot3.getMediaExtra());
            bundle.putString("user_id", this.f1972_c.getUserID());
        } else {
            bundle.putString("extra", "");
            bundle.putString("user_id", "");
        }
        if (str2 == null) {
            _m1VarM922_a.getClass();
        } else {
            List list = (List) _m1VarM922_a.f1856_c.get(str2);
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onRewardVerify(z, bundle);
                }
            }
        }
        this.f1980_k = true;
    }

    /* JADX INFO: renamed from: _a */
    public final void m963_a(View view, int i, _ob _obVar, boolean z) {
        if (view == null || this.f1971_b == null) {
            return;
        }
        AdSlot adSlot = this.f1972_c;
        if (adSlot != null) {
            adSlot.mo1123_e(i);
        }
        this.f1994_y = true;
        C1522_f c1522_f = this.f1971_b;
        c1522_f.f913_v = _obVar;
        _de.m560_a(c1522_f);
        boolean z2 = z && this.f1971_b.m653_q();
        C1522_f c1522_f2 = this.f1971_b;
        if (z2) {
            i = 0;
        }
        _mt.m977_a(view, c1522_f2, i);
        _m1 _m1VarM922_a = _m1.m922_a();
        String str = this.f1974_e;
        if (str == null) {
            _m1VarM922_a.getClass();
        } else {
            List list = (List) _m1VarM922_a.f1856_c.get(str);
            if (list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onAdVideoBarClick();
                }
            }
        }
        _b3.m449_a(view.getContext(), this.f1971_b, this.f1972_c, new C1664_d());
        _ja _jaVar = this.f1989_t;
        if (_jaVar != null) {
            _kj.m844_a(_jaVar.f1476_j, _jaVar.f1478_l);
            this.f1989_t.m812_c();
        }
    }

    @Override // p007cj.mobile._m6
    /* JADX INFO: renamed from: _a */
    public final void mo940_a(PtgBaseVideoActivity ptgBaseVideoActivity, PtgRewardVideoPortraitActivity.C2065_a c2065_a, AtomicBoolean atomicBoolean) {
        _f0 _f0Var;
        WeakReference<PtgBaseVideoActivity> weakReference = new WeakReference<>(ptgBaseVideoActivity);
        this.f1982_m = weakReference;
        this.f1967_B = atomicBoolean;
        PtgBaseVideoActivity ptgBaseVideoActivity2 = weakReference.get();
        if (ptgBaseVideoActivity2 != null) {
            this.f1974_e = ptgBaseVideoActivity2.getIntent().getStringExtra("VIDEO_ADVERT_ID");
            this.f1971_b = (C1522_f) _m1.m922_a().f1854_a.get(this.f1974_e);
            this.f1972_c = (AdSlot) _m1.m922_a().f1855_b.get(this.f1974_e);
            this.f1993_x = new _ky();
            C1522_f c1522_f = this.f1971_b;
            if (c1522_f != null && (_f0Var = c1522_f.f873_E) != null) {
                this.f1973_d = _f0Var;
                boolean zM656_t = c1522_f.m656_t();
                this.f1975_f = zM656_t;
                if (zM656_t) {
                    _kv _kvVarM649_m = this.f1971_b.m649_m();
                    if (_kvVarM649_m != null) {
                        this.f1978_i = _kvVarM649_m.f1718_c;
                        this.f1979_j = _kvVarM649_m.f1719_d;
                        this.f1976_g = _kvVarM649_m.f1716_a;
                        this.f1977_h = _kvVarM649_m.f1717_b;
                    }
                } else {
                    _jw _jwVarM642_f = this.f1971_b.m642_f();
                    if (_jwVarM642_f != null) {
                        this.f1978_i = _jwVarM642_f.f1548_b;
                        this.f1979_j = _jwVarM642_f.f1549_c;
                        this.f1976_g = _jwVarM642_f.f1547_a;
                    }
                }
                if (!TextUtil.isEmpty(this.f1976_g)) {
                    C1522_f c1522_f2 = this.f1971_b;
                    if (c1522_f2 != null && c1522_f2.f892_a == 0) {
                        String str = c1522_f2.f900_i;
                        C1662_b c1662_b = this.f1969_D;
                        HashMap map = _cv.f649_a;
                        if (!TextUtils.isEmpty(str) && c1662_b != null) {
                            String strM1220_c = C1973_a.m1220_c(str);
                            HashMap map2 = _cv.f649_a;
                            if (map2.containsKey(strM1220_c)) {
                                map2.remove(strM1220_c);
                            }
                            map2.put(strM1220_c, c1662_b);
                        }
                    }
                    this.f1983_n = (FrameLayout) ptgBaseVideoActivity.findViewById(C1244R.id.ptg_video_reward_container);
                    this.f1988_s = (FrameLayout) ptgBaseVideoActivity.findViewById(C1244R.id.ptg_reward_root);
                    this.f1984_o = (ProgressBar) ptgBaseVideoActivity.findViewById(C1244R.id.ptg_reward_playable_loading);
                    _ox.m1075_a((ImageView) ptgBaseVideoActivity.findViewById(C1244R.id.ptg_sdk_ad_logo_iv));
                    _ja _jaVar = new _ja(this.f1971_b, this.f1968_C);
                    this.f1989_t = _jaVar;
                    FrameLayout frameLayout = this.f1988_s;
                    _jaVar.f1469_c = frameLayout;
                    _jaVar.f1470_d = frameLayout;
                    _mt.m975_a(frameLayout, frameLayout, (View) null);
                    ProgressBar progressBar = this.f1984_o;
                    if (progressBar != null) {
                        progressBar.setVisibility(0);
                    }
                    _lh.C1638_b c1638_b = new _lh.C1638_b();
                    c1638_b.f1787_a = this.f1973_d.f918_a;
                    c1638_b.f1788_b = this.f1978_i;
                    c1638_b.f1789_c = this.f1979_j;
                    c1638_b.f1791_e = this.f1975_f;
                    c1638_b.f1790_d = this.f1976_g;
                    _lh _lhVar = new _lh(ptgBaseVideoActivity, c1638_b);
                    this.f1970_a = _lhVar;
                    _lhVar.setContainerListener(new C1665_e());
                    this.f1983_n.addView(this.f1970_a, new FrameLayout.LayoutParams(-1, -1));
                    if (this.f1975_f) {
                        _lh _lhVar2 = this.f1970_a;
                        String str2 = this.f1976_g;
                        String str3 = this.f1977_h;
                        _lhVar2.setAdType(EnumC1442_3.VIDEO);
                        _lhVar2.m886_a();
                        if (!TextUtil.isEmpty(str3)) {
                            str2 = str3;
                        }
                        _lhVar2.m888_a(str2);
                        _lhVar2.f1785_h = true;
                        NiceVideoPlayer niceVideoPlayer = _lhVar2.f1778_a;
                        if (niceVideoPlayer != null) {
                            if (niceVideoPlayer.f2806_i == 4) {
                                NiceVideoPlayer.m1256_a(new _he(niceVideoPlayer));
                            } else {
                                niceVideoPlayer.m1260_d();
                            }
                        }
                        if (this.f1970_a != null) {
                            this.f1970_a.f1780_c.loadDataWithBaseURL(null, m966_f(), "text/html", "UTF-8", null);
                        }
                        this.f1970_a.setMute(this.f1973_d.f919_b == 1);
                    } else {
                        this.f1970_a.m889_b(m966_f());
                    }
                    this.f1995_z.postDelayed(new _mn(this), 5000L);
                    return;
                }
            }
        }
        _m1 _m1VarM922_a = _m1.m922_a();
        String str4 = this.f1974_e;
        AdErrorImpl adErrorImpl = new AdErrorImpl();
        adErrorImpl.f2470_a = 10016;
        adErrorImpl.f2471_b = "数据初始化失败";
        _m1VarM922_a.m927_a(str4, adErrorImpl);
        ptgBaseVideoActivity.mo1239_a();
    }
}
