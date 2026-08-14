package com.byazt.p468js;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.byazt.egh.InterfaceC7631vf;
import com.byazt.geg.C7965vf;
import com.byazt.p271az.C7088k;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p375fs.C7872vf;
import com.byazt.p505ln.C8814h;
import com.byazt.p505ln.C8826qa;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11129m;
import com.byazt.wwl.C10582vf;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.byazt.yvs.C11009t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_framework.MUSAppMonitor;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.js.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 700, 80})
public class C8574w {

    /* JADX INFO: renamed from: c */
    public InterfaceC9139dt f37954c;

    /* JADX INFO: renamed from: cp */
    public JSONObject f37955cp;

    /* JADX INFO: renamed from: dt */
    public String f37957dt;

    /* JADX INFO: renamed from: gn */
    public String f37961gn;

    /* JADX INFO: renamed from: i */
    public String f37963i;

    /* JADX INFO: renamed from: p */
    public InterfaceC7631vf f37972p;

    /* JADX INFO: renamed from: r */
    public WeakReference<a> f37975r;

    /* JADX INFO: renamed from: td */
    public long f37977td;

    /* JADX INFO: renamed from: w */
    public final C7088k f37980w;

    /* JADX INFO: renamed from: yz */
    public Runnable f37983yz;

    /* JADX INFO: renamed from: vf */
    public int f37979vf = 0;

    /* JADX INFO: renamed from: a */
    public volatile boolean f37953a = false;

    /* JADX INFO: renamed from: t */
    public int f37976t = -1;

    /* JADX INFO: renamed from: mj */
    public String f37969mj = "landingpage";

    /* JADX INFO: renamed from: y */
    public long f37982y = 0;

    /* JADX INFO: renamed from: g */
    public long f37960g = 0;

    /* JADX INFO: renamed from: fo */
    public long f37959fo = 0;

    /* JADX INFO: renamed from: z */
    public long f37984z = 0;

    /* JADX INFO: renamed from: l */
    public long f37966l = 0;

    /* JADX INFO: renamed from: ju */
    public boolean f37965ju = false;

    /* JADX INFO: renamed from: h */
    public long f37962h = 0;

    /* JADX INFO: renamed from: lg */
    public long f37967lg = 0;

    /* JADX INFO: renamed from: qa */
    public long f37974qa = 0;

    /* JADX INFO: renamed from: cz */
    public long f37956cz = -1;

    /* JADX INFO: renamed from: jq */
    public boolean f37964jq = false;

    /* JADX INFO: renamed from: tn */
    public AtomicInteger f37978tn = new AtomicInteger(0);

    /* JADX INFO: renamed from: ot */
    public boolean f37971ot = false;

    /* JADX INFO: renamed from: e */
    public AtomicBoolean f37958e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: pw */
    public boolean f37973pw = false;

    /* JADX INFO: renamed from: ww */
    public boolean f37981ww = true;

    /* JADX INFO: renamed from: mg */
    public final AtomicBoolean f37968mg = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n */
    public final Map<String, C11129m.vf> f37970n = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.byazt.js.w$a */
    public interface a {
        /* JADX INFO: renamed from: vf */
        void mo39658vf(String str);
    }

    /* JADX INFO: renamed from: vf */
    public void m39652vf(a aVar) {
        this.f37975r = new WeakReference<>(aVar);
    }

    public C8574w(C7088k c7088k, InterfaceC9139dt interfaceC9139dt) {
        this.f37980w = c7088k;
        this.f37954c = interfaceC9139dt;
        if (interfaceC9139dt != null) {
            interfaceC9139dt.addJavascriptInterface(new vf(this.f37978tn, this.f37975r), "JS_LANDING_PAGE_LOG_OBJ");
        }
        this.f37977td = System.currentTimeMillis();
        this.f37961gn = String.valueOf(SystemClock.elapsedRealtime());
    }

    /* JADX INFO: renamed from: vf */
    public void m39653vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f37969mj = str;
    }

    /* JADX INFO: renamed from: vf */
    public String m39645vf() {
        return this.f37969mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m39647vf(long j) {
        this.f37959fo = j;
    }

    /* JADX INFO: renamed from: a */
    public boolean m39638a() {
        return this.f37973pw;
    }

    /* JADX INFO: renamed from: vf */
    public void m39655vf(boolean z) {
        this.f37973pw = z;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC7631vf m39643t() {
        return this.f37972p;
    }

    /* JADX INFO: renamed from: vf */
    public void m39651vf(InterfaceC7631vf interfaceC7631vf) {
        this.f37972p = interfaceC7631vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m39654vf(JSONObject jSONObject) {
        this.f37955cp = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public C8574w m39636a(boolean z) {
        this.f37971ot = z;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C8574w m39635a(long j) {
        this.f37967lg = j;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C8574w m39644t(long j) {
        this.f37974qa = j;
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public C8574w m39639dt(long j) {
        this.f37956cz = j;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public void m39649vf(WebView webView, int i) {
        if (this.f37984z == 0 && i > 0) {
            this.f37979vf = 1;
            this.f37984z = System.currentTimeMillis();
        } else {
            if (i != 100 || this.f37965ju) {
                return;
            }
            this.f37965ju = true;
            this.f37966l = System.currentTimeMillis();
            if (!"landingpage".equals(this.f37969mj) || this.f37979vf == 3) {
                return;
            }
            m39637a("landingpage_load_hundred");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m39650vf(WebView webView, String str, Bitmap bitmap) {
        InterfaceC7631vf interfaceC7631vf = this.f37972p;
        if (interfaceC7631vf != null) {
            interfaceC7631vf.mo39565w();
        }
        if (this.f37953a) {
            return;
        }
        this.f37962h = System.currentTimeMillis();
        this.f37953a = true;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("render_type", "h5");
            jSONObject.putOpt("render_type_2", 0);
        } catch (Exception unused) {
        }
        m39633vf("load_start", jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m39648vf(WebView webView) {
        InterfaceC7631vf interfaceC7631vf = this.f37972p;
        if (interfaceC7631vf != null) {
            interfaceC7631vf.mo39552mj();
        }
        if (this.f37966l <= 0) {
            this.f37966l = System.currentTimeMillis();
        }
        if (webView != null && !this.f37964jq && this.f37971ot) {
            this.f37964jq = true;
            C8814h.m41002vf(webView, "javascript:\n    function sendScroll() {\n        try {\n            var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n            var clientH = window.innerHeight || document.documentElement.clientHeight;\n            var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n            var validH = scrollH + clientH;\n            var result = (validH / totalH * 100).toFixed(2);\n            console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n            window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n        } catch (e) {\n            console.log('sendScroll error' + e)\n        }\n    }\nsendScroll();\nwindow.addEventListener('scroll', function (e) {\n    sendScroll();\n});");
        }
        if (this.f37958e.get()) {
            return;
        }
        if (this.f37979vf != 3) {
            this.f37979vf = 2;
        }
        this.f37958e.set(true);
        this.f37982y = System.currentTimeMillis();
        if (this.f37979vf == 2) {
            m39637a("load_finish");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", this.f37976t);
            jSONObject.put(MUSAppMonitor.ERROR_MSG, this.f37957dt);
            jSONObject.put("error_url", this.f37963i);
            jSONObject.putOpt("render_type", "h5");
            jSONObject.putOpt("render_type_2", 0);
        } catch (Exception unused) {
        }
        m39633vf("load_fail", jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m39646vf(int i, String str, String str2, String str3) {
        InterfaceC7631vf interfaceC7631vf = this.f37972p;
        if (interfaceC7631vf != null) {
            interfaceC7631vf.mo39567y();
        }
        if ((str3 == null || !str3.startsWith("image")) && this.f37979vf != 2) {
            this.f37979vf = 3;
        }
        this.f37976t = i;
        this.f37957dt = str;
        this.f37963i = str2;
    }

    /* JADX INFO: renamed from: dt */
    public void m39640dt() {
        this.f37982y = System.currentTimeMillis();
        if (this.f37962h == 0) {
            this.f37962h = System.currentTimeMillis();
        }
        if ("landingpage".equals(this.f37969mj) || "landingpage_endcard".equals(this.f37969mj)) {
            if (this.f37968mg.compareAndSet(false, true)) {
                C11009t.m53743t().m53760vf("landingStart", this.f37980w, this.f37961gn);
            } else {
                C11009t.m53743t().m53760vf("landingContinue", this.f37980w, this.f37961gn);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m39641i() {
        if (this.f37981ww) {
            this.f37981ww = false;
            final JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("start", this.f37977td);
                jSONObject.put("end", System.currentTimeMillis());
                C10582vf.m51640vf(jSONObject, this.f37980w);
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
            C8567dt.m39492vf(this.f37980w, "landingpage", "agg_stay_page", new InterfaceC10342vf() { // from class: com.byazt.js.w.1
                @Override // com.byazt.p721vl.InterfaceC10342vf
                public void onSend(JSONObject jSONObject2) throws JSONException {
                    jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject);
                }
            });
        }
        if (this.f37979vf == 2) {
            if (this.f37959fo > 0 || !m39638a()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f37960g = jCurrentTimeMillis;
                long jMax = jCurrentTimeMillis - Math.max(this.f37982y, this.f37959fo);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("load_status", this.f37979vf);
                    jSONObject2.put("max_scroll_percent", this.f37978tn.get());
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                } catch (JSONException unused) {
                }
                m39634vf("stay_page", jSONObject2, Math.min(jMax, 600000L));
                C11009t.m53743t().m53760vf("landingPause", this.f37980w, this.f37961gn);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void m39656w() {
        InterfaceC9139dt interfaceC9139dt = this.f37954c;
        if (interfaceC9139dt != null) {
            interfaceC9139dt.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
        }
        this.f37954c = null;
        if (!this.f37958e.get() && this.f37953a) {
            C8567dt.m39467t(this.f37980w, this.f37969mj, System.currentTimeMillis() - this.f37962h);
        }
        if ("landingpage".equals(this.f37969mj) || "landingpage_endcard".equals(this.f37969mj)) {
            C11009t.m53743t().m53760vf("landingFinish", this.f37980w, this.f37961gn);
        }
        this.f37983yz = null;
        if (this.f37970n.isEmpty()) {
            return;
        }
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.js.w.2
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("web_cache_hit_report");
                if (C8574w.this.f37980w != null) {
                    c10935aM53397vf.m53399w(C8574w.this.f37980w.mo28151cp());
                }
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (C11129m.vf vfVar : C8574w.this.f37970n.values()) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("url", vfVar.m54426t());
                        jSONObject2.put("hit", vfVar.m54424dt());
                        jSONObject2.put("miss", vfVar.m54425i());
                        jSONArray.put(jSONObject2);
                    } catch (JSONException unused) {
                    }
                }
                try {
                    jSONObject.put("hit_records", jSONArray);
                } catch (JSONException unused2) {
                }
                c10935aM53397vf.m53378a(jSONObject.toString());
                return c10935aM53397vf;
            }
        }, "web_cache_hit_report");
    }

    /* JADX INFO: renamed from: vf */
    private void m39633vf(String str, JSONObject jSONObject) {
        m39634vf(str, jSONObject, -1L);
    }

    /* JADX INFO: renamed from: vf */
    private void m39634vf(String str, JSONObject jSONObject, long j) {
        if (!this.f37971ot || this.f37980w == null || TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject2 = null;
        if (jSONObject != null) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                    if (j > 0) {
                        jSONObject3.put("duration", j);
                    }
                } catch (JSONException unused) {
                }
                jSONObject2 = jSONObject3;
            } catch (JSONException unused2) {
            }
        }
        C8567dt.m39471t(this.f37980w, this.f37969mj, str, jSONObject2);
    }

    /* JADX INFO: renamed from: a */
    public void m39637a(String str) {
        if (this.f37971ot) {
            if ("load_finish".equals(str) && "landingpage".equals(this.f37969mj)) {
                Runnable runnable = new Runnable() { // from class: com.byazt.js.w.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C8574w.this.m39630g();
                    }
                };
                this.f37983yz = runnable;
                C7965vf.m35507vf(new C7965vf.vf(runnable));
            }
            long j = this.f37966l - this.f37984z;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_code", this.f37976t);
                jSONObject.put(MUSAppMonitor.ERROR_MSG, this.f37957dt);
                jSONObject.put("error_url", this.f37963i);
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                long j2 = this.f37967lg;
                if (j2 > 0) {
                    jSONObject.put("exp_duration", this.f37966l - j2);
                }
                long j3 = this.f37974qa;
                if (j3 > 0) {
                    jSONObject.put("web_duration", this.f37966l - j3);
                }
                long j4 = this.f37956cz;
                if (j4 >= 0) {
                    jSONObject.put("webview_duration", j4);
                }
            } catch (Exception unused) {
            }
            m39634vf(str, jSONObject, Math.min(j, 600000L));
        }
    }

    /* JADX INFO: renamed from: com.byazt.js.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 700, 480})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final WeakReference<a> f37989a;

        /* JADX INFO: renamed from: vf */
        public final AtomicInteger f37990vf;

        @JavascriptInterface
        public void readHtml(String str, String str2) {
        }

        public vf(AtomicInteger atomicInteger, WeakReference<a> weakReference) {
            this.f37990vf = atomicInteger;
            this.f37989a = weakReference;
        }

        @JavascriptInterface
        public void readPercent(String str) {
            int i = 0;
            try {
                int iIntValue = Float.valueOf(str).intValue();
                if (iIntValue > 100) {
                    i = 100;
                } else if (iIntValue >= 0) {
                    i = iIntValue;
                }
            } catch (Throwable unused) {
            }
            AtomicInteger atomicInteger = this.f37990vf;
            if (atomicInteger != null) {
                atomicInteger.set(i);
            }
            WeakReference<a> weakReference = this.f37989a;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f37989a.get().mo39658vf(str);
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m39630g() {
        try {
            if (!TextUtils.isEmpty(C7965vf.f34330vf) && this.f37980w != null) {
                StringBuilder sb = new StringBuilder(C7965vf.f34330vf);
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(InnoMain.INNO_KEY_CID, this.f37980w.mo28171dt());
                jSONObject.putOpt(MediationConstant.EXTRA_ADID, this.f37980w.mo28335p());
                jSONObject.put("log_extra", this.f37980w.mo28488w_());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("web_init_time", this.f37974qa);
                jSONObject2.put("click_time", this.f37967lg);
                jSONObject2.put("web_url", this.f37980w.mo28513y());
                jSONObject.put("client_info", jSONObject2);
                C7965vf.m35508vf(sb, "\"/** adInfo **/\"", jSONObject.toString());
                String string = sb.toString();
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                String strConcat = "javascript:".concat(String.valueOf(string));
                InterfaceC9139dt interfaceC9139dt = this.f37954c;
                if (interfaceC9139dt != null) {
                    C8814h.m41003vf(interfaceC9139dt, strConcat);
                }
            }
        } catch (Throwable th) {
            C8826qa.m41126t(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m39642mj() {
        C7872vf c7872vfM52279gt;
        InterfaceC9139dt interfaceC9139dt;
        if (this.f37979vf != 2 || !this.f37965ju || (c7872vfM52279gt = C9390c.m44357a().m52279gt()) == null || (interfaceC9139dt = this.f37954c) == null) {
            return;
        }
        c7872vfM52279gt.m34737vf(interfaceC9139dt.getWebView(), this.f37980w);
    }

    /* JADX INFO: renamed from: y */
    public Map<String, C11129m.vf> m39657y() {
        return this.f37970n;
    }
}
