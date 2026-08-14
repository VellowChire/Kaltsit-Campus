package com.kwad.sdk.liteapi.report;

import android.content.Context;
import androidx.annotation.Keep;
import com.kwad.sdk.liteapi.LiteApiLogger;
import com.kwad.sdk.liteapi.report.LiteReportHttp;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class LiteApiReporter {
    private static final String REPORT_URL = "https://open.e.kuaishou.com/rest/e/v3/open/logDex";
    private static final String TAG = "LiteApiReporter";

    public static void reportDexError(Context context, String str, int i) {
        LiteApiLogger.m70223w(TAG, "reportDexError dexErrorCode: " + i);
        try {
            LiteApiReportRequest liteApiReportRequestNewInstance = LiteApiReportRequest.newInstance(context, str, i);
            LiteReportHttp liteReportHttp = new LiteReportHttp(REPORT_URL);
            LiteApiLogger.m70223w(TAG, "reportDexError before  reportHttp.request ");
            liteReportHttp.request(context, liteApiReportRequestNewInstance, new LiteReportHttp.InterfaceC15434a() { // from class: com.kwad.sdk.liteapi.report.LiteApiReporter.1
                @Override // com.kwad.sdk.liteapi.report.LiteReportHttp.InterfaceC15434a
                /* JADX INFO: renamed from: a */
                public final void mo70229a(LiteApiReportResponse liteApiReportResponse) {
                    LiteApiLogger.m70223w(LiteApiReporter.TAG, "reportDexError request onSuccess: " + liteApiReportResponse);
                }

                @Override // com.kwad.sdk.liteapi.report.LiteReportHttp.InterfaceC15434a
                /* JADX INFO: renamed from: b */
                public final void mo70230b(Exception exc) {
                    LiteApiLogger.m70223w(LiteApiReporter.TAG, "reportDexError request onError: " + exc.getMessage());
                    exc.printStackTrace();
                }
            });
        } catch (Throwable th) {
            LiteApiLogger.m70223w(TAG, "reportDexError  error: " + th.getMessage());
            th.printStackTrace();
        }
    }
}
