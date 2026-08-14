package com.meishu.sdk.meishu_ad.view.player.media.datasouce.download;

import com.anythink.core.common.p115b.C4541e;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.bquery.C15948g;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.C16301h;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.e */
/* JADX INFO: compiled from: MediaDataSourceDownloaderWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16298e implements InterfaceC16295b {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ int f61082o = 0;

    /* JADX INFO: renamed from: d */
    public RandomAccessFile f61086d;

    /* JADX INFO: renamed from: e */
    public RandomAccessFile f61087e;

    /* JADX INFO: renamed from: f */
    public File f61088f;

    /* JADX INFO: renamed from: g */
    public File f61089g;

    /* JADX INFO: renamed from: h */
    public File f61090h;

    /* JADX INFO: renamed from: k */
    public C16296c f61093k;

    /* JADX INFO: renamed from: l */
    public long f61094l;

    /* JADX INFO: renamed from: m */
    public final String f61095m;

    /* JADX INFO: renamed from: a */
    public final Object f61083a = new Object();

    /* JADX INFO: renamed from: b */
    public final Object f61084b = new Object();

    /* JADX INFO: renamed from: c */
    public final Object f61085c = new Object();

    /* JADX INFO: renamed from: j */
    public volatile long f61092j = -2147483648L;

    /* JADX INFO: renamed from: n */
    public final List<SoftReference<InterfaceC16299f>> f61096n = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final C16300g f61091i = new C16300g();

    public C16298e(String str, InterfaceC16299f interfaceC16299f) {
        this.f61095m = str;
        try {
            mo72204b(interfaceC16299f);
            this.f61088f = C15948g.m71674a(str, (String) null);
            this.f61089g = C15948g.m71674a(str, "temp");
            this.f61090h = C15948g.m71674a(str, "last_meta_temp");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16295b
    /* JADX INFO: renamed from: a */
    public void mo72203a(InterfaceC16299f interfaceC16299f) {
        if (interfaceC16299f == null) {
            return;
        }
        synchronized (this.f61084b) {
            for (SoftReference<InterfaceC16299f> softReference : this.f61096n) {
                if (softReference.get() == interfaceC16299f) {
                    this.f61096n.remove(softReference);
                    try {
                        if (this.f61096n.size() == 1 && (this.f61096n.get(0).get() instanceof C16301h.a)) {
                            this.f61096n.get(0).get().mo72198b();
                            this.f61096n.clear();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return;
                }
            }
        }
    }

    @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16295b
    /* JADX INFO: renamed from: b */
    public InterfaceC16295b mo72204b(InterfaceC16299f interfaceC16299f) {
        if (interfaceC16299f == null) {
            return this;
        }
        if (this.f61092j != -2147483648L) {
            interfaceC16299f.mo72196a(this.f61092j);
        }
        synchronized (this.f61084b) {
            try {
                Iterator<SoftReference<InterfaceC16299f>> it = this.f61096n.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        this.f61096n.add(new SoftReference<>(interfaceC16299f));
                        break;
                    }
                    if (it.next().get() == interfaceC16299f) {
                    }
                }
            } finally {
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final void m72211c() {
        synchronized (this.f61084b) {
            Iterator<SoftReference<InterfaceC16299f>> it = this.f61096n.iterator();
            while (it.hasNext()) {
                try {
                    it.next().get().mo72195a();
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16294a
    public void close() {
        if (this.f61096n.isEmpty()) {
            m72210b();
        } else {
            LogUtil.m71801d(C4541e.f11120a, "listeners is`not empty");
        }
    }

    /* JADX INFO: renamed from: d */
    public void m72212d() {
        try {
            if (this.f61088f.exists() && this.f61088f.length() > 0) {
                LogUtil.m71801d(C4541e.f11120a, "file exists");
                return;
            }
            if (this.f61093k != null) {
                LogUtil.m71802e(C4541e.f11120a, "downloader is`not null");
                return;
            }
            this.f61086d = new RandomAccessFile(this.f61089g, "rw");
            this.f61087e = new RandomAccessFile(this.f61090h, "rw");
            long length = this.f61089g.exists() ? this.f61089g.length() : 0L;
            LogUtil.m71801d(C4541e.f11120a, "start download");
            this.f61093k = new C16296c(this.f61095m, this.f61086d, length, this.f61083a, this.f61091i, new a());
        } catch (Throwable th) {
            th.printStackTrace();
            m72211c();
            m72210b();
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.e$a */
    /* JADX INFO: compiled from: MediaDataSourceDownloaderWrapper.java */
    public class a implements InterfaceC16299f {
        public a() {
        }

        @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16299f
        /* JADX INFO: renamed from: a */
        public void mo72196a(long j) {
            C16298e.this.f61092j = j;
            C16298e c16298e = C16298e.this;
            synchronized (c16298e.f61084b) {
                Iterator<SoftReference<InterfaceC16299f>> it = c16298e.f61096n.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().get().mo72196a(j);
                    } catch (Exception unused) {
                    }
                }
            }
        }

        @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16299f
        /* JADX INFO: renamed from: b */
        public void mo72198b() {
            C16298e c16298e = C16298e.this;
            c16298e.getClass();
            try {
                synchronized (c16298e.f61083a) {
                    try {
                        if (!c16298e.f61088f.exists()) {
                            if (!c16298e.f61089g.renameTo(c16298e.f61088f)) {
                                LogUtil.m71802e(C4541e.f11120a, "rename error");
                            }
                            c16298e.m72209a();
                            try {
                                File file = c16298e.f61090h;
                                if (file != null && file.exists() && !c16298e.f61090h.delete()) {
                                    LogUtil.m71802e(C4541e.f11120a, "delete fileLastMetaTemp error." + c16298e.f61090h.getAbsolutePath());
                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    } finally {
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            C16298e c16298e2 = C16298e.this;
            synchronized (c16298e2.f61084b) {
                Iterator<SoftReference<InterfaceC16299f>> it = c16298e2.f61096n.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().get().mo72198b();
                    } catch (Exception unused) {
                    }
                }
            }
            C16298e.this.m72210b();
        }

        @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16299f
        /* JADX INFO: renamed from: a */
        public void mo72197a(long j, int i) {
            C16298e c16298e = C16298e.this;
            synchronized (c16298e.f61084b) {
                Iterator<SoftReference<InterfaceC16299f>> it = c16298e.f61096n.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().get().mo72197a(j, i);
                    } catch (Exception unused) {
                    }
                }
            }
            long j2 = C16298e.this.f61094l;
            if (j2 <= 0 || j < j2) {
                return;
            }
            StringBuilder sbM71655a = C15897a.m71655a("download limit. maxFileSize:");
            sbM71655a.append(C16298e.this.f61094l);
            LogUtil.m71804i(C4541e.f11120a, sbM71655a.toString());
            C16298e c16298e2 = C16298e.this;
            C16296c c16296c = c16298e2.f61093k;
            if (c16296c != null) {
                c16296c.f61072j = null;
            }
            synchronized (c16298e2.f61085c) {
                C16298e.this.m72210b();
            }
        }

        @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16299f
        /* JADX INFO: renamed from: a */
        public void mo72195a() {
            C16298e.this.m72211c();
            C16298e.this.m72210b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m72210b() {
        C16296c c16296c = this.f61093k;
        if (c16296c != null) {
            c16296c.close();
            this.f61093k = null;
        }
        m72209a();
    }

    @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16294a
    /* JADX INFO: renamed from: a */
    public void mo72201a(String str, long j, int i, RandomAccessFile randomAccessFile) {
        C16296c c16296c = this.f61093k;
        if (c16296c != null) {
            c16296c.mo72201a(str, j, i, this.f61087e);
            return;
        }
        try {
            if (!this.f61089g.exists() || j < this.f61089g.length()) {
                return;
            }
            this.f61094l = 0L;
            synchronized (this.f61085c) {
                try {
                    if (this.f61093k == null) {
                        LogUtil.m71801d(C4541e.f11120a, "re download");
                        m72212d();
                    }
                    C16296c c16296c2 = this.f61093k;
                    if (c16296c2 != null) {
                        c16296c2.mo72201a(str, j, i, this.f61087e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16294a
    /* JADX INFO: renamed from: a */
    public boolean mo72202a(RandomAccessFile randomAccessFile, long j) {
        C16296c c16296c = this.f61093k;
        return c16296c != null && c16296c.mo72202a(randomAccessFile, j);
    }

    @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16294a
    /* JADX INFO: renamed from: a */
    public void mo72200a(long j) {
        if (j > 0) {
            this.f61094l = Math.max(this.f61094l, j);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72209a() {
        RandomAccessFile randomAccessFile = this.f61086d;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.f61086d = null;
        }
        RandomAccessFile randomAccessFile2 = this.f61087e;
        if (randomAccessFile2 != null) {
            try {
                randomAccessFile2.close();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            this.f61087e = null;
        }
    }
}
