package p007cj.mobile.p015wm.common.Ilistener;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public interface IWMAppDownloadListener {
    void handleDownloadDialog(DialogInterface.OnClickListener onClickListener);

    void onDownloadDialogDismiss();

    void onDownloadDialogShow();

    void onDownloadFailed();

    void onDownloadFinished();

    void onDownloadPaused();

    void onDownloadResumed();

    void onDownloadStarted();

    void onProgressUpdate(int i);
}
