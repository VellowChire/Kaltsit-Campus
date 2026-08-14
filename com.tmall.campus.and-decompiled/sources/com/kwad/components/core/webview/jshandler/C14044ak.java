package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.taobao.android.abilitykit.utils.AKConst;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ak */
/* JADX INFO: loaded from: classes5.dex */
public final class C14044ak implements InterfaceC15240a {
    private final Handler aqd = new Handler(Looper.getMainLooper());

    @Nullable
    private InterfaceC15242c aqe;

    /* JADX INFO: renamed from: fn */
    private b f59454fn;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ak$a */
    @KsJson
    public static class a extends C15131a {
        public int aqL = -1;
        public int type;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ak$b */
    public interface b {
        @MainThread
        /* JADX INFO: renamed from: a */
        void mo59365a(a aVar);
    }

    public C14044ak(b bVar) {
        this.f59454fn = bVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return AKConst.API_HIDE;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            this.aqe = interfaceC15242c;
            final a aVar = new a();
            if (!TextUtils.isEmpty(str)) {
                aVar.parseJson(new JSONObject(str));
            }
            this.aqd.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.ak.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (C14044ak.this.aqe != null) {
                        C14044ak.this.aqe.mo64925b(null);
                    }
                    C14044ak.this.m65048b(aVar);
                }
            });
        } catch (Exception e) {
            this.aqe.onError(-1, e.getMessage());
            C14994c.printStackTraceOnly(e);
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f59454fn = null;
        this.aqe = null;
        this.aqd.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m65048b(a aVar) {
        b bVar = this.f59454fn;
        if (bVar != null) {
            bVar.mo59365a(aVar);
        }
    }
}
