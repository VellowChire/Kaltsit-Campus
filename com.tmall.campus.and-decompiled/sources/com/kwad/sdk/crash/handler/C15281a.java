package com.kwad.sdk.crash.handler;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.C15267e;
import com.kwad.sdk.crash.model.message.CaughtExceptionMessage;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.report.request.C15311b;
import com.kwad.sdk.crash.report.request.C15312c;
import com.kwad.sdk.crash.utils.C15325g;
import com.kwad.sdk.p1162m.C15441b;
import java.util.ArrayList;
import java.util.UUID;

/* JADX INFO: renamed from: com.kwad.sdk.crash.handler.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15281a {
    public static void handleCaughtException(@NonNull Throwable th) throws Throwable {
        CaughtExceptionMessage caughtExceptionMessage = new CaughtExceptionMessage();
        caughtExceptionMessage.mLogUUID = UUID.randomUUID().toString();
        caughtExceptionMessage.mCrashDetail = th.toString();
        caughtExceptionMessage.mCrashSource = 1;
        C15325g.m69856b(th, caughtExceptionMessage, C15267e.m69696Qd().getContext());
        C15325g.m69837a(caughtExceptionMessage, 2);
        m69715a(caughtExceptionMessage);
        C15441b.m70245TD().m70269hx(caughtExceptionMessage.mCrashDetail);
    }

    /* JADX INFO: renamed from: a */
    private static void m69715a(ExceptionMessage exceptionMessage) {
        C14994c.m68247d("AnrAndNativeAdExceptionCollector", "upload msg=" + exceptionMessage);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(C15312c.m69806d(exceptionMessage));
        C15311b.m69800a(arrayList, null);
    }
}
