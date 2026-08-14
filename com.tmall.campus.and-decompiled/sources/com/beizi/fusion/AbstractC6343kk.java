package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.kk */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6343kk extends AbstractC6209fp {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC6237gp f24879a = m22596b(EnumC6125cp.f23381a);

    /* JADX INFO: renamed from: com.beizi.fusion.kk$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6237gp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6152dp f24880a;

        public a(InterfaceC6152dp interfaceC6152dp) {
            this.f24880a = interfaceC6152dp;
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC6237gp m22595a(InterfaceC6152dp interfaceC6152dp) {
        return interfaceC6152dp == EnumC6125cp.f23381a ? f24879a : m22596b(interfaceC6152dp);
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC6237gp m22596b(InterfaceC6152dp interfaceC6152dp) {
        return new a(interfaceC6152dp);
    }
}
