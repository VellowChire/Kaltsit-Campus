package org.android.agoo.honor;

import com.hihonor.push.sdk.HonorMessageService;
import com.hihonor.push.sdk.HonorPushDataMsg;
import org.android.agoo.assist.AssistManager;

/* JADX INFO: loaded from: classes8.dex */
public class HonorMsgService extends HonorMessageService {
    protected static final String HONOR_TOKEN = "HONOR_TOKEN";
    protected static final String MSG_SOURCE = "honor";
    private static final String TAG = "HonorMsgService";

    @Override // com.hihonor.push.sdk.HonorMessageService
    public void onMessageReceived(HonorPushDataMsg honorPushDataMsg) {
        AssistManager.reportMessage(honorPushDataMsg.getData());
    }

    @Override // com.hihonor.push.sdk.HonorMessageService
    public void onNewToken(String str) {
        AssistManager.reportToken(str);
    }
}
