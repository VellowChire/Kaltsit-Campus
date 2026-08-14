package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.item.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C14985p extends AbstractC14970a<Long> {
    public C14985p(String str) {
        this(str, 0L);
    }

    public C14985p(String str, Long l) {
        super(str, l);
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: l */
    public final void mo68222l(JSONObject jSONObject) {
        if (jSONObject != null) {
            setValue(Long.valueOf(jSONObject.optLong(getKey(), m68224Lc().longValue())));
        } else {
            setValue(m68224Lc());
        }
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: b */
    public final void mo68221b(@NonNull SharedPreferences.Editor editor) {
        editor.putLong(getKey(), getValue().longValue());
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: a */
    public final void mo68220a(@NonNull SharedPreferences sharedPreferences) {
        setValue(Long.valueOf(sharedPreferences.getLong(getKey(), m68224Lc().longValue())));
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    @NonNull
    /* JADX INFO: renamed from: Lj, reason: merged with bridge method [inline-methods] */
    public final Long getValue() {
        return (Long) super.getValue();
    }
}
