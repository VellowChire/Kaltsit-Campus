package com.p1580ut.mini.extend;

import com.alibaba.analytics.utils.Logger;
import com.p1580ut.mini.internal.LogAdapter;

/* JADX INFO: loaded from: classes8.dex */
public class TLogExtend {
    public static void registerTLog() {
        if (UTExtendSwitch.bTlogExtend) {
            Logger.setLogger(new LogAdapter());
        }
    }
}
