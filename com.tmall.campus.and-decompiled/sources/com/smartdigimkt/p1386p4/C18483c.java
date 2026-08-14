package com.smartdigimkt.p1386p4;

import com.smartdigimkt.p1380o4.AbstractC18416d;
import com.smartdigimkt.p1380o4.InterfaceC18415c;
import com.smartdigimkt.p1435x3.AbstractRunnableC19204g;
import java.net.Socket;
import java.net.SocketException;

/* JADX INFO: renamed from: com.smartdigimkt.p4.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18483c extends AbstractRunnableC19204g {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18416d f68317b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC18415c f68318c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18484d f68319d;

    public C18483c(AbstractC18484d abstractC18484d, AbstractC18416d abstractC18416d, InterfaceC18415c interfaceC18415c) {
        this.f68319d = abstractC18484d;
        this.f68317b = abstractC18416d;
        this.f68318c = interfaceC18415c;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // com.smartdigimkt.p1435x3.AbstractRunnableC19204g
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo77300b() {
        InterfaceC18415c interfaceC18415c;
        try {
            AbstractC18484d.m77474a(this.f68319d, this.f68317b);
            this.f68319d.mo77473a(this.f68317b, this.f68318c);
        } catch (SocketException e) {
            String str = this.f68319d.f68320a;
            e.getMessage();
            this.f68317b.toString();
            AbstractC18484d abstractC18484d = this.f68319d;
            synchronized (abstractC18484d) {
                try {
                    Socket socket = abstractC18484d.f68323d;
                    if (socket != null) {
                        socket.close();
                        abstractC18484d.f68323d = null;
                    }
                } catch (Exception unused) {
                }
                try {
                    AbstractC18484d.m77474a(this.f68319d, this.f68317b);
                    this.f68319d.mo77473a(this.f68317b, this.f68318c);
                } catch (Throwable th) {
                    String str2 = this.f68319d.f68320a;
                    e.getMessage();
                    this.f68317b.toString();
                    th = th;
                    String str3 = this.f68319d.f68320a;
                    th.toString();
                    AbstractC18484d abstractC18484d2 = this.f68319d;
                    this.f68317b.mo77396a(abstractC18484d2.f68322c, th + "", abstractC18484d2.f68321b);
                    interfaceC18415c = this.f68318c;
                    if (interfaceC18415c == null) {
                        interfaceC18415c.mo77400a(th);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            String str32 = this.f68319d.f68320a;
            th.toString();
            AbstractC18484d abstractC18484d22 = this.f68319d;
            this.f68317b.mo77396a(abstractC18484d22.f68322c, th + "", abstractC18484d22.f68321b);
            interfaceC18415c = this.f68318c;
            if (interfaceC18415c == null) {
            }
        }
    }
}
