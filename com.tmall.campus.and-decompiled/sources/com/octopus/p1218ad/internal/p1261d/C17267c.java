package com.octopus.p1218ad.internal.p1261d;

import com.octopus.p1218ad.internal.p1261d.p1262a.InterfaceC17255a;
import com.octopus.p1218ad.internal.p1261d.p1262a.InterfaceC17257c;
import com.octopus.p1218ad.internal.p1261d.p1263b.InterfaceC17265c;
import java.io.File;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.c */
/* JADX INFO: compiled from: Config.java */
/* JADX INFO: loaded from: classes6.dex */
class C17267c {

    /* JADX INFO: renamed from: a */
    public final File f63822a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17257c f63823b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC17255a f63824c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC17265c f63825d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17270f f63826e;

    public C17267c(File file, InterfaceC17257c interfaceC17257c, InterfaceC17255a interfaceC17255a, InterfaceC17265c interfaceC17265c, InterfaceC17270f interfaceC17270f) {
        this.f63822a = file;
        this.f63823b = interfaceC17257c;
        this.f63824c = interfaceC17255a;
        this.f63825d = interfaceC17265c;
        this.f63826e = interfaceC17270f;
    }

    /* JADX INFO: renamed from: a */
    public File m75229a(String str) {
        return new File(this.f63822a, this.f63823b.mo75207a(str));
    }
}
