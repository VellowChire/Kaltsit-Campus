package com.p1574uc.webview.base.p1576io;

import java.io.File;

/* JADX INFO: renamed from: com.uc.webview.base.io.c */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23699c {

    /* JADX INFO: renamed from: a */
    public final File f74106a;

    /* JADX INFO: renamed from: b */
    public final File f74107b;

    /* JADX INFO: renamed from: c */
    private final File f74108c;

    public C23699c(File file, String str) {
        this(file, str, (byte) 0);
    }

    private C23699c(File file, String str, byte b) {
        this.f74106a = new File(file, str + "_s");
        this.f74107b = new File(file, str + "_f");
        this.f74108c = null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m81630a() {
        if (m81632c()) {
            return true;
        }
        C23700d.m81649c("FlagMarker-mf", this.f74106a);
        return C23700d.m81647b("FlagMarker-mf", this.f74107b);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m81631b() {
        C23700d.m81649c("FlagMarker-cl", this.f74107b);
        C23700d.m81649c("FlagMarker-cl", this.f74106a);
        return (this.f74106a.exists() || this.f74107b.exists()) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m81632c() {
        if (this.f74106a.exists() || !this.f74107b.exists()) {
            return false;
        }
        File file = this.f74108c;
        return file == null || file.exists();
    }
}
