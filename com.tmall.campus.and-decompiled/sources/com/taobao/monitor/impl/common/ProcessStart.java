package com.taobao.monitor.impl.common;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes6.dex */
public class ProcessStart {
    public static int processLaunchType;

    @Keep
    public static void setProcessStartType(int i) {
        processLaunchType = i;
    }

    public static int type() {
        return processLaunchType;
    }
}
