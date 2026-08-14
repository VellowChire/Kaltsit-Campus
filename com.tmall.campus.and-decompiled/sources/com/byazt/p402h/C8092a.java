package com.byazt.p402h;

import android.content.Context;
import com.byazt.p360f.C7732a;
import com.byazt.p453j.AbstractC8488vf;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9018t;
import com.byazt.p535n.AbstractC9047dt;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.h.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 417, 63})
public class C8092a extends AbstractC9047dt {

    /* JADX INFO: renamed from: a */
    public int f34961a;

    /* JADX INFO: renamed from: dt */
    public String f34962dt;

    /* JADX INFO: renamed from: i */
    public String f34963i;

    /* JADX INFO: renamed from: mj */
    public AbstractC8488vf f34964mj;

    /* JADX INFO: renamed from: t */
    public String f34965t;

    /* JADX INFO: renamed from: vf */
    public Context f34966vf;

    /* JADX INFO: renamed from: w */
    public String f34967w;

    public C8092a(Context context, int i, String str, String str2, String str3, String str4) {
        if (context != null) {
            this.f34966vf = context.getApplicationContext();
        } else {
            this.f34966vf = C9018t.m42238k();
        }
        this.f34961a = i;
        this.f34965t = str;
        this.f34962dt = str2;
        this.f34963i = str3;
        this.f34967w = str4;
    }

    public C8092a(AbstractC8488vf abstractC8488vf) {
        this.f34966vf = C9018t.m42238k();
        this.f34964mj = abstractC8488vf;
    }

    @Override // com.byazt.p535n.AbstractC9047dt
    /* JADX INFO: renamed from: vf */
    public AbstractC8488vf mo36335vf() {
        Context context;
        AbstractC8488vf abstractC8488vf = this.f34964mj;
        return (abstractC8488vf != null || (context = this.f34966vf) == null) ? abstractC8488vf : new C8095vf(context, this.f34961a, this.f34965t, this.f34962dt, this.f34963i, this.f34967w);
    }

    @Override // com.byazt.p535n.AbstractC9047dt, com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
    public void onPrepare(DownloadInfo downloadInfo) {
        if (downloadInfo == null || downloadInfo.isAutoInstallWithoutNotification()) {
            return;
        }
        super.onPrepare(downloadInfo);
    }

    @Override // com.byazt.p535n.AbstractC9047dt, com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
    public void onStart(DownloadInfo downloadInfo) {
        if (downloadInfo == null || downloadInfo.isAutoInstallWithoutNotification()) {
            return;
        }
        super.onStart(downloadInfo);
    }

    @Override // com.byazt.p535n.AbstractC9047dt, com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
    public void onPause(DownloadInfo downloadInfo) {
        if (downloadInfo == null || downloadInfo.isAutoInstallWithoutNotification()) {
            return;
        }
        super.onPause(downloadInfo);
    }

    @Override // com.byazt.p535n.AbstractC9047dt, com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
    public void onProgress(DownloadInfo downloadInfo) {
        if (downloadInfo == null || downloadInfo.isAutoInstallWithoutNotification()) {
            return;
        }
        super.onProgress(downloadInfo);
    }

    @Override // com.byazt.p535n.AbstractC9047dt, com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        if (downloadInfo == null || this.f34966vf == null) {
            return;
        }
        if (downloadInfo.canShowNotification() && (!downloadInfo.isAutoInstallWithoutNotification() || !downloadInfo.isAutoInstall())) {
            super.onSuccessed(downloadInfo);
        }
        if (downloadInfo.isAutoInstall()) {
            C7732a.m33762vf(downloadInfo);
        }
    }

    @Override // com.byazt.p535n.AbstractC9047dt, com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
    public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        if (downloadInfo == null || this.f34966vf == null || !downloadInfo.canShowNotification() || downloadInfo.isAutoInstallWithoutNotification()) {
            return;
        }
        super.onFailed(downloadInfo, baseException);
    }
}
