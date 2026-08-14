package com.kwad.sdk.crash.report;

import androidx.annotation.Nullable;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import java.io.File;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.e */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15306e {
    /* JADX INFO: renamed from: PZ */
    File mo69617PZ();

    /* JADX INFO: renamed from: a */
    void mo69618a(ExceptionMessage exceptionMessage, @Nullable CountDownLatch countDownLatch);
}
