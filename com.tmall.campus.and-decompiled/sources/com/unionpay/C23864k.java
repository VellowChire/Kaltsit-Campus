package com.unionpay;

import com.unionpay.tsmservice.mini.data.Constant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.unionpay.k */
/* JADX INFO: loaded from: classes8.dex */
final class C23864k implements InterfaceC23843ae {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UPPayWapActivity f75424a;

    public C23864k(UPPayWapActivity uPPayWapActivity) {
        this.f75424a = uPPayWapActivity;
    }

    @Override // com.unionpay.InterfaceC23843ae
    /* JADX INFO: renamed from: a */
    public final void mo83186a(String str, InterfaceC23844af interfaceC23844af) {
        String str2;
        String str3 = "";
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                str2 = (String) jSONObject.get(Constant.KEY_RESULT_CODE);
            } catch (Exception e) {
                e = e;
                str2 = "";
            }
            try {
                str3 = (String) jSONObject.get("resultData");
            } catch (Exception e2) {
                e = e2;
                if (interfaceC23844af != null) {
                    interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("1", e.getMessage(), (String) null));
                }
            }
            this.f75424a.m83169a(str2, str3);
            if (interfaceC23844af != null) {
                interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("0", "success", (String) null));
            }
        } catch (Exception e3) {
            if (interfaceC23844af != null) {
                interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("1", e3.getMessage(), (String) null));
            }
        }
    }
}
