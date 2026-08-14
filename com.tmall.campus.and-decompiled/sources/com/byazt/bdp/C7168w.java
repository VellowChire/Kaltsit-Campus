package com.byazt.bdp;

import com.byazt.p430ib.AbstractC8256qa;
import com.byazt.p430ib.C8252n;
import com.byazt.p430ib.C8260tn;
import com.byazt.p430ib.C8261vf;
import com.byazt.p430ib.InterfaceC8245i;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.bdp.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1030, 80})
public final class C7168w {

    /* JADX INFO: renamed from: a */
    public final C7163dt f29901a;

    /* JADX INFO: renamed from: dt */
    public final AbstractC8256qa f29902dt;

    /* JADX INFO: renamed from: t */
    public final InterfaceC8245i f29905t;

    /* JADX INFO: renamed from: vf */
    public final C8261vf f29906vf;

    /* JADX INFO: renamed from: w */
    public int f29907w;

    /* JADX INFO: renamed from: i */
    public List<Proxy> f29903i = Collections.emptyList();

    /* JADX INFO: renamed from: mj */
    public List<InetSocketAddress> f29904mj = Collections.emptyList();

    /* JADX INFO: renamed from: y */
    public final List<C8252n> f29908y = new ArrayList();

    public C7168w(C8261vf c8261vf, C7163dt c7163dt, InterfaceC8245i interfaceC8245i, AbstractC8256qa abstractC8256qa) throws IOException {
        this.f29906vf = c8261vf;
        this.f29901a = c7163dt;
        this.f29905t = interfaceC8245i;
        this.f29902dt = abstractC8256qa;
        m29346vf(c8261vf.m37649vf(), c8261vf.m37652y());
    }

    /* JADX INFO: renamed from: vf */
    public boolean m29350vf() {
        return m29344t() || !this.f29908y.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public vf m29348a() throws IOException {
        if (!m29350vf()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (m29344t()) {
            Proxy proxyM29343dt = m29343dt();
            int size = this.f29904mj.size();
            for (int i = 0; i < size; i++) {
                C8252n c8252n = new C8252n(this.f29906vf, proxyM29343dt, this.f29904mj.get(i));
                if (this.f29901a.m29303t(c8252n)) {
                    this.f29908y.add(c8252n);
                } else {
                    arrayList.add(c8252n);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.f29908y);
            this.f29908y.clear();
        }
        return new vf(arrayList);
    }

    /* JADX INFO: renamed from: vf */
    public void m29349vf(C8252n c8252n, IOException iOException) {
        if (c8252n.m37519a().type() != Proxy.Type.DIRECT && this.f29906vf.m37647mj() != null) {
            this.f29906vf.m37647mj().connectFailed(this.f29906vf.m37649vf().m37606a(), c8252n.m37519a().address(), iOException);
        }
        this.f29901a.m29304vf(c8252n);
    }

    /* JADX INFO: renamed from: vf */
    private void m29346vf(C8260tn c8260tn, Proxy proxy) throws IOException {
        List<Proxy> listM46154vf;
        if (proxy != null) {
            this.f29903i = Collections.singletonList(proxy);
        } else {
            try {
                List<Proxy> listSelect = this.f29906vf.m37647mj().select(c8260tn.m37606a());
                if (listSelect != null && !listSelect.isEmpty()) {
                    listM46154vf = C9649t.m46153vf(listSelect);
                } else {
                    listM46154vf = C9649t.m46154vf(Proxy.NO_PROXY);
                }
                this.f29903i = listM46154vf;
            } catch (IllegalArgumentException unused) {
                throw new IOException();
            }
        }
        this.f29907w = 0;
    }

    /* JADX INFO: renamed from: t */
    private boolean m29344t() {
        return this.f29907w < this.f29903i.size();
    }

    /* JADX INFO: renamed from: dt */
    private Proxy m29343dt() throws IOException {
        if (!m29344t()) {
            throw new SocketException("No route to " + this.f29906vf.m37649vf().m37615mj() + "; exhausted proxy configurations: " + this.f29903i);
        }
        List<Proxy> list = this.f29903i;
        int i = this.f29907w;
        this.f29907w = i + 1;
        Proxy proxy = list.get(i);
        m29347vf(proxy);
        return proxy;
    }

    /* JADX INFO: renamed from: vf */
    private void m29347vf(Proxy proxy) throws IOException {
        String strM37615mj;
        int iM37620y;
        this.f29904mj = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strM37615mj = this.f29906vf.m37649vf().m37615mj();
            iM37620y = this.f29906vf.m37649vf().m37620y();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strM37615mj = m29345vf(inetSocketAddress);
            iM37620y = inetSocketAddress.getPort();
        }
        if (iM37620y <= 0 || iM37620y > 65535) {
            throw new SocketException("No route to " + strM37615mj + SymbolExpUtil.SYMBOL_COLON + iM37620y + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.f29904mj.add(InetSocketAddress.createUnresolved(strM37615mj, iM37620y));
            return;
        }
        List<InetAddress> listMo37477vf = this.f29906vf.m37642a().mo37477vf(strM37615mj);
        if (listMo37477vf.isEmpty()) {
            return;
        }
        int size = listMo37477vf.size();
        for (int i = 0; i < size; i++) {
            this.f29904mj.add(new InetSocketAddress(listMo37477vf.get(i), iM37620y));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m29345vf(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }

    /* JADX INFO: renamed from: com.byazt.bdp.w$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1030, 480})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public int f29909a = 0;

        /* JADX INFO: renamed from: vf */
        public final List<C8252n> f29910vf;

        public vf(List<C8252n> list) {
            this.f29910vf = list;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m29353vf() {
            return this.f29909a < this.f29910vf.size();
        }

        /* JADX INFO: renamed from: a */
        public C8252n m29351a() {
            if (!m29353vf()) {
                throw new NoSuchElementException();
            }
            List<C8252n> list = this.f29910vf;
            int i = this.f29909a;
            this.f29909a = i + 1;
            return list.get(i);
        }

        /* JADX INFO: renamed from: t */
        public List<C8252n> m29352t() {
            return new ArrayList(this.f29910vf);
        }
    }
}
