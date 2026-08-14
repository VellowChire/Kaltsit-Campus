package com.kwad.components.p890ad.p917h.p918a.p919a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.p890ad.interstitial.p922b.C13182b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15240a;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.ad.h.a.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13164b implements InterfaceC15240a {

    /* JADX INFO: renamed from: rf */
    public static int f55792rf = 1;

    /* JADX INFO: renamed from: rg */
    public static int f55793rg = 2;

    /* JADX INFO: renamed from: re */
    private InterfaceC15242c f55794re;

    /* JADX INFO: renamed from: rh */
    private int f55795rh;

    /* JADX INFO: renamed from: ri */
    private int f55796ri;

    /* JADX INFO: renamed from: rk */
    private b f55798rk;

    /* JADX INFO: renamed from: rj */
    private c f55797rj = new c(this, 0);

    /* JADX INFO: renamed from: rl */
    @Nullable
    private Runnable f55799rl = null;

    /* JADX INFO: renamed from: com.kwad.components.ad.h.a.a.b$a */
    @KsJson
    public static class a extends C15131a {

        /* JADX INFO: renamed from: rn */
        public int f55801rn;

        /* JADX INFO: renamed from: ro */
        public int f55802ro;
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.h.a.a.b$b */
    public interface b {
        /* JADX INFO: renamed from: ab */
        void mo60102ab(int i);
    }

    private C13164b(int i, int i2) {
        this.f55795rh = i;
        this.f55796ri = i2;
    }

    @Nullable
    /* JADX INFO: renamed from: M */
    public static C13164b m60094M(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (!(!C15132a.m68879bi(adInfoM69168eO))) {
            return null;
        }
        if (C15132a.m68861bQ(adInfoM69168eO)) {
            return new C13164b(f55793rg, m60097f(adInfoM69168eO));
        }
        int i = adInfoM69168eO.adInsertScreenInfo.autoCloseTime;
        if (i > 0) {
            return new C13164b(f55792rf, i);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static int m60097f(AdInfo adInfo) {
        int iM60207b = C13182b.m60207b(adInfo);
        if (iM60207b <= 0) {
            iM60207b = 60;
        }
        int i = adInfo.adInsertScreenInfo.autoCloseTime;
        return i > 0 ? Math.min(iM60207b, i) : iM60207b;
    }

    /* JADX INFO: renamed from: a */
    public final void m60098a(b bVar) {
        this.f55798rk = bVar;
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    @NonNull
    public final String getKey() {
        return "registerTimerListener";
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    /* JADX INFO: renamed from: a */
    public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
        this.f55794re = interfaceC15242c;
        Runnable runnable = this.f55799rl;
        if (runnable != null) {
            runnable.run();
            this.f55799rl = null;
        }
    }

    @Override // com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
    public final void onDestroy() {
        this.f55794re = null;
    }

    /* JADX INFO: renamed from: az */
    public final void m60099az() {
        C14994c.m68247d("RegisterTimer", "startTimer: mCallBackFunction: " + this.f55794re);
        if (this.f55794re == null) {
            this.f55799rl = new Runnable() { // from class: com.kwad.components.ad.h.a.a.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    C13164b.this.m60099az();
                }
            };
        } else {
            this.f55797rj.m60103ah(this.f55796ri);
            C15599by.runOnUiThread(this.f55797rj);
        }
    }

    /* JADX INFO: renamed from: gb */
    public final void m60100gb() {
        this.f55797rj.m60104z(true);
    }

    /* JADX INFO: renamed from: gc */
    public final void m60101gc() {
        this.f55797rj.m60104z(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ag */
    public void m60096ag(int i) {
        C14994c.m68247d("RegisterTimer", "updateTimer: " + i + ", mCallBackFunction: " + this.f55794re);
        if (i >= 0 && this.f55794re != null) {
            b bVar = this.f55798rk;
            if (bVar != null && i == 0) {
                bVar.mo60102ab(this.f55795rh);
            }
            a aVar = new a();
            aVar.f55802ro = i;
            aVar.f55801rn = this.f55795rh;
            InterfaceC15242c interfaceC15242c = this.f55794re;
            if (interfaceC15242c != null) {
                interfaceC15242c.mo64925b(aVar);
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.h.a.a.b$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: rp */
        private boolean f55804rp;

        /* JADX INFO: renamed from: rq */
        private int f55805rq;

        private c() {
            this.f55804rp = false;
            this.f55805rq = -1;
        }

        public /* synthetic */ c(C13164b c13164b, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            C14994c.m68247d("RegisterTimer", "TimerRunnable run timerPaused:  " + this.f55804rp + ", currentTime: " + this.f55805rq);
            if (this.f55804rp) {
                C15599by.m71276a(this, null, 1000L);
                return;
            }
            int i = this.f55805rq;
            if (i < 0) {
                return;
            }
            C13164b.this.m60096ag(i);
            this.f55805rq--;
            C15599by.m71276a(this, null, 1000L);
        }

        /* JADX INFO: renamed from: ah */
        public final void m60103ah(int i) {
            this.f55805rq = i;
        }

        /* JADX INFO: renamed from: z */
        public final void m60104z(boolean z) {
            this.f55804rp = z;
        }
    }
}
