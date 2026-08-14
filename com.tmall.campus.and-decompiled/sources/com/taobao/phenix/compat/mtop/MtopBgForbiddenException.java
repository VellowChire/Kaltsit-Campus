package com.taobao.phenix.compat.mtop;

import com.taobao.phenix.loader.network.NetworkResponseException;

/* JADX INFO: loaded from: classes6.dex */
public class MtopBgForbiddenException extends NetworkResponseException {
    public MtopBgForbiddenException(int i) {
        super(0, "bg forbidden", i, null);
    }
}
