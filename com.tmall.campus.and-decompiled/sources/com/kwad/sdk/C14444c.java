package com.kwad.sdk;

import android.content.Context;
import androidx.annotation.NonNull;
import com.anythink.core.common.p117d.C4559i;
import com.kwad.framework.filedownloader.C14317r;
import com.kwad.framework.filedownloader.download.C14277b;
import com.kwad.framework.filedownloader.p1068f.C14291c;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import com.kwad.framework.filedownloader.services.C14321c;
import com.kwad.sdk.C15383l;
import com.kwad.sdk.DownloadTask;
import com.kwad.sdk.core.download.C15007b;
import com.kwad.sdk.core.download.p1112b.C15008a;
import com.kwad.sdk.utils.C15559an;
import com.kwad.sdk.utils.C15566au;
import com.kwad.sdk.utils.C15581bg;
import com.kwad.sdk.utils.C15637y;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.kwad.sdk.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14444c {
    private AbstractC14386a aFF;
    private InterfaceC15329d aFH;
    private Context mContext;

    /* JADX INFO: renamed from: BB */
    private final Map<Integer, DownloadTask> f59579BB = new ConcurrentHashMap();
    private final Map<String, Integer> aFE = new ConcurrentHashMap();
    private boolean aFG = false;

    /* JADX INFO: renamed from: Ey */
    public static C14444c m66614Ey() {
        return a.aFK;
    }

    public final void init(@NonNull Context context) {
        this.mContext = context;
        C14317r.m66016a(context, new C14321c.b().m66043cZ(Integer.MAX_VALUE).m66042a(new C14321c.a() { // from class: com.kwad.sdk.c.1
            @Override // com.kwad.framework.filedownloader.services.C14321c.a
            /* JADX INFO: renamed from: Cg */
            public final C14291c.b mo66040Cg() {
                try {
                    C15383l.a aVar = new C15383l.a(false);
                    aVar.mo65610bX("");
                    return aVar;
                } catch (Throwable unused) {
                    return null;
                }
            }
        }));
    }

    public final Context getContext() {
        return this.mContext;
    }

    /* JADX INFO: renamed from: Ez */
    public final File m66622Ez() {
        return C15581bg.m71140ef(this.mContext);
    }

    /* JADX INFO: renamed from: EA */
    public final InterfaceC15329d m66620EA() {
        if (this.aFH == null) {
            this.aFH = new C15008a();
        }
        return this.aFH;
    }

    /* JADX INFO: renamed from: g */
    public final void m66627g(DownloadTask downloadTask) {
        final String strMd5 = C15559an.md5(downloadTask.getUrl());
        C15566au.m71032a(downloadTask.getTargetFilePath(), new C15566au.a() { // from class: com.kwad.sdk.c.2
            @Override // com.kwad.sdk.utils.C15566au.a
            /* JADX INFO: renamed from: qD */
            public final void mo63326qD() {
                C15007b.m68362Lz().m68382eD(strMd5);
            }

            @Override // com.kwad.sdk.utils.C15566au.a
            /* JADX INFO: renamed from: d */
            public final void mo63325d(Throwable th) {
                C15007b.m68362Lz().m68385g(strMd5, th);
            }
        });
    }

    /* JADX INFO: renamed from: EB */
    public static boolean m66611EB() {
        try {
            Class.forName("com.kwad.sdk.api.proxy.app.BaseFragmentActivity.RequestInstallPermissionActivity");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: EC */
    private void m66612EC() {
        C15383l.a aVar;
        try {
            aVar = new C15383l.a(true);
        } catch (Throwable th) {
            th.printStackTrace();
            aVar = null;
        }
        if (aVar != null) {
            C14277b.m65780Ca().m65793b(new C14321c.b().m66043cZ(Integer.MAX_VALUE).m66041a(aVar));
            this.aFG = true;
        }
    }

    /* JADX INFO: renamed from: ED */
    private static void m66613ED() {
        C15383l.a aVar;
        try {
            aVar = new C15383l.a(false);
        } catch (Throwable th) {
            th.printStackTrace();
            aVar = null;
        }
        if (aVar != null) {
            C14277b.m65780Ca().m65793b(new C14321c.b().m66043cZ(Integer.MAX_VALUE).m66041a(aVar));
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m66623a(@NonNull DownloadTask.DownloadRequest downloadRequest, AbstractC14386a abstractC14386a) {
        DownloadTask downloadTask = new DownloadTask(downloadRequest);
        if (downloadRequest.getDownloadUrl().contains("downali.game.uc.cn")) {
            m66612EC();
        } else if (this.aFG) {
            m66613ED();
        }
        if (this.f59579BB.get(Integer.valueOf(downloadTask.getId())) != null) {
            m66615a(downloadTask.getId(), downloadRequest);
            m66618dl(downloadTask.getId());
        } else {
            this.f59579BB.put(Integer.valueOf(downloadTask.getId()), downloadTask);
            this.aFE.put(downloadTask.getUrl(), Integer.valueOf(downloadTask.getId()));
            downloadTask.submit();
        }
        m66616a(downloadTask.getId(), null, this.aFF);
        return downloadTask.getId();
    }

    /* JADX INFO: renamed from: dk */
    public final DownloadTask m66625dk(int i) {
        return this.f59579BB.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: dl */
    private void m66618dl(int i) {
        DownloadTask downloadTask = this.f59579BB.get(Integer.valueOf(i));
        if (downloadTask != null) {
            downloadTask.clearListener();
        }
    }

    /* JADX INFO: renamed from: EE */
    public final boolean m66621EE() {
        Iterator<Map.Entry<Integer, DownloadTask>> it = this.f59579BB.entrySet().iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                DownloadTask value = it.next().getValue();
                if (value != null) {
                    int status = value.getStatus();
                    if (status == -2 || status == 1 || status == 2 || status == 3 || status == 5 || status == 6 || status == 10 || status == 11 || Math.abs(value.getStatusUpdateTime() - System.currentTimeMillis()) <= C4559i.l.f11441c) {
                        break;
                    }
                    z = true;
                }
            }
            return z;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m66616a(int i, AbstractC14386a... abstractC14386aArr) {
        DownloadTask downloadTask = this.f59579BB.get(Integer.valueOf(i));
        if (downloadTask != null) {
            for (int i2 = 0; i2 < 2; i2++) {
                AbstractC14386a abstractC14386a = abstractC14386aArr[i2];
                if (abstractC14386a != null) {
                    abstractC14386a.setId(i);
                    downloadTask.addListener(abstractC14386a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66624a(AbstractC14386a abstractC14386a) {
        this.aFF = abstractC14386a;
    }

    public final void cancel(int i) {
        DownloadTask downloadTask = this.f59579BB.get(Integer.valueOf(i));
        if (downloadTask != null) {
            downloadTask.cancel();
            m66619h(downloadTask);
        }
    }

    /* JADX INFO: renamed from: cL */
    public static void m66617cL(String str) {
        if (str == null) {
            return;
        }
        C15637y.delete(C14294f.m65909cm(str));
        C15637y.delete(str);
    }

    /* JADX INFO: renamed from: h */
    private void m66619h(@NonNull DownloadTask downloadTask) {
        this.f59579BB.remove(Integer.valueOf(downloadTask.getId()));
        this.aFE.remove(downloadTask.getUrl());
    }

    public final void pause(int i) {
        DownloadTask downloadTask = this.f59579BB.get(Integer.valueOf(i));
        if (downloadTask != null) {
            downloadTask.userPause();
        }
    }

    public final void resume(int i) {
        m66615a(i, (DownloadTask.DownloadRequest) null);
    }

    /* JADX INFO: renamed from: dm */
    public final void m66626dm(int i) {
        DownloadTask downloadTaskM66625dk = m66625dk(i);
        if (downloadTaskM66625dk == null) {
            return;
        }
        if (downloadTaskM66625dk.isUserPause()) {
            downloadTaskM66625dk.downloadType = 2;
            resume(i);
        } else {
            pause(i);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m66615a(int i, DownloadTask.DownloadRequest downloadRequest) {
        DownloadTask downloadTask = this.f59579BB.get(Integer.valueOf(i));
        if (downloadTask != null) {
            downloadTask.resume(downloadRequest);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.c$a */
    public static final class a {
        private static final C14444c aFK = new C14444c();
    }
}
