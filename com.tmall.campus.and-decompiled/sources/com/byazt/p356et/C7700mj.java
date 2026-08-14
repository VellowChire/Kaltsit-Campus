package com.byazt.p356et;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.InterfaceC9019tn;
import com.byazt.p532mx.InterfaceC9022y;
import com.byazt.p535n.AbstractC9069t;
import com.byazt.p535n.IDownloadFileUriProvider;
import com.byazt.p535n.IDownloadInterceptor;
import com.byazt.p535n.IDownloadListener;
import com.byazt.p535n.InterfaceC9044c;
import com.byazt.p535n.InterfaceC9045cp;
import com.byazt.p535n.InterfaceC9046cz;
import com.byazt.p535n.InterfaceC9048e;
import com.byazt.p535n.InterfaceC9049fj;
import com.byazt.p535n.InterfaceC9050fo;
import com.byazt.p535n.InterfaceC9051g;
import com.byazt.p535n.InterfaceC9052gn;
import com.byazt.p535n.InterfaceC9053h;
import com.byazt.p535n.InterfaceC9054i;
import com.byazt.p535n.InterfaceC9055jq;
import com.byazt.p535n.InterfaceC9056ju;
import com.byazt.p535n.InterfaceC9057l;
import com.byazt.p535n.InterfaceC9058lg;
import com.byazt.p535n.InterfaceC9060mj;
import com.byazt.p535n.InterfaceC9061n;
import com.byazt.p535n.InterfaceC9062ot;
import com.byazt.p535n.InterfaceC9063p;
import com.byazt.p535n.InterfaceC9064po;
import com.byazt.p535n.InterfaceC9065pw;
import com.byazt.p535n.InterfaceC9066qa;
import com.byazt.p535n.InterfaceC9068s;
import com.byazt.p535n.InterfaceC9071tn;
import com.byazt.p535n.InterfaceC9073w;
import com.byazt.p535n.InterfaceC9074ww;
import com.byazt.p535n.InterfaceC9076y;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p645s.InterfaceC9880vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.EnumC11046w;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.et.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 581, 120})
public class C7700mj {

    /* JADX INFO: renamed from: vf */
    public static Handler f32781vf = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9880vf m33389vf(final DownloadTask downloadTask) {
        if (downloadTask == null) {
            return null;
        }
        return new InterfaceC9880vf.vf() { // from class: com.byazt.et.mj.1
            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: vf */
            public DownloadInfo mo33404vf() throws RemoteException {
                return downloadTask.getDownloadInfo();
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: a */
            public InterfaceC9054i mo33393a() throws RemoteException {
                return C7700mj.m33372vf(downloadTask.getChunkStrategy());
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: a */
            public InterfaceC9051g mo33392a(int i) throws RemoteException {
                return C7700mj.m33369vf(downloadTask.getSingleDownloadListener(C7703w.m33495i(i)), i != EnumC11046w.SUB.ordinal());
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: vf */
            public int mo33402vf(int i) throws RemoteException {
                return downloadTask.getDownloadListenerSize(C7703w.m33495i(i));
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC9051g mo33403vf(int i, int i2) throws RemoteException {
                return C7700mj.m33369vf(downloadTask.getDownloadListenerByIndex(C7703w.m33495i(i), i2), i != EnumC11046w.SUB.ordinal());
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: t */
            public InterfaceC9065pw mo33401t() throws RemoteException {
                return C7700mj.m33382vf(downloadTask.getNotificationEventListener());
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: dt */
            public InterfaceC9052gn mo33394dt() throws RemoteException {
                return C7700mj.m33370vf(downloadTask.getNotificationClickCallback());
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: i */
            public InterfaceC9076y mo33397i() throws RemoteException {
                return C7700mj.m33387vf(downloadTask.getInterceptor());
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: w */
            public InterfaceC9073w mo33405w() throws RemoteException {
                return C7700mj.m33385vf(downloadTask.getDepend());
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: fo */
            public InterfaceC9050fo mo33395fo() throws RemoteException {
                return C7700mj.m33368vf(downloadTask.getMonitorDepend());
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: mj */
            public InterfaceC9062ot mo33399mj() throws RemoteException {
                return C7700mj.m33379vf(downloadTask.getForbiddenHandler());
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: y */
            public InterfaceC9068s mo33406y() throws RemoteException {
                return C7700mj.m33384vf(downloadTask.getRetryDelayTimeCalculator());
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: g */
            public InterfaceC9066qa mo33396g() throws RemoteException {
                return C7700mj.m33383vf(downloadTask.getDiskSpaceHandler());
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: z */
            public InterfaceC9060mj mo33407z() throws RemoteException {
                return C7700mj.m33377vf(downloadTask.getFileUriProvider());
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: l */
            public int mo33398l() throws RemoteException {
                return downloadTask.getDownloadCompleteHandlers().size();
            }

            @Override // com.byazt.p645s.InterfaceC9880vf
            /* JADX INFO: renamed from: t */
            public InterfaceC9057l mo33400t(int i) throws RemoteException {
                return C7700mj.m33375vf(downloadTask.getDownloadCompleteHandlerByIndex(i));
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9051g m33369vf(final IDownloadListener iDownloadListener, final boolean z) {
        if (iDownloadListener == null) {
            return null;
        }
        return new InterfaceC9051g.vf() { // from class: com.byazt.et.mj.12
            @Override // com.byazt.p535n.InterfaceC9051g
            /* JADX INFO: renamed from: vf */
            public int mo33419vf() throws RemoteException {
                return iDownloadListener.hashCode();
            }

            @Override // com.byazt.p535n.InterfaceC9051g
            /* JADX INFO: renamed from: vf */
            public void mo33420vf(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    C7700mj.f32781vf.post(new Runnable() { // from class: com.byazt.et.mj.12.1
                        @Override // java.lang.Runnable
                        public void run() {
                            iDownloadListener.onPrepare(downloadInfo);
                        }
                    });
                } else {
                    iDownloadListener.onPrepare(downloadInfo);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9051g
            /* JADX INFO: renamed from: a */
            public void mo33411a(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    C7700mj.f32781vf.post(new Runnable() { // from class: com.byazt.et.mj.12.5
                        @Override // java.lang.Runnable
                        public void run() {
                            iDownloadListener.onStart(downloadInfo);
                        }
                    });
                } else {
                    iDownloadListener.onStart(downloadInfo);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9051g
            /* JADX INFO: renamed from: t */
            public void mo33417t(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    C7700mj.f32781vf.post(new Runnable() { // from class: com.byazt.et.mj.12.6
                        @Override // java.lang.Runnable
                        public void run() {
                            iDownloadListener.onProgress(downloadInfo);
                        }
                    });
                } else {
                    iDownloadListener.onProgress(downloadInfo);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9051g
            /* JADX INFO: renamed from: dt */
            public void mo33413dt(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    C7700mj.f32781vf.post(new Runnable() { // from class: com.byazt.et.mj.12.7
                        @Override // java.lang.Runnable
                        public void run() {
                            iDownloadListener.onPause(downloadInfo);
                        }
                    });
                } else {
                    iDownloadListener.onPause(downloadInfo);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9051g
            /* JADX INFO: renamed from: i */
            public void mo33415i(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    C7700mj.f32781vf.post(new Runnable() { // from class: com.byazt.et.mj.12.8
                        @Override // java.lang.Runnable
                        public void run() {
                            iDownloadListener.onSuccessed(downloadInfo);
                        }
                    });
                } else {
                    iDownloadListener.onSuccessed(downloadInfo);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9051g
            /* JADX INFO: renamed from: vf */
            public void mo33421vf(final DownloadInfo downloadInfo, final BaseException baseException) throws RemoteException {
                if (z) {
                    C7700mj.f32781vf.post(new Runnable() { // from class: com.byazt.et.mj.12.9
                        @Override // java.lang.Runnable
                        public void run() {
                            iDownloadListener.onFailed(downloadInfo, baseException);
                        }
                    });
                } else {
                    iDownloadListener.onFailed(downloadInfo, baseException);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9051g
            /* JADX INFO: renamed from: w */
            public void mo33422w(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    C7700mj.f32781vf.post(new Runnable() { // from class: com.byazt.et.mj.12.10
                        @Override // java.lang.Runnable
                        public void run() {
                            iDownloadListener.onCanceled(downloadInfo);
                        }
                    });
                } else {
                    iDownloadListener.onCanceled(downloadInfo);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9051g
            /* JADX INFO: renamed from: mj */
            public void mo33416mj(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    C7700mj.f32781vf.post(new Runnable() { // from class: com.byazt.et.mj.12.11
                        @Override // java.lang.Runnable
                        public void run() {
                            iDownloadListener.onFirstStart(downloadInfo);
                        }
                    });
                } else {
                    iDownloadListener.onFirstStart(downloadInfo);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9051g
            /* JADX INFO: renamed from: y */
            public void mo33423y(final DownloadInfo downloadInfo) throws RemoteException {
                if (z) {
                    C7700mj.f32781vf.post(new Runnable() { // from class: com.byazt.et.mj.12.12
                        @Override // java.lang.Runnable
                        public void run() {
                            iDownloadListener.onFirstSuccess(downloadInfo);
                        }
                    });
                } else {
                    iDownloadListener.onFirstSuccess(downloadInfo);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9051g
            /* JADX INFO: renamed from: a */
            public void mo33412a(final DownloadInfo downloadInfo, final BaseException baseException) throws RemoteException {
                if (z) {
                    C7700mj.f32781vf.post(new Runnable() { // from class: com.byazt.et.mj.12.2
                        @Override // java.lang.Runnable
                        public void run() {
                            iDownloadListener.onRetry(downloadInfo, baseException);
                        }
                    });
                } else {
                    iDownloadListener.onRetry(downloadInfo, baseException);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9051g
            /* JADX INFO: renamed from: t */
            public void mo33418t(final DownloadInfo downloadInfo, final BaseException baseException) throws RemoteException {
                if (z) {
                    C7700mj.f32781vf.post(new Runnable() { // from class: com.byazt.et.mj.12.3
                        @Override // java.lang.Runnable
                        public void run() {
                            iDownloadListener.onRetryDelay(downloadInfo, baseException);
                        }
                    });
                } else {
                    iDownloadListener.onRetryDelay(downloadInfo, baseException);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9051g
            /* JADX INFO: renamed from: g */
            public void mo33414g(final DownloadInfo downloadInfo) throws RemoteException {
                IDownloadListener iDownloadListener2 = iDownloadListener;
                if (iDownloadListener2 instanceof InterfaceC9071tn) {
                    if (z) {
                        C7700mj.f32781vf.post(new Runnable() { // from class: com.byazt.et.mj.12.4
                            @Override // java.lang.Runnable
                            public void run() {
                                ((InterfaceC9071tn) iDownloadListener).mo30894vf(downloadInfo);
                            }
                        });
                    } else {
                        ((InterfaceC9071tn) iDownloadListener2).mo30894vf(downloadInfo);
                    }
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9065pw m33382vf(final InterfaceC9074ww interfaceC9074ww) {
        if (interfaceC9074ww == null) {
            return null;
        }
        return new InterfaceC9065pw.vf() { // from class: com.byazt.et.mj.23
            @Override // com.byazt.p535n.InterfaceC9065pw
            /* JADX INFO: renamed from: vf */
            public void mo33436vf(int i, DownloadInfo downloadInfo, String str, String str2) throws RemoteException {
                interfaceC9074ww.mo33454vf(i, downloadInfo, str, str2);
            }

            @Override // com.byazt.p535n.InterfaceC9065pw
            /* JADX INFO: renamed from: vf */
            public boolean mo33437vf(boolean z) throws RemoteException {
                return interfaceC9074ww.mo33455vf(z);
            }

            @Override // com.byazt.p535n.InterfaceC9065pw
            /* JADX INFO: renamed from: vf */
            public String mo33435vf() throws RemoteException {
                return interfaceC9074ww.mo33453vf();
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9052gn m33370vf(final InterfaceC9061n interfaceC9061n) {
        if (interfaceC9061n == null) {
            return null;
        }
        return new InterfaceC9052gn.vf() { // from class: com.byazt.et.mj.26
            @Override // com.byazt.p535n.InterfaceC9052gn
            /* JADX INFO: renamed from: vf */
            public boolean mo33440vf(DownloadInfo downloadInfo) throws RemoteException {
                return interfaceC9061n.mo33410vf(downloadInfo);
            }

            @Override // com.byazt.p535n.InterfaceC9052gn
            /* JADX INFO: renamed from: a */
            public boolean mo33438a(DownloadInfo downloadInfo) throws RemoteException {
                return interfaceC9061n.mo33408a(downloadInfo);
            }

            @Override // com.byazt.p535n.InterfaceC9052gn
            /* JADX INFO: renamed from: t */
            public boolean mo33439t(DownloadInfo downloadInfo) throws RemoteException {
                return interfaceC9061n.mo33409t(downloadInfo);
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9068s m33384vf(final InterfaceC9019tn interfaceC9019tn) {
        if (interfaceC9019tn == null) {
            return null;
        }
        return new InterfaceC9068s.vf() { // from class: com.byazt.et.mj.27
            @Override // com.byazt.p535n.InterfaceC9068s
            /* JADX INFO: renamed from: vf */
            public long mo33441vf(int i, int i2) throws RemoteException {
                return interfaceC9019tn.mo32676vf(i, i2);
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9062ot m33379vf(final InterfaceC9063p interfaceC9063p) {
        if (interfaceC9063p == null) {
            return null;
        }
        return new InterfaceC9062ot.vf() { // from class: com.byazt.et.mj.28
            @Override // com.byazt.p535n.InterfaceC9062ot
            /* JADX INFO: renamed from: vf */
            public boolean mo33442vf(InterfaceC9044c interfaceC9044c) throws RemoteException {
                return interfaceC9063p.mo33428vf(C7700mj.m33364vf(interfaceC9044c));
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9060mj m33377vf(final IDownloadFileUriProvider iDownloadFileUriProvider) {
        if (iDownloadFileUriProvider == null) {
            return null;
        }
        return new InterfaceC9060mj.vf() { // from class: com.byazt.et.mj.29
            @Override // com.byazt.p535n.InterfaceC9060mj
            /* JADX INFO: renamed from: vf */
            public Uri mo33443vf(String str, String str2) throws RemoteException {
                return iDownloadFileUriProvider.getUriForFile(str, str2);
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9045cp m33364vf(final InterfaceC9044c interfaceC9044c) {
        if (interfaceC9044c == null) {
            return null;
        }
        return new InterfaceC9045cp() { // from class: com.byazt.et.mj.30
            @Override // com.byazt.p535n.InterfaceC9045cp
            /* JADX INFO: renamed from: vf */
            public void mo33445vf(List<String> list) {
                try {
                    interfaceC9044c.mo33429vf(list);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9045cp
            /* JADX INFO: renamed from: vf */
            public boolean mo33446vf() {
                try {
                    return interfaceC9044c.mo33430vf();
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return false;
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9066qa m33383vf(final InterfaceC9055jq interfaceC9055jq) {
        if (interfaceC9055jq == null) {
            return null;
        }
        return new InterfaceC9066qa.vf() { // from class: com.byazt.et.mj.31
            @Override // com.byazt.p535n.InterfaceC9066qa
            /* JADX INFO: renamed from: vf */
            public boolean mo33447vf(long j, long j2, InterfaceC9058lg interfaceC9058lg) throws RemoteException {
                return interfaceC9055jq.mo33432vf(j, j2, C7700mj.m33365vf(interfaceC9058lg));
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9046cz m33365vf(final InterfaceC9058lg interfaceC9058lg) {
        if (interfaceC9058lg == null) {
            return null;
        }
        return new InterfaceC9046cz() { // from class: com.byazt.et.mj.2
            @Override // com.byazt.p535n.InterfaceC9046cz
            /* JADX INFO: renamed from: vf */
            public void mo33433vf() {
                try {
                    interfaceC9058lg.mo33434vf();
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9073w m33385vf(final InterfaceC9053h interfaceC9053h) {
        if (interfaceC9053h == null) {
            return null;
        }
        return new InterfaceC9073w.vf() { // from class: com.byazt.et.mj.3
            @Override // com.byazt.p535n.InterfaceC9073w
            /* JADX INFO: renamed from: vf */
            public void mo33444vf(DownloadInfo downloadInfo, BaseException baseException, int i) throws RemoteException {
                interfaceC9053h.mo33424vf(downloadInfo, baseException, i);
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9050fo m33368vf(final InterfaceC9048e interfaceC9048e) {
        if (interfaceC9048e == null) {
            return null;
        }
        return new InterfaceC9050fo.vf() { // from class: com.byazt.et.mj.4
            @Override // com.byazt.p535n.InterfaceC9050fo
            /* JADX INFO: renamed from: vf */
            public void mo33450vf(String str) throws RemoteException {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    interfaceC9048e.mo33426vf(new JSONObject(str));
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9050fo
            /* JADX INFO: renamed from: vf */
            public String mo33449vf() throws RemoteException {
                return interfaceC9048e.mo33425a();
            }

            @Override // com.byazt.p535n.InterfaceC9050fo
            /* JADX INFO: renamed from: a */
            public int[] mo33448a() throws RemoteException {
                InterfaceC9048e interfaceC9048e2 = interfaceC9048e;
                if (interfaceC9048e2 instanceof AbstractC9069t) {
                    return ((AbstractC9069t) interfaceC9048e2).mo33427vf();
                }
                return null;
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9054i m33372vf(final InterfaceC9022y interfaceC9022y) {
        if (interfaceC9022y == null) {
            return null;
        }
        return new InterfaceC9054i.vf() { // from class: com.byazt.et.mj.5
            @Override // com.byazt.p535n.InterfaceC9054i
            /* JADX INFO: renamed from: vf */
            public int mo33451vf(long j) throws RemoteException {
                return interfaceC9022y.mo32909vf(j);
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9076y m33387vf(final IDownloadInterceptor iDownloadInterceptor) {
        if (iDownloadInterceptor == null) {
            return null;
        }
        return new InterfaceC9076y.vf() { // from class: com.byazt.et.mj.6
            @Override // com.byazt.p535n.InterfaceC9076y
            /* JADX INFO: renamed from: vf */
            public boolean mo33452vf() throws RemoteException {
                return iDownloadInterceptor.intercepte();
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static DownloadTask m33388vf(InterfaceC9880vf interfaceC9880vf) {
        if (interfaceC9880vf == null) {
            return null;
        }
        try {
            DownloadTask downloadTask = new DownloadTask(interfaceC9880vf.mo33404vf());
            downloadTask.chunkStategy(m33359vf(interfaceC9880vf.mo33393a())).notificationEventListener(m33386vf(interfaceC9880vf.mo33401t())).interceptor(m33361vf(interfaceC9880vf.mo33397i())).depend(m33371vf(interfaceC9880vf.mo33405w())).monitorDepend(m33366vf(interfaceC9880vf.mo33395fo())).forbiddenHandler(m33380vf(interfaceC9880vf.mo33399mj())).diskSpaceHandler(m33373vf(interfaceC9880vf.mo33396g())).fileUriProvider(m33360vf(interfaceC9880vf.mo33407z())).notificationClickCallback(m33378vf(interfaceC9880vf.mo33394dt())).retryDelayTimeCalculator(m33358vf(interfaceC9880vf.mo33406y()));
            EnumC11046w enumC11046w = EnumC11046w.MAIN;
            InterfaceC9051g interfaceC9051gMo33392a = interfaceC9880vf.mo33392a(enumC11046w.ordinal());
            if (interfaceC9051gMo33392a != null) {
                downloadTask.mainThreadListenerWithHashCode(interfaceC9051gMo33392a.hashCode(), m33362vf(interfaceC9051gMo33392a));
            }
            EnumC11046w enumC11046w2 = EnumC11046w.SUB;
            InterfaceC9051g interfaceC9051gMo33392a2 = interfaceC9880vf.mo33392a(enumC11046w2.ordinal());
            if (interfaceC9051gMo33392a2 != null) {
                downloadTask.subThreadListenerWithHashCode(interfaceC9051gMo33392a2.hashCode(), m33362vf(interfaceC9051gMo33392a2));
            }
            EnumC11046w enumC11046w3 = EnumC11046w.NOTIFICATION;
            InterfaceC9051g interfaceC9051gMo33392a3 = interfaceC9880vf.mo33392a(enumC11046w3.ordinal());
            if (interfaceC9051gMo33392a3 != null) {
                downloadTask.notificationListenerWithHashCode(interfaceC9051gMo33392a3.hashCode(), m33362vf(interfaceC9051gMo33392a3));
            }
            m33391vf(downloadTask, interfaceC9880vf, enumC11046w);
            m33391vf(downloadTask, interfaceC9880vf, enumC11046w2);
            m33391vf(downloadTask, interfaceC9880vf, enumC11046w3);
            m33390vf(downloadTask, interfaceC9880vf);
            return downloadTask;
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m33391vf(DownloadTask downloadTask, InterfaceC9880vf interfaceC9880vf, EnumC11046w enumC11046w) throws RemoteException {
        SparseArray<IDownloadListener> sparseArray = new SparseArray<>();
        for (int i = 0; i < interfaceC9880vf.mo33402vf(enumC11046w.ordinal()); i++) {
            InterfaceC9051g interfaceC9051gMo33403vf = interfaceC9880vf.mo33403vf(enumC11046w.ordinal(), i);
            if (interfaceC9051gMo33403vf != null) {
                sparseArray.put(interfaceC9051gMo33403vf.mo33419vf(), m33362vf(interfaceC9051gMo33403vf));
            }
        }
        downloadTask.setDownloadListeners(sparseArray, enumC11046w);
    }

    /* JADX INFO: renamed from: vf */
    private static void m33390vf(DownloadTask downloadTask, InterfaceC9880vf interfaceC9880vf) throws RemoteException {
        for (int i = 0; i < interfaceC9880vf.mo33398l(); i++) {
            InterfaceC9057l interfaceC9057lMo33400t = interfaceC9880vf.mo33400t(i);
            if (interfaceC9057lMo33400t != null) {
                downloadTask.addDownloadCompleteHandler(m33374vf(interfaceC9057lMo33400t));
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9074ww m33386vf(final InterfaceC9065pw interfaceC9065pw) {
        if (interfaceC9065pw == null) {
            return null;
        }
        return new InterfaceC9074ww() { // from class: com.byazt.et.mj.7
            @Override // com.byazt.p535n.InterfaceC9074ww
            /* JADX INFO: renamed from: vf */
            public void mo33454vf(int i, DownloadInfo downloadInfo, String str, String str2) {
                try {
                    interfaceC9065pw.mo33436vf(i, downloadInfo, str, str2);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9074ww
            /* JADX INFO: renamed from: vf */
            public boolean mo33455vf(boolean z) {
                try {
                    return interfaceC9065pw.mo33437vf(z);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return false;
                }
            }

            @Override // com.byazt.p535n.InterfaceC9074ww
            /* JADX INFO: renamed from: vf */
            public String mo33453vf() {
                try {
                    return interfaceC9065pw.mo33435vf();
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return null;
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9056ju m33374vf(final InterfaceC9057l interfaceC9057l) {
        if (interfaceC9057l == null) {
            return null;
        }
        return new InterfaceC9056ju() { // from class: com.byazt.et.mj.8
            @Override // com.byazt.p535n.InterfaceC9056ju
            /* JADX INFO: renamed from: vf */
            public void mo33457vf(DownloadInfo downloadInfo) throws BaseException {
                try {
                    interfaceC9057l.mo33459vf(downloadInfo);
                } catch (RemoteException e) {
                    throw new BaseException(1008, e);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9056ju
            /* JADX INFO: renamed from: a */
            public boolean mo33456a(DownloadInfo downloadInfo) {
                try {
                    return interfaceC9057l.mo33458a(downloadInfo);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return false;
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9057l m33375vf(final InterfaceC9056ju interfaceC9056ju) {
        if (interfaceC9056ju == null) {
            return null;
        }
        return new InterfaceC9057l.vf() { // from class: com.byazt.et.mj.9
            @Override // com.byazt.p535n.InterfaceC9057l
            /* JADX INFO: renamed from: vf */
            public void mo33459vf(DownloadInfo downloadInfo) throws RemoteException {
                try {
                    interfaceC9056ju.mo33457vf(downloadInfo);
                } catch (BaseException e) {
                    throw new IllegalArgumentException(e);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9057l
            /* JADX INFO: renamed from: a */
            public boolean mo33458a(DownloadInfo downloadInfo) throws RemoteException {
                return interfaceC9056ju.mo33456a(downloadInfo);
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9061n m33378vf(final InterfaceC9052gn interfaceC9052gn) {
        if (interfaceC9052gn == null) {
            return null;
        }
        return new InterfaceC9061n() { // from class: com.byazt.et.mj.10
            @Override // com.byazt.p535n.InterfaceC9061n
            /* JADX INFO: renamed from: vf */
            public boolean mo33410vf(DownloadInfo downloadInfo) {
                try {
                    return interfaceC9052gn.mo33440vf(downloadInfo);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return false;
                }
            }

            @Override // com.byazt.p535n.InterfaceC9061n
            /* JADX INFO: renamed from: a */
            public boolean mo33408a(DownloadInfo downloadInfo) {
                try {
                    return interfaceC9052gn.mo33438a(downloadInfo);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return false;
                }
            }

            @Override // com.byazt.p535n.InterfaceC9061n
            /* JADX INFO: renamed from: t */
            public boolean mo33409t(DownloadInfo downloadInfo) {
                try {
                    return interfaceC9052gn.mo33439t(downloadInfo);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return false;
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9022y m33359vf(final InterfaceC9054i interfaceC9054i) {
        if (interfaceC9054i == null) {
            return null;
        }
        return new InterfaceC9022y() { // from class: com.byazt.et.mj.11
            @Override // com.byazt.p532mx.InterfaceC9022y
            /* JADX INFO: renamed from: vf */
            public int mo32909vf(long j) {
                try {
                    return interfaceC9054i.mo33451vf(j);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return 0;
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9053h m33371vf(final InterfaceC9073w interfaceC9073w) {
        if (interfaceC9073w == null) {
            return null;
        }
        return new InterfaceC9053h() { // from class: com.byazt.et.mj.13
            @Override // com.byazt.p535n.InterfaceC9053h
            /* JADX INFO: renamed from: vf */
            public void mo33424vf(DownloadInfo downloadInfo, BaseException baseException, int i) {
                if (downloadInfo == null) {
                    return;
                }
                try {
                    interfaceC9073w.mo33444vf(downloadInfo, baseException, i);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9048e m33366vf(final InterfaceC9050fo interfaceC9050fo) {
        if (interfaceC9050fo == null) {
            return null;
        }
        return new AbstractC9069t() { // from class: com.byazt.et.mj.14
            @Override // com.byazt.p535n.InterfaceC9048e
            /* JADX INFO: renamed from: vf */
            public void mo33426vf(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                try {
                    interfaceC9050fo.mo33450vf(jSONObject.toString());
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.InterfaceC9048e
            /* JADX INFO: renamed from: a */
            public String mo33425a() {
                try {
                    return interfaceC9050fo.mo33449vf();
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return "";
                }
            }

            @Override // com.byazt.p535n.AbstractC9069t
            /* JADX INFO: renamed from: vf */
            public int[] mo33427vf() {
                try {
                    return interfaceC9050fo.mo33448a();
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return null;
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9063p m33380vf(final InterfaceC9062ot interfaceC9062ot) {
        if (interfaceC9062ot == null) {
            return null;
        }
        return new InterfaceC9063p() { // from class: com.byazt.et.mj.15
            @Override // com.byazt.p535n.InterfaceC9063p
            /* JADX INFO: renamed from: vf */
            public boolean mo33428vf(InterfaceC9045cp interfaceC9045cp) {
                try {
                    return interfaceC9062ot.mo33442vf(C7700mj.m33363vf(interfaceC9045cp));
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return false;
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9044c m33363vf(final InterfaceC9045cp interfaceC9045cp) {
        if (interfaceC9045cp == null) {
            return null;
        }
        return new InterfaceC9044c.vf() { // from class: com.byazt.et.mj.16
            @Override // com.byazt.p535n.InterfaceC9044c
            /* JADX INFO: renamed from: vf */
            public void mo33429vf(List<String> list) {
                interfaceC9045cp.mo33445vf(list);
            }

            @Override // com.byazt.p535n.InterfaceC9044c
            /* JADX INFO: renamed from: vf */
            public boolean mo33430vf() {
                return interfaceC9045cp.mo33446vf();
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9049fj m33367vf(final InterfaceC9064po interfaceC9064po) {
        if (interfaceC9064po == null) {
            return null;
        }
        return new InterfaceC9049fj.vf() { // from class: com.byazt.et.mj.17
            @Override // com.byazt.p535n.InterfaceC9049fj
            /* JADX INFO: renamed from: vf */
            public void mo33431vf(int i, int i2) {
                interfaceC9064po.mo32900vf(i, i2);
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9064po m33381vf(final InterfaceC9049fj interfaceC9049fj) {
        if (interfaceC9049fj == null) {
            return null;
        }
        return new InterfaceC9064po() { // from class: com.byazt.et.mj.18
            @Override // com.byazt.p535n.InterfaceC9064po
            /* JADX INFO: renamed from: vf */
            public void mo32900vf(int i, int i2) {
                try {
                    interfaceC9049fj.mo33431vf(i, i2);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9055jq m33373vf(final InterfaceC9066qa interfaceC9066qa) {
        if (interfaceC9066qa == null) {
            return null;
        }
        return new InterfaceC9055jq() { // from class: com.byazt.et.mj.19
            @Override // com.byazt.p535n.InterfaceC9055jq
            /* JADX INFO: renamed from: vf */
            public boolean mo33432vf(long j, long j2, InterfaceC9046cz interfaceC9046cz) {
                try {
                    return interfaceC9066qa.mo33447vf(j, j2, C7700mj.m33376vf(interfaceC9046cz));
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return false;
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9058lg m33376vf(final InterfaceC9046cz interfaceC9046cz) {
        if (interfaceC9046cz == null) {
            return null;
        }
        return new InterfaceC9058lg.vf() { // from class: com.byazt.et.mj.20
            @Override // com.byazt.p535n.InterfaceC9058lg
            /* JADX INFO: renamed from: vf */
            public void mo33434vf() throws RemoteException {
                interfaceC9046cz.mo33433vf();
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9019tn m33358vf(final InterfaceC9068s interfaceC9068s) {
        if (interfaceC9068s == null) {
            return null;
        }
        return new InterfaceC9019tn() { // from class: com.byazt.et.mj.21
            @Override // com.byazt.p532mx.InterfaceC9019tn
            /* JADX INFO: renamed from: vf */
            public long mo32676vf(int i, int i2) {
                try {
                    return interfaceC9068s.mo33441vf(i, i2);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return 0L;
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static IDownloadInterceptor m33361vf(final InterfaceC9076y interfaceC9076y) {
        if (interfaceC9076y == null) {
            return null;
        }
        return new IDownloadInterceptor() { // from class: com.byazt.et.mj.22
            @Override // com.byazt.p535n.IDownloadInterceptor
            public boolean intercepte() {
                try {
                    return interfaceC9076y.mo33452vf();
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return false;
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static IDownloadFileUriProvider m33360vf(final InterfaceC9060mj interfaceC9060mj) {
        if (interfaceC9060mj == null) {
            return null;
        }
        return new IDownloadFileUriProvider() { // from class: com.byazt.et.mj.24
            @Override // com.byazt.p535n.IDownloadFileUriProvider
            public Uri getUriForFile(String str, String str2) {
                try {
                    return interfaceC9060mj.mo33443vf(str, str2);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                    return null;
                }
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static IDownloadListener m33362vf(final InterfaceC9051g interfaceC9051g) {
        if (interfaceC9051g == null) {
            return null;
        }
        return new InterfaceC9071tn() { // from class: com.byazt.et.mj.25
            @Override // com.byazt.p535n.InterfaceC9071tn
            /* JADX INFO: renamed from: vf */
            public void mo30894vf(DownloadInfo downloadInfo) {
                try {
                    interfaceC9051g.mo33414g(downloadInfo);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.IDownloadListener
            public void onPrepare(DownloadInfo downloadInfo) {
                try {
                    interfaceC9051g.mo33420vf(downloadInfo);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.IDownloadListener
            public void onStart(DownloadInfo downloadInfo) {
                try {
                    interfaceC9051g.mo33411a(downloadInfo);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.IDownloadListener
            public void onProgress(DownloadInfo downloadInfo) {
                try {
                    interfaceC9051g.mo33417t(downloadInfo);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.IDownloadListener
            public void onPause(DownloadInfo downloadInfo) {
                try {
                    interfaceC9051g.mo33413dt(downloadInfo);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.IDownloadListener
            public void onSuccessed(DownloadInfo downloadInfo) {
                try {
                    interfaceC9051g.mo33415i(downloadInfo);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.IDownloadListener
            public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                try {
                    interfaceC9051g.mo33421vf(downloadInfo, baseException);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.IDownloadListener
            public void onCanceled(DownloadInfo downloadInfo) {
                try {
                    interfaceC9051g.mo33422w(downloadInfo);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.IDownloadListener
            public void onFirstStart(DownloadInfo downloadInfo) {
                try {
                    interfaceC9051g.mo33416mj(downloadInfo);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.IDownloadListener
            public void onFirstSuccess(DownloadInfo downloadInfo) {
                try {
                    interfaceC9051g.mo33423y(downloadInfo);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.IDownloadListener
            public void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                try {
                    interfaceC9051g.mo33412a(downloadInfo, baseException);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }

            @Override // com.byazt.p535n.IDownloadListener
            public void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                try {
                    interfaceC9051g.mo33418t(downloadInfo, baseException);
                } catch (RemoteException e) {
                    C8826qa.m41139vf(e);
                }
            }
        };
    }
}
