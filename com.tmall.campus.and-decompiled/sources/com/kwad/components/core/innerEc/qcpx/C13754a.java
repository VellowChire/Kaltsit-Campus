package com.kwad.components.core.innerEc.qcpx;

import com.kwad.components.core.C13568a;
import com.kwad.components.core.innerEc.p987b.AbstractC13633a;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.p1107d.C14994c;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.qcpx.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13754a extends AbstractC13633a {
    private ReceiveQcpxBody aaF;

    @Override // com.kwad.sdk.core.network.AbstractC15084d, com.kwad.sdk.core.network.AbstractC15076b
    public final void buildBaseBody() {
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b
    public final boolean encryptDisable() {
        return true;
    }

    @Override // com.kwad.sdk.core.network.AbstractC15084d
    public final boolean needDeviceInfoBody() {
        return false;
    }

    public C13754a(Map<String, String> map, ReceiveQcpxBody receiveQcpxBody) {
        super(map);
        this.aaF = receiveQcpxBody;
        m63925rp();
    }

    /* JADX INFO: renamed from: rp */
    private void m63925rp() {
        ReceiveQcpxBody receiveQcpxBody = this.aaF;
        if (receiveQcpxBody == null) {
            return;
        }
        JSONObject json = receiveQcpxBody.toJson();
        Iterator<String> itKeys = json.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = json.optString(next);
            C14994c.m68247d("ReceiveQcpxRequest", "appendBody putBody key: " + next + ", value: " + strOptString);
            putBody(next, strOptString);
        }
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public final String getUrl() {
        if (C13568a.f58461pe.booleanValue()) {
            try {
                C14513d.m67002f(DevelopMangerComponents.class);
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }
        return C15352i.m69952EN();
    }
}
