package com.beizi.fusion;

/* JADX INFO: renamed from: com.beizi.fusion.l9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6360l9 {
    /* JADX INFO: renamed from: a */
    public static AbstractRunnableC6572sa m22716a(InterfaceC6393me interfaceC6393me, InterfaceC6628ua interfaceC6628ua) {
        if (interfaceC6393me == null) {
            return null;
        }
        EnumC6206fm enumC6206fmMo22997b = interfaceC6393me.mo22997b();
        if (EnumC6206fm.POST == enumC6206fmMo22997b) {
            return new C6233gl(interfaceC6393me, interfaceC6628ua);
        }
        if (EnumC6206fm.GET == enumC6206fmMo22997b) {
            return new C6487p8(interfaceC6393me, interfaceC6628ua);
        }
        if (EnumC6206fm.DOWNLOAD == enumC6206fmMo22997b) {
            return new C6312jh(interfaceC6393me, interfaceC6628ua);
        }
        if (EnumC6206fm.CACHE_IMAGE == enumC6206fmMo22997b) {
            return new C6466of(interfaceC6393me, interfaceC6628ua);
        }
        if (EnumC6206fm.STREAM == enumC6206fmMo22997b) {
            return new C6261hl(interfaceC6393me, interfaceC6628ua);
        }
        return null;
    }
}
