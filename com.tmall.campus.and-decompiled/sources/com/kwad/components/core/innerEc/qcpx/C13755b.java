package com.kwad.components.core.innerEc.qcpx;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.network.InterfaceC15087g;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.utils.C15550ae;
import com.kwad.sdk.utils.C15599by;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.qcpx.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13755b {
    /* JADX INFO: renamed from: h */
    public static void m63930h(final Context context, final AdTemplate adTemplate) {
        if (adTemplate == null) {
            return;
        }
        final Map<String, String> mapM63463rj = C13637f.m63463rj();
        if (mapM63463rj == null) {
            C14994c.m68247d("ReceiveQcpxRequestHelper", "requestReceiveQcpx: map is null, not login");
            return;
        }
        if (!C15132a.m68960dH(C15136e.m69168eO(adTemplate))) {
            C14994c.m68247d("ReceiveQcpxRequestHelper", "requestReceiveQcpx: there is no qcpx");
            return;
        }
        final ReceiveQcpxBody receiveQcpxBodyNewInstance = ReceiveQcpxBody.newInstance(adTemplate);
        final String str = receiveQcpxBodyNewInstance.receiveToast;
        final String str2 = receiveQcpxBodyNewInstance.receiveFailToast;
        new AbstractC15096l<C13754a, ReceiveQcpxResultData>() { // from class: com.kwad.components.core.innerEc.qcpx.b.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str3) {
                return m63931aR(str3);
            }

            @NonNull
            /* JADX INFO: renamed from: aR */
            private static ReceiveQcpxResultData m63931aR(String str3) {
                ReceiveQcpxResultData receiveQcpxResultData = new ReceiveQcpxResultData();
                receiveQcpxResultData.parseJson(new JSONObject(str3));
                return receiveQcpxResultData;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: tl, reason: merged with bridge method [inline-methods] */
            public C13754a createRequest() {
                return new C13754a(mapM63463rj, receiveQcpxBodyNewInstance);
            }
        }.request(new InterfaceC15087g<C13754a, ReceiveQcpxResultData>() { // from class: com.kwad.components.core.innerEc.qcpx.b.2
            @Override // com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onError(@NonNull InterfaceC15086f interfaceC15086f, int i, String str3) {
                m63935n(i, str3);
            }

            @Override // com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onStartRequest(@NonNull InterfaceC15086f interfaceC15086f) {
                m63934a((C13754a) interfaceC15086f);
            }

            @Override // com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m63933a((ReceiveQcpxResultData) baseResultData);
            }

            /* JADX INFO: renamed from: a */
            private static void m63934a(@NonNull C13754a c13754a) {
                C14994c.m68256w("ReceiveQcpxRequestHelper", "request onStartRequest: " + c13754a.getUrl());
            }

            /* JADX INFO: renamed from: a */
            private void m63933a(@NonNull ReceiveQcpxResultData receiveQcpxResultData) {
                C14994c.m68256w("ReceiveQcpxRequestHelper", "request onSuccess: " + receiveQcpxResultData.errorMsg);
                C13755b.m63927a(adTemplate, context, "success", str);
            }

            /* JADX INFO: renamed from: n */
            private void m63935n(int i, String str3) {
                C14994c.m68256w("ReceiveQcpxRequestHelper", "request onError: errorCode: " + i + ", errorMsg: " + str3);
                C13755b.m63926a(adTemplate, context, i, str3, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m63926a(AdTemplate adTemplate, final Context context, final int i, final String str, final String str2) {
        int i2 = 4;
        if (!AbstractC15096l.HTTP_CODE_ERROR_MSG.equals(str) && i != C15085e.aTc.errorCode) {
            int i3 = C15085e.aTd.errorCode;
            i2 = 3;
        }
        C14552c.m67201u(adTemplate, i2);
        C15599by.runOnUiThread(new Runnable() { // from class: com.kwad.components.core.innerEc.qcpx.b.3
            @Override // java.lang.Runnable
            public final void run() {
                String str3 = str2;
                if (!TextUtils.isEmpty(str)) {
                    str3 = str;
                }
                C14994c.m68256w("ReceiveQcpxRequestHelper", "notifyError errorCode: " + i + ", errorMsg: " + str + ", defaultToast: " + str2 + ", targetToast: " + str3);
                C15550ae.m70829c(context, str3, 0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m63927a(AdTemplate adTemplate, final Context context, final String str, final String str2) {
        C14552c.m67151cA(adTemplate);
        C15599by.runOnUiThread(new Runnable() { // from class: com.kwad.components.core.innerEc.qcpx.b.4
            @Override // java.lang.Runnable
            public final void run() {
                C14994c.m68256w("ReceiveQcpxRequestHelper", "notifySuccess: " + str + ", toast: " + str2);
                C15550ae.m70829c(context, str2, 0);
            }
        });
    }
}
