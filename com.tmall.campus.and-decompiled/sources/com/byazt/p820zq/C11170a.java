package com.byazt.p820zq;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p538nc.C9116mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.xlh.InterfaceC10751t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zq.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1247, 63})
public class C11170a implements InterfaceC11175vf<C9116mj> {

    /* JADX INFO: renamed from: vf */
    public Context f51241vf;

    public C11170a(Context context) {
        if (context != null) {
            this.f51241vf = context.getApplicationContext();
        }
    }

    @Override // com.byazt.p820zq.InterfaceC11172i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public synchronized void mo54834a(C9116mj c9116mj) {
        if (this.f51241vf != null && c9116mj != null) {
            InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(null, "gm_freqctl_" + c9116mj.m42741a());
            String strM42742dt = c9116mj.m42742dt();
            JSONObject jSONObjectM54832vf = m54832vf(c9116mj, true);
            if (jSONObjectM54832vf != null) {
                interfaceC10751tM52709vf.put(strM42742dt, jSONObjectM54832vf.toString());
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m54832vf(C9116mj c9116mj, boolean z) {
        if (c9116mj == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unity_id", c9116mj.m42742dt());
            if (c9116mj.m42746vf()) {
                jSONObject.put("adn_rit_show_rules_version", c9116mj.m42747w());
            } else {
                jSONObject.put("waterfall_show_rules_version", c9116mj.m42743i());
            }
            jSONObject.put("timing_mode", c9116mj.m42744mj());
            jSONObject.put("show_freqctl_rules", z ? c9116mj.m42812g() : c9116mj.m42811fo());
            return jSONObject;
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p820zq.InterfaceC11172i
    public synchronized C9116mj query(String str) {
        if (this.f51241vf == null) {
            return null;
        }
        return m54831vf(C10726dt.m52709vf(null, "gm_freqctl_".concat(String.valueOf(str))).getString(str, ""), false);
    }

    @Override // com.byazt.p820zq.InterfaceC11172i
    public synchronized C9116mj query(String str, String str2) {
        if (this.f51241vf == null) {
            return null;
        }
        return m54831vf(C10726dt.m52709vf(null, "gm_freqctl_".concat(String.valueOf(str))).getString(str + "_" + str2, ""), true);
    }

    /* JADX INFO: renamed from: vf */
    private C9116mj m54831vf(String str, boolean z) {
        String string;
        String string2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String[] strArrSplit = jSONObject.getString("unity_id").split("_");
            String str2 = strArrSplit.length > 0 ? strArrSplit[0] : "";
            String str3 = strArrSplit.length > 1 ? strArrSplit[1] : "";
            if (z) {
                string2 = jSONObject.getString("adn_rit_show_rules_version");
                string = "";
            } else {
                string = jSONObject.getString("waterfall_show_rules_version");
                string2 = "";
            }
            return new C9116mj(str2, str3, string, string2, jSONObject.getInt("timing_mode"), jSONObject.getString("show_freqctl_rules"));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p820zq.InterfaceC11172i
    public synchronized void delete(String str) {
        if (this.f51241vf != null && !TextUtils.isEmpty(str)) {
            C10726dt.m52709vf(null, "gm_freqctl_".concat(String.valueOf(str))).remove(str);
        }
    }

    @Override // com.byazt.p820zq.InterfaceC11172i
    public synchronized void delete(String str, String str2) {
        if (this.f51241vf != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            C10726dt.m52709vf(null, "gm_freqctl_".concat(String.valueOf(str))).remove(str + "_" + str2);
        }
    }

    @Override // com.byazt.p820zq.InterfaceC11175vf
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized void mo54835vf(C9116mj c9116mj) {
        if (c9116mj != null) {
            m54830t(c9116mj);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m54830t(C9116mj c9116mj) {
        if (this.f51241vf == null || c9116mj == null) {
            return;
        }
        InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(null, "gm_freqctl_" + c9116mj.m42741a());
        JSONObject jSONObjectM54832vf = m54832vf(c9116mj, false);
        if (jSONObjectM54832vf != null) {
            interfaceC10751tM52709vf.put(c9116mj.m42742dt(), jSONObjectM54832vf.toString());
        }
    }
}
