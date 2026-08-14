package com.unionpay;

import com.unionpay.utils.C23892b;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.unionpay.n */
/* JADX INFO: loaded from: classes8.dex */
final class C23867n implements InterfaceC23843ae {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UPPayWapActivity f75427a;

    public C23867n(UPPayWapActivity uPPayWapActivity) {
        this.f75427a = uPPayWapActivity;
    }

    @Override // com.unionpay.InterfaceC23843ae
    /* JADX INFO: renamed from: a */
    public final void mo83186a(String str, InterfaceC23844af interfaceC23844af) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                if (interfaceC23844af != null) {
                    interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("1", "Parameter error", (String) null));
                    return;
                }
                return;
            }
            JSONObject jSONObject = new JSONObject();
            int i = 0;
            while (true) {
                String str2 = "0";
                if (i >= jSONArray.length()) {
                    break;
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                String string = jSONObject2.getString("packageName");
                if (C23892b.m83274a(this.f75427a, string, jSONObject2.getString("packageSign"), jSONObject2.getString("supportVersion"))) {
                    str2 = "1";
                }
                jSONObject.put(string, str2);
                i++;
            }
            if (interfaceC23844af != null) {
                interfaceC23844af.mo83185a(UPPayWapActivity.m83172b("0", "success", jSONObject));
            }
        } catch (Exception e) {
            if (interfaceC23844af != null) {
                interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("1", e.getMessage(), (String) null));
            }
        }
    }
}
