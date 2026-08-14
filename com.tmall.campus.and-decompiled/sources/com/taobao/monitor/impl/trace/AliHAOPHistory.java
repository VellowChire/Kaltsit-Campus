package com.taobao.monitor.impl.trace;

import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes6.dex */
public class AliHAOPHistory {
    public static volatile AliHAOPHistory sInstance;
    public final ConcurrentLinkedQueue<String> opHistory = new ConcurrentLinkedQueue<>();

    public static AliHAOPHistory sharedInstance() {
        if (sInstance == null) {
            synchronized (AliHAOPHistory.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AliHAOPHistory();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public void addEntry(String str) {
        if (str == null) {
            this.opHistory.add("");
        } else {
            this.opHistory.add(str);
        }
    }
}
