package com.byazt.p535n;

import com.byazt.p453j.AbstractC8488vf;
import com.byazt.p453j.C8487a;
import com.byazt.p513m.BaseException;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.n.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 48, 71})
public abstract class AbstractC9047dt extends AbsDownloadListener implements InterfaceC9071tn {
    /* JADX INFO: renamed from: vf */
    public abstract AbstractC8488vf mo36335vf();

    @Override // com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
    public void onPrepare(DownloadInfo downloadInfo) {
        super.onPrepare(downloadInfo);
        m42528a(downloadInfo);
        m42530vf(1, downloadInfo, null, true);
    }

    @Override // com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
    public void onStart(DownloadInfo downloadInfo) {
        super.onStart(downloadInfo);
        m42530vf(2, downloadInfo, null, false);
    }

    @Override // com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
    public void onProgress(DownloadInfo downloadInfo) {
        super.onProgress(downloadInfo);
        m42529t(downloadInfo);
    }

    @Override // com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
    public void onPause(DownloadInfo downloadInfo) {
        super.onPause(downloadInfo);
        m42530vf(-2, downloadInfo, null, false);
    }

    @Override // com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        super.onSuccessed(downloadInfo);
        m42530vf(-3, downloadInfo, null, false);
    }

    @Override // com.byazt.p535n.AbsDownloadListener, com.byazt.p535n.IDownloadListener
    public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        super.onFailed(downloadInfo, baseException);
        m42530vf(-1, downloadInfo, baseException, false);
    }

    /* JADX INFO: renamed from: a */
    private void m42528a(DownloadInfo downloadInfo) {
        if (downloadInfo == null || !downloadInfo.canShowNotification()) {
            return;
        }
        AbstractC8488vf abstractC8488vfM38826i = C8487a.m38822vf().m38826i(downloadInfo.getId());
        if (abstractC8488vfM38826i == null) {
            C8487a.m38822vf().m38830vf(mo36335vf());
        } else {
            abstractC8488vfM38826i.mo36353vf(downloadInfo);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m42530vf(int i, DownloadInfo downloadInfo, BaseException baseException, boolean z) {
        if (downloadInfo == null || !downloadInfo.canShowNotification() || i == 4) {
            return;
        }
        AbstractC8488vf abstractC8488vfM38826i = C8487a.m38822vf().m38826i(downloadInfo.getId());
        if (abstractC8488vfM38826i == null) {
            abstractC8488vfM38826i = mo36335vf();
        }
        abstractC8488vfM38826i.m38834a(downloadInfo.getTotalBytes());
        if (i == -3) {
            abstractC8488vfM38826i.m38842vf(downloadInfo.getTotalBytes());
        } else {
            abstractC8488vfM38826i.m38842vf(downloadInfo.getCurBytes());
        }
        abstractC8488vfM38826i.m38840vf(i, baseException, z);
    }

    /* JADX INFO: renamed from: t */
    private void m42529t(DownloadInfo downloadInfo) {
        if (downloadInfo != null && downloadInfo.canShowNotification() && downloadInfo.getStatus() == 4) {
            AbstractC8488vf abstractC8488vfM38826i = C8487a.m38822vf().m38826i(downloadInfo.getId());
            if (abstractC8488vfM38826i == null) {
                abstractC8488vfM38826i = mo36335vf();
            }
            abstractC8488vfM38826i.m38843vf(downloadInfo.getCurBytes(), downloadInfo.getTotalBytes());
        }
    }

    @Override // com.byazt.p535n.InterfaceC9071tn
    /* JADX INFO: renamed from: vf */
    public void mo30894vf(DownloadInfo downloadInfo) {
        if (downloadInfo == null || downloadInfo.isAutoInstallWithoutNotification()) {
            return;
        }
        m42530vf(11, downloadInfo, null, true);
    }
}
