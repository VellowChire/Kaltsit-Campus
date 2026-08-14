package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bj */
/* JADX INFO: loaded from: classes5.dex */
public final class C14070bj implements InterfaceC15240a {
    private static Handler arT;

    /* JADX INFO: renamed from: QS */
    private C13609d f59470QS;
    private C15229b arS;
    private b arU;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bj$a */
    @KsJson
    public static class a extends C15131a {

        /* JADX INFO: renamed from: nm */
        public int f59472nm;
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.bj$b */
    public interface b {
        @MainThread
        /* JADX INFO: renamed from: ao */
        void mo61805ao(int i);
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
    }

    public C14070bj(C15229b c15229b, C13609d c13609d, b bVar) {
        this.arS = c15229b;
        this.f59470QS = c13609d;
        this.arU = bVar;
        if (arT == null) {
            arT = new Handler(Looper.getMainLooper());
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "playableConvert";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            a aVar = new a();
            aVar.parseJson(new JSONObject(str));
            final int i = aVar.f59472nm;
            arT.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.bj.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (C14070bj.this.arU != null) {
                        C14070bj.this.arU.mo61805ao(i);
                    }
                }
            });
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }
}
