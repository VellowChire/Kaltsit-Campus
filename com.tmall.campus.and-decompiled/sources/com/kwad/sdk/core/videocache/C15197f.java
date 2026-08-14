package com.kwad.sdk.core.videocache;

import android.content.Context;
import android.net.Uri;
import com.kwad.sdk.core.network.p1121a.C15072a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.core.videocache.p1129a.C15184f;
import com.kwad.sdk.core.videocache.p1129a.C15185g;
import com.kwad.sdk.core.videocache.p1129a.InterfaceC15179a;
import com.kwad.sdk.core.videocache.p1129a.InterfaceC15181c;
import com.kwad.sdk.core.videocache.p1130b.C15187a;
import com.kwad.sdk.core.videocache.p1130b.InterfaceC15188b;
import com.kwad.sdk.core.videocache.p1132d.C15195d;
import com.kwad.sdk.core.videocache.p1132d.InterfaceC15194c;
import com.kwad.sdk.export.proxy.AdHttpResponseListener;
import com.kwad.sdk.utils.C15571az;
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
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;
import p007cj.mobile.utils.videocache.file.FileCache;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15197f {
    private final Object aZY;
    private final ExecutorService aZZ;
    private final Map<String, C15198g> baa;
    private final ServerSocket bab;
    private final Thread bac;
    private final C15189c bad;
    private final int port;

    public /* synthetic */ C15197f(C15189c c15189c, byte b2) {
        this(c15189c);
    }

    private C15197f(C15189c c15189c) {
        this.aZY = new Object();
        this.aZZ = GlobalThreadPools.m69224Og();
        this.baa = new ConcurrentHashMap();
        this.bad = (C15189c) C15571az.checkNotNull(c15189c);
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName(HttpProxyCacheServer.PROXY_HOST));
            this.bab = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.port = localPort;
            C15200i.install(HttpProxyCacheServer.PROXY_HOST, localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new c(countDownLatch));
            this.bac = thread;
            thread.start();
            countDownLatch.await();
        } catch (IOException | InterruptedException e) {
            this.aZZ.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* JADX INFO: renamed from: fx */
    public final String m69384fx(String str) {
        if (str == null) {
            return "";
        }
        return m69380g(str, true);
    }

    /* JADX INFO: renamed from: g */
    private String m69380g(String str, boolean z) {
        if (m69372ae(str).exists()) {
            File fileM69372ae = m69372ae(str);
            m69381r(fileM69372ae);
            return Uri.fromFile(fileM69372ae).toString();
        }
        return m69377fB(str);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m69382a(String str, long j, C15072a.a aVar, AdHttpResponseListener adHttpResponseListener) {
        C14994c.m68247d("HttpProxyCacheServer", "preloadSync preloadUrl " + str);
        if (m69385fy(str)) {
            return true;
        }
        return C15072a.m68565a(m69377fB(str), null, aVar, j, false, adHttpResponseListener);
    }

    /* JADX INFO: renamed from: fy */
    public final boolean m69385fy(String str) {
        C15571az.m71061aC(str, "Url can't be null!");
        return m69372ae(str).exists();
    }

    /* JADX INFO: renamed from: fz */
    public final boolean m69386fz(String str) {
        C15571az.m71061aC(str, "Url can't be null!");
        return m69378fC(str).exists() || m69372ae(str).exists();
    }

    /* JADX INFO: renamed from: fA */
    public final boolean m69383fA(String str) {
        C15198g c15198g = this.baa.get(str);
        if (c15198g == null) {
            return false;
        }
        c15198g.shutdown();
        this.baa.remove(str);
        return true;
    }

    /* JADX INFO: renamed from: fB */
    private String m69377fB(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", HttpProxyCacheServer.PROXY_HOST, Integer.valueOf(this.port), C15203l.encode(str));
    }

    /* JADX INFO: renamed from: ae */
    private File m69372ae(String str) {
        C15189c c15189c = this.bad;
        return new File(c15189c.aZK, c15189c.aZL.generate(str));
    }

    /* JADX INFO: renamed from: fC */
    private File m69378fC(String str) {
        return new File(this.bad.aZK, this.bad.aZL.generate(str) + FileCache.TEMP_POSTFIX);
    }

    /* JADX INFO: renamed from: r */
    private void m69381r(File file) {
        try {
            this.bad.aZM.mo69331s(file);
        } catch (IOException unused) {
            C14994c.m68249e("HttpProxyCacheServer", "Error touching file " + file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: OW */
    public void m69367OW() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Socket socketAccept = this.bab.accept();
                C14994c.m68247d("HttpProxyCacheServer", "Accept new socket " + socketAccept);
                this.aZZ.submit(new b(socketAccept));
            } catch (IOException e) {
                onError(new ProxyCacheException("Error during waiting connection", e));
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.kwad.sdk.core.videocache.f] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX INFO: renamed from: a */
    public void m69371a(Socket socket) {
        ?? sb;
        ?? M69368OX = "Opened connections: ";
        try {
            try {
                C15191d c15191dM69352b = C15191d.m69352b(socket.getInputStream());
                C14994c.m68247d("HttpProxyCacheServer", "Request to cache proxy:" + c15191dM69352b);
                m69379fD(C15203l.decode(c15191dM69352b.uri)).m69397a(c15191dM69352b, socket);
                m69373b(socket);
                sb = new StringBuilder("Opened connections: ");
            } catch (ProxyCacheException e) {
                e = e;
                onError(new ProxyCacheException("Error processing request", e));
                m69373b(socket);
                sb = new StringBuilder("Opened connections: ");
            } catch (SocketException e2) {
                C14994c.m68247d("HttpProxyCacheServer", "Closing socket… Socket is closed by client.");
                e2.printStackTrace();
                m69373b(socket);
                sb = new StringBuilder("Opened connections: ");
            } catch (IOException e3) {
                e = e3;
                onError(new ProxyCacheException("Error processing request", e));
                m69373b(socket);
                sb = new StringBuilder("Opened connections: ");
            }
            M69368OX = m69368OX();
            sb.append(M69368OX);
            socket = sb.toString();
            C14994c.m68247d("HttpProxyCacheServer", (String) socket);
        } catch (Throwable th) {
            m69373b(socket);
            C14994c.m68247d("HttpProxyCacheServer", ((String) M69368OX) + m69368OX());
            throw th;
        }
    }

    /* JADX INFO: renamed from: fD */
    private C15198g m69379fD(String str) {
        C15198g c15198g;
        synchronized (this.aZY) {
            try {
                c15198g = this.baa.get(str);
                if (c15198g == null) {
                    c15198g = new C15198g(str, this.bad);
                    this.baa.put(str, c15198g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c15198g;
    }

    /* JADX INFO: renamed from: OX */
    private int m69368OX() {
        int iM69396OX;
        synchronized (this.aZY) {
            try {
                Iterator<C15198g> it = this.baa.values().iterator();
                iM69396OX = 0;
                while (it.hasNext()) {
                    iM69396OX += it.next().m69396OX();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iM69396OX;
    }

    /* JADX INFO: renamed from: b */
    private void m69373b(Socket socket) {
        m69374c(socket);
        m69375d(socket);
        m69376e(socket);
    }

    /* JADX INFO: renamed from: c */
    private void m69374c(Socket socket) {
        try {
            if (socket.isInputShutdown()) {
                return;
            }
            socket.shutdownInput();
        } catch (SocketException unused) {
            C14994c.m68247d("HttpProxyCacheServer", "Releasing input stream… Socket is closed by client.");
        } catch (IOException e) {
            onError(new ProxyCacheException("Error closing socket input stream", e));
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m69375d(Socket socket) {
        try {
            if (socket.isOutputShutdown()) {
                return;
            }
            socket.shutdownOutput();
        } catch (IOException unused) {
            C14994c.m68256w("HttpProxyCacheServer", "Failed to close socket on proxy side: {}. It seems client have already closed connection.");
        }
    }

    /* JADX INFO: renamed from: e */
    private void m69376e(Socket socket) {
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (IOException e) {
            onError(new ProxyCacheException("Error closing socket", e));
        }
    }

    private static void onError(Throwable th) {
        C14994c.printStackTraceOnly(th);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.videocache.f$c */
    public final class c implements Runnable {
        private final CountDownLatch bag;

        public c(CountDownLatch countDownLatch) {
            this.bag = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.bag.countDown();
                C15197f.this.m69367OW();
            } catch (Throwable th) {
                C14994c.printStackTrace(th);
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.videocache.f$b */
    public final class b implements Runnable {
        private final Socket bae;

        public b(Socket socket) {
            this.bae = socket;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C14994c.m68247d("HttpProxyCacheServer", "schedule SocketProcessorRunnable run");
            C15197f.this.m69371a(this.bae);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.videocache.f$a */
    public static final class a {
        private File aZK;
        private InterfaceC15194c aZN;
        private int aZP;
        private Context context;
        private int aZQ = 0;
        private InterfaceC15179a aZM = new C15185g(HttpProxyCacheServer.Builder.DEFAULT_MAX_SIZE);
        private InterfaceC15181c aZL = new C15184f();
        private InterfaceC15188b aZO = new C15187a();

        public a(Context context) {
            this.context = context;
            this.aZK = C15206o.m69424cl(context);
        }

        /* JADX INFO: renamed from: aO */
        public final a m69389aO(long j) {
            this.aZM = new C15185g(HttpProxyCacheServer.Builder.DEFAULT_MAX_SIZE);
            return this;
        }

        /* JADX INFO: renamed from: eN */
        public final a m69390eN(int i) {
            this.aZP = i;
            return this;
        }

        /* JADX INFO: renamed from: eO */
        public final a m69391eO(int i) {
            this.aZQ = i;
            return this;
        }

        /* JADX INFO: renamed from: OY */
        public final C15197f m69388OY() {
            this.aZN = C15195d.m69359k(this.context, this.aZQ);
            return new C15197f(m69387OZ(), (byte) 0);
        }

        /* JADX INFO: renamed from: OZ */
        private C15189c m69387OZ() {
            return new C15189c(this.aZK, this.aZL, this.aZM, this.aZN, this.aZO, this.aZP, this.aZQ);
        }
    }
}
