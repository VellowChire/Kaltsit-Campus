package com.smartdigimkt.p1404s3;

import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.anythink.core.common.res.image.C5098c;
import com.smartdigimkt.p1297b3.C17534a0;
import com.smartdigimkt.p1297b3.RunnableC17559z;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1398r3.AbstractC18803d;
import com.smartdigimkt.p1398r3.C18802c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import com.smartdigimkt.p1443z.C19284t;
import com.smartdigimkt.p1443z.C19286v;
import com.smartdigimkt.p1443z.C19287w;
import com.smartdigimkt.p1443z.C19288x;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.s3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18865b extends AbstractC18803d {

    /* JADX INFO: renamed from: d */
    public final C18866c f68875d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f68876e;

    /* JADX INFO: renamed from: f */
    public C19287w f68877f;

    /* JADX INFO: renamed from: g */
    public int f68878g;

    /* JADX INFO: renamed from: h */
    public int f68879h;

    /* JADX INFO: renamed from: i */
    public long f68880i;

    /* JADX INFO: renamed from: j */
    public String f68881j;

    /* JADX INFO: renamed from: k */
    public boolean f68882k;

    /* JADX INFO: renamed from: l */
    public long f68883l;

    /* JADX INFO: renamed from: m */
    public MediaMetadataRetriever f68884m;

    /* JADX INFO: renamed from: n */
    public final Object f68885n;

    /* JADX INFO: renamed from: o */
    public int f68886o;

    public C18865b(String str) {
        super(str);
        this.f68885n = new Object();
        this.f68886o = -1;
        this.f68876e = new ArrayList();
        this.f68875d = new C18866c();
        this.f68879h = 0;
        this.f68880i = 0L;
        this.f68882k = false;
        this.f68883l = 0L;
        this.f68878g = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m77603a(C18866c c18866c) {
        synchronized (this.f68885n) {
            try {
                int i = c18866c.f68887a;
                int i2 = c18866c.f68888b;
                long j = c18866c.f68890d;
                int i3 = c18866c.f68889c;
                C18866c c18866c2 = this.f68875d;
                if (c18866c2.f68887a < i) {
                    c18866c2.f68887a = i;
                }
                if (j > this.f68883l) {
                    this.f68883l = j;
                }
                c18866c2.f68889c = i3;
                if (c18866c2.f68888b != 1) {
                    c18866c2.f68888b = i2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m77607c() {
        int i = this.f68879h;
        if (i != 100) {
            return this.f68878g == 0 && i < 100;
        }
        m77602a(i, this.f68880i);
        int i2 = this.f68879h;
        long j = this.f68880i;
        if (i2 == 100) {
            C17534a0 c17534a0M76505a = C17534a0.m76505a();
            String str = this.f68812b;
            String str2 = this.f68881j;
            long j2 = this.f68813c;
            c17534a0M76505a.f65100c.put(str, Integer.valueOf(i2));
            C19202e.m78157a().m78163a(new RunnableC17559z(c17534a0M76505a, str, str2, j2, j, i2), 0L, 13);
            C19287w c19287w = this.f68877f;
            if (c19287w != null) {
                AbstractC19070p.m77974a(30, c19287w.f71098a, new C17639l());
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m77608d() {
        String strM77470b = C18479n.m77464a().m77470b(4);
        if (TextUtils.isEmpty(strM77470b)) {
            m77605a("", "without saveDirectory");
            return;
        }
        File file = new File(strM77470b);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f68881j = C18479n.m77464a().m77471b(4, AbstractC19245i.m78314b(this.f68812b));
        File file2 = new File(this.f68881j);
        if (file2.exists()) {
            this.f68880i = file2.length();
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m77609e() {
        this.f68876e.clear();
    }

    /* JADX INFO: renamed from: f */
    public final void m77610f() {
        long j;
        if (this.f68883l > 0 && this.f68884m == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            this.f68884m = mediaMetadataRetriever;
            int i = this.f68875d.f68887a;
            try {
                mediaMetadataRetriever.setDataSource(this.f68881j);
                j = Long.parseLong(this.f68884m.extractMetadata(9));
                if (j > 0) {
                    try {
                        int i2 = (int) (((this.f68883l + 500) * 100) / j);
                        i = 100;
                        if (i2 <= 100) {
                            i = i2;
                        }
                        C18866c c18866c = this.f68875d;
                        if (c18866c.f68887a < i) {
                            c18866c.f68887a = i;
                        }
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable unused2) {
                j = -1;
            }
            try {
                this.f68884m.release();
            } catch (Throwable unused3) {
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            long j2 = this.f68883l;
            C18864a c18864a = new C18864a(j2, j, jCurrentTimeMillis2, i);
            synchronized (this) {
                Iterator it = this.f68876e.iterator();
                while (it.hasNext()) {
                    C19288x c19288x = ((C19286v) it.next()).f71097c;
                    c19288x.f71104e = c18864a;
                    long j3 = c19288x.f71103d;
                    if (j3 > 0 && j3 == c18864a.f68871a) {
                        c19288x.f71101b.f66852T = c18864a.f68874d;
                    }
                }
            }
            int i3 = this.f68875d.f68887a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77604a(C19286v c19286v) {
        if (!this.f68876e.contains(c19286v)) {
            this.f68876e.add(c19286v);
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77605a(String str, String str2) {
        try {
            this.f68878g = 0;
            for (C19286v c19286v : this.f68876e) {
                AbstractC19029h.m77927a(c19286v.f71095a, c19286v.f71096b, false, str2, 0.0d, 0.0d, 0L, 0L, 0L, 0);
            }
            m77609e();
            C19287w c19287w = this.f68877f;
            if (c19287w != null) {
                C19284t.m78391a().m78394a(c19287w.f71099b.f71100a, new C17633f(str, str2));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76543a() {
        this.f68878g = 0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77606a(int i) {
        synchronized (this.f68885n) {
            try {
                if (this.f68882k) {
                    return true;
                }
                if (this.f68813c < 512000) {
                    return true;
                }
                C18866c c18866c = this.f68875d;
                if (c18866c == null) {
                    return true;
                }
                if (c18866c.f68889c == 1) {
                    return true;
                }
                int i2 = c18866c.f68888b;
                if (i2 == 2 && i >= c18866c.f68887a) {
                    return false;
                }
                if (i2 == 1) {
                    return true;
                }
                ArrayList arrayList = this.f68876e;
                return arrayList == null || arrayList.size() != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77602a(int i, long j) {
        long j2 = j;
        synchronized (this) {
            try {
                if (this.f68886o != i) {
                    this.f68886o = i;
                }
                C17534a0.m76505a().f65100c.put(this.f68812b, Integer.valueOf(i));
                Iterator it = this.f68876e.iterator();
                if (this.f68813c > 512000 || i == 100) {
                    boolean z = false;
                    while (it.hasNext()) {
                        C19286v c19286v = (C19286v) it.next();
                        long j3 = this.f68813c;
                        C19288x c19288x = c19286v.f71097c;
                        if (i >= c19288x.f71101b.f66852T) {
                            if (c19288x.f71104e != null) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                C19288x c19288x2 = c19286v.f71097c;
                                long j4 = jCurrentTimeMillis - c19288x2.f71105f;
                                C18864a c18864a = c19288x2.f71104e;
                                AbstractC19029h.m77927a(c19286v.f71095a, c19286v.f71096b, true, "", j3, j2, j4, c18864a.f68872b, c18864a.f68873c, c18864a.f68874d);
                            } else {
                                AbstractC19029h.m77927a(c19286v.f71095a, c19286v.f71096b, true, "", j3, j, System.currentTimeMillis() - c19286v.f71097c.f71105f, 0L, 0L, 0);
                            }
                            C19284t.m78391a().m78392a(i, c19286v.f71097c.f71100a);
                            z = i != 100;
                            it.remove();
                            j2 = j;
                        } else {
                            j2 = j;
                        }
                    }
                    if (z) {
                        C17534a0 c17534a0M76505a = C17534a0.m76505a();
                        String str = this.f68812b;
                        String str2 = this.f68881j;
                        long j5 = this.f68813c;
                        c17534a0M76505a.getClass();
                        C19202e.m78157a().m78163a(new RunnableC17559z(c17534a0M76505a, str, str2, j5, j, i), 0L, 13);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final boolean mo76546a(InputStream inputStream) {
        ?? r8;
        long j;
        int i;
        FileOutputStream fileOutputStream;
        boolean z = false;
        if (!TextUtils.isEmpty(this.f68881j)) {
            FileOutputStream fileOutputStream2 = null;
            try {
                j = this.f68880i;
                i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            } catch (Throwable th) {
                th = th;
                r8 = fileOutputStream2;
            }
            try {
                if (i > 0) {
                    long jSkip = inputStream.skip(j);
                    fileOutputStream = new FileOutputStream(this.f68881j, true);
                    long j2 = this.f68880i;
                    int i2 = (int) (((j2 * 1.0d) / this.f68813c) * 100.0d);
                    this.f68879h = i2;
                    if (j2 == jSkip) {
                        m77602a(i2, j2);
                    } else {
                        throw new Exception("countinu download video fail with skip error");
                    }
                } else {
                    fileOutputStream = new FileOutputStream(this.f68881j);
                    this.f68879h = 0;
                }
                fileOutputStream2 = fileOutputStream;
                byte[] bArr = new byte[2048];
                while (true) {
                    int i3 = inputStream.read(bArr);
                    if (i3 == -1 || !m77606a(this.f68879h)) {
                        break;
                    }
                    fileOutputStream2.write(bArr, 0, i3);
                    long j3 = this.f68880i + ((long) i3);
                    this.f68880i = j3;
                    int i4 = (int) (((j3 * 1.0d) / this.f68813c) * 100.0d);
                    this.f68879h = i4;
                    if (i4 >= 5) {
                        m77610f();
                    }
                    m77602a(this.f68879h, this.f68880i);
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (Throwable unused) {
                }
                z = true;
            } catch (Throwable th2) {
                th = th2;
                r8 = i;
                try {
                    th.printStackTrace();
                    if (r8 != 0) {
                        try {
                            r8.close();
                        } catch (Throwable unused2) {
                        }
                    }
                } finally {
                }
            }
        }
        int i5 = this.f68879h;
        long j4 = this.f68880i;
        if (i5 == 100) {
            C17534a0 c17534a0M76505a = C17534a0.m76505a();
            String str = this.f68812b;
            String str2 = this.f68881j;
            long j5 = this.f68813c;
            c17534a0M76505a.f65100c.put(str, Integer.valueOf(i5));
            C19202e.m78157a().m78163a(new RunnableC17559z(c17534a0M76505a, str, str2, j5, j4, i5), 0L, 13);
            C19287w c19287w = this.f68877f;
            if (c19287w != null) {
                AbstractC19070p.m77974a(30, c19287w.f71098a, new C17639l());
            }
        }
        return z;
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76544a(C18802c c18802c) {
        C19202e.m78157a().m78161a(c18802c, 4);
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76545a(String str) {
        m77605a(C5098c.f16999a, str);
    }
}
