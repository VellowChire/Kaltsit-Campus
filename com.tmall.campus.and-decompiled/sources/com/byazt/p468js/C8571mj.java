package com.byazt.p468js;

import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p505ln.C8826qa;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p587pl.C9488fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.wwl.C10582vf;
import com.taobao.android.weex_framework.event.MUSEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.js.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 700, 120})
public class C8571mj {

    /* JADX INFO: renamed from: a */
    public final C7088k f37914a;

    /* JADX INFO: renamed from: vf */
    public volatile boolean f37922vf = false;

    /* JADX INFO: renamed from: t */
    public String f37921t = "landingpage";

    /* JADX INFO: renamed from: dt */
    public long f37915dt = 0;

    /* JADX INFO: renamed from: i */
    public long f37918i = 0;

    /* JADX INFO: renamed from: w */
    public long f37923w = 0;

    /* JADX INFO: renamed from: mj */
    public long f37920mj = 0;

    /* JADX INFO: renamed from: y */
    public long f37924y = 0;

    /* JADX INFO: renamed from: g */
    public long f37917g = 0;

    /* JADX INFO: renamed from: fo */
    public AtomicInteger f37916fo = new AtomicInteger(0);

    /* JADX INFO: renamed from: z */
    public boolean f37925z = false;

    /* JADX INFO: renamed from: l */
    public AtomicBoolean f37919l = new AtomicBoolean(false);

    public C8571mj(C7088k c7088k) {
        this.f37914a = c7088k;
    }

    /* JADX INFO: renamed from: vf */
    public C8571mj m39595vf(boolean z) {
        this.f37925z = z;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public void m39596vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("render_type", "ugen");
            C7088k c7088k = this.f37914a;
            if (c7088k != null && C9488fo.m45378y(c7088k)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.f37914a.m28244if()));
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        m39590vf("open_url_h5", jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m39592a() {
        if (this.f37922vf) {
            return;
        }
        this.f37920mj = System.currentTimeMillis();
        this.f37917g = System.currentTimeMillis();
        this.f37922vf = true;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("render_type", "ugen");
            C7088k c7088k = this.f37914a;
            if (c7088k != null && C9488fo.m45378y(c7088k)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.f37914a.m28244if()));
            }
        } catch (Exception unused) {
        }
        m39590vf("load_start", jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m39598vf(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("render_type", "ugen");
            C7088k c7088k = this.f37914a;
            if (c7088k != null && C9488fo.m45378y(c7088k)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.f37914a.m28244if()));
            }
            jSONObject.putOpt("code", Integer.valueOf(i));
            jSONObject.putOpt("msg", str);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        m39590vf("load_fail", jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    public void m39599vf(long j) {
        if (this.f37919l.get()) {
            return;
        }
        this.f37919l.set(true);
        this.f37924y = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        long j2 = this.f37924y - this.f37920mj;
        try {
            jSONObject.putOpt("render_type", "ugen");
            jSONObject.put("net_work_duration", j);
            C7088k c7088k = this.f37914a;
            if (c7088k != null && C9488fo.m45378y(c7088k)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.f37914a.m28244if()));
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        m39591vf("load_finish", jSONObject, Math.min(j2, 600000L));
    }

    /* JADX INFO: renamed from: t */
    public void m39594t() {
        this.f37923w = System.currentTimeMillis();
        this.f37915dt = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: vf */
    public void m39597vf(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f37918i = jCurrentTimeMillis;
        long jMax = jCurrentTimeMillis - Math.max(this.f37915dt, this.f37923w);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_status", 2);
            jSONObject.put("max_scroll_percent", this.f37916fo.get());
            jSONObject.put("is_slide", i);
            jSONObject.putOpt("render_type", "ugen");
            C7088k c7088k = this.f37914a;
            if (c7088k != null && C9488fo.m45378y(c7088k)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.f37914a.m28244if()));
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        m39591vf("stay_page", jSONObject, Math.min(jMax, 600000L));
    }

    /* JADX INFO: renamed from: dt */
    public void m39593dt() {
        if (this.f37919l.get() || !this.f37922vf) {
            return;
        }
        C8567dt.m39492vf(this.f37914a, this.f37921t, MUSEvent.ON_LOAD, new InterfaceC10342vf() { // from class: com.byazt.js.mj.1
            @Override // com.byazt.p721vl.InterfaceC10342vf
            public void onSend(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("render_type", "ugen");
                if (C8571mj.this.f37914a != null && C9488fo.m45378y(C8571mj.this.f37914a)) {
                    jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(C8571mj.this.f37914a.m28244if()));
                }
                C10582vf.m51640vf(jSONObject2, C8571mj.this.f37914a);
                jSONObject.putOpt(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2);
                jSONObject.put("duration", Math.min(System.currentTimeMillis() - C8571mj.this.f37917g, 600000L));
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m39590vf(String str, JSONObject jSONObject) {
        m39591vf(str, jSONObject, -1L);
    }

    /* JADX INFO: renamed from: vf */
    private void m39591vf(String str, JSONObject jSONObject, long j) {
        JSONObject jSONObject2;
        if (!this.f37925z || this.f37914a == null || TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject3 = null;
        if (jSONObject != null) {
            try {
                jSONObject2 = new JSONObject();
            } catch (JSONException e) {
                e = e;
            }
            try {
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                if (j > 0) {
                    jSONObject2.put("duration", j);
                }
                jSONObject3 = jSONObject2;
            } catch (JSONException e2) {
                e = e2;
                jSONObject3 = jSONObject2;
                C8826qa.m41139vf(e);
            }
        }
        C8567dt.m39471t(this.f37914a, this.f37921t, str, jSONObject3);
    }
}
