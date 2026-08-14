package com.smartdigimkt.p1442y4;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.y4.t */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19256t implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f71027a = "fail";

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f71028b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f71029c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f71030d;

    public RunnableC19256t(String str, String str2, String str3) {
        this.f71028b = str;
        this.f71029c = str2;
        this.f71030d = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", "strategy");
            jSONObject.put("result", this.f71027a);
            jSONObject.put("placementId", this.f71028b);
            jSONObject.put("adtype", this.f71029c);
            jSONObject.put(MediationConstant.KEY_ERROR_MSG, this.f71030d);
            String string = jSONObject.toString();
            if (TextUtils.equals("fail", this.f71027a)) {
                AbstractC19259w.m78358a(1, "sdm_sdk", string);
            } else {
                AbstractC19259w.m78358a(0, "sdm_sdk", string);
            }
        } catch (Throwable unused) {
        }
    }
}
