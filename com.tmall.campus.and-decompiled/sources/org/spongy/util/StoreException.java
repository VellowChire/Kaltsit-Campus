package org.spongy.util;

/* JADX INFO: loaded from: classes9.dex */
public class StoreException extends RuntimeException {

    /* JADX INFO: renamed from: _e */
    private Throwable f78978_e;

    public StoreException(String str, Throwable th) {
        super(str);
        this.f78978_e = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f78978_e;
    }
}
