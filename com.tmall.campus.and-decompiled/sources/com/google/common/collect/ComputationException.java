package com.google.common.collect;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class ComputationException extends RuntimeException {
    private static final long serialVersionUID = 0;

    public ComputationException(@CheckForNull Throwable th) {
        super(th);
    }
}
