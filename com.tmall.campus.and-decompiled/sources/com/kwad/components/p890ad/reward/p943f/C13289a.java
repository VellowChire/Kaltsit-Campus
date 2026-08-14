package com.kwad.components.p890ad.reward.p943f;

import androidx.annotation.NonNull;
import com.kwad.components.core.video.InterfaceC14007h;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.components.offline.api.core.adlive.listener.AdLiveCallerContextListener;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener;
import com.kwad.components.offline.api.core.adlive.listener.OnAdLiveResumeInterceptor;
import com.kwad.components.offline.api.core.adlive.model.LiveShopItemInfo;
import com.kwad.components.p890ad.p931k.AbstractC13218a;
import com.kwad.components.p890ad.reward.monitor.C13348b;
import com.kwad.components.p890ad.reward.monitor.LivePlayMonitorType;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.ServiceProvider;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.f.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13289a extends AbstractC13218a<InterfaceC14007h> {

    /* JADX INFO: renamed from: ir */
    private IAdLivePlayModule f56585ir;
    private AdInfo mAdInfo;

    /* JADX INFO: renamed from: vA */
    private AdLivePlayStateListener f56586vA;

    /* JADX INFO: renamed from: vy */
    private List<InterfaceC14007h> f56587vy;

    /* JADX INFO: renamed from: vz */
    private long f56588vz;

    public C13289a(@NonNull AdTemplate adTemplate, IAdLivePlayModule iAdLivePlayModule, AdInfo adInfo) {
        super(adTemplate);
        this.f56587vy = new CopyOnWriteArrayList();
        this.f56588vz = 30000L;
        this.f56586vA = new AdLivePlayStateListener() { // from class: com.kwad.components.ad.reward.f.a.1
            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePrepared() {
                C13289a.this.m61005b(new InterfaceC15341a<InterfaceC14007h>() { // from class: com.kwad.components.ad.reward.f.a.1.1
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    public final /* synthetic */ void accept(InterfaceC14007h interfaceC14007h) {
                        m61007c(interfaceC14007h);
                    }

                    /* JADX INFO: renamed from: c */
                    private static void m61007c(InterfaceC14007h interfaceC14007h) {
                        interfaceC14007h.onMediaPrepared();
                    }
                });
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayProgress(final long j) {
                C13289a.this.m61005b(new InterfaceC15341a<InterfaceC14007h>() { // from class: com.kwad.components.ad.reward.f.a.1.2
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                    public void accept(InterfaceC14007h interfaceC14007h) {
                        interfaceC14007h.onMediaPlayProgress(C13289a.this.f56588vz, j);
                    }
                });
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayStart() {
                C13289a.this.m61005b(new InterfaceC15341a<InterfaceC14007h>() { // from class: com.kwad.components.ad.reward.f.a.1.3
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    public final /* synthetic */ void accept(InterfaceC14007h interfaceC14007h) {
                        m61009c(interfaceC14007h);
                    }

                    /* JADX INFO: renamed from: c */
                    private static void m61009c(InterfaceC14007h interfaceC14007h) {
                        interfaceC14007h.onMediaPlayStart();
                    }
                });
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayResume() {
                C13289a.this.m61005b(new InterfaceC15341a<InterfaceC14007h>() { // from class: com.kwad.components.ad.reward.f.a.1.4
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    public final /* synthetic */ void accept(InterfaceC14007h interfaceC14007h) {
                        m61010c(interfaceC14007h);
                    }

                    /* JADX INFO: renamed from: c */
                    private static void m61010c(InterfaceC14007h interfaceC14007h) {
                        interfaceC14007h.onLivePlayResume();
                    }
                });
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayPause() {
                C13289a.this.m61005b(new InterfaceC15341a<InterfaceC14007h>() { // from class: com.kwad.components.ad.reward.f.a.1.5
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    public final /* synthetic */ void accept(InterfaceC14007h interfaceC14007h) {
                        m61011c(interfaceC14007h);
                    }

                    /* JADX INFO: renamed from: c */
                    private static void m61011c(InterfaceC14007h interfaceC14007h) {
                        interfaceC14007h.onMediaPlayPaused();
                    }
                });
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayCompleted() {
                C13289a.this.m61005b(new InterfaceC15341a<InterfaceC14007h>() { // from class: com.kwad.components.ad.reward.f.a.1.6
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    public final /* synthetic */ void accept(InterfaceC14007h interfaceC14007h) {
                        m61012c(interfaceC14007h);
                    }

                    /* JADX INFO: renamed from: c */
                    private static void m61012c(InterfaceC14007h interfaceC14007h) {
                        interfaceC14007h.onMediaPlayCompleted();
                    }
                });
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLivePlayEnd() {
                C13289a.this.m61005b(new InterfaceC15341a<InterfaceC14007h>() { // from class: com.kwad.components.ad.reward.f.a.1.7
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    public final /* synthetic */ void accept(InterfaceC14007h interfaceC14007h) {
                        m61013c(interfaceC14007h);
                    }

                    /* JADX INFO: renamed from: c */
                    private static void m61013c(InterfaceC14007h interfaceC14007h) {
                        interfaceC14007h.onLivePlayEnd();
                    }
                });
            }

            @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
            public final void onLiveAudioEnableChange(final boolean z) {
                C13289a.this.m61005b(new InterfaceC15341a<InterfaceC14007h>() { // from class: com.kwad.components.ad.reward.f.a.1.8
                    @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                    public final /* bridge */ /* synthetic */ void accept(InterfaceC14007h interfaceC14007h) {
                    }
                });
            }
        };
        this.f56585ir = iAdLivePlayModule;
        this.mAdInfo = adInfo;
        if (C15136e.m69162eI(adTemplate) == 2) {
            this.f56588vz = C15132a.m68827ak(C15136e.m69168eO(adTemplate));
        }
        this.f56585ir.registerAdLivePlayStateListener(this.f56586vA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m61005b(InterfaceC15341a<InterfaceC14007h> interfaceC15341a) {
        if (interfaceC15341a != null) {
            Iterator<InterfaceC14007h> it = this.f56587vy.iterator();
            while (it.hasNext()) {
                interfaceC15341a.accept(it.next());
            }
        }
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void resume() {
        this.f56585ir.resume();
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void skipToEnd() {
        this.f56585ir.skipToEnd();
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public final long getPlayDuration() {
        return this.f56585ir.getPlayDuration();
    }

    public final void registerAdLiveCallerContextListener(AdLiveCallerContextListener adLiveCallerContextListener) {
        this.f56585ir.registerAdLiveCallerContextListener(adLiveCallerContextListener);
    }

    public final void unRegisterAdLiveCallerContextListener(AdLiveCallerContextListener adLiveCallerContextListener) {
        this.f56585ir.unRegisterAdLiveCallerContextListener(adLiveCallerContextListener);
    }

    public final LiveShopItemInfo getCurrentShowShopItemInfo() {
        return this.f56585ir.getCurrentShowShopItemInfo();
    }

    public final void onResume() {
        this.f56585ir.onResume();
    }

    public final void onPause() {
        this.f56585ir.onPause();
    }

    /* JADX INFO: renamed from: iq */
    private void m61006iq() {
        try {
            this.f56587vy.clear();
            this.f56585ir.unRegisterAdLivePlayStateListener(this.f56586vA);
            this.f56585ir.onDestroy();
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            C13348b.m61325a(2, ServiceProvider.getAppId(), String.valueOf(C15132a.m68949cw(this.mAdInfo)), Long.valueOf(C15132a.m68951cy(this.mAdInfo)), LivePlayMonitorType.LIVE_PLAY_MODULE_RELEASE_INNER_EXCEPTION.getValue(), "LivePlayModule releaseInner error: " + th.getMessage());
        }
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void pause() {
        this.f56585ir.pause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo60550b(InterfaceC14007h interfaceC14007h) {
        if (interfaceC14007h != null) {
            this.f56587vy.add(interfaceC14007h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo60549a(InterfaceC14007h interfaceC14007h) {
        if (interfaceC14007h != null) {
            this.f56587vy.remove(interfaceC14007h);
        }
    }

    public final void removeInterceptor(OnAdLiveResumeInterceptor onAdLiveResumeInterceptor) {
        this.f56585ir.removeInterceptor(onAdLiveResumeInterceptor);
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void setAudioEnabled(boolean z, boolean z2) {
        this.f56585ir.setAudioEnabled(z, z2);
    }

    @Override // com.kwad.components.p890ad.p931k.AbstractC13218a
    public final void release() {
        super.release();
        m61006iq();
    }
}
