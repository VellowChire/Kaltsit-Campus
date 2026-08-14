package com.kwad.components.core.webview.jshandler;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ba */
/* JADX INFO: loaded from: classes5.dex */
public final class C14061ba implements InterfaceC15240a {
    private InterfaceC15242c apx;
    private final Handler aqd = new Handler(Looper.getMainLooper());
    private final c arx;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ba$a */
    @KsJson
    public static final class a extends C15131a implements InterfaceC14555b {
        public int likeUserCount;
        public long liveDuration;
        public int status;
        public long totalWatchingDuration;
        public int watchingUserCount;
        public String displayWatchingUserCount = "0";
        public String displayLikeUserCount = "0";
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ba$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo59860a(b bVar);
    }

    public C14061ba(c cVar) {
        this.arx = cVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerLiveListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.apx = interfaceC15242c;
        this.aqd.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.webview.jshandler.ba.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14061ba.this.arx.mo59860a(new b(C14061ba.this.apx));
            }
        });
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.apx = null;
        this.aqd.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.webview.jshandler.ba$b */
    public static final class b {
        WeakReference<InterfaceC15242c> arz;

        public b(InterfaceC15242c interfaceC15242c) {
            this.arz = new WeakReference<>(interfaceC15242c);
        }

        /* JADX INFO: renamed from: a */
        public final void m65098a(a aVar) {
            InterfaceC15242c interfaceC15242c = this.arz.get();
            if (interfaceC15242c != null) {
                interfaceC15242c.mo64925b(aVar);
            }
        }
    }
}
