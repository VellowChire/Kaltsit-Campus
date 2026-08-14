package com.byazt.p692u;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.byazt.p356et.C7703w;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.InterfaceC9003c;
import com.byazt.p532mx.SqlDownloadCacheService;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p692u.InterfaceC10189a;
import com.byazt.p692u.InterfaceC10193t;
import com.byazt.p734w.C10386g;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.u.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_SUB_RETRY_TIMES, 80})
public class ServiceConnectionC10195w implements ServiceConnection, InterfaceC9003c {

    /* JADX INFO: renamed from: a */
    public static boolean f46105a;

    /* JADX INFO: renamed from: dt */
    public static long f46106dt;

    /* JADX INFO: renamed from: t */
    public static int f46107t;

    /* JADX INFO: renamed from: g */
    public Future<?> f46109g;

    /* JADX INFO: renamed from: mj */
    public C9018t.vf.InterfaceC26017vf f46111mj;

    /* JADX INFO: renamed from: vf */
    @Nullable
    public InterfaceC10193t f46112vf;

    /* JADX INFO: renamed from: i */
    public Handler f46110i = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: w */
    public InterfaceC10189a f46113w = null;

    /* JADX INFO: renamed from: y */
    public Runnable f46114y = new Runnable() { // from class: com.byazt.u.w.1
        @Override // java.lang.Runnable
        public void run() {
            if (ServiceConnectionC10195w.f46105a || ServiceConnectionC10195w.this.f46111mj == null) {
                return;
            }
            ServiceConnectionC10195w.this.f46111mj.mo32725vf();
        }
    };

    /* JADX INFO: renamed from: fo */
    public CountDownLatch f46108fo = new CountDownLatch(1);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public boolean m49801mj() {
        return false;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: ju */
    public void mo32700ju(int i) {
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: l */
    public Map<Long, C10386g> mo32701l(int i) {
        return null;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public ArrayList<C10386g> mo32697h(int i) {
        return null;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public boolean mo32718vf(int i, Map<Long, C10386g> map) {
        return false;
    }

    public ServiceConnectionC10195w() {
        SqlDownloadCacheService.m42119vf(C9018t.m42238k(), this);
    }

    /* JADX INFO: renamed from: vf */
    public void m49810vf(C9018t.vf.InterfaceC26017vf interfaceC26017vf) {
        this.f46111mj = interfaceC26017vf;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        f46105a = true;
        this.f46110i.removeCallbacks(this.f46114y);
        try {
            this.f46112vf = InterfaceC10193t.vf.m49794vf(iBinder);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        this.f46109g = C9018t.m42239l().submit(new Runnable() { // from class: com.byazt.u.w.2
            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinder2;
                IBinder.DeathRecipient deathRecipient;
                synchronized (this) {
                    try {
                        try {
                            if (ServiceConnectionC10195w.this.f46113w != null && ServiceConnectionC10195w.this.f46112vf != null) {
                                ServiceConnectionC10195w.this.f46112vf.mo49787vf(ServiceConnectionC10195w.this.f46113w);
                            }
                            iBinder2 = iBinder;
                            deathRecipient = new IBinder.DeathRecipient() { // from class: com.byazt.u.w.2.1
                                @Override // android.os.IBinder.DeathRecipient
                                public void binderDied() {
                                    boolean unused = ServiceConnectionC10195w.f46105a = false;
                                    if (ServiceConnectionC10195w.this.m49801mj() || ServiceConnectionC10195w.this.f46111mj == null) {
                                        return;
                                    }
                                    ServiceConnectionC10195w.this.f46110i.postDelayed(ServiceConnectionC10195w.this.f46114y, 2000L);
                                }
                            };
                        } catch (Throwable th2) {
                            try {
                                C8763vf.m40735a("SqlDownloadCacheAidlWra", "onServiceConnected fail", th2);
                                if (ServiceConnectionC10195w.this.f46111mj != null) {
                                    ServiceConnectionC10195w.this.f46111mj.mo32725vf();
                                }
                                ServiceConnectionC10195w.this.f46108fo.countDown();
                                iBinder2 = iBinder;
                                deathRecipient = new IBinder.DeathRecipient() { // from class: com.byazt.u.w.2.1
                                    @Override // android.os.IBinder.DeathRecipient
                                    public void binderDied() {
                                        boolean unused = ServiceConnectionC10195w.f46105a = false;
                                        if (ServiceConnectionC10195w.this.m49801mj() || ServiceConnectionC10195w.this.f46111mj == null) {
                                            return;
                                        }
                                        ServiceConnectionC10195w.this.f46110i.postDelayed(ServiceConnectionC10195w.this.f46114y, 2000L);
                                    }
                                };
                            } finally {
                                ServiceConnectionC10195w.this.f46108fo.countDown();
                                try {
                                    iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.byazt.u.w.2.1
                                        @Override // android.os.IBinder.DeathRecipient
                                        public void binderDied() {
                                            boolean unused = ServiceConnectionC10195w.f46105a = false;
                                            if (ServiceConnectionC10195w.this.m49801mj() || ServiceConnectionC10195w.this.f46111mj == null) {
                                                return;
                                            }
                                            ServiceConnectionC10195w.this.f46110i.postDelayed(ServiceConnectionC10195w.this.f46114y, 2000L);
                                        }
                                    }, 0);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                        iBinder2.linkToDeath(deathRecipient, 0);
                    } catch (Throwable unused2) {
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f46112vf = null;
        f46105a = false;
    }

    /* JADX INFO: renamed from: com.byazt.u.w$3, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_SUB_RETRY_TIMES, 26})
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SqlDownloadCacheService.m42119vf(C9018t.m42238k(), ServiceConnectionC10195w.this);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9003c
    /* JADX INFO: renamed from: vf */
    public void mo42120vf(final SparseArray<DownloadInfo> sparseArray, final SparseArray<List<C9876a>> sparseArray2, final InterfaceC10190dt interfaceC10190dt) {
        C9018t.m42239l().submit(new Runnable() { // from class: com.byazt.u.w.4
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                InterfaceC10190dt interfaceC10190dt2;
                Future future;
                ServiceConnectionC10195w.this.m49811vf(new InterfaceC10189a.vf() { // from class: com.byazt.u.w.4.1
                    @Override // com.byazt.p692u.InterfaceC10189a
                    /* JADX INFO: renamed from: vf */
                    public void mo49749vf(Map map, Map map2) {
                        C7703w.m33538vf(sparseArray, map);
                        C7703w.m33538vf(sparseArray2, map2);
                        interfaceC10190dt.mo32726vf();
                        ServiceConnectionC10195w.this.m49811vf((InterfaceC10189a) null);
                    }
                });
                try {
                    z = !ServiceConnectionC10195w.this.f46108fo.await(5000L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                    z = false;
                }
                if (z && (future = ServiceConnectionC10195w.this.f46109g) != null) {
                    future.cancel(true);
                }
                ServiceConnectionC10195w.this.m49809vf();
                if (!z || (interfaceC10190dt2 = interfaceC10190dt) == null) {
                    return;
                }
                interfaceC10190dt2.mo32726vf();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m49811vf(InterfaceC10189a interfaceC10189a) {
        synchronized (this) {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                try {
                    interfaceC10193t.mo49787vf(interfaceC10189a);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            } else {
                this.f46113w = interfaceC10189a;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m49809vf() {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                interfaceC10193t.mo49785vf();
            }
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public DownloadInfo mo32683a(int i) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32683a(i);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public List<DownloadInfo> mo32712vf(String str) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32712vf(str);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public List<DownloadInfo> mo32686a(String str) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32686a(str);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public List<DownloadInfo> mo32706t(String str) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32706t(str);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public List<DownloadInfo> mo32691dt(String str) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32691dt(str);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public List<DownloadInfo> mo32685a() {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32685a();
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public List<C9876a> mo32705t(int i) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32705t(i);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public void mo32692dt(int i) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                interfaceC10193t.mo32692dt(i);
            }
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32717vf(C9876a c9876a) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                interfaceC10193t.mo32717vf(c9876a);
            }
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public void mo32689a(C9876a c9876a) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                interfaceC10193t.mo32689a(c9876a);
            }
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32715vf(int i, int i2, long j) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                interfaceC10193t.mo32715vf(i, i2, j);
            }
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32714vf(int i, int i2, int i3, long j) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                interfaceC10193t.mo32714vf(i, i2, i3, j);
            }
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32713vf(int i, int i2, int i3, int i4) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                interfaceC10193t.mo32713vf(i, i2, i3, i4);
            }
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public DownloadInfo mo32709vf(int i, int i2) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32709vf(i, i2);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public boolean mo32719vf(DownloadInfo downloadInfo) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32719vf(downloadInfo);
            }
            return false;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: i */
    public boolean mo32699i(int i) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32699i(i);
            }
            return false;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: w */
    public boolean mo32721w(int i) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32721w(i);
            }
            return false;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public void mo32707t() {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                interfaceC10193t.mo32707t();
            }
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: mj */
    public DownloadInfo mo32702mj(int i) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32702mj(i);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public DownloadInfo mo32711vf(int i, long j, String str, String str2) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32711vf(i, j, str, str2);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public DownloadInfo mo32710vf(int i, long j) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32710vf(i, j);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public DownloadInfo mo32684a(int i, long j) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32684a(i, j);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: y */
    public DownloadInfo mo32722y(int i) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32722y(i);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public DownloadInfo mo32704t(int i, long j) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32704t(i, j);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public DownloadInfo mo32690dt(int i, long j) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32690dt(i, j);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: g */
    public DownloadInfo mo32695g(int i) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32695g(i);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: fo */
    public DownloadInfo mo32694fo(int i) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32694fo(i);
            }
            return null;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public boolean mo32693dt() {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32693dt();
            }
            return false;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: i */
    public boolean mo32698i() {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                return interfaceC10193t.mo32698i();
            }
            return false;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public void mo32688a(DownloadInfo downloadInfo) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                interfaceC10193t.mo32688a(downloadInfo);
            }
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32716vf(int i, List<C9876a> list) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                interfaceC10193t.mo32716vf(i, list);
            }
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public void mo32687a(int i, List<C9876a> list) {
        try {
            InterfaceC10193t interfaceC10193t = this.f46112vf;
            if (interfaceC10193t != null) {
                interfaceC10193t.mo32687a(i, list);
            }
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
        }
    }
}
