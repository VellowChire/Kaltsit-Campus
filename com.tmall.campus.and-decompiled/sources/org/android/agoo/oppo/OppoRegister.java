package org.android.agoo.oppo;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.msp.push.HeytapPushManager;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.control.NotifManager;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class OppoRegister {
    public static Context mContext;

    public static void register(Context context, String str, String str2) {
        try {
            Context applicationContext = context.getApplicationContext();
            mContext = applicationContext;
            if (!UtilityImpl.isMainProcess(applicationContext)) {
                ALog.m78457i("OppoPush", "not in main process, return", new Object[0]);
                return;
            }
            Context context2 = mContext;
            HeytapPushManager.init(context2, (context2.getApplicationInfo().flags & 2) != 0);
            if (!HeytapPushManager.isSupportPush()) {
                ALog.m78457i("OppoPush", "not support oppo push", new Object[0]);
                return;
            }
            BaseNotifyClickActivity.addNotifyListener(new OppoMsgParseImpl());
            ALog.m78457i("OppoPush", "register oppo begin ", new Object[0]);
            HeytapPushManager.register(mContext, str, str2, new ICallBackResultService() { // from class: org.android.agoo.oppo.OppoRegister.1
                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onRegister(int i, String str3) {
                    ALog.m78457i("OppoPush", "onRegister regid=" + str3, new Object[0]);
                    OppoRegister.reportToken(OppoRegister.mContext, str3);
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onUnRegister(int i) {
                    ALog.m78456e("OppoPush", "onUnRegister code=" + i, new Object[0]);
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onSetPushTime(int i, String str3) {
                    ALog.m78457i("OppoPush", "onSetPushTime", new Object[0]);
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onGetPushStatus(int i, int i2) {
                    ALog.m78457i("OppoPush", "onGetPushStatus", new Object[0]);
                }

                @Override // com.heytap.msp.push.callback.ICallBackResultService
                public void onGetNotificationStatus(int i, int i2) {
                    ALog.m78457i("OppoPush", "onGetNotificationStatus", new Object[0]);
                }
            });
        } catch (Throwable th) {
            ALog.m78455e("OppoPush", "register error", th, new Object[0]);
        }
    }

    public static void reportToken(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        NotifManager notifManager = new NotifManager();
        notifManager.init(context.getApplicationContext());
        notifManager.reportThirdPushToken(str, "OPPO_TOKEN", true);
    }

    public static class OppoMsgParseImpl implements BaseNotifyClickActivity.INotifyListener {
        @Override // com.taobao.agoo.BaseNotifyClickActivity.INotifyListener
        public String parseMsgFromIntent(Intent intent) {
            String stringExtra = null;
            if (intent == null) {
                ALog.m78456e("OppoMsgParseImpl", "parseMsgFromIntent null", new Object[0]);
                return null;
            }
            try {
                stringExtra = intent.getStringExtra(AgooConstants.MESSAGE_OPPO_PAYLOAD);
                ALog.m78457i("OppoMsgParseImpl", "parseMsgFromIntent", "msg", stringExtra);
                return stringExtra;
            } catch (Throwable th) {
                ALog.m78455e("OppoMsgParseImpl", "parseMsgFromIntent", th, new Object[0]);
                return stringExtra;
            }
        }

        @Override // com.taobao.agoo.BaseNotifyClickActivity.INotifyListener
        public String getMsgSource() {
            return "oppo";
        }
    }
}
