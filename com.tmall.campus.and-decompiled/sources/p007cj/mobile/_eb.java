package p007cj.mobile;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile._fs.CallableC1537_c;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: loaded from: classes.dex */
public final class _eb {

    /* JADX INFO: renamed from: _a */
    public final Object f818_a = new Object();

    /* JADX INFO: renamed from: _b */
    public final ExecutorService f819_b = Executors.newFixedThreadPool(8);

    /* JADX INFO: renamed from: _c */
    public final ConcurrentHashMap f820_c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: _d */
    public final ServerSocket f821_d;

    /* JADX INFO: renamed from: _e */
    public final int f822_e;

    /* JADX INFO: renamed from: _f */
    public final _bm f823_f;

    /* JADX INFO: renamed from: cj.mobile._eb$_a */
    public final class RunnableC1512_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final Socket f824_a;

        public RunnableC1512_a(Socket socket) {
            this.f824_a = socket;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _eb _ebVar = _eb.this;
            Socket socket = this.f824_a;
            _ebVar.getClass();
            try {
                try {
                    _dx _dxVarM589_a = _dx.m589_a(socket.getInputStream());
                    _dxVarM589_a.toString();
                    _ebVar.m603_a(_i1.m771_a(_dxVarM589_a.f777_a)).m605_a(_dxVarM589_a, socket);
                } catch (Throwable th) {
                    try {
                        if (!socket.isInputShutdown()) {
                            socket.shutdownInput();
                        }
                    } catch (SocketException unused) {
                    } catch (IOException e) {
                        new _i0("Error closing socket input stream", e);
                    }
                    try {
                        if (!socket.isOutputShutdown()) {
                            socket.shutdownOutput();
                        }
                    } catch (IOException unused2) {
                    }
                    try {
                        if (!socket.isClosed()) {
                            socket.close();
                        }
                    } catch (IOException e2) {
                        new _i0("Error closing socket", e2);
                    }
                    synchronized (_ebVar.f818_a) {
                        try {
                            Iterator it = _ebVar.f820_c.values().iterator();
                            while (it.hasNext()) {
                                ((_ec) it.next()).f828_a.get();
                            }
                            throw th;
                        } finally {
                        }
                    }
                }
            } catch (_i0 e3) {
                e = e3;
                new _i0("Error processing request", e);
            } catch (SocketException unused3) {
            } catch (IOException e4) {
                e = e4;
                new _i0("Error processing request", e);
            }
            try {
                if (!socket.isInputShutdown()) {
                    socket.shutdownInput();
                }
            } catch (SocketException unused4) {
            } catch (IOException e5) {
                new _i0("Error closing socket input stream", e5);
            }
            try {
                if (!socket.isOutputShutdown()) {
                    socket.shutdownOutput();
                }
            } catch (IOException unused5) {
            }
            try {
                if (!socket.isClosed()) {
                    socket.close();
                }
            } catch (IOException e6) {
                new _i0("Error closing socket", e6);
            }
            synchronized (_ebVar.f818_a) {
                try {
                    Iterator it2 = _ebVar.f820_c.values().iterator();
                    while (it2.hasNext()) {
                        ((_ec) it2.next()).f828_a.get();
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._eb$_b */
    public final class RunnableC1513_b implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final CountDownLatch f826_a;

        public RunnableC1513_b(CountDownLatch countDownLatch) {
            this.f826_a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f826_a.countDown();
            _eb _ebVar = _eb.this;
            _ebVar.getClass();
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Socket socketAccept = _ebVar.f821_d.accept();
                    Objects.toString(socketAccept);
                    _ebVar.f819_b.submit(_ebVar.new RunnableC1512_a(socketAccept));
                } catch (IOException e) {
                    new _i0("Error during waiting connection", e);
                    return;
                }
            }
        }
    }

    public _eb(_bm _bmVar) {
        this.f823_f = (_bm) _hx.m760_a(_bmVar);
        try {
            ServerSocket serverSocketM602_a = m602_a();
            this.f821_d = serverSocketM602_a;
            int localPort = serverSocketM602_a.getLocalPort();
            this.f822_e = localPort;
            _es.m631_a(localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new RunnableC1513_b(countDownLatch)).start();
            countDownLatch.await();
        } catch (IOException | InterruptedException e) {
            this.f819_b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static ServerSocket m602_a() {
        try {
            try {
                return new ServerSocket(0, 8, InetAddress.getByName(HttpProxyCacheServer.PROXY_HOST));
            } catch (IOException unused) {
                return new ServerSocket(0);
            }
        } catch (IOException unused2) {
            return new ServerSocket(0, 8, InetAddress.getLoopbackAddress());
        }
    }

    /* JADX INFO: renamed from: _a */
    public final _ec m603_a(String str) {
        _ec _ecVar;
        synchronized (this.f818_a) {
            try {
                _ecVar = (_ec) this.f820_c.get(str);
                if (_ecVar == null) {
                    _ecVar = new _ec(str, this.f823_f);
                    this.f820_c.put(str, _ecVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return _ecVar;
    }

    /* JADX INFO: renamed from: _a */
    public final String m604_a(String str, boolean z) {
        String string;
        if (z) {
            _bm _bmVar = this.f823_f;
            File file = _bmVar.f390_a;
            _bmVar.f391_b.getClass();
            if (new File(file, _fw.m692_a(str)).exists()) {
                _bm _bmVar2 = this.f823_f;
                File file2 = _bmVar2.f390_a;
                _bmVar2.f391_b.getClass();
                File file3 = new File(file2, _fw.m692_a(str));
                try {
                    _fs _fsVar = (_fs) this.f823_f.f392_c;
                    _fsVar.getClass();
                    _fs.f1038_a.submit(_fsVar.new CallableC1537_c(file3));
                } catch (IOException unused) {
                    Objects.toString(file3);
                }
                return Uri.fromFile(file3).toString();
            }
        }
        Locale locale = Locale.US;
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(C1973_a.f2667_f)) {
            StringBuilder sb2 = new StringBuilder();
            for (char c : "\u0012\u000e\u000e\n@UU".toCharArray()) {
                sb2.append((char) (c ^ 'z'));
            }
            string = sb2.toString();
            C1973_a.f2667_f = string;
        } else {
            string = C1973_a.f2667_f;
        }
        sb.append(string);
        sb.append("%s:%d/%s");
        String string2 = sb.toString();
        Object[] objArr = new Object[3];
        objArr[0] = HttpProxyCacheServer.PROXY_HOST;
        objArr[1] = Integer.valueOf(this.f822_e);
        try {
            objArr[2] = URLEncoder.encode(str, SymbolExpUtil.CHARSET_UTF8);
            return String.format(locale, string2, objArr);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Error encoding url", e);
        }
    }
}
