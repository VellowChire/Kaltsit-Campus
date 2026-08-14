package com.octopus.p1218ad.internal.p1261d;

import com.octopus.p1218ad.internal.p1260c.C17238f;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p007cj.mobile.utils.videocache.Pinger;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.m */
/* JADX INFO: compiled from: Pinger.java */
/* JADX INFO: loaded from: classes6.dex */
class C17277m {

    /* JADX INFO: renamed from: a */
    private final ExecutorService f63870a = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b */
    private final String f63871b;

    /* JADX INFO: renamed from: c */
    private final int f63872c;

    public C17277m(String str, int i) {
        this.f63871b = (String) C17278n.m75292a(str);
        this.f63872c = i;
    }

    /* JADX INFO: renamed from: a */
    public boolean m75289a(int i, int i2) {
        C17278n.m75294a(i >= 1);
        C17278n.m75294a(i2 > 0);
        int i3 = 0;
        while (i3 < i) {
            try {
            } catch (InterruptedException e) {
                e = e;
                C17238f.m75099b(C17238f.f63746o, "Error pinging server due to unexpected error", e);
            } catch (ExecutionException e2) {
                e = e2;
                C17238f.m75099b(C17238f.f63746o, "Error pinging server due to unexpected error", e);
            } catch (TimeoutException unused) {
                C17238f.m75101d(C17238f.f63746o, "Error pinging server (attempt: " + i3 + ", timeout: " + i2 + "). ");
            }
            if (((Boolean) this.f63870a.submit(new a()).get(i2, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i3++;
            i2 *= 2;
        }
        String str = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s", Integer.valueOf(i3), Integer.valueOf(i2 / 2), m75284a());
        C17238f.m75102e(C17238f.f63746o, str + new C17280p(str));
        return false;
    }

    /* JADX INFO: renamed from: a */
    private List<Proxy> m75284a() {
        try {
            return ProxySelector.getDefault().select(new URI(m75287c()));
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m75290a(String str) {
        return Pinger.PING_REQUEST.equals(str);
    }

    /* JADX INFO: renamed from: a */
    public void m75288a(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write(Pinger.PING_RESPONSE.getBytes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m75286b() throws C17280p {
        C17274j c17274j = new C17274j(m75287c());
        try {
            try {
                byte[] bytes = Pinger.PING_RESPONSE.getBytes();
                c17274j.mo75279a(0L);
                byte[] bArr = new byte[bytes.length];
                c17274j.mo75277a(bArr);
                boolean zEquals = Arrays.equals(bytes, bArr);
                C17238f.m75100c(C17238f.f63746o, "Ping response: `" + new String(bArr) + "`, pinged? " + zEquals);
                return zEquals;
            } catch (C17280p e) {
                C17238f.m75099b(C17238f.f63746o, "Error reading ping response", e);
                c17274j.mo75280b();
                return false;
            }
        } finally {
            c17274j.mo75280b();
        }
    }

    /* JADX INFO: renamed from: c */
    private String m75287c() {
        return String.format(Locale.US, "http://%s:%d/%s", this.f63871b, Integer.valueOf(this.f63872c), Pinger.PING_REQUEST);
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.d.m$a */
    /* JADX INFO: compiled from: Pinger.java */
    public class a implements Callable<Boolean> {
        private a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            return Boolean.valueOf(C17277m.this.m75286b());
        }
    }
}
