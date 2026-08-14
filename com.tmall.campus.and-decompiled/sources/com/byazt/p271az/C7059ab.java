package com.byazt.p271az;

import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.ab */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 1722})
public class C7059ab {

    /* JADX INFO: renamed from: a */
    public String f28796a;

    /* JADX INFO: renamed from: dt */
    public String f28797dt;

    /* JADX INFO: renamed from: i */
    public String f28798i;

    /* JADX INFO: renamed from: t */
    public String f28799t;

    /* JADX INFO: renamed from: vf */
    public String f28800vf;

    /* JADX INFO: renamed from: w */
    public long f28801w;

    public C7059ab() {
    }

    public C7059ab(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        m27587vf(jSONObject.optString("reward_live_deep_link_user_id"));
        m27582i(jSONObject.optString("reward_live_deep_link_request_id"));
        m27578a(jSONObject.optString("reward_live_deep_link_room_id"));
        m27584t(jSONObject.optString("reawrd_live_short_touch_params"));
        m27580dt(jSONObject.optString("reawrd_live_extra_pangle_scheme_params"));
        m27586vf(jSONObject.optLong("reward_live_last_time"));
    }

    /* JADX INFO: renamed from: vf */
    public String m27585vf() {
        return this.f28796a;
    }

    /* JADX INFO: renamed from: vf */
    public void m27587vf(String str) {
        this.f28796a = str;
    }

    /* JADX INFO: renamed from: a */
    public String m27577a() {
        return this.f28799t;
    }

    /* JADX INFO: renamed from: a */
    public void m27578a(String str) {
        this.f28799t = str;
    }

    /* JADX INFO: renamed from: t */
    public String m27583t() {
        return this.f28797dt;
    }

    /* JADX INFO: renamed from: t */
    public void m27584t(String str) {
        this.f28797dt = str;
    }

    /* JADX INFO: renamed from: dt */
    public String m27579dt() {
        return this.f28798i;
    }

    /* JADX INFO: renamed from: dt */
    public void m27580dt(String str) {
        this.f28798i = str;
    }

    /* JADX INFO: renamed from: i */
    public long m27581i() {
        return this.f28801w;
    }

    /* JADX INFO: renamed from: vf */
    public void m27586vf(long j) {
        this.f28801w = j;
    }

    /* JADX INFO: renamed from: w */
    public String m27588w() {
        return this.f28800vf;
    }

    /* JADX INFO: renamed from: i */
    public void m27582i(String str) {
        this.f28800vf = str;
    }
}
