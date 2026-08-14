package com.smartdigimkt.p1424v4;

import com.smartdigimkt.p1442y4.AbstractC19261y;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.v4.r */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19125r implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ JSONObject f70443a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f70444b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19126s f70445c;

    public RunnableC19125r(C19126s c19126s, JSONObject jSONObject, String str) {
        this.f70445c = c19126s;
        this.f70443a = jSONObject;
        this.f70444b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject = this.f70443a;
        String string = jSONObject == null ? "" : jSONObject.toString();
        AbstractC19261y.m78365a(this.f70445c.f70446a, "sdm_adx_rp_sdk", this.f70444b + "_PL_SY", string);
    }
}
