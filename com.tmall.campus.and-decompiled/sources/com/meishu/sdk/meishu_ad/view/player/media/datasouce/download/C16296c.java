package com.meishu.sdk.meishu_ad.view.player.media.datasouce.download;

import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.LogUtil;
import java.io.InputStream;
import java.io.RandomAccessFile;
import okhttp3.Request;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.c */
/* JADX INFO: compiled from: MediaDataSourceDownloader.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16296c implements InterfaceC16294a {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f61062k = 0;

    /* JADX INFO: renamed from: a */
    public final String f61063a;

    /* JADX INFO: renamed from: b */
    public final Object f61064b;

    /* JADX INFO: renamed from: c */
    public final C16300g f61065c;

    /* JADX INFO: renamed from: e */
    public final b f61067e;

    /* JADX INFO: renamed from: f */
    public b f61068f;

    /* JADX INFO: renamed from: g */
    public volatile long f61069g;

    /* JADX INFO: renamed from: h */
    public volatile boolean f61070h;

    /* JADX INFO: renamed from: j */
    public InterfaceC16299f f61072j;

    /* JADX INFO: renamed from: d */
    public final Object f61066d = new Object();

    /* JADX INFO: renamed from: i */
    public volatile boolean f61071i = false;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.c$a */
    /* JADX INFO: compiled from: MediaDataSourceDownloader.java */
    public class a implements b.a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public void m72207a() {
            C16296c.this.close();
            InterfaceC16299f interfaceC16299f = C16296c.this.f61072j;
            if (interfaceC16299f != null) {
                interfaceC16299f.mo72195a();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.c$b */
    /* JADX INFO: compiled from: MediaDataSourceDownloader.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public InputStream f61074a = null;

        /* JADX INFO: renamed from: b */
        public final long f61075b;

        /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.c$b$a */
        /* JADX INFO: compiled from: MediaDataSourceDownloader.java */
        public interface a {
        }

        public b(String str, RandomAccessFile randomAccessFile, long j, Object obj, a aVar) {
            this.f61075b = j;
            try {
                Request.Builder builderUrl = new Request.Builder().url(str);
                builderUrl.addHeader("Range", "bytes=" + j + "-");
                C16063a0.m71814a().newCall(builderUrl.build()).enqueue(new C16297d(this, aVar, j, str, obj, randomAccessFile));
            } catch (Throwable th) {
                th.printStackTrace();
                if (aVar != null) {
                    ((a) aVar).m72207a();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m72208a() {
            try {
                InputStream inputStream = this.f61074a;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public C16296c(String str, RandomAccessFile randomAccessFile, long j, Object obj, C16300g c16300g, InterfaceC16299f interfaceC16299f) {
        this.f61063a = str;
        this.f61064b = obj;
        this.f61065c = c16300g;
        this.f61072j = interfaceC16299f;
        this.f61067e = new b(str, randomAccessFile, j, obj, new a());
    }

    @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16294a
    public void close() {
        b bVar = this.f61067e;
        if (bVar != null) {
            bVar.m72208a();
        }
        b bVar2 = this.f61068f;
        if (bVar2 != null) {
            bVar2.m72208a();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16294a
    /* JADX INFO: renamed from: a */
    public void mo72201a(String str, long j, int i, RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null && this.f61065c.m72213a(str, j, this.f61069g, i) && this.f61069g > 0 && this.f61070h && !this.f61071i && !m72206a(randomAccessFile)) {
            synchronized (this.f61066d) {
                try {
                    this.f61071i = true;
                    if (this.f61068f == null) {
                        LogUtil.m71801d("c", "start download last meta data. position:" + j + " threadId:" + Thread.currentThread().getId());
                        this.f61068f = new b(this.f61063a, randomAccessFile, j, this.f61064b, null);
                    }
                } finally {
                }
            }
        }
    }

    @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16294a
    /* JADX INFO: renamed from: a */
    public boolean mo72202a(RandomAccessFile randomAccessFile, long j) {
        try {
            if (m72206a(randomAccessFile)) {
                return true;
            }
            b bVar = this.f61068f;
            if (bVar == null || j < bVar.f61075b) {
                return false;
            }
            return j < randomAccessFile.length();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m72206a(RandomAccessFile randomAccessFile) {
        try {
            if (this.f61069g <= 0 || randomAccessFile == null) {
                return false;
            }
            return randomAccessFile.length() == this.f61069g;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
