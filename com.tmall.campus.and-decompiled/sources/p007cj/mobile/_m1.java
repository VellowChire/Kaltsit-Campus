package p007cj.mobile;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.PtgAppDownloadListener;
import p007cj.mobile.adsdk.lib.interf.PtgRewardVideoAd;

/* JADX INFO: loaded from: classes.dex */
public final class _m1 {

    /* JADX INFO: renamed from: _e */
    public static _m1 f1853_e;

    /* JADX INFO: renamed from: _a */
    public final ConcurrentHashMap f1854_a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: _b */
    public final ConcurrentHashMap f1855_b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: _c */
    public final ConcurrentHashMap f1856_c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: _d */
    public final ConcurrentHashMap f1857_d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: _a */
    public static _m1 m922_a() {
        if (f1853_e == null) {
            synchronized (_m1.class) {
                try {
                    if (f1853_e == null) {
                        f1853_e = new _m1();
                    }
                } finally {
                }
            }
        }
        return f1853_e;
    }

    /* JADX INFO: renamed from: _a */
    public final void m923_a(long j, long j2, String str) {
        List list;
        if (str == null || (list = (List) this.f1856_c.get(str)) == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onVideoProgressUpdate(j, j2);
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m924_a(String str) {
        List list;
        if (str == null || (list = (List) this.f1856_c.get(str)) == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onAdShow();
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m925_a(String str, int i, String str2) {
        List list;
        if (str == null || (list = (List) this.f1856_c.get(str)) == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onVideoError(i, str2);
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m926_a(String str, long j, long j2, String str2) {
        List list = (List) this.f1857_d.get(str);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgAppDownloadListener) it.next()).onDownloadActive(j, j2, str2);
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m927_a(String str, AdErrorImpl adErrorImpl) {
        List list;
        if (str == null || (list = (List) this.f1856_c.get(str)) == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onRenderError(adErrorImpl);
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m928_a(String str, String str2) {
        List list = (List) this.f1857_d.get(str);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgAppDownloadListener) it.next()).onDownloadFailed(str2);
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m929_b(String str) {
        synchronized (this.f1854_a) {
            this.f1854_a.remove(str);
        }
        synchronized (this.f1855_b) {
            this.f1855_b.remove(str);
        }
        synchronized (this.f1856_c) {
            this.f1856_c.remove(str);
        }
        synchronized (this.f1857_d) {
            this.f1857_d.remove(str);
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m930_b(String str, long j, long j2, String str2) {
        List list = (List) this.f1857_d.get(str);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgAppDownloadListener) it.next()).onDownloadPaused(j, j2, str2);
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m931_b(String str, String str2) {
        List list = (List) this.f1857_d.get(str);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgAppDownloadListener) it.next()).onDownloadFinished(str2);
        }
    }

    /* JADX INFO: renamed from: _c */
    public final void m932_c(String str) {
        List list = (List) this.f1857_d.get(str);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgAppDownloadListener) it.next()).onDownloadCancel();
        }
    }

    /* JADX INFO: renamed from: _c */
    public final void m933_c(String str, String str2) {
        List list = (List) this.f1857_d.get(str);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgAppDownloadListener) it.next()).onInstalled(str2);
        }
    }

    /* JADX INFO: renamed from: _d */
    public final void m934_d(String str) {
        List list = (List) this.f1857_d.get(str);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgAppDownloadListener) it.next()).onIdle();
        }
    }

    /* JADX INFO: renamed from: _e */
    public final void m935_e(String str) {
        List list;
        if (str == null || (list = (List) this.f1856_c.get(str)) == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onVideoComplete();
        }
    }

    /* JADX INFO: renamed from: _f */
    public final void m936_f(String str) {
        List list;
        if (str == null || (list = (List) this.f1856_c.get(str)) == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onVideoPause();
        }
    }

    /* JADX INFO: renamed from: _g */
    public final void m937_g(String str) {
        List list;
        if (str == null || (list = (List) this.f1856_c.get(str)) == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((PtgRewardVideoAd.RewardAdInteractionListener) it.next()).onVideoStart();
        }
    }
}
