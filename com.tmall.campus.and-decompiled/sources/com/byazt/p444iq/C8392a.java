package com.byazt.p444iq;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p120g.C4598c;
import com.byakv.p250z.TTEncryptUtils;
import com.byazt.p600qa.C9552ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p694uc.C10200vf;
import com.byazt.p775xr.C10823vf;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.iq.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 776, 63})
public class C8392a {

    /* JADX INFO: renamed from: vf */
    public final C10200vf f36947vf;

    /* JADX INFO: renamed from: a */
    public long f36942a = 5000;

    /* JADX INFO: renamed from: t */
    public long f36946t = C4598c.f12292a;

    /* JADX INFO: renamed from: dt */
    public final Map<String, JSONObject> f36943dt = new HashMap();

    /* JADX INFO: renamed from: i */
    public final Map<String, JSONObject> f36944i = new HashMap();

    /* JADX INFO: renamed from: w */
    public String f36948w = "";

    /* JADX INFO: renamed from: mj */
    public final ReentrantLock f36945mj = new ReentrantLock();

    public C8392a(Context context, C10200vf c10200vf) {
        this.f36947vf = c10200vf;
        m38429a(C9552ju.m45792a(context).getString("d_data", ""));
    }

    /* JADX INFO: renamed from: t */
    private boolean m38430t(JSONObject jSONObject) {
        if (jSONObject.optString("message", "").equals(AtomString.ATOM_ok)) {
            return true;
        }
        C10823vf.m52894vf("__kite", "error response");
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private void m38431vf(String str) {
        this.f36947vf.m49826a("d_data", str);
        this.f36947vf.m49828vf("d_data", str);
    }

    /* JADX INFO: renamed from: a */
    private void m38429a(String str) {
        if (!this.f36943dt.isEmpty() && !this.f36944i.isEmpty()) {
            C10823vf.m52891t("__kite", " map is empty");
            return;
        }
        byte[] bArrClientUnpackedBase64 = TTEncryptUtils.clientUnpackedBase64(str);
        if (bArrClientUnpackedBase64 == null || bArrClientUnpackedBase64.length == 0) {
            C10823vf.m52891t("__kite", "parse is null");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArrClientUnpackedBase64));
            if (C10823vf.m52889a()) {
                C10823vf.m52894vf("__kite", " data:".concat(String.valueOf(jSONObject)));
            }
            this.f36948w = jSONObject.optString("version", "");
            m38432vf(jSONObject, ProtocolConst.KEY_FIELDS, this.f36943dt);
            int iOptInt = jSONObject.optInt("delay_sec", 0);
            if (iOptInt > 0) {
                this.f36942a = ((long) iOptInt) * 1000;
            }
            int iOptInt2 = jSONObject.optInt("dtrait_mem_ttl_sec", 0);
            if (iOptInt2 > 0) {
                this.f36946t = ((long) iOptInt2) * 1000;
            }
            m38432vf(jSONObject, "dtrait_fields", this.f36944i);
            if (C10823vf.m52889a()) {
                C10823vf.m52893vf("__kite" + String.format("parseConfigFields# fields: status_collect delay time:%s, dtraitExpireTime:%s", Long.valueOf(this.f36942a), Long.valueOf(this.f36946t)));
            }
        } catch (Exception e) {
            C10823vf.m52887a("__kiteparseConfigFields# error: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m38432vf(JSONObject jSONObject, String str, Map<String, JSONObject> map) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i);
            map.put(jSONObject2.optString("name"), jSONObject2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m38437vf(JSONObject jSONObject) {
        this.f36945mj.lock();
        try {
            try {
                if (!m38430t(jSONObject)) {
                    C10823vf.m52891t("__kite", "invalid response");
                } else {
                    String strOptString = jSONObject.optString("data");
                    if (TextUtils.isEmpty(strOptString)) {
                        C10823vf.m52891t("__kite", "response is empty");
                    } else {
                        m38431vf(strOptString);
                        m38429a(strOptString);
                        if (C10823vf.m52889a()) {
                            C10823vf.m52893vf("__kiteconfig parse success");
                        }
                    }
                }
            } catch (Exception e) {
                C10823vf.m52887a("__kiteerror" + e.getMessage());
            }
        } finally {
            this.f36945mj.unlock();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38434a(JSONObject jSONObject) {
        try {
            if (m38430t(jSONObject)) {
                String strOptString = jSONObject.optString("data");
                if (TextUtils.isEmpty(strOptString)) {
                    C10823vf.m52894vf("__kite", "data is null");
                    return;
                }
                m38431vf(strOptString);
                m38429a(strOptString);
                C10823vf.m52893vf("__kitesuccess");
            }
        } catch (Exception e) {
            C10823vf.m52887a("__kiteerror " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, JSONObject> m38436vf() {
        return this.f36943dt;
    }

    /* JADX INFO: renamed from: a */
    public String m38433a() {
        return this.f36948w;
    }

    /* JADX INFO: renamed from: t */
    public long m38435t() {
        return this.f36942a;
    }
}
