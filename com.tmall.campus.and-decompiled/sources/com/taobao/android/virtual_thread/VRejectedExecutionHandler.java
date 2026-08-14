package com.taobao.android.virtual_thread;

import androidx.annotation.Keep;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public interface VRejectedExecutionHandler {
    @Keep
    void vRejectedExecution(Runnable runnable, ExecutorService executorService);
}
