package com.beizi.fusion;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.beizi.fusion.gg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6228gg implements InterfaceC6237gp {

    /* JADX INFO: renamed from: c */
    private static final InterfaceC6237gp f24187c;

    /* JADX INFO: renamed from: d */
    private static final InterfaceC6237gp f24188d;

    /* JADX INFO: renamed from: a */
    private final C6106c6 f24189a;

    /* JADX INFO: renamed from: b */
    private final ConcurrentMap f24190b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.beizi.fusion.gg$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b implements InterfaceC6237gp {
        private b() {
        }
    }

    static {
        f24187c = new b();
        f24188d = new b();
    }

    public C6228gg(C6106c6 c6106c6) {
        this.f24189a = c6106c6;
    }
}
