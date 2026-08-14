package com.smartdigimkt.p1442y4;

import android.text.TextUtils;
import com.smartdigimkt.p1430w4.C19186f;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.y4.s */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19255s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f71023a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f71024b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f71025c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19186f f71026d;

    public RunnableC19255s(String str, String str2, String str3, C19186f c19186f) {
        this.f71023a = str;
        this.f71024b = str2;
        this.f71025c = str3;
        this.f71026d = c19186f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", "bidding");
            jSONObject.put("result", this.f71023a);
            jSONObject.put("placementId", this.f71024b);
            jSONObject.put("adtype", this.f71025c);
            jSONObject.put("adsourceId", this.f71026d.f70741k);
            jSONObject.put("networkFirmId", this.f71026d.f70732b);
            jSONObject.put("content", this.f71026d.f70734d);
            jSONObject.put("msg", this.f71026d.f70739i);
            String string = jSONObject.toString();
            if (TextUtils.equals("fail", this.f71023a)) {
                AbstractC19259w.m78358a(1, "sdm_sdk", string);
            } else {
                AbstractC19259w.m78358a(0, "sdm_sdk", string);
            }
        } catch (Throwable unused) {
        }
    }
}
