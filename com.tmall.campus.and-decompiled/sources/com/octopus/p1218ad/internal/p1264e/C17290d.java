package com.octopus.p1218ad.internal.p1264e;

/* JADX INFO: renamed from: com.octopus.ad.internal.e.d */
/* JADX INFO: compiled from: DisplayableInterstitialAdQueueEntry.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17290d implements InterfaceC17291e {

    /* JADX INFO: renamed from: a */
    private final long f64102a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC17289c f64103b;

    /* JADX INFO: renamed from: c */
    private final boolean f64104c;

    public C17290d(InterfaceC17289c interfaceC17289c, Long l, boolean z) {
        this.f64102a = l.longValue();
        this.f64103b = interfaceC17289c;
        this.f64104c = z;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17291e
    /* JADX INFO: renamed from: a */
    public long mo75497a() {
        return this.f64102a;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17291e
    /* JADX INFO: renamed from: b */
    public boolean mo75498b() {
        return this.f64104c;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17291e
    /* JADX INFO: renamed from: c */
    public C17288b mo75499c() {
        InterfaceC17289c interfaceC17289c = this.f64103b;
        if (interfaceC17289c == null) {
            return null;
        }
        return interfaceC17289c.getAdWebView();
    }
}
