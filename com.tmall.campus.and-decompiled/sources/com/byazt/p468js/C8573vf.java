package com.byazt.p468js;

import android.text.TextUtils;
import com.byazt.ogx.C9285a;
import com.byazt.p254ad.C6963vf;
import com.byazt.p481ki.C8625vf;
import com.byazt.p494ky.C8761a;
import com.byazt.p494ky.InterfaceC8762vf;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p616qu.InterfaceC9668a;
import com.byazt.p667sy.C10075vf;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p721vl.InterfaceC10342vf;
import com.byazt.p794yq.C10940a;
import com.byazt.p794yq.C10945i;
import com.byazt.p817zn.C11136po;
import com.byazt.xjb.C10735vf;
import com.byazt.yvs.C11009t;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.js.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 700, 16})
public class C8573vf implements InterfaceC9668a {

    /* JADX INFO: renamed from: t */
    public static final AtomicLong f37928t = new AtomicLong(0);

    /* JADX INFO: renamed from: a */
    public final JSONObject f37929a;

    /* JADX INFO: renamed from: dt */
    public JSONObject f37930dt;

    /* JADX INFO: renamed from: fo */
    public InterfaceC10342vf f37931fo;

    /* JADX INFO: renamed from: g */
    public String f37932g;

    /* JADX INFO: renamed from: h */
    public AtomicBoolean f37933h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public String f37934i;

    /* JADX INFO: renamed from: ju */
    public long f37935ju;

    /* JADX INFO: renamed from: l */
    public long f37936l;

    /* JADX INFO: renamed from: mj */
    public String f37937mj;

    /* JADX INFO: renamed from: vf */
    public final String f37938vf;

    /* JADX INFO: renamed from: w */
    public String f37939w;

    /* JADX INFO: renamed from: y */
    public String f37940y;

    /* JADX INFO: renamed from: z */
    public String f37941z;

    public C8573vf(vf vfVar) {
        this.f37930dt = new JSONObject();
        this.f37938vf = TextUtils.isEmpty(vfVar.f37949vf) ? UUID.randomUUID().toString() : vfVar.f37949vf;
        this.f37931fo = vfVar.f37952z;
        this.f37941z = vfVar.f37946i;
        this.f37934i = vfVar.f37942a;
        this.f37939w = vfVar.f37948t;
        if (TextUtils.isEmpty(vfVar.f37943dt)) {
            this.f37937mj = "app_union";
        } else {
            this.f37937mj = vfVar.f37943dt;
        }
        this.f37940y = vfVar.f37950w;
        this.f37932g = vfVar.f37947mj;
        this.f37930dt = vfVar.f37945g = vfVar.f37945g != null ? vfVar.f37945g : new JSONObject();
        this.f37935ju = System.currentTimeMillis();
        this.f37929a = new JSONObject();
        try {
            m39600mj();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p616qu.InterfaceC9668a
    /* JADX INFO: renamed from: vf */
    public long mo39607vf() {
        return this.f37935ju;
    }

    /* JADX INFO: renamed from: mj */
    private void m39600mj() {
        this.f37936l = f37928t.incrementAndGet();
    }

    /* JADX INFO: renamed from: t */
    public String m39606t() {
        if (TextUtils.isEmpty(this.f37939w)) {
            JSONObject jSONObject = this.f37929a;
            if (jSONObject != null) {
                return jSONObject.optString("label");
            }
            return "";
        }
        return this.f37939w;
    }

    /* JADX INFO: renamed from: dt */
    public String m39604dt() {
        return this.f37938vf;
    }

    @Override // com.byazt.p616qu.InterfaceC9668a
    /* JADX INFO: renamed from: vf */
    public JSONObject mo39608vf(String str) {
        JSONObject jSONObject;
        JSONObject jSONObjectM39605i = m39605i();
        try {
            String strOptString = jSONObjectM39605i.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
            if (TextUtils.isEmpty(strOptString)) {
                jSONObject = new JSONObject();
                if (C9390c.m44357a().m52364r() && !TextUtils.isEmpty(str)) {
                    jSONObject.put("will_save_labels", str);
                }
            } else {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                if (C9390c.m44357a().m52364r() && TextUtils.isEmpty(jSONObject2.optString("will_save_labels")) && !TextUtils.isEmpty(str)) {
                    jSONObject2.put("will_save_labels", str);
                }
                jSONObject = jSONObject2;
            }
            String strM43860mj = C9285a.m43852vf().m43860mj();
            if (strM43860mj != null) {
                jSONObject.putOpt("live_plugin_version", strM43860mj.replaceAll("\\.", ""));
            }
            if (C9420y.m44864qa().m44961w()) {
                jSONObject.putOpt("first_of_two", 1);
            }
            jSONObjectM39605i.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONObjectM39605i;
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m39605i() {
        if (this.f37933h.get()) {
            return this.f37929a;
        }
        try {
            m39602y();
            InterfaceC10342vf interfaceC10342vf = this.f37931fo;
            if (interfaceC10342vf != null) {
                interfaceC10342vf.onSend(this.f37929a);
            }
            m39601vf(this.f37929a);
            this.f37933h.set(true);
        } catch (Throwable th) {
            C8826qa.m41123a("AdEvent", th);
        }
        return this.f37929a;
    }

    /* JADX INFO: renamed from: vf */
    private void m39601vf(JSONObject jSONObject) {
        String str;
        try {
            if (this.f37936l != 0) {
                String strOptString = jSONObject.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    if (jSONObject2.optInt("sdk_event_index") == 0) {
                        str = BaseConstants.EVENT_LABEL_AD_EXTRA_DATA;
                        jSONObject2.put("sdk_event_index", this.f37936l);
                    } else {
                        str = BaseConstants.EVENT_LABEL_AD_EXTRA_DATA;
                    }
                    if (jSONObject2.optInt("sdk_event_self_count") == 0) {
                        jSONObject2.put("sdk_event_self_count", C6963vf.m26557vf(this.f37939w));
                    }
                    jSONObject2.put("create_ts", System.currentTimeMillis());
                    jSONObject2.put("csj_type", C9420y.m44864qa().m44920mp() ? 1 : 0);
                    jSONObject2.put("sdk_boost_type", C10096vf.m49112i());
                    try {
                        jSONObject2.put("device_score", Double.parseDouble(C8625vf.m39967vf().m39969vf("DeviceRate", "bytebench_value", C10735vf.m52726dt())));
                    } catch (Throwable unused) {
                    }
                    jSONObject2.put("sdk_session_id", C10940a.f49818vf);
                    if (!TextUtils.isEmpty(C11136po.f51059g)) {
                        jSONObject2.put("wrong_stats_url", C11136po.f51059g);
                    }
                    if (!TextUtils.isEmpty(C11136po.f51058fo)) {
                        jSONObject2.put("wrong_applog_url", C11136po.f51058fo);
                    }
                    C10075vf.m49046vf().m49049vf(jSONObject2);
                    jSONObject.put(str, jSONObject2.toString());
                    return;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("sdk_event_index", this.f37936l);
                jSONObject3.put("sdk_event_self_count", C6963vf.m26557vf(this.f37939w));
                jSONObject3.put("sdk_session_id", C10940a.f49818vf);
                jSONObject3.put("csj_type", C9420y.m44864qa().m44920mp() ? 1 : 0);
                jSONObject3.put("sdk_boost_type", C10096vf.m49112i());
                try {
                    jSONObject3.put("device_score", Double.parseDouble(C8625vf.m39967vf().m39969vf("DeviceRate", "bytebench_value", C10735vf.m52726dt())));
                } catch (Throwable unused2) {
                }
                jSONObject3.put("create_ts", System.currentTimeMillis());
                if (!TextUtils.isEmpty(C11136po.f51059g)) {
                    jSONObject3.put("wrong_stats_url", C11136po.f51059g);
                }
                if (!TextUtils.isEmpty(C11136po.f51058fo)) {
                    jSONObject3.put("wrong_applog_url", C11136po.f51058fo);
                }
                C10075vf.m49046vf().m49049vf(jSONObject3);
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject3.toString());
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // com.byazt.p616qu.InterfaceC9668a
    /* JADX INFO: renamed from: a */
    public long mo39603a() {
        return this.f37936l;
    }

    /* JADX INFO: renamed from: y */
    private void m39602y() throws JSONException {
        this.f37929a.putOpt("tag", this.f37934i);
        this.f37929a.putOpt("label", this.f37939w);
        this.f37929a.putOpt("category", this.f37937mj);
        if (!TextUtils.isEmpty(this.f37940y)) {
            try {
                this.f37929a.putOpt("value", Long.valueOf(Long.parseLong(this.f37940y)));
            } catch (NumberFormatException unused) {
                this.f37929a.putOpt("value", 0L);
            }
        }
        if (!TextUtils.isEmpty(this.f37932g)) {
            this.f37929a.putOpt("ext_value", this.f37932g);
        }
        if (!TextUtils.isEmpty(this.f37941z)) {
            this.f37929a.putOpt("log_extra", this.f37941z);
        }
        if (!TextUtils.equals(this.f37939w, "pangle_live_sdk_monitor")) {
            this.f37929a.putOpt(BaseConstants.EVENT_LABEL_IS_AD_EVENT, "1");
        }
        this.f37929a.putOpt("nt", Integer.valueOf(C8816jq.m41020t(C9390c.getContext())));
        this.f37929a.putOpt("tob_ab_sdk_version", C9420y.m44864qa().m44909k());
        Iterator<String> itKeys = this.f37930dt.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.f37929a.putOpt(next, this.f37930dt.opt(next));
        }
    }

    /* JADX INFO: renamed from: com.byazt.js.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 700, 303})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public String f37942a;

        /* JADX INFO: renamed from: dt */
        public String f37943dt;

        /* JADX INFO: renamed from: fo */
        public InterfaceC8762vf f37944fo;

        /* JADX INFO: renamed from: g */
        public JSONObject f37945g;

        /* JADX INFO: renamed from: i */
        public String f37946i;

        /* JADX INFO: renamed from: mj */
        public String f37947mj;

        /* JADX INFO: renamed from: t */
        public String f37948t;

        /* JADX INFO: renamed from: vf */
        public String f37949vf;

        /* JADX INFO: renamed from: w */
        public String f37950w;

        /* JADX INFO: renamed from: y */
        public String f37951y;

        /* JADX INFO: renamed from: z */
        public InterfaceC10342vf f37952z;

        /* JADX INFO: renamed from: vf */
        public vf m39625vf(String str) {
            this.f37942a = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m39620a(String str) {
            this.f37948t = str;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m39624t(String str) {
            this.f37943dt = str;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m39621dt(String str) {
            this.f37946i = str;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m39622i(String str) {
            this.f37950w = str;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public vf m39628w(String str) {
            this.f37947mj = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m39626vf(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.f37945g = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: mj */
        public vf m39623mj(String str) {
            this.f37951y = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public void m39627vf(InterfaceC10342vf interfaceC10342vf) {
            if (C10945i.m53498vf(this.f37948t, 1.0d)) {
                if (this.f37946i != null) {
                    C11009t.m53743t().m53761vf(this.f37948t, this.f37950w, this.f37951y, (JSONObject) null, this.f37946i);
                }
                this.f37952z = interfaceC10342vf;
                C8573vf c8573vf = new C8573vf(this);
                try {
                    InterfaceC8762vf interfaceC8762vf = this.f37944fo;
                    if (interfaceC8762vf != null) {
                        interfaceC8762vf.mo40732vf(c8573vf.f37929a);
                    } else {
                        new C8761a().mo40732vf(c8573vf.f37929a);
                    }
                } catch (Throwable th) {
                    C8826qa.m41123a("AdEvent", th);
                }
                C10940a.m53414vf(c8573vf, this.f37948t);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m39609w() {
        JSONObject jSONObject = this.f37929a;
        if (jSONObject == null) {
            return false;
        }
        String strOptString = jSONObject.optString("label");
        if (TextUtils.isEmpty(strOptString)) {
            if (TextUtils.isEmpty(this.f37939w)) {
                return false;
            }
            return C8572t.f37927vf.contains(this.f37939w);
        }
        return C8572t.f37927vf.contains(strOptString);
    }
}
