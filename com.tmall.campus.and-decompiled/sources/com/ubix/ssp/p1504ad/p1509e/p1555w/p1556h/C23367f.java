package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h;

import android.content.Context;
import android.net.TrafficStats;
import android.net.Uri;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s.C23385f;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s.C23386g;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s.InterfaceC23380a;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s.InterfaceC23382c;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1558t.C23388a;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1558t.InterfaceC23389b;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1559u.C23393d;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1559u.InterfaceC23392c;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.f */
/* JADX INFO: loaded from: classes7.dex */
public class C23367f {

    /* JADX INFO: renamed from: a */
    private final Object f73199a;

    /* JADX INFO: renamed from: b */
    private final ExecutorService f73200b;

    /* JADX INFO: renamed from: c */
    private final Map<String, C23368g> f73201c;

    /* JADX INFO: renamed from: d */
    private final ServerSocket f73202d;

    /* JADX INFO: renamed from: e */
    private final int f73203e;

    /* JADX INFO: renamed from: f */
    private final Thread f73204f;

    /* JADX INFO: renamed from: g */
    private final C23364c f73205g;

    /* JADX INFO: renamed from: h */
    private final C23372k f73206h;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.f$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private File f73207a;

        /* JADX INFO: renamed from: d */
        private InterfaceC23392c f73210d;

        /* JADX INFO: renamed from: c */
        private InterfaceC23380a f73209c = new C23386g(HttpProxyCacheServer.Builder.DEFAULT_MAX_SIZE);

        /* JADX INFO: renamed from: b */
        private InterfaceC23382c f73208b = new C23385f();

        /* JADX INFO: renamed from: e */
        private InterfaceC23389b f73211e = new C23388a();

        public b(Context context) {
            this.f73210d = C23393d.m80508a(context);
            this.f73207a = C23379r.m80484a(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public C23364c m80429b() {
            return new C23364c(this.f73207a, this.f73208b, this.f73209c, this.f73210d, this.f73211e);
        }

        /* JADX INFO: renamed from: a */
        public b m80430a(InterfaceC23382c interfaceC23382c) {
            this.f73208b = (InterfaceC23382c) C23373l.m80458a(interfaceC23382c);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public b m80431a(File file) {
            this.f73207a = (File) C23373l.m80458a(file);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C23367f m80432a() {
            return new C23367f(m80429b());
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.f$c */
    public final class c implements Runnable {

        /* JADX INFO: renamed from: a */
        private final Socket f73212a;

        public c(Socket socket) {
            this.f73212a = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            C23367f.this.m80420d(this.f73212a);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.f$d */
    public final class d implements Runnable {

        /* JADX INFO: renamed from: a */
        private final CountDownLatch f73214a;

        public d(CountDownLatch countDownLatch) {
            this.f73214a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f73214a.countDown();
            C23367f.this.m80418c();
        }
    }

    public C23367f(Context context) {
        this(new b(context).m80429b());
    }

    private C23367f(C23364c c23364c) {
        this.f73199a = new Object();
        this.f73200b = Executors.newFixedThreadPool(8);
        this.f73201c = new ConcurrentHashMap();
        this.f73205g = (C23364c) C23373l.m80458a(c23364c);
        try {
            if (TrafficStats.getThreadStatsTag() == -1) {
                TrafficStats.setThreadStatsTag(1);
            }
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName(HttpProxyCacheServer.PROXY_HOST));
            this.f73202d = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.f73203e = localPort;
            C23370i.m80449a(HttpProxyCacheServer.PROXY_HOST, localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new d(countDownLatch));
            this.f73204f = thread;
            thread.start();
            countDownLatch.await();
            this.f73206h = new C23372k(HttpProxyCacheServer.PROXY_HOST, localPort);
        } catch (IOException e) {
            e = e;
            this.f73200b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        } catch (InterruptedException e2) {
            e = e2;
            this.f73200b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private String m80408a(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", HttpProxyCacheServer.PROXY_HOST, Integer.valueOf(this.f73203e), C23376o.m80482c(str));
    }

    /* JADX INFO: renamed from: a */
    private void m80411a(File file) {
        try {
            this.f73205g.f73188c.mo80486a(file);
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m80412a(Throwable th) {
    }

    /* JADX INFO: renamed from: a */
    private void m80413a(Socket socket) {
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (IOException e) {
            m80412a(new C23375n("Error closing socket", e));
        }
    }

    /* JADX INFO: renamed from: b */
    private File m80414b(String str) {
        C23364c c23364c = this.f73205g;
        return new File(c23364c.f73186a, c23364c.f73187b.mo80383a(str));
    }

    /* JADX INFO: renamed from: b */
    private void m80415b(Socket socket) {
        try {
            if (socket.isInputShutdown()) {
                return;
            }
            socket.shutdownInput();
        } catch (SocketException unused) {
        } catch (IOException e) {
            m80412a(new C23375n("Error closing socket input stream", e));
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m80416b() {
        return this.f73206h.m80455a(3, 70);
    }

    /* JADX INFO: renamed from: c */
    private C23368g m80417c(String str) {
        C23368g c23368g;
        synchronized (this.f73199a) {
            try {
                c23368g = this.f73201c.get(str);
                if (c23368g == null) {
                    c23368g = new C23368g(str, this.f73205g);
                    this.f73201c.put(str, c23368g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c23368g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m80418c() {
        try {
            if (TrafficStats.getThreadStatsTag() == -1) {
                TrafficStats.setThreadStatsTag(1);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("waitForRequest ");
            sb.append(!Thread.currentThread().isInterrupted());
            C23329t.m80216b(sb.toString());
            while (!Thread.currentThread().isInterrupted()) {
                this.f73200b.submit(new c(this.f73202d.accept()));
            }
        } catch (IOException e) {
            m80412a(new C23375n("Error during waiting connection", e));
        }
    }

    /* JADX INFO: renamed from: c */
    private void m80419c(Socket socket) {
        try {
            if (socket.isOutputShutdown()) {
                return;
            }
            socket.shutdownOutput();
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m80420d(Socket socket) {
        try {
            try {
                C23365d c23365dM80398a = C23365d.m80398a(socket.getInputStream());
                String strM80481b = C23376o.m80481b(c23365dM80398a.f73193c);
                if (this.f73206h.m80456a(strM80481b)) {
                    this.f73206h.m80454a(socket);
                } else {
                    m80417c(strM80481b).m80437a(c23365dM80398a, socket);
                }
            } catch (C23375n e) {
                e = e;
                m80412a(new C23375n("Error processing request", e));
            } catch (SocketException e2) {
                e2.printStackTrace();
            } catch (IOException e3) {
                e = e3;
                m80412a(new C23375n("Error processing request", e));
            }
            m80421e(socket);
        } catch (Throwable th) {
            m80421e(socket);
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m80421e(Socket socket) {
        m80415b(socket);
        m80419c(socket);
        m80413a(socket);
    }

    /* JADX INFO: renamed from: a */
    public String m80422a(String str, boolean z) {
        if (!z || !m80427e(str)) {
            return m80416b() ? m80408a(str) : str;
        }
        File fileM80414b = m80414b(str);
        m80411a(fileM80414b);
        return Uri.fromFile(fileM80414b).toString();
    }

    /* JADX INFO: renamed from: a */
    public ExecutorService m80423a() {
        return this.f73200b;
    }

    /* JADX INFO: renamed from: a */
    public void m80424a(InterfaceC23363b interfaceC23363b) {
        C23373l.m80458a(interfaceC23363b);
        synchronized (this.f73199a) {
            try {
                Iterator<C23368g> it = this.f73201c.values().iterator();
                while (it.hasNext()) {
                    it.next().m80438b(interfaceC23363b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80425a(InterfaceC23363b interfaceC23363b, String str) {
        C23373l.m80462a(interfaceC23363b, str);
        synchronized (this.f73199a) {
            try {
                m80417c(str).m80436a(interfaceC23363b);
            } catch (C23375n unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public String m80426d(String str) {
        return m80422a(str, true);
    }

    /* JADX INFO: renamed from: e */
    public boolean m80427e(String str) {
        C23373l.m80459a(str, "Url can't be null!");
        return m80414b(str).exists();
    }
}
