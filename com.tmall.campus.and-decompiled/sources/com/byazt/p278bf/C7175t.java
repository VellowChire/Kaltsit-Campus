package com.byazt.p278bf;

import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bf.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 583, 15})
public class C7175t {

    /* JADX INFO: renamed from: vf */
    public JSONObject f29970vf;

    public C7175t(JSONObject jSONObject) {
        this.f29970vf = jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m29405vf() {
        JSONObject jSONObject = this.f29970vf;
        return jSONObject == null || jSONObject.optInt("enable_install_notification", 1) == 1;
    }

    /* JADX INFO: renamed from: a */
    public boolean m29400a() {
        JSONObject jSONObject = this.f29970vf;
        return jSONObject == null || jSONObject.optInt("enable_active_notification", 1) == 1;
    }

    /* JADX INFO: renamed from: t */
    public boolean m29404t() {
        JSONObject jSONObject = this.f29970vf;
        return jSONObject != null && jSONObject.optInt("enable_install_interface", 0) == 1;
    }

    /* JADX INFO: renamed from: dt */
    public long m29401dt() {
        JSONObject jSONObject = this.f29970vf;
        if (jSONObject == null) {
            return 300L;
        }
        return jSONObject.optLong("uninstall_delay", 300L);
    }

    /* JADX INFO: renamed from: i */
    public long m29402i() {
        JSONObject jSONObject = this.f29970vf;
        if (jSONObject == null) {
            return 1800L;
        }
        return jSONObject.optLong("notification_internal", 1800L);
    }

    /* JADX INFO: renamed from: w */
    public int m29406w() {
        JSONObject jSONObject = this.f29970vf;
        if (jSONObject == null) {
            return 1;
        }
        return jSONObject.optInt("max_notification", 1);
    }

    /* JADX INFO: renamed from: mj */
    public int m29403mj() {
        JSONObject jSONObject = this.f29970vf;
        if (jSONObject == null) {
            return 1;
        }
        return jSONObject.optInt("max_interface", 1);
    }
}
