package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.item.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14973d extends AbstractC14970a<Boolean> {
    public C14973d(String str) {
        this(str, false);
    }

    public C14973d(String str, boolean z) {
        super(str, Boolean.valueOf(z));
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: l */
    public final void mo68222l(JSONObject jSONObject) {
        if (jSONObject != null) {
            setValue(Boolean.valueOf(jSONObject.optBoolean(getKey(), m68224Lc().booleanValue())));
        } else {
            setValue(m68224Lc());
        }
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: b */
    public final void mo68221b(@NonNull SharedPreferences.Editor editor) {
        editor.putBoolean(getKey(), getValue().booleanValue());
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: a */
    public final void mo68220a(@NonNull SharedPreferences sharedPreferences) {
        setValue(Boolean.valueOf(sharedPreferences.getBoolean(getKey(), m68224Lc().booleanValue())));
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    @NonNull
    /* JADX INFO: renamed from: Ld, reason: merged with bridge method [inline-methods] */
    public final Boolean getValue() {
        return (Boolean) super.getValue();
    }
}
