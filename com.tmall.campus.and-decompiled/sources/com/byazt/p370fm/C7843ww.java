package com.byazt.p370fm;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.byazt.ckr.C7388vf;
import com.byazt.egh.InterfaceC7631vf;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p278bf.C7178y;
import com.byazt.p281bi.C7240dt;
import com.byazt.p281bi.C7241i;
import com.byazt.p281bi.C7242t;
import com.byazt.p334dt.C7555a;
import com.byazt.p399gv.C8075y;
import com.byazt.p404hb.C8102a;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8232w;
import com.byazt.p468js.C8574w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p542nh.C9141vf;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p592pr.C9518y;
import com.byazt.p607qj.C9606vf;
import com.byazt.p615qt.AbstractC9667vf;
import com.byazt.p615qt.C9665i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p702um.ThemeStatusBroadcastReceiver;
import com.byazt.p762xc.C10653ju;
import com.byazt.p762xc.InterfaceC10650g;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11113c;
import com.byazt.p817zn.C11119fj;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11144vf;
import com.byazt.p817zn.C11147xj;
import com.byazt.xyy.C10863a;
import com.byazt.xyy.C10865t;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.dinamicx.template.p1454db.DXFileDataBaseEntry;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fm.ww */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 30})
public class C7843ww extends AbstractC9667vf implements InterfaceC7827h, InterfaceC7832lg {

    /* JADX INFO: renamed from: c */
    public InterfaceC10650g f33619c;

    /* JADX INFO: renamed from: cp */
    public long f33620cp;

    /* JADX INFO: renamed from: cz */
    public C11144vf f33621cz;

    /* JADX INFO: renamed from: fo */
    public InterfaceC7631vf f33622fo;

    /* JADX INFO: renamed from: g */
    public C7088k f33623g;

    /* JADX INFO: renamed from: h */
    public int f33624h;

    /* JADX INFO: renamed from: jq */
    public C9518y f33625jq;

    /* JADX INFO: renamed from: ju */
    public C9397gn f33626ju;

    /* JADX INFO: renamed from: l */
    public C8574w f33627l;

    /* JADX INFO: renamed from: lg */
    public boolean f33628lg;

    /* JADX INFO: renamed from: mj */
    public Context f33629mj;

    /* JADX INFO: renamed from: ot */
    public InterfaceC7837qa f33630ot;

    /* JADX INFO: renamed from: qa */
    public boolean f33631qa;

    /* JADX INFO: renamed from: tn */
    public C7833mj f33632tn;

    /* JADX INFO: renamed from: w */
    public final Map<String, InterfaceC8941t> f33633w;

    /* JADX INFO: renamed from: y */
    public String f33634y;

    /* JADX INFO: renamed from: z */
    public String f33635z;

    public C7843ww(Context context, C10653ju c10653ju, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, InterfaceC7631vf interfaceC7631vf, C7088k c7088k, InterfaceC10650g interfaceC10650g, InterfaceC7837qa interfaceC7837qa) {
        super(context, c10653ju, themeStatusBroadcastReceiver);
        this.f33633w = Collections.synchronizedMap(new HashMap());
        this.f33624h = 8;
        this.f33628lg = true;
        this.f33631qa = true;
        this.f33620cp = -1L;
        this.f33629mj = context;
        this.f33634y = c10653ju.m52016w();
        this.f33623g = c7088k;
        this.f33622fo = interfaceC7631vf;
        this.f43353vf = c10653ju.m52000i();
        String strM34628vf = m34628vf(c7088k);
        this.f33635z = strM34628vf;
        this.f33619c = interfaceC10650g;
        this.f33630ot = interfaceC7837qa;
        m46209vf(C11119fj.m54342t(C11119fj.m54341a(strM34628vf)));
        themeStatusBroadcastReceiver.m49934vf(this);
        m34642l();
        m34641ju();
        m34639h();
    }

    /* JADX INFO: renamed from: vf */
    public static String m34628vf(C7088k c7088k) {
        return C8102a.m36381a(C7084if.m28069y(c7088k) ? "v3" : null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m34633vf(Map<String, Object> map, C7088k c7088k, NativeExpressView nativeExpressView) {
        try {
            map.put("dynamic_show_type", Integer.valueOf(nativeExpressView.getDynamicShowType()));
            byte showDLFactorsEventParams = nativeExpressView.getShowDLFactorsEventParams();
            if (showDLFactorsEventParams != -1) {
                map.put(DXFileDataBaseEntry.Columns.BIZ_TYPE, Byte.valueOf(showDLFactorsEventParams));
            }
            int renderEngineCacheType = nativeExpressView.getRenderEngineCacheType();
            if (C7084if.m28068w(c7088k) != null && !TextUtils.isEmpty(C7084if.m28068w(c7088k).m28032z())) {
                map.put("engine_version", C7084if.m28068w(c7088k).m28032z());
            }
            map.put("engine_type", Integer.valueOf(renderEngineCacheType));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX INFO: renamed from: l */
    public void m34642l() {
        if (this.f43352t == null) {
            return;
        }
        m34622qa();
        C9397gn c9397gn = new C9397gn(this.f33629mj);
        this.f33626ju = c9397gn;
        c9397gn.m44518a(this.f43352t).m44580vf(this.f33623g).m44519a(this.f33623g.mo28171dt()).m44528dt(this.f33623g.mo28488w_()).m44595vf(this.f33634y).m44570t(C11136po.m54487dt(this.f33634y)).m44545i(C11136po.m54545tn(this.f33623g)).m44594vf(this).m44529dt(this.f43353vf).m44587vf(this.f33630ot).m44592vf(this.f43352t).m44586vf(this.f33622fo);
    }

    /* JADX INFO: renamed from: qa */
    private void m34622qa() {
        if (this.f33623g == null || this.f43352t == null) {
            return;
        }
        if (TextUtils.equals(this.f33634y, "rewarded_video") || TextUtils.equals(this.f33634y, "fullscreen_interstitial_ad")) {
            String strMo28330ot = this.f33623g.mo28330ot();
            if (TextUtils.isEmpty(strMo28330ot)) {
                return;
            }
            C9141vf.m42910vf(strMo28330ot, this.f43352t.getInnerIWebView());
        }
    }

    /* JADX INFO: renamed from: ju */
    public void m34641ju() {
        SSWebView sSWebView = this.f43352t;
        if (sSWebView == null) {
            return;
        }
        sSWebView.setMaterialMeta(C11147xj.m54690vf(this.f33623g));
        try {
            this.f43352t.setBackgroundColor(0);
            this.f43352t.setBackgroundResource(R.color.transparent);
        } catch (Exception unused) {
        }
        m34632vf(this.f43352t);
        if (mo34646vf() != null) {
            this.f33627l = new C8574w(this.f33623g, mo34646vf()).m39636a(false);
        }
        this.f33627l.m39651vf(this.f33622fo);
        this.f43352t.setWebChromeClient(new C10865t(this.f33626ju, this.f33627l));
        this.f43352t.setDownloadListener(new DownloadListener() { // from class: com.byazt.fm.ww.1
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                if (C7843ww.this.f33633w.containsKey(str)) {
                    InterfaceC8941t interfaceC8941t = (InterfaceC8941t) C7843ww.this.f33633w.get(str);
                    if (interfaceC8941t != null) {
                        interfaceC8941t.mo41821vf(C11136po.m54482cp(C7843ww.this.f33623g), false);
                        return;
                    }
                    return;
                }
                InterfaceC8941t interfaceC8941tM29415vf = C7178y.m29415vf(C7843ww.this.f33629mj, str, C7843ww.this.f33623g, C7843ww.this.f33634y);
                C7843ww.this.f33633w.put(str, interfaceC8941tM29415vf);
                interfaceC8941tM29415vf.mo41821vf(C11136po.m54482cp(C7843ww.this.f33623g), false);
            }
        });
        if ("rewarded_video".equals(this.f33634y) || "fullscreen_interstitial_ad".equals(this.f33634y)) {
            C11112ab.m54284vf((InterfaceC9139dt) this.f43352t);
        }
        C9665i.m46183vf().m46196vf(this.f43352t, this.f33626ju);
    }

    /* JADX INFO: renamed from: vf */
    private void m34632vf(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        try {
            C10863a.m53018vf(this.f33629mj).m53022vf(false).m53024vf(sSWebView);
            sSWebView.setVerticalScrollBarEnabled(false);
            sSWebView.setHorizontalScrollBarEnabled(false);
            if (C9390c.m44357a().m52275gk()) {
                sSWebView.clearCache(true);
            }
            sSWebView.clearHistory();
            C11113c.m54300vf(sSWebView, C9414td.f41929dt, C7088k.m28105i(this.f33623g));
            sSWebView.setMixedContentMode(0);
            sSWebView.setJavaScriptEnabled(true);
            sSWebView.setJavaScriptCanOpenWindowsAutomatically(true);
            sSWebView.setDomStorageEnabled(true);
            sSWebView.setDatabaseEnabled(true);
            sSWebView.setAppCacheEnabled(true);
            sSWebView.setAllowFileAccess(false);
            sSWebView.setSupportZoom(true);
            sSWebView.setBuiltInZoomControls(true);
            sSWebView.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            sSWebView.setUseWideViewPort(true);
        } catch (Exception e) {
            C8826qa.m41125dt("WebViewRender", e.toString());
        }
    }

    /* JADX INFO: renamed from: h */
    public void m34639h() {
        if (this.f43352t == null || this.f33625jq != null) {
            return;
        }
        C7242t c7242t = new C7242t();
        C7240dt c7240dt = new C7240dt();
        C7241i c7241i = new C7241i(this.f33626ju);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(InnoMain.INNO_KEY_CID, this.f33623g.mo28171dt());
            jSONObject.put("log_extra", this.f33623g.mo28488w_());
        } catch (Throwable unused) {
        }
        HashSet hashSet = new HashSet();
        hashSet.add("subscribe_app_ad");
        hashSet.add("adInfo");
        hashSet.add("webview_time_track");
        hashSet.add("download_app_ad");
        hashSet.add("sendReward");
        this.f33625jq = c7242t.m29915vf(C9390c.getContext(), this.f43352t, c7241i, c7240dt, hashSet, C7555a.AD_TAG_FEED.equals(this.f33634y) ? C9518y.vf.FEED : C9518y.vf.OTHER).m45573i(this.f33635z).m45560dt(C7388vf.m31155y()).m45601vf(C7388vf.m31152vf()).m45574i(jSONObject).m45602vf("sdkEdition", C7388vf.m31150t()).m45550a(C7388vf.m31154w()).m45591t(C7388vf.m31148i()).m45592t(false);
        C7833mj c7833mj = new C7833mj(this.f33629mj, this.f33626ju, this.f33623g, this.f33627l, m34615cz(), this.f33625jq, m46211z());
        this.f33632tn = c7833mj;
        this.f43352t.setWebViewClient(c7833mj);
        InterfaceC10650g interfaceC10650g = this.f33619c;
        if (interfaceC10650g instanceof C7825fo) {
            ((C7825fo) interfaceC10650g).m34520vf(this.f33625jq);
        }
        Set<String> setM45566fo = this.f33625jq.m45566fo();
        if (this.f33626ju == null || setM45566fo == null || setM45566fo.size() <= 0) {
            return;
        }
        final WeakReference weakReference = new WeakReference(this.f33625jq);
        Iterator<String> it = setM45566fo.iterator();
        while (it.hasNext()) {
            this.f33626ju.m44619w().m37276vf(it.next(), (AbstractC8219i<?, ?>) new AbstractC8219i<JSONObject, JSONObject>() { // from class: com.byazt.fm.ww.2
                @Override // com.byazt.p429ia.AbstractC8219i
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public JSONObject mo34650vf(JSONObject jSONObject2, C8232w c8232w) throws Exception {
                    try {
                        C9518y c9518y = (C9518y) weakReference.get();
                        if (c9518y == null) {
                            return null;
                        }
                        return c9518y.m45563dt(mo37260vf(), jSONObject2);
                    } catch (Throwable unused2) {
                        return null;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: lg */
    public C7833mj m34643lg() {
        return this.f33632tn;
    }

    @Override // com.byazt.p615qt.AbstractC9667vf
    /* JADX INFO: renamed from: vf */
    public SSWebView mo34646vf() {
        return this.f43352t;
    }

    /* JADX INFO: renamed from: cz */
    private boolean m34615cz() {
        return !TextUtils.isEmpty(this.f33634y) && this.f33634y.equals("splash_ad");
    }

    @Override // com.byazt.p615qt.AbstractC9667vf
    /* JADX INFO: renamed from: dt */
    public void mo34636dt() {
        if (this.f43347i.get()) {
            return;
        }
        C8574w c8574w = this.f33627l;
        if (c8574w != null) {
            c8574w.m39656w();
        }
        SSWebView sSWebView = this.f43352t;
        if (sSWebView != null) {
            sSWebView.m41254O_();
            this.f43352t.setOnShakeListener(null);
        }
        C9397gn c9397gn = this.f33626ju;
        if (c9397gn != null) {
            c9397gn.m44546i();
        }
        super.mo34636dt();
        this.f33633w.clear();
        this.f33626ju = null;
        C9518y c9518y = this.f33625jq;
        if (c9518y == null) {
            return;
        }
        c9518y.m45590s();
    }

    @Override // com.byazt.p615qt.AbstractC9667vf, com.byazt.p762xc.InterfaceC10648dt
    /* JADX INFO: renamed from: t */
    public int mo34644t() {
        return C7084if.m28049a(this.f33623g);
    }

    @Override // com.byazt.p615qt.AbstractC9667vf
    /* JADX INFO: renamed from: i */
    public void mo34640i() {
        if (mo34646vf() == null) {
            return;
        }
        try {
            mo34646vf().resumeTimers();
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.p615qt.AbstractC9667vf
    /* JADX INFO: renamed from: vf */
    public void mo34648vf(boolean z, int i) {
        super.mo34648vf(z, i);
        InterfaceC7631vf interfaceC7631vf = this.f33622fo;
        if (interfaceC7631vf != null) {
            interfaceC7631vf.mo33056vf(z, i);
            this.f33622fo.mo33050a(false);
        }
    }

    @Override // com.byazt.p615qt.AbstractC9667vf, com.byazt.p370fm.InterfaceC7827h
    /* JADX INFO: renamed from: y */
    public void mo34526y() {
        super.mo34526y();
        if (this.f33626ju == null) {
            return;
        }
        m34620jq();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.f33626ju.mo41240a("expressShow", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: jq */
    private void m34620jq() {
        if (this.f33626ju == null || ((ViewGroup) this.f43352t.getParent()) == null) {
            return;
        }
        C9397gn c9397gn = this.f33626ju;
        c9397gn.m44610vf(new C7839td(this.f43352t, c9397gn, this.f33623g));
    }

    @Override // com.byazt.p615qt.AbstractC9667vf
    /* JADX INFO: renamed from: g */
    public void mo34638g() {
        C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
        this.f33621cz = c11144vfM44932t;
        c11144vfM44932t.m54667vf(this);
    }

    @Override // com.byazt.p615qt.AbstractC9667vf
    /* JADX INFO: renamed from: fo */
    public void mo34637fo() {
        super.mo34637fo();
        C11144vf c11144vf = this.f33621cz;
        if (c11144vf != null) {
            c11144vf.m54661a(this);
        }
    }

    @Override // com.byazt.p615qt.AbstractC9667vf
    /* JADX INFO: renamed from: w */
    public void mo34649w() {
        C9397gn c9397gn = this.f33626ju;
        if (c9397gn == null) {
            return;
        }
        c9397gn.mo41240a("expressWebviewRecycle", (JSONObject) null);
    }

    @Override // com.byazt.p615qt.AbstractC9667vf, com.byazt.p370fm.InterfaceC7827h
    /* JADX INFO: renamed from: a */
    public void mo34524a(final int i) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.fm.ww.3
            @Override // java.lang.Runnable
            public void run() {
                C7843ww.this.m34625t(i);
                C7843ww.this.m34617dt(i);
                if (i == C7843ww.this.f33624h) {
                    return;
                }
                C7843ww.this.f33624h = i;
                C7843ww.this.m34618dt(i == 0);
                C7843ww.this.m34627tn();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m34635a(final boolean z) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.fm.ww.4
            @Override // java.lang.Runnable
            public void run() {
                C7843ww.this.f33628lg = z;
                C7843ww.this.m34627tn();
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m34645t(final boolean z) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.fm.ww.5
            @Override // java.lang.Runnable
            public void run() {
                boolean z2 = C7843ww.this.f33631qa;
                boolean z3 = z;
                if (z2 != (!z3)) {
                    C7843ww.this.f33631qa = !z3;
                    C7843ww.this.m34627tn();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m34625t(int i) {
        C9518y c9518y = this.f33625jq;
        if (c9518y == null) {
            return;
        }
        if (i == 0) {
            c9518y.m45551a(true);
            this.f33625jq.m45603vf(false);
        } else {
            c9518y.m45551a(false);
            this.f33625jq.m45603vf(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m34618dt(boolean z) {
        if (this.f33626ju == null || this.f43352t == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adVisible", z);
            this.f33626ju.mo41240a("expressAdShow", jSONObject);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7832lg
    /* JADX INFO: renamed from: J_ */
    public C9397gn mo34554J_() {
        return this.f33626ju;
    }

    @Override // com.byazt.p702um.InterfaceC10234vf
    /* JADX INFO: renamed from: b_ */
    public void mo34347b_(int i) {
        if (this.f33626ju == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        this.f33626ju.mo41240a("themeChange", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m34617dt(int i) {
        try {
            if (C9414td.m44760vf() && i == 0) {
                long jM52413we = C9390c.m44357a().m52413we();
                if (this.f33620cp != -1 && System.currentTimeMillis() - this.f33620cp > jM52413we) {
                    SSWebView sSWebViewMo34646vf = mo34646vf();
                    WebView webView = sSWebViewMo34646vf.getWebView();
                    sSWebViewMo34646vf.removeView(webView);
                    sSWebViewMo34646vf.addView(webView);
                }
                this.f33620cp = -1L;
                return;
            }
            this.f33620cp = System.currentTimeMillis();
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.p615qt.AbstractC9667vf
    /* JADX INFO: renamed from: vf */
    public void mo34647vf(float f, float f2) {
        float f3 = this.f33629mj.getResources().getDisplayMetrics().density;
        float f4 = Resources.getSystem().getDisplayMetrics().density;
        super.mo34647vf(C11112ab.m54225a(f3, C11112ab.m54262vf(f4, f)), C11112ab.m54225a(f3, C11112ab.m54262vf(f4, f2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tn */
    public void m34627tn() {
        C9606vf.m46044vf(this.f33626ju, this.f33624h == 0, this.f33628lg, this.f33631qa);
    }
}
