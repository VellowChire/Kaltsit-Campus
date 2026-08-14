package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.item.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C14981l extends AbstractC14970a<Integer> {
    public C14981l(String str, Integer num) {
        super(str, num);
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: l */
    public final void mo68222l(JSONObject jSONObject) {
        if (jSONObject != null) {
            setValue(Integer.valueOf(jSONObject.optInt(getKey(), m68224Lc().intValue())));
        } else {
            setValue(m68224Lc());
        }
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: b */
    public final void mo68221b(@NonNull SharedPreferences.Editor editor) {
        editor.putInt(getKey(), getValue().intValue());
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: a */
    public final void mo68220a(@NonNull SharedPreferences sharedPreferences) {
        setValue(Integer.valueOf(sharedPreferences.getInt(getKey(), m68224Lc().intValue())));
    }

    /* JADX INFO: renamed from: Lh */
    public final boolean m68232Lh() {
        return getValue().intValue() == 1;
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    @NonNull
    /* JADX INFO: renamed from: Li, reason: merged with bridge method [inline-methods] */
    public final Integer getValue() {
        return (Integer) super.getValue();
    }
}
