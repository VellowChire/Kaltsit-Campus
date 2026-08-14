package com.anythink.core.common.p164n.p166b.p167a.p169b;

import com.anythink.core.common.p164n.p166b.AbstractC5026r;
import com.anythink.core.common.p164n.p166b.C4936a;
import com.anythink.core.common.p164n.p166b.C5006ah;
import com.anythink.core.common.p164n.p166b.C5030v;
import com.anythink.core.common.p164n.p166b.InterfaceC5013e;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b.i */
/* JADX INFO: loaded from: classes2.dex */
final class C4953i {

    /* JADX INFO: renamed from: a */
    private final C4936a f15637a;

    /* JADX INFO: renamed from: b */
    private final C4951g f15638b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5013e f15639c;

    /* JADX INFO: renamed from: d */
    private final AbstractC5026r f15640d;

    /* JADX INFO: renamed from: e */
    private List<Proxy> f15641e;

    /* JADX INFO: renamed from: f */
    private int f15642f;

    /* JADX INFO: renamed from: g */
    private List<InetSocketAddress> f15643g = Collections.emptyList();

    /* JADX INFO: renamed from: h */
    private final List<C5006ah> f15644h = new ArrayList();

    public C4953i(C4936a c4936a, C4951g c4951g, InterfaceC5013e interfaceC5013e, AbstractC5026r abstractC5026r) {
        List<Proxy> listM12079a;
        this.f15641e = Collections.emptyList();
        this.f15637a = c4936a;
        this.f15638b = c4951g;
        this.f15639c = interfaceC5013e;
        this.f15640d = abstractC5026r;
        C5030v c5030vM11874a = c4936a.m11874a();
        Proxy proxyM11882h = c4936a.m11882h();
        if (proxyM11882h != null) {
            listM12079a = Collections.singletonList(proxyM11882h);
        } else {
            List<Proxy> listSelect = c4936a.m11881g().select(c5030vM11874a.m12871a());
            if (listSelect != null && !listSelect.isEmpty()) {
                listM12079a = C4955c.m12078a(listSelect);
            } else {
                listM12079a = C4955c.m12079a(Proxy.NO_PROXY);
            }
        }
        this.f15641e = listM12079a;
        this.f15642f = 0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12041a() {
        return m12039c() || !this.f15644h.isEmpty();
    }

    /* JADX INFO: renamed from: b */
    public final a m12042b() throws SocketException, UnknownHostException {
        if (!m12041a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (m12039c()) {
            if (!m12039c()) {
                throw new SocketException("No route to " + this.f15637a.m11874a().m12877f() + "; exhausted proxy configurations: " + this.f15641e);
            }
            List<Proxy> list = this.f15641e;
            int i = this.f15642f;
            this.f15642f = i + 1;
            Proxy proxy = list.get(i);
            m12038a(proxy);
            int size = this.f15643g.size();
            for (int i2 = 0; i2 < size; i2++) {
                C5006ah c5006ah = new C5006ah(this.f15637a, proxy, this.f15643g.get(i2));
                if (this.f15638b.m12032c(c5006ah)) {
                    this.f15644h.add(c5006ah);
                } else {
                    arrayList.add(c5006ah);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.f15644h);
            this.f15644h.clear();
        }
        return new a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    private void m12037a(C5030v c5030v, Proxy proxy) {
        List<Proxy> listM12079a;
        if (proxy != null) {
            listM12079a = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.f15637a.m11881g().select(c5030v.m12871a());
            if (listSelect != null && !listSelect.isEmpty()) {
                listM12079a = C4955c.m12078a(listSelect);
            } else {
                listM12079a = C4955c.m12079a(Proxy.NO_PROXY);
            }
        }
        this.f15641e = listM12079a;
        this.f15642f = 0;
    }

    /* JADX INFO: renamed from: c */
    private boolean m12039c() {
        return this.f15642f < this.f15641e.size();
    }

    /* JADX INFO: renamed from: d */
    private Proxy m12040d() throws SocketException, UnknownHostException {
        if (!m12039c()) {
            throw new SocketException("No route to " + this.f15637a.m11874a().m12877f() + "; exhausted proxy configurations: " + this.f15641e);
        }
        List<Proxy> list = this.f15641e;
        int i = this.f15642f;
        this.f15642f = i + 1;
        Proxy proxy = list.get(i);
        m12038a(proxy);
        return proxy;
    }

    /* JADX INFO: renamed from: a */
    private void m12038a(Proxy proxy) throws SocketException, UnknownHostException {
        String strM12877f;
        int iM12878g;
        this.f15643g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strM12877f = this.f15637a.m11874a().m12877f();
            iM12878g = this.f15637a.m11874a().m12878g();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                strM12877f = inetSocketAddress.getHostName();
            } else {
                strM12877f = address.getHostAddress();
            }
            iM12878g = inetSocketAddress.getPort();
        }
        if (iM12878g <= 0 || iM12878g > 65535) {
            throw new SocketException("No route to " + strM12877f + SymbolExpUtil.SYMBOL_COLON + iM12878g + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.f15643g.add(InetSocketAddress.createUnresolved(strM12877f, iM12878g));
            return;
        }
        List<InetAddress> listMo11567a = this.f15637a.m11876b().mo11567a(strM12877f);
        if (listMo11567a.isEmpty()) {
            throw new UnknownHostException(this.f15637a.m11876b() + " returned no addresses for " + strM12877f);
        }
        int size = listMo11567a.size();
        for (int i = 0; i < size; i++) {
            this.f15643g.add(new InetSocketAddress(listMo11567a.get(i), iM12878g));
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m12036a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b.i$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final List<C5006ah> f15645a;

        /* JADX INFO: renamed from: b */
        private int f15646b = 0;

        public a(List<C5006ah> list) {
            this.f15645a = list;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m12043a() {
            return this.f15646b < this.f15645a.size();
        }

        /* JADX INFO: renamed from: b */
        public final C5006ah m12044b() {
            if (!m12043a()) {
                throw new NoSuchElementException();
            }
            List<C5006ah> list = this.f15645a;
            int i = this.f15646b;
            this.f15646b = i + 1;
            return list.get(i);
        }

        /* JADX INFO: renamed from: c */
        public final List<C5006ah> m12045c() {
            return new ArrayList(this.f15645a);
        }
    }
}
