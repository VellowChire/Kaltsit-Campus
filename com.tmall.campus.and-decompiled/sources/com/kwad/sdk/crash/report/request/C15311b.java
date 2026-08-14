package com.kwad.sdk.crash.report.request;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.network.AbstractC15096l;
import com.kwad.sdk.core.network.AbstractC15099o;
import com.kwad.sdk.core.network.InterfaceC15086f;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.crash.report.ReportEvent;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.request.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15311b {

    /* JADX INFO: renamed from: com.kwad.sdk.crash.report.request.b$a */
    public interface a {
        void onError(int i, String str);

        void onSuccess();
    }

    /* JADX INFO: renamed from: a */
    public static void m69801a(final List<ReportEvent> list, @Nullable final CountDownLatch countDownLatch, final a aVar) {
        C14994c.m68247d("AnrAndNativeAdExceptionCollector", "CrashReportRequestManager request");
        if (list == null || list.size() <= 0) {
            return;
        }
        new AbstractC15096l<C15310a, CrashReportResult>() { // from class: com.kwad.sdk.crash.report.request.b.1
            @Override // com.kwad.sdk.core.network.AbstractC15096l
            public final boolean enableCrashReport() {
                return false;
            }

            @Override // com.kwad.sdk.core.network.AbstractC15096l
            public final boolean enableMonitorReport() {
                return false;
            }

            @Override // com.kwad.sdk.core.network.AbstractC15096l
            @NonNull
            public final /* synthetic */ BaseResultData parseData(String str) {
                return m69803gF(str);
            }

            @NonNull
            /* JADX INFO: renamed from: gF */
            private static CrashReportResult m69803gF(String str) {
                JSONObject jSONObject = new JSONObject(str);
                CrashReportResult crashReportResult = new CrashReportResult();
                crashReportResult.parseJson(jSONObject);
                return crashReportResult;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.AbstractC15071a
            @NonNull
            /* JADX INFO: renamed from: QH, reason: merged with bridge method [inline-methods] */
            public C15310a createRequest() {
                return new C15310a(list) { // from class: com.kwad.sdk.crash.report.request.b.1.1
                    @Override // com.kwad.sdk.core.network.AbstractC15076b
                    public final boolean enableCrashReport() {
                        return false;
                    }
                };
            }
        }.request(new AbstractC15099o<C15310a, CrashReportResult>() { // from class: com.kwad.sdk.crash.report.request.b.2
            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onError(@NonNull InterfaceC15086f interfaceC15086f, int i, String str) {
                m69804A(i, str);
            }

            @Override // com.kwad.sdk.core.network.AbstractC15099o, com.kwad.sdk.core.network.InterfaceC15087g
            public final /* synthetic */ void onSuccess(@NonNull InterfaceC15086f interfaceC15086f, @NonNull BaseResultData baseResultData) {
                m69805QI();
            }

            /* JADX INFO: renamed from: QI */
            private void m69805QI() {
                CountDownLatch countDownLatch2 = countDownLatch;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onSuccess();
                }
            }

            /* JADX INFO: renamed from: A */
            private void m69804A(int i, String str) {
                CountDownLatch countDownLatch2 = countDownLatch;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onError(i, str);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m69800a(List<ReportEvent> list, @Nullable CountDownLatch countDownLatch) {
        m69801a(list, countDownLatch, null);
    }
}
