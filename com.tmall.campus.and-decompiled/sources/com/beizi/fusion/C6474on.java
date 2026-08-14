package com.beizi.fusion;

import com.beizi.fusion.InterfaceC6817ze;

/* JADX INFO: renamed from: com.beizi.fusion.on */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6474on implements InterfaceC6817ze {

    /* JADX INFO: renamed from: b */
    private long f25604b = 0;

    /* JADX INFO: renamed from: a */
    private final InterfaceC6817ze.c f25603a = new InterfaceC6817ze.c();

    @Override // com.beizi.fusion.InterfaceC6817ze
    /* JADX INFO: renamed from: a */
    public void mo23543a(int i, float f, float f2, float f3, float f4, long j) {
        this.f25603a.m26309a(i, new InterfaceC6817ze.b(f, f2, f3, f4), j);
        this.f25604b = System.currentTimeMillis();
    }

    @Override // com.beizi.fusion.InterfaceC6817ze
    /* JADX INFO: renamed from: b */
    public long mo23544b() {
        return this.f25604b;
    }

    @Override // com.beizi.fusion.InterfaceC6817ze
    /* JADX INFO: renamed from: a */
    public InterfaceC6817ze.c mo23542a() {
        return this.f25603a;
    }
}
