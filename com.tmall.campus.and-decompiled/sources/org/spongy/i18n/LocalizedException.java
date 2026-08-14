package org.spongy.i18n;

import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class LocalizedException extends Exception {
    private Throwable cause;
    protected ErrorBundle message;

    public ErrorBundle getErrorMessage() {
        return null;
    }

    public LocalizedException(ErrorBundle errorBundle) {
        Locale.getDefault();
        throw null;
    }

    public LocalizedException(ErrorBundle errorBundle, Throwable th) {
        Locale.getDefault();
        throw null;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
