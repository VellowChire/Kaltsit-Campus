package com.kwad.components.p890ad.p920i;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.internal.api.InterfaceC13756a;
import com.kwad.components.core.p1001j.C13761a;
import com.kwad.components.core.p1001j.C13763c;
import com.kwad.components.core.p976e.p977a.AbstractC13592c;
import com.kwad.components.core.p976e.p977a.C13594e;
import com.kwad.components.p890ad.p892b.p893a.InterfaceC13028b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15554ai;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.i.c */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC13167c implements Runnable {

    /* JADX INFO: renamed from: rB */
    private static final Handler f55816rB = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: rF */
    private static volatile boolean f55817rF;

    /* JADX INFO: renamed from: rC */
    private final long f55818rC;

    /* JADX INFO: renamed from: rD */
    private final AdTemplate f55819rD;

    /* JADX INFO: renamed from: rE */
    private boolean f55820rE = false;

    /* JADX INFO: renamed from: rG */
    @Nullable
    private C13168d f55821rG;

    public static /* synthetic */ boolean access$002(boolean z) {
        f55817rF = false;
        return false;
    }

    public RunnableC13167c(@NonNull InterfaceC13756a interfaceC13756a) {
        AdTemplate adTemplate = interfaceC13756a.getAdTemplate();
        this.f55819rD = adTemplate;
        long jM68969di = C15132a.m68969di(C15136e.m69168eO(adTemplate));
        this.f55818rC = jM68969di;
        C14994c.m68247d("PushAdManager", "PushAdManager create adTemplate: " + adTemplate.hashCode() + ", " + jM68969di);
    }

    /* JADX INFO: renamed from: gh */
    public final void m60129gh() {
        C14994c.m68256w("PushAdManager", "startRequestPushAd processingPush: " + f55817rF);
        if (f55817rF || this.f55819rD.mAdScene == null) {
            return;
        }
        f55817rF = true;
        C13761a.m63948b(this.f55819rD.mAdScene, new C13761a.a() { // from class: com.kwad.components.ad.i.c.1
            @Override // com.kwad.components.core.p1001j.C13761a.a
            public final void onRequestResult(int i) {
            }

            @Override // com.kwad.components.core.p1001j.C13761a.a
            public final void onError(int i, String str) {
                C14994c.m68247d("PushAdManager", "onError: " + str);
                RunnableC13167c.access$002(false);
            }

            @Override // com.kwad.components.core.p1001j.C13761a.a
            /* JADX INFO: renamed from: e */
            public final void mo60131e(@Nullable List<C13763c> list) {
                C14994c.m68247d("PushAdManager", "onInnerAdLoad: " + list);
                if (list != null && list.size() > 0) {
                    AdTemplate adTemplate = list.get(0).getAdTemplate();
                    if (C15132a.m68967dg(C15136e.m69168eO(adTemplate))) {
                        C14994c.m68247d("PushAdManager", "loadPushTK");
                        RunnableC13167c.this.f55821rG = new C13168d(ServiceProvider.getContext(), adTemplate);
                        return;
                    }
                    RunnableC13167c.access$002(false);
                    C14994c.m68247d("PushAdManager", "pushAdInfo templateId invalid");
                    return;
                }
                RunnableC13167c.access$002(false);
            }
        });
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C13594e.m63099pu().isShowing()) {
            C13594e.m63099pu().m63101a(new AbstractC13592c() { // from class: com.kwad.components.ad.i.c.2
                @Override // com.kwad.components.core.p976e.p977a.AbstractC13592c, com.kwad.components.core.p976e.p977a.InterfaceC13591b
                /* JADX INFO: renamed from: gk */
                public final void mo60132gk() {
                    C13594e.m63099pu().m63103b(this);
                    RunnableC13167c.this.m60127gi();
                }
            });
        } else {
            m60127gi();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: gi */
    public void m60127gi() {
        C13168d c13168d;
        if (!C13166b.m60111gd().m60119gf()) {
            C14994c.m68247d("PushAdManager", "run preCheckResult false");
            return;
        }
        f55817rF = false;
        if (this.f55820rE || (c13168d = this.f55821rG) == null || !c13168d.m60139gn()) {
            return;
        }
        this.f55820rE = true;
        this.f55821rG.m60138c(new InterfaceC13028b() { // from class: com.kwad.components.ad.i.c.3
            @Override // com.kwad.components.p890ad.p892b.p893a.InterfaceC13028b
            /* JADX INFO: renamed from: Y */
            public final void mo59041Y() {
                C15554ai.m70925be(System.currentTimeMillis());
                C13169e.m60142gq().m60146gm();
            }

            @Override // com.kwad.components.p890ad.p892b.p893a.InterfaceC13028b
            /* JADX INFO: renamed from: Z */
            public final void mo59042Z() {
                C14994c.m68247d("PushAdManager", "onAdClose: ");
                C13169e.m60142gq().m60147go();
                C13166b.m60111gd().m60114a(RunnableC13167c.this);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final void m60128d(InterfaceC13756a interfaceC13756a) {
        AdTemplate adTemplate = interfaceC13756a.getAdTemplate();
        if (!adTemplate.equals(this.f55819rD)) {
            C14994c.m68247d("PushAdManager", "onAdExit not current ad");
            return;
        }
        C14994c.m68247d("PushAdManager", "onAdExit showPushAdDelayTime: " + this.f55818rC + ", adTemplate: " + adTemplate.hashCode());
        if (interfaceC13756a.supportPushAd()) {
            m60125a(1000001, this, this.f55818rC);
        }
    }

    /* JADX INFO: renamed from: gj */
    public final void m60130gj() {
        C14994c.m68247d("PushAdManager", "onOutSDKPage: ");
        if (f55816rB.hasMessages(1000001)) {
            return;
        }
        C14994c.m68247d("PushAdManager", "onOutSDKPage: sendMessageDelay MSG_WHAT_PAGE_OUT");
        m60125a(1000002, this, 500L);
    }

    /* JADX INFO: renamed from: a */
    private static void m60125a(int i, Runnable runnable, long j) {
        Handler handler = f55816rB;
        Message messageObtain = Message.obtain(handler, runnable);
        messageObtain.what = i;
        handler.sendMessageDelayed(messageObtain, j);
    }
}
