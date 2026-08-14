package com.kwad.components.p890ad.reward.p944g;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13963f;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.monitor.InterfaceC13347a;
import com.kwad.components.p890ad.reward.monitor.RewardLoadCallbackType;
import com.kwad.components.p890ad.reward.monitor.RewardMonitorInfo;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.ServiceProvider;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.g.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13293c {

    /* JADX INFO: renamed from: jP */
    private long f56705jP;

    /* JADX INFO: renamed from: vK */
    private KsLoadManager.RewardVideoAdListener f56706vK;

    public C13293c(long j, KsLoadManager.RewardVideoAdListener rewardVideoAdListener) {
        this.f56705jP = j;
        this.f56706vK = rewardVideoAdListener;
    }

    public final void onError(int i, String str) {
        KsLoadManager.RewardVideoAdListener rewardVideoAdListener = this.f56706vK;
        if (rewardVideoAdListener != null) {
            rewardVideoAdListener.onError(i, str);
        }
        C13350d.m61346a(true, (AdTemplate) null, (InterfaceC13347a) RewardLoadCallbackType.LOAD_ERROR, this.f56705jP, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    /* JADX INFO: renamed from: b */
    public final void m61120b(AdTemplate adTemplate, @Nullable List<KsRewardVideoAd> list) {
        C13350d.m61346a(true, adTemplate, (InterfaceC13347a) RewardLoadCallbackType.LOAD_SUCCESS_BEFORE, this.f56705jP, (InterfaceC15341a<RewardMonitorInfo>) null);
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace != null && stackTrace.length > 3 && adTemplate != null) {
            adTemplate.mDataLoadTraceElement = C13963f.m64695a(stackTrace[2]);
        }
        KsLoadManager.RewardVideoAdListener rewardVideoAdListener = this.f56706vK;
        if (rewardVideoAdListener != null) {
            rewardVideoAdListener.onRewardVideoResult(list);
        }
        C13350d.m61346a(true, adTemplate, (InterfaceC13347a) RewardLoadCallbackType.LOAD_SUCCESS, this.f56705jP, (InterfaceC15341a<RewardMonitorInfo>) null);
    }

    /* JADX INFO: renamed from: b */
    public final void m61121b(AdTemplate adTemplate, @Nullable List<KsRewardVideoAd> list, long j) {
        C13350d.m61346a(true, adTemplate, (InterfaceC13347a) RewardLoadCallbackType.LOAD_CACHE_SUCCESS_BEFORE, this.f56705jP, (InterfaceC15341a<RewardMonitorInfo>) null);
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
        KsLoadManager.RewardVideoAdListener rewardVideoAdListener = this.f56706vK;
        if (rewardVideoAdListener != null) {
            rewardVideoAdListener.onRewardVideoAdLoad(list);
        }
        C13350d.m61346a(true, adTemplate, (InterfaceC13347a) RewardLoadCallbackType.LOAD_CACHE_SUCCESS, this.f56705jP, (InterfaceC15341a<RewardMonitorInfo>) null);
    }
}
