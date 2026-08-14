package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.p1162m.p1163a.C15440b;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bh */
/* JADX INFO: loaded from: classes5.dex */
public final class C14591bh implements InterfaceC14990d<C15440b> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67320a((C15440b) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67321b((C15440b) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67320a(C15440b c15440b, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        c15440b.bnf = jSONObject.optString("nodeClassName");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(c15440b.bnf)) {
            c15440b.bnf = "";
        }
        c15440b.bng = jSONObject.optString("childFieldName");
        if (obj.toString().equals(c15440b.bng)) {
            c15440b.bng = "";
        }
        c15440b.bnh = jSONObject.optBoolean("childFieldIsStatic");
        c15440b.bni = jSONObject.optString("reportKey");
        if (obj.toString().equals(c15440b.bni)) {
            c15440b.bni = "";
        }
        C15440b.b bVar = new C15440b.b();
        c15440b.bnj = bVar;
        bVar.parseJson(jSONObject.optJSONObject("childMethod"));
        C15440b c15440b2 = new C15440b();
        c15440b.bnk = c15440b2;
        c15440b2.parseJson(jSONObject.optJSONObject("deepNode"));
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67321b(C15440b c15440b, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = c15440b.bnf;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "nodeClassName", c15440b.bnf);
        }
        String str2 = c15440b.bng;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "childFieldName", c15440b.bng);
        }
        boolean z = c15440b.bnh;
        if (z) {
            C15548ac.putValue(jSONObject, "childFieldIsStatic", z);
        }
        String str3 = c15440b.bni;
        if (str3 != null && !str3.equals("")) {
            C15548ac.putValue(jSONObject, "reportKey", c15440b.bni);
        }
        C15548ac.m70816a(jSONObject, "childMethod", c15440b.bnj);
        C15548ac.m70816a(jSONObject, "deepNode", c15440b.bnk);
        return jSONObject;
    }
}
