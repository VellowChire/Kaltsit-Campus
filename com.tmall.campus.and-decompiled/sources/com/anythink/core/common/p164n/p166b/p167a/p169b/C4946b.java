package com.anythink.core.common.p164n.p166b.p167a.p169b;

import com.anythink.core.common.p164n.p166b.C5020l;
import com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b.b */
/* JADX INFO: loaded from: classes2.dex */
final class C4946b {

    /* JADX INFO: renamed from: a */
    private final List<C5020l> f15573a;

    /* JADX INFO: renamed from: b */
    private int f15574b = 0;

    /* JADX INFO: renamed from: c */
    private boolean f15575c;

    /* JADX INFO: renamed from: d */
    private boolean f15576d;

    public C4946b(List<C5020l> list) {
        this.f15573a = list;
    }

    /* JADX INFO: renamed from: a */
    public final C5020l m11964a(SSLSocket sSLSocket) throws UnknownServiceException {
        C5020l c5020l;
        int i = this.f15574b;
        int size = this.f15573a.size();
        while (true) {
            if (i >= size) {
                c5020l = null;
                break;
            }
            c5020l = this.f15573a.get(i);
            if (c5020l.m12705a(sSLSocket)) {
                this.f15574b = i + 1;
                break;
            }
            i++;
        }
        if (c5020l == null) {
            throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f15576d + ", modes=" + this.f15573a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
        }
        this.f15575c = m11963b(sSLSocket);
        AbstractC4937a.f15492a.mo11892a(c5020l, sSLSocket, this.f15576d);
        return c5020l;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11965a(IOException iOException) {
        this.f15576d = true;
        if (!this.f15575c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return iOException instanceof SSLException;
    }

    /* JADX INFO: renamed from: b */
    private boolean m11963b(SSLSocket sSLSocket) {
        for (int i = this.f15574b; i < this.f15573a.size(); i++) {
            if (this.f15573a.get(i).m12705a(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
