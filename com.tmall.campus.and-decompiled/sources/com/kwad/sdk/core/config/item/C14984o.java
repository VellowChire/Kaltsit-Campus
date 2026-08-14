package com.kwad.sdk.core.config.item;

import com.kwad.sdk.core.p1107d.C14994c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.item.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C14984o extends C14988s {
    private JSONObject aRe;

    public C14984o(String str) {
        this(str, "{}");
    }

    private C14984o(String str, String str2) {
        super(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.config.item.AbstractC14971b
    public void setValue(String str) {
        super.setValue(str);
        try {
            this.aRe = new JSONObject(getValue());
        } catch (NullPointerException e) {
            C14994c.printStackTraceOnly(e);
        } catch (JSONException e2) {
            C14994c.printStackTraceOnly(e2);
        }
    }

    /* JADX INFO: renamed from: ek */
    public final int m68234ek(String str) {
        JSONObject jSONObject;
        if (str != null && (jSONObject = this.aRe) != null) {
            try {
                return jSONObject.optInt(str);
            } catch (Exception unused) {
            }
        }
        return -1;
    }
}
