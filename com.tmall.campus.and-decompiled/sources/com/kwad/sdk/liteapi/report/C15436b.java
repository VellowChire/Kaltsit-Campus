package com.kwad.sdk.liteapi.report;

import android.os.Build;
import com.kwad.sdk.liteapi.LiteApiLogger;
import com.kwad.sdk.liteapi.LiteOAIDHelper;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.liteapi.report.b */
/* JADX INFO: loaded from: classes5.dex */
final class C15436b {

    /* JADX INFO: renamed from: Np */
    public String f59689Np;

    /* JADX INFO: renamed from: Nq */
    public String f59690Nq;

    /* JADX INFO: renamed from: Nr */
    public String f59691Nr;
    public String aRa;
    public String aWZ;
    public int aqw;
    public int aqy;
    public String aqz;

    /* JADX INFO: renamed from: RI */
    public static C15436b m70233RI() {
        C15436b c15436b = new C15436b();
        try {
            c15436b.aRa = LiteOAIDHelper.obtainCurrent();
            c15436b.aqy = Build.VERSION.SDK_INT;
            c15436b.f59691Nr = Build.VERSION.RELEASE;
            c15436b.aqw = 1;
            c15436b.aqz = Locale.getDefault().getLanguage();
            c15436b.aWZ = Build.MANUFACTURER;
            c15436b.f59689Np = Build.MODEL;
            c15436b.f59690Nq = Build.BRAND;
        } catch (Throwable unused) {
        }
        return c15436b;
    }

    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("oaid", this.aRa);
        } catch (JSONException e) {
            LiteApiLogger.printStackTrace(e);
        }
        return jSONObject;
    }
}
