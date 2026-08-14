package com.kwad.components.p890ad.reward;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.core.p1021p.C13823a;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.BaseResultData;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C13272e {
    private C13272e() {
    }

    public /* synthetic */ C13272e(byte b2) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.e$a */
    public static class a {

        /* JADX INFO: renamed from: sv */
        private static C13272e f56571sv = new C13272e(0);
    }

    /* JADX INFO: renamed from: gK */
    public static C13272e m60979gK() {
        return a.f56571sv;
    }

    /* JADX INFO: renamed from: P */
    public final void m60980P(AdTemplate adTemplate) {
        C14994c.m68247d("RewardCallbackVerifyHelper", "handleRewardVerify");
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (!TextUtils.isEmpty(C15132a.m68870bZ(adInfoM69168eO))) {
            m60978Q(adTemplate);
        } else {
            C13373p.m61505b(adTemplate, adInfoM69168eO);
        }
    }

    /* JADX INFO: renamed from: Q */
    private static void m60978Q(AdTemplate adTemplate) {
        new b(adTemplate).m60984gM();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.e$b */
    public static class b extends AbstractC15096l<C13288f, BaseResultData> {

        @NonNull
        private AdTemplate adTemplate;

        /* JADX INFO: renamed from: sw */
        private AbstractC15099o<C13288f, BaseResultData> f56572sw = new AbstractC15099o<C13288f, BaseResultData>() { // from class: com.kwad.components.ad.reward.e.b.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull C13288f c13288f, @NonNull BaseResultData baseResultData) {
                super.onSuccess(c13288f, baseResultData);
                C13823a.m64115vL().m64135h(b.this.adTemplate, 0, "success");
                C14994c.m68254i("RewardCallbackVerifyHelper", "callbackUrlInfo verify success");
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull C13288f c13288f, int i, String str) {
                super.onError(c13288f, i, str);
                C13823a.m64115vL().m64135h(b.this.adTemplate, 1, str);
                C14994c.m68254i("RewardCallbackVerifyHelper", "callbackUrlInfo verify failed");
            }
        };

        public b(@NonNull AdTemplate adTemplate) {
            this.adTemplate = adTemplate;
        }

        /* JADX INFO: renamed from: gM */
        public final void m60984gM() {
            request(this.f56572sw);
        }

        @Override // com.kwad.sdk.core.network.AbstractC15096l
        @NonNull
        public final BaseResultData parseData(String str) {
            BaseResultData baseResultData = new BaseResultData() { // from class: com.kwad.components.ad.reward.RewardCallbackVerifyHelper$ServerCallbackNetworking$2
            };
            if (!TextUtils.isEmpty(str)) {
                try {
                    baseResultData.parseJson(new JSONObject(str));
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            }
            return baseResultData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.kwad.sdk.core.network.AbstractC15071a
        @NonNull
        /* JADX INFO: renamed from: gN, reason: merged with bridge method [inline-methods] */
        public C13288f createRequest() {
            return new C13288f(this.adTemplate);
        }
    }
}
