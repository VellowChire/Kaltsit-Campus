package com.smartdigimkt.p1442y4;

import android.util.Log;
import com.smartdigimkt.p1440y2.C19229g;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.y4.u */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19257u implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f71031a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f71032b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f71033c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f71034d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f71035e;

    public RunnableC19257u(String str, String str2, String str3, String str4, String str5) {
        this.f71031a = str;
        this.f71032b = str2;
        this.f71033c = str3;
        this.f71034d = str4;
        this.f71035e = str5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("placementId", this.f71031a);
            jSONObject.put("adtype", this.f71032b);
            jSONObject.put("api", this.f71033c);
            jSONObject.put("result", this.f71034d);
            jSONObject.put("reason", this.f71035e);
            Log.i("sdm_sdk".concat(C19229g.m78213f().m78230j() ? "(DebuggerMode)" : ""), jSONObject.toString());
        } catch (Throwable unused) {
        }
    }
}
