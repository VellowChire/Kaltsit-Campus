package com.taobao.phenix.compat.mtop;

import com.taobao.phenix.loader.network.NetworkResponseException;

/* JADX INFO: loaded from: classes6.dex */
public class MtopInvalidHostException extends NetworkResponseException {
    public MtopInvalidHostException(int i) {
        super(0, "Invalid Host", i, null);
    }
}
