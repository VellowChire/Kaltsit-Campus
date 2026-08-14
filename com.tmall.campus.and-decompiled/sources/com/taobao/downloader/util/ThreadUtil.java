package com.taobao.downloader.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Process;
import com.taobao.downloader.Configuration;

/* JADX INFO: loaded from: classes6.dex */
public class ThreadUtil {
    @TargetApi(3)
    public static void execute(final Runnable runnable, boolean z) {
        Context context = Configuration.sContext;
        new Thread(new Runnable() { // from class: com.taobao.downloader.util.ThreadUtil.1
            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                runnable.run();
            }
        }).start();
    }
}
