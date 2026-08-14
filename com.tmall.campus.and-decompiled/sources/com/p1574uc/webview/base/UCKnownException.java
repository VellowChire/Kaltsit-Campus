package com.p1574uc.webview.base;

import android.text.TextUtils;
import com.p1574uc.webview.base.annotations.Api;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class UCKnownException extends RuntimeException {
    public static final int CODE_DEFAULT = -1;
    private int mCode;
    private String mCodeDescription;
    private String mMessage;

    public UCKnownException(ErrorCode errorCode, String str, Throwable th) {
        this(errorCode.code, str, th);
        this.mCodeDescription = errorCode.toString();
    }

    public UCKnownException(int i, String str, Throwable th) {
        super(TextUtils.isEmpty(str) ? String.valueOf(i) : str, th);
        this.mCodeDescription = null;
        this.mMessage = null;
        this.mCode = i;
        this.mMessage = TextUtils.isEmpty(str) ? String.valueOf(this.mCode) : str;
        if (this.mCode == -1) {
            while (th != null) {
                if (th instanceof UCKnownException) {
                    UCKnownException uCKnownException = (UCKnownException) th;
                    this.mCode = uCKnownException.mCode;
                    this.mCodeDescription = uCKnownException.mCodeDescription;
                    if (TextUtils.isEmpty(this.mMessage)) {
                        this.mMessage = uCKnownException.mMessage;
                        return;
                    }
                    return;
                }
                if (th.getCause() == null || th.getCause() == th) {
                    return;
                } else {
                    th = th.getCause();
                }
            }
        }
    }

    public UCKnownException(Throwable th) {
        this(-1, (String) null, th);
    }

    public final int errCode() {
        return this.mCode;
    }

    public final String errMsg() {
        return this.mMessage;
    }

    public final String errCodeDescription() {
        return this.mCodeDescription;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mCode);
        if (!TextUtils.isEmpty(this.mCodeDescription)) {
            sb.append(SymbolExpUtil.SYMBOL_COLON);
            sb.append(this.mCodeDescription);
        }
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        sb.append(super.toString());
        return sb.toString();
    }

    public final Throwable getRootCause() {
        Throwable cause = this;
        while (cause.getCause() != null && cause.getCause() != cause) {
            cause = cause.getCause();
        }
        return cause;
    }
}
