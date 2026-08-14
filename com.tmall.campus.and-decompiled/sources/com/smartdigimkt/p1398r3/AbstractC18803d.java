package com.smartdigimkt.p1398r3;

import java.io.InputStream;

/* JADX INFO: renamed from: com.smartdigimkt.r3.d */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18803d {

    /* JADX INFO: renamed from: a */
    public final String f68811a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b */
    public final String f68812b;

    /* JADX INFO: renamed from: c */
    public long f68813c;

    public AbstractC18803d(String str) {
        this.f68812b = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo76543a();

    /* JADX INFO: renamed from: a */
    public abstract void mo76544a(C18802c c18802c);

    /* JADX INFO: renamed from: a */
    public abstract void mo76545a(String str);

    /* JADX INFO: renamed from: a */
    public abstract boolean mo76546a(InputStream inputStream);

    /* JADX INFO: renamed from: b */
    public final void m77576b() {
        mo76544a(new C18802c(this));
    }
}
