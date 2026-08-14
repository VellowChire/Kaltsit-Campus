package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.item.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C14980k extends AbstractC14971b<a> {

    /* JADX INFO: renamed from: com.kwad.sdk.core.config.item.k$a */
    @KsJson
    public static class a extends C15131a {
        public int aRb = 180000;
        public int aRc = 90000;
    }

    public C14980k(String str) {
        super(str, new a());
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: l */
    public final void mo68222l(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(getKey())) != null) {
            a aVar = new a();
            aVar.parseJson(jSONObjectOptJSONObject);
            setValue(aVar);
            return;
        }
        setValue(m68224Lc());
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: b */
    public final void mo68221b(SharedPreferences.Editor editor) {
        if (getValue() != null && getValue().toJson() != null) {
            editor.putString(getKey(), getValue().toJson().toString());
        } else {
            editor.putString(getKey(), "");
        }
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: a */
    public final void mo68220a(SharedPreferences sharedPreferences) {
        JSONObject jSONObject;
        a value = getValue();
        if (value == null) {
            value = new a();
        }
        try {
            jSONObject = new JSONObject(sharedPreferences.getString(getKey(), ""));
        } catch (JSONException e) {
            C14994c.printStackTraceOnly(e);
            jSONObject = null;
        }
        if (jSONObject != null) {
            value.parseJson(jSONObject);
        }
        setValue(value);
    }
}
