package com.beizi.fusion;

import com.beizi.fusion.C6765xi;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.beizi.fusion.sa */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractRunnableC6572sa implements Runnable {

    /* JADX INFO: renamed from: a */
    protected InterfaceC6393me f26352a;

    /* JADX INFO: renamed from: b */
    protected boolean f26353b;

    /* JADX INFO: renamed from: c */
    protected InterfaceC6628ua f26354c;

    /* JADX INFO: renamed from: d */
    private final Set f26355d = new HashSet();

    public AbstractRunnableC6572sa(InterfaceC6393me interfaceC6393me, InterfaceC6628ua interfaceC6628ua) {
        this.f26352a = interfaceC6393me;
        this.f26353b = interfaceC6393me.mo22999d();
        this.f26354c = interfaceC6628ua;
    }

    /* JADX INFO: renamed from: a */
    private void m24473a(int i, String str) {
    }

    /* JADX INFO: renamed from: a */
    public void m24475a(InterfaceC6491pc interfaceC6491pc) {
        this.f26355d.clear();
        InterfaceC6628ua interfaceC6628ua = this.f26354c;
        if (interfaceC6628ua != null) {
            interfaceC6628ua.mo19408a(interfaceC6491pc);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24474a(int i, InputStream inputStream) {
        this.f26355d.clear();
        InterfaceC6628ua interfaceC6628ua = this.f26354c;
        if (interfaceC6628ua != null) {
            interfaceC6628ua.mo20066a(i, inputStream);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24476a(String str) {
        this.f26355d.add(str);
    }

    /* JADX INFO: renamed from: a */
    public void m24477a(String str, int i) {
        if (this.f26353b) {
            if (this.f26355d.contains(str)) {
                m24475a(C6765xi.a.ERROR_REDIRECT_LOOP);
                return;
            } else {
                this.f26352a = new C6388m9(str, this.f26352a);
                run();
                return;
            }
        }
        m24473a(i, str);
    }
}
