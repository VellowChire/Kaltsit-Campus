package com.unionpay;

import android.os.Message;
import com.unionpay.p1577a.C23837c;
import com.unionpay.utils.C23892b;

/* JADX INFO: renamed from: com.unionpay.b */
/* JADX INFO: loaded from: classes8.dex */
final class RunnableC23845b implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            UPPayAssistEx.f75314W.sendEmptyMessageDelayed(1001, 800L);
            C23837c c23837c = new C23837c(UPPayAssistEx.f75313V, C23892b.m83267a(UPPayAssistEx.m83161q()));
            c23837c.m83177a();
            String strM83178b = c23837c.m83178b();
            if (UPPayAssistEx.f75314W != null) {
                Message messageObtainMessage = UPPayAssistEx.f75314W.obtainMessage();
                messageObtainMessage.what = 1002;
                messageObtainMessage.obj = strM83178b;
                UPPayAssistEx.f75314W.removeMessages(1001);
                UPPayAssistEx.f75314W.sendMessage(messageObtainMessage);
            }
        } catch (Exception unused) {
        }
    }
}
