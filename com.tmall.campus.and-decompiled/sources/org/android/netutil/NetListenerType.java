package org.android.netutil;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public enum NetListenerType {
    NL_NULL(-1),
    NL_NEW_IP_ADDRESS(0),
    NL_INTERFACE_ON_OFF(1);

    private long value;

    NetListenerType(long j) {
        this.value = j;
    }

    public long getValue() {
        return this.value;
    }
}
