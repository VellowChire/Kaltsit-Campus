package com.heytap.mcssdk.p838d;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.mcssdk.C12355d;
import com.heytap.mcssdk.p840f.C12363a;
import com.heytap.mcssdk.p840f.C12365c;
import com.heytap.msp.push.mode.BaseMode;
import com.heytap.msp.push.mode.DataMessage;
import com.taobao.tao.log.statistics.TLogEventConst;

/* JADX INFO: renamed from: com.heytap.mcssdk.d.b */
/* JADX INFO: loaded from: classes4.dex */
public class C12357b extends AbstractC12358c {
    @Override // com.heytap.mcssdk.p838d.InterfaceC12359d
    /* JADX INFO: renamed from: a */
    public BaseMode mo55986a(Context context, int i, Intent intent) {
        if (4103 != i && 4098 != i) {
            return null;
        }
        BaseMode baseModeM55988a = m55988a(intent);
        C12355d.m55946k().m55957a((DataMessage) baseModeM55988a, "push_transmit", i);
        return baseModeM55988a;
    }

    /* JADX INFO: renamed from: a */
    public BaseMode m55988a(Intent intent) {
        try {
            DataMessage dataMessage = new DataMessage();
            dataMessage.setMessageID(C12363a.m55996b(intent.getStringExtra("messageID")));
            dataMessage.setTaskID(C12363a.m55996b(intent.getStringExtra(TLogEventConst.PARAM_TASK_ID)));
            dataMessage.setAppPackage(C12363a.m55996b(intent.getStringExtra("appPackage")));
            dataMessage.setTitle(C12363a.m55996b(intent.getStringExtra("title")));
            dataMessage.setContent(C12363a.m55996b(intent.getStringExtra("content")));
            dataMessage.setDescription(C12363a.m55996b(intent.getStringExtra("description")));
            String strM55996b = C12363a.m55996b(intent.getStringExtra("notifyID"));
            dataMessage.setNotifyID(TextUtils.isEmpty(strM55996b) ? 0 : Integer.parseInt(strM55996b));
            return dataMessage;
        } catch (Exception e) {
            C12365c.m55999b("OnHandleIntent--" + e.getMessage());
            return null;
        }
    }
}
