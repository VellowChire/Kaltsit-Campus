package com.kwad.components.p890ad.reward;

import androidx.annotation.NonNull;
import com.kwad.components.core.request.C13943f;
import com.kwad.components.p890ad.reward.check.C13268a;
import com.kwad.components.p890ad.reward.model.RewardCallBackRespInfo;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C13337m {
    /* JADX INFO: renamed from: a */
    public static void m61251a(final int i, final C13290g c13290g) {
        AbstractC15096l<C13943f, RewardCallBackRespInfo> abstractC15096l = new AbstractC15096l<C13943f, RewardCallBackRespInfo>() { // from class: com.kwad.components.ad.reward.m.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m61256K(str);
            }

            @NonNull
            /* JADX INFO: renamed from: K */
            private static RewardCallBackRespInfo m61256K(String str) {
                JSONObject jSONObject = new JSONObject(str);
                RewardCallBackRespInfo rewardCallBackRespInfo = new RewardCallBackRespInfo();
                rewardCallBackRespInfo.parseJson(jSONObject);
                return rewardCallBackRespInfo;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: hH, reason: merged with bridge method [inline-methods] */
            public C13943f createRequest() {
                return new C13943f(i, c13290g.mAdTemplate);
            }
        };
        if (i == 1) {
            abstractC15096l.request(m61253k(c13290g));
        } else if (i == 2) {
            abstractC15096l.request(m61254l(c13290g));
        }
    }

    /* JADX INFO: renamed from: k */
    private static AbstractC15099o<C13943f, RewardCallBackRespInfo> m61253k(final C13290g c13290g) {
        return new AbstractC15099o<C13943f, RewardCallBackRespInfo>() { // from class: com.kwad.components.ad.reward.m.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onStartRequest(@NonNull C13943f c13943f) {
                c13943f.requestStartTime = System.currentTimeMillis();
                C13268a.m60970d(c13290g.mAdTemplate, 1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull C13943f c13943f, @NonNull final RewardCallBackRespInfo rewardCallBackRespInfo) {
                C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.ad.reward.m.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        c13290g.mCheckExposureResult = rewardCallBackRespInfo.result == 1;
                    }
                });
                C13268a.m60969a(c13290g.mAdTemplate, 1, System.currentTimeMillis() - c13943f.requestStartTime, rewardCallBackRespInfo.result, rewardCallBackRespInfo.errorMsg);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13943f c13943f, int i, String str) {
                super.onError(c13943f, i, str);
                C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.ad.reward.m.2.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        c13290g.mCheckExposureResult = false;
                    }
                });
                C13268a.m60969a(c13290g.mAdTemplate, 1, System.currentTimeMillis() - c13943f.requestStartTime, i, str);
            }
        };
    }

    /* JADX INFO: renamed from: l */
    private static AbstractC15099o<C13943f, RewardCallBackRespInfo> m61254l(final C13290g c13290g) {
        return new AbstractC15099o<C13943f, RewardCallBackRespInfo>() { // from class: com.kwad.components.ad.reward.m.3
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onStartRequest(@NonNull C13943f c13943f) {
                c13943f.requestStartTime = System.currentTimeMillis();
                C13268a.m60970d(c13290g.mAdTemplate, 2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull C13943f c13943f, @NonNull final RewardCallBackRespInfo rewardCallBackRespInfo) {
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.m.3.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        if (rewardCallBackRespInfo.result == 1) {
                            c13290g.f56629sY = 1;
                        } else {
                            c13290g.f56629sY = 2;
                        }
                        c13290g.f56632sy.onRewardVerify();
                    }
                });
                C13268a.m60969a(c13290g.mAdTemplate, 2, System.currentTimeMillis() - c13943f.requestStartTime, rewardCallBackRespInfo.result, rewardCallBackRespInfo.errorMsg);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13943f c13943f, int i, String str) {
                super.onError(c13943f, i, str);
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.m.3.2
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        c13290g.f56629sY = 2;
                    }
                });
                C13268a.m60969a(c13290g.mAdTemplate, 2, System.currentTimeMillis() - c13943f.requestStartTime, i, str);
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static void m61252b(C13290g c13290g, long j, long j2, long j3) {
        boolean zM61255m = m61255m(c13290g);
        long jM68972dl = zM61255m ? C15132a.m68972dl(C15136e.m69168eO(c13290g.mAdTemplate)) : 0L;
        if (c13290g.f56630sZ || !zM61255m || !c13290g.mCheckExposureResult || j <= ((j2 - 800) - j3) - jM68972dl || jM68972dl <= 0) {
            return;
        }
        if (C15132a.m68973dm(C15136e.m69168eO(c13290g.mAdTemplate))) {
            c13290g.f56629sY = 1;
            m61251a(2, c13290g);
        } else {
            c13290g.f56632sy.onRewardVerify();
        }
        c13290g.f56630sZ = true;
    }

    /* JADX INFO: renamed from: m */
    private static boolean m61255m(C13290g c13290g) {
        return !c13290g.f56630sZ && C15132a.m68974dn(C15136e.m69168eO(c13290g.mAdTemplate));
    }
}
