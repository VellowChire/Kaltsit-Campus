package com.kwad.components.core.webview.tachikoma.p1042a;

import androidx.annotation.Nullable;
import com.kwad.components.core.webview.jshandler.C14083n;
import com.kwad.sdk.components.InterfaceC14522m;
import com.kwad.sdk.core.download.C15003a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.a.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14100d implements InterfaceC14522m {
    /* JADX INFO: renamed from: zq */
    public abstract AdTemplate mo65166zq();

    @Override // com.kwad.sdk.components.InterfaceC14522m
    public final Object call(@Nullable Object... objArr) {
        try {
            C14083n.a aVar = new C14083n.a();
            if (objArr != null && objArr.length > 0) {
                Object obj = objArr[0];
                if (obj instanceof String) {
                    aVar.parseJson(new JSONObject((String) obj));
                }
            }
            C15003a.m68352ew(C15136e.m69168eO(m65165a(aVar)).adConversionInfo.appDownloadUrl);
            return Boolean.TRUE;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private AdTemplate m65165a(C14083n.a aVar) {
        AdTemplate adTemplate = aVar.adTemplate;
        return adTemplate != null ? adTemplate : mo65166zq();
    }
}
