package com.kwad.components.p890ad.reward.monitor;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13963f;
import com.kwad.components.core.proxy.PageCreateStage;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwai.adclient.kscommerciallogger.model.C15673a;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.monitor.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13350d {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static boolean m61370r(long j) {
        return j == -1;
    }

    /* JADX INFO: renamed from: a */
    public static void m61340a(final boolean z, final long j) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66782a(z, new RewardMonitorInfo().setLoadStatus(1).setPosId(j), C15673a.buA);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m61350b(final boolean z, final long j) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.12
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66782a(z, new RewardMonitorInfo().setLoadStatus(5).setPosId(j), C15673a.buA);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static void m61358c(final boolean z, final long j) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.23
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66782a(z, new RewardMonitorInfo().setLoadStatus(6).setPosId(j), C15673a.buA);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m61342a(final boolean z, @NonNull final AdTemplate adTemplate, final int i, final long j) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.26
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13350d.m61352b(z, adTemplate, i, j);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m61352b(boolean z, @NonNull AdTemplate adTemplate, int i, long j) {
        long loadDataTime = (j <= 0 || adTemplate.getLoadDataTime() <= 0) ? -1L : adTemplate.getLoadDataTime() - j;
        long j2 = m61349a(loadDataTime) ? -1L : loadDataTime;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66782a(z, new RewardMonitorInfo().setLoadStatus(2).setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setAdCount(i).setLoadDataDuration(j2).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setVideoDuration(C15132a.m68776N(adInfoM69168eO) * 1000).setAdTemplate(adTemplate), C15673a.buA);
    }

    /* JADX INFO: renamed from: d */
    public static void m61361d(final boolean z, @NonNull final AdTemplate adTemplate) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.27
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C14471c.m66782a(z, new RewardMonitorInfo().setLoadStatus(7).setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setVideoDuration(C15132a.m68776N(adInfoM69168eO) * 1000).setAdTemplate(adTemplate), C15673a.buA);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static void m61359c(final boolean z, final AdTemplate adTemplate, final int i, final long j) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.28
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13350d.m61362d(z, adTemplate, i, j);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static void m61362d(boolean z, AdTemplate adTemplate, int i, long j) {
        adTemplate.setDownloadFinishTime(SystemClock.elapsedRealtime());
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        long loadDataTime = adTemplate.getLoadDataTime() - j;
        long downloadFinishTime = adTemplate.getDownloadFinishTime() - adTemplate.getLoadDataTime();
        long downloadFinishTime2 = adTemplate.getDownloadFinishTime() - j;
        if (m61349a(loadDataTime, downloadFinishTime, downloadFinishTime2)) {
            loadDataTime = -1;
            downloadFinishTime = -1;
            downloadFinishTime2 = -1;
        }
        C14471c.m66782a(z, new RewardMonitorInfo().setLoadStatus(3).setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setAdCount(i).setLoadDataDuration(loadDataTime).setDownloadDuration(downloadFinishTime).setTotalDuration(downloadFinishTime2).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setVideoDuration(C15132a.m68776N(adInfoM69168eO) * 1000).setAdTemplate(adTemplate), C15673a.buA);
    }

    /* JADX INFO: renamed from: a */
    public static void m61339a(final boolean z, final int i, final String str, final long j) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.29
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66782a(z, new RewardMonitorInfo().setLoadStatus(4).setErrorCode(i).setErrorMsg(str).setPosId(j), C15673a.buw);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m61347a(final boolean z, final AdTemplate adTemplate, final String str) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.30
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C14471c.m66794b(z, new RewardMonitorInfo().setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setVideoDuration(C15132a.m68776N(adInfoM69168eO) * 1000).setErrorMsg(str).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m61343a(final boolean z, final AdTemplate adTemplate, final long j) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.31
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13350d.m61345a(z, adTemplate, j, (AdGlobalConfigInfo) null);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m61345a(final boolean z, final AdTemplate adTemplate, final long j, final AdGlobalConfigInfo adGlobalConfigInfo) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13350d.m61354b(z, adTemplate, j, adGlobalConfigInfo);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m61354b(boolean z, AdTemplate adTemplate, long j, AdGlobalConfigInfo adGlobalConfigInfo) {
        long loadDataTime = adTemplate.getLoadDataTime();
        long downloadFinishTime = adTemplate.getDownloadFinishTime();
        long j2 = loadDataTime > 0 ? j - loadDataTime : 0L;
        long j3 = downloadFinishTime > 0 ? j - downloadFinishTime : 0L;
        int i = (adGlobalConfigInfo == null || adGlobalConfigInfo.neoPageType == 1) ? 3 : 0;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        C14471c.m66798c(z, new RewardMonitorInfo().setPageStatus(1).setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setAdSceneType(i).setDataLoadInterval(j2).setDataDownloadInterval(j3).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setVideoDuration(C15132a.m68776N(adInfoM69168eO) * 1000).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: e */
    public static void m61363e(final boolean z, final AdTemplate adTemplate) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C14471c.m66798c(z, new RewardMonitorInfo().setPageStatus(6).setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setVideoDuration(C15132a.m68776N(adInfoM69168eO) * 1000).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static void m61364f(final boolean z, final AdTemplate adTemplate) {
        if (adTemplate == null) {
            return;
        }
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.4
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C14471c.m66798c(z, new RewardMonitorInfo().setPageStatus(5).setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setVideoDuration(C15132a.m68776N(adInfoM69168eO) * 1000).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: X */
    public static void m61332X(final AdTemplate adTemplate) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C14471c.m66798c(true, (AbstractC14472a) new RewardMonitorInfo().setPageStatus(7).setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: Y */
    public static void m61333Y(final AdTemplate adTemplate) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.6
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C14471c.m66798c(true, (AbstractC14472a) new RewardMonitorInfo().setPageStatus(8).setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static void m61357c(final AdTemplate adTemplate, final int i, final String str) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.7
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C14471c.m66798c(true, (AbstractC14472a) new RewardMonitorInfo().setPageStatus(9).setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setErrorMsg(str).setErrorCode(i).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static void m61365g(final boolean z, final AdTemplate adTemplate) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.8
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66807g(new RewardWebViewInfo().setEvent("ad_show").setSceneId(z ? "ad_reward" : "ad_fullscreen").setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m61335a(final AdTemplate adTemplate, final boolean z, final String str) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.9
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66807g(new RewardWebViewInfo().setPageType(str).setEvent("webview_init").setSceneId(z ? "ad_reward" : "ad_fullscreen").setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m61336a(final AdTemplate adTemplate, final boolean z, final String str, final String str2) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.10
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66807g(new RewardWebViewInfo().setPageType(str).setEvent("webview_load_url").setSceneId(z ? "ad_reward" : "ad_fullscreen").setUrl(str2).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m61338a(final AdTemplate adTemplate, final boolean z, final String str, final String str2, final long j, final int i) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.11
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66807g(new RewardWebViewInfo().setPageType(str).setEvent("webview_timeout").setSceneId(z ? "ad_reward" : "ad_fullscreen").setDurationMs(j).setTimeType(i).setUrl(str2).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m61337a(final AdTemplate adTemplate, final boolean z, final String str, final String str2, final long j) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.13
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66807g(new RewardWebViewInfo().setPageType(str).setEvent("webview_load_finish").setSceneId(z ? "ad_reward" : "ad_fullscreen").setDurationMs(j).setUrl(str2).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m61353b(final boolean z, final AdTemplate adTemplate, final long j) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.14
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                long j2 = -1;
                if (!C13350d.m61370r(j)) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                    if (!C13350d.m61349a(jElapsedRealtime)) {
                        j2 = jElapsedRealtime;
                    }
                }
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C14471c.m66798c(z, new RewardMonitorInfo().setPageStatus(2).setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setRenderDuration(j2).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setVideoDuration(C15132a.m68776N(adInfoM69168eO) * 1000).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public static void m61366h(final boolean z, final AdTemplate adTemplate) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.15
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C14471c.m66798c(z, new RewardMonitorInfo().setPageStatus(3).setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setVideoDuration(C15132a.m68776N(adInfoM69168eO) * 1000).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m61355b(final boolean z, final AdTemplate adTemplate, final String str) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.16
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C14471c.m66798c(z, new RewardMonitorInfo().setPageStatus(4).setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setVideoDuration(C15132a.m68776N(adInfoM69168eO) * 1000).setInterceptReason(str).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m61346a(final boolean z, @Nullable final AdTemplate adTemplate, final InterfaceC13347a interfaceC13347a, final long j, @Nullable InterfaceC15341a<RewardMonitorInfo> interfaceC15341a) {
        final InterfaceC15341a interfaceC15341a2 = null;
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.17
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                RewardMonitorInfo posId = new RewardMonitorInfo().setCallbackType(interfaceC13347a.getTypeValue()).setAdTemplate(adTemplate).setPosId(j);
                InterfaceC15341a interfaceC15341a3 = interfaceC15341a2;
                if (interfaceC15341a3 != null) {
                    interfaceC15341a3.accept(posId);
                }
                C14471c.m66803e(z, posId);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m61341a(final boolean z, final InterfaceC13347a interfaceC13347a, final AdTemplate adTemplate, @Nullable final InterfaceC15341a<RewardMonitorInfo> interfaceC15341a) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.18
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13350d.m61351b(z, interfaceC13347a, adTemplate, (InterfaceC15341a<RewardMonitorInfo>) interfaceC15341a);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m61351b(boolean z, InterfaceC13347a interfaceC13347a, AdTemplate adTemplate, @Nullable InterfaceC15341a<RewardMonitorInfo> interfaceC15341a) {
        if (adTemplate == null) {
            return;
        }
        RewardMonitorInfo adTemplate2 = new RewardMonitorInfo().setMaterialType(C15132a.m68881bk(C15136e.m69168eO(adTemplate))).setCallbackType(interfaceC13347a.getTypeValue()).setAdTemplate(adTemplate);
        if (interfaceC15341a != null) {
            interfaceC15341a.accept(adTemplate2);
        }
        C14471c.m66801d(z, adTemplate2);
    }

    /* JADX INFO: renamed from: a */
    public static void m61344a(final boolean z, final AdTemplate adTemplate, final long j, final int i, final long j2) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.19
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C14471c.m66806f(z, new RewardMonitorInfo().setLoadType(adTemplate.isLoadFromCache() ? 2 : 1).setCurrentDuration(j).setErrorCode(i).setErrorMsg(String.valueOf(j2)).setDownloadType(adTemplate.getDownloadType()).setDownloadSize(adTemplate.getDownloadSize()).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setVideoDuration(C15132a.m68778O(adInfoM69168eO)).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public static void m61367i(final boolean z, @Nullable final AdTemplate adTemplate) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.20
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13350d.m61369j(z, adTemplate);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m61369j(boolean z, @Nullable AdTemplate adTemplate) {
        String str;
        if (adTemplate != null) {
            if (C13963f.m64696bl(adTemplate.mDataCacheTraceElement)) {
                str = "data_cache";
            } else if (C13963f.m64696bl(adTemplate.mDataLoadTraceElement)) {
                str = "data_load";
            }
        } else {
            str = "unknown";
        }
        C14471c.m66798c(z, new RewardMonitorInfo().setPageStatus(101).setLaunchFrom(str).setSubStage(PageCreateStage.START_LAUNCH.getStage()).setAdTemplate(adTemplate));
    }

    /* JADX INFO: renamed from: c */
    public static void m61360c(final boolean z, @Nullable final AdTemplate adTemplate, final String str) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.21
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66798c(z, new RewardMonitorInfo().setPageStatus(101).setSubStage(str).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m61348a(final boolean z, @Nullable final AdTemplate adTemplate, final String str, final String str2) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.22
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66798c(z, new RewardMonitorInfo().setPageStatus(101).setSubStage(str).setErrorMsg(str2).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m61334a(final AdTemplate adTemplate, final int i, final int i2, final boolean z) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.24
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C14471c.m66809h(new RewardMonitorInfo().setCreativeId(C15132a.m68774L(adInfoM69168eO)).setRewardType(!z ? 1 : 0).setTaskType(i).setTaskStep(i2).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setVideoDuration(C15132a.m68776N(adInfoM69168eO) * 1000).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public static void m61368j(final AdTemplate adTemplate, final int i, final int i2) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.monitor.d.25
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
                C14471c.m66811i(new RewardMonitorInfo().setPageStatus(10).setFraudVerifyType(i).setFraudVerifyCode(i2).setCreativeId(C15132a.m68774L(adInfoM69168eO)).setVideoUrl(C15132a.m68775M(adInfoM69168eO)).setAdTemplate(adTemplate));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m61349a(long... jArr) {
        for (long j : jArr) {
            if (j >= 60000) {
                return true;
            }
        }
        return false;
    }
}
