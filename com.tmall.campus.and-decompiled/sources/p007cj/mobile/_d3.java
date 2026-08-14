package p007cj.mobile;

import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile._cv;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.p012fw.download.DownloadResult;

/* JADX INFO: loaded from: classes.dex */
public final class _d3 {

    /* JADX INFO: renamed from: _b */
    public static final _d3 f688_b = new _d3();

    /* JADX INFO: renamed from: _c */
    public static final HashMap f689_c = new HashMap();

    /* JADX INFO: renamed from: _d */
    public static final HashMap f690_d = new HashMap();

    /* JADX INFO: renamed from: _a */
    public final ConcurrentHashMap f691_a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: cj.mobile._d3$_a */
    public static class C1496_a implements Handler.Callback, _cq {

        /* JADX INFO: renamed from: _a */
        public final String f692_a;

        /* JADX INFO: renamed from: _b */
        public final HashSet f693_b = new HashSet();

        /* JADX INFO: renamed from: _c */
        public final Messenger f694_c = new Messenger(new Handler(this));

        public C1496_a(String str) {
            this.f692_a = str;
        }

        @Override // p007cj.mobile._cq
        /* JADX INFO: renamed from: _a */
        public final void mo529_a(DownloadResult downloadResult) {
            HashSet hashSet = new HashSet();
            synchronized (this.f693_b) {
                hashSet.addAll(this.f693_b);
                this.f693_b.clear();
                _d3.f690_d.remove(C1973_a.m1220_c(downloadResult.f2898_b));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((_cq) it.next()).mo529_a(downloadResult);
            }
        }

        @Override // p007cj.mobile._cq
        /* JADX INFO: renamed from: _a */
        public final void mo530_a(DownloadResult downloadResult, int i) {
            HashSet hashSet = new HashSet();
            synchronized (this.f693_b) {
                hashSet.addAll(this.f693_b);
                this.f693_b.clear();
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((_cq) it.next()).mo530_a(downloadResult, i);
            }
        }

        @Override // p007cj.mobile._cq
        /* JADX INFO: renamed from: _a */
        public final void mo531_a(DownloadResult downloadResult, Throwable th) {
            HashSet hashSet = new HashSet();
            synchronized (this.f693_b) {
                hashSet.addAll(this.f693_b);
                this.f693_b.clear();
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((_cq) it.next()).mo531_a(downloadResult, th);
            }
        }

        @Override // p007cj.mobile._cq
        /* JADX INFO: renamed from: _b */
        public final void mo532_b(DownloadResult downloadResult) {
            HashSet hashSet = new HashSet();
            synchronized (this.f693_b) {
                hashSet.addAll(this.f693_b);
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((_cq) it.next()).mo532_b(downloadResult);
            }
        }

        @Override // p007cj.mobile._cq
        /* JADX INFO: renamed from: _b */
        public final void mo533_b(DownloadResult downloadResult, int i) {
            HashSet hashSet = new HashSet();
            synchronized (this.f693_b) {
                hashSet.addAll(this.f693_b);
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((_cq) it.next()).mo533_b(downloadResult, i);
            }
        }

        @Override // p007cj.mobile._cq
        /* JADX INFO: renamed from: _c */
        public final void mo534_c(DownloadResult downloadResult) {
            HashSet hashSet = new HashSet();
            synchronized (this.f693_b) {
                hashSet.addAll(this.f693_b);
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((_cq) it.next()).mo534_c(downloadResult);
            }
        }

        @Override // p007cj.mobile._cq
        /* JADX INFO: renamed from: _d */
        public final void mo535_d(DownloadResult downloadResult) {
            HashSet hashSet = new HashSet();
            synchronized (this.f693_b) {
                hashSet.addAll(this.f693_b);
                this.f693_b.clear();
                _d3.f690_d.remove(C1973_a.m1220_c(downloadResult.f2898_b));
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((_cq) it.next()).mo535_d(downloadResult);
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.getData() == null) {
                return false;
            }
            int i = message.getData().getInt("download_status_extra");
            int i2 = message.getData().getInt("download_progress");
            String string = message.getData().getString("download_path_extra");
            long j = message.getData().getLong("download_current_bytes");
            long j2 = message.getData().getLong("download_total_bytes");
            String string2 = message.getData().getString("download_file_name");
            switch (i) {
                case 42:
                    mo532_b(new DownloadResult(string2, j2, j, this.f692_a, string));
                    break;
                case 43:
                    mo534_c(new DownloadResult(string2, j2, j, this.f692_a, string));
                    break;
                case 44:
                    mo533_b(new DownloadResult(string2, j2, j, this.f692_a, string), i2);
                    break;
                case 45:
                    mo530_a(new DownloadResult(string2, j2, j, this.f692_a, string), i2);
                    break;
                case 46:
                    mo529_a(new DownloadResult(string2, j2, j, this.f692_a, string));
                    break;
                case 47:
                    mo531_a(new DownloadResult(string2, j2, j, this.f692_a, string), message.getData() != null ? (Throwable) message.getData().getSerializable("error_extra") : new RuntimeException("未知异常"));
                    break;
                case 48:
                    mo535_d(new DownloadResult(string2, j2, j, this.f692_a, string));
                    break;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m549_a(int i, int i2, String str, String str2, C1522_f c1522_f, _cv.InterfaceC1487_c interfaceC1487_c) {
        synchronized (this.f691_a) {
            this.f691_a.remove(str2);
        }
        if (c1522_f != null) {
            c1522_f.f902_k = i;
        }
        if (interfaceC1487_c != null) {
            ((_cv.C1485_a) interfaceC1487_c).m545_a(i, i2, str);
        }
    }
}
