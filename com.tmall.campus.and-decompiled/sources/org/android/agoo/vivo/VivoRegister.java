package org.android.agoo.vivo;

import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import org.android.agoo.control.NotifManager;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class VivoRegister {
    public static Context mContext;
    public static VivoBadgeReceiver vivoBadgeReceiver;

    public static void register(final Context context) {
        if (context == null) {
            return;
        }
        try {
            mContext = context.getApplicationContext();
            if (!UtilityImpl.isMainProcess(context)) {
                ALog.m78457i("VivoRegister", "not in main process, return", new Object[0]);
                return;
            }
            if (PushClient.getInstance(context).isSupport()) {
                ALog.m78454d("VivoRegister", "register start", new Object[0]);
                BaseNotifyClickActivity.addNotifyListener(new VivoMsgParseImpl());
                PushClient.getInstance(context).initialize();
                PushClient.getInstance(context).turnOnPush(new IPushActionListener() { // from class: org.android.agoo.vivo.VivoRegister.1
                    @Override // com.vivo.push.IPushActionListener
                    public void onStateChanged(int i) {
                        ALog.m78454d("VivoRegister", "turnOnPush", "state", Integer.valueOf(i));
                        if (i == 0) {
                            String regId = PushClient.getInstance(context).getRegId();
                            if (TextUtils.isEmpty(regId)) {
                                return;
                            }
                            NotifManager notifManager = new NotifManager();
                            notifManager.init(context.getApplicationContext());
                            notifManager.reportThirdPushToken(regId, "VIVO_TOKEN", "1.1.5", true);
                        }
                    }
                });
                vivoBadgeReceiver = new VivoBadgeReceiver();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("msg.action.ACTION_MPM_MESSAGE_BOX_UNREAD");
                LocalBroadcastManager.getInstance(context).registerReceiver(vivoBadgeReceiver, intentFilter);
                return;
            }
            ALog.m78456e("VivoRegister", "this device is not support vivo push", new Object[0]);
        } catch (Throwable th) {
            ALog.m78455e("VivoRegister", "register", th, new Object[0]);
        }
    }
}
