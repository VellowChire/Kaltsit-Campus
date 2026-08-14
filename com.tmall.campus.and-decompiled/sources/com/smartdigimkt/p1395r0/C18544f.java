package com.smartdigimkt.p1395r0;

import android.net.Uri;
import com.smartdigimkt.p1346j0.C18091b;
import com.smartdigimkt.p1346j0.C18097h;
import com.smartdigimkt.p1346j0.InterfaceC18093d;
import com.smartdigimkt.p1414u0.C18985k;
import com.smartdigimkt.p1414u0.InterfaceC18983i;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1420v0.C19084d;
import java.io.IOException;

/* JADX INFO: renamed from: com.smartdigimkt.r0.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18544f {

    /* JADX INFO: renamed from: a */
    public final Uri f68420a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18983i f68421b;

    /* JADX INFO: renamed from: c */
    public final C18546g f68422c;

    /* JADX INFO: renamed from: d */
    public final C19084d f68423d;

    /* JADX INFO: renamed from: e */
    public final C18097h f68424e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f68425f;

    /* JADX INFO: renamed from: g */
    public boolean f68426g;

    /* JADX INFO: renamed from: h */
    public long f68427h;

    /* JADX INFO: renamed from: i */
    public C18985k f68428i;

    /* JADX INFO: renamed from: j */
    public long f68429j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C18550i f68430k;

    public C18544f(C18550i c18550i, Uri uri, InterfaceC18983i interfaceC18983i, C18546g c18546g, C19084d c19084d) {
        this.f68430k = c18550i;
        uri.getClass();
        this.f68420a = uri;
        interfaceC18983i.getClass();
        this.f68421b = interfaceC18983i;
        c18546g.getClass();
        this.f68422c = c18546g;
        this.f68423d = c19084d;
        this.f68424e = new C18097h();
        this.f68426g = true;
        this.f68429j = -1L;
    }

    /* JADX INFO: renamed from: a */
    public final void m77533a() throws Throwable {
        C18091b c18091b;
        int iMo77188a = 0;
        while (iMo77188a == 0 && !this.f68425f) {
            try {
                long j = this.f68424e.f67123a;
                C18985k c18985k = new C18985k(this.f68420a, j, this.f68430k.f68458g);
                this.f68428i = c18985k;
                long jMo77891a = this.f68421b.mo77891a(c18985k);
                this.f68429j = jMo77891a;
                if (jMo77891a != -1) {
                    this.f68429j = jMo77891a + j;
                }
                InterfaceC18983i interfaceC18983i = this.f68421b;
                c18091b = new C18091b(interfaceC18983i, j, this.f68429j);
                try {
                    C18546g c18546g = this.f68422c;
                    interfaceC18983i.mo77892a();
                    InterfaceC18093d interfaceC18093dM77534a = c18546g.m77534a(c18091b);
                    if (this.f68426g) {
                        interfaceC18093dM77534a.mo77189a(j, this.f68427h);
                        this.f68426g = false;
                    }
                    while (iMo77188a == 0 && !this.f68425f) {
                        C19084d c19084d = this.f68423d;
                        synchronized (c19084d) {
                            while (!c19084d.f70330a) {
                                c19084d.wait();
                            }
                        }
                        iMo77188a = interfaceC18093dM77534a.mo77188a(c18091b, this.f68424e);
                        long j2 = c18091b.f67115d;
                        if (j2 > this.f68430k.f68459h + j) {
                            this.f68423d.m77998a();
                            C18550i c18550i = this.f68430k;
                            c18550i.f68465n.post(c18550i.f68464m);
                            j = j2;
                        }
                    }
                    if (iMo77188a == 1) {
                        iMo77188a = 0;
                    } else {
                        this.f68424e.f67123a = c18091b.f67115d;
                        long j3 = this.f68428i.f70091b;
                    }
                    InterfaceC18983i interfaceC18983i2 = this.f68421b;
                    int i = AbstractC19100t.f70365a;
                    if (interfaceC18983i2 != null) {
                        try {
                            interfaceC18983i2.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (iMo77188a != 1 && c18091b != null) {
                        this.f68424e.f67123a = c18091b.f67115d;
                        long j4 = this.f68428i.f70091b;
                    }
                    InterfaceC18983i interfaceC18983i3 = this.f68421b;
                    int i2 = AbstractC19100t.f70365a;
                    if (interfaceC18983i3 != null) {
                        try {
                            interfaceC18983i3.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                c18091b = null;
            }
        }
    }
}
