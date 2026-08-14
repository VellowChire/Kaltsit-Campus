package com.unionpay;

import com.unionpay.utils.UPUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.unionpay.u */
/* JADX INFO: loaded from: classes8.dex */
final class C23890u implements InterfaceC23843ae {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ UPPayWapActivity f75485a;

    public C23890u(UPPayWapActivity uPPayWapActivity) {
        this.f75485a = uPPayWapActivity;
    }

    @Override // com.unionpay.InterfaceC23843ae
    /* JADX INFO: renamed from: a */
    public final void mo83186a(String str, InterfaceC23844af interfaceC23844af) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                UPUtils.m83257a(this.f75485a, jSONObject.getString(next), next);
            }
            if (interfaceC23844af != null) {
                interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("0", "success", (String) null));
            }
        } catch (Exception e) {
            if (interfaceC23844af != null) {
                interfaceC23844af.mo83185a(UPPayWapActivity.m83171b("1", e.getMessage(), (String) null));
            }
        }
    }
}
