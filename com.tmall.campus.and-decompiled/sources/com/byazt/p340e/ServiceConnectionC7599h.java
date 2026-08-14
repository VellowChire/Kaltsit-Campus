package com.byazt.p340e;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.SparseArray;
import com.byazt.p356et.C7700mj;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.AbstractC9020vf;
import com.byazt.p532mx.C9006dt;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.CSJIndependentProcessDownloadService;
import com.byazt.p532mx.InterfaceC9008g;
import com.byazt.p532mx.InterfaceC9009h;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.e.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 417})
public class ServiceConnectionC7599h extends AbstractC9020vf implements ServiceConnection {

    /* JADX INFO: renamed from: i */
    public static final String f32360i = "h";

    /* JADX INFO: renamed from: mj */
    public InterfaceC9009h f32361mj;

    /* JADX INFO: renamed from: w */
    public InterfaceC9008g f32362w;

    /* JADX INFO: renamed from: y */
    public int f32363y = -1;

    @Override // com.byazt.p532mx.AbstractC9020vf
    public void startService(Context context, ServiceConnection serviceConnection) {
        try {
            C8763vf.m40734a(f32360i, "bindService");
            Intent intent = new Intent(context, (Class<?>) CSJIndependentProcessDownloadService.class);
            if (C7703w.m33548vf()) {
                intent.putExtra("fix_downloader_db_sigbus", C8187vf.m37100t().m37119vf("fix_sigbus_downloader_db"));
            }
            if (serviceConnection != null) {
                context.bindService(intent, serviceConnection, 1);
            }
            context.startService(intent);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.p532mx.AbstractC9020vf
    public void stopService(Context context, ServiceConnection serviceConnection) {
        C8763vf.m40734a(f32360i, "stopService");
        this.f40115a = false;
        Intent intent = new Intent(context, (Class<?>) CSJIndependentProcessDownloadService.class);
        if (serviceConnection != null) {
            context.unbindService(serviceConnection);
        }
        context.stopService(intent);
    }

    @Override // com.byazt.p532mx.AbstractC9020vf, com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: vf */
    public IBinder mo32731vf(Intent intent) {
        if (intent != null && intent.getBooleanExtra("fix_downloader_db_sigbus", false)) {
            C8826qa.m41121a(f32360i, "downloader process sync database on main process!");
            C8187vf.m37108vf("fix_sigbus_downloader_db", true);
        }
        C8763vf.m40734a(f32360i, "onBind IndependentDownloadBinder");
        return new BinderC7602ju();
    }

    @Override // com.byazt.p532mx.AbstractC9020vf, com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: a */
    public void mo32729a(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        String str = f32360i;
        StringBuilder sb = new StringBuilder("tryDownload aidlService == null:");
        sb.append(this.f32362w == null);
        C8763vf.m40734a(str, sb.toString());
        if (this.f32362w == null) {
            m42309vf(downloadTask);
            startService(C9018t.m42238k(), this);
            return;
        }
        m32728mj();
        try {
            this.f32362w.mo32831vf(C7700mj.m33389vf(downloadTask));
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: mj */
    private void m32728mj() {
        SparseArray<List<DownloadTask>> sparseArrayClone;
        try {
            synchronized (this.f40119vf) {
                sparseArrayClone = this.f40119vf.clone();
                this.f40119vf.clear();
            }
            if (sparseArrayClone == null || sparseArrayClone.size() <= 0 || C9018t.m42230gn() == null) {
                return;
            }
            for (int i = 0; i < sparseArrayClone.size(); i++) {
                List<DownloadTask> list = sparseArrayClone.get(sparseArrayClone.keyAt(i));
                if (list != null) {
                    Iterator<DownloadTask> it = list.iterator();
                    while (it.hasNext()) {
                        try {
                            this.f32362w.mo32831vf(C7700mj.m33389vf(it.next()));
                        } catch (RemoteException e) {
                            C8826qa.m41139vf(e);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C8763vf.m40735a(f32360i, "resumePendingTaskForIndependent failed", th);
        }
    }

    @Override // com.byazt.p532mx.AbstractC9020vf, com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: t */
    public void mo32730t(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        C9006dt.m42128vf().m42167vf(downloadTask.getDownloadId(), true);
        AbstractC7608vf abstractC7608vfM42230gn = C9018t.m42230gn();
        if (abstractC7608vfM42230gn != null) {
            abstractC7608vfM42230gn.m32944vf(downloadTask);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        String str = f32360i;
        C8763vf.m40734a(str, "onServiceConnected ");
        this.f32362w = InterfaceC9008g.vf.m42178vf(iBinder);
        InterfaceC9009h interfaceC9009h = this.f32361mj;
        if (interfaceC9009h != null) {
            interfaceC9009h.mo32888vf(iBinder);
        }
        StringBuilder sb = new StringBuilder("onServiceConnected aidlService!=null");
        sb.append(this.f32362w != null);
        sb.append(" pendingTasks.size:");
        sb.append(this.f40119vf.size());
        C8763vf.m40734a(str, sb.toString());
        if (this.f32362w != null) {
            C9006dt.m42128vf().m42133a();
            this.f40115a = true;
            this.f40116dt = false;
            int i = this.f32363y;
            if (i != -1) {
                try {
                    this.f32362w.mo32805l(i);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }
            if (this.f32362w != null) {
                m32728mj();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        C8763vf.m40734a(f32360i, "onServiceDisconnected ");
        this.f32362w = null;
        this.f40115a = false;
        InterfaceC9009h interfaceC9009h = this.f32361mj;
        if (interfaceC9009h != null) {
            interfaceC9009h.mo32898y();
        }
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        this.f32362w = null;
        InterfaceC9009h interfaceC9009h = this.f32361mj;
        if (interfaceC9009h != null) {
            interfaceC9009h.mo32898y();
        }
    }

    @Override // com.byazt.p532mx.AbstractC9020vf, com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: vf */
    public void mo32733vf(InterfaceC9009h interfaceC9009h) {
        this.f32361mj = interfaceC9009h;
    }

    @Override // com.byazt.p532mx.AbstractC9020vf, com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: vf */
    public void mo32732vf(int i) {
        InterfaceC9008g interfaceC9008g = this.f32362w;
        if (interfaceC9008g == null) {
            this.f32363y = i;
            return;
        }
        try {
            interfaceC9008g.mo32805l(i);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.AbstractC9020vf, com.byazt.p532mx.InterfaceC9014lg
    public void startService() {
        if (this.f32362w == null) {
            startService(C9018t.m42238k(), this);
        }
    }
}
