package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.item.s */
/* JADX INFO: loaded from: classes5.dex */
public class C14988s extends AbstractC14970a<String> {
    public C14988s(String str) {
        this(str, "");
    }

    public C14988s(String str, String str2) {
        super(str, str2);
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: l */
    public final void mo68222l(JSONObject jSONObject) {
        String strOptString = jSONObject != null ? jSONObject.optString(getKey(), m68224Lc()) : null;
        if (TextUtils.isEmpty(strOptString)) {
            setValue(m68224Lc());
        } else {
            setValue(strOptString);
        }
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: b */
    public final void mo68221b(@NonNull SharedPreferences.Editor editor) {
        editor.putString(getKey(), AbstractC14971b.m68223ej(getValue()));
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: a */
    public final void mo68220a(@NonNull SharedPreferences sharedPreferences) {
        setValue(AbstractC14971b.getDecodeString(sharedPreferences.getString(getKey(), m68224Lc())));
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    @NonNull
    public final String getValue() {
        return (String) super.getValue();
    }
}
