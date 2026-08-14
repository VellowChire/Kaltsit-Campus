package com.octopus.p1218ad.internal.p1261d;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.octopus.p1218ad.internal.p1261d.p1262a.C17256b;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.i */
/* JADX INFO: compiled from: HttpProxyCacheServerClients.java */
/* JADX INFO: loaded from: classes6.dex */
final class C17273i {

    /* JADX INFO: renamed from: a */
    private final AtomicInteger f63853a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    private final String f63854b;

    /* JADX INFO: renamed from: c */
    private volatile C17271g f63855c;

    /* JADX INFO: renamed from: d */
    private final List<InterfaceC17262b> f63856d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC17262b f63857e;

    /* JADX INFO: renamed from: f */
    private final C17267c f63858f;

    public C17273i(String str, C17267c c17267c) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f63856d = copyOnWriteArrayList;
        this.f63854b = (String) C17278n.m75292a(str);
        this.f63858f = (C17267c) C17278n.m75292a(c17267c);
        this.f63857e = new a(str, copyOnWriteArrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m75270a(C17269e c17269e, Socket socket) throws IOException, C17280p {
        m75265b();
        try {
            this.f63853a.incrementAndGet();
            this.f63855c.m75241a(c17269e, socket);
        } finally {
            m75266c();
        }
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m75265b() throws C17280p {
        try {
            this.f63855c = this.f63855c == null ? m75267d() : this.f63855c;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m75266c() {
        if (this.f63853a.decrementAndGet() <= 0) {
            this.f63855c.m75308a();
            this.f63855c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75269a(InterfaceC17262b interfaceC17262b) {
        this.f63856d.add(interfaceC17262b);
    }

    /* JADX INFO: renamed from: b */
    public void m75271b(InterfaceC17262b interfaceC17262b) {
        this.f63856d.remove(interfaceC17262b);
    }

    /* JADX INFO: renamed from: a */
    public int m75268a() {
        return this.f63853a.get();
    }

    /* JADX INFO: renamed from: d */
    private C17271g m75267d() throws C17280p {
        String str = this.f63854b;
        C17267c c17267c = this.f63858f;
        C17271g c17271g = new C17271g(new C17274j(str, c17267c.f63825d, c17267c.f63826e), new C17256b(this.f63858f.m75229a(this.f63854b), this.f63858f.f63824c));
        c17271g.m75240a(this.f63857e);
        return c17271g;
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.d.i$a */
    /* JADX INFO: compiled from: HttpProxyCacheServerClients.java */
    public static final class a extends Handler implements InterfaceC17262b {

        /* JADX INFO: renamed from: a */
        private final String f63859a;

        /* JADX INFO: renamed from: b */
        private final List<InterfaceC17262b> f63860b;

        public a(String str, List<InterfaceC17262b> list) {
            super(Looper.getMainLooper());
            this.f63859a = str;
            this.f63860b = list;
        }

        @Override // com.octopus.p1218ad.internal.p1261d.InterfaceC17262b
        /* JADX INFO: renamed from: a */
        public void mo75222a(File file, String str, int i) {
            Message messageObtainMessage = obtainMessage();
            messageObtainMessage.arg1 = i;
            messageObtainMessage.obj = file;
            sendMessage(messageObtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Iterator<InterfaceC17262b> it = this.f63860b.iterator();
            while (it.hasNext()) {
                it.next().mo75222a((File) message.obj, this.f63859a, message.arg1);
            }
        }
    }
}
