package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.wireless.security.SecExceptionCode;
import com.anythink.core.common.p119f.C4576a;
import com.baidu.mobads.sdk.api.BiddingListener;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.api.SplashAd;
import com.baidu.mobads.sdk.api.SplashAdListener;
import com.baidu.mobads.sdk.api.SplashInteractionListener;
import com.ubixnow.ooooo.o0O0o;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.dk */
/* JADX INFO: loaded from: classes2.dex */
public class C5792dk extends AbstractC5731bj {

    /* JADX INFO: renamed from: J */
    private static int f21604J;

    /* JADX INFO: renamed from: P */
    private static C5792dk f21605P;

    /* JADX INFO: renamed from: A */
    private int f21606A;

    /* JADX INFO: renamed from: B */
    private int f21607B;

    /* JADX INFO: renamed from: C */
    private int f21608C;

    /* JADX INFO: renamed from: D */
    private int f21609D;

    /* JADX INFO: renamed from: E */
    private boolean f21610E;

    /* JADX INFO: renamed from: F */
    private boolean f21611F;

    /* JADX INFO: renamed from: G */
    private boolean f21612G;

    /* JADX INFO: renamed from: H */
    private boolean f21613H;

    /* JADX INFO: renamed from: I */
    private int f21614I;

    /* JADX INFO: renamed from: K */
    private SplashAdListener f21615K;

    /* JADX INFO: renamed from: L */
    private SplashAd.OnFinishListener f21616L;

    /* JADX INFO: renamed from: M */
    private SplashAd.SplashFocusAdListener f21617M;

    /* JADX INFO: renamed from: N */
    private SplashAd.SplashCardAdListener f21618N;

    /* JADX INFO: renamed from: O */
    private RequestParameters f21619O;

    /* JADX INFO: renamed from: Q */
    private C5688a f21620Q;

    /* JADX INFO: renamed from: R */
    private SplashAd.SplashAdDownloadDialogListener f21621R;

    /* JADX INFO: renamed from: S */
    private HashMap<String, String> f21622S;

    /* JADX INFO: renamed from: a */
    protected int f21623a;

    /* JADX INFO: renamed from: t */
    protected int f21624t;

    /* JADX INFO: renamed from: u */
    public boolean f21625u;

    /* JADX INFO: renamed from: v */
    public boolean f21626v;

    /* JADX INFO: renamed from: w */
    public boolean f21627w;

    /* JADX INFO: renamed from: x */
    public boolean f21628x;

    /* JADX INFO: renamed from: y */
    private RelativeLayout f21629y;

    /* JADX INFO: renamed from: z */
    private String f21630z;

    public C5792dk(Context context, String str, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4) {
        super(context);
        this.f21614I = 60;
        this.f21623a = 67;
        this.f21624t = -16777216;
        this.f21626v = false;
        this.f21627w = false;
        this.f21628x = false;
        this.f21630z = str;
        this.f21606A = i;
        this.f21607B = i2;
        this.f21608C = i3;
        this.f21609D = i4;
        this.f21610E = z;
        this.f21611F = z2;
        this.f21612G = z4;
        this.f21613H = z3;
    }

    /* JADX INFO: renamed from: a */
    public void m18525a(RelativeLayout relativeLayout) {
        this.f21629y = relativeLayout;
    }

    /* JADX INFO: renamed from: a */
    public void m18522a(int i) {
        this.f21623a = i;
    }

    /* JADX INFO: renamed from: c */
    public void m18534c(int i) {
        this.f21624t = i;
    }

    /* JADX INFO: renamed from: d */
    public void m18536d(int i) {
        this.f21614I = i;
    }

    /* JADX INFO: renamed from: a */
    public void m18530a(SplashAdListener splashAdListener) {
        this.f21615K = splashAdListener;
    }

    /* JADX INFO: renamed from: a */
    public void m18529a(SplashAd.SplashFocusAdListener splashFocusAdListener) {
        this.f21617M = splashFocusAdListener;
        this.f21627w = false;
    }

    /* JADX INFO: renamed from: a */
    public void m18528a(SplashAd.SplashCardAdListener splashCardAdListener) {
        this.f21618N = splashCardAdListener;
        this.f21627w = false;
    }

    /* JADX INFO: renamed from: a */
    public void m18526a(RequestParameters requestParameters) {
        this.f21619O = requestParameters;
        m18535c(requestParameters.getExt());
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17923a() {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener == null) {
            this.f21279n = false;
            return;
        }
        this.f21279n = true;
        if (!this.f21625u) {
            iAdInterListener.setAdContainer(this.f21629y);
        }
        this.f21278m.loadAd(mo18216j(), mo18218k());
    }

    /* JADX INFO: renamed from: e */
    public static void m18520e(int i) {
        f21604J = i;
    }

    /* JADX INFO: renamed from: e */
    public void m18537e() {
        IAdInterListener iAdInterListener;
        if (this.f21625u || (iAdInterListener = this.f21278m) == null) {
            return;
        }
        iAdInterListener.setAdContainer(this.f21629y);
        this.f21278m.showAd();
    }

    /* JADX INFO: renamed from: a */
    public void m18523a(@NonNull Intent intent, @Nullable SplashAd.OnFinishListener onFinishListener) {
        try {
            if (!this.f21626v && intent != null && this.f21278m != null && !this.f21628x && (this.f21274i instanceof Activity)) {
                this.f21616L = onFinishListener;
                JSONObject jSONObject = new JSONObject();
                HashMap map = new HashMap();
                try {
                    jSONObject.putOpt(C4576a.a.f11990b, "splash_focus_start_activity");
                    map.put("splash_focus_user_intent", intent);
                } catch (JSONException e) {
                    C5743bv.m18291a().m18296a(e);
                }
                this.f21278m.removeAllListeners();
                this.f21278m.addEventListener(C5823z.f21838Z, this.f21277l);
                this.f21278m.addEventListener(C5823z.f21825M, this.f21277l);
                this.f21278m.addEventListener(C5823z.f21820H, this.f21277l);
                this.f21278m.addEventListener(C5823z.f21835W, this.f21277l);
                this.f21278m.addEventListener(C5823z.f21836X, this.f21277l);
                m18192a(jSONObject, map);
                this.f21615K = null;
                f21605P = this;
                C5726be.m18169a().m18173a(new C5793dl(this), 3L, TimeUnit.SECONDS);
                return;
            }
            m18519b(intent, onFinishListener);
        } catch (Throwable th) {
            th.printStackTrace();
            m18519b(intent, onFinishListener);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m18519b(Intent intent, SplashAd.OnFinishListener onFinishListener) {
        Context context = this.f21274i;
        if (context == null || intent == null) {
            return;
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        this.f21274i.startActivity(intent);
        if (onFinishListener != null) {
            onFinishListener.onFinishActivity();
            return;
        }
        Context context2 = this.f21274i;
        if (context2 instanceof Activity) {
            ((Activity) context2).finish();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18518a(Activity activity, JSONObject jSONObject, SplashAd.SplashFocusAdListener splashFocusAdListener) {
        C5792dk c5792dk = f21605P;
        if (c5792dk != null) {
            c5792dk.m18529a(splashFocusAdListener);
            HashMap map = new HashMap();
            JSONObject jSONObject2 = new JSONObject();
            try {
                try {
                    try {
                        jSONObject2.putOpt(C4576a.a.f11990b, "splash_focus_register_transition");
                        jSONObject2.putOpt("splash_focus_params", jSONObject);
                        map.put("splash_focus_activity", activity);
                        f21605P.m18192a(jSONObject2, map);
                    } finally {
                    }
                } catch (JSONException e) {
                    C5743bv.m18291a().m18307c(e);
                }
                f21605P = null;
            } catch (Throwable th) {
                f21605P = null;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m18538f() {
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(C4576a.a.f11990b, "splash_focus_card_enable");
            m18192a(jSONObject, map);
            Object obj = map.get("splash_focus_card_enable");
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            return false;
        } catch (JSONException e) {
            C5743bv.m18291a().m18307c(e);
            return false;
        } catch (Throwable th) {
            C5743bv.m18291a().m18307c(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m18533b(Activity activity) {
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        try {
            this.f21278m.removeAllListeners();
            this.f21278m.addEventListener(C5823z.f21825M, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21820H, this.f21277l);
            this.f21278m.addEventListener(C5823z.f21835W, this.f21277l);
            this.f21615K = null;
            jSONObject.putOpt(C4576a.a.f11990b, "splash_focus_card");
            map.put("splash_focus_activity", activity);
            m18192a(jSONObject, map);
            Object obj = map.get("splash_focus_card_show");
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            return false;
        } catch (JSONException e) {
            C5743bv.m18291a().m18307c(e);
            return false;
        } catch (Throwable th) {
            C5743bv.m18291a().m18307c(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public C5688a m18539g() {
        return this.f21620Q;
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: h */
    public void mo18211h(IOAdEvent iOAdEvent) {
        this.f21626v = true;
        SplashAdListener splashAdListener = this.f21615K;
        if (splashAdListener != null && (splashAdListener instanceof SplashInteractionListener)) {
            ((SplashInteractionListener) splashAdListener).onAdClick();
        }
        SplashAd.SplashFocusAdListener splashFocusAdListener = this.f21617M;
        if (splashFocusAdListener != null) {
            splashFocusAdListener.onAdClick();
        }
        SplashAd.SplashCardAdListener splashCardAdListener = this.f21618N;
        if (splashCardAdListener != null) {
            splashCardAdListener.onCardClick();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17928a(IOAdEvent iOAdEvent) {
        List<C5688a> listM18152a;
        if (iOAdEvent != null && (listM18152a = C5720b.m18151a(iOAdEvent.getMessage()).m18152a()) != null && listM18152a.size() > 0) {
            this.f21620Q = listM18152a.get(0);
        }
        SplashAdListener splashAdListener = this.f21615K;
        if (splashAdListener != null) {
            splashAdListener.onADLoaded();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: q */
    public void mo18226q() {
        SplashAdListener splashAdListener = this.f21615K;
        if (splashAdListener != null && (splashAdListener instanceof SplashInteractionListener)) {
            ((SplashInteractionListener) splashAdListener).onAdPresent();
        }
        SplashAd.SplashFocusAdListener splashFocusAdListener = this.f21617M;
        if (splashFocusAdListener != null) {
            splashFocusAdListener.onAdIconShow();
        }
        SplashAd.SplashCardAdListener splashCardAdListener = this.f21618N;
        if (splashCardAdListener != null) {
            splashCardAdListener.onCardShow();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: e */
    public void mo18204e(IOAdEvent iOAdEvent) {
        SplashAdListener splashAdListener = this.f21615K;
        if (splashAdListener == null || !(splashAdListener instanceof SplashInteractionListener)) {
            return;
        }
        ((SplashInteractionListener) splashAdListener).onAdExposed();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: g */
    public void mo18208g(IOAdEvent iOAdEvent) {
        if (this.f21627w) {
            return;
        }
        this.f21627w = true;
        Map<String, Object> data = iOAdEvent.getData();
        if (this.f21617M != null && data != null && data.containsKey("splash_close_reason")) {
            this.f21617M.onAdClose();
            return;
        }
        SplashAd.SplashCardAdListener splashCardAdListener = this.f21618N;
        if (splashCardAdListener != null) {
            splashCardAdListener.onCardClose();
            return;
        }
        super.mo18208g(iOAdEvent);
        SplashAdListener splashAdListener = this.f21615K;
        if (splashAdListener == null || !(splashAdListener instanceof SplashInteractionListener)) {
            return;
        }
        ((SplashInteractionListener) splashAdListener).onAdDismissed();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17926a(int i, String str, String str2) {
        this.f21628x = true;
        SplashAdListener splashAdListener = this.f21615K;
        if (splashAdListener != null) {
            splashAdListener.onAdFailed(o0O0o.o000OO);
        }
        super.mo17926a(i, str, str2);
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17931a(String str, int i, String str2) {
        this.f21628x = true;
        if (this.f21615K != null) {
            m18531a(i + "==" + str);
            this.f21615K.onAdFailed(str);
        }
        super.mo17931a(str, i, str2);
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: d */
    public void mo17936d() {
        SplashAdListener splashAdListener = this.f21615K;
        if (splashAdListener != null && (splashAdListener instanceof SplashInteractionListener)) {
            ((SplashInteractionListener) splashAdListener).onLpClosed();
        }
        SplashAd.SplashFocusAdListener splashFocusAdListener = this.f21617M;
        if (splashFocusAdListener != null) {
            splashFocusAdListener.onLpClosed();
        }
        super.mo17936d();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: b */
    public void mo17932b() {
        SplashAdListener splashAdListener = this.f21615K;
        if (splashAdListener != null && (splashAdListener instanceof SplashInteractionListener)) {
            ((SplashInteractionListener) splashAdListener).onAdCacheSuccess();
        }
        super.mo17932b();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: c */
    public void mo17934c() {
        SplashAdListener splashAdListener = this.f21615K;
        if (splashAdListener != null && (splashAdListener instanceof SplashInteractionListener)) {
            ((SplashInteractionListener) splashAdListener).onAdCacheFailed();
        }
        super.mo17934c();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: g */
    public void mo18209g(String str) {
        SplashAdListener splashAdListener = this.f21615K;
        if (splashAdListener == null || !(splashAdListener instanceof SplashInteractionListener)) {
            return;
        }
        ((SplashInteractionListener) splashAdListener).onAdSkip();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: t */
    public void mo18229t() {
        SplashAd.OnFinishListener onFinishListener = this.f21616L;
        if (onFinishListener != null) {
            onFinishListener.onFinishActivity();
            this.f21616L = null;
        } else {
            Context context = this.f21274i;
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
        }
        this.f21274i = null;
        this.f21629y = null;
        super.mo18229t();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo18188a(String str, boolean z) {
        SplashAd.SplashAdDownloadDialogListener splashAdDownloadDialogListener = this.f21621R;
        if (splashAdDownloadDialogListener == null || !(splashAdDownloadDialogListener instanceof SplashAd.SplashAdDownloadDialogListener)) {
            return;
        }
        if (z) {
            splashAdDownloadDialogListener.onADPermissionShow();
        } else {
            splashAdDownloadDialogListener.onADPermissionClose();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: b */
    public void mo18200b(String str, boolean z) {
        SplashAd.SplashAdDownloadDialogListener splashAdDownloadDialogListener = this.f21621R;
        if (splashAdDownloadDialogListener == null || !(splashAdDownloadDialogListener instanceof SplashAd.SplashAdDownloadDialogListener)) {
            return;
        }
        if (z) {
            splashAdDownloadDialogListener.adDownloadWindowShow();
        } else {
            splashAdDownloadDialogListener.adDownloadWindowClose();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: u */
    public void mo18230u() {
        SplashAd.SplashAdDownloadDialogListener splashAdDownloadDialogListener = this.f21621R;
        if (splashAdDownloadDialogListener == null || !(splashAdDownloadDialogListener instanceof SplashAd.SplashAdDownloadDialogListener)) {
            return;
        }
        splashAdDownloadDialogListener.onADPrivacyLpClose();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: v */
    public void mo18231v() {
        SplashAd.SplashAdDownloadDialogListener splashAdDownloadDialogListener = this.f21621R;
        if (splashAdDownloadDialogListener == null || !(splashAdDownloadDialogListener instanceof SplashAd.SplashAdDownloadDialogListener)) {
            return;
        }
        splashAdDownloadDialogListener.onADFunctionLpClose();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: e */
    public void mo18205e(String str) {
        SplashAd.SplashAdDownloadDialogListener splashAdDownloadDialogListener = this.f21621R;
        if (splashAdDownloadDialogListener == null || !(splashAdDownloadDialogListener instanceof SplashAd.SplashAdDownloadDialogListener)) {
            return;
        }
        splashAdDownloadDialogListener.onADPrivacyLpShow();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: f */
    public void mo18207f(String str) {
        SplashAd.SplashAdDownloadDialogListener splashAdDownloadDialogListener = this.f21621R;
        if (splashAdDownloadDialogListener == null || !(splashAdDownloadDialogListener instanceof SplashAd.SplashAdDownloadDialogListener)) {
            return;
        }
        splashAdDownloadDialogListener.onADFunctionLpShow();
    }

    /* JADX INFO: renamed from: a */
    public void m18527a(SplashAd.SplashAdDownloadDialogListener splashAdDownloadDialogListener) {
        this.f21621R = splashAdDownloadDialogListener;
    }

    /* JADX INFO: renamed from: k */
    private String m18521k(String str) {
        if (this.f21619O == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Map<String, String> extras = this.f21619O.getExtras();
            if (extras != null) {
                return extras.get(str);
            }
            return null;
        } catch (Throwable th) {
            this.f21276k.m18310d(AbstractC5731bj.f21267b, th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18524a(MotionEvent motionEvent) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("e_d_t", motionEvent.getDownTime());
            jSONObject.put("e_e_t", motionEvent.getEventTime());
            jSONObject.put("e_a", motionEvent.getAction());
            jSONObject.put("e_x", motionEvent.getX());
            jSONObject.put("e_y", motionEvent.getY());
            jSONObject.put("e_m_s", motionEvent.getMetaState());
            jSONObject.put(C4576a.a.f11990b, "x_event");
            m18191a(jSONObject);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18532a(boolean z, LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        C5688a c5688a = this.f21620Q;
        if (c5688a != null) {
            m18189a(c5688a.m17827M(), z, linkedHashMap, biddingListener);
        } else {
            m18189a(this.f21275j, z, linkedHashMap, biddingListener);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: j */
    public JSONObject mo18216j() {
        String str = "1";
        this.f21284s = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(IAdInterListener.AdReqParam.PROD, IAdInterListener.AdProdType.PRODUCT_SPLASH);
            this.f21278m.createProdHandler(jSONObject2);
            m18222m();
            jSONObject.put(IAdInterListener.AdReqParam.PROD, IAdInterListener.AdProdType.PRODUCT_SPLASH);
            jSONObject.put(IAdInterListener.AdReqParam.APID, this.f21630z);
            jSONObject.put(IAdInterListener.AdReqParam.FET, "ANTI,HTML,MSSP,VIDEO,RSPLASHHTML");
            jSONObject.put("n", "1");
            jSONObject.put("at", "26");
            jSONObject.put(IAdInterListener.AdReqParam.MIME_TYPE, "video/mp4,image/jpg,image/gif,image/png");
            jSONObject.put("w", "" + this.f21606A);
            jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, "" + this.f21607B);
            jSONObject.put("msa", SecExceptionCode.SEC_ERROR_STA_UNKNOWN_ERROR);
            if (!TextUtils.isEmpty(this.f21282q)) {
                jSONObject.put("appid", this.f21282q);
            }
            String strM18521k = m18521k(SplashAd.KEY_USE_ADAPTIVE_AD);
            if (!TextUtils.isEmpty(strM18521k)) {
                if (!Boolean.parseBoolean(strM18521k)) {
                    str = "0";
                }
                jSONObject.put("adtv", str);
            }
            jSONObject = C5802m.m18592a(jSONObject, m18196b(this.f21622S));
            m18201b(jSONObject);
            return jSONObject;
        } catch (Exception e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: k */
    public JSONObject mo18218k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timeout", this.f21609D);
            jSONObject.put("splashTipStyle", this.f21608C);
            jSONObject.put("bitmapDisplayMode", f21604J);
            jSONObject.put("countDownNew", "true");
            jSONObject.put("Display_Down_Info", "" + this.f21610E);
            jSONObject.put("popDialogIfDl", "" + this.f21611F);
            jSONObject.put("limitRegionClick", "" + this.f21612G);
            jSONObject.put("displayClickButton", "" + this.f21613H);
            jSONObject.put("needCache", true);
            jSONObject.put("onlyLoadAd", this.f21625u);
            jSONObject.put("cacheVideoOnlyWifi", true);
            jSONObject.put("shakeLogoSize", this.f21614I);
            jSONObject.put("twistLogoHeightDp", this.f21623a);
            jSONObject.put("twistBgColor", this.f21624t);
            RequestParameters requestParameters = this.f21619O;
            if (requestParameters != null) {
                mo18190a(requestParameters.getExtras());
            }
            return C5802m.m18592a(jSONObject, m18196b(this.f21280o));
        } catch (Exception e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18531a(String str) {
        try {
            HashMap map = new HashMap();
            map.put("msg", str);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("msg", "sendSplashFailedLog");
            } catch (JSONException e) {
                C5743bv.m18291a().m18296a(e);
            }
            m18192a(jSONObject, map);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m18535c(Map<String, String> map) {
        try {
            this.f21622S = C5802m.m18587a(map);
        } catch (Throwable unused) {
            this.f21622S = new HashMap<>();
        }
    }

    /* JADX INFO: renamed from: j */
    public Object m18540j(String str) {
        if (this.f21620Q == null) {
            return null;
        }
        if ("request_id".equals(str)) {
            return this.f21620Q.m17840Z();
        }
        return this.f21620Q.m17842a(str);
    }
}
