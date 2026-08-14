package com.kwad.sdk.core.request.model;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.internal.api.C15367a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.p1173d.C15616a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.request.model.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15126c implements InterfaceC14555b {
    private static C15126c aXn;
    private double latitude;
    private double longitude;
    private int type;

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "latitude", this.latitude);
        C15548ac.putValue(jSONObject, "longitude", this.longitude);
        C15548ac.putValue(jSONObject, "type", this.type);
        return jSONObject;
    }

    /* JADX INFO: renamed from: Ns */
    public static C15126c m68762Ns() {
        C15367a c15367a;
        C15126c c15126c = aXn;
        if (c15126c != null) {
            return c15126c;
        }
        try {
            aXn = new C15126c();
            C15616a c15616aM71115dg = C15580bf.m71115dg(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext());
            if (c15616aM71115dg != null && (c15367a = c15616aM71115dg.bsT) != null) {
                aXn.latitude = c15367a.getLatitude();
                aXn.longitude = c15616aM71115dg.bsT.getLongitude();
                aXn.type = c15616aM71115dg.type;
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        return aXn;
    }
}
