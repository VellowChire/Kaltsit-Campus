package org.android.netutil;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public abstract class NetListener {
    long native_ptr = 0;
    NetListenerType netListenerType;

    public NetListener(NetListenerType netListenerType) {
        this.netListenerType = netListenerType;
    }
}
