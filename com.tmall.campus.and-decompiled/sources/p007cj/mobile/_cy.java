package p007cj.mobile;

import android.content.Context;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.p012fw.download.DownloadResult;

/* JADX INFO: loaded from: classes.dex */
public final class _cy implements _cq {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ C1522_f f666_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ Context f667_b;

    /* JADX INFO: renamed from: cj.mobile._cy$_a */
    public class RunnableC1488_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ DownloadResult f668_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ Throwable f669_b;

        public RunnableC1488_a(DownloadResult downloadResult, Throwable th) {
            this.f668_a = downloadResult;
            this.f669_b = th;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgAppDownloadListener ptgAppDownloadListenerM540_a = _cv.m540_a(this.f668_a.f2898_b);
            if (ptgAppDownloadListenerM540_a != null) {
                ptgAppDownloadListenerM540_a.onDownloadFailed(this.f669_b.getMessage());
            }
            StringBuilder sbM779_a = _ib.m779_a("DownloadManager error [");
            sbM779_a.append(this.f668_a.f2897_a);
            sbM779_a.append("]");
            Logger.m1202d(sbM779_a.toString());
        }
    }

    /* JADX INFO: renamed from: cj.mobile._cy$_b */
    public class RunnableC1489_b implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ DownloadResult f670_a;

        public RunnableC1489_b(DownloadResult downloadResult) {
            this.f670_a = downloadResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgAppDownloadListener ptgAppDownloadListenerM540_a = _cv.m540_a(this.f670_a.f2898_b);
            if (ptgAppDownloadListenerM540_a != null) {
                ptgAppDownloadListenerM540_a.onIdle();
            }
            StringBuilder sbM779_a = _ib.m779_a("DownloadManager waiting [");
            sbM779_a.append(this.f670_a.f2897_a);
            sbM779_a.append("]");
            Logger.m1202d(sbM779_a.toString());
        }
    }

    /* JADX INFO: renamed from: cj.mobile._cy$_c */
    public class RunnableC1490_c implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ DownloadResult f671_a;

        public RunnableC1490_c(DownloadResult downloadResult) {
            this.f671_a = downloadResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgAppDownloadListener ptgAppDownloadListenerM540_a = _cv.m540_a(this.f671_a.f2898_b);
            if (ptgAppDownloadListenerM540_a != null) {
                DownloadResult downloadResult = this.f671_a;
                ptgAppDownloadListenerM540_a.onDownloadActive(downloadResult.f2900_d, downloadResult.f2901_e, downloadResult.f2897_a);
            }
            StringBuilder sbM779_a = _ib.m779_a("DownloadManager start [");
            sbM779_a.append(this.f671_a.f2897_a);
            sbM779_a.append("]");
            Logger.m1202d(sbM779_a.toString());
        }
    }

    /* JADX INFO: renamed from: cj.mobile._cy$_d */
    public class RunnableC1491_d implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ DownloadResult f672_a;

        public RunnableC1491_d(DownloadResult downloadResult) {
            this.f672_a = downloadResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgAppDownloadListener ptgAppDownloadListenerM540_a = _cv.m540_a(this.f672_a.f2898_b);
            if (ptgAppDownloadListenerM540_a != null) {
                DownloadResult downloadResult = this.f672_a;
                ptgAppDownloadListenerM540_a.onDownloadActive(downloadResult.f2900_d, downloadResult.f2901_e, downloadResult.f2897_a);
            }
            StringBuilder sbM779_a = _ib.m779_a("DownloadManager downloading [");
            sbM779_a.append(this.f672_a.f2897_a);
            sbM779_a.append("]");
            Logger.m1202d(sbM779_a.toString());
        }
    }

    /* JADX INFO: renamed from: cj.mobile._cy$_e */
    public class RunnableC1492_e implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ DownloadResult f673_a;

        public RunnableC1492_e(DownloadResult downloadResult) {
            this.f673_a = downloadResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgAppDownloadListener ptgAppDownloadListenerM540_a = _cv.m540_a(this.f673_a.f2898_b);
            if (ptgAppDownloadListenerM540_a != null) {
                DownloadResult downloadResult = this.f673_a;
                ptgAppDownloadListenerM540_a.onDownloadActive(downloadResult.f2900_d, downloadResult.f2901_e, downloadResult.f2897_a);
            }
            StringBuilder sbM779_a = _ib.m779_a("DownloadManager pause [");
            sbM779_a.append(this.f673_a.f2897_a);
            sbM779_a.append("]");
            Logger.m1202d(sbM779_a.toString());
        }
    }

    /* JADX INFO: renamed from: cj.mobile._cy$_f */
    public class RunnableC1493_f implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ DownloadResult f674_a;

        public RunnableC1493_f(DownloadResult downloadResult) {
            this.f674_a = downloadResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgAppDownloadListener ptgAppDownloadListenerM540_a = _cv.m540_a(this.f674_a.f2898_b);
            if (ptgAppDownloadListenerM540_a != null) {
                ptgAppDownloadListenerM540_a.onDownloadFinished(this.f674_a.f2897_a);
            }
            StringBuilder sbM779_a = _ib.m779_a("DownloadManager completed [");
            sbM779_a.append(this.f674_a.f2897_a);
            sbM779_a.append("]");
            Logger.m1202d(sbM779_a.toString());
        }
    }

    /* JADX INFO: renamed from: cj.mobile._cy$_g */
    public class RunnableC1494_g implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ DownloadResult f675_a;

        public RunnableC1494_g(DownloadResult downloadResult) {
            this.f675_a = downloadResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PtgAppDownloadListener ptgAppDownloadListenerM540_a = _cv.m540_a(this.f675_a.f2898_b);
            if (ptgAppDownloadListenerM540_a != null) {
                ptgAppDownloadListenerM540_a.onDownloadCancel();
            }
            Logger.m1202d("DownloadManager cancel");
        }
    }

    public _cy(C1522_f c1522_f, Context context, _cx _cxVar) {
        this.f666_a = c1522_f;
        this.f667_b = context;
    }

    @Override // p007cj.mobile._cq
    /* JADX INFO: renamed from: _a */
    public final void mo529_a(DownloadResult downloadResult) {
        C1976_d.m1231_c(new RunnableC1493_f(downloadResult));
        if (this.f666_a != null) {
            if (!_fl.m682_a(this.f667_b)) {
                _cv.m544_a(PtgAdSdk.getContext(), downloadResult.f2899_c);
                return;
            }
            Context context = this.f667_b;
            C1522_f c1522_f = this.f666_a;
            String str = c1522_f.f900_i;
            String strM639_c = c1522_f.m639_c();
            String str2 = downloadResult.f2899_c;
            if (context == null) {
                return;
            }
            _kj.m841_a(context, "uninstall_apk_download_url", str);
            _kj.m841_a(context, "uninstall_apk_app_name", strM639_c);
            _kj.m841_a(context, "uninstall_apk_path", str2);
        }
    }

    @Override // p007cj.mobile._cq
    /* JADX INFO: renamed from: _a */
    public final void mo530_a(DownloadResult downloadResult, int i) {
        C1976_d.m1231_c(new RunnableC1492_e(downloadResult));
    }

    @Override // p007cj.mobile._cq
    /* JADX INFO: renamed from: _a */
    public final void mo531_a(DownloadResult downloadResult, Throwable th) {
        C1976_d.m1231_c(new RunnableC1488_a(downloadResult, th));
    }

    @Override // p007cj.mobile._cq
    /* JADX INFO: renamed from: _b */
    public final void mo532_b(DownloadResult downloadResult) {
        C1976_d.m1231_c(new RunnableC1489_b(downloadResult));
    }

    @Override // p007cj.mobile._cq
    /* JADX INFO: renamed from: _b */
    public final void mo533_b(DownloadResult downloadResult, int i) {
        C1976_d.m1231_c(new RunnableC1491_d(downloadResult));
    }

    @Override // p007cj.mobile._cq
    /* JADX INFO: renamed from: _c */
    public final void mo534_c(DownloadResult downloadResult) {
        C1976_d.m1231_c(new RunnableC1490_c(downloadResult));
    }

    @Override // p007cj.mobile._cq
    /* JADX INFO: renamed from: _d */
    public final void mo535_d(DownloadResult downloadResult) {
        C1976_d.m1231_c(new RunnableC1494_g(downloadResult));
    }
}
