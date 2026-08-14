package org.spongy.crypto.tls;

import java.io.EOFException;

/* JADX INFO: loaded from: classes8.dex */
public class TlsNoCloseNotifyException extends EOFException {
    public TlsNoCloseNotifyException() {
        super("No close_notify alert received before connection closed");
    }
}
