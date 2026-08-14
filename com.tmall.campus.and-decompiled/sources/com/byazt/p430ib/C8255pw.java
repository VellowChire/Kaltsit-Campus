package com.byazt.p430ib;

import com.byazt.bdp.C7167vf;
import com.byazt.p262an.C7019a;
import com.byazt.p262an.C7021fo;
import com.byazt.p262an.C7025mj;
import com.byazt.p262an.C7027vf;
import com.byazt.p379fx.C7914vf;
import com.byazt.p612qq.AbstractRunnableC9647a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p771xl.C10744i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.byazt.ib.pw */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 34})
public final class C8255pw implements InterfaceC8245i {

    /* JADX INFO: renamed from: a */
    public final C7021fo f36171a;

    /* JADX INFO: renamed from: dt */
    public final boolean f36172dt;

    /* JADX INFO: renamed from: i */
    public AbstractC8256qa f36173i;

    /* JADX INFO: renamed from: t */
    public final C8263ww f36174t;

    /* JADX INFO: renamed from: vf */
    public final C8254p f36175vf;

    /* JADX INFO: renamed from: w */
    public boolean f36176w;

    private C8255pw(C8254p c8254p, C8263ww c8263ww, boolean z) {
        this.f36175vf = c8254p;
        this.f36174t = c8263ww;
        this.f36172dt = z;
        this.f36171a = new C7021fo(c8254p, z);
    }

    /* JADX INFO: renamed from: vf */
    public static C8255pw m37569vf(C8254p c8254p, C8263ww c8263ww, boolean z) {
        C8255pw c8255pw = new C8255pw(c8254p, c8263ww, z);
        c8255pw.f36173i = c8254p.m37535e().mo37581vf(c8255pw);
        return c8255pw;
    }

    @Override // com.byazt.p430ib.InterfaceC8245i
    /* JADX INFO: renamed from: vf */
    public C8263ww mo37447vf() {
        return this.f36174t;
    }

    @Override // com.byazt.p430ib.InterfaceC8245i
    /* JADX INFO: renamed from: a */
    public C8250mg mo37443a() throws IOException {
        synchronized (this) {
            if (this.f36176w) {
                throw new IllegalStateException("Already Executed");
            }
            this.f36176w = true;
        }
        m37568fo();
        try {
            try {
                C8265yz c8265yz = this.f36174t.f36251w;
                if (c8265yz != null) {
                    c8265yz.m37689vf();
                }
                this.f36175vf.m37549tn().m37442vf(this);
                C8250mg c8250mgM37571g = m37571g();
                if (c8250mgM37571g == null) {
                    throw new IOException("Canceled");
                }
                if (c8250mgM37571g.f36075t == 0) {
                    throw new IOException(c8250mgM37571g.f36068dt);
                }
                this.f36175vf.m37549tn().m37438a(this);
                return c8250mgM37571g;
            } catch (IOException e) {
                this.f36173i.mo37579vf(this, e);
                this.f36175vf.m37549tn().m37438a(this);
                return null;
            } catch (Exception e2) {
                this.f36173i.mo37579vf(this, new IOException(e2));
                this.f36175vf.m37549tn().m37438a(this);
                return null;
            }
        } catch (Throwable th) {
            this.f36175vf.m37549tn().m37438a(this);
            throw th;
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m37568fo() {
        this.f36171a.m26990vf(C10744i.m52748a().mo52757vf("response.body().close()"));
    }

    @Override // com.byazt.p430ib.InterfaceC8245i
    /* JADX INFO: renamed from: vf */
    public void mo37448vf(InterfaceC8262w interfaceC8262w) {
        try {
            synchronized (this) {
                if (this.f36176w) {
                    throw new IllegalStateException("Already Executed");
                }
                this.f36176w = true;
            }
            m37568fo();
            this.f36175vf.m37549tn().m37441vf(new vf(interfaceC8262w));
        } catch (Throwable th) {
            if (interfaceC8262w != null) {
                interfaceC8262w.mo37655vf(this, new IOException(th.getMessage()));
            }
        }
    }

    @Override // com.byazt.p430ib.InterfaceC8245i
    /* JADX INFO: renamed from: t */
    public void mo37446t() {
        this.f36171a.m26989vf();
    }

    @Override // com.byazt.p430ib.InterfaceC8245i
    /* JADX INFO: renamed from: dt */
    public boolean mo37444dt() {
        return this.f36171a.m26988a();
    }

    @Override // com.byazt.p430ib.InterfaceC8245i
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C8255pw mo37445i() {
        return m37569vf(this.f36175vf, this.f36174t, this.f36172dt);
    }

    /* JADX INFO: renamed from: com.byazt.ib.pw$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 72})
    public final class vf extends AbstractRunnableC9647a {

        /* JADX INFO: renamed from: t */
        public final InterfaceC8262w f36177t;

        public vf(InterfaceC8262w interfaceC8262w) {
            super("OkHttp %s", C8255pw.this.m37574y());
            this.f36177t = interfaceC8262w;
        }

        /* JADX INFO: renamed from: vf */
        public String m37577vf() {
            return C8255pw.this.f36174t.m37661vf().m37615mj();
        }

        /* JADX INFO: renamed from: a */
        public void m37575a() {
            C8265yz c8265yz;
            C8263ww c8263ww = C8255pw.this.f36174t;
            if (c8263ww == null || (c8265yz = c8263ww.f36251w) == null) {
                return;
            }
            c8265yz.m37693z();
        }

        @Override // com.byazt.p612qq.AbstractRunnableC9647a
        /* JADX INFO: renamed from: t */
        public void mo37576t() {
            C8265yz c8265yz;
            boolean z = false;
            try {
                try {
                    try {
                        C8263ww c8263ww = C8255pw.this.f36174t;
                        if (c8263ww != null && (c8265yz = c8263ww.f36251w) != null) {
                            c8265yz.m37689vf();
                        }
                        C8250mg c8250mgM37571g = C8255pw.this.m37571g();
                        try {
                            if (C8255pw.this.f36171a.m26988a()) {
                                this.f36177t.mo37655vf(C8255pw.this, new IOException("Canceled"));
                            } else {
                                this.f36177t.mo37654vf(C8255pw.this, c8250mgM37571g);
                            }
                            if (c8250mgM37571g.f36075t == 0) {
                                throw new IOException(c8250mgM37571g.f36068dt);
                            }
                        } catch (IOException e) {
                            e = e;
                            z = true;
                            if (!z) {
                                C8255pw.this.f36173i.mo37579vf(C8255pw.this, e);
                                this.f36177t.mo37655vf(C8255pw.this, e);
                            } else {
                                C10744i.m52748a().mo52758vf(4, "Callback failure for " + C8255pw.this.m37572mj(), e);
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                    }
                } catch (Exception e3) {
                    C8255pw.this.f36173i.mo37579vf(C8255pw.this, new IOException(e3));
                    this.f36177t.mo37655vf(C8255pw.this, new IOException(e3));
                }
                C8255pw.this.f36175vf.m37549tn().m37437a(this);
            } catch (Throwable th) {
                C8255pw.this.f36175vf.m37549tn().m37437a(this);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: mj */
    public String m37572mj() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo37444dt() ? "canceled " : "");
        sb.append(this.f36172dt ? "web socket" : "call");
        sb.append(" to ");
        sb.append(m37574y());
        return sb.toString();
    }

    /* JADX INFO: renamed from: y */
    public String m37574y() {
        return this.f36174t.m37661vf().m37613ju();
    }

    /* JADX INFO: renamed from: g */
    public C8250mg m37571g() throws IOException {
        ArrayList arrayList = new ArrayList(this.f36175vf.m37532cp());
        arrayList.add(this.f36171a);
        arrayList.add(new C7027vf(this.f36175vf.m37552w()));
        arrayList.add(new C7914vf(this.f36175vf.m37544mj()));
        arrayList.add(new C7167vf(this.f36175vf));
        if (!this.f36172dt) {
            arrayList.addAll(this.f36175vf.m37546p());
        }
        arrayList.add(new C7019a(this.f36172dt));
        return new C7025mj(arrayList, null, null, null, 0, this.f36174t, this, this.f36173i, this.f36175vf.m37550vf(), this.f36175vf.m37530a(), this.f36175vf.m37548t()).mo27010vf(this.f36174t);
    }
}
