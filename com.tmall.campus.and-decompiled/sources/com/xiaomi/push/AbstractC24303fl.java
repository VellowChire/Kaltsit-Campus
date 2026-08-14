package com.xiaomi.push;

import android.util.Pair;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.AbstractC24467ba;
import com.xiaomi.push.service.C24462aw;
import com.xiaomi.push.service.XMPushService;
import java.io.Reader;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.xiaomi.push.fl */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24303fl {

    /* JADX INFO: renamed from: a */
    public static final AtomicInteger f76670a = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public static boolean f76671a;

    /* JADX INFO: renamed from: a */
    public C24304fm f76674a;

    /* JADX INFO: renamed from: a */
    public XMPushService f76676a;

    /* JADX INFO: renamed from: a */
    public int f76672a = 0;

    /* JADX INFO: renamed from: a */
    public long f76673a = -1;

    /* JADX INFO: renamed from: b */
    public volatile long f76682b = 0;

    /* JADX INFO: renamed from: c */
    public volatile long f76686c = 0;

    /* JADX INFO: renamed from: a */
    public LinkedList<Pair<Integer, Long>> f76679a = new LinkedList<>();

    /* JADX INFO: renamed from: a */
    public final Collection<InterfaceC24306fo> f76678a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public final Map<InterfaceC24308fq, a> f76680a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public final Map<InterfaceC24308fq, a> f76684b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public InterfaceC24315fx f76675a = null;

    /* JADX INFO: renamed from: a */
    public String f76677a = "";

    /* JADX INFO: renamed from: b */
    public String f76683b = "";

    /* JADX INFO: renamed from: c */
    public int f76685c = 2;

    /* JADX INFO: renamed from: b */
    public final int f76681b = f76670a.getAndIncrement();

    /* JADX INFO: renamed from: e */
    public long f76688e = 0;

    /* JADX INFO: renamed from: d */
    public long f76687d = 0;

    /* JADX INFO: renamed from: com.xiaomi.push.fl$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public InterfaceC24308fq f76689a;

        /* JADX INFO: renamed from: a */
        public InterfaceC24316fy f76690a;

        public a(InterfaceC24308fq interfaceC24308fq, InterfaceC24316fy interfaceC24316fy) {
            this.f76689a = interfaceC24308fq;
            this.f76690a = interfaceC24316fy;
        }

        /* JADX INFO: renamed from: a */
        public void m84914a(C24292fa c24292fa) {
            this.f76689a.mo84884a(c24292fa);
        }

        /* JADX INFO: renamed from: a */
        public void m84915a(AbstractC24321gc abstractC24321gc) {
            InterfaceC24316fy interfaceC24316fy = this.f76690a;
            if (interfaceC24316fy == null || interfaceC24316fy.mo84886a(abstractC24321gc)) {
                this.f76689a.mo84885a(abstractC24321gc);
            }
        }
    }

    static {
        f76671a = false;
        try {
            f76671a = Boolean.getBoolean("smack.debugEnabled");
        } catch (Exception unused) {
        }
        C24309fr.m84930a();
    }

    public AbstractC24303fl(XMPushService xMPushService, C24304fm c24304fm) {
        this.f76674a = c24304fm;
        this.f76676a = xMPushService;
        m84905b();
    }

    /* JADX INFO: renamed from: a */
    public int m84891a() {
        return this.f76672a;
    }

    /* JADX INFO: renamed from: a */
    public long m84892a() {
        return this.f76686c;
    }

    /* JADX INFO: renamed from: a */
    public C24304fm m84893a() {
        return this.f76674a;
    }

    /* JADX INFO: renamed from: a */
    public String mo84894a() {
        return this.f76674a.m84925c();
    }

    /* JADX INFO: renamed from: a */
    public final String m84895a(int i) {
        return i == 1 ? "connected" : i == 0 ? "connecting" : i == 2 ? "disconnected" : "unknown";
    }

    /* JADX INFO: renamed from: a */
    public Map<InterfaceC24308fq, a> m84896a() {
        return this.f76680a;
    }

    /* JADX INFO: renamed from: a */
    public final void m84897a(int i) {
        synchronized (this.f76679a) {
            try {
                if (i == 1) {
                    this.f76679a.clear();
                } else {
                    this.f76679a.add(new Pair<>(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis())));
                    if (this.f76679a.size() > 6) {
                        this.f76679a.remove(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84898a(int i, int i2, Exception exc) {
        int i3 = this.f76685c;
        if (i != i3) {
            AbstractC24090b.m83710a(String.format("update the connection status. %1$s -> %2$s : %3$s ", m84895a(i3), m84895a(i), AbstractC24467ba.m86156a(i2)));
        }
        if (C24198bh.m84153b(this.f76676a)) {
            m84897a(i);
        }
        if (i == 1) {
            this.f76676a.m85903a(10);
            if (this.f76685c != 0) {
                AbstractC24090b.m83710a("try set connected while not connecting.");
            }
            this.f76685c = i;
            Iterator<InterfaceC24306fo> it = this.f76678a.iterator();
            while (it.hasNext()) {
                it.next().mo84890b(this);
            }
            return;
        }
        if (i == 0) {
            if (this.f76685c != 2) {
                AbstractC24090b.m83710a("try set connecting while not disconnected.");
            }
            this.f76685c = i;
            Iterator<InterfaceC24306fo> it2 = this.f76678a.iterator();
            while (it2.hasNext()) {
                it2.next().mo84887a(this);
            }
            return;
        }
        if (i == 2) {
            this.f76676a.m85903a(10);
            int i4 = this.f76685c;
            if (i4 == 0) {
                Iterator<InterfaceC24306fo> it3 = this.f76678a.iterator();
                while (it3.hasNext()) {
                    it3.next().mo84889a(this, exc == null ? new CancellationException("disconnect while connecting") : exc);
                }
            } else if (i4 == 1) {
                Iterator<InterfaceC24306fo> it4 = this.f76678a.iterator();
                while (it4.hasNext()) {
                    it4.next().mo84888a(this, i2, exc);
                }
            }
            this.f76685c = i;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m84899a(InterfaceC24306fo interfaceC24306fo) {
        if (interfaceC24306fo == null || this.f76678a.contains(interfaceC24306fo)) {
            return;
        }
        this.f76678a.add(interfaceC24306fo);
    }

    /* JADX INFO: renamed from: a */
    public void m84900a(InterfaceC24308fq interfaceC24308fq, InterfaceC24316fy interfaceC24316fy) {
        if (interfaceC24308fq == null) {
            throw new NullPointerException("Packet listener is null.");
        }
        this.f76680a.put(interfaceC24308fq, new a(interfaceC24308fq, interfaceC24316fy));
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo84870a(AbstractC24321gc abstractC24321gc);

    /* JADX INFO: renamed from: a */
    public abstract void mo84871a(C24462aw.b bVar);

    /* JADX INFO: renamed from: a */
    public synchronized void m84901a(String str) {
        try {
            if (this.f76685c == 0) {
                AbstractC24090b.m83710a("setChallenge hash = " + C24203bm.m84191a(str).substring(0, 8));
                this.f76677a = str;
                m84898a(1, 0, null);
            } else {
                AbstractC24090b.m83710a("ignore setChallenge because connection was disconnected");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo84872a(String str, String str2);

    /* JADX INFO: renamed from: a */
    public abstract void mo84874a(C24292fa[] c24292faArr);

    /* JADX INFO: renamed from: a */
    public boolean mo84875a() {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m84902a(long j) {
        return this.f76688e >= j;
    }

    /* JADX INFO: renamed from: b */
    public int m84903b() {
        return this.f76685c;
    }

    /* JADX INFO: renamed from: b */
    public String m84904b() {
        return this.f76674a.m84923b();
    }

    /* JADX INFO: renamed from: b */
    public void m84905b() {
        String property;
        if (this.f76674a.m84921a() && this.f76675a == null) {
            Class<?> cls = null;
            try {
                property = System.getProperty("smack.debuggerClass");
            } catch (Throwable unused) {
                property = null;
            }
            if (property != null) {
                try {
                    cls = Class.forName(property);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (cls == null) {
                this.f76675a = new C24301fj(this);
                return;
            }
            try {
                this.f76675a = (InterfaceC24315fx) cls.getConstructor(AbstractC24303fl.class, Writer.class, Reader.class).newInstance(this);
            } catch (Exception e2) {
                throw new IllegalArgumentException("Can't initialize the configured debugger!", e2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo84906b(int i, Exception exc);

    /* JADX INFO: renamed from: b */
    public abstract void mo84877b(C24292fa c24292fa);

    /* JADX INFO: renamed from: b */
    public void m84907b(InterfaceC24306fo interfaceC24306fo) {
        this.f76678a.remove(interfaceC24306fo);
    }

    /* JADX INFO: renamed from: b */
    public void m84908b(InterfaceC24308fq interfaceC24308fq, InterfaceC24316fy interfaceC24316fy) {
        if (interfaceC24308fq == null) {
            throw new NullPointerException("Packet listener is null.");
        }
        this.f76684b.put(interfaceC24308fq, new a(interfaceC24308fq, interfaceC24316fy));
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo84909b(boolean z);

    /* JADX INFO: renamed from: b */
    public boolean m84910b() {
        return this.f76685c == 0;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m84911c() {
        this.f76688e = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: c */
    public boolean m84912c() {
        return this.f76685c == 1;
    }

    /* JADX INFO: renamed from: d */
    public void m84913d() {
        synchronized (this.f76679a) {
            this.f76679a.clear();
        }
    }
}
