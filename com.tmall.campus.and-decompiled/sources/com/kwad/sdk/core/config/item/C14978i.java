package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.item.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C14978i extends AbstractC14971b<a> {

    /* JADX INFO: renamed from: com.kwad.sdk.core.config.item.i$a */
    @KsJson
    public static final class a extends C15131a {
        public String aQZ = "";
        public String aRa = "";
    }

    public C14978i() {
        super("idMapping", new a());
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: l */
    public final void mo68222l(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(getKey());
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        a aVar = new a();
        aVar.parseJson(jSONObjectOptJSONObject);
        setValue(aVar);
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: b */
    public final void mo68221b(SharedPreferences.Editor editor) {
        if (getValue() != null && getValue().toJson() != null) {
            editor.putString(getKey(), AbstractC14971b.m68223ej(getValue().toJson().toString()));
        } else {
            editor.putString(getKey(), "");
        }
    }

    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    /* JADX INFO: renamed from: a */
    public final void mo68220a(SharedPreferences sharedPreferences) {
        a value = getValue();
        if (value == null) {
            value = new a();
        }
        String string = sharedPreferences.getString(getKey(), "");
        if (!TextUtils.isEmpty(string)) {
            try {
                value.parseJson(new JSONObject(AbstractC14971b.getDecodeString(string)));
            } catch (JSONException e) {
                C14994c.printStackTraceOnly(e);
            }
        }
        setValue(value);
    }

    public final String getImei() {
        a value = getValue();
        if (value != null && !TextUtils.isEmpty(value.aQZ)) {
            return value.aQZ;
        }
        return "";
    }

    public final String getOaid() {
        a value = getValue();
        if (value != null && !TextUtils.isEmpty(value.aRa)) {
            return value.aRa;
        }
        return "";
    }
}
