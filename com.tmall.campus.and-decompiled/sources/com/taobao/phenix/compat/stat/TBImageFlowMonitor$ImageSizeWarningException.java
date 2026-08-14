package com.taobao.phenix.compat.stat;

import com.taobao.phenix.loader.network.NetworkResponseException;

/* JADX INFO: loaded from: classes6.dex */
class TBImageFlowMonitor$ImageSizeWarningException extends NetworkResponseException {
    private static int sImageWarningSize;
    private final int exceededTimes;

    /* JADX INFO: Access modifiers changed from: private */
    public static TBImageFlowMonitor$ImageSizeWarningException newWarningExceptionIfExceeded(int i) {
        int i2 = sImageWarningSize;
        if (i2 <= 0 || i < i2) {
            return null;
        }
        return new TBImageFlowMonitor$ImageSizeWarningException(i);
    }

    public TBImageFlowMonitor$ImageSizeWarningException(int i) {
        super(200, "image size[" + i + "] exceeded " + (i / sImageWarningSize) + " times");
        this.exceededTimes = i / sImageWarningSize;
    }
}
