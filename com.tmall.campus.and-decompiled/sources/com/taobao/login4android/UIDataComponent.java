package com.taobao.login4android;

import com.taobao.login4android.qrcode.callback.ICallback;
import com.taobao.login4android.qrcode.result.LoginResult;
import com.taobao.login4android.qrcode.task.QrLoginTask2;

/* JADX INFO: loaded from: classes6.dex */
public class UIDataComponent {
    public static UIDataComponent mInstance;
    private QrLoginTask2 mQrTask2;

    public static UIDataComponent getInstance() {
        if (mInstance == null) {
            synchronized (UIDataComponent.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UIDataComponent();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public void stopQrLogin() {
        QrLoginTask2 qrLoginTask2 = this.mQrTask2;
        if (qrLoginTask2 != null) {
            qrLoginTask2.stop();
        }
    }

    public void qrLogin(String str, long j, ICallback<LoginResult> iCallback) {
        QrLoginTask2 qrLoginTask2 = this.mQrTask2;
        if (qrLoginTask2 != null) {
            qrLoginTask2.stop();
        }
        QrLoginTask2 qrLoginTask22 = new QrLoginTask2(str, j, iCallback);
        this.mQrTask2 = qrLoginTask22;
        qrLoginTask22.execute();
    }
}
