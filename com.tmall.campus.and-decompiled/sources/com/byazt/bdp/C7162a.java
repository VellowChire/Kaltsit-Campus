package com.byazt.bdp;

import com.byazt.p430ib.C8266z;
import com.byazt.p612qq.AbstractC9650vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: com.byazt.bdp.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1030, 63})
public final class C7162a {

    /* JADX INFO: renamed from: a */
    public int f29863a = 0;

    /* JADX INFO: renamed from: dt */
    public boolean f29864dt;

    /* JADX INFO: renamed from: t */
    public boolean f29865t;

    /* JADX INFO: renamed from: vf */
    public final List<C8266z> f29866vf;

    public C7162a(List<C8266z> list) {
        this.f29866vf = list;
    }

    /* JADX INFO: renamed from: vf */
    public C8266z m29300vf(SSLSocket sSLSocket) throws IOException {
        C8266z c8266z;
        int i = this.f29863a;
        int size = this.f29866vf.size();
        while (true) {
            if (i >= size) {
                c8266z = null;
                break;
            }
            c8266z = this.f29866vf.get(i);
            if (c8266z.m37700vf(sSLSocket)) {
                this.f29863a = i + 1;
                break;
            }
            i++;
        }
        if (c8266z == null) {
            throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f29864dt + ", modes=" + this.f29866vf + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
        }
        this.f29865t = m29299a(sSLSocket);
        AbstractC9650vf.f43308vf.mo37562vf(c8266z, sSLSocket, this.f29864dt);
        return c8266z;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m29301vf(IOException iOException) {
        this.f29864dt = true;
        if (!this.f29865t || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z = iOException instanceof SSLHandshakeException;
        if ((z && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return z || (iOException instanceof SSLProtocolException);
    }

    /* JADX INFO: renamed from: a */
    private boolean m29299a(SSLSocket sSLSocket) {
        for (int i = this.f29863a; i < this.f29866vf.size(); i++) {
            if (this.f29866vf.get(i).m37700vf(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
