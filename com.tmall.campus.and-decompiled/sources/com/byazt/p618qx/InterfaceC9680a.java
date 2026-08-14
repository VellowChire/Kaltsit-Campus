package com.byazt.p618qx;

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadEventConfig;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p347ei.DownloadStatusChangeListener;
import com.byazt.p756ww.IDownloadButtonClickListener;

/* JADX INFO: renamed from: com.byazt.qx.a */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9680a {
    /* JADX INFO: renamed from: vf */
    Dialog mo37721vf(Context context, String str, boolean z, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i);

    /* JADX INFO: renamed from: vf */
    Dialog mo37722vf(Context context, String str, boolean z, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, DownloadStatusChangeListener downloadStatusChangeListener, int i, IDownloadButtonClickListener iDownloadButtonClickListener);

    /* JADX INFO: renamed from: vf */
    boolean mo37726vf(long j);

    /* JADX INFO: renamed from: vf */
    boolean mo37727vf(long j, int i);

    /* JADX INFO: renamed from: vf */
    boolean mo37728vf(Context context, long j, String str, DownloadStatusChangeListener downloadStatusChangeListener, int i);

    /* JADX INFO: renamed from: vf */
    boolean mo37729vf(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController);

    /* JADX INFO: renamed from: vf */
    boolean mo37730vf(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, IDownloadButtonClickListener iDownloadButtonClickListener);
}
