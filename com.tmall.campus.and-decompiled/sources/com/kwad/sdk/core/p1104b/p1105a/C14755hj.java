package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.crash.message.JavaBackTraceElement;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.hj */
/* JADX INFO: loaded from: classes5.dex */
public final class C14755hj implements InterfaceC14990d<JavaBackTraceElement> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67631a((JavaBackTraceElement) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67632b((JavaBackTraceElement) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67631a(JavaBackTraceElement javaBackTraceElement, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        javaBackTraceElement.mDeclaringClass = jSONObject.optString("mDeclaringClass");
        if (JSONObject.NULL.toString().equals(javaBackTraceElement.mDeclaringClass)) {
            javaBackTraceElement.mDeclaringClass = "";
        }
        javaBackTraceElement.mIsTitle = jSONObject.optBoolean("mIsTitle");
        javaBackTraceElement.mIsCausedBy = jSONObject.optBoolean("mIsCausedBy");
        javaBackTraceElement.mIsNative = jSONObject.optBoolean("mIsNative");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67632b(JavaBackTraceElement javaBackTraceElement, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String str = javaBackTraceElement.mDeclaringClass;
        if (str != null && !str.equals("")) {
            C15548ac.putValue(jSONObject, "mDeclaringClass", javaBackTraceElement.mDeclaringClass);
        }
        boolean z = javaBackTraceElement.mIsTitle;
        if (z) {
            C15548ac.putValue(jSONObject, "mIsTitle", z);
        }
        boolean z2 = javaBackTraceElement.mIsCausedBy;
        if (z2) {
            C15548ac.putValue(jSONObject, "mIsCausedBy", z2);
        }
        boolean z3 = javaBackTraceElement.mIsNative;
        if (z3) {
            C15548ac.putValue(jSONObject, "mIsNative", z3);
        }
        return jSONObject;
    }
}
