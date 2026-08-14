package com.byazt.p576oz;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p622rc.C9715t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.byazt.oz.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 848, 63})
public class C9423a extends AbstractC9427vf {

    /* JADX INFO: renamed from: dt */
    public static volatile C9423a f42068dt;

    /* JADX INFO: renamed from: t */
    public final Map<String, String> f42069t;

    private C9423a() {
        super("gm_label_v_v_s_3");
        this.f42069t = new ConcurrentHashMap();
        m45030a();
    }

    /* JADX INFO: renamed from: dt */
    public static C9423a m44984dt() {
        if (f42068dt == null) {
            synchronized (C9423a.class) {
                try {
                    if (f42068dt == null) {
                        f42068dt = new C9423a();
                    }
                } finally {
                }
            }
        }
        return f42068dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m44989vf(String str, int i, double d) {
        if (!C8155a.m36855a().m41539xp() || TextUtils.isEmpty(str)) {
            return;
        }
        m45035vf(3, str, i, d);
    }

    @Override // com.byazt.p576oz.AbstractC9427vf
    /* JADX INFO: renamed from: vf */
    public void mo44991vf(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        C8651a.m40000a("DynamicLabelValueManagerAbs", "readCacheFromSp-SP_NAME_V3，cpmKey:" + str + "，type_value_timestamp:" + str2);
        if (str.startsWith("cpm_key_")) {
            this.f42069t.put(str, str2);
        }
    }

    @Override // com.byazt.p576oz.AbstractC9427vf
    /* JADX INFO: renamed from: vf */
    public Map<String, String> mo44987vf() {
        return this.f42069t;
    }

    @Override // com.byazt.p576oz.AbstractC9427vf
    /* JADX INFO: renamed from: vf */
    public void mo44990vf(String str, int i, String str2) {
        if (i == 3) {
            this.f42069t.put(str, str2);
        }
    }

    @Override // com.byazt.p576oz.AbstractC9427vf
    /* JADX INFO: renamed from: a */
    public boolean mo44985a(String str, JSONObject jSONObject, Map<String, Object> map) {
        try {
            Object obj = map.get("user_label_value");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put(str, jSONObject2);
            jSONObject2.putOpt("label_info", mo44988vf(obj != null ? (C9715t) obj : null));
            jSONObject2.putOpt("ecpm_ttl", Integer.valueOf(C8155a.m36855a().m41513tc()));
            jSONObject2.putOpt(C4576a.a.f12003o, map.get(C4576a.a.f12003o));
            jSONObject2.putOpt("group_type", map.get("group_type"));
            jSONObject2.putOpt("rule_in_use", map.get("rule_in_use"));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("ecpm", map.get("ecpm"));
            jSONObject3.putOpt("timestamp", String.valueOf(System.currentTimeMillis()));
            jSONObject2.putOpt("ecpm_info", jSONObject3);
            jSONObject2.putOpt("refresh_time", map.get("refresh_time"));
            return true;
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: t */
    public void m44986t(String str, JSONObject jSONObject, Map<String, Object> map) {
        if (!C8155a.m36855a().m41539xp() || TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        try {
            jSONObject.putOpt(C4576a.a.f12003o, map.get(C4576a.a.f12003o));
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p576oz.AbstractC9427vf
    /* JADX INFO: renamed from: vf */
    public JSONObject mo44988vf(C9715t c9715t) {
        try {
            JSONObject jSONObject = new JSONObject();
            String strM46771dt = BiddingConst.ADN_ID.OTHER;
            jSONObject.putOpt("label_name", c9715t != null ? c9715t.m46774vf() : BiddingConst.ADN_ID.OTHER);
            jSONObject.putOpt("label_id", c9715t != null ? Integer.valueOf(c9715t.m46773t()) : BiddingConst.ADN_ID.OTHER);
            if (c9715t != null) {
                strM46771dt = c9715t.m46771dt();
            }
            jSONObject.putOpt("label_version", strM46771dt);
            return jSONObject;
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }
}
