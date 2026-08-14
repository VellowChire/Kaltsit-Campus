package p007cj.mobile;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile._np;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.interf.PtgSplashAd;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.tracking.ActionTrackManager;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;
import p007cj.mobile.p012fw.component.widgets.PtgShakeView;
import p007cj.mobile.p012fw.widget.web.AdTemplateWebView;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _nu extends _an {

    /* JADX INFO: renamed from: _f */
    public FrameLayout f2162_f;

    /* JADX INFO: renamed from: _g */
    public AdTemplateWebView f2163_g;

    /* JADX INFO: renamed from: _h */
    public LinearLayout f2164_h;

    /* JADX INFO: renamed from: _i */
    public PtgShakeView f2165_i;

    /* JADX INFO: renamed from: _j */
    public TextView f2166_j;

    /* JADX INFO: renamed from: _k */
    public AdSlot f2167_k;

    /* JADX INFO: renamed from: _l */
    public C1522_f f2168_l;

    /* JADX INFO: renamed from: _m */
    public long f2169_m;

    /* JADX INFO: renamed from: _n */
    public Handler f2170_n;

    /* JADX INFO: renamed from: _o */
    public _nt f2171_o;

    /* JADX INFO: renamed from: _p */
    public volatile boolean f2172_p;

    /* JADX INFO: renamed from: _q */
    public final C1683_a f2173_q;

    /* JADX INFO: renamed from: cj.mobile._nu$_a */
    public class C1683_a implements _p4 {
        public C1683_a() {
        }

        @Override // p007cj.mobile._p4
        /* JADX INFO: renamed from: _a */
        public final void mo878_a(int i, JSONObject jSONObject) {
            TextView textView;
            if (i == 1) {
                FrameLayout frameLayout = _nu.this.f2162_f;
                if (frameLayout != null) {
                    frameLayout.performClick();
                    return;
                }
                return;
            }
            if (i != 2) {
                if (i != 3 || (textView = _nu.this.f2166_j) == null) {
                    return;
                }
                Object tag = textView.getTag(C1244R.id.fw_native_view_tag);
                if (tag instanceof _oc) {
                    _oc _ocVar = (_oc) tag;
                    _ocVar.f2244_i = jSONObject.optInt("ux");
                    _ocVar.f2245_j = jSONObject.optInt("uy");
                    _ocVar.f2242_g = jSONObject.optInt("dx");
                    _ocVar.f2243_h = jSONObject.optInt("dy");
                }
                _nu.this.f2166_j.performClick();
                return;
            }
            if (_nu.this.f278_b != null) {
                int iOptInt = jSONObject.optInt("time", 0);
                _np.C1681_d c1681_d = (_np.C1681_d) _nu.this.f278_b;
                ActionTrackManager.m1198_a().m1200_a(_hr.m757_a(_np.this.f2140_m), (_np.this.f2128_a - ((long) iOptInt)) / 1000);
                PtgSplashAd.AdInteractionListener adInteractionListener = _np.this.f2136_i;
                if (adInteractionListener != null) {
                    adInteractionListener.onAdSkip();
                }
                PtgSplashAd.AdInteractionListener adInteractionListener2 = _np.this.f2136_i;
                if (adInteractionListener2 != null) {
                    adInteractionListener2.onDismiss(1);
                }
                _np.this.m1004_a();
            }
        }

        @Override // p007cj.mobile._p4
        /* JADX INFO: renamed from: _b */
        public final void mo881_b(String str) {
            _nt _ntVar;
            _nu _nuVar = _nu.this;
            Handler handler = _nuVar.f2170_n;
            if (handler != null && (_ntVar = _nuVar.f2171_o) != null) {
                handler.removeCallbacks(_ntVar);
                _nuVar.f2171_o = null;
            }
            _nu _nuVar2 = _nu.this;
            InterfaceC1695_v interfaceC1695_v = _nuVar2.f279_c;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo416_a(_nuVar2, PtgErrorCode.SDK_RESOURCE_ERROR, new Exception(str));
            }
        }

        @Override // p007cj.mobile._p4
        /* JADX INFO: renamed from: _f */
        public final void mo1009_f() {
            InterfaceC1577_h interfaceC1577_h = _nu.this.f278_b;
            if (interfaceC1577_h != null) {
                _np.C1681_d c1681_d = (_np.C1681_d) interfaceC1577_h;
                ActionTrackManager.m1198_a().m1200_a(_hr.m757_a(_np.this.f2140_m), _np.this.f2128_a / 1000);
                PtgSplashAd.AdInteractionListener adInteractionListener = _np.this.f2136_i;
                if (adInteractionListener != null) {
                    adInteractionListener.onAdTimeOver();
                }
                PtgSplashAd.AdInteractionListener adInteractionListener2 = _np.this.f2136_i;
                if (adInteractionListener2 != null) {
                    adInteractionListener2.onDismiss(2);
                }
                _np.this.m1004_a();
            }
        }

        @Override // p007cj.mobile._p4
        /* JADX INFO: renamed from: _g */
        public final void mo885_g() {
            _nt _ntVar;
            _nu.this.f2172_p = true;
            _nu _nuVar = _nu.this;
            Handler handler = _nuVar.f2170_n;
            if (handler != null && (_ntVar = _nuVar.f2171_o) != null) {
                handler.removeCallbacks(_ntVar);
                _nuVar.f2171_o = null;
            }
            _nu _nuVar2 = _nu.this;
            if (_nuVar2.f2168_l != null) {
                Context context = _nuVar2.getContext();
                _nu _nuVar3 = _nu.this;
                _b3.m447_a(context, _nuVar3, _nuVar3.f2168_l, _nuVar3.f2162_f, _nuVar3.f2166_j, _nuVar3.f2164_h, _nuVar3.f278_b);
            }
            InterfaceC1695_v interfaceC1695_v = _nu.this.f279_c;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo415_a();
            }
        }
    }

    public _nu(Context context) {
        super(context);
        this.f2169_m = 5000L;
        this.f2172_p = false;
        this.f2173_q = new C1683_a();
    }

    @Override // p007cj.mobile._an
    /* JADX INFO: renamed from: _a */
    public final void mo407_a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C1244R.layout.fw_splash_webview_layout, (ViewGroup) null);
        this.f277_a = viewInflate;
        this.f2162_f = (FrameLayout) viewInflate.findViewById(C1244R.id.ptgAdvertLayout);
        this.f2163_g = (AdTemplateWebView) this.f277_a.findViewById(C1244R.id.adTemplateWebView);
        this.f2166_j = (TextView) this.f277_a.findViewById(C1244R.id.ptgSplashHotArea);
        this.f2164_h = (LinearLayout) this.f277_a.findViewById(C1244R.id.ptgSplashShakeLayout);
        this.f2165_i = (PtgShakeView) this.f277_a.findViewById(C1244R.id.ptgSplashShakeIv);
        _db.m558_a(this.f2166_j);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.f277_a, layoutParams);
        setGravity(17);
        this.f2170_n = new Handler(Looper.getMainLooper());
    }

    @Override // p007cj.mobile._an
    /* JADX INFO: renamed from: _c */
    public final void mo408_c() {
        _nt _ntVar;
        super.mo408_c();
        Handler handler = this.f2170_n;
        if (handler != null && (_ntVar = this.f2171_o) != null) {
            handler.removeCallbacks(_ntVar);
            this.f2171_o = null;
        }
        this.f2170_n = null;
        AdTemplateWebView adTemplateWebView = this.f2163_g;
        if (adTemplateWebView != null) {
            adTemplateWebView.post(new RunnableC1441_2(adTemplateWebView, "stopTime", null));
            this.f2163_g.destroy();
            this.f2163_g = null;
        }
        PtgShakeView ptgShakeView = this.f2165_i;
        if (ptgShakeView != null) {
            ImageView imageView = ptgShakeView.f2889_a;
            if (imageView != null) {
                imageView.clearAnimation();
            }
            _mr _mrVar = ptgShakeView.f2892_d;
            if (_mrVar != null) {
                _mrVar.cancel();
                ptgShakeView.f2892_d = null;
            }
        }
        this.f2168_l = null;
        this.f2167_k = null;
    }

    @Override // p007cj.mobile._an
    public void setAd(C1522_f c1522_f) {
        String strReplace;
        String str;
        AdSlot adSlot;
        this.f2168_l = c1522_f;
        if (TextUtil.isEmpty(c1522_f.f881_M)) {
            InterfaceC1695_v interfaceC1695_v = this.f279_c;
            if (interfaceC1695_v != null) {
                interfaceC1695_v.mo416_a(this, PtgErrorCode.SDK_RESOURCE_ERROR, new Exception("WebSource为空"));
                return;
            }
            return;
        }
        this.f2169_m = _il.m794_a(c1522_f, this.f2167_k);
        String strReplace2 = c1522_f.f881_M;
        strReplace = "";
        if (TextUtil.isEmpty(strReplace2) || (adSlot = this.f2167_k) == null) {
            str = strReplace;
        } else {
            float screenWidth = adSlot.getExpressViewAcceptedWidth() <= 0.0f ? ScreenUtils.getScreenWidth(getContext()) : ScreenUtils.dp2px(this.f2167_k.getExpressViewAcceptedWidth());
            float screenHeight = this.f2167_k.getExpressViewAcceptedHeight() <= 0.0f ? ScreenUtils.getScreenHeight(getContext()) : ScreenUtils.dp2px(this.f2167_k.getExpressViewAcceptedHeight());
            boolean zIsCountdownVisibility = this.f2167_k.isCountdownVisibility();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("width", screenWidth);
                jSONObject.put("height", screenHeight);
                jSONObject.put("hideAdFeedBack", c1522_f.f890_V);
                strReplace2 = strReplace2.replace("__E__", jSONObject.toString());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("time", this.f2169_m / 1000);
                jSONObject2.put("count_visible", zIsCountdownVisibility ? 1 : 2);
                jSONObject2.put("source", c1522_f.m646_j());
                jSONObject2.put("title", c1522_f.m648_l());
                jSONObject2.put("desc", c1522_f.m640_d());
                jSONObject2.put("logo", c1522_f.m645_i());
                JSONArray jSONArray = new JSONArray();
                jSONObject2.put(AtomString.ATOM_EXT_img, jSONArray);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("w", c1522_f.m651_o());
                jSONObject3.put(IAdInterListener.AdReqParam.HEIGHT, c1522_f.m643_g());
                jSONObject3.put("url", c1522_f.m642_f() != null ? c1522_f.m642_f().f1547_a : "");
                jSONArray.put(jSONObject3);
                strReplace = strReplace2.replace("__C__", jSONObject2.toString());
                str = strReplace;
            } catch (JSONException unused) {
                str = strReplace2;
            }
        }
        int iMax = Math.max(Math.min(c1522_f.f901_j, 5000), 1000);
        Handler handler = this.f2170_n;
        if (handler != null) {
            _nt _ntVar = this.f2171_o;
            if (_ntVar != null) {
                handler.removeCallbacks(_ntVar);
                this.f2171_o = null;
            }
            _nt _ntVar2 = new _nt(this);
            this.f2171_o = _ntVar2;
            this.f2170_n.postDelayed(_ntVar2, iMax);
        }
        System.currentTimeMillis();
        this.f2163_g.loadDataWithBaseURL(null, str, "text/html", "UTF-8", null);
        this.f2163_g.setWebViewBridgeListener(this.f2173_q);
    }

    public void setAdSlot(AdSlot adSlot) {
        this.f2167_k = adSlot;
    }
}
