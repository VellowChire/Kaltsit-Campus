package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import com.kwad.sdk.core.network.idc.p1124a.C15092b;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.item.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C14979j extends AbstractC14971b<C15092b> {
    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: a */
    public final void mo68220a(SharedPreferences sharedPreferences) {
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: b */
    public final void mo68221b(SharedPreferences.Editor editor) {
    }

    public C14979j() {
        super("idc", new C15092b());
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: l */
    public final void mo68222l(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(getKey())) != null) {
            C15092b c15092b = new C15092b();
            c15092b.parseJson(jSONObjectOptJSONObject);
            setValue(c15092b);
            return;
        }
        setValue(m68224Lc());
    }
}
