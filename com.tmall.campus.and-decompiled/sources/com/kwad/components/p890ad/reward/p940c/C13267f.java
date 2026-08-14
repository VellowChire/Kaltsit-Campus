package com.kwad.components.p890ad.reward.p940c;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.c.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13267f implements InterfaceC15240a {

    /* JADX INFO: renamed from: tZ */
    private InterfaceC13265d f56561tZ;

    public C13267f(InterfaceC13265d interfaceC13265d) {
        this.f56561tZ = interfaceC13265d;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "updateExtraReward";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            final C13263b c13263b = new C13263b();
            c13263b.parseJson(new JSONObject(str));
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.c.f.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (C13267f.this.f56561tZ != null) {
                        C13267f.this.f56561tZ.mo60872a(c13263b);
                    }
                }
            });
        } catch (JSONException e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f56561tZ = null;
    }
}
