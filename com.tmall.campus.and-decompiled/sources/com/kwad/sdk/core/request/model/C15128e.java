package com.kwad.sdk.core.request.model;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.network.InterfaceC15095k;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.request.model.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15128e implements InterfaceC14555b {
    private InterfaceC14555b aXr;

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
    }

    /* JADX INFO: renamed from: Nv */
    public static C15128e m68765Nv() {
        C15128e c15128e = new C15128e();
        try {
            c15128e.aXr = ((InterfaceC15095k) ServiceProvider.get(InterfaceC15095k.class)).mo68667Fp();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return c15128e;
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.m70816a(jSONObject, "modeInfo", this.aXr);
        return jSONObject;
    }
}
