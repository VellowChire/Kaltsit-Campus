package com.kwad.sdk.p1157k.p1158a;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15584bj;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.k.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15375b extends C15131a implements InterfaceC14555b {
    public int bmt;
    public int bmu;
    public int bmv;

    public C15375b(int i, int i2, int i3) {
        this.bmt = i;
        this.bmu = i2;
        this.bmv = i3;
    }

    /* JADX INFO: renamed from: TB */
    public static synchronized C15375b m70168TB() {
        if (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70129FH()) {
            return null;
        }
        return C15584bj.m71147TB();
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        m70169a(this, jSONObject);
        super.afterParseJson(jSONObject);
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        return m70170b(this, new JSONObject());
    }

    /* JADX INFO: renamed from: a */
    private static void m70169a(C15375b c15375b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15375b.bmt = jSONObject.optInt("cellId", -1);
        c15375b.bmu = jSONObject.optInt("lac", -1);
        c15375b.bmv = jSONObject.optInt("bsss", -1);
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m70170b(C15375b c15375b, JSONObject jSONObject) {
        C15548ac.putValue(jSONObject, "cellId", c15375b.bmt);
        C15548ac.putValue(jSONObject, "lac", c15375b.bmu);
        C15548ac.putValue(jSONObject, "bsss", c15375b.bmv);
        return jSONObject;
    }
}
