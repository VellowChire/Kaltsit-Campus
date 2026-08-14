package com.kwad.components.p890ad.adbit;

import androidx.annotation.NonNull;
import com.kwad.sdk.utils.C15548ac;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.adbit.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13020a {

    /* JADX INFO: renamed from: bD */
    @NonNull
    public JSONObject f54950bD;

    /* JADX INFO: renamed from: bE */
    @NonNull
    public Map<String, String> f54951bE;

    public C13020a(@NonNull JSONObject jSONObject, @NonNull Map<String, String> map) {
        this.f54950bD = jSONObject;
        this.f54951bE = map;
    }

    /* JADX INFO: renamed from: Q */
    public final String m59012Q() {
        for (String str : this.f54951bE.keySet()) {
            C15548ac.putValue(this.f54950bD, str, this.f54951bE.get(str));
        }
        return this.f54950bD.toString();
    }
}
