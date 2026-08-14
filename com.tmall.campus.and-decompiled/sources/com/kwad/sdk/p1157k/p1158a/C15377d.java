package com.kwad.sdk.p1157k.p1158a;

import android.content.Context;
import android.provider.Settings;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.k.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15377d extends C15131a implements InterfaceC14555b {
    public int bmw = 0;
    public int bmx = 0;
    public int bmy = 0;
    public int bmz = 0;
    public int bmA = 0;
    public int bmB = 0;
    public int bmC = 0;

    /* JADX INFO: renamed from: cr */
    private static int m70174cr(boolean z) {
        return z ? 1 : 2;
    }

    public C15377d(Context context) {
        if (context != null) {
            try {
                m70173co(Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: cl */
    public final void m70175cl(boolean z) {
        this.bmw = m70174cr(z);
    }

    /* JADX INFO: renamed from: cm */
    public final void m70176cm(boolean z) {
        this.bmx = m70174cr(z);
    }

    /* JADX INFO: renamed from: cn */
    public final void m70177cn(boolean z) {
        this.bmy = m70174cr(z);
    }

    /* JADX INFO: renamed from: co */
    private void m70173co(boolean z) {
        this.bmA = m70174cr(z);
    }

    /* JADX INFO: renamed from: cp */
    public final void m70178cp(boolean z) {
        this.bmB = m70174cr(z);
    }

    /* JADX INFO: renamed from: cq */
    public final void m70179cq(boolean z) {
        this.bmC = m70174cr(z);
    }

    /* JADX INFO: renamed from: a */
    private static void m70171a(C15377d c15377d, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15377d.bmw = jSONObject.optInt("isRoot");
        c15377d.bmx = jSONObject.optInt("isXPosed");
        c15377d.bmy = jSONObject.optInt("isFrameworkHooked");
        c15377d.bmz = jSONObject.optInt("isVirtual");
        c15377d.bmA = jSONObject.optInt("isAdbEnabled");
        c15377d.bmB = jSONObject.optInt("isEmulator");
        c15377d.bmC = jSONObject.optInt("isGroupControl");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m70172b(C15377d c15377d, JSONObject jSONObject) {
        C15548ac.putValue(jSONObject, "isRoot", c15377d.bmw);
        C15548ac.putValue(jSONObject, "isXPosed", c15377d.bmx);
        C15548ac.putValue(jSONObject, "isFrameworkHooked", c15377d.bmy);
        C15548ac.putValue(jSONObject, "isVirtual", c15377d.bmz);
        C15548ac.putValue(jSONObject, "isAdbEnabled", c15377d.bmA);
        C15548ac.putValue(jSONObject, "isEmulator", c15377d.bmB);
        C15548ac.putValue(jSONObject, "isGroupControl", c15377d.bmC);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        m70171a(this, jSONObject);
        afterParseJson(jSONObject);
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObjectM70172b = m70172b(this, new JSONObject());
        afterToJson(jSONObjectM70172b);
        return jSONObjectM70172b;
    }
}
