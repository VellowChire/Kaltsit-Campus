package org.android.agoo.xiaomi;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class MiPushRegistar {
    public static boolean checkDevice() {
        String str = Build.BRAND;
        return "Xiaomi".equalsIgnoreCase(str.toLowerCase()) || "Redmi".equalsIgnoreCase(str.toLowerCase());
    }

    public static void register(Context context, String str, String str2, boolean z) {
        try {
            if (!UtilityImpl.isMainProcess(context)) {
                ALog.m78456e("MiPushRegistar", "register not in main process, return", new Object[0]);
            } else if (checkDevice() || z) {
                ALog.m78457i("MiPushRegistar", "register begin", new Object[0]);
                BaseNotifyClickActivity.addNotifyListener(new XiaoMiNotifyListener());
                MiPushClient.registerPush(context, str, str2);
            }
        } catch (Throwable th) {
            ALog.m78455e("MiPushRegistar", "register", th, new Object[0]);
        }
    }

    public static void register(Context context, String str, String str2) {
        register(context, str, str2, false);
    }

    public static class XiaoMiNotifyListener implements BaseNotifyClickActivity.INotifyListener {
        public XiaoMiNotifyListener() {
        }

        @Override // com.taobao.agoo.BaseNotifyClickActivity.INotifyListener
        public String parseMsgFromIntent(Intent intent) {
            String content;
            try {
                content = ((MiPushMessage) intent.getSerializableExtra("key_message")).getContent();
            } catch (Exception unused) {
                content = null;
            }
            ALog.m78457i("MiPushRegistar", "parseMsgFromIntent", "msg", content);
            return content;
        }

        @Override // com.taobao.agoo.BaseNotifyClickActivity.INotifyListener
        public String getMsgSource() {
            return "xiaomi";
        }

        public String toString() {
            return "INotifyListener: " + getMsgSource();
        }
    }
}
