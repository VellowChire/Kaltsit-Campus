package com.byazt.p491kv;

import android.R;
import android.content.Context;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.ckr.C7388vf;
import com.byazt.lgj.C8791a;
import com.byazt.lgj.C8792vf;
import com.byazt.lrx.SSWebView;
import com.byazt.p256af.C6970w;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7108qa;
import com.byazt.p271az.C7114td;
import com.byazt.p281bi.C7240dt;
import com.byazt.p281bi.C7241i;
import com.byazt.p281bi.C7242t;
import com.byazt.p370fm.C7839td;
import com.byazt.p370fm.InterfaceC7845z;
import com.byazt.p395gq.InterfaceC8047t;
import com.byazt.p399gv.C8075y;
import com.byazt.p404hb.C8107vf;
import com.byazt.p426hy.C8190vf;
import com.byazt.p426hy.InterfaceC8188a;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8232w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p542nh.InterfaceC9140t;
import com.byazt.p572os.C9365a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9414td;
import com.byazt.p592pr.C9518y;
import com.byazt.p607qj.C9606vf;
import com.byazt.p615qt.C9665i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p762xc.C10651h;
import com.byazt.p762xc.InterfaceC10662z;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11113c;
import com.byazt.p817zn.C11136po;
import com.byazt.p823zt.C11194fo;
import com.byazt.rfk.C9743mj;
import com.byazt.xyy.C10863a;
import com.byazt.xyy.C10864dt;
import com.byazt.xyy.C10865t;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 306, SecExceptionCode.SEC_ERROR_UMID_TIME_OUT})
public class PlayableFeedWebView extends SSWebView implements InterfaceC9140t.vf, InterfaceC8719g, InterfaceC8188a {

    /* JADX INFO: renamed from: c */
    public C7108qa f38608c;

    /* JADX INFO: renamed from: cz */
    public C9518y f38609cz;

    /* JADX INFO: renamed from: fo */
    public final ViewGroup f38610fo;

    /* JADX INFO: renamed from: g */
    public C7108qa f38611g;

    /* JADX INFO: renamed from: h */
    public int f38612h;

    /* JADX INFO: renamed from: i */
    public final Context f38613i;

    /* JADX INFO: renamed from: jq */
    public InterfaceC10662z f38614jq;

    /* JADX INFO: renamed from: ju */
    public boolean f38615ju;

    /* JADX INFO: renamed from: l */
    public AbstractC8724vf f38616l;

    /* JADX INFO: renamed from: lg */
    public final Runnable f38617lg;

    /* JADX INFO: renamed from: mj */
    public final C7088k f38618mj;

    /* JADX INFO: renamed from: ot */
    public double f38619ot;

    /* JADX INFO: renamed from: qa */
    public final Runnable f38620qa;

    /* JADX INFO: renamed from: tn */
    public C7108qa f38621tn;

    /* JADX INFO: renamed from: w */
    public C9397gn f38622w;

    /* JADX INFO: renamed from: y */
    public C8190vf f38623y;

    /* JADX INFO: renamed from: z */
    public boolean f38624z;

    public C9397gn getJsObject() {
        return this.f38622w;
    }

    /* JADX INFO: renamed from: w */
    public void m40378w() {
        this.f38615ju = true;
        C9397gn c9397gn = this.f38622w;
        if (c9397gn != null) {
            c9397gn.m44625xj();
        }
    }

    public PlayableFeedWebView(C8190vf c8190vf, ViewGroup viewGroup) {
        super(c8190vf.getContext());
        this.f38624z = false;
        this.f38615ju = false;
        this.f38612h = 8;
        this.f38617lg = new Runnable() { // from class: com.byazt.kv.PlayableFeedWebView.1
            @Override // java.lang.Runnable
            public void run() {
                PlayableFeedWebView.this.m40370a(0);
            }
        };
        this.f38620qa = new Runnable() { // from class: com.byazt.kv.PlayableFeedWebView.2
            @Override // java.lang.Runnable
            public void run() {
                PlayableFeedWebView.this.m40370a(8);
            }
        };
        this.f38614jq = new InterfaceC10662z() { // from class: com.byazt.kv.PlayableFeedWebView.3
            @Override // com.byazt.p762xc.InterfaceC10662z
            /* JADX INFO: renamed from: a */
            public void mo40380a(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
            }

            @Override // com.byazt.p762xc.InterfaceC10662z
            /* JADX INFO: renamed from: vf */
            public void mo40382vf(C10651h c10651h) {
            }

            @Override // com.byazt.p762xc.InterfaceC10662z
            /* JADX INFO: renamed from: vf */
            public void mo40381vf(View view, int i, InterfaceC8047t interfaceC8047t, int i2) {
                C6970w.m26643dt(C9743mj.m46975vf(PlayableFeedWebView.this.f38618mj));
                PlayableFeedWebView.this.f38616l.mo34594vf(view, i, interfaceC8047t, i2);
            }
        };
        this.f38623y = c8190vf;
        this.f38613i = c8190vf.getContext();
        this.f38618mj = c8190vf.m37179vf();
        this.f38610fo = viewGroup;
        setVisibility(4);
        setTag("easy_pfwv");
        setTouchEventListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void update() {
        mo40375vf(Integer.MIN_VALUE, Integer.MIN_VALUE, this.f38610fo.getWidth(), this.f38610fo.getHeight());
        m40361fo();
        m40362g();
        m40366z();
        loadUrl(C7114td.m28838mj(this.f38618mj).m28844vf(this.f38610fo.getWidth() <= this.f38610fo.getHeight()));
        setExpressVideoListener(this.f38616l);
    }

    /* JADX INFO: renamed from: g */
    private void m40362g() {
        C7242t c7242t = new C7242t();
        C7241i c7241i = new C7241i(this.f38622w);
        C7240dt c7240dt = new C7240dt();
        HashSet hashSet = new HashSet();
        hashSet.add("subscribe_app_ad");
        hashSet.add("adInfo");
        hashSet.add("webview_time_track");
        hashSet.add("download_app_ad");
        C9518y c9518yM45592t = c7242t.m29915vf(C9390c.getContext(), this, c7241i, c7240dt, hashSet, C9518y.vf.OTHER).m45573i(getUrl()).m45560dt(C7388vf.m31155y()).m45601vf(C7388vf.m31152vf()).m45602vf("sdkEdition", C7388vf.m31150t()).m45550a(C7388vf.m31154w()).m45591t(C7388vf.m31148i()).m45592t(false);
        this.f38609cz = c9518yM45592t;
        Set<String> setM45566fo = c9518yM45592t.m45566fo();
        if (this.f38622w == null || setM45566fo == null || setM45566fo.size() <= 0) {
            return;
        }
        final WeakReference weakReference = new WeakReference(this.f38609cz);
        Iterator<String> it = setM45566fo.iterator();
        while (it.hasNext()) {
            this.f38622w.m44619w().m37276vf(it.next(), (AbstractC8219i<?, ?>) new AbstractC8219i<JSONObject, JSONObject>() { // from class: com.byazt.kv.PlayableFeedWebView.4
                @Override // com.byazt.p429ia.AbstractC8219i
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
                    try {
                        C9518y c9518y = (C9518y) weakReference.get();
                        if (c9518y == null) {
                            return null;
                        }
                        return c9518y.m45563dt(mo37260vf(), jSONObject);
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            });
        }
    }

    @Override // com.byazt.lrx.SSWebView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.byazt.lrx.SSWebView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.byazt.p491kv.InterfaceC8719g
    /* JADX INFO: renamed from: dt */
    public void mo40371dt() {
        C6970w.m26643dt(C9743mj.m46975vf(this.f38618mj));
        AbstractC8724vf abstractC8724vf = this.f38616l;
        if (abstractC8724vf != null) {
            abstractC8724vf.mo34593vf((View) this);
        }
    }

    @Override // com.byazt.p491kv.InterfaceC8719g
    /* JADX INFO: renamed from: t */
    public void mo40373t() {
        if (this.f38623y != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_code", 1);
            } catch (JSONException e) {
                C8826qa.m41121a("xeasy", e.getMessage());
            }
            this.f38623y.m37184vf(false, jSONObject);
        }
    }

    @Override // com.byazt.p491kv.InterfaceC8719g
    public void setEasyPlayInteractionAreaInfo(C7108qa c7108qa) {
        this.f38608c = c7108qa;
    }

    @Override // com.byazt.p426hy.InterfaceC8188a
    public JSONObject getMaxRectJson() {
        return C7108qa.m28748vf(this.f38621tn);
    }

    @Override // com.byazt.p426hy.InterfaceC8188a
    public JSONObject getActualRectJson() {
        return C7108qa.m28748vf(this.f38608c);
    }

    @Override // com.byazt.p426hy.InterfaceC8188a
    public double getExceedAreaRate() {
        return this.f38619ot;
    }

    @Override // com.byazt.p491kv.InterfaceC8719g
    /* JADX INFO: renamed from: vf */
    public void mo40376vf(C7108qa c7108qa, double d) {
        this.f38621tn = c7108qa;
        this.f38619ot = d;
        this.f38611g = c7108qa;
    }

    @Override // com.byazt.p491kv.InterfaceC8719g
    /* JADX INFO: renamed from: a */
    public void mo40369a() {
        C6970w.m26644dt(C9743mj.m46975vf(this.f38618mj), 1);
        C8190vf c8190vf = this.f38623y;
        if (c8190vf != null) {
            c8190vf.m37178t();
        }
    }

    @Override // com.byazt.p491kv.InterfaceC8719g
    public JSONObject getEstimatedInteractionAreaInfo() {
        C8190vf c8190vf = this.f38623y;
        if (c8190vf != null) {
            return c8190vf.m37177a();
        }
        return null;
    }

    @Override // com.byazt.p491kv.InterfaceC8719g
    public JSONObject getContainerInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            int left = this.f38610fo.getLeft();
            int top2 = this.f38610fo.getTop();
            jSONArray.put(0, C11112ab.m54235dt(getContext(), left));
            jSONArray.put(1, C11112ab.m54235dt(getContext(), top2));
            jSONObject.put("point", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            int measuredWidth = this.f38610fo.getMeasuredWidth();
            int measuredHeight = this.f38610fo.getMeasuredHeight();
            jSONArray2.put(0, C11112ab.m54235dt(getContext(), measuredWidth));
            jSONArray2.put(1, C11112ab.m54235dt(getContext(), measuredHeight));
            jSONObject.put("size", jSONArray2);
            return jSONObject;
        } catch (Exception e) {
            C8826qa.m41125dt("xeasy", e.getMessage());
            return null;
        }
    }

    @Override // com.byazt.p491kv.InterfaceC8719g
    public JSONObject getCreativeVideoViewInfo() {
        return new JSONObject();
    }

    @Override // com.byazt.p491kv.InterfaceC8719g
    /* JADX INFO: renamed from: K_ */
    public boolean mo40367K_() {
        return this.f38615ju;
    }

    /* JADX INFO: renamed from: mj */
    public void m40372mj() {
        if (this.f38624z) {
            return;
        }
        this.f38624z = true;
        postDelayed(new Runnable() { // from class: com.byazt.kv.PlayableFeedWebView.5
            @Override // java.lang.Runnable
            public void run() {
                PlayableFeedWebView.this.update();
            }
        }, 100L);
    }

    /* JADX INFO: renamed from: y */
    public void m40379y() {
        m40377vf(false);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        m40377vf(i == 0);
    }

    @Override // com.byazt.lrx.SSWebView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        m40377vf(z);
    }

    @Override // com.byazt.p491kv.InterfaceC8719g
    /* JADX INFO: renamed from: vf */
    public void mo40375vf(final int i, final int i2, final int i3, final int i4) {
        C8075y.m36205vf((Runnable) new AbstractRunnableC10183mj("changeFrame") { // from class: com.byazt.kv.PlayableFeedWebView.6
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i4);
                int i5 = i;
                if (i5 == Integer.MIN_VALUE && i2 == Integer.MIN_VALUE) {
                    layoutParams.gravity = 17;
                }
                if (i5 != Integer.MIN_VALUE) {
                    PlayableFeedWebView.this.setTranslationX(i5);
                }
                int i6 = i2;
                if (i6 != Integer.MIN_VALUE) {
                    PlayableFeedWebView.this.setTranslationY(i6);
                }
                PlayableFeedWebView.this.setLayoutParams(layoutParams);
            }
        });
    }

    /* JADX INFO: renamed from: fo */
    private void m40361fo() {
        C9397gn c9397gn = new C9397gn(this.f38613i);
        this.f38622w = c9397gn;
        c9397gn.m44518a(this).m44580vf(this.f38618mj).m44519a(this.f38618mj.mo28171dt()).m44528dt(this.f38618mj.mo28488w_()).m44595vf(C11136po.m54473a(this.f38618mj)).m44545i(C11136po.m54545tn(this.f38618mj)).m44590vf((InterfaceC8719g) this).m44529dt(C8791a.m40894vf(0.0f, 0.0f, false, this.f38618mj, true)).m44594vf(this.f38614jq).m44592vf((SSWebView) this);
    }

    /* JADX INFO: renamed from: z */
    private void m40366z() {
        setBackgroundColor(0);
        setBackgroundResource(R.color.transparent);
        m40365vf((SSWebView) this);
        if (this.f38618mj != null) {
            Context context = this.f38613i;
            C9397gn c9397gn = this.f38622w;
            C7088k c7088k = this.f38618mj;
            setWebViewClient(new C8715vf(context, c9397gn, c7088k, c7088k.mo28171dt()));
        }
        C9665i.m46183vf().m46196vf(this, this.f38622w);
        setWebChromeClient(new C10865t(this.f38622w));
    }

    @Override // com.byazt.p491kv.InterfaceC8719g
    /* JADX INFO: renamed from: L_ */
    public void mo40368L_() {
        if (this.f38622w == null || ((ViewGroup) getParent()) == null) {
            return;
        }
        setOnShakeListener(new C7839td(this, this.f38622w, this.f38618mj));
        if (this.f38623y != null) {
            this.f38623y.m37184vf(true, getMaxRectJson());
        }
        m40370a(getVisibility());
    }

    /* JADX INFO: renamed from: vf */
    private void m40365vf(SSWebView sSWebView) {
        if (sSWebView == null) {
            return;
        }
        try {
            C10863a.m53018vf(this.f38613i).m53022vf(false).m53024vf(sSWebView);
            sSWebView.setVerticalScrollBarEnabled(false);
            sSWebView.setHorizontalScrollBarEnabled(false);
            C11113c.m54300vf(sSWebView, C9414td.f41929dt, C7088k.m28105i(this.f38618mj));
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
            C8826qa.m41125dt("xeasy", e.toString());
        }
    }

    @Override // com.byazt.p827zz.BizWebView, com.byazt.p542nh.InterfaceC9139dt
    public void loadUrl(String str) {
        super.loadUrl(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m40377vf(boolean z) {
        C9397gn c9397gn = this.f38622w;
        if (c9397gn != null) {
            c9397gn.m44631z(z);
        }
    }

    public void setExpressVideoListener(InterfaceC7845z interfaceC7845z) {
        C9397gn c9397gn = this.f38622w;
        if (c9397gn != null) {
            c9397gn.m44588vf(interfaceC7845z);
        }
    }

    public void setEasyPlayableListener(AbstractC8724vf abstractC8724vf) {
        this.f38616l = abstractC8724vf;
    }

    @Override // com.byazt.p542nh.InterfaceC9140t.vf
    /* JADX INFO: renamed from: vf */
    public Pair<Boolean, Boolean> mo40374vf(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return null;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int iM54235dt = C11112ab.m54235dt(getContext(), x);
        int iM54235dt2 = C11112ab.m54235dt(getContext(), y);
        C7108qa c7108qa = this.f38611g;
        if (c7108qa == null || c7108qa.m28749vf(iM54235dt, iM54235dt2)) {
            return null;
        }
        C8190vf c8190vf = this.f38623y;
        if (c8190vf != null) {
            c8190vf.m37181vf(this.f38618mj, iM54235dt, iM54235dt2, 2);
        }
        return new Pair<>(Boolean.TRUE, Boolean.FALSE);
    }

    /* JADX INFO: renamed from: com.byazt.kv.PlayableFeedWebView$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 306, 1570})
    public static class C8715vf extends C10864dt {

        /* JADX INFO: renamed from: vf */
        public C7088k f38636vf;

        public C8715vf(Context context, C9397gn c9397gn, C7088k c7088k, String str) {
            super(context, c9397gn, str);
            this.f38636vf = c7088k;
        }

        @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(final WebView webView, String str) {
            try {
                C8107vf c8107vfM40903vf = C8792vf.m40903vf(webView, this.f38636vf, str, new C8792vf.vf() { // from class: com.byazt.kv.PlayableFeedWebView.vf.1
                    @Override // com.byazt.lgj.C8792vf.vf
                    /* JADX INFO: renamed from: vf */
                    public boolean mo34560vf() {
                        return false;
                    }

                    @Override // com.byazt.lgj.C8792vf.vf
                    /* JADX INFO: renamed from: vf */
                    public C8107vf mo34559vf(String str2, C11194fo.vf vfVar, String str3) {
                        C8107vf c8107vf = new C8107vf();
                        c8107vf.m36451vf(5);
                        c8107vf.m36452vf(C9365a.m44260a().m44268vf(webView, vfVar, str2));
                        return c8107vf;
                    }
                });
                if (c8107vfM40903vf != null && c8107vfM40903vf.m36450vf() != null) {
                    return c8107vfM40903vf.m36450vf();
                }
            } catch (Throwable unused) {
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
        @RequiresApi(api = 21)
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            try {
                return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
            } catch (Throwable th) {
                C8826qa.m41128t("xeasy", "shouldInterceptRequest error1", th);
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        removeCallbacks(this.f38620qa);
        removeCallbacks(this.f38617lg);
        if (i == 0) {
            postDelayed(this.f38617lg, 50L);
        } else {
            postDelayed(this.f38620qa, 50L);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40370a(int i) {
        if (i == this.f38612h) {
            return;
        }
        this.f38612h = i;
        if (this.f38622w != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adVisible", i == 0);
                this.f38622w.mo41240a("expressAdShow", jSONObject);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        C9606vf.m46044vf(this.f38622w, i == 0, true, true);
    }

    @Override // com.byazt.lrx.SSWebView, com.byazt.p827zz.BizWebView, com.byazt.p827zz.MultiWebview, com.byazt.p542nh.InterfaceC9139dt
    public void destroy() {
        this.f38616l = null;
        m41254O_();
        setOnShakeListener(null);
        C9397gn c9397gn = this.f38622w;
        if (c9397gn != null) {
            c9397gn.m44546i();
            this.f38622w.m44610vf((SSWebView.InterfaceC8859a) null);
        }
        this.f38622w = null;
        super.destroy();
    }

    public void finalize() throws Throwable {
        super.finalize();
        C6970w.m26644dt(C9743mj.m46975vf(this.f38618mj), 2);
    }
}
