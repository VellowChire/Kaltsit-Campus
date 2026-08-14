package com.p1580ut.mini.core;

import com.alibaba.analytics.core.LogProcessor;
import com.alibaba.analytics.core.config.UTSampleConfBiz;
import com.alibaba.analytics.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class UTLogTransferMain {
    private static UTLogTransferMain mInstance;

    private UTLogTransferMain() {
    }

    public static UTLogTransferMain getInstance() {
        if (mInstance == null) {
            synchronized (UTLogTransferMain.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UTLogTransferMain();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public void transferLog(Map<String, String> map) {
        if (map != null) {
            try {
                if (UTSampleConfBiz.getInstance().isSampleSuccess(map)) {
                    LogProcessor.process(map);
                } else {
                    Logger.m1871sd("log discard", "aLogMap", map);
                }
            } catch (Throwable th) {
                Logger.m1867e(null, th, new Object[0]);
            }
        }
    }
}
