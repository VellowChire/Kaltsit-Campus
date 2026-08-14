package com.byazt.lra;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.ckr.InterfaceC7384a;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7109r;
import com.byazt.p271az.C7119w;
import com.byazt.p271az.C7120wh;
import com.byazt.p278bf.C7178y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p521mh.InterfaceC8942vf;
import com.byazt.p575oy.C9416vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p759wz.AbstractC10633vf;
import com.byazt.p759wz.C10630i;
import com.byazt.p759wz.C10631mj;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11136po;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import com.meishu.sdk.activity.MeishuOpenDeepLinkActivity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.lra.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 496, 63})
public class C8853a implements InterfaceC8854dt {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8856t f39221a;

    /* JADX INFO: renamed from: t */
    public boolean f39225t;

    /* JADX INFO: renamed from: vf */
    public final C7088k f39226vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC8942vf f39227w;

    /* JADX INFO: renamed from: dt */
    public final Map<String, InterfaceC8941t> f39222dt = new HashMap();

    /* JADX INFO: renamed from: i */
    public boolean f39223i = true;

    /* JADX INFO: renamed from: mj */
    public boolean f39224mj = false;

    /* JADX INFO: renamed from: y */
    public boolean f39228y = false;

    private C8853a(InterfaceC8856t interfaceC8856t, C7088k c7088k, boolean z) {
        this.f39221a = interfaceC8856t;
        this.f39226vf = c7088k;
        this.f39225t = z;
    }

    /* JADX INFO: renamed from: vf */
    public static C8853a m41219vf(InterfaceC8856t interfaceC8856t, C7088k c7088k, boolean z) {
        return new C8853a(interfaceC8856t, c7088k, z);
    }

    @Override // com.byazt.lra.InterfaceC8854dt
    /* JADX INFO: renamed from: vf */
    public void mo41231vf() {
        for (InterfaceC8941t interfaceC8941t : this.f39222dt.values()) {
            if (interfaceC8941t != null) {
                interfaceC8941t.mo41805a();
            }
        }
    }

    @Override // com.byazt.lra.InterfaceC8854dt
    /* JADX INFO: renamed from: a */
    public void mo41226a() {
        Iterator<InterfaceC8941t> it = this.f39222dt.values().iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.byazt.lra.InterfaceC8854dt
    /* JADX INFO: renamed from: t */
    public void mo41229t() {
        mo41226a();
        for (InterfaceC8941t interfaceC8941t : this.f39222dt.values()) {
            if (interfaceC8941t != null) {
                interfaceC8941t.mo41811t();
            }
        }
        this.f39222dt.clear();
    }

    /* JADX INFO: renamed from: vf */
    public static C7088k m41218vf(C7088k c7088k, JSONObject jSONObject, String str) {
        String strOptString;
        boolean z;
        C7088k c7088kM44827vf;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("download_url");
            z = true;
        } else {
            strOptString = "";
            z = false;
        }
        if (TextUtils.isEmpty(strOptString)) {
            z = false;
        }
        boolean z2 = (c7088k.mo28284lg() == null || c7088k.mo28284lg().m28034a() == null || !c7088k.mo28284lg().m28034a().equals(strOptString)) ? z : false;
        if ((jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("download_config_json")) != null && !jSONObjectOptJSONObject2.optBoolean("has_valid_download_url", true)) || z2) {
            c7088kM44827vf = new C7088k();
            c7088kM44827vf.m28196fj(c7088k.m28184el());
            c7088kM44827vf.m28483w(c7088k.m28315n());
            c7088kM44827vf.m28364r(c7088k.m28523yk());
            c7088kM44827vf.m28316n(c7088k.m28541zn());
            c7088kM44827vf.m28364r(jSONObject.optInt("lp_down_rule"));
            c7088kM44827vf.m28343po(4);
            c7088kM44827vf.m28337p(jSONObject.optString("id"));
            c7088kM44827vf.m28354qa(jSONObject.optString("source"));
            C7083i c7083i = new C7083i();
            c7083i.m28038dt(jSONObject.optString(C4582g.a.f12055g));
            c7083i.m28043t(jSONObject.optString("name"));
            c7083i.m28036a(strOptString);
            c7088kM44827vf.m28442vf(c7083i);
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("download_config_json");
            if (jSONObjectOptJSONObject3 != null) {
                c7088kM44827vf.m28432vf(new C7063c(jSONObjectOptJSONObject3));
                if (!jSONObjectOptJSONObject3.optBoolean("has_valid_download_url", true)) {
                    c7088kM44827vf.m28268ju(true);
                }
            }
            String strOptString2 = jSONObject.optString("market_url");
            if (!TextUtils.isEmpty(strOptString2)) {
                c7088kM44827vf.m28299mg(strOptString2);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("app_manage_json");
            if (jSONObjectOptJSONObject4 != null) {
                C7119w c7119wMo28259jq = c7088kM44827vf.mo28259jq();
                if (c7119wMo28259jq == null) {
                    c7119wMo28259jq = new C7119w();
                }
                c7119wMo28259jq.m28943vf(jSONObjectOptJSONObject4.optInt("score"));
                c7119wMo28259jq.m28946vf(jSONObjectOptJSONObject4.optJSONArray("creative_tags"));
                c7088kM44827vf.m28460vf(c7119wMo28259jq);
                c7088kM44827vf.m28286lg(jSONObjectOptJSONObject4.toString());
                C7109r c7109rM28385su = c7088kM44827vf.m28385su();
                if (c7109rM28385su == null) {
                    c7109rM28385su = new C7109r();
                }
                c7109rM28385su.m28762vf(jSONObjectOptJSONObject4.optString(C4582g.a.f12064p));
                c7088kM44827vf.m28453vf(c7109rM28385su);
                c7088kM44827vf.m28332ot(jSONObjectOptJSONObject4.optString("desc"));
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("app_manage_type_json");
            if (jSONObjectOptJSONObject5 != null) {
                c7088kM44827vf.m28316n(jSONObjectOptJSONObject5.optInt("app_manage_type"));
            }
            int iOptInt = jSONObject.optInt("live_interaction_type");
            String strOptString3 = jSONObject.optString("live_room_id");
            if (iOptInt > 0 && !TextUtils.isEmpty(strOptString3)) {
                c7088kM44827vf.m28166dg(iOptInt);
                c7088kM44827vf.m28126ab(strOptString3);
            }
            c7088kM44827vf.m28400tc(jSONObject.optInt("ad_type"));
            C7120wh c7120whM28952vf = C7120wh.m28952vf(jSONObject.optJSONObject("wc_miniapp_info"));
            if (c7120whM28952vf != null) {
                c7088kM44827vf.m28461vf(c7120whM28952vf);
            }
            String strOptString4 = jSONObject.optString("quick_app_url");
            if (!TextUtils.isEmpty(strOptString4)) {
                C7083i c7083iMo28284lg = c7088kM44827vf.mo28284lg() != null ? c7088kM44827vf.mo28284lg() : new C7083i();
                c7083iMo28284lg.m28046vf(strOptString4);
                c7088kM44827vf.m28442vf(c7083iMo28284lg);
            }
        } else {
            c7088kM44827vf = C9416vf.m44827vf(c7088k.m28288ll());
        }
        if (!TextUtils.isEmpty(str)) {
            c7088kM44827vf.m28180e(str);
        }
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(MeishuOpenDeepLinkActivity.KEY_DEEP_LINK)) != null) {
            C7065cz c7065cz = new C7065cz();
            if (c7088k.mo28227h() != null) {
                c7065cz.m27673vf(c7088k.mo28227h());
            }
            c7065cz.m27673vf(new C7065cz(jSONObjectOptJSONObject));
            c7088kM44827vf.m28434vf(c7065cz);
        }
        return c7088kM44827vf;
    }

    @Override // com.byazt.lra.InterfaceC8854dt
    /* JADX INFO: renamed from: vf */
    public void mo41232vf(Context context, JSONObject jSONObject, String str, int i, boolean z, boolean z2) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        C7088k c7088kM41218vf = m41218vf(this.f39226vf, jSONObjectOptJSONObject, m41222vf(jSONObjectOptJSONObject, str));
        m41224vf(context, c7088kM41218vf, jSONObjectOptJSONObject, i, z ? C10635y.m51845vf(c7088kM41218vf) : 0, z2);
    }

    /* JADX INFO: renamed from: vf */
    private void m41224vf(Context context, C7088k c7088k, JSONObject jSONObject, int i, int i2, boolean z) {
        if (context == null || c7088k == null || c7088k.mo28284lg() == null || jSONObject == null || this.f39221a == null) {
            return;
        }
        InterfaceC8941t interfaceC8941t = this.f39222dt.get(c7088k.mo28284lg().m28034a());
        if (interfaceC8941t != null) {
            interfaceC8941t.mo41814vf(i2);
            return;
        }
        String strM54552vf = C11136po.m54552vf(i);
        if (TextUtils.isEmpty(strM54552vf)) {
            return;
        }
        InterfaceC8941t interfaceC8941tM41220vf = m41220vf(context, c7088k, jSONObject, strM54552vf);
        interfaceC8941tM41220vf.mo41814vf(i2);
        if (interfaceC8941tM41220vf instanceof C10630i) {
            ((C10630i) interfaceC8941tM41220vf).mo51826w(z);
        }
        this.f39222dt.put(c7088k.mo28284lg().m28034a(), interfaceC8941tM41220vf);
    }

    @Override // com.byazt.lra.InterfaceC8854dt
    /* JADX INFO: renamed from: vf */
    public void mo41233vf(Context context, JSONObject jSONObject, String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        m41223vf(context, m41218vf(this.f39226vf, jSONObjectOptJSONObject, m41222vf(jSONObjectOptJSONObject, str2)), str);
    }

    /* JADX INFO: renamed from: vf */
    private String m41222vf(JSONObject jSONObject, String str) {
        String strOptString = jSONObject != null ? jSONObject.optString("ext") : null;
        return TextUtils.isEmpty(strOptString) ? str : strOptString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    private void m41223vf(Context context, C7088k c7088k, String str) {
        if (context == 0 || c7088k == null) {
            return;
        }
        if (c7088k.mo28284lg() == null) {
            InterfaceC8941t interfaceC8941tM29414a = C7178y.m29414a(context, c7088k, str);
            if (interfaceC8941tM29414a instanceof AbstractC10633vf) {
                ((AbstractC10633vf) interfaceC8941tM29414a).mo51826w(this.f39225t);
                interfaceC8941tM29414a.mo41807dt(this.f39228y);
            }
            interfaceC8941tM29414a.mo41817vf(c7088k, false);
        } else {
            final String strMo28171dt = c7088k.mo28171dt();
            InterfaceC8941t interfaceC8941t = this.f39222dt.get(c7088k.mo28284lg().m28034a());
            if (interfaceC8941t != null) {
                interfaceC8941t.mo41806a(this.f39224mj);
                interfaceC8941t.mo41807dt(this.f39228y);
                if (interfaceC8941t instanceof AbstractC10633vf) {
                    ((AbstractC10633vf) interfaceC8941t).m51827y().m39930vf(this.f39223i);
                } else if (interfaceC8941t instanceof C10631mj) {
                    ((C10631mj) interfaceC8941t).m51793y().m39930vf(this.f39223i);
                }
                interfaceC8941t.mo41817vf(c7088k, false);
                interfaceC8941t.mo41819vf(new InterfaceC8942vf() { // from class: com.byazt.lra.a.1
                    @Override // com.byazt.p521mh.InterfaceC8942vf
                    /* JADX INFO: renamed from: vf */
                    public void mo29633vf() {
                        C8857vf.m41245vf(strMo28171dt);
                    }

                    @Override // com.byazt.p521mh.InterfaceC8942vf
                    /* JADX INFO: renamed from: vf */
                    public void mo29634vf(long j, long j2, String str2, String str3) {
                        C8857vf.m41246vf(strMo28171dt, j, j2);
                    }

                    @Override // com.byazt.p521mh.InterfaceC8942vf
                    /* JADX INFO: renamed from: a */
                    public void mo29631a(long j, long j2, String str2, String str3) {
                        C8857vf.m41242a(strMo28171dt, j, j2);
                    }

                    @Override // com.byazt.p521mh.InterfaceC8942vf
                    /* JADX INFO: renamed from: t */
                    public void mo29632t(long j, long j2, String str2, String str3) {
                        C8857vf.m41244t(strMo28171dt, j, j2);
                    }

                    @Override // com.byazt.p521mh.InterfaceC8942vf
                    /* JADX INFO: renamed from: vf */
                    public void mo29635vf(long j, String str2, String str3) {
                        C8857vf.m41241a(strMo28171dt);
                    }

                    @Override // com.byazt.p521mh.InterfaceC8942vf
                    /* JADX INFO: renamed from: vf */
                    public void mo29636vf(String str2, String str3) {
                        C8857vf.m41243t(strMo28171dt);
                    }
                });
            }
        }
        if (context instanceof InterfaceC7384a) {
            ((InterfaceC7384a) context).mo31124vf(1);
        }
    }

    @Override // com.byazt.lra.InterfaceC8854dt
    /* JADX INFO: renamed from: vf */
    public void mo41235vf(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        m41225vf(m41218vf(this.f39226vf, jSONObjectOptJSONObject, (String) null), jSONObjectOptJSONObject);
    }

    /* JADX INFO: renamed from: vf */
    private void m41225vf(C7088k c7088k, JSONObject jSONObject) {
        if (this.f39221a == null || c7088k == null || c7088k.mo28284lg() == null) {
            return;
        }
        String strM28034a = c7088k.mo28284lg().m28034a();
        if (this.f39222dt.containsKey(strM28034a)) {
            InterfaceC8941t interfaceC8941tRemove = this.f39222dt.remove(strM28034a);
            if (interfaceC8941tRemove != null) {
                try {
                    interfaceC8941tRemove.mo41811t();
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("message", "success");
            jSONObject2.put("status", "unsubscribed");
            jSONObject2.put("appad", jSONObject);
            this.f39221a.mo41240a("app_ad_event", jSONObject2);
        }
    }

    @Override // com.byazt.lra.InterfaceC8854dt
    /* JADX INFO: renamed from: a */
    public void mo41227a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || this.f39221a == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        InterfaceC8941t interfaceC8941t = this.f39222dt.get(m41218vf(this.f39226vf, jSONObjectOptJSONObject, (String) null).mo28284lg().m28034a());
        if (interfaceC8941t != null) {
            interfaceC8941t.mo41809i();
        }
    }

    @Override // com.byazt.lra.InterfaceC8854dt
    /* JADX INFO: renamed from: vf */
    public void mo41236vf(boolean z) {
        this.f39223i = z;
    }

    @Override // com.byazt.lra.InterfaceC8854dt
    /* JADX INFO: renamed from: vf */
    public void mo41234vf(String str, boolean z) {
        InterfaceC8941t interfaceC8941t;
        if (TextUtils.isEmpty(str) || (interfaceC8941t = this.f39222dt.get(str)) == null) {
            return;
        }
        interfaceC8941t.mo41822vf(z);
    }

    @Override // com.byazt.lra.InterfaceC8854dt
    /* JADX INFO: renamed from: a */
    public void mo41228a(boolean z) {
        this.f39224mj = z;
    }

    @Override // com.byazt.lra.InterfaceC8854dt
    /* JADX INFO: renamed from: t */
    public void mo41230t(boolean z) {
        this.f39228y = z;
    }

    /* JADX INFO: renamed from: vf */
    private InterfaceC8941t m41220vf(Context context, C7088k c7088k, final JSONObject jSONObject, String str) {
        InterfaceC8941t interfaceC8941tM29414a = C7178y.m29414a(context, c7088k, str);
        if (interfaceC8941tM29414a instanceof AbstractC10633vf) {
            ((AbstractC10633vf) interfaceC8941tM29414a).mo51826w(this.f39225t);
        }
        final String strMo28171dt = c7088k.mo28171dt();
        interfaceC8941tM29414a.mo41819vf(new InterfaceC8942vf() { // from class: com.byazt.lra.a.2
            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29633vf() {
                C8857vf.m41245vf(strMo28171dt);
                m41237vf("status", "idle");
                if (C8853a.this.f39227w == null) {
                    return;
                }
                C8853a.this.f39227w.mo29633vf();
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29634vf(long j, long j2, String str2, String str3) {
                C8857vf.m41246vf(strMo28171dt, j, j2);
                m41237vf("status", "download_active", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j2));
                if (C8853a.this.f39227w == null) {
                    return;
                }
                C8853a.this.f39227w.mo29634vf(j, j2, str2, str3);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: a */
            public void mo29631a(long j, long j2, String str2, String str3) {
                C8857vf.m41242a(strMo28171dt, j, j2);
                m41237vf("status", "download_paused", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j2));
                if (C8853a.this.f39227w == null) {
                    return;
                }
                C8853a.this.f39227w.mo29631a(j, j2, str2, str3);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: t */
            public void mo29632t(long j, long j2, String str2, String str3) {
                C8857vf.m41244t(strMo28171dt, j, j2);
                m41237vf("status", "download_failed", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j2));
                if (C8853a.this.f39227w == null) {
                    return;
                }
                C8853a.this.f39227w.mo29632t(j, j2, str2, str3);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29635vf(long j, String str2, String str3) {
                C8857vf.m41241a(strMo28171dt);
                m41237vf("status", "download_finished", "total_bytes", String.valueOf(j), "current_bytes", String.valueOf(j));
                if (C8853a.this.f39227w == null) {
                    return;
                }
                C8853a.this.f39227w.mo29635vf(j, str2, str3);
            }

            @Override // com.byazt.p521mh.InterfaceC8942vf
            /* JADX INFO: renamed from: vf */
            public void mo29636vf(String str2, String str3) {
                C8857vf.m41243t(strMo28171dt);
                m41237vf("status", "installed");
                if (C8853a.this.f39227w == null) {
                    return;
                }
                C8853a.this.f39227w.mo29636vf(str2, str3);
            }

            /* JADX INFO: renamed from: vf */
            private void m41237vf(String... strArr) {
                if (strArr == null || strArr.length % 2 != 0) {
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("message", "success");
                    jSONObject2.put("appad", jSONObject);
                    for (int i = 0; i < strArr.length; i += 2) {
                        jSONObject2.put(strArr[i], strArr[i + 1]);
                    }
                    C8853a.this.f39221a.mo41240a("app_ad_event", jSONObject2);
                } catch (JSONException unused) {
                }
            }
        });
        return interfaceC8941tM29414a;
    }

    /* JADX INFO: renamed from: com.byazt.lra.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 496, 108})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static ConcurrentHashMap<String, JSONObject> f39234vf = new ConcurrentHashMap<>();

        /* JADX INFO: renamed from: vf */
        public static synchronized JSONObject m41238vf(String str) {
            if (TextUtils.isEmpty(str)) {
                return new JSONObject();
            }
            ConcurrentHashMap<String, JSONObject> concurrentHashMap = f39234vf;
            if (concurrentHashMap == null) {
                return new JSONObject();
            }
            JSONObject jSONObject = concurrentHashMap.get(str);
            if (jSONObject != null) {
                return jSONObject;
            }
            return new JSONObject();
        }

        /* JADX INFO: renamed from: vf */
        public static synchronized void m41239vf(String str, int i, int i2) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (f39234vf == null) {
                    f39234vf = new ConcurrentHashMap<>();
                }
                JSONObject jSONObject = f39234vf.get(str);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                    f39234vf.put(str, jSONObject);
                }
                try {
                    jSONObject.put(UpdateKey.MARKET_DLD_STATUS, i);
                    jSONObject.put("downloadProcessRate", i2);
                    jSONObject.put("code", 0);
                    jSONObject.put("codeMsg", "get ad_down_load_id success");
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
