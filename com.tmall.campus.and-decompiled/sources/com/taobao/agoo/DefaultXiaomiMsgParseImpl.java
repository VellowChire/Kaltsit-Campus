package com.taobao.agoo;

import android.content.Intent;
import com.taobao.accs.utl.ALog;
import com.taobao.agoo.BaseNotifyClickActivity;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultXiaomiMsgParseImpl implements BaseNotifyClickActivity.INotifyListener {
    @Override // com.taobao.agoo.BaseNotifyClickActivity.INotifyListener
    public String parseMsgFromIntent(Intent intent) {
        try {
            int i = PushMessageHelper.pushMode;
            String str = (String) PushMessageHelper.class.getField("KEY_MESSAGE").get(null);
            if (intent.getSerializableExtra(str) != null) {
                return (String) MiPushMessage.class.getMethod("getContent", new Class[0]).invoke(MiPushMessage.class.cast(intent.getSerializableExtra(str)), new Object[0]);
            }
            return null;
        } catch (Throwable th) {
            ALog.m78455e("DefaultXiaomiMsgParseImpl", "parseMsgFromIntent", th, new Object[0]);
            return null;
        }
    }

    @Override // com.taobao.agoo.BaseNotifyClickActivity.INotifyListener
    public String getMsgSource() {
        return "xiaomi";
    }
}
