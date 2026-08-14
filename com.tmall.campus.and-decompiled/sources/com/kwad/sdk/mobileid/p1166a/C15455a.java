package com.kwad.sdk.mobileid.p1166a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.mobileid.C15454a;
import com.kwad.sdk.mobileid.C15459b;
import com.kwad.sdk.mobileid.C15460c;
import com.kwad.sdk.mobileid.C15461d;
import com.kwad.sdk.mobileid.model.CMTokenResponse;
import com.kwad.sdk.mobileid.model.UaidTokenResponse;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15554ai;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.mobileid.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15455a extends C15459b {
    private AbstractC15096l<C15457b, CMTokenResponse> aqr;
    private int retryCount = 0;
    private int aUX = 3;

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m70347c(C15455a c15455a) {
        int i = c15455a.retryCount;
        c15455a.retryCount = i + 1;
        return i;
    }

    @Override // com.kwad.sdk.mobileid.C15459b
    /* JADX INFO: renamed from: cD */
    public final void mo70349cD(Context context) {
        m70350d(context, false);
    }

    @SuppressLint({"CheckResult"})
    /* JADX INFO: renamed from: d */
    public final void m70350d(final Context context, final boolean z) {
        C15461d c15461d;
        if (z) {
            c15461d = new C15461d(true, "uaidTokenCanRequestByWifi");
        } else {
            c15461d = new C15461d(true, "uaidTokenCanRequest");
        }
        C15460c.m70376b(context, c15461d);
        AbstractC15096l<C15457b, CMTokenResponse> abstractC15096l = new AbstractC15096l<C15457b, CMTokenResponse>() { // from class: com.kwad.sdk.mobileid.a.a.1
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            public final /* synthetic */ InterfaceC15086f createRequest() {
                return m70351Sp();
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            /* JADX INFO: renamed from: hf, reason: merged with bridge method [inline-methods] */
            public CMTokenResponse parseData(String str) {
                CMTokenResponse cMTokenResponse = new CMTokenResponse();
                cMTokenResponse.parseJson(new JSONObject(str));
                C15554ai.m70902ag(context, cMTokenResponse.getResultToken());
                C15454a.m70337Sg();
                C15460c.m70373a(context, cMTokenResponse);
                return cMTokenResponse;
            }

            @NonNull
            /* JADX INFO: renamed from: Sp */
            private static C15457b m70351Sp() {
                return new C15457b();
            }
        };
        this.aqr = abstractC15096l;
        abstractC15096l.request(new AbstractC15099o<C15457b, CMTokenResponse>() { // from class: com.kwad.sdk.mobileid.a.a.2
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onError(@NonNull InterfaceC15086f interfaceC15086f, int i, String str) {
                m70353B(i, str);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(@NonNull C15457b c15457b, @NonNull CMTokenResponse cMTokenResponse) {
                C15461d c15461d2;
                super.onSuccess(c15457b, cMTokenResponse);
                boolean z2 = !TextUtils.isEmpty(C15554ai.m70932do(context));
                boolean z3 = C15455a.this.retryCount < C15455a.this.aUX;
                if (z2 && z3) {
                    C15455a.m70347c(C15455a.this);
                    if (z) {
                        c15461d2 = new C15461d(true, "uaidTokenCanRequestByWifi");
                    } else {
                        c15461d2 = new C15461d(true, "uaidTokenCanRequest");
                    }
                    C15455a.this.m70348cE(context);
                } else if (!z2) {
                    c15461d2 = new C15461d(false, "noRequestUaidTokenEmpty");
                } else {
                    c15461d2 = new C15461d(false, "noRequestUaidRetry");
                }
                C15460c.m70378c(context, c15461d2);
            }

            /* JADX INFO: renamed from: B */
            private void m70353B(int i, String str) {
                C15460c.m70375b(context, i, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cE */
    public void m70348cE(final Context context) {
        new AbstractC15096l<C15458c, UaidTokenResponse>() { // from class: com.kwad.sdk.mobileid.a.a.3
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            public final /* synthetic */ InterfaceC15086f createRequest() {
                return m70355Sq();
            }

            @NonNull
            /* JADX INFO: renamed from: Sq */
            private static C15458c m70355Sq() {
                return new C15458c();
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            /* JADX INFO: renamed from: hg, reason: merged with bridge method [inline-methods] */
            public UaidTokenResponse parseData(String str) {
                UaidTokenResponse uaidTokenResponse = new UaidTokenResponse();
                uaidTokenResponse.parseJson(new JSONObject(str));
                if (!TextUtils.isEmpty(uaidTokenResponse.uaid)) {
                    C15554ai.m70901af(ServiceProvider.m70651Ud(), uaidTokenResponse.uaid);
                    C15554ai.m70941e(ServiceProvider.m70651Ud(), System.currentTimeMillis());
                }
                C15554ai.m70902ag(ServiceProvider.m70651Ud(), "");
                C15460c.m70374a(context, uaidTokenResponse);
                return uaidTokenResponse;
            }
        }.request(new AbstractC15099o<C15458c, UaidTokenResponse>() { // from class: com.kwad.sdk.mobileid.a.a.4
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onError(@NonNull InterfaceC15086f interfaceC15086f, int i, String str) {
                m70357C(i, str);
            }

            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m70358Sr();
            }

            /* JADX INFO: renamed from: C */
            private void m70357C(int i, String str) {
                C15454a.m70337Sg();
                C15460c.m70377c(context, i, str);
            }

            /* JADX INFO: renamed from: Sr */
            private static void m70358Sr() {
                C15454a.m70337Sg();
            }
        });
    }
}
