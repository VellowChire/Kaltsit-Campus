package com.kwad.components.p890ad.reward.retryReward;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13608c;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.sdk.api.manager.RewardRetryTaskManager;
import com.kwad.sdk.api.model.KSAdInfoData;
import com.kwad.sdk.api.model.KSAdRewardRetryTaskResult;
import com.kwad.sdk.core.adlog.C14547b;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15626n;
import com.kwad.sdk.wrapper.C15668m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class RewardRetryTaskManagerImpl implements RewardRetryTaskManager {
    private static final String TAG = "RewardRetryTaskCacheManager";

    private static Context getContext() {
        return ServiceProvider.m70651Ud();
    }

    private void performConvert(@NonNull final Context context, final AdTemplate adTemplate, C13609d c13609d, final RewardRetryTaskManager.RetryRewardConvertResultListener retryRewardConvertResultListener) {
        C13606a.a aVarM63200a = new C13606a.a(C15668m.wrapContextIfNeed(context)).m63206aJ(adTemplate).m63229b(c13609d).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.reward.retryReward.RewardRetryTaskManagerImpl.1
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                final C14553a c14553a = new C14553a();
                c14553a.aKI = 2;
                c14553a.adTemplate = adTemplate;
                C15557al.a aVar = new C15557al.a();
                aVar.m70965H(C15626n.getScreenWidth(context), C15626n.getScreenHeight(context));
                aVar.m70970j((int) (Math.random() * 100.0d), (int) (Math.random() * 100.0d));
                c14553a.m67216e(aVar);
                C13455b.m62127ac(adTemplate);
                retryRewardConvertResultListener.onSuccess();
                C14994c.m68247d(RewardRetryTaskManagerImpl.TAG, "开始上报track");
                GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.retryReward.RewardRetryTaskManagerImpl.1.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C14547b.m67079b(c14553a);
                    }
                });
            }
        });
        C13455b.m62128ad(adTemplate);
        C14994c.m68247d(TAG, "开始转化");
        C13608c.m63267q(aVarM63200a);
    }

    @Override // com.kwad.sdk.api.manager.RewardRetryTaskManager
    public void rewardAdRetryTaskUpdate(KSAdInfoData kSAdInfoData, RewardRetryTaskManager.RetryRewardConvertResultListener retryRewardConvertResultListener) {
        C14994c.m68247d(TAG, "rewardAdRetryTaskUpdate 接口调用");
        if (kSAdInfoData == null) {
            RewardRetryErrorCode rewardRetryErrorCode = RewardRetryErrorCode.REWARD_RETRY_TASK_EMPTY;
            retryRewardConvertResultListener.onError(rewardRetryErrorCode.code, rewardRetryErrorCode.msg);
            return;
        }
        C13459f c13459fM62143Z = C13457d.m62142kF().m62143Z(kSAdInfoData.getLlsid());
        if (c13459fM62143Z == null || c13459fM62143Z.mAdTemplate == null) {
            RewardRetryErrorCode rewardRetryErrorCode2 = RewardRetryErrorCode.REWARD_RETRY_TASK_TIME_OUT;
            retryRewardConvertResultListener.onError(rewardRetryErrorCode2.code, rewardRetryErrorCode2.msg);
        } else {
            C13455b.m62129b(c13459fM62143Z);
            performConvert(getContext(), c13459fM62143Z.mAdTemplate, new C13609d(c13459fM62143Z.mAdTemplate), retryRewardConvertResultListener);
        }
    }

    @Override // com.kwad.sdk.api.manager.RewardRetryTaskManager
    public void setRetryRewardResultListener(List<KSAdInfoData> list, final RewardRetryTaskManager.RetryRewardResultListener retryRewardResultListener) {
        C14994c.m68247d(TAG, "setRetryRewardResultListener 接口调用  count " + list.size());
        if (list.isEmpty()) {
            RewardRetryErrorCode rewardRetryErrorCode = RewardRetryErrorCode.REWARD_RETRY_TASK_EMPTY;
            retryRewardResultListener.onError(rewardRetryErrorCode.code, rewardRetryErrorCode.msg);
            return;
        }
        C13455b.m62131kC();
        ArrayList arrayList = new ArrayList();
        Iterator<KSAdInfoData> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new KSAdRewardRetryTaskResult(it.next()));
        }
        C13460g.m62151a(arrayList, new RewardRetryTaskManager.RetryRewardResultListener() { // from class: com.kwad.components.ad.reward.retryReward.RewardRetryTaskManagerImpl.2
            @Override // com.kwad.sdk.api.manager.RewardRetryTaskManager.RetryRewardResultListener
            public final void onSuccess(List<KSAdRewardRetryTaskResult> list2) {
                RewardRetryTaskManager.RetryRewardResultListener retryRewardResultListener2 = retryRewardResultListener;
                if (retryRewardResultListener2 != null) {
                    retryRewardResultListener2.onSuccess(list2);
                    C13455b.m62132kD();
                }
            }

            @Override // com.kwad.sdk.api.manager.RewardRetryTaskManager.RetryRewardResultListener
            public final void onError(int i, String str) {
                RewardRetryTaskManager.RetryRewardResultListener retryRewardResultListener2 = retryRewardResultListener;
                if (retryRewardResultListener2 != null) {
                    retryRewardResultListener2.onError(i, str);
                    C13455b.m62130i(i, str);
                }
            }
        });
    }

    public enum RewardRetryErrorCode {
        REWARD_RETRY_TASK_EMPTY(1001, "激励二次深度转化任务参数为空"),
        REWARD_RETRY_TASK_LLSID_NULL(1002, "激励二次深度转化LLSID为空"),
        REWARD_RETRY_TASK_TIME_OUT(1003, "激励二次深度转化任务过期"),
        REWARD_RETRY_CONVERT_ERROR(1004, "激励二次深度转化失败");

        public int code;
        public String msg;

        RewardRetryErrorCode(int i, String str) {
            this.code = i;
            this.msg = str;
        }
    }
}
