package com.byazt.p599q;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.byazt.p340e.C7601jq;
import com.byazt.p356et.C7703w;
import com.byazt.p402h.C8095vf;
import com.byazt.p425hx.C8187vf;
import com.byazt.p453j.AbstractC8488vf;
import com.byazt.p453j.C8487a;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p532mx.InterfaceC9011jq;
import com.byazt.p532mx.InterfaceC9013l;
import com.byazt.p620r.C9693dt;
import com.byazt.p620r.C9696t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10093y;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.q.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1423, 63})
public class C9545a implements InterfaceC9013l {

    /* JADX INFO: renamed from: a */
    public BroadcastReceiver f42864a;

    /* JADX INFO: renamed from: vf */
    public List<Integer> f42865vf;

    @Override // com.byazt.p532mx.InterfaceC9013l
    /* JADX INFO: renamed from: vf */
    public List<String> mo42194vf() {
        return C9696t.m46459t();
    }

    @Override // com.byazt.p532mx.InterfaceC9013l
    /* JADX INFO: renamed from: vf */
    public void mo42195vf(final List<DownloadInfo> list, final int i) {
        if (C7703w.m33483dt()) {
            C9018t.m42239l().execute(new Runnable() { // from class: com.byazt.q.a.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C9545a.this.m45761a(list, i);
                    } catch (Exception e) {
                        C8826qa.m41139vf(e);
                    }
                }
            });
        } else {
            m45761a(list, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45761a(List<DownloadInfo> list, int i) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C9693dt.m46296z();
        Context contextM42238k = C9018t.m42238k();
        if (contextM42238k == null) {
            return;
        }
        boolean zM33475a = C7703w.m33475a(contextM42238k);
        Iterator<DownloadInfo> it = list.iterator();
        while (it.hasNext()) {
            m45764vf(contextM42238k, it.next(), zM33475a, i);
        }
        List<Integer> list2 = this.f42865vf;
        if (list2 == null || list2.isEmpty() || this.f42864a != null) {
            return;
        }
        this.f42864a = new BroadcastReceiver() { // from class: com.byazt.q.a.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                final Context applicationContext = context.getApplicationContext();
                if (C7703w.m33475a(applicationContext)) {
                    C8763vf.m40734a("LaunchResume", "onReceive : wifi connected !!!");
                    C9018t.m42239l().execute(new Runnable() { // from class: com.byazt.q.a.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (C9545a.this.f42865vf != null && !C9545a.this.f42865vf.isEmpty()) {
                                    int size = C9545a.this.f42865vf.size();
                                    Integer[] numArr = new Integer[size];
                                    C9545a.this.f42865vf.toArray(numArr);
                                    C9545a.this.f42865vf.clear();
                                    for (int i2 = 0; i2 < size; i2++) {
                                        DownloadInfo downloadInfo = Downloader.getInstance(applicationContext).getDownloadInfo(numArr[i2].intValue());
                                        if (downloadInfo != null && (downloadInfo.getRealStatus() == -5 || (downloadInfo.getRealStatus() == -2 && downloadInfo.isPauseReserveOnWifi()))) {
                                            C9545a.this.m45764vf(applicationContext, downloadInfo, true, 2);
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                C8826qa.m41139vf(e);
                            }
                        }
                    });
                    try {
                        applicationContext.unregisterReceiver(C9545a.this.f42864a);
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                    }
                    C9545a.this.f42864a = null;
                }
            }
        };
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            contextM42238k.registerReceiver(this.f42864a, intentFilter);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            this.f42864a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0131  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m45764vf(Context context, DownloadInfo downloadInfo, boolean z, int i) {
        String str;
        boolean z2;
        boolean z3;
        InterfaceC10093y interfaceC10093yM46304h;
        if (downloadInfo == null || !downloadInfo.isShowNotification()) {
            return;
        }
        int realStatus = downloadInfo.getRealStatus();
        if (realStatus == -5 && ("application/ttpatch".equalsIgnoreCase(downloadInfo.getMimeType()) || !downloadInfo.isDownloaded())) {
            C8187vf c8187vfM37102vf = C8187vf.m37102vf(downloadInfo.getId());
            int iM37116vf = c8187vfM37102vf.m37116vf("failed_resume_max_count", 0);
            double dM37115vf = c8187vfM37102vf.m37115vf("failed_resume_max_hours", 72.0d);
            double dM37115vf2 = c8187vfM37102vf.m37115vf("failed_resume_min_hours", 12.0d);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (downloadInfo.getFailedResumeCount() < iM37116vf) {
                str = ", canShowNotification = ";
                if (jCurrentTimeMillis - downloadInfo.getLastDownloadTime() < dM37115vf * 3600000.0d && jCurrentTimeMillis - downloadInfo.getLastFailedResumeTime() > dM37115vf2 * 3600000.0d) {
                    z2 = true;
                }
                if (downloadInfo.isPauseReserveOnWifi() && z) {
                    z2 = true;
                }
                if (z2) {
                    boolean z4 = c8187vfM37102vf.m37116vf("failed_resume_need_wifi", 1) == 1;
                    boolean z5 = c8187vfM37102vf.m37116vf("failed_resume_need_wait_wifi", 0) == 1;
                    if (z || !z4 || !z5) {
                        C9696t.m46480vf(downloadInfo, true, z4);
                        downloadInfo.setLastFailedResumeTime(jCurrentTimeMillis);
                        downloadInfo.setFailedResumeCount(downloadInfo.getFailedResumeCount() + 1);
                        downloadInfo.updateSpData();
                        if (downloadInfo.isPauseReserveOnWifi() && z) {
                            downloadInfo.setDownloadFromReserveWifi(true);
                            InterfaceC9011jq interfaceC9011jqM46308lg = C9693dt.m46296z().m46308lg();
                            if (interfaceC9011jqM46308lg != null) {
                                interfaceC9011jqM46308lg.mo30717vf(downloadInfo, 5, i);
                            }
                        }
                        z3 = true;
                    } else {
                        if (this.f42865vf == null) {
                            this.f42865vf = new ArrayList();
                        }
                        int id = downloadInfo.getId();
                        if (!this.f42865vf.contains(Integer.valueOf(id))) {
                            this.f42865vf.add(Integer.valueOf(id));
                        }
                        downloadInfo.setOnlyWifi(true);
                        C7601jq.m32755vf().m32771vf(downloadInfo);
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                C8763vf.m40739t("LaunchResume", "launchResume, name = " + downloadInfo.getTitle() + str + z2 + ", downloadResumed = " + z3);
                interfaceC10093yM46304h = C9693dt.m46296z().m46304h();
                if (interfaceC10093yM46304h == null) {
                    interfaceC10093yM46304h.mo47794vf(downloadInfo, z3);
                    return;
                }
                return;
            }
            str = ", canShowNotification = ";
            z2 = false;
            if (downloadInfo.isPauseReserveOnWifi()) {
                z2 = true;
            }
            if (z2) {
            }
            C8763vf.m40739t("LaunchResume", "launchResume, name = " + downloadInfo.getTitle() + str + z2 + ", downloadResumed = " + z3);
            interfaceC10093yM46304h = C9693dt.m46296z().m46304h();
            if (interfaceC10093yM46304h == null) {
            }
        } else {
            if (realStatus != -3 || !m45768vf(downloadInfo)) {
                if (realStatus == -2) {
                    if (downloadInfo.isPauseReserveOnWifi()) {
                        if (z) {
                            C9696t.m46480vf(downloadInfo, true, true);
                            downloadInfo.updateSpData();
                            downloadInfo.setDownloadFromReserveWifi(true);
                            InterfaceC10093y interfaceC10093yM46304h2 = C9693dt.m46296z().m46304h();
                            if (interfaceC10093yM46304h2 != null) {
                                interfaceC10093yM46304h2.mo47794vf(downloadInfo, true);
                            }
                            InterfaceC9011jq interfaceC9011jqM46308lg2 = C9693dt.m46296z().m46308lg();
                            if (interfaceC9011jqM46308lg2 != null) {
                                interfaceC9011jqM46308lg2.mo30717vf(downloadInfo, 5, i);
                                return;
                            }
                            return;
                        }
                        if (this.f42865vf == null) {
                            this.f42865vf = new ArrayList();
                        }
                        int id2 = downloadInfo.getId();
                        if (!this.f42865vf.contains(Integer.valueOf(id2))) {
                            this.f42865vf.add(Integer.valueOf(id2));
                        }
                        C7601jq.m32755vf().m32771vf(downloadInfo);
                    }
                    m45767vf(downloadInfo, context);
                    return;
                }
                return;
            }
            C8187vf c8187vfM37102vf2 = C8187vf.m37102vf(downloadInfo.getId());
            if (C9696t.m46482vf(context, downloadInfo)) {
                return;
            }
            int iM37116vf2 = c8187vfM37102vf2.m37116vf("uninstall_resume_max_count", 0);
            double dM37115vf3 = c8187vfM37102vf2.m37115vf("uninstall_resume_max_hours", 72.0d);
            double dM37115vf4 = c8187vfM37102vf2.m37115vf("uninstall_resume_min_hours", 12.0d);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            boolean z6 = downloadInfo.getUninstallResumeCount() < iM37116vf2 && ((double) (jCurrentTimeMillis2 - downloadInfo.getLastDownloadTime())) < dM37115vf3 * 3600000.0d && ((double) (jCurrentTimeMillis2 - downloadInfo.getLastUninstallResumeTime())) > dM37115vf4 * 3600000.0d;
            C8763vf.m40739t("LaunchResume", "uninstallResume, name = " + downloadInfo.getTitle() + ", canShowNotification = " + z6);
            if (z6) {
                AbstractC8488vf abstractC8488vfM38826i = C8487a.m38822vf().m38826i(downloadInfo.getId());
                if (abstractC8488vfM38826i == null) {
                    abstractC8488vfM38826i = new C8095vf(context, downloadInfo.getId(), downloadInfo.getTitle(), downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getExtra());
                    C8487a.m38822vf().m38830vf(abstractC8488vfM38826i);
                } else {
                    abstractC8488vfM38826i.mo36353vf(downloadInfo);
                }
                abstractC8488vfM38826i.m38834a(downloadInfo.getTotalBytes());
                abstractC8488vfM38826i.m38842vf(downloadInfo.getTotalBytes());
                abstractC8488vfM38826i.m38841vf(downloadInfo.getStatus(), null, false, false);
                downloadInfo.setLastUninstallResumeTime(jCurrentTimeMillis2);
                downloadInfo.setUninstallResumeCount(downloadInfo.getUninstallResumeCount() + 1);
                downloadInfo.updateSpData();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45767vf(DownloadInfo downloadInfo, Context context) {
        C8187vf c8187vfM37102vf = C8187vf.m37102vf(downloadInfo.getId());
        int iM37116vf = c8187vfM37102vf.m37116vf("paused_resume_max_count", 0);
        double dM37115vf = c8187vfM37102vf.m37115vf("paused_resume_max_hours", 72.0d);
        int pausedResumeCount = downloadInfo.getPausedResumeCount();
        if (pausedResumeCount >= iM37116vf || System.currentTimeMillis() - downloadInfo.getLastDownloadTime() >= dM37115vf * 3600000.0d) {
            return;
        }
        AbstractC8488vf abstractC8488vfM38826i = C8487a.m38822vf().m38826i(downloadInfo.getId());
        if (abstractC8488vfM38826i == null) {
            abstractC8488vfM38826i = new C8095vf(context, downloadInfo.getId(), downloadInfo.getTitle(), downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getExtra());
            C8487a.m38822vf().m38830vf(abstractC8488vfM38826i);
        } else {
            abstractC8488vfM38826i.mo36353vf(downloadInfo);
        }
        abstractC8488vfM38826i.m38834a(downloadInfo.getTotalBytes());
        abstractC8488vfM38826i.m38842vf(downloadInfo.getCurBytes());
        abstractC8488vfM38826i.m38841vf(downloadInfo.getStatus(), null, false, false);
        downloadInfo.setPausedResumeCount(pausedResumeCount + 1);
        downloadInfo.updateSpData();
    }

    /* JADX INFO: renamed from: vf */
    private boolean m45768vf(DownloadInfo downloadInfo) {
        if (C8187vf.m37102vf(downloadInfo.getId()).m37111a("uninstall_can_not_resume_for_force_task", false)) {
            return C7703w.m33555vf(downloadInfo, false, downloadInfo.getMd5());
        }
        return downloadInfo.isDownloaded();
    }
}
