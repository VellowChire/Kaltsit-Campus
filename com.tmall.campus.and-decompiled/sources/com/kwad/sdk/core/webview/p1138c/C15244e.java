package com.kwad.sdk.core.webview.p1138c;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.utils.C15548ac;
import com.taobao.android.weex_framework.MUSAppMonitor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.c.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15244e implements InterfaceC14555b {
    private final String aIt;
    private final int result;

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final void parseJson(@Nullable JSONObject jSONObject) {
    }

    public C15244e(int i, String str) {
        this.result = i;
        this.aIt = str;
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "result", this.result);
        C15548ac.putValue(jSONObject, MUSAppMonitor.ERROR_MSG, this.aIt);
        return jSONObject;
    }
}
