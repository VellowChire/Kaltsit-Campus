package com.taobao.phenix.compat.mtop;

import com.taobao.phenix.loader.network.NetworkResponseException;

/* JADX INFO: loaded from: classes6.dex */
public class MtopIOException extends NetworkResponseException {
    public MtopIOException(int i) {
        super(0, "io exception", i, null);
    }
}
