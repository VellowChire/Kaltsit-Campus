package com.kwad.framework.filedownloader.message;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C14309e {
    private volatile C14311g aCy;
    private volatile b aCz;

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.e$b */
    public interface b {
        /* JADX INFO: renamed from: r */
        void mo65615r(MessageSnapshot messageSnapshot);
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.e$a */
    public static final class a {
        private static final C14309e aCA = new C14309e();
    }

    /* JADX INFO: renamed from: CR */
    public static C14309e m65976CR() {
        return a.aCA;
    }

    /* JADX INFO: renamed from: a */
    public final void m65977a(b bVar) {
        this.aCz = bVar;
        if (bVar == null) {
            this.aCy = null;
        } else {
            this.aCy = new C14311g(5, bVar);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m65978s(MessageSnapshot messageSnapshot) {
        if (messageSnapshot instanceof InterfaceC14306b) {
            if (this.aCz != null) {
                this.aCz.mo65615r(messageSnapshot);
            }
        } else if (this.aCy != null) {
            this.aCy.m65987u(messageSnapshot);
        }
    }
}
