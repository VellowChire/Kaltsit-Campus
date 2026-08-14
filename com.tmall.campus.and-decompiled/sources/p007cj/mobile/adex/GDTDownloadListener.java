package p007cj.mobile.adex;

import android.app.Activity;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmCallBack;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener;

/* JADX INFO: loaded from: classes.dex */
public class GDTDownloadListener {
    public static final DownloadConfirmListener listener = new DownloadConfirmListener() { // from class: cj.mobile.adex.GDTDownloadListener.1
        @Override // com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener
        public void onDownloadConfirm(Activity activity, int i, String str, final DownloadConfirmCallBack downloadConfirmCallBack) {
            new TencentDownDialog(activity, new TencentDownDialogListener() { // from class: cj.mobile.adex.GDTDownloadListener.1.1
                @Override // p007cj.mobile.adex.TencentDownDialogListener
                public void cencle() {
                    downloadConfirmCallBack.onCancel();
                }

                @Override // p007cj.mobile.adex.TencentDownDialogListener
                public void sure() {
                    downloadConfirmCallBack.onConfirm();
                }
            }).show();
        }
    };
}
