package com.byazt.p389gj;

import android.text.TextUtils;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.C7899lg;
import com.byazt.p378fv.C7906z;
import com.byazt.p378fv.InterfaceC7889a;
import com.byazt.p378fv.InterfaceC7893g;
import com.byazt.p378fv.InterfaceC7902t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p621rb.AbstractRunnableC9703i;
import com.byazt.p621rb.C9700dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.HTTP;

/* JADX INFO: renamed from: com.byazt.gj.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 57, 16})
public class C7982vf implements InterfaceC7889a {

    /* JADX INFO: renamed from: a */
    public C7978dt f34489a;

    /* JADX INFO: renamed from: vf */
    public AbstractC7894h f34493vf;

    /* JADX INFO: renamed from: w */
    public volatile boolean f34494w;

    /* JADX INFO: renamed from: i */
    public AtomicBoolean f34491i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t */
    public final String f34492t = C9700dt.m46513vf(UUID.randomUUID().toString()).mo46521vf();

    /* JADX INFO: renamed from: dt */
    public C7906z f34490dt = new C7906z();

    public C7982vf(AbstractC7894h abstractC7894h, C7978dt c7978dt) {
        this.f34493vf = abstractC7894h;
        this.f34489a = c7978dt;
    }

    @Override // com.byazt.p378fv.InterfaceC7889a
    /* JADX INFO: renamed from: vf */
    public AbstractC7894h mo34893vf() {
        return this.f34493vf;
    }

    @Override // com.byazt.p378fv.InterfaceC7889a
    /* JADX INFO: renamed from: vf */
    public void mo34894vf(InterfaceC7902t interfaceC7902t) {
        try {
            synchronized (this) {
                if (this.f34494w) {
                    throw new IllegalStateException("Already Executed");
                }
                this.f34494w = true;
            }
            this.f34489a.m35666vf(new vf(interfaceC7902t, this));
        } catch (Throwable th) {
            if (interfaceC7902t != null) {
                interfaceC7902t.onFailure(this, new IOException(th.getMessage()));
            }
        }
    }

    @Override // com.byazt.p378fv.InterfaceC7889a
    /* JADX INFO: renamed from: a */
    public AbstractC7901qa mo34890a() throws IOException {
        synchronized (this) {
            if (this.f34494w) {
                throw new IllegalStateException("Already Executed");
            }
            this.f34494w = true;
        }
        try {
            this.f34489a.m35667vf(this);
            return m35674i();
        } finally {
            this.f34489a.m35665a(this);
        }
    }

    /* JADX INFO: renamed from: i */
    public AbstractC7901qa m35674i() {
        List<InterfaceC7893g> list;
        if (this.f34491i.get()) {
            return null;
        }
        try {
            C7898l c7898l = this.f34493vf.f33793vf;
            if (c7898l != null && (list = c7898l.f33820vf) != null && list.size() > 0) {
                ArrayList arrayList = new ArrayList(this.f34493vf.f33793vf.f33820vf);
                arrayList.add(new InterfaceC7893g() { // from class: com.byazt.gj.vf.1
                    @Override // com.byazt.p378fv.InterfaceC7893g
                    /* JADX INFO: renamed from: vf */
                    public AbstractC7901qa mo29013vf(InterfaceC7893g.vf vfVar) throws IOException {
                        return C7982vf.this.m35675vf(vfVar.mo34909vf());
                    }
                });
                return ((InterfaceC7893g) arrayList.get(0)).mo29013vf(new C7977a(arrayList, this.f34493vf));
            }
            return m35675vf(this.f34493vf);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC7901qa m35675vf(AbstractC7894h abstractC7894h) throws IOException {
        try {
            C7906z c7906z = this.f34490dt;
            if (c7906z != null) {
                c7906z.m35009a();
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(abstractC7894h.mo34911a().m34968vf().toString()).openConnection();
            if (abstractC7894h.mo34912dt() != null && abstractC7894h.mo34912dt().size() > 0) {
                for (Map.Entry<String, List<String>> entry : abstractC7894h.mo34912dt().entrySet()) {
                    Iterator<String> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), it.next());
                    }
                }
            }
            C7898l c7898l = abstractC7894h.f33793vf;
            if (c7898l != null) {
                TimeUnit timeUnit = c7898l.f33819t;
                if (timeUnit != null) {
                    httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(c7898l.f33813a));
                }
                C7898l c7898l2 = abstractC7894h.f33793vf;
                TimeUnit timeUnit2 = c7898l2.f33817i;
                if (timeUnit2 != null) {
                    httpURLConnection.setReadTimeout((int) timeUnit2.toMillis(c7898l2.f33814dt));
                }
            }
            if (abstractC7894h.mo34918w() == null) {
                httpURLConnection.setRequestMethod("GET");
            } else {
                if (!m35669mj() && abstractC7894h.mo34918w().f33837t != null) {
                    httpURLConnection.addRequestProperty("Content-Type", abstractC7894h.mo34918w().f33837t.toString());
                }
                httpURLConnection.setRequestMethod(abstractC7894h.mo34915t());
                if (m35673vf(abstractC7894h.mo34918w())) {
                    m35671vf(httpURLConnection);
                }
                if ("POST".equalsIgnoreCase(abstractC7894h.mo34915t())) {
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    if (m35670t(abstractC7894h.mo34918w())) {
                        outputStream.write(abstractC7894h.mo34918w().f33835dt.getBytes());
                    } else if (m35673vf(abstractC7894h.mo34918w())) {
                        m35672vf(abstractC7894h.mo34918w().f33836i, outputStream, abstractC7894h.mo34918w().m34948a(), abstractC7894h.mo34918w().m34949vf());
                    } else if (m35668a(abstractC7894h.mo34918w())) {
                        outputStream.write(abstractC7894h.mo34918w().f33836i);
                    }
                    outputStream.flush();
                    outputStream.close();
                }
            }
            httpURLConnection.connect();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C7906z c7906z2 = this.f34490dt;
            if (c7906z2 != null) {
                c7906z2.m35012t();
                this.f34490dt.m35014vf(jCurrentTimeMillis);
            }
            httpURLConnection.getResponseCode();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (this.f34491i.get()) {
                httpURLConnection.disconnect();
                return null;
            }
            C7983w c7983w = new C7983w(httpURLConnection, abstractC7894h);
            c7983w.f34500dt = jCurrentTimeMillis;
            c7983w.f34502t = jCurrentTimeMillis2;
            C7906z c7906z3 = this.f34490dt;
            if (c7906z3 != null) {
                c7906z3.m35010a(jCurrentTimeMillis2);
            }
            c7983w.f34501i = this.f34490dt;
            return c7983w;
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m35671vf(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return;
        }
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + this.f34492t);
    }

    /* JADX INFO: renamed from: vf */
    private void m35672vf(byte[] bArr, OutputStream outputStream, String str, String str2) throws IOException {
        if (bArr == null || outputStream == null) {
            return;
        }
        PrintWriter printWriter = new PrintWriter((Writer) new OutputStreamWriter(outputStream, "UTF-8"), true);
        printWriter.append((CharSequence) ("--" + this.f34492t)).append((CharSequence) HTTP.CRLF);
        printWriter.append((CharSequence) ("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + str2 + "\"")).append((CharSequence) HTTP.CRLF);
        printWriter.append((CharSequence) "Content-Type: multipart/form-data").append((CharSequence) HTTP.CRLF);
        StringBuilder sb = new StringBuilder("Content-Length: ");
        sb.append(bArr.length);
        printWriter.append((CharSequence) sb.toString()).append((CharSequence) HTTP.CRLF);
        printWriter.append((CharSequence) HTTP.CRLF);
        printWriter.flush();
        outputStream.write(bArr);
        printWriter.append((CharSequence) HTTP.CRLF);
        printWriter.append((CharSequence) ("--" + this.f34492t + "--")).append((CharSequence) HTTP.CRLF);
        printWriter.flush();
        printWriter.close();
    }

    /* JADX INFO: renamed from: vf */
    private boolean m35673vf(C7899lg c7899lg) {
        AbstractC7894h abstractC7894h;
        byte[] bArr;
        return c7899lg != null && (abstractC7894h = this.f34493vf) != null && "POST".equalsIgnoreCase(abstractC7894h.mo34915t()) && c7899lg.f33839w == C7899lg.vf.FILE_TYPE && (bArr = c7899lg.f33836i) != null && bArr.length > 0;
    }

    /* JADX INFO: renamed from: a */
    private boolean m35668a(C7899lg c7899lg) {
        AbstractC7894h abstractC7894h;
        byte[] bArr;
        return c7899lg != null && (abstractC7894h = this.f34493vf) != null && "POST".equalsIgnoreCase(abstractC7894h.mo34915t()) && c7899lg.f33839w == C7899lg.vf.BYTE_ARRAY_TYPE && (bArr = c7899lg.f33836i) != null && bArr.length > 0;
    }

    /* JADX INFO: renamed from: t */
    private boolean m35670t(C7899lg c7899lg) {
        AbstractC7894h abstractC7894h;
        return (c7899lg == null || (abstractC7894h = this.f34493vf) == null || !"POST".equalsIgnoreCase(abstractC7894h.mo34915t()) || c7899lg.f33839w != C7899lg.vf.STRING_TYPE || TextUtils.isEmpty(c7899lg.f33835dt)) ? false : true;
    }

    /* JADX INFO: renamed from: mj */
    private boolean m35669mj() {
        if (this.f34493vf.mo34912dt() == null) {
            return false;
        }
        return this.f34493vf.mo34912dt().containsKey("Content-Type");
    }

    @Override // com.byazt.p378fv.InterfaceC7889a
    /* JADX INFO: renamed from: t */
    public void mo34892t() {
        this.f34491i.set(true);
    }

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public InterfaceC7889a clone() {
        return new C7982vf(this.f34493vf, this.f34489a);
    }

    @Override // com.byazt.p378fv.InterfaceC7889a
    /* JADX INFO: renamed from: dt */
    public boolean mo34891dt() {
        return this.f34491i.get();
    }

    /* JADX INFO: renamed from: com.byazt.gj.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 57, 303})
    public final class vf extends AbstractRunnableC9703i {

        /* JADX INFO: renamed from: dt */
        public final C7982vf f34496dt;

        /* JADX INFO: renamed from: t */
        public final InterfaceC7902t f34497t;

        public vf(InterfaceC7902t interfaceC7902t, C7982vf c7982vf) {
            super("net-async-call", new Object[0]);
            this.f34497t = interfaceC7902t;
            this.f34496dt = c7982vf;
        }

        /* JADX INFO: renamed from: vf */
        public void m35678vf() {
            C7906z c7906z;
            C7982vf c7982vf = this.f34496dt;
            if (c7982vf == null || (c7906z = c7982vf.f34490dt) == null) {
                return;
            }
            c7906z.m35011dt();
        }

        @Override // com.byazt.p621rb.AbstractRunnableC9703i
        /* JADX INFO: renamed from: a */
        public void mo35677a() {
            C7906z c7906z;
            try {
                C7982vf c7982vf = this.f34496dt;
                if (c7982vf != null && (c7906z = c7982vf.f34490dt) != null) {
                    c7906z.m35013vf();
                }
                AbstractC7901qa abstractC7901qaM35674i = C7982vf.this.m35674i();
                if (abstractC7901qaM35674i == null) {
                    this.f34497t.onFailure(C7982vf.this, new IOException("response is null"));
                } else {
                    this.f34497t.onResponse(C7982vf.this, abstractC7901qaM35674i);
                }
            } catch (Throwable th) {
                try {
                    if (th instanceof IOException) {
                        this.f34497t.onFailure(C7982vf.this, th);
                    } else {
                        this.f34497t.onFailure(C7982vf.this, new IOException(th));
                    }
                    try {
                        this.f34496dt.f34489a.m35664a(this);
                    } catch (Throwable th2) {
                        C8826qa.m41139vf(th2);
                    }
                } finally {
                    try {
                        this.f34496dt.f34489a.m35664a(this);
                    } catch (Throwable th3) {
                        C8826qa.m41139vf(th3);
                    }
                }
            }
        }
    }
}
