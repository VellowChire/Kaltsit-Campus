package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.components.p890ad.reward.DialogFragmentC13294h;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.cs */
/* JADX INFO: loaded from: classes5.dex */
public final class C14629cs implements InterfaceC14990d<DialogFragmentC13294h.c> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67396a((DialogFragmentC13294h.c) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67397b((DialogFragmentC13294h.c) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67396a(DialogFragmentC13294h.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        cVar.style = jSONObject.optInt("style");
        cVar.title = jSONObject.optString("title");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(cVar.title)) {
            cVar.title = "";
        }
        cVar.f56730tP = jSONObject.optString("closeBtnText");
        if (obj.toString().equals(cVar.f56730tP)) {
            cVar.f56730tP = "";
        }
        cVar.f56731tQ = jSONObject.optString("continueBtnText");
        if (obj.toString().equals(cVar.f56731tQ)) {
            cVar.f56731tQ = "";
        }
        cVar.f56732tR = jSONObject.optString("viewDetailText");
        if (obj.toString().equals(cVar.f56732tR)) {
            cVar.f56732tR = "";
        }
        cVar.f56733tS = jSONObject.optString("unWatchedVideoTime");
        if (obj.toString().equals(cVar.f56733tS)) {
            cVar.f56733tS = "";
        }
        cVar.f56734tT = jSONObject.optString("iconUrl");
        if (obj.toString().equals(cVar.f56734tT)) {
            cVar.f56734tT = "";
        }
        cVar.f56735tU = jSONObject.optString("desc");
        if (obj.toString().equals(cVar.f56735tU)) {
            cVar.f56735tU = "";
        }
        cVar.f56736tV = jSONObject.optString("descTxt");
        if (obj.toString().equals(cVar.f56736tV)) {
            cVar.f56736tV = "";
        }
        cVar.f56737tW = jSONObject.optString("currentPlayTime");
        if (obj.toString().equals(cVar.f56737tW)) {
            cVar.f56737tW = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67397b(DialogFragmentC13294h.c cVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        int i = cVar.style;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "style", i);
        }
        String str = cVar.title;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "title", cVar.title);
        }
        String str2 = cVar.f56730tP;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "closeBtnText", cVar.f56730tP);
        }
        String str3 = cVar.f56731tQ;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "continueBtnText", cVar.f56731tQ);
        }
        String str4 = cVar.f56732tR;
        if (str4 != null && !str4.equals("")) {
            C15548ac.putValue(jSONObject, "viewDetailText", cVar.f56732tR);
        }
        String str5 = cVar.f56733tS;
        if (str5 != null && !str5.equals("")) {
            C15548ac.putValue(jSONObject, "unWatchedVideoTime", cVar.f56733tS);
        }
        String str6 = cVar.f56734tT;
        if (str6 != null && !str6.equals("")) {
            C15548ac.putValue(jSONObject, "iconUrl", cVar.f56734tT);
        }
        String str7 = cVar.f56735tU;
        if (str7 != null && !str7.equals("")) {
            C15548ac.putValue(jSONObject, "desc", cVar.f56735tU);
        }
        String str8 = cVar.f56736tV;
        if (str8 != null && !str8.equals("")) {
            C15548ac.putValue(jSONObject, "descTxt", cVar.f56736tV);
        }
        String str9 = cVar.f56737tW;
        if (str9 != null && !str9.equals("")) {
            C15548ac.putValue(jSONObject, "currentPlayTime", cVar.f56737tW);
        }
        return jSONObject;
    }
}
