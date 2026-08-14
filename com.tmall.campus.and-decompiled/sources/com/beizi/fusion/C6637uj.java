package com.beizi.fusion;

import java.io.IOException;

/* JADX INFO: renamed from: com.beizi.fusion.uj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6637uj extends AbstractC6209fp {

    /* JADX INFO: renamed from: b */
    private static final InterfaceC6237gp f26629b = m24775b(EnumC6125cp.f23382b);

    /* JADX INFO: renamed from: a */
    private final InterfaceC6152dp f26630a;

    /* JADX INFO: renamed from: com.beizi.fusion.uj$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6237gp {
        public a() {
        }
    }

    private C6637uj(InterfaceC6152dp interfaceC6152dp) {
        this.f26630a = interfaceC6152dp;
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC6237gp m24775b(InterfaceC6152dp interfaceC6152dp) {
        return new C6637uj(interfaceC6152dp).new a();
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC6237gp m24774a(InterfaceC6152dp interfaceC6152dp) {
        return interfaceC6152dp == EnumC6125cp.f23382b ? f26629b : m24775b(interfaceC6152dp);
    }

    @Override // com.beizi.fusion.AbstractC6209fp
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo21250a(C6550rg c6550rg, Number number) throws IOException {
        c6550rg.m24158a(number);
    }
}
