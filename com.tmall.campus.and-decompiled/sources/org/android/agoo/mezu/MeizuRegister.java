package org.android.agoo.mezu;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushsdk.PushManager;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class MeizuRegister {
    public static Context mContext;

    public static void register(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            if (!MzSystemUtils.isBrandMeizu(context)) {
                ALog.m78457i("MeizuPush", "not meizu return", new Object[0]);
                return;
            }
            Context applicationContext = context.getApplicationContext();
            mContext = applicationContext;
            if (!UtilityImpl.isMainProcess(applicationContext)) {
                ALog.m78457i("MeizuPush", "not in main process, return", new Object[0]);
            } else {
                BaseNotifyClickActivity.addNotifyListener(new MeizuMsgParseImpl());
                PushManager.register(mContext, str, str2);
            }
        } catch (Throwable th) {
            ALog.m78455e("MeizuPush", "register", th, new Object[0]);
        }
    }

    public static class MeizuMsgParseImpl implements BaseNotifyClickActivity.INotifyListener {
        @Override // com.taobao.agoo.BaseNotifyClickActivity.INotifyListener
        public String parseMsgFromIntent(Intent intent) {
            String stringExtra = null;
            if (intent == null) {
                ALog.m78456e("MeizuPush", "parseMsgFromIntent null", new Object[0]);
                return null;
            }
            try {
                stringExtra = intent.getStringExtra(AgooConstants.MESSAGE_MEIZU_PAYLOAD);
                ALog.m78457i("MeizuPush", "parseMsgFromIntent", "msg", stringExtra);
                return stringExtra;
            } catch (Throwable th) {
                ALog.m78455e("MeizuPush", "parseMsgFromIntent", th, new Object[0]);
                return stringExtra;
            }
        }

        @Override // com.taobao.agoo.BaseNotifyClickActivity.INotifyListener
        public String getMsgSource() {
            return AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU;
        }
    }
}
