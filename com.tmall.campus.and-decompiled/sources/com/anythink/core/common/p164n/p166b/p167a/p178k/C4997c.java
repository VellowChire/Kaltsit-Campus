package com.anythink.core.common.p164n.p166b.p167a.p178k;

import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5040f;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.k.c */
/* JADX INFO: loaded from: classes2.dex */
final class C4997c {

    /* JADX INFO: renamed from: a */
    final boolean f16081a;

    /* JADX INFO: renamed from: b */
    final InterfaceC5039e f16082b;

    /* JADX INFO: renamed from: c */
    final a f16083c;

    /* JADX INFO: renamed from: d */
    boolean f16084d;

    /* JADX INFO: renamed from: e */
    int f16085e;

    /* JADX INFO: renamed from: f */
    long f16086f;

    /* JADX INFO: renamed from: g */
    boolean f16087g;

    /* JADX INFO: renamed from: h */
    boolean f16088h;

    /* JADX INFO: renamed from: i */
    private final C5037c f16089i = new C5037c();

    /* JADX INFO: renamed from: j */
    private final C5037c f16090j = new C5037c();

    /* JADX INFO: renamed from: k */
    private final byte[] f16091k;

    /* JADX INFO: renamed from: l */
    private final C5037c.a f16092l;

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.k.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo12461a(int i, String str);

        /* JADX INFO: renamed from: b */
        void mo12468b(C5040f c5040f);

        /* JADX INFO: renamed from: e */
        void mo12472e();

        /* JADX INFO: renamed from: f */
        void mo12473f();

        /* JADX INFO: renamed from: g */
        void mo12474g();
    }

    public C4997c(boolean z, InterfaceC5039e interfaceC5039e, a aVar) {
        if (interfaceC5039e == null) {
            throw new NullPointerException("source == null");
        }
        this.f16081a = z;
        this.f16082b = interfaceC5039e;
        this.f16083c = aVar;
        this.f16091k = z ? null : new byte[4];
        this.f16092l = z ? null : new C5037c.a();
    }

    /* JADX INFO: renamed from: a */
    public final void m12487a() throws IOException {
        m12482b();
        if (this.f16088h) {
            m12483c();
            return;
        }
        int i = this.f16085e;
        if (i != 1 && i != 2) {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i));
        }
        m12486f();
        if (i == 1) {
            this.f16090j.mo13141u();
        } else {
            this.f16090j.mo13140t();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m12482b() throws IOException {
        String str;
        if (this.f16084d) {
            throw new IOException("closed");
        }
        long jMo13214e_ = this.f16082b.mo11902a().mo13214e_();
        this.f16082b.mo11902a().mo13213d_();
        try {
            byte bMo13121k = this.f16082b.mo13121k();
            this.f16082b.mo11902a().mo13210a(jMo13214e_, TimeUnit.NANOSECONDS);
            this.f16085e = bMo13121k & 15;
            boolean z = (bMo13121k & 128) != 0;
            this.f16087g = z;
            boolean z2 = (bMo13121k & 8) != 0;
            this.f16088h = z2;
            if (z2 && !z) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z3 = (bMo13121k & InterfaceC5106c.f17081b) != 0;
            boolean z4 = (bMo13121k & 32) != 0;
            boolean z5 = (bMo13121k & 16) != 0;
            if (z3 || z4 || z5) {
                throw new ProtocolException("Reserved flags are unsupported.");
            }
            byte bMo13121k2 = this.f16082b.mo13121k();
            boolean z6 = (bMo13121k2 & 128) != 0;
            if (z6 == this.f16081a) {
                if (this.f16081a) {
                    str = "Server-sent frames must not be masked.";
                } else {
                    str = "Client-sent frames must be masked.";
                }
                throw new ProtocolException(str);
            }
            long j = bMo13121k2 & ByteCompanionObject.MAX_VALUE;
            this.f16086f = j;
            if (j == 126) {
                this.f16086f = ((long) this.f16082b.mo13126l()) & 65535;
            } else if (j == 127) {
                long jMo13130n = this.f16082b.mo13130n();
                this.f16086f = jMo13130n;
                if (jMo13130n < 0) {
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f16086f) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.f16088h && this.f16086f > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z6) {
                this.f16082b.mo13090b(this.f16091k);
            }
        } catch (Throwable th) {
            this.f16082b.mo11902a().mo13210a(jMo13214e_, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m12483c() throws ProtocolException {
        short sMo13126l;
        String strMo13141u;
        long j = this.f16086f;
        if (j > 0) {
            this.f16082b.mo13089b(this.f16089i, j);
            if (!this.f16081a) {
                this.f16089i.m13066a(this.f16092l);
                this.f16092l.m13150a(0L);
                C4996b.m12480a(this.f16092l, this.f16091k);
                this.f16092l.close();
            }
        }
        switch (this.f16085e) {
            case 8:
                long jM13080b = this.f16089i.m13080b();
                if (jM13080b == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (jM13080b == 0) {
                    sMo13126l = 1005;
                    strMo13141u = "";
                } else {
                    sMo13126l = this.f16089i.mo13126l();
                    strMo13141u = this.f16089i.mo13141u();
                    String strM12478a = C4996b.m12478a(sMo13126l);
                    if (strM12478a != null) {
                        throw new ProtocolException(strM12478a);
                    }
                }
                this.f16083c.mo12461a(sMo13126l, strMo13141u);
                this.f16084d = true;
                return;
            case 9:
                this.f16083c.mo12468b(this.f16089i.mo13140t());
                return;
            case 10:
                a aVar = this.f16083c;
                this.f16089i.mo13140t();
                aVar.mo12474g();
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.f16085e));
        }
    }

    /* JADX INFO: renamed from: d */
    private void m12484d() throws IOException {
        int i = this.f16085e;
        if (i != 1 && i != 2) {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i));
        }
        m12486f();
        if (i == 1) {
            this.f16090j.mo13141u();
        } else {
            this.f16090j.mo13140t();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m12485e() throws IOException {
        while (!this.f16084d) {
            m12482b();
            if (!this.f16088h) {
                return;
            } else {
                m12483c();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m12486f() throws IOException {
        while (!this.f16084d) {
            long j = this.f16086f;
            if (j > 0) {
                this.f16082b.mo13089b(this.f16090j, j);
                if (!this.f16081a) {
                    this.f16090j.m13066a(this.f16092l);
                    this.f16092l.m13150a(this.f16090j.m13080b() - this.f16086f);
                    C4996b.m12480a(this.f16092l, this.f16091k);
                    this.f16092l.close();
                }
            }
            if (this.f16087g) {
                return;
            }
            m12485e();
            if (this.f16085e != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.f16085e));
            }
        }
        throw new IOException("closed");
    }
}
