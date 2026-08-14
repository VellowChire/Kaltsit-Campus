package com.kwad.sdk.p1155ip.direct;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15599by;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.kwad.sdk.ip.direct.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15369b {
    private static Handler bgW = new Handler(Looper.getMainLooper());
    static int bhg = 80;
    static int port = 80;

    /* JADX INFO: renamed from: f */
    public static C15370c m70080f(String str, long j) {
        a aVar;
        long j2 = j / 5;
        C14994c.m68247d("IpDirect_Ping", "ping:" + str);
        C15370c c15370c = new C15370c(str);
        try {
            aVar = new a();
        } catch (Throwable th) {
            th.printStackTrace();
            aVar = null;
        }
        if (aVar == null) {
            return c15370c;
        }
        try {
            aVar.start();
            LinkedList<b> linkedList = new LinkedList();
            for (int i = 0; i < c15370c.m70089Rz(); i++) {
                b bVar = new b(str);
                bVar.bhq = j + j2;
                linkedList.add(bVar);
                try {
                    aVar.m70083a(bVar);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
            try {
                Thread.sleep(j + j2);
                try {
                    aVar.shutdown();
                    aVar.join();
                    boolean z = true;
                    float f = 0.0f;
                    for (b bVar2 : linkedList) {
                        bVar2.m70086Ry();
                        z &= bVar2.success;
                        c15370c.m70090cb(z);
                        f += bVar2.bhp;
                    }
                    C14994c.m68247d("IpDirect_Ping", "sum:" + f + "*size:" + linkedList.size());
                    c15370c.m70092r(f / ((float) linkedList.size()));
                    return c15370c;
                } catch (Throwable th3) {
                    th3.printStackTrace();
                    return c15370c;
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
                return c15370c;
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
            return c15370c;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.ip.direct.b$b */
    public static class b {
        InetSocketAddress bhm;
        SocketChannel bhn;
        Throwable bho;
        private float bhp;
        long bhq;
        long bhr;
        long bhs = 0;
        boolean bht = false;
        private boolean success;

        public b(String str) {
            try {
                this.bhm = new InetSocketAddress(InetAddress.getByName(str), C15369b.port);
            } catch (Throwable th) {
                this.bho = th;
            }
        }

        /* JADX INFO: renamed from: Ry */
        public final void m70086Ry() {
            String string;
            if (this.bhs != 0) {
                string = Long.toString(this.bhs - this.bhr) + "ms";
                this.bhp = this.bhs - this.bhr;
                this.success = true;
            } else {
                Throwable th = this.bho;
                if (th != null) {
                    string = th.toString();
                    this.success = false;
                } else {
                    this.success = false;
                    string = "Timed out";
                }
            }
            C14994c.m68247d("IpDirect_Ping", this.bhm + " : " + string);
            this.bht = true;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.ip.direct.b$a */
    public static class a extends Thread {
        LinkedList bhi = new LinkedList();
        volatile boolean bhj = false;
        Selector bhh = Selector.open();

        public a() {
            setName("Connector");
        }

        /* JADX INFO: renamed from: a */
        public final void m70083a(b bVar) {
            final SocketChannel socketChannelOpen;
            try {
                socketChannelOpen = SocketChannel.open();
            } catch (Throwable th) {
                th = th;
                socketChannelOpen = null;
            }
            try {
                socketChannelOpen.configureBlocking(false);
                boolean zConnect = socketChannelOpen.connect(bVar.bhm);
                bVar.bhn = socketChannelOpen;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                bVar.bhr = jElapsedRealtime;
                if (zConnect) {
                    bVar.bhs = jElapsedRealtime;
                    C15599by.m71279c(socketChannelOpen);
                } else {
                    synchronized (this.bhi) {
                        this.bhi.add(bVar);
                    }
                    Selector selector = this.bhh;
                    if (selector != null) {
                        try {
                            selector.wakeup();
                        } catch (Throwable unused) {
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    C15599by.m71279c(socketChannelOpen);
                    bVar.bho = th;
                    try {
                        C15369b.bgW.postDelayed(new Runnable() { // from class: com.kwad.sdk.ip.direct.b.a.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                C15599by.m71279c(socketChannelOpen);
                            }
                        }, bVar.bhq);
                    } catch (Throwable unused2) {
                    }
                } finally {
                    try {
                        C15369b.bgW.postDelayed(new Runnable() { // from class: com.kwad.sdk.ip.direct.b.a.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                C15599by.m71279c(socketChannelOpen);
                            }
                        }, bVar.bhq);
                    } catch (Throwable unused3) {
                    }
                }
            }
        }

        /* JADX INFO: renamed from: Rw */
        private void m70081Rw() {
            synchronized (this.bhi) {
                while (this.bhi.size() > 0) {
                    try {
                        b bVar = (b) this.bhi.removeFirst();
                        try {
                            bVar.bhn.register(this.bhh, 8, bVar);
                        } catch (Throwable th) {
                            bVar.bhn.close();
                            bVar.bho = th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: Rx */
        private void m70082Rx() {
            Iterator<SelectionKey> it = this.bhh.selectedKeys().iterator();
            while (it.hasNext()) {
                SelectionKey next = it.next();
                it.remove();
                b bVar = (b) next.attachment();
                SocketChannel socketChannel = (SocketChannel) next.channel();
                try {
                    if (socketChannel.finishConnect()) {
                        next.cancel();
                        bVar.bhs = SystemClock.elapsedRealtime();
                        socketChannel.close();
                    }
                } catch (Throwable th) {
                    C15599by.m71279c(socketChannel);
                    bVar.bho = th;
                }
            }
        }

        public final void shutdown() {
            this.bhj = true;
            Selector selector = this.bhh;
            if (selector != null) {
                try {
                    selector.wakeup();
                } catch (Throwable unused) {
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            while (true) {
                try {
                    if (this.bhh.select() > 0) {
                        m70082Rx();
                    }
                    m70081Rw();
                    if (this.bhj) {
                        Selector selector = this.bhh;
                        if (selector != null) {
                            try {
                                selector.close();
                                return;
                            } catch (IOException unused) {
                                return;
                            }
                        }
                        return;
                    }
                    continue;
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }
}
