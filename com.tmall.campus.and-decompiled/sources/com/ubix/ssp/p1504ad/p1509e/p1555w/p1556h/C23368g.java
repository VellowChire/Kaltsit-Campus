package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s.C23381b;
import java.io.File;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.g */
/* JADX INFO: loaded from: classes7.dex */
final class C23368g {

    /* JADX INFO: renamed from: a */
    private final AtomicInteger f73216a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    private final String f73217b;

    /* JADX INFO: renamed from: c */
    private volatile C23366e f73218c;

    /* JADX INFO: renamed from: d */
    private final List<InterfaceC23363b> f73219d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC23363b f73220e;

    /* JADX INFO: renamed from: f */
    private final C23364c f73221f;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.g$a */
    public static final class a extends Handler implements InterfaceC23363b {

        /* JADX INFO: renamed from: a */
        private final String f73222a;

        /* JADX INFO: renamed from: b */
        private final List<InterfaceC23363b> f73223b;

        public a(String str, List<InterfaceC23363b> list) {
            super(Looper.getMainLooper());
            this.f73222a = str;
            this.f73223b = list;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23363b
        /* JADX INFO: renamed from: a */
        public void mo79463a(File file, String str, int i) {
            Message messageObtainMessage = obtainMessage();
            messageObtainMessage.arg1 = i;
            messageObtainMessage.obj = file;
            sendMessage(messageObtainMessage);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Iterator<InterfaceC23363b> it = this.f73223b.iterator();
            while (it.hasNext()) {
                it.next().mo79463a((File) message.obj, this.f73222a, message.arg1);
            }
        }
    }

    public C23368g(String str, C23364c c23364c) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f73219d = copyOnWriteArrayList;
        this.f73217b = (String) C23373l.m80458a(str);
        this.f73221f = (C23364c) C23373l.m80458a(c23364c);
        this.f73220e = new a(str, copyOnWriteArrayList);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m80433a() {
        if (this.f73216a.decrementAndGet() <= 0) {
            this.f73218c.m80476g();
            this.f73218c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    private C23366e m80434b() {
        String str = this.f73217b;
        C23364c c23364c = this.f73221f;
        C23366e c23366e = new C23366e(new C23369h(str, c23364c.f73189d, c23364c.f73190e), new C23381b(this.f73221f.m80396a(this.f73217b), this.f73221f.f73188c));
        c23366e.m80406a(this.f73220e);
        return c23366e;
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m80435c() {
        try {
            this.f73218c = this.f73218c == null ? m80434b() : this.f73218c;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80436a(InterfaceC23363b interfaceC23363b) {
        this.f73219d.add(interfaceC23363b);
        C23329t.m80216b("add onCacheAvailable" + this.f73219d);
    }

    /* JADX INFO: renamed from: a */
    public void m80437a(C23365d c23365d, Socket socket) {
        m80435c();
        try {
            this.f73216a.incrementAndGet();
            this.f73218c.m80407a(c23365d, socket);
        } finally {
            m80433a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m80438b(InterfaceC23363b interfaceC23363b) {
        this.f73219d.remove(interfaceC23363b);
    }
}
