package com.kwad.components.p890ad.reward.retryReward;

import androidx.annotation.NonNull;
import com.kwad.components.p890ad.reward.retryReward.RewardRetryTaskParams;
import com.kwad.sdk.api.manager.RewardRetryTaskManager;
import com.kwad.sdk.api.model.KSAdInfoData;
import com.kwad.sdk.api.model.KSAdRewardRetryTaskResult;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15621i;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.retryReward.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13460g {
    /* JADX INFO: renamed from: a */
    public static synchronized void m62151a(final List<KSAdRewardRetryTaskResult> list, final RewardRetryTaskManager.RetryRewardResultListener retryRewardResultListener) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.retryReward.g.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                List list2 = list;
                if (list2 == null || list2.isEmpty()) {
                    return;
                }
                C14994c.m68247d("RewardRetryTaskNetWorker", "requestIndustryInfo start");
                new AbstractC15096l<RewardRetryTaskNetRequest, RewardRetryTaskParams>() { // from class: com.kwad.components.ad.reward.retryReward.g.1.1
                    @Override // com.kwad.sdk.core.network.AbstractC15096l
                    @NonNull
                    public final /* synthetic */ BaseResultData parseData(String str) {
                        return m62152aa(str);
                    }

                    @NonNull
                    /* JADX INFO: renamed from: aa */
                    private static RewardRetryTaskParams m62152aa(String str) {
                        RewardRetryTaskParams rewardRetryTaskParams = new RewardRetryTaskParams();
                        try {
                            rewardRetryTaskParams.parseJson(new JSONObject(str));
                        } catch (Throwable th) {
                            ServiceProvider.reportSdkCaughtException(th);
                        }
                        return rewardRetryTaskParams;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.core.network.AbstractC15071a
                    @NonNull
                    /* JADX INFO: renamed from: kL, reason: merged with bridge method [inline-methods] */
                    public RewardRetryTaskNetRequest createRequest() {
                        return new RewardRetryTaskNetRequest(list);
                    }
                }.request(new AbstractC15099o<RewardRetryTaskNetRequest, RewardRetryTaskParams>() { // from class: com.kwad.components.ad.reward.retryReward.g.1.2
                    @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
                    public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                        m62155a((RewardRetryTaskParams) baseResultData);
                    }

                    /* JADX INFO: renamed from: a */
                    private void m62155a(@NonNull RewardRetryTaskParams rewardRetryTaskParams) {
                        KSAdInfoData kSAdInfoData;
                        String llsid;
                        RewardRetryTaskParams.C13453a c13453a;
                        C14994c.m68247d("RewardRetryTaskNetWorker", "rewardTask query successfully");
                        try {
                            Map<Long, RewardRetryTaskParams.C13453a> taskResultMap = rewardRetryTaskParams.getTaskResultMap();
                            if (taskResultMap.keySet().isEmpty()) {
                                return;
                            }
                            for (KSAdRewardRetryTaskResult kSAdRewardRetryTaskResult : list) {
                                if (kSAdRewardRetryTaskResult != null && (kSAdInfoData = kSAdRewardRetryTaskResult.ksAdInfoData) != null && (llsid = kSAdInfoData.getLlsid()) != null && (c13453a = taskResultMap.get(Long.valueOf(Long.parseLong(llsid)))) != null) {
                                    kSAdRewardRetryTaskResult.conversionStatus = c13453a.conversionStatus;
                                }
                            }
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            retryRewardResultListener.onSuccess(list);
                        } catch (Throwable th) {
                            ServiceProvider.reportSdkCaughtException(th);
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onError(@NonNull RewardRetryTaskNetRequest rewardRetryTaskNetRequest, int i, String str) {
                        super.onError(rewardRetryTaskNetRequest, i, str);
                        C14994c.m68247d("RewardRetryTaskNetWorker", "onError errorCode=" + i + " errorMsg=" + str);
                        retryRewardResultListener.onError(i, str);
                    }
                });
            }
        });
    }
}
