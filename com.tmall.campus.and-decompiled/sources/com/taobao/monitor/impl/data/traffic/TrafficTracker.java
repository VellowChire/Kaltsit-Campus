package com.taobao.monitor.impl.data.traffic;

import android.net.TrafficStats;
import android.os.Process;

/* JADX INFO: loaded from: classes6.dex */
public class TrafficTracker {
    public static final int sUid = Process.myUid();
    public static boolean sSupported = true;

    public static long[] getFlowBean() {
        int i;
        long[] jArr = new long[2];
        if (sSupported && (i = sUid) > 0) {
            boolean z = false;
            jArr[0] = TrafficStats.getUidRxBytes(i);
            long uidTxBytes = TrafficStats.getUidTxBytes(i);
            jArr[1] = uidTxBytes;
            if (jArr[0] >= 0 && uidTxBytes >= 0) {
                z = true;
            }
            sSupported = z;
        }
        return jArr;
    }
}
