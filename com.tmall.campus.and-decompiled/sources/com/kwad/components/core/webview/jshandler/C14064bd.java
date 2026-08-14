package com.kwad.components.core.webview.jshandler;

import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15253b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bd */
/* JADX INFO: loaded from: classes5.dex */
public final class C14064bd implements InterfaceC15240a {

    @Nullable
    private InterfaceC15242c apx;

    @Nullable
    private a arG;

    /* JADX INFO: renamed from: fi */
    private final C15229b f59468fi;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bd$a */
    public interface a {
        @MainThread
        /* JADX INFO: renamed from: g */
        void mo65104g(AdTemplate adTemplate);
    }

    public C14064bd(C15229b c15229b, a aVar) {
        this.f59468fi = c15229b;
        this.arG = aVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerSetAdTemplateListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        C15253b c15253b = new C15253b();
        try {
            c15253b.parseJson(new JSONObject(str));
        } catch (JSONException e) {
            C14994c.printStackTrace(e);
        }
        if (this.arG != null) {
            if (!TextUtils.isEmpty(c15253b.llsid)) {
                c15253b.adTemplate.llsid = Long.parseLong(c15253b.llsid);
            }
            if (!TextUtils.isEmpty(c15253b.extra)) {
                c15253b.adTemplate.extra = c15253b.extra;
            }
            this.arG.mo65104g(c15253b.adTemplate);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.apx = null;
    }
}
