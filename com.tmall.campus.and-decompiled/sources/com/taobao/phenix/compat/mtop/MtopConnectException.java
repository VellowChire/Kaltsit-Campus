package com.taobao.phenix.compat.mtop;

import com.taobao.phenix.loader.network.NetworkResponseException;

/* JADX INFO: loaded from: classes6.dex */
public class MtopConnectException extends NetworkResponseException {
    public MtopConnectException(int i) {
        super(0, "connect exception", i, null);
    }
}
