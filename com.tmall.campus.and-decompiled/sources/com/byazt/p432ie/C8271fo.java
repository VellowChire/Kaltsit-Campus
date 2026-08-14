package com.byazt.p432ie;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import com.byazt.p267at.InterfaceC7049vf;
import com.byazt.p295cb.C7318h;
import com.byazt.p295cb.C7321l;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadEventConfig;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p347ei.DownloadStatusChangeListener;
import com.byazt.p390gk.C7984a;
import com.byazt.p486ko.InterfaceC8664vf;
import com.byazt.p493kx.C8759w;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p618qx.InterfaceC9680a;
import com.byazt.p618qx.InterfaceC9681vf;
import com.byazt.p620r.C9693dt;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p648sd.C9888dt;
import com.byazt.p648sd.C9889i;
import com.byazt.p648sd.C9890mj;
import com.byazt.p648sd.C9893w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p708uw.C10274t;
import com.byazt.p756ww.IDownloadButtonClickListener;
import com.byazt.p756ww.InterfaceC10579w;
import com.byazt.p756ww.OnItemClickListener;

/* JADX INFO: renamed from: com.byazt.ie.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 894, 88})
public class C8271fo {

    /* JADX INFO: renamed from: vf */
    public static volatile C8271fo f36326vf;

    /* JADX INFO: renamed from: a */
    public final InterfaceC8664vf f36327a;

    /* JADX INFO: renamed from: dt */
    public final InterfaceC9681vf f36328dt;

    /* JADX INFO: renamed from: i */
    public InterfaceC9680a f36329i;

    /* JADX INFO: renamed from: t */
    public final C8278y f36330t;

    /* JADX INFO: renamed from: w */
    public long f36331w;

    /* JADX INFO: renamed from: vf */
    public static C8271fo m37735vf(final Context context) {
        if (f36326vf == null) {
            synchronized (C8271fo.class) {
                try {
                    if (f36326vf == null) {
                        C7984a.m35681vf(new Runnable() { // from class: com.byazt.ie.fo.1
                            @Override // java.lang.Runnable
                            public void run() {
                                C8271fo unused = C8271fo.f36326vf = new C8271fo(context);
                            }
                        });
                    }
                } finally {
                }
            }
        }
        return f36326vf;
    }

    private C8271fo(Context context) {
        this.f36330t = C8278y.m37832vf();
        this.f36327a = new C8277w();
        this.f36331w = System.currentTimeMillis();
        m37734a(context);
        this.f36328dt = C8276vf.m37786vf();
    }

    /* JADX INFO: renamed from: a */
    private void m37734a(Context context) {
        C7321l.m30815vf(context);
        Downloader.getInstance(C7321l.getContext());
        C8759w.m40707vf().m40712a();
        C9693dt.m46296z().m46319vf(C7321l.getContext(), "misc_config", new C9890mj(), new C9893w(context), new C8275t());
        C9888dt c9888dt = new C9888dt();
        C9693dt.m46296z().m46326vf(c9888dt);
        Downloader.getInstance(context).registerDownloadCacheSyncListener(c9888dt);
        C9693dt.m46296z().m46320vf(new C7318h());
        C9018t.m42288vf(new C9889i());
        C9693dt.m46296z().m46327vf(C10274t.m50272vf());
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf m37744vf() {
        return this.f36327a;
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC8664vf m37745vf(String str) {
        InterfaceC10579w interfaceC10579wM37777a = C8274mj.m37776vf().m37777a();
        if (interfaceC10579wM37777a != null && interfaceC10579wM37777a.m51627vf(str)) {
            return interfaceC10579wM37777a.m51626a(str);
        }
        return this.f36327a;
    }

    /* JADX INFO: renamed from: a */
    public long m37738a() {
        return this.f36331w;
    }

    /* JADX INFO: renamed from: t */
    public void m37743t() {
        this.f36331w = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: dt */
    public InterfaceC9681vf m37740dt() {
        return this.f36328dt;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC9680a m37741i() {
        if (this.f36329i == null) {
            this.f36329i = C8269a.m37716vf();
        }
        return this.f36329i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public C8278y m37737y() {
        return this.f36330t;
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public void m37747vf(final Context context, final int i, final DownloadStatusChangeListener downloadStatusChangeListener, final DownloadModel downloadModel) {
        C7984a.m35681vf(new Runnable() { // from class: com.byazt.ie.fo.4
            @Override // java.lang.Runnable
            public void run() {
                C8271fo.this.m37737y().m37838vf(context, i, downloadStatusChangeListener, downloadModel);
            }
        });
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public void m37752vf(final String str, final long j, final int i, final DownloadEventConfig downloadEventConfig, final DownloadController downloadController, final OnItemClickListener onItemClickListener, final IDownloadButtonClickListener iDownloadButtonClickListener) {
        C7984a.m35681vf(new Runnable() { // from class: com.byazt.ie.fo.5
            @Override // java.lang.Runnable
            public void run() {
                C8271fo.this.m37737y().m37847vf(str, j, i, downloadEventConfig, downloadController, onItemClickListener, iDownloadButtonClickListener);
            }
        });
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public void m37750vf(final String str, final long j, final int i, final DownloadEventConfig downloadEventConfig, final DownloadController downloadController) {
        C7984a.m35681vf(new Runnable() { // from class: com.byazt.ie.fo.6
            @Override // java.lang.Runnable
            public void run() {
                C8271fo.this.m37737y().m37845vf(str, j, i, downloadEventConfig, downloadController);
            }
        });
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public void m37751vf(final String str, final long j, final int i, final DownloadEventConfig downloadEventConfig, final DownloadController downloadController, final IDownloadButtonClickListener iDownloadButtonClickListener) {
        C7984a.m35681vf(new Runnable() { // from class: com.byazt.ie.fo.7
            @Override // java.lang.Runnable
            public void run() {
                C8271fo.this.m37737y().m37846vf(str, j, i, downloadEventConfig, downloadController, iDownloadButtonClickListener);
            }
        });
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public void m37749vf(final String str, final int i) {
        C7984a.m35681vf(new Runnable() { // from class: com.byazt.ie.fo.2
            @Override // java.lang.Runnable
            public void run() {
                C8271fo.this.m37737y().m37844vf(str, i);
            }
        });
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public void m37753vf(final String str, final boolean z) {
        C7984a.m35681vf(new Runnable() { // from class: com.byazt.ie.fo.3
            @Override // java.lang.Runnable
            public void run() {
                C8271fo.this.m37737y().m37848vf(str, z);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m37748vf(InterfaceC7049vf interfaceC7049vf) {
        m37737y().m37839vf(interfaceC7049vf);
    }

    /* JADX INFO: renamed from: w */
    public String m37754w() {
        return C7321l.m30802h();
    }

    /* JADX INFO: renamed from: mj */
    public void m37742mj() {
        C8273i.m37763vf().m37774w();
    }

    /* JADX INFO: renamed from: a */
    public DownloadInfo m37739a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return C9693dt.m46296z().m46313vf(C7321l.getContext(), str);
    }

    /* JADX INFO: renamed from: vf */
    public DownloadInfo m37746vf(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2) && z) {
            return m37739a(str);
        }
        return Downloader.getInstance(C7321l.getContext()).getDownloadInfo(str, str2);
    }
}
