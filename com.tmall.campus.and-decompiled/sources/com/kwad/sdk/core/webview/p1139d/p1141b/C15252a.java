package com.kwad.sdk.core.webview.p1139d.p1141b;

import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15592br;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.d.b.a */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public final class C15252a extends C15131a {

    /* JADX INFO: renamed from: QK */
    @Deprecated
    public boolean f59664QK;

    /* JADX INFO: renamed from: Rk */
    public String f59665Rk;
    public AdTemplate adTemplate;

    @Deprecated
    public boolean aqY;
    public int ara;
    public C15255d arb;
    public int bdg;
    public int bdh;

    /* JADX INFO: renamed from: nm */
    public int f59666nm;
    public boolean needReport = true;
    public long creativeId = -1;
    public int adStyle = -1;
    public boolean bdi = false;
    public boolean bdj = false;

    @Override // com.kwad.sdk.core.response.p1125a.C15131a, com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        super.parseJson(jSONObject);
        try {
            if (this.f59666nm == 0 && this.bdh == 0) {
                if (jSONObject != null && jSONObject.has("logParam")) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("logParam");
                    this.f59666nm = jSONObjectOptJSONObject.getInt("itemClickType");
                    this.bdh = jSONObjectOptJSONObject.getInt("sceneType");
                    this.bdi = jSONObjectOptJSONObject.optBoolean("isCallbackOnly");
                }
                String strOptString = jSONObject.optString("adTemplate");
                if (C15592br.isNullString(strOptString)) {
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    AdTemplate adTemplate = new AdTemplate();
                    this.adTemplate = adTemplate;
                    adTemplate.parseJson(jSONObject2);
                } catch (JSONException e) {
                    ServiceProvider.reportSdkCaughtException(e);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: PM */
    public final boolean m69582PM() {
        return 1 == this.ara;
    }
}
