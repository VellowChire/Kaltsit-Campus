package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h;

import android.text.TextUtils;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1557s.C23381b;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.e */
/* JADX INFO: loaded from: classes7.dex */
class C23366e extends C23374m {

    /* JADX INFO: renamed from: i */
    private final C23369h f73196i;

    /* JADX INFO: renamed from: j */
    private final C23381b f73197j;

    /* JADX INFO: renamed from: k */
    private InterfaceC23363b f73198k;

    public C23366e(C23369h c23369h, C23381b c23381b) {
        super(c23369h, c23381b);
        this.f73197j = c23381b;
        this.f73196i = c23369h;
    }

    /* JADX INFO: renamed from: a */
    private String m80400a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* JADX INFO: renamed from: a */
    private void m80401a(OutputStream outputStream, long j) throws C23375n, IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int iM80473a = m80473a(bArr, j, 8192);
            if (iM80473a == -1) {
                outputStream.flush();
                return;
            } else {
                outputStream.write(bArr, 0, iM80473a);
                j += (long) iM80473a;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m80402a(C23365d c23365d) {
        long jMo80445a = this.f73196i.mo80445a();
        return (((jMo80445a > 0L ? 1 : (jMo80445a == 0L ? 0 : -1)) > 0) && c23365d.f73195e && ((float) c23365d.f73194d) > ((float) this.f73197j.mo80394b()) + (((float) jMo80445a) * 0.2f)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private String m80403b(C23365d c23365d) {
        String strM80447c = this.f73196i.m80447c();
        boolean z = !TextUtils.isEmpty(strM80447c);
        long jMo80394b = this.f73197j.mo80395c() ? this.f73197j.mo80394b() : this.f73196i.mo80445a();
        boolean z2 = jMo80394b >= 0;
        boolean z3 = c23365d.f73195e;
        long j = z3 ? jMo80394b - c23365d.f73194d : jMo80394b;
        boolean z4 = z2 && z3;
        StringBuilder sb = new StringBuilder();
        sb.append(c23365d.f73195e ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        sb.append(z2 ? m80400a("Content-Length: %d\n", Long.valueOf(j)) : "");
        sb.append(z4 ? m80400a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(c23365d.f73194d), Long.valueOf(jMo80394b - 1), Long.valueOf(jMo80394b)) : "");
        sb.append(z ? m80400a("Content-Type: %s\n", strM80447c) : "");
        sb.append("\n");
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private void m80404b(OutputStream outputStream, long j) {
        C23369h c23369h = new C23369h(this.f73196i);
        try {
            c23369h.mo80446a((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int iMo80444a = c23369h.mo80444a(bArr);
                if (iMo80444a == -1) {
                    outputStream.flush();
                    c23369h.close();
                    return;
                }
                outputStream.write(bArr, 0, iMo80444a);
            }
        } catch (Throwable th) {
            c23369h.close();
            throw th;
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.C23374m
    /* JADX INFO: renamed from: a */
    public void mo80405a(int i) {
        InterfaceC23363b interfaceC23363b = this.f73198k;
        if (interfaceC23363b != null) {
            interfaceC23363b.mo79463a(this.f73197j.f73251b, this.f73196i.m80448d(), i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80406a(InterfaceC23363b interfaceC23363b) {
        this.f73198k = interfaceC23363b;
    }

    /* JADX INFO: renamed from: a */
    public void m80407a(C23365d c23365d, Socket socket) throws IOException, C23375n {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(m80403b(c23365d).getBytes("UTF-8"));
        long j = c23365d.f73194d;
        if (m80402a(c23365d)) {
            m80401a(bufferedOutputStream, j);
        } else {
            m80404b(bufferedOutputStream, j);
        }
    }
}
