package com.alibaba.motu.watch;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class MotuWatch {
    public static MotuWatch instance;
    public AtomicBoolean isEnable = new AtomicBoolean(false);
    public List myWatchListenerList = new ArrayList();

    public void closeMainLooperSampling() {
    }

    public static synchronized MotuWatch initMotuWatch() {
        try {
            if (instance == null) {
                instance = new MotuWatch();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public static MotuWatch getInstance() {
        if (instance == null) {
            initMotuWatch();
        }
        return instance;
    }
}
