package com.kwad.components.p890ad.reward;

import androidx.annotation.NonNull;
import com.kwad.components.core.request.C13950m;
import com.kwad.components.p890ad.reward.model.RewardFraudVerifyRespInfo;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C13303k {
    /* JADX INFO: renamed from: h */
    private static void m61175h(final C13290g c13290g) {
        new AbstractC15096l<C13950m, RewardFraudVerifyRespInfo>() { // from class: com.kwad.components.ad.reward.k.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m61177J(str);
            }

            @NonNull
            /* JADX INFO: renamed from: J */
            private static RewardFraudVerifyRespInfo m61177J(String str) {
                JSONObject jSONObject = new JSONObject(str);
                RewardFraudVerifyRespInfo rewardFraudVerifyRespInfo = new RewardFraudVerifyRespInfo();
                rewardFraudVerifyRespInfo.parseJson(jSONObject);
                return rewardFraudVerifyRespInfo;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: hG, reason: merged with bridge method [inline-methods] */
            public C13950m createRequest() {
                return new C13950m(c13290g.mAdTemplate);
            }
        }.request(m61176i(c13290g));
    }

    /* JADX INFO: renamed from: i */
    private static AbstractC15099o<C13950m, RewardFraudVerifyRespInfo> m61176i(final C13290g c13290g) {
        return new AbstractC15099o<C13950m, RewardFraudVerifyRespInfo>() { // from class: com.kwad.components.ad.reward.k.2
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* bridge */ /* synthetic */ void onStartRequest(@NonNull InterfaceC15086f interfaceC15086f) {
            }

            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m61179a((RewardFraudVerifyRespInfo) baseResultData);
            }

            /* JADX INFO: renamed from: a */
            private void m61179a(@NonNull final RewardFraudVerifyRespInfo rewardFraudVerifyRespInfo) {
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.k.2.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        c13290g.f56627sW = rewardFraudVerifyRespInfo.isFraud() ? 3 : 2;
                        c13290g.f56628sX = rewardFraudVerifyRespInfo.getCode();
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13950m c13950m, int i, String str) {
                super.onError(c13950m, i, str);
                C14994c.m68247d("RewardFraudVerifyUtil", "error: " + i);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static boolean m61174a(C13290g c13290g, long j, long j2, long j3) {
        long jM68977dq = C15132a.m68977dq(C15136e.m69168eO(c13290g.mAdTemplate));
        if (j <= ((j2 - 800) - j3) - jM68977dq || jM68977dq <= 0 || !C15132a.m68975do(C15136e.m69168eO(c13290g.mAdTemplate))) {
            return false;
        }
        m61175h(c13290g);
        return true;
    }
}
