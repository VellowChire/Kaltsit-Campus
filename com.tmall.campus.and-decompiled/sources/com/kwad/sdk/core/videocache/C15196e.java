package com.kwad.sdk.core.videocache;

import android.text.TextUtils;
import com.kwad.sdk.core.videocache.p1129a.C15180b;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.e */
/* JADX INFO: loaded from: classes5.dex */
final class C15196e extends C15202k {
    private final AbstractC15207p aZV;
    private final C15180b aZW;
    private InterfaceC15186b aZX;

    public C15196e(AbstractC15207p abstractC15207p, C15180b c15180b) {
        super(abstractC15207p, c15180b);
        this.aZW = c15180b;
        this.aZV = abstractC15207p;
    }

    /* JADX INFO: renamed from: a */
    public final void m69364a(InterfaceC15186b interfaceC15186b) {
        this.aZX = interfaceC15186b;
    }

    /* JADX INFO: renamed from: a */
    public final void m69365a(C15191d c15191d, Socket socket) throws IOException, ProxyCacheException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(m69362b(c15191d).getBytes("UTF-8"));
        long j = c15191d.aZT;
        if (m69361a(c15191d)) {
            m69360a(bufferedOutputStream, j);
        } else {
            m69363b(bufferedOutputStream, j);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m69361a(C15191d c15191d) {
        long length = this.aZV.length();
        return (((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) && c15191d.aZU && ((float) c15191d.aZT) > ((float) this.aZW.mo69328OV()) + (((float) length) * 0.2f)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private String m69362b(C15191d c15191d) {
        String str;
        String strMo69404Pf = this.aZV.mo69404Pf();
        boolean z = !TextUtils.isEmpty(strMo69404Pf);
        long jMo69328OV = this.aZW.isCompleted() ? this.aZW.mo69328OV() : this.aZV.length();
        boolean z2 = jMo69328OV >= 0;
        boolean z3 = c15191d.aZU;
        long j = z3 ? jMo69328OV - c15191d.aZT : jMo69328OV;
        boolean z4 = z2 && z3;
        StringBuilder sb = new StringBuilder();
        sb.append(c15191d.aZU ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str2 = "";
        sb.append(z2 ? format("Content-Length: %d\n", Long.valueOf(j)) : "");
        if (!z4) {
            str = "";
        } else {
            str = format("Content-Range: bytes %d-%d/%d\n", Long.valueOf(c15191d.aZT), Long.valueOf(jMo69328OV - 1), Long.valueOf(jMo69328OV));
        }
        sb.append(str);
        if (z) {
            str2 = format("Content-Type: %s\n", strMo69404Pf);
        }
        sb.append(str2);
        sb.append("\n");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m69360a(OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int iM69421a = m69421a(bArr, j, 1024);
            if (iM69421a == -1) {
                break;
            }
            try {
                outputStream.write(bArr, 0, iM69421a);
                j += (long) iM69421a;
            } catch (Exception unused) {
            }
        }
        outputStream.flush();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: all -> 0x0030, LOOP:0: B:11:0x0024->B:13:0x002b, LOOP_END, TryCatch #0 {all -> 0x0030, blocks: (B:10:0x001d, B:11:0x0024, B:13:0x002b, B:16:0x0032), top: B:21:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032 A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m69363b(OutputStream outputStream, long j) {
        AbstractC15207p c15201j;
        byte[] bArr;
        int i;
        AbstractC15207p abstractC15207p = this.aZV;
        try {
            if (abstractC15207p instanceof C15199h) {
                c15201j = new C15199h((C15199h) abstractC15207p);
            } else {
                if (abstractC15207p instanceof C15201j) {
                    c15201j = new C15201j((C15201j) abstractC15207p);
                }
                abstractC15207p.mo69405aP((int) j);
                bArr = new byte[1024];
                while (true) {
                    i = abstractC15207p.read(bArr);
                    if (i == -1) {
                        outputStream.write(bArr, 0, i);
                    } else {
                        outputStream.flush();
                        abstractC15207p.close();
                        return;
                    }
                }
            }
            abstractC15207p.mo69405aP((int) j);
            bArr = new byte[1024];
            while (true) {
                i = abstractC15207p.read(bArr);
                if (i == -1) {
                }
                outputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            abstractC15207p.close();
            throw th;
        }
        abstractC15207p = c15201j;
    }

    private static String format(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    @Override // com.kwad.sdk.core.videocache.C15202k
    /* JADX INFO: renamed from: eM */
    public final void mo69366eM(int i) {
        InterfaceC15186b interfaceC15186b = this.aZX;
        if (interfaceC15186b != null) {
            interfaceC15186b.mo69346a(this.aZW.file, i);
        }
    }
}
