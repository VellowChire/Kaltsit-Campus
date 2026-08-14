package com.kwad.sdk.core.videocache;

import com.kwad.sdk.core.videocache.p1129a.InterfaceC15179a;
import com.kwad.sdk.core.videocache.p1129a.InterfaceC15181c;
import com.kwad.sdk.core.videocache.p1130b.InterfaceC15188b;
import com.kwad.sdk.core.videocache.p1132d.InterfaceC15194c;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.c */
/* JADX INFO: loaded from: classes5.dex */
final class C15189c {
    public final File aZK;
    public final InterfaceC15181c aZL;
    public final InterfaceC15179a aZM;
    public final InterfaceC15194c aZN;
    public final InterfaceC15188b aZO;
    public final int aZP;
    public final int aZQ;

    public C15189c(File file, InterfaceC15181c interfaceC15181c, InterfaceC15179a interfaceC15179a, InterfaceC15194c interfaceC15194c, InterfaceC15188b interfaceC15188b, int i, int i2) {
        this.aZK = file;
        this.aZL = interfaceC15181c;
        this.aZM = interfaceC15179a;
        this.aZN = interfaceC15194c;
        this.aZO = interfaceC15188b;
        this.aZP = i;
        this.aZQ = i2;
    }

    /* JADX INFO: renamed from: fu */
    public final File m69348fu(String str) {
        return new File(this.aZK, this.aZL.generate(str));
    }
}
