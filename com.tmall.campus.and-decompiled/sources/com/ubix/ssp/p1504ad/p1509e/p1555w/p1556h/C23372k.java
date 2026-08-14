package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h;

import android.text.TextUtils;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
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

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.k */
/* JADX INFO: loaded from: classes7.dex */
class C23372k {

    /* JADX INFO: renamed from: a */
    private final ExecutorService f73233a;

    /* JADX INFO: renamed from: b */
    private final String f73234b;

    /* JADX INFO: renamed from: c */
    private final int f73235c;

    /* JADX INFO: renamed from: d */
    private final String f73236d;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.k$b */
    public class b implements Callable<Boolean> {
        private b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            return Boolean.valueOf(C23372k.this.m80453c());
        }
    }

    public C23372k(String str) {
        this.f73233a = Executors.newSingleThreadExecutor();
        this.f73236d = str;
        this.f73234b = null;
        this.f73235c = 0;
    }

    public C23372k(String str, int i) {
        this.f73233a = Executors.newSingleThreadExecutor();
        this.f73234b = (String) C23373l.m80458a(str);
        this.f73235c = i;
        this.f73236d = null;
    }

    /* JADX INFO: renamed from: a */
    private List<Proxy> m80450a() {
        try {
            return ProxySelector.getDefault().select(new URI(m80452b()));
        } catch (URISyntaxException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: b */
    private String m80452b() {
        return !TextUtils.isEmpty(this.f73234b) ? String.format(Locale.US, "http://%s:%d/%s", this.f73234b, Integer.valueOf(this.f73235c), Pinger.PING_REQUEST) : this.f73236d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m80453c() {
        C23369h c23369h = new C23369h(m80452b());
        try {
            byte[] bytes = Pinger.PING_RESPONSE.getBytes();
            c23369h.mo80446a(0L);
            if (!TextUtils.isEmpty(this.f73234b) && this.f73235c != 0) {
                byte[] bArr = new byte[bytes.length];
                c23369h.mo80444a(bArr);
                boolean zEquals = Arrays.equals(bytes, bArr);
                C23329t.m80216b("Ping response: `" + new String(bArr) + "`, pinged? " + zEquals);
                return zEquals;
            }
            if (c23369h.mo80445a() == -2147483648L || c23369h.mo80445a() <= 0) {
                return false;
            }
            c23369h.close();
            return true;
        } catch (C23375n e) {
            C23329t.m80221d("Error reading ping response", e.getMessage());
            return false;
        } finally {
            c23369h.close();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80454a(Socket socket) throws IOException {
        OutputStream outputStream = socket.getOutputStream();
        outputStream.write("HTTP/1.1 200 OK\n\n".getBytes());
        outputStream.write(Pinger.PING_RESPONSE.getBytes());
    }

    /* JADX INFO: renamed from: a */
    public boolean m80455a(int i, int i2) {
        C23373l.m80460a(i >= 1);
        C23373l.m80460a(i2 > 0);
        int i3 = 0;
        while (i3 < i) {
            try {
            } catch (InterruptedException e) {
                e = e;
                C23329t.m80221d("Error pinging server due to unexpected error", e.getMessage());
            } catch (ExecutionException e2) {
                e = e2;
                C23329t.m80221d("Error pinging server due to unexpected error", e.getMessage());
            } catch (TimeoutException unused) {
                C23329t.m80220d("Error pinging server (attempt: " + i3 + ", timeout: " + i2 + "). ");
            }
            if (((Boolean) this.f73233a.submit(new b()).get(i2, TimeUnit.MILLISECONDS)).booleanValue()) {
                return true;
            }
            i3++;
            i2 *= 2;
        }
        String str = String.format(Locale.US, "Error pinging server (attempts: %d, max timeout: %d). ", Integer.valueOf(i3), Integer.valueOf(i2 / 2), m80450a());
        C23329t.m80217b(str, new C23375n(str).getMessage());
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m80456a(String str) {
        return Pinger.PING_REQUEST.equals(str);
    }
}
