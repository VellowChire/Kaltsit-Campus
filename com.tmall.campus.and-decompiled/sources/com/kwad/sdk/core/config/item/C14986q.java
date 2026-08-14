package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.item.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C14986q extends AbstractC14971b<String> {
    private static volatile String[] aRf;

    public C14986q(String str, String str2) {
        super(str, str2);
        aRf = null;
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: l */
    public final void mo68222l(JSONObject jSONObject) {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString(getKey(), m68224Lc());
            setValue(strOptString);
            m68237el(strOptString);
            return;
        }
        setValue(m68224Lc());
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: b */
    public final void mo68221b(@NonNull SharedPreferences.Editor editor) {
        editor.putString(getKey(), getValue());
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: a */
    public final void mo68220a(@NonNull SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString(getKey(), m68224Lc());
        setValue(string);
        m68237el(string);
    }

    /* JADX INFO: renamed from: an */
    public static boolean m68236an(long j) {
        if (aRf == null) {
            return false;
        }
        for (String str : aRf) {
            if (str != null && String.valueOf(j).equals(str.trim())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: el */
    private static void m68237el(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        aRf = str.split(SymbolExpUtil.SYMBOL_COMMA);
    }
}
