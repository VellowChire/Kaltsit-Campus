package com.meishu.sdk.meishu_ad.view.player.media.datasouce;

import com.kuaishou.weapon.p887p0.C13009t;
import com.meishu.sdk.core.bquery.C15948g;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.meishu_ad.view.player.C16286a;
import com.meishu.sdk.meishu_ad.view.player.C16287b;
import com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.C16298e;
import com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.C16301h;
import com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16295b;
import com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16299f;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.a */
/* JADX INFO: compiled from: FileMediaDataSource.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16291a {

    /* JADX INFO: renamed from: a */
    public final String f61042a;

    /* JADX INFO: renamed from: c */
    public RandomAccessFile f61044c;

    /* JADX INFO: renamed from: d */
    public RandomAccessFile f61045d;

    /* JADX INFO: renamed from: e */
    public File f61046e;

    /* JADX INFO: renamed from: f */
    public File f61047f;

    /* JADX INFO: renamed from: g */
    public File f61048g;

    /* JADX INFO: renamed from: h */
    public volatile long f61049h;

    /* JADX INFO: renamed from: j */
    public InterfaceC16295b f61051j;

    /* JADX INFO: renamed from: l */
    public InterfaceC16299f f61053l;

    /* JADX INFO: renamed from: b */
    public final Object f61043b = new Object();

    /* JADX INFO: renamed from: i */
    public boolean f61050i = false;

    /* JADX INFO: renamed from: k */
    public final String f61052k = String.valueOf(hashCode());

    public C16291a(String str, InterfaceC16293c interfaceC16293c) {
        this.f61049h = -2147483648L;
        this.f61042a = str;
        try {
            this.f61046e = C15948g.m71674a(str, (String) null);
            this.f61047f = C15948g.m71674a(str, "temp");
            this.f61048g = C15948g.m71674a(str, "last_meta_temp");
            if (m72194b()) {
                this.f61044c = new RandomAccessFile(this.f61046e, C13009t.f54750k);
                this.f61049h = this.f61046e.length();
                if (interfaceC16293c != null) {
                    ((C16286a.d) interfaceC16293c).m72188a(100);
                }
                LogUtil.m71801d("a", "file exist. " + this.f61049h);
                return;
            }
            LogUtil.m71801d("a", "file not exist. url:" + str);
            m72192a();
            this.f61044c = new RandomAccessFile(this.f61047f, C13009t.f54750k);
            this.f61045d = new RandomAccessFile(this.f61048g, C13009t.f54750k);
            m72193a(interfaceC16293c);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m72194b() {
        File file = this.f61046e;
        return file != null && file.exists();
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.player.media.datasouce.a$a */
    /* JADX INFO: compiled from: FileMediaDataSource.java */
    public class a implements InterfaceC16299f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16293c f61054a;

        public a(InterfaceC16293c interfaceC16293c) {
            this.f61054a = interfaceC16293c;
        }

        @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16299f
        /* JADX INFO: renamed from: a */
        public void mo72196a(long j) {
            C16291a.this.f61049h = j;
        }

        @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16299f
        /* JADX INFO: renamed from: b */
        public void mo72198b() {
            C16291a c16291a = C16291a.this;
            c16291a.getClass();
            try {
                synchronized (c16291a.f61043b) {
                    try {
                        if (c16291a.f61046e.exists() && c16291a.f61046e.length() > 0) {
                            RandomAccessFile randomAccessFile = c16291a.f61044c;
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                            c16291a.f61044c = new RandomAccessFile(c16291a.f61046e, C13009t.f54750k);
                            RandomAccessFile randomAccessFile2 = c16291a.f61045d;
                            if (randomAccessFile2 != null) {
                                randomAccessFile2.close();
                                c16291a.f61045d = null;
                            }
                            return;
                        }
                        LogUtil.m71802e("a", "changeSource error");
                    } finally {
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16299f
        /* JADX INFO: renamed from: a */
        public void mo72197a(long j, int i) {
            InterfaceC16293c interfaceC16293c = this.f61054a;
            if (interfaceC16293c != null) {
                ((C16286a.d) interfaceC16293c).m72188a(i);
            }
        }

        @Override // com.meishu.sdk.meishu_ad.view.player.media.datasouce.download.InterfaceC16299f
        /* JADX INFO: renamed from: a */
        public void mo72195a() {
            C16291a c16291a = C16291a.this;
            if (c16291a.f61050i) {
                return;
            }
            c16291a.f61050i = true;
            InterfaceC16293c interfaceC16293c = this.f61054a;
            if (interfaceC16293c != null) {
                C16286a.d dVar = (C16286a.d) interfaceC16293c;
                LogUtil.m71802e("CacheMediaPlayerHelper", "onBufferError:" + C16286a.this.f61018e);
                boolean[] zArr = dVar.f61034b;
                if (zArr[1]) {
                    return;
                }
                zArr[1] = true;
                SdkHandler.runOnMainThread(new C16287b(dVar));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72193a(InterfaceC16293c interfaceC16293c) {
        InterfaceC16295b interfaceC16295bMo72204b;
        a aVar = new a(interfaceC16293c);
        this.f61053l = aVar;
        String str = this.f61042a;
        ConcurrentHashMap<String, InterfaceC16295b> concurrentHashMap = C16301h.f61103a;
        try {
            String strM71679b = C15948g.m71679b(str);
            ConcurrentHashMap<String, InterfaceC16295b> concurrentHashMap2 = C16301h.f61103a;
            if (concurrentHashMap2.containsKey(strM71679b)) {
                interfaceC16295bMo72204b = concurrentHashMap2.get(strM71679b);
                interfaceC16295bMo72204b.mo72204b(aVar);
            } else {
                interfaceC16295bMo72204b = new C16298e(str, new C16301h.a(strM71679b)).mo72204b(aVar);
                concurrentHashMap2.put(strM71679b, interfaceC16295bMo72204b);
                ((C16298e) interfaceC16295bMo72204b).m72212d();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            interfaceC16295bMo72204b = null;
        }
        this.f61051j = interfaceC16295bMo72204b;
    }

    /* JADX INFO: renamed from: a */
    public final void m72192a() {
        try {
            if (!this.f61047f.exists()) {
                this.f61047f.createNewFile();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            if (this.f61048g.exists()) {
                return;
            }
            this.f61048g.createNewFile();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
