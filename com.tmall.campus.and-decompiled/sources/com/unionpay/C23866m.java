package com.unionpay;

import android.content.Intent;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.unionpay.m */
/* JADX INFO: loaded from: classes8.dex */
final class C23866m implements InterfaceC23843ae {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UPPayWapActivity f75426a;

    public C23866m(UPPayWapActivity uPPayWapActivity) {
        this.f75426a = uPPayWapActivity;
    }

    @Override // com.unionpay.InterfaceC23843ae
    /* JADX INFO: renamed from: a */
    public final void mo83186a(String str, InterfaceC23844af interfaceC23844af) {
        String str2;
        String str3 = "";
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                str2 = (String) jSONObject.get("url");
            } catch (Exception e) {
                e = e;
                str2 = "";
            }
            try {
                str3 = (String) jSONObject.get("title");
            } catch (Exception e2) {
                e = e2;
                if (interfaceC23844af != null) {
                    interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("1", e.getMessage(), (String) null));
                }
            }
            Bundle bundle = new Bundle();
            bundle.putString("waptype", "new_page");
            bundle.putString("magic_data", "949A1CC");
            bundle.putString("wapurl", str2);
            bundle.putString("waptitle", str3);
            bundle.putString("actionType", this.f75426a.f75353g);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            intent.setClass(this.f75426a, UPPayWapActivity.class);
            this.f75426a.startActivity(intent);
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
