package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.beizi.fusion.c */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6099c {

    /* JADX INFO: renamed from: com.beizi.fusion.c$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class c {

        /* JADX INFO: renamed from: a */
        private static C6099c f23300a = new C6099c();
    }

    /* JADX INFO: renamed from: a */
    public static C6099c m20275a() {
        return c.f23300a;
    }

    /* JADX INFO: renamed from: com.beizi.fusion.c$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b implements InterfaceC6574sc {

        /* JADX INFO: renamed from: a */
        private final InterfaceC6574sc f23299a;

        public b(InterfaceC6574sc interfaceC6574sc) {
            this.f23299a = interfaceC6574sc;
        }

        @Override // com.beizi.fusion.InterfaceC6574sc
        /* JADX INFO: renamed from: a */
        public void mo20279a() {
            InterfaceC6574sc interfaceC6574sc = this.f23299a;
            if (interfaceC6574sc != null) {
                interfaceC6574sc.mo20279a();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6574sc
        /* JADX INFO: renamed from: b */
        public void mo20281b() {
            InterfaceC6574sc interfaceC6574sc = this.f23299a;
            if (interfaceC6574sc != null) {
                interfaceC6574sc.mo20281b();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6574sc
        /* JADX INFO: renamed from: c */
        public void mo20282c() {
            InterfaceC6574sc interfaceC6574sc = this.f23299a;
            if (interfaceC6574sc != null) {
                interfaceC6574sc.mo20282c();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6574sc
        /* JADX INFO: renamed from: a */
        public void mo20280a(int i, String str) {
            InterfaceC6574sc interfaceC6574sc = this.f23299a;
            if (interfaceC6574sc != null) {
                interfaceC6574sc.mo20280a(i, str);
            }
        }
    }

    private C6099c() {
        if (c.f23300a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20278a(Context context, C6645v c6645v, InterfaceC6574sc interfaceC6574sc) {
        b bVar = new b(interfaceC6574sc);
        AbstractC6556rm.m24197d("ASNPAdSDK", "ASNP 版本 " + AbstractC6379m0.m22880c());
        try {
            AbstractC6556rm.m24197d("ASNPAdSDK", "Common库 版本 5.4.0.1");
            if (!m20277a(c6645v)) {
                m20276a(bVar, EnumC6673w.ERROR_CONFIG_APP_ID);
                return;
            }
            AbstractC6556rm.m24197d("ASNPAdSDK", String.format("ASNP 初始化... appID:%s", c6645v.m24822e()));
            InterfaceC6599t9 interfaceC6599t9 = (InterfaceC6599t9) C6802z.m26192a().m25701b(context.getApplicationContext());
            if (interfaceC6599t9.mo24631a()) {
                m20276a(bVar, EnumC6673w.ALREADY_INIT);
            } else {
                interfaceC6599t9.mo24630a(c6645v, bVar);
            }
        } catch (Throwable unused) {
            m20276a(bVar, EnumC6673w.ERROR_SDK_SUPPORT_CLASS_MISSED);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m20276a(InterfaceC6574sc interfaceC6574sc, EnumC6673w enumC6673w) {
        if (interfaceC6574sc != null) {
            if (enumC6673w == EnumC6673w.INIT_DONE) {
                interfaceC6574sc.mo20279a();
            } else if (enumC6673w == EnumC6673w.ALREADY_INIT) {
                interfaceC6574sc.mo20281b();
            } else {
                interfaceC6574sc.mo20280a(enumC6673w.m25125b(), enumC6673w.m25126c());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m20277a(C6645v c6645v) {
        if (c6645v != null) {
            return !TextUtils.isEmpty(c6645v.m24822e());
        }
        return false;
    }
}
