package com.unionpay;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.unionpay.p */
/* JADX INFO: loaded from: classes8.dex */
final class C23869p implements InterfaceC23843ae {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UPPayWapActivity f75429a;

    public C23869p(UPPayWapActivity uPPayWapActivity) {
        this.f75429a = uPPayWapActivity;
    }

    @Override // com.unionpay.InterfaceC23843ae
    /* JADX INFO: renamed from: a */
    public final void mo83186a(String str, InterfaceC23844af interfaceC23844af) {
        try {
            this.f75429a.f75355i = interfaceC23844af;
            String strOptString = new JSONObject(str).optString(NativeModel.JSON_KEY_SCHEME);
            if (TextUtils.isEmpty(strOptString)) {
                if (interfaceC23844af != null) {
                    interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("1", "Parameter error", (String) null));
                    return;
                }
                return;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(strOptString));
            try {
                this.f75429a.startActivity(intent);
            } catch (Exception unused) {
                if (interfaceC23844af != null) {
                    interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("2", "Call application error", (String) null));
                }
            }
        } catch (Exception e) {
            if (interfaceC23844af != null) {
                interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("1", e.getMessage(), (String) null));
            }
        }
    }
}
