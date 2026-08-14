package org.android.agoo.huawei;

import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.RemoteMessage;
import org.android.agoo.assist.AssistManager;

/* JADX INFO: loaded from: classes8.dex */
public class HuaweiRcvService extends HmsMessageService {
    @Override // com.huawei.hms.push.HmsMessageService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        AssistManager.reportMessage(remoteMessage.getData());
    }

    @Override // com.huawei.hms.push.HmsMessageService
    public void onNewToken(String str) {
        AssistManager.reportToken(str);
    }
}
