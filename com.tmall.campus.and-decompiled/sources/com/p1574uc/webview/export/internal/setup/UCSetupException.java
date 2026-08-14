package com.p1574uc.webview.export.internal.setup;

import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.annotations.Api;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
@Deprecated
public class UCSetupException extends UCKnownException {
    public UCSetupException(int i, String str, Throwable th) {
        super(i, str, th);
    }

    public UCSetupException(int i, String str) {
        this(i, str, null);
    }

    public UCSetupException(Throwable th) {
        this(-1, null, th);
    }
}
