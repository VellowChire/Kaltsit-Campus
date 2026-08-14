package com.byazt.p532mx;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.byazt.p340e.C7603l;
import com.byazt.p340e.DownloadHandleService;
import com.byazt.p356et.C7702vf;
import com.byazt.p356et.C7703w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p535n.IDownloadFileUriProvider;
import com.byazt.p535n.IDownloadListener;
import com.byazt.p535n.InterfaceC9061n;
import com.byazt.p535n.InterfaceC9074ww;
import com.byazt.p535n.InterfaceC9077yz;
import com.byazt.p535n.InterfaceC9078z;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p782y.C10873vf;
import com.byazt.p803z.EnumC11046w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mx.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 69, 71})
public class C9006dt {

    /* JADX INFO: renamed from: vf */
    public static volatile C9006dt f40020vf;

    /* JADX INFO: renamed from: a */
    public volatile SparseArray<Boolean> f40021a = new SparseArray<>();

    /* JADX INFO: renamed from: t */
    public Handler f40023t = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: dt */
    public volatile List<InterfaceC9077yz> f40022dt = new ArrayList();

    /* JADX INFO: renamed from: vf */
    public static C9006dt m42128vf() {
        if (f40020vf == null) {
            synchronized (C9006dt.class) {
                f40020vf = new C9006dt();
            }
        }
        return f40020vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m42168vf(InterfaceC9077yz interfaceC9077yz) {
        if (interfaceC9077yz == null || C7703w.m33508t()) {
            return;
        }
        C7603l.m32839vf(true);
        synchronized (this.f40022dt) {
            try {
                if (!this.f40022dt.contains(interfaceC9077yz)) {
                    this.f40022dt.add(interfaceC9077yz);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42136a(InterfaceC9077yz interfaceC9077yz) {
        if (interfaceC9077yz == null) {
            return;
        }
        synchronized (this.f40022dt) {
            try {
                if (this.f40022dt.contains(interfaceC9077yz)) {
                    this.f40022dt.remove(interfaceC9077yz);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42133a() {
        synchronized (this.f40022dt) {
            try {
                Iterator<InterfaceC9077yz> it = this.f40022dt.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42167vf(int i, boolean z) {
        m42135a(i, z);
        if (C9018t.m42225em() && !C7703w.m33508t() && C7603l.m32839vf(true).mo32864mj()) {
            C7603l.m32839vf(true).mo32869t(i, z);
        }
        if (C9018t.m42259t() || C7703w.m33508t() || C7703w.m33548vf()) {
            return;
        }
        try {
            Intent intent = new Intent(C9018t.m42238k(), (Class<?>) DownloadHandleService.class);
            intent.setAction("com.ss.android.downloader.action.PROCESS_NOTIFY");
            intent.putExtra("extra_download_id", i);
            C9018t.m42238k().startService(intent);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m42135a(int i, boolean z) {
        try {
            this.f40021a.put(i, z ? Boolean.TRUE : Boolean.FALSE);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m42160vf(int i) {
        if (!C9018t.m42225em()) {
            return -1;
        }
        if (!C7703w.m33508t() && C7603l.m32839vf(true).mo32864mj()) {
            return C7603l.m32839vf(true).mo32861ju(i);
        }
        return m42130a(i);
    }

    /* JADX INFO: renamed from: a */
    public synchronized int m42130a(int i) {
        if (this.f40021a.get(i) == null) {
            return -1;
        }
        return this.f40021a.get(i).booleanValue() ? 1 : 0;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC9012ju m42156t(int i) {
        return C7603l.m32839vf(m42160vf(i) == 1 && !C7703w.m33508t());
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC9012ju m42127a(DownloadTask downloadTask) {
        DownloadInfo downloadInfo;
        List<C9876a> listMo32855g;
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return null;
        }
        boolean zIsNeedIndependentProcess = downloadInfo.isNeedIndependentProcess();
        if (C7703w.m33508t() || !C7703w.m33548vf()) {
            zIsNeedIndependentProcess = true;
        }
        int iM42160vf = m42160vf(downloadInfo.getId());
        if (iM42160vf >= 0 && iM42160vf != zIsNeedIndependentProcess) {
            try {
                if (iM42160vf == 1) {
                    if (C7703w.m33548vf()) {
                        C7603l.m32839vf(true).mo32876vf(downloadInfo.getId());
                        DownloadInfo downloadInfoMo32897y = C7603l.m32839vf(true).mo32897y(downloadInfo.getId());
                        if (downloadInfoMo32897y != null) {
                            C7603l.m32839vf(false).mo32845a(downloadInfoMo32897y);
                        }
                        if (downloadInfoMo32897y.getChunkCount() > 1 && (listMo32855g = C7603l.m32839vf(true).mo32855g(downloadInfo.getId())) != null) {
                            C7603l.m32839vf(false).mo32886vf(downloadInfo.getId(), C7703w.m33534vf(listMo32855g));
                        }
                    }
                } else if (C7703w.m33548vf()) {
                    C7603l.m32839vf(false).mo32876vf(downloadInfo.getId());
                    List<C9876a> listMo32855g2 = C7603l.m32839vf(false).mo32855g(downloadInfo.getId());
                    if (listMo32855g2 != null) {
                        C7603l.m32839vf(true).mo32886vf(downloadInfo.getId(), C7703w.m33534vf(listMo32855g2));
                    }
                } else {
                    downloadTask.setNeedDelayForCacheSync(true);
                    C7603l.m32839vf(true).mo32877vf(1, downloadInfo.getId());
                }
            } catch (Throwable unused) {
            }
        }
        m42167vf(downloadInfo.getId(), zIsNeedIndependentProcess);
        return C7603l.m32839vf(zIsNeedIndependentProcess);
    }

    /* JADX INFO: renamed from: dt */
    public void m42141dt(int i) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return;
        }
        interfaceC9012juM42156t.mo32876vf(i);
    }

    /* JADX INFO: renamed from: t */
    public void m42159t(int i, boolean z) {
        if (C7703w.m33548vf()) {
            if (C7702vf.m33461vf(8388608)) {
                InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(true);
                if (interfaceC9012juM32839vf != null) {
                    interfaceC9012juM32839vf.mo32887vf(i, z);
                }
                InterfaceC9012ju interfaceC9012juM32839vf2 = C7603l.m32839vf(false);
                if (interfaceC9012juM32839vf2 != null) {
                    interfaceC9012juM32839vf2.mo32887vf(i, z);
                    return;
                }
                return;
            }
            InterfaceC9012ju interfaceC9012juM32839vf3 = C7603l.m32839vf(false);
            if (interfaceC9012juM32839vf3 != null) {
                interfaceC9012juM32839vf3.mo32887vf(i, z);
            }
            InterfaceC9012ju interfaceC9012juM32839vf4 = C7603l.m32839vf(true);
            if (interfaceC9012juM32839vf4 != null) {
                interfaceC9012juM32839vf4.mo32887vf(i, z);
                return;
            }
            return;
        }
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t != null) {
            interfaceC9012juM42156t.mo32887vf(i, z);
        }
        C7603l.m32839vf(true).mo32877vf(2, i);
    }

    /* JADX INFO: renamed from: i */
    public boolean m42149i(int i) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return false;
        }
        return interfaceC9012juM42156t.mo32849a(i);
    }

    /* JADX INFO: renamed from: w */
    public void m42173w(int i) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return;
        }
        interfaceC9012juM42156t.mo32868t(i);
    }

    /* JADX INFO: renamed from: mj */
    public void m42154mj(int i) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return;
        }
        interfaceC9012juM42156t.mo32853dt(i);
    }

    /* JADX INFO: renamed from: t */
    public void m42158t() {
        InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(false);
        if (interfaceC9012juM32839vf != null) {
            interfaceC9012juM32839vf.mo32875vf();
        }
        InterfaceC9012ju interfaceC9012juM32839vf2 = C7603l.m32839vf(true);
        if (interfaceC9012juM32839vf2 != null) {
            interfaceC9012juM32839vf2.mo32875vf();
        }
    }

    /* JADX INFO: renamed from: y */
    public long m42175y(int i) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return 0L;
        }
        return interfaceC9012juM42156t.mo32857i(i);
    }

    /* JADX INFO: renamed from: g */
    public int m42145g(int i) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return 0;
        }
        return interfaceC9012juM42156t.mo32895w(i);
    }

    /* JADX INFO: renamed from: fo */
    public boolean m42144fo(int i) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return false;
        }
        return interfaceC9012juM42156t.mo32865mj(i);
    }

    /* JADX INFO: renamed from: z */
    public DownloadInfo m42176z(int i) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return null;
        }
        return interfaceC9012juM42156t.mo32897y(i);
    }

    /* JADX INFO: renamed from: vf */
    public int m42161vf(String str, String str2) {
        return C9018t.m42263vf(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public DownloadInfo m42131a(String str, String str2) {
        int iM42161vf = m42161vf(str, str2);
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(iM42161vf);
        if (interfaceC9012juM42156t == null) {
            return null;
        }
        return interfaceC9012juM42156t.mo32897y(iM42161vf);
    }

    /* JADX INFO: renamed from: vf */
    public List<DownloadInfo> m42162vf(String str) {
        List<DownloadInfo> listMo32874vf = C7603l.m32839vf(false).mo32874vf(str);
        List<DownloadInfo> listMo32874vf2 = C7603l.m32839vf(true).mo32874vf(str);
        if (listMo32874vf == null && listMo32874vf2 == null) {
            return null;
        }
        if (listMo32874vf == null || listMo32874vf2 == null) {
            return listMo32874vf != null ? listMo32874vf : listMo32874vf2;
        }
        ArrayList arrayList = new ArrayList(listMo32874vf);
        arrayList.addAll(listMo32874vf2);
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC9074ww m42152l(int i) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return null;
        }
        return interfaceC9012juM42156t.mo32850cz(i);
    }

    /* JADX INFO: renamed from: ju */
    public InterfaceC9061n m42151ju(int i) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return null;
        }
        return interfaceC9012juM42156t.mo32860jq(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m42166vf(int i, InterfaceC9074ww interfaceC9074ww) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return;
        }
        interfaceC9012juM42156t.mo32885vf(i, interfaceC9074ww);
    }

    /* JADX INFO: renamed from: a */
    public List<DownloadInfo> m42132a(String str) {
        SparseArray<DownloadInfo> sparseArray = new SparseArray<>();
        InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(false);
        List<DownloadInfo> listMo32841a = interfaceC9012juM32839vf != null ? interfaceC9012juM32839vf.mo32841a(str) : null;
        InterfaceC9012ju interfaceC9012juM32839vf2 = C7603l.m32839vf(true);
        return m42129vf(listMo32841a, interfaceC9012juM32839vf2 != null ? interfaceC9012juM32839vf2.mo32841a(str) : null, sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    private List<DownloadInfo> m42129vf(List<DownloadInfo> list, List<DownloadInfo> list2, SparseArray<DownloadInfo> sparseArray) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (DownloadInfo downloadInfo : list) {
                if (downloadInfo != null && sparseArray.get(downloadInfo.getId()) == null) {
                    sparseArray.put(downloadInfo.getId(), downloadInfo);
                }
            }
        }
        if (list2 != null) {
            for (DownloadInfo downloadInfo2 : list2) {
                if (downloadInfo2 != null && sparseArray.get(downloadInfo2.getId()) == null) {
                    sparseArray.put(downloadInfo2.getId(), downloadInfo2);
                }
            }
        }
        for (int i = 0; i < sparseArray.size(); i++) {
            arrayList.add(sparseArray.get(sparseArray.keyAt(i)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    public List<DownloadInfo> m42157t(String str) {
        SparseArray<DownloadInfo> sparseArray = new SparseArray<>();
        InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(false);
        List<DownloadInfo> listMo32867t = interfaceC9012juM32839vf != null ? interfaceC9012juM32839vf.mo32867t(str) : null;
        InterfaceC9012ju interfaceC9012juM32839vf2 = C7603l.m32839vf(true);
        return m42129vf(listMo32867t, interfaceC9012juM32839vf2 != null ? interfaceC9012juM32839vf2.mo32867t(str) : null, sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void m42171vf(List<String> list) {
        InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(false);
        if (interfaceC9012juM32839vf != null) {
            interfaceC9012juM32839vf.mo32892vf(list);
        }
        InterfaceC9012ju interfaceC9012juM32839vf2 = C7603l.m32839vf(true);
        if (interfaceC9012juM32839vf2 != null) {
            interfaceC9012juM32839vf2.mo32892vf(list);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42138a(List<String> list) {
        InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(false);
        if (interfaceC9012juM32839vf != null) {
            interfaceC9012juM32839vf.mo32847a(list);
        }
        InterfaceC9012ju interfaceC9012juM32839vf2 = C7603l.m32839vf(true);
        if (interfaceC9012juM32839vf2 != null) {
            interfaceC9012juM32839vf2.mo32847a(list);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m42142dt(int i, boolean z) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return;
        }
        interfaceC9012juM42156t.mo32844a(i, z);
    }

    /* JADX INFO: renamed from: h */
    public void m42146h(int i) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return;
        }
        interfaceC9012juM42156t.mo32854fo(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m42164vf(int i, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return;
        }
        interfaceC9012juM42156t.mo32842a(i, iDownloadListener == null ? 0 : iDownloadListener.hashCode(), iDownloadListener, enumC11046w, z);
    }

    /* JADX INFO: renamed from: a */
    public void m42134a(int i, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return;
        }
        interfaceC9012juM42156t.mo32881vf(i, iDownloadListener.hashCode(), iDownloadListener, enumC11046w, z);
    }

    /* JADX INFO: renamed from: vf */
    public void m42165vf(int i, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z, boolean z2) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return;
        }
        interfaceC9012juM42156t.mo32882vf(i, iDownloadListener.hashCode(), iDownloadListener, enumC11046w, z, z2);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m42172vf(DownloadInfo downloadInfo) {
        InterfaceC9012ju interfaceC9012juM42156t;
        if (downloadInfo == null || (interfaceC9012juM42156t = m42156t(downloadInfo.getId())) == null) {
            return false;
        }
        return interfaceC9012juM42156t.mo32894vf(downloadInfo);
    }

    /* JADX INFO: renamed from: dt */
    public boolean m42143dt() {
        return C9018t.m42218bp();
    }

    /* JADX INFO: renamed from: dt */
    public List<DownloadInfo> m42140dt(String str) {
        SparseArray<DownloadInfo> sparseArray = new SparseArray<>();
        InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(false);
        List<DownloadInfo> listMo32852dt = interfaceC9012juM32839vf != null ? interfaceC9012juM32839vf.mo32852dt(str) : null;
        InterfaceC9012ju interfaceC9012juM32839vf2 = C7603l.m32839vf(true);
        return m42129vf(listMo32852dt, interfaceC9012juM32839vf2 != null ? interfaceC9012juM32839vf2.mo32852dt(str) : null, sparseArray);
    }

    /* JADX INFO: renamed from: i */
    public List<DownloadInfo> m42148i(String str) {
        SparseArray<DownloadInfo> sparseArray = new SparseArray<>();
        InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(false);
        List<DownloadInfo> listMo32858i = interfaceC9012juM32839vf != null ? interfaceC9012juM32839vf.mo32858i(str) : null;
        InterfaceC9012ju interfaceC9012juM32839vf2 = C7603l.m32839vf(true);
        return m42129vf(listMo32858i, interfaceC9012juM32839vf2 != null ? interfaceC9012juM32839vf2.mo32858i(str) : null, sparseArray);
    }

    /* JADX INFO: renamed from: i */
    public List<DownloadInfo> m42147i() {
        SparseArray<DownloadInfo> sparseArray = new SparseArray<>();
        InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(false);
        List<DownloadInfo> listMo32851dt = interfaceC9012juM32839vf != null ? interfaceC9012juM32839vf.mo32851dt() : null;
        InterfaceC9012ju interfaceC9012juM32839vf2 = C7603l.m32839vf(true);
        return m42129vf(listMo32851dt, interfaceC9012juM32839vf2 != null ? interfaceC9012juM32839vf2.mo32851dt() : null, sparseArray);
    }

    /* JADX INFO: renamed from: vf */
    public void m42170vf(final DownloadTask downloadTask) {
        final InterfaceC9012ju interfaceC9012juM42127a = m42127a(downloadTask);
        if (interfaceC9012juM42127a == null) {
            if (downloadTask != null) {
                C10873vf.m53040vf(downloadTask.getMonitorDepend(), downloadTask.getDownloadInfo(), new BaseException(1003, "tryDownload but getDownloadHandler failed"), downloadTask.getDownloadInfo() != null ? downloadTask.getDownloadInfo().getStatus() : 0);
            }
        } else if (downloadTask.isNeedDelayForCacheSync()) {
            this.f40023t.postDelayed(new Runnable() { // from class: com.byazt.mx.dt.1
                @Override // java.lang.Runnable
                public void run() {
                    interfaceC9012juM42127a.mo32890vf(downloadTask);
                }
            }, 500L);
        } else {
            interfaceC9012juM42127a.mo32890vf(downloadTask);
        }
    }

    /* JADX INFO: renamed from: lg */
    public boolean m42153lg(int i) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return false;
        }
        return interfaceC9012juM42156t.mo32862l(i);
    }

    /* JADX INFO: renamed from: qa */
    public void m42155qa(int i) {
        InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(false);
        if (interfaceC9012juM32839vf != null) {
            interfaceC9012juM32839vf.mo32899z(i);
        }
        InterfaceC9012ju interfaceC9012juM32839vf2 = C7603l.m32839vf(true);
        if (interfaceC9012juM32839vf2 != null) {
            interfaceC9012juM32839vf2.mo32899z(i);
        }
    }

    /* JADX INFO: renamed from: cz */
    public void m42139cz(int i) {
        if (i == 0) {
            return;
        }
        m42135a(i, true);
        InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(true);
        if (interfaceC9012juM32839vf == null) {
            return;
        }
        interfaceC9012juM32839vf.startService();
    }

    /* JADX INFO: renamed from: vf */
    public void m42169vf(InterfaceC9078z interfaceC9078z) {
        C9018t.m42285vf(interfaceC9078z);
    }

    /* JADX INFO: renamed from: a */
    public void m42137a(InterfaceC9078z interfaceC9078z) {
        C9018t.m42211a(interfaceC9078z);
    }

    /* JADX INFO: renamed from: w */
    public boolean m42174w() {
        InterfaceC9012ju interfaceC9012juM32839vf = C7603l.m32839vf(false);
        if (interfaceC9012juM32839vf != null) {
            return interfaceC9012juM32839vf.mo32859i();
        }
        return false;
    }

    /* JADX INFO: renamed from: jq */
    public IDownloadFileUriProvider m42150jq(int i) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return null;
        }
        return interfaceC9012juM42156t.mo32872tn(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m42163vf(int i, long j) {
        InterfaceC9012ju interfaceC9012juM42156t = m42156t(i);
        if (interfaceC9012juM42156t == null) {
            return;
        }
        interfaceC9012juM42156t.mo32883vf(i, j);
    }
}
