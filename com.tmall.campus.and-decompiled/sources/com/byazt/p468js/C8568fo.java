package com.byazt.p468js;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p090x.AbstractC3792c;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.egh.InterfaceC7631vf;
import com.byazt.p271az.C7080gt;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p334dt.C7555a;
import com.byazt.p481ki.C8625vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p615qt.C9665i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.xjb.C10735vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.js.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 700, 88})
public class C8568fo implements InterfaceC7631vf {

    /* JADX INFO: renamed from: a */
    public String f37824a;

    /* JADX INFO: renamed from: dt */
    public JSONObject f37825dt;

    /* JADX INFO: renamed from: fo */
    public JSONArray f37826fo;

    /* JADX INFO: renamed from: g */
    public JSONArray f37827g;

    /* JADX INFO: renamed from: h */
    public JSONObject f37828h;

    /* JADX INFO: renamed from: i */
    public Boolean f37829i;

    /* JADX INFO: renamed from: ju */
    public AtomicLong f37830ju;

    /* JADX INFO: renamed from: l */
    public int f37831l;

    /* JADX INFO: renamed from: lg */
    public volatile int f37832lg;

    /* JADX INFO: renamed from: mj */
    public Boolean f37833mj;

    /* JADX INFO: renamed from: qa */
    public volatile boolean f37834qa;

    /* JADX INFO: renamed from: t */
    public C7088k f37835t;

    /* JADX INFO: renamed from: vf */
    public String f37836vf;

    /* JADX INFO: renamed from: w */
    public Boolean f37837w;

    /* JADX INFO: renamed from: y */
    public JSONObject f37838y;

    /* JADX INFO: renamed from: z */
    public boolean f37839z;

    public C8568fo(String str, C7088k c7088k, JSONObject jSONObject, JSONObject jSONObject2) {
        this.f37824a = C7555a.AD_TAG_FEED;
        Boolean bool = Boolean.FALSE;
        this.f37829i = bool;
        this.f37837w = bool;
        this.f37833mj = bool;
        this.f37839z = false;
        this.f37830ju = new AtomicLong();
        this.f37832lg = 0;
        this.f37834qa = false;
        this.f37824a = str;
        this.f37835t = c7088k;
        this.f37838y = jSONObject;
        this.f37827g = new JSONArray();
        this.f37826fo = new JSONArray();
        this.f37825dt = jSONObject2;
        this.f37836vf = c7088k == null ? C10735vf.m52726dt() : c7088k.m28184el();
    }

    public C8568fo() {
        this.f37824a = C7555a.AD_TAG_FEED;
        Boolean bool = Boolean.FALSE;
        this.f37829i = bool;
        this.f37837w = bool;
        this.f37833mj = bool;
        this.f37839z = false;
        this.f37830ju = new AtomicLong();
        this.f37832lg = 0;
        this.f37834qa = false;
    }

    @Override // com.byazt.qgl.InterfaceC9576t
    /* JADX INFO: renamed from: vf */
    public void mo39558vf() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.1
                @Override // java.lang.Runnable
                public void run() {
                    C8568fo.this.f37830ju.set(System.currentTimeMillis());
                    JSONObject jSONObject = new JSONObject();
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(c8568fo.f37830ju.get()));
                    C8568fo c8568fo2 = C8568fo.this;
                    c8568fo2.m39564vf(jSONObject, "render_sequence", Integer.valueOf(C7084if.m28049a(c8568fo2.f37835t)));
                    C8568fo c8568fo3 = C8568fo.this;
                    c8568fo3.m39564vf(jSONObject, "render_timeout", Integer.valueOf(c8568fo3.f37831l));
                    C8568fo.this.m39564vf(jSONObject, "webview_count", Integer.valueOf(C9665i.m46183vf().m46190i()));
                    C8568fo.this.m39564vf(jSONObject, "available_cache_count", Integer.valueOf(C9665i.m46183vf().m46192t()));
                    C7080gt c7080gtM28058mj = C7084if.m28058mj(C8568fo.this.f37835t);
                    if (c7080gtM28058mj != null) {
                        C8568fo.this.m39564vf(jSONObject, C4576a.a.f12003o, c7080gtM28058mj.m27999y());
                    } else {
                        C8568fo.this.m39564vf(jSONObject, C4576a.a.f12003o, "0");
                    }
                    JSONObject jSONObjectM39520cz = C8568fo.this.m39520cz();
                    if (jSONObjectM39520cz != null) {
                        C8568fo.this.m39564vf(jSONObject, "size", jSONObjectM39520cz);
                    }
                    C8568fo c8568fo4 = C8568fo.this;
                    c8568fo4.m39564vf(c8568fo4.f37838y, "render_start", jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cz */
    public JSONObject m39520cz() {
        JSONObject jSONObject = this.f37825dt;
        if (jSONObject != null && jSONObject.has("xSize")) {
            Object objOpt = this.f37825dt.opt("xSize");
            if (objOpt instanceof JSONObject) {
                JSONObject jSONObject2 = (JSONObject) objOpt;
                if (jSONObject2.has("width") && jSONObject2.has("height")) {
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.putOpt("width", Double.valueOf(((JSONObject) objOpt).optDouble("width")));
                        jSONObject3.putOpt("height", Double.valueOf(((JSONObject) objOpt).optDouble("height")));
                        return jSONObject3;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return null;
    }

    @Override // com.byazt.qgl.InterfaceC9576t
    /* JADX INFO: renamed from: a */
    public void mo39537a() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.12
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "render_success", jSONObject);
                    if (C8568fo.this.f37824a.equals("splash_ad") || C8568fo.this.f37824a.equals("cache_splash_ad")) {
                        return;
                    }
                    if (C8568fo.this.f37838y.optInt("webview_source", -1) == 2) {
                        C8826qa.m41136vf(C8568fo.this.f37824a, "no count ENDCARD_SOURCE");
                        return;
                    }
                    C8625vf.m39967vf().m39970vf("ugen_render", "h5_render_success", String.valueOf(jCurrentTimeMillis) + "0", C8568fo.this.f37836vf);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9576t
    /* JADX INFO: renamed from: vf */
    public void mo39560vf(final int i, final String str) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.26
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo.this.m39564vf(jSONObject, "code", Integer.valueOf(i));
                    String str2 = str;
                    if (str2 != null) {
                        C8568fo.this.m39564vf(jSONObject, "reason", str2);
                    }
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "render_error", jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9574a
    /* JADX INFO: renamed from: t */
    public void mo39554t() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.27
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "native_render_start", jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9577vf
    /* JADX INFO: renamed from: vf */
    public void mo39561vf(final String str) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.28
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9577vf
    /* JADX INFO: renamed from: a */
    public void mo39540a(final String str) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.29
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9577vf
    /* JADX INFO: renamed from: t */
    public void mo39556t(final String str) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.30
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, str, jSONObject);
                    if (C8568fo.this.f37824a.equals("splash_ad") || C8568fo.this.f37824a.equals("cache_splash_ad")) {
                        return;
                    }
                    C8625vf.m39967vf().m39970vf("ugen_render", "native_render_success", String.valueOf(jCurrentTimeMillis) + "0", C8568fo.this.f37836vf);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9577vf
    /* JADX INFO: renamed from: a */
    public void mo39539a(final int i, final String str) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.31
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo.this.m39564vf(jSONObject, "code", Integer.valueOf(i));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, str, jSONObject);
                    if (C8568fo.this.f37824a.equals("splash_ad") || C8568fo.this.f37824a.equals("cache_splash_ad")) {
                        return;
                    }
                    C8625vf.m39967vf().m39970vf("ugen_render", "native_render_fail", String.valueOf(jCurrentTimeMillis) + "1", C8568fo.this.f37836vf);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9577vf
    /* JADX INFO: renamed from: dt */
    public void mo39544dt(final String str) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.2
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9577vf
    /* JADX INFO: renamed from: i */
    public void mo39549i(final String str) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.3
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, str, jSONObject);
                    if (C8568fo.this.f37824a.equals("splash_ad") || C8568fo.this.f37824a.equals("cache_splash_ad")) {
                        return;
                    }
                    C8625vf.m39967vf().m39970vf("ugen_render", "native_render_success", String.valueOf(jCurrentTimeMillis) + "0", C8568fo.this.f37836vf);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9577vf
    /* JADX INFO: renamed from: t */
    public void mo39555t(final int i, final String str) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.4
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo.this.m39564vf(jSONObject, "code", Integer.valueOf(i));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, str, jSONObject);
                    if (C8568fo.this.f37824a.equals("splash_ad") || C8568fo.this.f37824a.equals("cache_splash_ad")) {
                        return;
                    }
                    C8625vf.m39967vf().m39970vf("ugen_render", "native_render_fail", String.valueOf(jCurrentTimeMillis) + "1", C8568fo.this.f37836vf);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9577vf
    /* JADX INFO: renamed from: vf */
    public void mo39563vf(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.5
                @Override // java.lang.Runnable
                public void run() {
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(System.currentTimeMillis()));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "render_exception", jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9575dt
    /* JADX INFO: renamed from: vf */
    public void mo39559vf(final int i) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.6
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo.this.m39564vf(jSONObject, "isWebViewCache", Integer.valueOf(i));
                    if (C8568fo.this.f37835t != null) {
                        if (C7084if.m28069y(C8568fo.this.f37835t)) {
                            C8568fo.this.m39564vf(jSONObject, "engine_version", "v3");
                        } else {
                            C8568fo.this.m39564vf(jSONObject, "engine_version", AbstractC3792c.f5671c);
                        }
                    }
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "before_webview_request", jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m39543dt() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.7
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "native_render_end", jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9574a
    /* JADX INFO: renamed from: i */
    public void mo39548i() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.8
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "native_render_end", jSONObject);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    JSONObject jSONObject2 = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject2, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis2));
                    C8568fo c8568fo2 = C8568fo.this;
                    c8568fo2.m39564vf(c8568fo2.f37838y, "render_success", jSONObject2);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9575dt
    /* JADX INFO: renamed from: w */
    public void mo39565w() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.9
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39533vf(c8568fo.f37838y, "webview_load_start", (Object) jSONObject, false);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9575dt
    /* JADX INFO: renamed from: mj */
    public void mo39552mj() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.10
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "webview_load_success", jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9575dt
    /* JADX INFO: renamed from: y */
    public void mo39567y() {
        m39542a((JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public void m39542a(final JSONObject jSONObject) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.11
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    C8568fo.this.m39564vf(jSONObject2, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(System.currentTimeMillis()));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "webview_load_error", jSONObject2);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: g */
    public void m39546g() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.13
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "native_endcard_show", jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: fo */
    public void m39545fo() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.14
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "native_endcard_close", jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: z */
    public void m39568z() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.15
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo.this.m39564vf(jSONObject, "type", "native_enterBackground");
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39532vf(c8568fo.f37827g, jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: l */
    public void m39551l() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.16
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo.this.m39564vf(jSONObject, "type", "native_enterForeground");
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39532vf(c8568fo.f37827g, jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9575dt
    /* JADX INFO: renamed from: vf */
    public void mo39562vf(final String str, final long j, final long j2, final int i) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.17
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.isEmpty(str) || j2 < j) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, "start_ts", Long.valueOf(j));
                    C8568fo.this.m39564vf(jSONObject, "end_ts", Long.valueOf(j2));
                    C8568fo.this.m39564vf(jSONObject, "intercept_type", Integer.valueOf(i));
                    C8568fo.this.m39564vf(jSONObject, "type", "intercept_html");
                    C8568fo.this.m39564vf(jSONObject, "url", str);
                    C8568fo.this.m39564vf(jSONObject, "duration", Long.valueOf(j2 - j));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39532vf(c8568fo.f37826fo, jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9575dt
    /* JADX INFO: renamed from: a */
    public void mo39541a(final String str, final long j, final long j2, final int i) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.18
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.isEmpty(str) || j2 < j) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, "start_ts", Long.valueOf(j));
                    C8568fo.this.m39564vf(jSONObject, "end_ts", Long.valueOf(j2));
                    C8568fo.this.m39564vf(jSONObject, "intercept_type", Integer.valueOf(i));
                    C8568fo.this.m39564vf(jSONObject, "type", "intercept_js");
                    C8568fo.this.m39564vf(jSONObject, "url", str);
                    C8568fo.this.m39564vf(jSONObject, "duration", Long.valueOf(j2 - j));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39532vf(c8568fo.f37826fo, jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9575dt
    /* JADX INFO: renamed from: w */
    public void mo39566w(final String str) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.19
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo.this.m39564vf(jSONObject, "jsb", str);
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "webview_jsb_start", jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9575dt
    /* JADX INFO: renamed from: mj */
    public void mo39553mj(final String str) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.20
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo.this.m39564vf(jSONObject, "jsb", str);
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "webview_jsb_end", jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9574a
    /* JADX INFO: renamed from: ju */
    public void mo39550ju() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.21
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "no_native_render", jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9576t
    /* JADX INFO: renamed from: h */
    public void mo39547h() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.22
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    C8568fo.this.m39564vf(jSONObject, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "render_failed", jSONObject);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.qgl.InterfaceC9576t
    /* JADX INFO: renamed from: t */
    public void mo39557t(final JSONObject jSONObject) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.23
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    C8568fo.this.m39564vf(jSONObject2, TimeDisplaySetting.TIME_DISPLAY_SETTING, Long.valueOf(jCurrentTimeMillis));
                    C8568fo c8568fo = C8568fo.this;
                    c8568fo.m39564vf(c8568fo.f37838y, "render_did_finish", jSONObject2);
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.egh.InterfaceC7631vf
    /* JADX INFO: renamed from: dt */
    public void mo33051dt(final JSONObject jSONObject) {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.24
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject2;
                    if (C8568fo.this.f37838y == null || (jSONObject2 = jSONObject) == null) {
                        return;
                    }
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        C8568fo c8568fo = C8568fo.this;
                        c8568fo.m39564vf(c8568fo.f37838y, next, jSONObject.opt(next));
                    }
                    C8568fo.this.f37837w = Boolean.TRUE;
                    C8568fo.this.mo33053qa();
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.egh.InterfaceC7631vf
    /* JADX INFO: renamed from: lg */
    public void mo33052lg() {
        this.f37829i = Boolean.TRUE;
    }

    @Override // com.byazt.egh.InterfaceC7631vf
    /* JADX INFO: renamed from: vf */
    public void mo33055vf(boolean z) {
        this.f37833mj = Boolean.valueOf(z);
    }

    @Override // com.byazt.egh.InterfaceC7631vf
    /* JADX INFO: renamed from: qa */
    public void mo33053qa() {
        try {
            C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.js.fo.25
                @Override // java.lang.Runnable
                public void run() {
                    if (C8568fo.this.m39525jq() && !C8568fo.this.f37839z) {
                        if (C8568fo.this.f37827g != null && C8568fo.this.f37827g.length() != 0) {
                            try {
                                C8568fo.this.f37838y.put("native_switchBackgroundAndForeground", C8568fo.this.f37827g);
                            } catch (Exception unused) {
                            }
                        }
                        if (C8568fo.this.f37826fo != null && C8568fo.this.f37826fo.length() != 0) {
                            try {
                                C8568fo.this.f37838y.put("intercept_source", C8568fo.this.f37826fo);
                            } catch (Exception unused2) {
                            }
                        }
                        HashMap map = new HashMap();
                        map.put("webview_time_track", C8568fo.this.f37838y);
                        C9420y.m44864qa().m44877bp();
                        C8567dt.m39465mj(C8568fo.this.f37835t, C8568fo.this.f37824a, "webview_time_track", map);
                        C8568fo.this.f37839z = true;
                    }
                }
            });
        } catch (Throwable th) {
            C8826qa.m41121a("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.byazt.egh.InterfaceC7631vf
    /* JADX INFO: renamed from: vf */
    public void mo33056vf(boolean z, int i) {
        try {
            if (this.f37828h == null) {
                this.f37828h = new JSONObject();
            }
            this.f37828h.put("error_code", i);
            this.f37828h.put("webview_time_cost", System.currentTimeMillis() - this.f37830ju.get());
            this.f37828h.put("webview_result", !z ? 1 : 0);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.egh.InterfaceC7631vf
    /* JADX INFO: renamed from: vf */
    public void mo33054vf(int i, int i2, String str) {
        try {
            this.f37832lg = i;
            if (this.f37828h == null) {
                this.f37828h = new JSONObject();
            }
            this.f37828h.put("render_type", i);
            this.f37828h.put("error_code", i2);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.egh.InterfaceC7631vf
    /* JADX INFO: renamed from: a */
    public void mo33050a(boolean z) {
        try {
            if (!this.f37834qa && this.f37835t != null) {
                this.f37834qa = true;
                if (C7084if.m28049a(this.f37835t) == 0 && this.f37832lg != 0) {
                    if (this.f37828h == null) {
                        this.f37828h = new JSONObject();
                    }
                    this.f37828h.put("render_sequence", C7084if.m28049a(this.f37835t));
                    this.f37828h.put("render_control", C7084if.m28061vf(this.f37835t));
                    this.f37828h.put("fetch_tpl_time_out", C9390c.m44357a().m52405vf(this.f37824a, C7084if.m28049a(this.f37835t)));
                    this.f37828h.put("req_id", this.f37835t.mo28151cp());
                    this.f37828h.put(MediationConstant.EXTRA_ADID, this.f37835t.mo28171dt());
                    this.f37828h.put("ad_slot_type", C11136po.m54586z(this.f37835t));
                    if (z) {
                        this.f37828h.put("webview_time_cost", System.currentTimeMillis() - this.f37830ju.get());
                        this.f37828h.put("webview_result", 2);
                    }
                    C10944h.m53426vf().m53491vf(this.f37828h);
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: jq */
    public boolean m39525jq() {
        if (this.f37833mj.booleanValue()) {
            return true;
        }
        return this.f37837w.booleanValue() && this.f37829i.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m39533vf(JSONObject jSONObject, String str, Object obj, boolean z) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            try {
                if (jSONObject.has(str)) {
                    return;
                }
            } catch (Exception e) {
                C8826qa.m41121a("WebviewTimeTrack", e.getMessage());
                return;
            }
        }
        jSONObject.put(str, obj);
    }

    /* JADX INFO: renamed from: vf */
    public void m39564vf(JSONObject jSONObject, String str, Object obj) {
        m39533vf(jSONObject, str, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m39532vf(JSONArray jSONArray, Object obj) {
        if (jSONArray == null || jSONArray.length() >= 10) {
            return;
        }
        try {
            jSONArray.put(obj);
        } catch (Exception e) {
            C8826qa.m41121a("WebviewTimeTrack", e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39538a(int i) {
        this.f37831l = i;
    }
}
