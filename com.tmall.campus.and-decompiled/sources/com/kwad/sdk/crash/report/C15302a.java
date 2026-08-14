package com.kwad.sdk.crash.report;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.report.C15109g;
import com.kwad.sdk.core.report.C15116n;
import com.kwad.sdk.crash.model.message.ExceptionMessage;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15302a {
    /* JADX INFO: renamed from: b */
    public static void m69763b(@NonNull ExceptionMessage exceptionMessage) {
        C15116n c15116n = new C15116n(10211L);
        c15116n.errorMsg = exceptionMessage.getReportMsg();
        C15109g.m68717a(c15116n);
    }
}
