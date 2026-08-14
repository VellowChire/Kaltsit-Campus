package com.byazt.p820zq;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4592q;
import com.byazt.p505ln.C8826qa;
import com.byazt.p538nc.C9111g;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.xlh.InterfaceC10751t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zq.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1247, 71})
public class C11171dt implements InterfaceC11174t<C9111g> {

    /* JADX INFO: renamed from: vf */
    public Context f51242vf;

    public C11171dt(Context context) {
        if (context != null) {
            this.f51242vf = context.getApplicationContext();
        }
    }

    @Override // com.byazt.p820zq.InterfaceC11172i
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public synchronized void mo54834a(C9111g c9111g) {
        try {
            if (this.f51242vf != null && c9111g != null) {
                InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(null, "gm_pacing_" + c9111g.m42741a());
                String strM42742dt = c9111g.m42742dt();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("unity_id", c9111g.m42742dt());
                    if (!c9111g.m42746vf()) {
                        jSONObject.put("waterfall_show_rules_version", c9111g.m42743i());
                        jSONObject.put("adn_rit_show_rules_version", c9111g.m42747w());
                    }
                    jSONObject.put("timing_mode", c9111g.m42744mj());
                    StringBuilder sb = new StringBuilder();
                    sb.append(c9111g.m42759g());
                    jSONObject.put("show_pacing", sb.toString());
                    jSONObject.put("show_pacing_rule_id", c9111g.m42758fo());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(c9111g.m42762z());
                    jSONObject.put(C4592q.a.f12179i, sb2.toString());
                    interfaceC10751tM52709vf.put(strM42742dt, jSONObject.toString());
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.p820zq.InterfaceC11172i
    public synchronized C9111g query(String str) {
        if (str.contains("_")) {
            throw new RuntimeException(" has slotId");
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m54836vf(C10726dt.m52709vf(null, "gm_pacing_".concat(str)).getString(str, ""), false);
    }

    @Override // com.byazt.p820zq.InterfaceC11172i
    public synchronized C9111g query(String str, String str2) {
        if (str.contains("_")) {
            throw new RuntimeException(" has slotId");
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m54836vf(C10726dt.m52709vf(null, "gm_pacing_".concat(str)).getString(str + "_" + str2, ""), true);
    }

    /* JADX INFO: renamed from: vf */
    private C9111g m54836vf(String str, boolean z) {
        String str2;
        String string;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String[] strArrSplit = jSONObject.getString("unity_id").split("_");
            String str3 = strArrSplit.length > 0 ? strArrSplit[0] : "";
            String str4 = strArrSplit.length > 1 ? strArrSplit[1] : "";
            if (z) {
                str2 = "";
                string = str2;
            } else {
                String string2 = jSONObject.getString("waterfall_show_rules_version");
                string = jSONObject.getString("adn_rit_show_rules_version");
                str2 = string2;
            }
            return new C9111g(str3, str4, str2, string, jSONObject.getInt("timing_mode"), jSONObject.getString("show_pacing"), jSONObject.getString("show_pacing_rule_id"), jSONObject.getString(C4592q.a.f12179i));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p820zq.InterfaceC11172i
    public synchronized void delete(String str) {
        if (str.contains("_")) {
            throw new RuntimeException(" has slotId");
        }
        if (this.f51242vf != null && !TextUtils.isEmpty(str)) {
            C10726dt.m52709vf(null, "gm_pacing_".concat(str)).remove(str);
        }
    }

    @Override // com.byazt.p820zq.InterfaceC11172i
    public synchronized void delete(String str, String str2) {
        if (str.contains("_")) {
            throw new RuntimeException(" has slotId");
        }
        if (this.f51242vf != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            C10726dt.m52709vf(null, "gm_pacing_".concat(str)).remove(str + "_" + str2);
        }
    }

    @Override // com.byazt.p820zq.InterfaceC11174t
    /* JADX INFO: renamed from: vf */
    public synchronized void mo54838vf(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C9111g c9111gQuery = query(str);
        if (c9111gQuery != null) {
            c9111gQuery.m42761vf(j);
            mo54834a(c9111gQuery);
        }
    }

    @Override // com.byazt.p820zq.InterfaceC11174t
    /* JADX INFO: renamed from: vf */
    public synchronized void mo54839vf(String str, String str2, long j) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            C9111g c9111gQuery = query(str, str2);
            if (c9111gQuery != null) {
                c9111gQuery.m42761vf(j);
                mo54834a(c9111gQuery);
            }
        }
    }
}
