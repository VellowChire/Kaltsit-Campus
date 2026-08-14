package com.kwad.sdk.core.p1104b.p1105a;

import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14990d;
import com.kwad.sdk.crash.message.BackTraceElement;
import com.kwad.sdk.crash.message.Backtrace;
import com.kwad.sdk.utils.C15548ac;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.b.a.bx */
/* JADX INFO: loaded from: classes5.dex */
public final class C14607bx implements InterfaceC14990d<Backtrace> {
    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo67250a(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        m67352a((Backtrace) interfaceC14555b, jSONObject);
    }

    @Override // com.kwad.sdk.core.InterfaceC14990d
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ JSONObject mo67251b(InterfaceC14555b interfaceC14555b, JSONObject jSONObject) {
        return m67353b((Backtrace) interfaceC14555b, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    private static void m67352a(Backtrace backtrace, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        backtrace.mBacktraces = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mBacktraces");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                BackTraceElement backTraceElement = new BackTraceElement();
                backTraceElement.parseJson(jSONArrayOptJSONArray.optJSONObject(i));
                backtrace.mBacktraces.add(backTraceElement);
            }
        }
        backtrace.mFrame = jSONObject.optInt("mFrame");
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m67353b(Backtrace backtrace, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C15548ac.putValue(jSONObject, "mBacktraces", backtrace.mBacktraces);
        int i = backtrace.mFrame;
        if (i != 0) {
            C15548ac.putValue(jSONObject, "mFrame", i);
        }
        return jSONObject;
    }
}
