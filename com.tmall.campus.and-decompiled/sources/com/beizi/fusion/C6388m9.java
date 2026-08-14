package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.m9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6388m9 implements InterfaceC6393me {

    /* JADX INFO: renamed from: a */
    private final String f25202a;

    /* JADX INFO: renamed from: b */
    private final EnumC6206fm f25203b;

    /* JADX INFO: renamed from: c */
    private final byte[] f25204c;

    /* JADX INFO: renamed from: d */
    private final C6428n5 f25205d;

    /* JADX INFO: renamed from: e */
    private final boolean f25206e;

    public C6388m9(String str, EnumC6206fm enumC6206fm, byte[] bArr, C6428n5 c6428n5, boolean z) {
        this.f25202a = str;
        this.f25203b = enumC6206fm;
        this.f25204c = bArr;
        this.f25205d = c6428n5;
        this.f25206e = z;
    }

    @Override // com.beizi.fusion.InterfaceC6393me
    /* JADX INFO: renamed from: a */
    public String mo22996a() {
        return this.f25202a;
    }

    @Override // com.beizi.fusion.InterfaceC6393me
    /* JADX INFO: renamed from: b */
    public EnumC6206fm mo22997b() {
        return this.f25203b;
    }

    @Override // com.beizi.fusion.InterfaceC6393me
    /* JADX INFO: renamed from: c */
    public byte[] mo22998c() {
        return this.f25204c;
    }

    @Override // com.beizi.fusion.InterfaceC6393me
    /* JADX INFO: renamed from: d */
    public boolean mo22999d() {
        return this.f25206e;
    }

    @Override // com.beizi.fusion.InterfaceC6393me
    /* JADX INFO: renamed from: e */
    public C6428n5 mo23000e() {
        return this.f25205d;
    }

    public C6388m9(String str, InterfaceC6393me interfaceC6393me) {
        this.f25202a = str;
        this.f25205d = interfaceC6393me.mo23000e();
        this.f25203b = interfaceC6393me.mo22997b();
        this.f25204c = new byte[0];
        this.f25206e = interfaceC6393me.mo22999d();
    }
}
