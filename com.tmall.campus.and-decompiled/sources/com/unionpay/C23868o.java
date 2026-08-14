package com.unionpay;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.unionpay.o */
/* JADX INFO: loaded from: classes8.dex */
final class C23868o implements InterfaceC23843ae {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UPPayWapActivity f75428a;

    public C23868o(UPPayWapActivity uPPayWapActivity) {
        this.f75428a = uPPayWapActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    @Override // com.unionpay.InterfaceC23843ae
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo83186a(String str, InterfaceC23844af interfaceC23844af) {
        try {
            this.f75428a.f75355i = interfaceC23844af;
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("packageName");
            String string2 = jSONObject.getString("type");
            String strOptString = jSONObject.optString("openParams");
            String strOptString2 = jSONObject.optString("tn");
            String strOptString3 = jSONObject.optString("extra");
            if ("0".equals(string2)) {
                if (TextUtils.isEmpty(string) || TextUtils.isEmpty(strOptString2)) {
                    if (interfaceC23844af != null) {
                        interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("1", "Parameter error", (String) null));
                        return;
                    }
                    return;
                }
                Intent intent = new Intent();
                intent.setClassName(string, "com.unionpay.uppay.PayActivity");
                intent.putExtra("paydata", strOptString2);
                intent.putExtra(UPPayWapActivity.f75347a, this.f75428a.f75352f);
                intent.putExtra("extra", strOptString3);
                try {
                    this.f75428a.startActivityForResult(intent, 1);
                    return;
                } catch (Exception unused) {
                    if (interfaceC23844af != null) {
                        interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("2", "Call application error", (String) null));
                        return;
                    }
                    return;
                }
            }
            if (!"2".equals(string2)) {
                if (interfaceC23844af != null) {
                    interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("1", "Parameter error", (String) null));
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(strOptString)) {
                if (interfaceC23844af != null) {
                    interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("1", "Parameter error", (String) null));
                    return;
                }
                return;
            }
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(strOptString));
            intent2.putExtra("extra", strOptString3);
            if (!TextUtils.isEmpty(string)) {
                intent2.setPackage(string);
            }
            try {
                this.f75428a.startActivityForResult(intent2, 1);
                return;
            } catch (Exception unused2) {
                if (interfaceC23844af != null) {
                    interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("2", "Call application error", (String) null));
                    return;
                }
                return;
            }
        } catch (Exception e) {
            if (interfaceC23844af == null) {
            }
        }
        if (interfaceC23844af == null) {
            interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("1", e.getMessage(), (String) null));
        }
    }
}
