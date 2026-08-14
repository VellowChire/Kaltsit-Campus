package com.octopus.p1218ad.internal.p1261d;

import android.text.TextUtils;
import com.octopus.p1218ad.internal.p1261d.p1262a.C17256b;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.g */
/* JADX INFO: compiled from: HttpProxyCache.java */
/* JADX INFO: loaded from: classes6.dex */
class C17271g extends C17279o {

    /* JADX INFO: renamed from: a */
    private final C17274j f63832a;

    /* JADX INFO: renamed from: b */
    private final C17256b f63833b;

    /* JADX INFO: renamed from: c */
    private InterfaceC17262b f63834c;

    public C17271g(C17274j c17274j, C17256b c17256b) {
        super(c17274j, c17256b);
        this.f63833b = c17256b;
        this.f63832a = c17274j;
    }

    /* JADX INFO: renamed from: a */
    public void m75240a(InterfaceC17262b interfaceC17262b) {
        this.f63834c = interfaceC17262b;
    }

    /* JADX INFO: renamed from: a */
    public void m75241a(C17269e c17269e, Socket socket) throws IOException, C17280p {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(m75237b(c17269e).getBytes("UTF-8"));
        long j = c17269e.f63830b;
        if (m75236a(c17269e)) {
            m75235a(bufferedOutputStream, j);
        } else {
            m75238b(bufferedOutputStream, j);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m75236a(C17269e c17269e) throws C17280p {
        long jMo75278a = this.f63832a.mo75278a();
        return (((jMo75278a > 0L ? 1 : (jMo75278a == 0L ? 0 : -1)) > 0) && c17269e.f63831c && ((float) c17269e.f63830b) > ((float) this.f63833b.mo75200a()) + (((float) jMo75278a) * 0.2f)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private String m75237b(C17269e c17269e) throws IOException, C17280p {
        String strM75234a;
        String strM75281c = this.f63832a.m75281c();
        boolean z = !TextUtils.isEmpty(strM75281c);
        long jMo75200a = this.f63833b.mo75204d() ? this.f63833b.mo75200a() : this.f63832a.mo75278a();
        boolean z2 = jMo75200a >= 0;
        boolean z3 = c17269e.f63831c;
        long j = z3 ? jMo75200a - c17269e.f63830b : jMo75200a;
        boolean z4 = z2 && z3;
        StringBuilder sb = new StringBuilder();
        sb.append(c17269e.f63831c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String strM75234a2 = "";
        sb.append(z2 ? m75234a("Content-Length: %d\n", Long.valueOf(j)) : "");
        if (!z4) {
            strM75234a = "";
        } else {
            strM75234a = m75234a("Content-Range: bytes %d-%d/%d\n", Long.valueOf(c17269e.f63830b), Long.valueOf(jMo75200a - 1), Long.valueOf(jMo75200a));
        }
        sb.append(strM75234a);
        if (z) {
            strM75234a2 = m75234a("Content-Type: %s\n", strM75281c);
        }
        sb.append(strM75234a2);
        sb.append("\n");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m75235a(OutputStream outputStream, long j) throws IOException, C17280p {
        byte[] bArr = new byte[8192];
        while (true) {
            int iM75307a = m75307a(bArr, j, 8192);
            if (iM75307a != -1) {
                outputStream.write(bArr, 0, iM75307a);
                j += (long) iM75307a;
            } else {
                outputStream.flush();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m75238b(OutputStream outputStream, long j) throws IOException, C17280p {
        C17274j c17274j = new C17274j(this.f63832a);
        try {
            c17274j.mo75279a((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int iMo75277a = c17274j.mo75277a(bArr);
                if (iMo75277a != -1) {
                    outputStream.write(bArr, 0, iMo75277a);
                } else {
                    outputStream.flush();
                    c17274j.mo75280b();
                    return;
                }
            }
        } catch (Throwable th) {
            c17274j.mo75280b();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m75234a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    @Override // com.octopus.p1218ad.internal.p1261d.C17279o
    /* JADX INFO: renamed from: a */
    public void mo75239a(int i) {
        InterfaceC17262b interfaceC17262b = this.f63834c;
        if (interfaceC17262b != null) {
            interfaceC17262b.mo75222a(this.f63833b.f63814a, this.f63832a.m75282d(), i);
        }
    }
}
