package com.kwad.components.p890ad.fullscreen;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13963f;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.monitor.InterfaceC13347a;
import com.kwad.components.p890ad.reward.monitor.RewardLoadCallbackType;
import com.kwad.components.p890ad.reward.monitor.RewardMonitorInfo;
import com.kwad.sdk.api.KsFullScreenVideoAd;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.ServiceProvider;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13157e {

    /* JADX INFO: renamed from: jP */
    private long f55765jP;

    /* JADX INFO: renamed from: jQ */
    private KsLoadManager.FullScreenVideoAdListener f55766jQ;

    public C13157e(long j, KsLoadManager.FullScreenVideoAdListener fullScreenVideoAdListener) {
        this.f55765jP = j;
        this.f55766jQ = fullScreenVideoAdListener;
    }

    public final void onError(int i, String str) {
        KsLoadManager.FullScreenVideoAdListener fullScreenVideoAdListener = this.f55766jQ;
        if (fullScreenVideoAdListener != null) {
            fullScreenVideoAdListener.onError(i, str);
        }
        C13350d.m61346a(false, (AdTemplate) null, (InterfaceC13347a) RewardLoadCallbackType.LOAD_ERROR, this.f55765jP, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m60067a(AdTemplate adTemplate, @Nullable List<KsFullScreenVideoAd> list) {
        C13350d.m61346a(false, adTemplate, (InterfaceC13347a) RewardLoadCallbackType.LOAD_SUCCESS_BEFORE, this.f55765jP, (InterfaceC15341a<RewardMonitorInfo>) null);
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace != null && stackTrace.length > 3 && adTemplate != null) {
            adTemplate.mDataLoadTraceElement = C13963f.m64695a(stackTrace[2]);
        }
        KsLoadManager.FullScreenVideoAdListener fullScreenVideoAdListener = this.f55766jQ;
        if (fullScreenVideoAdListener != null) {
            fullScreenVideoAdListener.onFullScreenVideoResult(list);
        }
        C13350d.m61346a(false, adTemplate, (InterfaceC13347a) RewardLoadCallbackType.LOAD_SUCCESS, this.f55765jP, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m60068a(AdTemplate adTemplate, @Nullable List<KsFullScreenVideoAd> list, long j) {
        C13350d.m61346a(false, adTemplate, (InterfaceC13347a) RewardLoadCallbackType.LOAD_CACHE_SUCCESS_BEFORE, this.f55765jP, (InterfaceC15341a<RewardMonitorInfo>) null);
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace != null && stackTrace.length > 3 && adTemplate != null) {
            adTemplate.mDataCacheTraceElement = C13963f.m64695a(stackTrace[2]);
        }
        if (adTemplate != null) {
            try {
                C14478d.m66874a(C15136e.m69162eI(adTemplate), SystemClock.elapsedRealtime() - j, 2);
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
        KsLoadManager.FullScreenVideoAdListener fullScreenVideoAdListener = this.f55766jQ;
        if (fullScreenVideoAdListener != null) {
            fullScreenVideoAdListener.onFullScreenVideoAdLoad(list);
        }
        C13350d.m61346a(false, adTemplate, (InterfaceC13347a) RewardLoadCallbackType.LOAD_CACHE_SUCCESS, this.f55765jP, (InterfaceC15341a<RewardMonitorInfo>) null);
    }
}
