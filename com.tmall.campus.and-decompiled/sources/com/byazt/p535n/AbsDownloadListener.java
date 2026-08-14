package com.byazt.p535n;

import com.byazt.p495l.C8763vf;
import com.byazt.p513m.BaseException;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 48, 2016})
public abstract class AbsDownloadListener implements IDownloadListener {
    public static final String TAG = "AbsDownloadListener";

    @Override // com.byazt.p535n.IDownloadListener
    public void onPrepare(DownloadInfo downloadInfo) {
        if (!C8763vf.m40744vf() || downloadInfo == null) {
            return;
        }
        C8763vf.m40734a(TAG, " onPrepare -- " + downloadInfo.getName());
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onStart(DownloadInfo downloadInfo) {
        if (!C8763vf.m40744vf() || downloadInfo == null) {
            return;
        }
        C8763vf.m40734a(TAG, " onStart -- " + downloadInfo.getName());
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onProgress(DownloadInfo downloadInfo) {
        if (!C8763vf.m40744vf() || downloadInfo == null || downloadInfo.getTotalBytes() == 0) {
            return;
        }
        C8763vf.m40734a(TAG, String.format("onProgress %s %.2f%%", downloadInfo.getName(), Float.valueOf((downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()) * 100.0f)));
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onPause(DownloadInfo downloadInfo) {
        if (!C8763vf.m40744vf() || downloadInfo == null) {
            return;
        }
        C8763vf.m40734a(TAG, " onPause -- " + downloadInfo.getName());
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onSuccessed(DownloadInfo downloadInfo) {
        if (!C8763vf.m40744vf() || downloadInfo == null) {
            return;
        }
        C8763vf.m40734a(TAG, " onSuccessed -- " + downloadInfo.getName() + TextNode.PADDING_TEXT + downloadInfo.isSuccessByCache());
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        if (!C8763vf.m40744vf() || downloadInfo == null) {
            return;
        }
        String str = TAG;
        Object[] objArr = new Object[2];
        objArr[0] = downloadInfo.getName();
        objArr[1] = baseException != null ? baseException.getErrorMessage() : "unkown";
        C8763vf.m40734a(str, String.format("onFailed on %s because of : %s", objArr));
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onCanceled(DownloadInfo downloadInfo) {
        if (!C8763vf.m40744vf() || downloadInfo == null) {
            return;
        }
        C8763vf.m40734a(TAG, " onCanceled -- " + downloadInfo.getName());
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onFirstStart(DownloadInfo downloadInfo) {
        if (!C8763vf.m40744vf() || downloadInfo == null) {
            return;
        }
        C8763vf.m40734a(TAG, " onFirstStart -- " + downloadInfo.getName());
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onFirstSuccess(DownloadInfo downloadInfo) {
        if (!C8763vf.m40744vf() || downloadInfo == null) {
            return;
        }
        C8763vf.m40734a(TAG, " onFirstSuccess -- " + downloadInfo.getName());
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
        if (!C8763vf.m40744vf() || downloadInfo == null) {
            return;
        }
        String str = TAG;
        Object[] objArr = new Object[2];
        objArr[0] = downloadInfo.getName();
        objArr[1] = baseException != null ? baseException.getErrorMessage() : "unkown";
        C8763vf.m40734a(str, String.format("onRetry on %s because of : %s", objArr));
    }

    @Override // com.byazt.p535n.IDownloadListener
    public void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
        if (!C8763vf.m40744vf() || downloadInfo == null) {
            return;
        }
        String str = TAG;
        Object[] objArr = new Object[2];
        objArr[0] = downloadInfo.getName();
        objArr[1] = baseException != null ? baseException.getErrorMessage() : "unkown";
        C8763vf.m40734a(str, String.format("onRetryDelay on %s because of : %s", objArr));
    }

    public void onIntercept(DownloadInfo downloadInfo) {
        if (!C8763vf.m40744vf() || downloadInfo == null) {
            return;
        }
        C8763vf.m40734a(TAG, " onIntercept -- " + downloadInfo.getName());
    }
}
