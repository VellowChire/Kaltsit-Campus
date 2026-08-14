package com.beizi.fusion.asnp.adn.p237ad.download.service;

import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.DownloadInfoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;

/* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.download.service.a */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6058a {

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.download.service.a$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo19882a(a aVar);

        /* JADX INFO: renamed from: b */
        void mo19883b(a aVar);

        /* JADX INFO: renamed from: c */
        void mo19884c(a aVar);
    }

    /* JADX INFO: renamed from: a */
    void mo19881a(a aVar);

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.download.service.a$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final String f23065a;

        /* JADX INFO: renamed from: b */
        private final String f23066b;

        /* JADX INFO: renamed from: c */
        private final AdTraceModel f23067c;

        /* JADX INFO: renamed from: d */
        private final String f23068d;

        /* JADX INFO: renamed from: e */
        private final String f23069e;

        /* JADX INFO: renamed from: f */
        private final String f23070f;

        /* JADX INFO: renamed from: g */
        private b f23071g;

        /* JADX INFO: renamed from: h */
        private long f23072h;

        /* JADX INFO: renamed from: i */
        private int f23073i;

        public a(String str, DownloadInfoModel downloadInfoModel, String str2, AdTraceModel adTraceModel) {
            this.f23065a = str;
            this.f23069e = m19893b(downloadInfoModel);
            this.f23066b = str2;
            this.f23067c = adTraceModel;
            this.f23068d = m19894c(downloadInfoModel);
            this.f23070f = m19892a(downloadInfoModel);
        }

        /* JADX INFO: renamed from: a */
        private String m19892a(DownloadInfoModel downloadInfoModel) {
            return downloadInfoModel != null ? downloadInfoModel.getApkMD5() : "";
        }

        /* JADX INFO: renamed from: b */
        private String m19893b(DownloadInfoModel downloadInfoModel) {
            return downloadInfoModel != null ? downloadInfoModel.getBundle() : "";
        }

        /* JADX INFO: renamed from: c */
        private String m19894c(DownloadInfoModel downloadInfoModel) {
            return downloadInfoModel != null ? downloadInfoModel.getName() : "";
        }

        /* JADX INFO: renamed from: d */
        public AdTraceModel m19901d() {
            return this.f23067c;
        }

        /* JADX INFO: renamed from: e */
        public String m19902e() {
            return this.f23066b;
        }

        /* JADX INFO: renamed from: a */
        public String m19895a() {
            return this.f23070f;
        }

        /* JADX INFO: renamed from: b */
        public String m19899b() {
            return this.f23065a;
        }

        /* JADX INFO: renamed from: c */
        public String m19900c() {
            return this.f23068d;
        }

        /* JADX INFO: renamed from: a */
        public void m19898a(b bVar) {
            this.f23071g = bVar;
        }

        /* JADX INFO: renamed from: a */
        public void m19897a(long j) {
            this.f23072h = j;
        }

        /* JADX INFO: renamed from: a */
        public void m19896a(int i) {
            b bVar;
            b bVar2;
            b bVar3;
            if (this.f23073i == 16 && (bVar3 = this.f23071g) != null) {
                bVar3.mo19883b(this);
            }
            if (this.f23073i == 4 && i == 2 && (bVar2 = this.f23071g) != null) {
                bVar2.mo19882a(this);
            }
            if (this.f23073i == 2 && i == 4 && (bVar = this.f23071g) != null) {
                bVar.mo19884c(this);
            }
            this.f23073i = i;
        }
    }
}
