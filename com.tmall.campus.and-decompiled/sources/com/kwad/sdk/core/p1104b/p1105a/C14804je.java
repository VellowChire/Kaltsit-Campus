package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.crash.message.NativeBackTraceElement;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.je */
/* JADX INFO: loaded from: classes5.dex */
public final class C14804je implements InterfaceC14990d<NativeBackTraceElement> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67729a((NativeBackTraceElement) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67730b((NativeBackTraceElement) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67729a(NativeBackTraceElement nativeBackTraceElement, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        nativeBackTraceElement.mBuildId = jSONObject.optString("mBuildId");
        Object obj = JSONObject.NULL;
        if (obj.toString().equals(nativeBackTraceElement.mBuildId)) {
            nativeBackTraceElement.mBuildId = "";
        }
        nativeBackTraceElement.mPc = jSONObject.optString("mPc");
        if (obj.toString().equals(nativeBackTraceElement.mPc)) {
            nativeBackTraceElement.mPc = "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67730b(NativeBackTraceElement nativeBackTraceElement, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = nativeBackTraceElement.mBuildId;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "mBuildId", nativeBackTraceElement.mBuildId);
        }
        String str2 = nativeBackTraceElement.mPc;
        if (str2 != null && !str2.equals("")) {
            C15548ac.putValue(jSONObject, "mPc", nativeBackTraceElement.mPc);
        }
        return jSONObject;
    }
}
