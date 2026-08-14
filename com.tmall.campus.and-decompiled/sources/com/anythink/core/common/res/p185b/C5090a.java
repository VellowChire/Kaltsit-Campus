package com.anythink.core.common.res.p185b;

import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.anythink.core.common.p114a.C4535o;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.p204b.AbstractRunnableC5187f;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.res.C5094d;
import com.anythink.core.common.res.image.AbstractC5097b;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.res.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5090a extends AbstractC5097b {

    /* JADX INFO: renamed from: a */
    final String f16931a;

    /* JADX INFO: renamed from: b */
    public C5091b f16932b;

    /* JADX INFO: renamed from: c */
    public List<b> f16933c;

    /* JADX INFO: renamed from: k */
    public c f16934k;

    /* JADX INFO: renamed from: l */
    int f16935l;

    /* JADX INFO: renamed from: m */
    private final int f16936m;

    /* JADX INFO: renamed from: n */
    private final int f16937n;

    /* JADX INFO: renamed from: o */
    private int f16938o;

    /* JADX INFO: renamed from: p */
    private int f16939p;

    /* JADX INFO: renamed from: q */
    private long f16940q;

    /* JADX INFO: renamed from: r */
    private String f16941r;

    /* JADX INFO: renamed from: s */
    private boolean f16942s;

    /* JADX INFO: renamed from: t */
    private final long f16943t;

    /* JADX INFO: renamed from: u */
    private long f16944u;

    /* JADX INFO: renamed from: v */
    private MediaMetadataRetriever f16945v;

    /* JADX INFO: renamed from: w */
    private Object f16946w;

    /* JADX INFO: renamed from: com.anythink.core.common.res.b.a$b */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract boolean m13541a();

        /* JADX INFO: renamed from: b */
        public abstract void m13542b();

        /* JADX INFO: renamed from: c */
        public abstract void m13543c();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.res.b.a$c */
    public static abstract class c {
        /* JADX INFO: renamed from: a */
        public abstract void m13544a();

        /* JADX INFO: renamed from: b */
        public abstract void m13545b();
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final Map<String, String> mo7220a() {
        return null;
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: b */
    public final void mo7225b() {
    }

    public C5090a(String str) {
        super(str);
        this.f16931a = C5090a.class.getSimpleName();
        this.f16936m = 0;
        this.f16937n = 1;
        this.f16943t = 512000L;
        this.f16946w = new Object();
        this.f16935l = -1;
        this.f16933c = new ArrayList();
        this.f16932b = new C5091b();
        this.f16939p = 0;
        this.f16940q = 0L;
        this.f16942s = false;
        this.f16944u = 0L;
        this.f16938o = 0;
    }

    /* JADX INFO: renamed from: a */
    private void m13524a(C5091b c5091b) {
        synchronized (this.f16946w) {
            try {
                C5091b c5091b2 = this.f16932b;
                int i = c5091b2.f16952a;
                int i2 = c5091b.f16952a;
                if (i < i2) {
                    c5091b2.f16952a = i2;
                }
                long j = c5091b.f16955d;
                if (j > this.f16944u) {
                    this.f16944u = j;
                }
                if (c5091b2.f16954c != 1) {
                    c5091b2.f16954c = c5091b.f16954c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m13522a(b bVar) {
        if (!this.f16933c.contains(bVar)) {
            this.f16933c.add(bVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13523a(c cVar) {
        this.f16934k = cVar;
    }

    /* JADX INFO: renamed from: a */
    private void m13520a(int i) {
        this.f16938o = i;
    }

    /* JADX INFO: renamed from: g */
    private int m13527g() {
        return this.f16938o;
    }

    /* JADX INFO: renamed from: h */
    private void m13528h() {
        if (m13530j()) {
            m13529i();
            this.f16938o = 1;
            m13589d();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m13535e() {
        this.f16942s = true;
        if (m13530j()) {
            m13529i();
            this.f16938o = 1;
            m13589d();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m13536f() {
        this.f16942s = false;
        this.f16938o = 0;
    }

    /* JADX INFO: renamed from: i */
    private void m13529i() {
        String strM13579a = C5094d.m13569a(C4569s.m8182b().m8317g()).m13579a(4);
        if (TextUtils.isEmpty(strM13579a)) {
            m13531k();
            return;
        }
        File file = new File(strM13579a);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.f16941r = C5094d.m13569a(C4569s.m8182b().m8317g()).m13583b(4, C5200n.m14597a(this.f16991d));
        File file2 = new File(this.f16941r);
        if (file2.exists()) {
            this.f16940q = file2.length();
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m13530j() {
        int i = this.f16939p;
        if (i != 100) {
            return this.f16938o == 0 && i < 100;
        }
        m13521a(i, this.f16940q);
        m13525b(this.f16939p, this.f16940q);
        return false;
    }

    /* JADX INFO: renamed from: b */
    private boolean m13526b(int i) {
        synchronized (this.f16946w) {
            try {
                if (this.f16942s) {
                    return true;
                }
                if (this.f16997j < 512000) {
                    return true;
                }
                C5091b c5091b = this.f16932b;
                int i2 = c5091b.f16954c;
                if (i2 == 2 && i >= c5091b.f16952a) {
                    return false;
                }
                if (i2 == 1) {
                    return true;
                }
                List<b> list = this.f16933c;
                return list == null || list.size() != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m13521a(int i, long j) {
        try {
            if (this.f16935l != i) {
                this.f16935l = i;
            }
            C4535o.m7915a().m7927a(this.f16991d, this.f16941r, this.f16997j, j, i, false);
            Iterator<b> it = this.f16933c.iterator();
            if (this.f16997j > 512000 || i == 100) {
                boolean z = false;
                while (it.hasNext()) {
                    if (it.next().m13541a()) {
                        z = i != 100;
                        it.remove();
                    }
                }
                if (z) {
                    C4535o.m7915a().m7926a(this.f16991d, this.f16941r, this.f16997j, j, i);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m13525b(int i, long j) {
        if (i == 100) {
            C4535o.m7915a().m7927a(this.f16991d, this.f16941r, this.f16997j, j, i, true);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.res.b.a$a */
    public class a {

        /* JADX INFO: renamed from: a */
        long f16947a;

        /* JADX INFO: renamed from: b */
        long f16948b;

        /* JADX INFO: renamed from: c */
        long f16949c;

        /* JADX INFO: renamed from: d */
        int f16950d;

        public a(long j, long j2, long j3, int i) {
            this.f16947a = j;
            this.f16948b = j2;
            this.f16949c = j3;
            this.f16950d = i;
        }

        /* JADX INFO: renamed from: a */
        private long m13537a() {
            return this.f16947a;
        }

        /* JADX INFO: renamed from: b */
        private long m13538b() {
            return this.f16948b;
        }

        /* JADX INFO: renamed from: c */
        private long m13539c() {
            return this.f16949c;
        }

        /* JADX INFO: renamed from: d */
        private int m13540d() {
            return this.f16950d;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:91:0x0112
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:132)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final boolean mo7224a(java.io.InputStream r23) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anythink.core.common.res.p185b.C5090a.mo7224a(java.io.InputStream):boolean");
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final void mo7222a(AbstractRunnableC5187f abstractRunnableC5187f) {
        C5185d.m14395a().m14403a(abstractRunnableC5187f, 4);
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final void mo7223a(String str) {
        m13531k();
    }

    /* JADX INFO: renamed from: l */
    private synchronized void m13532l() {
        Iterator<b> it = this.f16933c.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    /* JADX INFO: renamed from: m */
    private synchronized void m13533m() {
        this.f16933c.clear();
    }

    /* JADX INFO: renamed from: n */
    private void m13534n() {
        long j;
        MediaMetadataRetriever mediaMetadataRetriever;
        if (this.f16944u > 0 && this.f16945v == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
            this.f16945v = mediaMetadataRetriever2;
            int i = this.f16932b.f16952a;
            try {
                try {
                    mediaMetadataRetriever2.setDataSource(this.f16941r);
                    j = Long.parseLong(this.f16945v.extractMetadata(9));
                    if (j > 0) {
                        try {
                            int i2 = (int) (((this.f16944u + 500) * 100) / j);
                            i = i2 > 100 ? 100 : i2;
                            C5091b c5091b = this.f16932b;
                            if (c5091b.f16952a < i) {
                                c5091b.f16952a = i;
                            }
                        } catch (Throwable unused) {
                            mediaMetadataRetriever = this.f16945v;
                        }
                    }
                    mediaMetadataRetriever = this.f16945v;
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                j = -1;
            }
            mediaMetadataRetriever.release();
            new a(this.f16944u, j, System.currentTimeMillis() - jCurrentTimeMillis, i);
            m13532l();
        }
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: c */
    public final void mo7226c() {
        this.f16938o = 0;
    }

    /* JADX INFO: renamed from: k */
    private synchronized void m13531k() {
        try {
            this.f16938o = 0;
            Iterator<b> it = this.f16933c.iterator();
            while (it.hasNext()) {
                it.next();
            }
            m13533m();
        } catch (Throwable th) {
            throw th;
        }
    }
}
