package com.byazt.p340e;

import android.database.sqlite.SQLiteException;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import com.byazt.p356et.C7703w;
import com.byazt.p384gb.HandlerC7960y;
import com.byazt.p425hx.C8187vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.InterfaceC9003c;
import com.byazt.p532mx.InterfaceC9007fo;
import com.byazt.p532mx.InterfaceC9012ju;
import com.byazt.p532mx.InterfaceC9013l;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p692u.BinderC10191i;
import com.byazt.p692u.InterfaceC10190dt;
import com.byazt.p734w.C10386g;
import com.byazt.p782y.C10873vf;
import com.byazt.p803z.EnumC11041dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.e.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 71})
public class C7596dt implements InterfaceC9007fo {

    /* JADX INFO: renamed from: a */
    public InterfaceC9003c f32348a;

    /* JADX INFO: renamed from: dt */
    public volatile boolean f32349dt;

    /* JADX INFO: renamed from: t */
    public volatile boolean f32351t;

    /* JADX INFO: renamed from: w */
    public HandlerC7960y f32353w;

    /* JADX INFO: renamed from: i */
    public HandlerC7960y.vf f32350i = new HandlerC7960y.vf() { // from class: com.byazt.e.dt.1
        @Override // com.byazt.p384gb.HandlerC7960y.vf
        /* JADX INFO: renamed from: vf */
        public void mo32724vf(Message message) {
            if (message.what == 1) {
                C9018t.m42239l().execute(new Runnable() { // from class: com.byazt.e.dt.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            C7596dt.this.m32696g();
                        } catch (Exception e) {
                            C8826qa.m41139vf(e);
                        }
                    }
                });
            }
        }
    };

    /* JADX INFO: renamed from: vf */
    public final C7611z f32352vf = new C7611z();

    public C7596dt() {
        this.f32353w = null;
        if (!C8187vf.m37100t().m37119vf("fix_sigbus_downloader_db") || C7703w.m33548vf() || !C9018t.m42225em()) {
            this.f32348a = new BinderC10191i();
        } else {
            this.f32348a = C9018t.m42234if().mo42122vf(new C9018t.vf.InterfaceC26017vf() { // from class: com.byazt.e.dt.2
                @Override // com.byazt.p532mx.C9018t.vf.InterfaceC26017vf
                /* JADX INFO: renamed from: vf */
                public void mo32725vf() {
                    C7596dt.this.f32348a = new BinderC10191i();
                    C8826qa.m41125dt("DefaultDownloadCache", "rebind error,use backup sqlDownloadCache");
                }
            });
        }
        this.f32351t = false;
        this.f32353w = new HandlerC7960y(Looper.getMainLooper(), this.f32350i);
        m32703mj();
    }

    /* JADX INFO: renamed from: vf */
    public C7611z m32708vf() {
        return this.f32352vf;
    }

    /* JADX INFO: renamed from: w */
    public InterfaceC9003c m32720w() {
        return this.f32348a;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: mj */
    public DownloadInfo mo32702mj(int i) {
        DownloadInfo downloadInfoMo32702mj = this.f32352vf.mo32702mj(i);
        m32679t(downloadInfoMo32702mj);
        return downloadInfoMo32702mj;
    }

    /* JADX INFO: renamed from: mj */
    public void m32703mj() {
        List<C9876a> list;
        DownloadInfo downloadInfo;
        C9018t.m42289vf(EnumC11041dt.SYNC_START);
        final SparseArray<DownloadInfo> sparseArray = new SparseArray<>();
        final SparseArray<List<C9876a>> sparseArray2 = new SparseArray<>();
        synchronized (this.f32352vf) {
            try {
                SparseArray<DownloadInfo> sparseArrayM32953vf = this.f32352vf.m32953vf();
                for (int i = 0; i < sparseArrayM32953vf.size(); i++) {
                    int iKeyAt = sparseArrayM32953vf.keyAt(i);
                    if (iKeyAt != 0 && (downloadInfo = sparseArrayM32953vf.get(iKeyAt)) != null) {
                        sparseArray.put(iKeyAt, downloadInfo);
                    }
                }
                SparseArray<List<C9876a>> sparseArrayM32954w = this.f32352vf.m32954w();
                for (int i2 = 0; i2 < sparseArrayM32954w.size(); i2++) {
                    int iKeyAt2 = sparseArrayM32954w.keyAt(i2);
                    if (iKeyAt2 != 0 && (list = sparseArrayM32954w.get(iKeyAt2)) != null) {
                        sparseArray2.put(iKeyAt2, new CopyOnWriteArrayList(list));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f32348a.mo42120vf(sparseArray, sparseArray2, new InterfaceC10190dt() { // from class: com.byazt.e.dt.3
            @Override // com.byazt.p692u.InterfaceC10190dt
            /* JADX INFO: renamed from: vf */
            public void mo32726vf() {
                synchronized (C7596dt.this.f32352vf) {
                    try {
                        SparseArray<DownloadInfo> sparseArrayM32953vf2 = C7596dt.this.f32352vf.m32953vf();
                        if (sparseArray != null) {
                            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                                int iKeyAt3 = sparseArray.keyAt(i3);
                                if (iKeyAt3 != 0) {
                                    sparseArrayM32953vf2.put(iKeyAt3, (DownloadInfo) sparseArray.get(iKeyAt3));
                                }
                            }
                        }
                        SparseArray<List<C9876a>> sparseArrayM32954w2 = C7596dt.this.f32352vf.m32954w();
                        if (sparseArray2 != null) {
                            for (int i4 = 0; i4 < sparseArray2.size(); i4++) {
                                int iKeyAt4 = sparseArray2.keyAt(i4);
                                if (iKeyAt4 != 0) {
                                    sparseArrayM32954w2.put(iKeyAt4, (List) sparseArray2.get(iKeyAt4));
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                C7596dt.this.m32678fo();
                C7596dt.this.m32723y();
                C9018t.m42289vf(EnumC11041dt.SYNC_SUCCESS);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: fo */
    public void m32678fo() {
        synchronized (this) {
            this.f32351t = true;
            notifyAll();
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: i */
    public boolean mo32698i() {
        if (this.f32351t) {
            return true;
        }
        synchronized (this) {
            if (!this.f32351t) {
                C8763vf.m40736dt("DefaultDownloadCache", "ensureDownloadCacheSyncSuccess: waiting start!!!!");
                try {
                    wait(5000L);
                } catch (InterruptedException e) {
                    C8826qa.m41139vf(e);
                }
                C8763vf.m40736dt("DefaultDownloadCache", "ensureDownloadCacheSyncSuccess: waiting end!!!!");
            }
        }
        return this.f32351t;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public boolean mo32693dt() {
        return this.f32351t;
    }

    /* JADX INFO: renamed from: y */
    public void m32723y() {
        this.f32353w.sendMessageDelayed(this.f32353w.obtainMessage(1), C8187vf.m37100t().m37119vf("task_resume_delay") ? 4000L : 1000L);
    }

    /* JADX INFO: renamed from: g */
    public void m32696g() {
        List<String> listMo42194vf;
        ArrayList arrayList;
        DownloadInfo downloadInfo;
        DownloadInfo downloadInfo2;
        if (this.f32351t) {
            if (this.f32349dt) {
                C8763vf.m40734a("DefaultDownloadCache", "resumeUnCompleteTask: has resumed, return!!!");
                return;
            }
            this.f32349dt = true;
            if (C7703w.m33548vf()) {
                InterfaceC9013l interfaceC9013lM42224e = C9018t.m42224e();
                if (interfaceC9013lM42224e != null) {
                    listMo42194vf = interfaceC9013lM42224e.mo42194vf();
                    arrayList = (listMo42194vf == null || listMo42194vf.isEmpty()) ? null : new ArrayList();
                } else {
                    listMo42194vf = null;
                    arrayList = null;
                }
                SparseArray sparseArray = new SparseArray();
                synchronized (this) {
                    try {
                        SparseArray<DownloadInfo> sparseArrayM32953vf = this.f32352vf.m32953vf();
                        for (int i = 0; i < sparseArrayM32953vf.size(); i++) {
                            int iKeyAt = sparseArrayM32953vf.keyAt(i);
                            if (iKeyAt != 0 && (downloadInfo2 = sparseArrayM32953vf.get(iKeyAt)) != null) {
                                sparseArray.put(iKeyAt, downloadInfo2);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (sparseArray.size() == 0) {
                    return;
                }
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    int iKeyAt2 = sparseArray.keyAt(i2);
                    if (iKeyAt2 != 0 && (downloadInfo = (DownloadInfo) sparseArray.get(iKeyAt2)) != null) {
                        int realStatus = downloadInfo.getRealStatus();
                        int statusAtDbInit = downloadInfo.getStatusAtDbInit();
                        if (statusAtDbInit > 0 && statusAtDbInit <= 11) {
                            C10873vf.m53043vf(C9018t.m42243mj(), downloadInfo, (BaseException) null, -5);
                        }
                        if (listMo42194vf != null && arrayList != null && downloadInfo.getMimeType() != null && listMo42194vf.contains(downloadInfo.getMimeType()) && (C8187vf.m37102vf(downloadInfo.getId()).m37110a("enable_notification_ui") >= 2 || realStatus != -2 || downloadInfo.isPauseReserveOnWifi())) {
                            downloadInfo.setDownloadFromReserveWifi(false);
                            arrayList.add(downloadInfo);
                        }
                    }
                }
                if (interfaceC9013lM42224e == null || arrayList == null || arrayList.isEmpty()) {
                    return;
                }
                interfaceC9013lM42224e.mo42195vf(arrayList, 1);
            }
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public DownloadInfo mo32683a(int i) {
        return this.f32352vf.mo32683a(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public List<DownloadInfo> mo32712vf(String str) {
        return this.f32352vf.mo32712vf(str);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public List<DownloadInfo> mo32686a(String str) {
        return this.f32352vf.mo32686a(str);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public List<DownloadInfo> mo32706t(String str) {
        return this.f32352vf.mo32706t(str);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public List<DownloadInfo> mo32691dt(String str) {
        return this.f32352vf.mo32691dt(str);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public List<DownloadInfo> mo32685a() {
        return this.f32352vf.mo32685a();
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public List<C9876a> mo32705t(int i) {
        return this.f32352vf.mo32705t(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public void mo32692dt(int i) {
        this.f32352vf.mo32692dt(i);
        if (C7703w.m33473a()) {
            InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(true);
            if (interfaceC9012juM32839vf != null) {
                interfaceC9012juM32839vf.mo32863lg(i);
                return;
            } else {
                this.f32348a.mo32692dt(i);
                return;
            }
        }
        this.f32348a.mo32692dt(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32717vf(C9876a c9876a) {
        synchronized (this.f32352vf) {
            this.f32352vf.mo32717vf(c9876a);
        }
        if (C7703w.m33473a()) {
            InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(true);
            if (interfaceC9012juM32839vf != null) {
                interfaceC9012juM32839vf.mo32891vf(c9876a);
                return;
            } else {
                this.f32348a.mo32717vf(c9876a);
                return;
            }
        }
        this.f32348a.mo32717vf(c9876a);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public void mo32689a(C9876a c9876a) {
        if (C7703w.m33473a()) {
            InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(true);
            if (interfaceC9012juM32839vf != null) {
                interfaceC9012juM32839vf.mo32891vf(c9876a);
                return;
            } else {
                this.f32348a.mo32717vf(c9876a);
                return;
            }
        }
        this.f32348a.mo32717vf(c9876a);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32715vf(int i, int i2, long j) {
        this.f32352vf.mo32715vf(i, i2, j);
        if (C7703w.m33473a()) {
            InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(true);
            if (interfaceC9012juM32839vf != null) {
                interfaceC9012juM32839vf.mo32880vf(i, i2, j);
                return;
            } else {
                this.f32348a.mo32715vf(i, i2, j);
                return;
            }
        }
        this.f32348a.mo32715vf(i, i2, j);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32714vf(int i, int i2, int i3, long j) {
        if (C7703w.m33473a()) {
            InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(true);
            if (interfaceC9012juM32839vf != null) {
                interfaceC9012juM32839vf.mo32879vf(i, i2, i3, j);
                return;
            } else {
                this.f32348a.mo32714vf(i, i2, i3, j);
                return;
            }
        }
        this.f32348a.mo32714vf(i, i2, i3, j);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32713vf(int i, int i2, int i3, int i4) {
        if (C7703w.m33473a()) {
            InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(true);
            if (interfaceC9012juM32839vf != null) {
                interfaceC9012juM32839vf.mo32878vf(i, i2, i3, i4);
                return;
            } else {
                this.f32348a.mo32713vf(i, i2, i3, i4);
                return;
            }
        }
        this.f32348a.mo32713vf(i, i2, i3, i4);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public DownloadInfo mo32709vf(int i, int i2) {
        DownloadInfo downloadInfoMo32709vf = this.f32352vf.mo32709vf(i, i2);
        m32679t(downloadInfoMo32709vf);
        return downloadInfoMo32709vf;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public boolean mo32719vf(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return false;
        }
        boolean zMo32719vf = this.f32352vf.mo32719vf(downloadInfo);
        m32679t(downloadInfo);
        return zMo32719vf;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: i */
    public boolean mo32699i(int i) {
        InterfaceC9012ju interfaceC9012juM32839vf;
        try {
            if (C7703w.m33473a() && (interfaceC9012juM32839vf = C7603l.m32839vf(true)) != null) {
                interfaceC9012juM32839vf.mo32856h(i);
            } else {
                this.f32348a.mo32699i(i);
            }
        } catch (SQLiteException e) {
            C8826qa.m41139vf(e);
        }
        return this.f32352vf.mo32699i(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: w */
    public boolean mo32721w(int i) {
        InterfaceC9012ju interfaceC9012juM32839vf;
        if (C7703w.m33473a() && (interfaceC9012juM32839vf = C7603l.m32839vf(true)) != null) {
            interfaceC9012juM32839vf.mo32866qa(i);
        } else {
            this.f32348a.mo32721w(i);
        }
        return this.f32352vf.mo32721w(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public void mo32707t() {
        try {
            this.f32352vf.mo32707t();
        } catch (SQLiteException e) {
            C8826qa.m41139vf(e);
        }
        if (C7703w.m33473a()) {
            InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(true);
            if (interfaceC9012juM32839vf != null) {
                interfaceC9012juM32839vf.mo32896w();
                return;
            } else {
                this.f32348a.mo32707t();
                return;
            }
        }
        this.f32348a.mo32707t();
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public DownloadInfo mo32711vf(int i, long j, String str, String str2) {
        DownloadInfo downloadInfoMo32711vf = this.f32352vf.mo32711vf(i, j, str, str2);
        m32679t(downloadInfoMo32711vf);
        return downloadInfoMo32711vf;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public DownloadInfo mo32710vf(int i, long j) {
        DownloadInfo downloadInfoMo32710vf = this.f32352vf.mo32710vf(i, j);
        m32682vf(downloadInfoMo32710vf, false);
        return downloadInfoMo32710vf;
    }

    /* JADX INFO: renamed from: t */
    private void m32679t(DownloadInfo downloadInfo) {
        m32682vf(downloadInfo, true);
    }

    /* JADX INFO: renamed from: vf */
    private void m32682vf(DownloadInfo downloadInfo, boolean z) {
        if (downloadInfo == null) {
            return;
        }
        if (!C7703w.m33473a()) {
            this.f32348a.mo32719vf(downloadInfo);
            return;
        }
        if (z) {
            InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(true);
            if (interfaceC9012juM32839vf != null) {
                interfaceC9012juM32839vf.mo32871t(downloadInfo);
            } else {
                this.f32348a.mo32719vf(downloadInfo);
            }
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public DownloadInfo mo32684a(int i, long j) {
        DownloadInfo downloadInfoMo32684a = this.f32352vf.mo32684a(i, j);
        mo32687a(i, (List<C9876a>) null);
        return downloadInfoMo32684a;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: y */
    public DownloadInfo mo32722y(int i) {
        DownloadInfo downloadInfoMo32722y = this.f32352vf.mo32722y(i);
        m32679t(downloadInfoMo32722y);
        return downloadInfoMo32722y;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public DownloadInfo mo32704t(int i, long j) {
        DownloadInfo downloadInfoMo32704t = this.f32352vf.mo32704t(i, j);
        mo32687a(i, (List<C9876a>) null);
        return downloadInfoMo32704t;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public DownloadInfo mo32690dt(int i, long j) {
        DownloadInfo downloadInfoMo32690dt = this.f32352vf.mo32690dt(i, j);
        mo32687a(i, (List<C9876a>) null);
        return downloadInfoMo32690dt;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: g */
    public DownloadInfo mo32695g(int i) {
        DownloadInfo downloadInfoMo32695g = this.f32352vf.mo32695g(i);
        m32679t(downloadInfoMo32695g);
        return downloadInfoMo32695g;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: fo */
    public DownloadInfo mo32694fo(int i) {
        DownloadInfo downloadInfoMo32694fo = this.f32352vf.mo32694fo(i);
        m32679t(downloadInfoMo32694fo);
        return downloadInfoMo32694fo;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public void mo32688a(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        this.f32352vf.mo32719vf(downloadInfo);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32716vf(int i, List<C9876a> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.f32352vf.mo32716vf(i, list);
        if (C7703w.m33508t()) {
            this.f32348a.mo32687a(i, list);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public void mo32687a(int i, List<C9876a> list) {
        try {
            mo32719vf(this.f32352vf.mo32683a(i));
            if (list == null) {
                list = this.f32352vf.mo32705t(i);
            }
            if (C7703w.m33473a()) {
                InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(true);
                if (interfaceC9012juM32839vf != null) {
                    interfaceC9012juM32839vf.mo32843a(i, list);
                    return;
                } else {
                    this.f32348a.mo32687a(i, list);
                    return;
                }
            }
            this.f32348a.mo32687a(i, list);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: h */
    public List<C10386g> mo32697h(int i) {
        List<C10386g> listMo32697h = this.f32352vf.mo32697h(i);
        return (listMo32697h == null || listMo32697h.size() == 0) ? this.f32348a.mo32697h(i) : listMo32697h;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: l */
    public Map<Long, C10386g> mo32701l(int i) {
        Map<Long, C10386g> mapMo32701l = this.f32352vf.mo32701l(i);
        if (mapMo32701l != null && !mapMo32701l.isEmpty()) {
            return mapMo32701l;
        }
        Map<Long, C10386g> mapMo32701l2 = this.f32348a.mo32701l(i);
        this.f32352vf.mo32718vf(i, mapMo32701l2);
        return mapMo32701l2;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public boolean mo32718vf(int i, Map<Long, C10386g> map) {
        this.f32352vf.mo32718vf(i, map);
        this.f32348a.mo32718vf(i, map);
        return false;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: ju */
    public void mo32700ju(int i) {
        this.f32352vf.mo32700ju(i);
        this.f32348a.mo32700ju(i);
    }
}
