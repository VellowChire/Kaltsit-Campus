package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.item.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C14983n extends AbstractC14971b<String> {
    private boolean aRd;

    public C14983n(String str, String str2) {
        super(str, str2);
        this.aRd = false;
    }

    public C14983n(String str, String str2, boolean z) {
        this(str, str2);
        this.aRd = false;
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: l */
    public final void mo68222l(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(getKey())) != null) {
            setValue(jSONObjectOptJSONObject.toString());
        } else {
            setValue(m68224Lc());
        }
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: b */
    public final void mo68221b(@NonNull SharedPreferences.Editor editor) {
        if (this.aRd) {
            editor.putString(getKey(), getValue());
        }
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: a */
    public final void mo68220a(@NonNull SharedPreferences sharedPreferences) {
        if (this.aRd) {
            setValue(sharedPreferences.getString(getKey(), m68224Lc()));
        }
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    @NonNull
    public final String getValue() {
        return (String) super.getValue();
    }
}
