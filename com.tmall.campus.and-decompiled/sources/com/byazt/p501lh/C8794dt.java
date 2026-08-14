package com.byazt.p501lh;

import com.byazt.p428i.InterfaceC8201g;
import com.byazt.p505ln.C8826qa;
import com.byazt.p645s.C9879t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lh.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1725, 71})
public class C8794dt implements InterfaceC8201g {

    /* JADX INFO: renamed from: a */
    public final List<C9879t> f39020a;

    /* JADX INFO: renamed from: dt */
    public boolean f39021dt;

    /* JADX INFO: renamed from: i */
    public long f39022i;

    /* JADX INFO: renamed from: t */
    public InterfaceC8201g f39023t;

    /* JADX INFO: renamed from: vf */
    public final Object f39024vf;

    /* JADX INFO: renamed from: w */
    public InputStream f39025w;

    /* JADX INFO: renamed from: vf */
    public boolean m40911vf(int i) {
        return i >= 200 && i < 300;
    }

    /* JADX INFO: renamed from: i */
    public void m40909i() throws InterruptedException {
        synchronized (this.f39024vf) {
            try {
                if (this.f39021dt && this.f39023t == null) {
                    this.f39024vf.wait();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.p428i.InterfaceC8201g
    /* JADX INFO: renamed from: vf */
    public InputStream mo32906vf() throws IOException {
        InputStream inputStream = this.f39025w;
        if (inputStream != null) {
            return inputStream;
        }
        return null;
    }

    @Override // com.byazt.p428i.InterfaceC8201g
    /* JADX INFO: renamed from: dt */
    public void mo32903dt() {
        InterfaceC8201g interfaceC8201g = this.f39023t;
        if (interfaceC8201g != null) {
            interfaceC8201g.mo32903dt();
        }
    }

    @Override // com.byazt.p428i.InterfaceC8204mj
    /* JADX INFO: renamed from: vf */
    public String mo32907vf(String str) {
        InterfaceC8201g interfaceC8201g = this.f39023t;
        if (interfaceC8201g != null) {
            return interfaceC8201g.mo32907vf(str);
        }
        return null;
    }

    @Override // com.byazt.p428i.InterfaceC8204mj
    /* JADX INFO: renamed from: a */
    public int mo32902a() throws IOException {
        InterfaceC8201g interfaceC8201g = this.f39023t;
        if (interfaceC8201g != null) {
            return interfaceC8201g.mo32902a();
        }
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public List<C9879t> m40912w() {
        return this.f39020a;
    }

    @Override // com.byazt.p428i.InterfaceC8204mj
    /* JADX INFO: renamed from: t */
    public void mo32905t() {
        InterfaceC8201g interfaceC8201g = this.f39023t;
        if (interfaceC8201g != null) {
            interfaceC8201g.mo32905t();
        }
    }

    /* JADX INFO: renamed from: mj */
    public boolean m40910mj() {
        try {
            InterfaceC8201g interfaceC8201g = this.f39023t;
            if (interfaceC8201g != null) {
                if (m40911vf(interfaceC8201g.mo32902a())) {
                    return true;
                }
            }
            return false;
        } catch (IOException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: y */
    public boolean m40913y() {
        return System.currentTimeMillis() - this.f39022i < C8793a.f39017vf;
    }
}
