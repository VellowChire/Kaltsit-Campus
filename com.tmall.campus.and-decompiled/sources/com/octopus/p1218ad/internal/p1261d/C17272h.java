package com.octopus.p1218ad.internal.p1261d;

import android.content.Context;
import android.net.Uri;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1261d.p1262a.C17260f;
import com.octopus.p1218ad.internal.p1261d.p1262a.C17261g;
import com.octopus.p1218ad.internal.p1261d.p1262a.InterfaceC17255a;
import com.octopus.p1218ad.internal.p1261d.p1262a.InterfaceC17257c;
import com.octopus.p1218ad.internal.p1261d.p1263b.C17266d;
import com.octopus.p1218ad.internal.p1261d.p1263b.InterfaceC17265c;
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

/* JADX INFO: renamed from: com.octopus.ad.internal.d.h */
/* JADX INFO: compiled from: HttpProxyCacheServer.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17272h {

    /* JADX INFO: renamed from: a */
    private final Object f63835a;

    /* JADX INFO: renamed from: b */
    private final ExecutorService f63836b;

    /* JADX INFO: renamed from: c */
    private final Map<String, C17273i> f63837c;

    /* JADX INFO: renamed from: d */
    private final ServerSocket f63838d;

    /* JADX INFO: renamed from: e */
    private final int f63839e;

    /* JADX INFO: renamed from: f */
    private final Thread f63840f;

    /* JADX INFO: renamed from: g */
    private final C17267c f63841g;

    /* JADX INFO: renamed from: h */
    private final C17277m f63842h;

    /* JADX INFO: renamed from: i */
    private String f63843i;

    private C17272h(C17267c c17267c) {
        this.f63835a = new Object();
        this.f63836b = Executors.newFixedThreadPool(8);
        this.f63837c = new ConcurrentHashMap();
        this.f63841g = (C17267c) C17278n.m75292a(c17267c);
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName(HttpProxyCacheServer.PROXY_HOST));
            this.f63838d = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.f63839e = localPort;
            C17275k.m75283a(HttpProxyCacheServer.PROXY_HOST, localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new c(countDownLatch));
            this.f63840f = thread;
            thread.start();
            countDownLatch.await();
            this.f63842h = new C17277m(HttpProxyCacheServer.PROXY_HOST, localPort);
            C17238f.m75100c(C17238f.f63748q, "Proxy cache server started. Is it alive? " + m75247a());
        } catch (Exception e) {
            this.f63836b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m75257a(String str) {
        return m75258a(str, true);
    }

    /* JADX INFO: renamed from: a */
    public String m75258a(String str, boolean z) {
        if (!z || !m75261b(str)) {
            return m75247a() ? m75251c(str) : str;
        }
        File fileM75253d = m75253d(str);
        m75244a(fileM75253d);
        return Uri.fromFile(fileM75253d).toString();
    }

    /* JADX INFO: renamed from: a */
    public void m75259a(InterfaceC17262b interfaceC17262b, String str) {
        C17278n.m75296a(interfaceC17262b, str);
        synchronized (this.f63835a) {
            try {
                m75255e(str).m75269a(interfaceC17262b);
            } catch (C17280p e) {
                C17238f.m75097a(C17238f.f63748q, "Error registering cache listener", e);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m75260b(InterfaceC17262b interfaceC17262b, String str) {
        C17278n.m75296a(interfaceC17262b, str);
        synchronized (this.f63835a) {
            try {
                m75255e(str).m75271b(interfaceC17262b);
            } catch (C17280p e) {
                C17238f.m75097a(C17238f.f63748q, "Error registering cache listener", e);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m75261b(String str) {
        C17278n.m75293a(str, "Url can't be null!");
        return m75253d(str).exists();
    }

    /* JADX INFO: renamed from: a */
    private boolean m75247a() {
        return this.f63842h.m75289a(3, 70);
    }

    /* JADX INFO: renamed from: c */
    private String m75251c(String str) {
        this.f63843i = str;
        return String.format(Locale.US, "http://%s:%d/%s", HttpProxyCacheServer.PROXY_HOST, Integer.valueOf(this.f63839e), C17281q.m75315b(str));
    }

    /* JADX INFO: renamed from: d */
    private File m75253d(String str) {
        C17267c c17267c = this.f63841g;
        return new File(c17267c.f63822a, c17267c.f63823b.mo75207a(str));
    }

    /* JADX INFO: renamed from: a */
    private void m75244a(File file) {
        try {
            this.f63841g.f63824c.mo75205a(file);
        } catch (Exception e) {
            C17238f.m75099b(C17238f.f63748q, "Error touching file " + file, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m75248b() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Socket socketAccept = this.f63838d.accept();
                C17238f.m75098b(C17238f.f63748q, "Accept new socket " + socketAccept);
                this.f63836b.submit(new b(socketAccept));
            } catch (Exception e) {
                m75245a(new C17280p("Error during waiting connection", e));
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m75246a(Socket socket) {
        String str;
        StringBuilder sb;
        try {
            try {
                C17269e c17269eM75232a = C17269e.m75232a(socket.getInputStream());
                C17238f.m75098b(C17238f.f63748q, "Request to cache proxy:" + c17269eM75232a);
                String strM75316c = C17281q.m75316c(c17269eM75232a.f63829a);
                if (this.f63842h.m75290a(strM75316c)) {
                    this.f63842h.m75288a(socket);
                } else if (strM75316c.equals(this.f63843i)) {
                    m75255e(strM75316c).m75270a(c17269eM75232a, socket);
                }
                m75249b(socket);
                str = C17238f.f63748q;
                sb = new StringBuilder();
            } catch (C17280p e) {
                e = e;
                m75245a(new C17280p("Error processing request", e));
                m75249b(socket);
                str = C17238f.f63748q;
                sb = new StringBuilder();
            } catch (SocketException unused) {
                C17238f.m75102e(C17238f.f63748q, "Closing socket… Socket is closed by client.");
                m75249b(socket);
                str = C17238f.f63748q;
                sb = new StringBuilder();
            } catch (IOException e2) {
                e = e2;
                m75245a(new C17280p("Error processing request", e));
                m75249b(socket);
                str = C17238f.f63748q;
                sb = new StringBuilder();
            }
            sb.append("Opened connections: ");
            sb.append(m75250c());
            C17238f.m75098b(str, sb.toString());
        } catch (Throwable th) {
            m75249b(socket);
            C17238f.m75098b(C17238f.f63748q, "Opened connections: " + m75250c());
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    private C17273i m75255e(String str) throws C17280p {
        C17273i c17273i;
        synchronized (this.f63835a) {
            try {
                c17273i = this.f63837c.get(str);
                if (c17273i == null) {
                    c17273i = new C17273i(str, this.f63841g);
                    this.f63837c.put(str, c17273i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c17273i;
    }

    /* JADX INFO: renamed from: c */
    private int m75250c() {
        int iM75268a;
        synchronized (this.f63835a) {
            try {
                Iterator<C17273i> it = this.f63837c.values().iterator();
                iM75268a = 0;
                while (it.hasNext()) {
                    iM75268a += it.next().m75268a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iM75268a;
    }

    /* JADX INFO: renamed from: b */
    private void m75249b(Socket socket) {
        m75252c(socket);
        m75254d(socket);
        m75256e(socket);
    }

    /* JADX INFO: renamed from: c */
    private void m75252c(Socket socket) {
        try {
            if (socket.isInputShutdown()) {
                return;
            }
            socket.shutdownInput();
        } catch (SocketException unused) {
            C17238f.m75102e(C17238f.f63748q, "Releasing input stream… Socket is closed by client.");
        } catch (Exception e) {
            m75245a(new C17280p("Error closing socket input stream", e));
        }
    }

    /* JADX INFO: renamed from: d */
    private void m75254d(Socket socket) {
        try {
            if (socket.isOutputShutdown()) {
                return;
            }
            socket.shutdownOutput();
        } catch (Exception e) {
            C17238f.m75097a(C17238f.f63748q, "Failed to close socket on proxy side: {}. It seems client have already closed connection.", e);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m75256e(Socket socket) {
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (Exception e) {
            m75245a(new C17280p("Error closing socket", e));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m75245a(Throwable th) {
        C17238f.m75099b(C17238f.f63748q, "HttpProxyCacheServer error", th);
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.d.h$c */
    /* JADX INFO: compiled from: HttpProxyCacheServer.java */
    public final class c implements Runnable {

        /* JADX INFO: renamed from: b */
        private final CountDownLatch f63852b;

        public c(CountDownLatch countDownLatch) {
            this.f63852b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f63852b.countDown();
            C17272h.this.m75248b();
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.d.h$b */
    /* JADX INFO: compiled from: HttpProxyCacheServer.java */
    public final class b implements Runnable {

        /* JADX INFO: renamed from: b */
        private final Socket f63850b;

        public b(Socket socket) {
            this.f63850b = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            C17272h.this.m75246a(this.f63850b);
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.d.h$a */
    /* JADX INFO: compiled from: HttpProxyCacheServer.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private File f63844a;

        /* JADX INFO: renamed from: d */
        private InterfaceC17265c f63847d;

        /* JADX INFO: renamed from: c */
        private InterfaceC17255a f63846c = new C17261g(HttpProxyCacheServer.Builder.DEFAULT_MAX_SIZE);

        /* JADX INFO: renamed from: b */
        private InterfaceC17257c f63845b = new C17260f();

        /* JADX INFO: renamed from: e */
        private InterfaceC17270f f63848e = new C17268d();

        public a(Context context) {
            this.f63847d = C17266d.m75228a(context);
            this.f63844a = C17284t.m75318a(context);
        }

        /* JADX INFO: renamed from: a */
        public a m75263a(long j) {
            this.f63846c = new C17261g(j);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C17272h m75264a() {
            return new C17272h(m75262b());
        }

        /* JADX INFO: renamed from: b */
        private C17267c m75262b() {
            return new C17267c(this.f63844a, this.f63845b, this.f63846c, this.f63847d, this.f63848e);
        }
    }
}
