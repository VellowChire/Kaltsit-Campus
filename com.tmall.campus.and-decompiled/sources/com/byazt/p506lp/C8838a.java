package com.byazt.p506lp;

import com.byazt.p378fv.EnumC7897ju;
import com.byazt.p378fv.InterfaceC7889a;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9813lg;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.lp.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1475, 63})
public class C8838a implements InterfaceC8845vf {
    @Override // com.byazt.p506lp.InterfaceC8845vf
    /* JADX INFO: renamed from: vf */
    public void mo41200vf(InterfaceC7889a interfaceC7889a, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC7897ju enumC7897ju, IOException iOException) {
        try {
            ((InterfaceC9813lg) C9619dt.getService("event")).onExceptionEvent("okhttp_connectFailed", m41198vf(interfaceC7889a), iOException);
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.p506lp.InterfaceC8845vf
    /* JADX INFO: renamed from: vf */
    public void mo41199vf(InterfaceC7889a interfaceC7889a, IOException iOException) {
        try {
            ((InterfaceC9813lg) C9619dt.getService("event")).onExceptionEvent("okhttp_callFailed", m41198vf(interfaceC7889a), iOException);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m41198vf(InterfaceC7889a interfaceC7889a) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", m41197a(interfaceC7889a));
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private String m41197a(InterfaceC7889a interfaceC7889a) throws NullPointerException {
        return interfaceC7889a.mo34893vf().mo34911a().toString();
    }
}
