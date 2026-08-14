package com.anythink.core.common.p164n.p166b.p167a.p171d;

import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.C5030v;
import com.anythink.core.common.p164n.p166b.C5034z;
import com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4949e;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4960e;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4964i;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4966k;
import com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5044j;
import com.anythink.core.common.p164n.p179c.C5058x;
import com.anythink.core.common.p164n.p179c.InterfaceC5038d;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import com.anythink.core.common.p164n.p179c.InterfaceC5056v;
import com.anythink.core.common.p164n.p179c.InterfaceC5057w;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import mtopsdk.network.impl.ResponseProtocolType;
import org.json.HTTP;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.d.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4968a implements InterfaceC4958c {

    /* JADX INFO: renamed from: b */
    private static final int f15709b = 0;

    /* JADX INFO: renamed from: c */
    private static final int f15710c = 1;

    /* JADX INFO: renamed from: d */
    private static final int f15711d = 2;

    /* JADX INFO: renamed from: e */
    private static final int f15712e = 3;

    /* JADX INFO: renamed from: f */
    private static final int f15713f = 4;

    /* JADX INFO: renamed from: g */
    private static final int f15714g = 5;

    /* JADX INFO: renamed from: h */
    private static final int f15715h = 6;

    /* JADX INFO: renamed from: i */
    private static final int f15716i = 262144;

    /* JADX INFO: renamed from: j */
    private final C5034z f15717j;

    /* JADX INFO: renamed from: k */
    private final C4949e f15718k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC5039e f15719l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC5038d f15720m;

    /* JADX INFO: renamed from: n */
    private int f15721n = 0;

    /* JADX INFO: renamed from: o */
    private long f15722o = 262144;

    /* JADX INFO: renamed from: p */
    private C5029u f15723p;

    public C4968a(C5034z c5034z, C4949e c4949e, InterfaceC5039e interfaceC5039e, InterfaceC5038d interfaceC5038d) {
        this.f15717j = c5034z;
        this.f15718k = c4949e;
        this.f15719l = interfaceC5039e;
        this.f15720m = interfaceC5038d;
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: a */
    public final C4949e mo12106a() {
        return this.f15718k;
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: a */
    public final InterfaceC5056v mo12108a(C5002ad c5002ad, long j) {
        if (c5002ad.m12523d() != null) {
            c5002ad.m12523d();
        }
        if ("chunked".equalsIgnoreCase(c5002ad.m12519a("Transfer-Encoding"))) {
            if (this.f15721n != 1) {
                throw new IllegalStateException("state: " + this.f15721n);
            }
            this.f15721n = 2;
            return new b();
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f15721n != 1) {
            throw new IllegalStateException("state: " + this.f15721n);
        }
        this.f15721n = 2;
        return new e(this, (byte) 0);
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: e */
    public final void mo12114e() {
        C4949e c4949e = this.f15718k;
        if (c4949e != null) {
            c4949e.m12019f();
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: a */
    public final void mo12109a(C5002ad c5002ad) {
        Proxy.Type type = this.f15718k.mo12007a().m12607b().type();
        StringBuilder sb = new StringBuilder();
        sb.append(c5002ad.m12520b());
        sb.append(' ');
        if (!c5002ad.m12526g() && type == Proxy.Type.HTTP) {
            sb.append(c5002ad.m12518a());
        } else {
            sb.append(C4964i.m12162a(c5002ad.m12518a()));
        }
        sb.append(" HTTP/1.1");
        m12191a(c5002ad.m12522c(), sb.toString());
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: a */
    public final long mo12105a(C5004af c5004af) {
        if (!C4960e.m12138d(c5004af)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(c5004af.m12565a("Transfer-Encoding"))) {
            return -1L;
        }
        return C4960e.m12120a(c5004af);
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: b */
    public final InterfaceC5057w mo12110b(C5004af c5004af) {
        if (!C4960e.m12138d(c5004af)) {
            return m12175a(0L);
        }
        if ("chunked".equalsIgnoreCase(c5004af.m12565a("Transfer-Encoding"))) {
            C5030v c5030vM12518a = c5004af.m12564a().m12518a();
            if (this.f15721n != 4) {
                throw new IllegalStateException("state: " + this.f15721n);
            }
            this.f15721n = 5;
            return new c(c5030vM12518a);
        }
        long jM12120a = C4960e.m12120a(c5004af);
        if (jM12120a != -1) {
            return m12175a(jM12120a);
        }
        if (this.f15721n != 4) {
            throw new IllegalStateException("state: " + this.f15721n);
        }
        this.f15721n = 5;
        this.f15718k.m12018e();
        return new f(this, (byte) 0);
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: d */
    public final C5029u mo12113d() {
        if (this.f15721n != 6) {
            throw new IllegalStateException("too early; can't read the trailers yet");
        }
        C5029u c5029u = this.f15723p;
        return c5029u != null ? c5029u : C4955c.f15667c;
    }

    /* JADX INFO: renamed from: f */
    private boolean m12184f() {
        return this.f15721n == 6;
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: b */
    public final void mo12111b() {
        this.f15720m.flush();
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: c */
    public final void mo12112c() {
        this.f15720m.flush();
    }

    /* JADX INFO: renamed from: a */
    public final void m12191a(C5029u c5029u, String str) {
        if (this.f15721n != 0) {
            throw new IllegalStateException("state: " + this.f15721n);
        }
        this.f15720m.mo13085b(str).mo13085b(HTTP.CRLF);
        int iM12818a = c5029u.m12818a();
        for (int i = 0; i < iM12818a; i++) {
            this.f15720m.mo13085b(c5029u.m12819a(i)).mo13085b(ResponseProtocolType.COMMENT).mo13085b(c5029u.m12822b(i)).mo13085b(HTTP.CRLF);
        }
        this.f15720m.mo13085b(HTTP.CRLF);
        this.f15721n = 1;
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c
    /* JADX INFO: renamed from: a */
    public final C5004af.a mo12107a(boolean z) throws IOException {
        String strM12883l;
        int i = this.f15721n;
        if (i != 1 && i != 3) {
            throw new IllegalStateException("state: " + this.f15721n);
        }
        try {
            C4966k c4966kM12170a = C4966k.m12170a(m12186g());
            C5004af.a aVarM12589a = new C5004af.a().m12584a(c4966kM12170a.f15706d).m12582a(c4966kM12170a.f15707e).m12590a(c4966kM12170a.f15708f).m12589a(m12187h());
            if (z && c4966kM12170a.f15707e == 100) {
                return null;
            }
            if (c4966kM12170a.f15707e == 100) {
                this.f15721n = 3;
                return aVarM12589a;
            }
            this.f15721n = 4;
            return aVarM12589a;
        } catch (EOFException e2) {
            C4949e c4949e = this.f15718k;
            if (c4949e == null) {
                strM12883l = "unknown";
            } else {
                strM12883l = c4949e.mo12007a().m12606a().m11874a().m12883l();
            }
            throw new IOException("unexpected end of stream on ".concat(String.valueOf(strM12883l)), e2);
        }
    }

    /* JADX INFO: renamed from: g */
    private String m12186g() {
        String strMo13108f = this.f15719l.mo13108f(this.f15722o);
        this.f15722o -= (long) strMo13108f.length();
        return strMo13108f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public C5029u m12187h() {
        C5029u.a aVar = new C5029u.a();
        while (true) {
            String strM12186g = m12186g();
            if (strM12186g.length() != 0) {
                AbstractC4937a.f15492a.mo11893a(aVar, strM12186g);
            } else {
                return aVar.m12832a();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private InterfaceC5056v m12188i() {
        if (this.f15721n != 1) {
            throw new IllegalStateException("state: " + this.f15721n);
        }
        this.f15721n = 2;
        return new b();
    }

    /* JADX INFO: renamed from: j */
    private InterfaceC5056v m12189j() {
        if (this.f15721n != 1) {
            throw new IllegalStateException("state: " + this.f15721n);
        }
        this.f15721n = 2;
        return new e(this, (byte) 0);
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC5057w m12175a(long j) {
        if (this.f15721n != 4) {
            throw new IllegalStateException("state: " + this.f15721n);
        }
        this.f15721n = 5;
        return new d(j);
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC5057w m12176a(C5030v c5030v) {
        if (this.f15721n != 4) {
            throw new IllegalStateException("state: " + this.f15721n);
        }
        this.f15721n = 5;
        return new c(c5030v);
    }

    /* JADX INFO: renamed from: k */
    private InterfaceC5057w m12190k() {
        if (this.f15721n != 4) {
            throw new IllegalStateException("state: " + this.f15721n);
        }
        this.f15721n = 5;
        this.f15718k.m12018e();
        return new f(this, (byte) 0);
    }

    /* JADX INFO: renamed from: b */
    private static void m12179b(C5044j c5044j) {
        C5058x c5058xM13208a = c5044j.m13208a();
        c5044j.m13207a(C5058x.f16660c);
        c5058xM13208a.mo13215f();
        c5058xM13208a.mo13213d_();
    }

    /* JADX INFO: renamed from: c */
    public final void m12192c(C5004af c5004af) {
        long jM12120a = C4960e.m12120a(c5004af);
        if (jM12120a == -1) {
            return;
        }
        InterfaceC5057w interfaceC5057wM12175a = m12175a(jM12120a);
        C4955c.m12089a(interfaceC5057wM12175a, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        interfaceC5057wM12175a.close();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.d.a$e */
    public final class e implements InterfaceC5056v {

        /* JADX INFO: renamed from: b */
        private final C5044j f15738b;

        /* JADX INFO: renamed from: c */
        private boolean f15739c;

        private e() {
            this.f15738b = new C5044j(C4968a.this.f15720m.mo12194a());
        }

        public /* synthetic */ e(C4968a c4968a, byte b) {
            this();
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
        /* JADX INFO: renamed from: a */
        public final C5058x mo12194a() {
            return this.f15738b;
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
        /* JADX INFO: renamed from: a */
        public final void mo11955a(C5037c c5037c, long j) {
            if (this.f15739c) {
                throw new IllegalStateException("closed");
            }
            C4955c.m12083a(c5037c.m13080b(), j);
            C4968a.this.f15720m.mo11955a(c5037c, j);
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
        public final void flush() {
            if (this.f15739c) {
                return;
            }
            C4968a.this.f15720m.flush();
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f15739c) {
                return;
            }
            this.f15739c = true;
            C4968a.m12177a(this.f15738b);
            C4968a.this.f15721n = 3;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.d.a$b */
    public final class b implements InterfaceC5056v {

        /* JADX INFO: renamed from: b */
        private final C5044j f15728b;

        /* JADX INFO: renamed from: c */
        private boolean f15729c;

        public b() {
            this.f15728b = new C5044j(C4968a.this.f15720m.mo12194a());
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
        /* JADX INFO: renamed from: a */
        public final C5058x mo12194a() {
            return this.f15728b;
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
        /* JADX INFO: renamed from: a */
        public final void mo11955a(C5037c c5037c, long j) {
            if (this.f15729c) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            C4968a.this.f15720m.mo13131n(j);
            C4968a.this.f15720m.mo13085b(HTTP.CRLF);
            C4968a.this.f15720m.mo11955a(c5037c, j);
            C4968a.this.f15720m.mo13085b(HTTP.CRLF);
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
        public final synchronized void flush() {
            if (this.f15729c) {
                return;
            }
            C4968a.this.f15720m.flush();
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.f15729c) {
                return;
            }
            this.f15729c = true;
            C4968a.this.f15720m.mo13085b("0\r\n\r\n");
            C4968a.m12177a(this.f15728b);
            C4968a.this.f15721n = 3;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.d.a$a */
    public abstract class a implements InterfaceC5057w {

        /* JADX INFO: renamed from: a */
        protected final C5044j f15724a;

        /* JADX INFO: renamed from: b */
        protected boolean f15725b;

        private a() {
            this.f15724a = new C5044j(C4968a.this.f15719l.mo11902a());
        }

        public /* synthetic */ a(C4968a c4968a, byte b) {
            this();
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a */
        public final C5058x mo11902a() {
            return this.f15724a;
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a_ */
        public long mo11903a_(C5037c c5037c, long j) throws IOException {
            try {
                return C4968a.this.f15719l.mo11903a_(c5037c, j);
            } catch (IOException e) {
                C4968a.this.f15718k.m12018e();
                m12193b();
                throw e;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m12193b() {
            if (C4968a.this.f15721n == 6) {
                return;
            }
            if (C4968a.this.f15721n != 5) {
                throw new IllegalStateException("state: " + C4968a.this.f15721n);
            }
            C4968a.m12177a(this.f15724a);
            C4968a.this.f15721n = 6;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.d.a$d */
    public class d extends a {

        /* JADX INFO: renamed from: e */
        private long f15736e;

        public d(long j) {
            super(C4968a.this, (byte) 0);
            this.f15736e = j;
            if (j == 0) {
                m12193b();
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p171d.C4968a.a, com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a_ */
        public final long mo11903a_(C5037c c5037c, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.f15725b) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.f15736e;
            if (j2 == 0) {
                return -1L;
            }
            long jMo11903a_ = super.mo11903a_(c5037c, Math.min(j2, j));
            if (jMo11903a_ == -1) {
                C4968a.this.f15718k.m12018e();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m12193b();
                throw protocolException;
            }
            long j3 = this.f15736e - jMo11903a_;
            this.f15736e = j3;
            if (j3 == 0) {
                m12193b();
            }
            return jMo11903a_;
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f15725b) {
                return;
            }
            if (this.f15736e != 0 && !C4955c.m12090a(this, TimeUnit.MILLISECONDS)) {
                C4968a.this.f15718k.m12018e();
                m12193b();
            }
            this.f15725b = true;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.d.a$c */
    public class c extends a {

        /* JADX INFO: renamed from: e */
        private static final long f15730e = -1;

        /* JADX INFO: renamed from: f */
        private final C5030v f15732f;

        /* JADX INFO: renamed from: g */
        private long f15733g;

        /* JADX INFO: renamed from: h */
        private boolean f15734h;

        public c(C5030v c5030v) {
            super(C4968a.this, (byte) 0);
            this.f15733g = -1L;
            this.f15734h = true;
            this.f15732f = c5030v;
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p171d.C4968a.a, com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a_ */
        public final long mo11903a_(C5037c c5037c, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.f15725b) {
                throw new IllegalStateException("closed");
            }
            if (!this.f15734h) {
                return -1L;
            }
            long j2 = this.f15733g;
            if (j2 == 0 || j2 == -1) {
                if (j2 != -1) {
                    C4968a.this.f15719l.mo13143w();
                }
                try {
                    this.f15733g = C4968a.this.f15719l.mo13139s();
                    String strTrim = C4968a.this.f15719l.mo13143w().trim();
                    if (this.f15733g >= 0 && (strTrim.isEmpty() || strTrim.startsWith(";"))) {
                        if (this.f15733g == 0) {
                            this.f15734h = false;
                            C4968a c4968a = C4968a.this;
                            c4968a.f15723p = c4968a.m12187h();
                            C4960e.m12126a(C4968a.this.f15717j.m12964e(), this.f15732f, C4968a.this.f15723p);
                            m12193b();
                        }
                        if (!this.f15734h) {
                            return -1L;
                        }
                    } else {
                        throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f15733g + strTrim + "\"");
                    }
                } catch (NumberFormatException e) {
                    throw new ProtocolException(e.getMessage());
                }
            }
            long jMo11903a_ = super.mo11903a_(c5037c, Math.min(j, this.f15733g));
            if (jMo11903a_ == -1) {
                C4968a.this.f15718k.m12018e();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m12193b();
                throw protocolException;
            }
            this.f15733g -= jMo11903a_;
            return jMo11903a_;
        }

        /* JADX INFO: renamed from: c */
        private void m12195c() throws ProtocolException {
            if (this.f15733g != -1) {
                C4968a.this.f15719l.mo13143w();
            }
            try {
                this.f15733g = C4968a.this.f15719l.mo13139s();
                String strTrim = C4968a.this.f15719l.mo13143w().trim();
                if (this.f15733g < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f15733g + strTrim + "\"");
                }
                if (this.f15733g == 0) {
                    this.f15734h = false;
                    C4968a c4968a = C4968a.this;
                    c4968a.f15723p = c4968a.m12187h();
                    C4960e.m12126a(C4968a.this.f15717j.m12964e(), this.f15732f, C4968a.this.f15723p);
                    m12193b();
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f15725b) {
                return;
            }
            if (this.f15734h && !C4955c.m12090a(this, TimeUnit.MILLISECONDS)) {
                C4968a.this.f15718k.m12018e();
                m12193b();
            }
            this.f15725b = true;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.d.a$f */
    public class f extends a {

        /* JADX INFO: renamed from: e */
        private boolean f15741e;

        private f() {
            super(C4968a.this, (byte) 0);
        }

        public /* synthetic */ f(C4968a c4968a, byte b) {
            this();
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p171d.C4968a.a, com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a_ */
        public final long mo11903a_(C5037c c5037c, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.f15725b) {
                throw new IllegalStateException("closed");
            }
            if (this.f15741e) {
                return -1L;
            }
            long jMo11903a_ = super.mo11903a_(c5037c, j);
            if (jMo11903a_ != -1) {
                return jMo11903a_;
            }
            this.f15741e = true;
            m12193b();
            return -1L;
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f15725b) {
                return;
            }
            if (!this.f15741e) {
                m12193b();
            }
            this.f15725b = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m12177a(C5044j c5044j) {
        C5058x c5058xM13208a = c5044j.m13208a();
        c5044j.m13207a(C5058x.f16660c);
        c5058xM13208a.mo13215f();
        c5058xM13208a.mo13213d_();
    }
}
