package org.android.agoo.honor;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.hihonor.push.sdk.HonorPushCallback;
import com.hihonor.push.sdk.HonorPushClient;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import org.android.agoo.control.NotifManager;

/* JADX INFO: loaded from: classes8.dex */
public class HonorRegister {
    private static final String TAG = "HonorRegister";

    public static void register(Context context) {
        try {
            if (!UtilityImpl.isMainProcess(context)) {
                ALog.m78456e(TAG, "register not in main process, return", new Object[0]);
                return;
            }
            final Context applicationContext = context.getApplicationContext();
            if (!isSupport(applicationContext)) {
                ALog.m78456e(TAG, "register checkDevice false", new Object[0]);
            } else {
                BaseNotifyClickActivity.addNotifyListener(new HonorMsgParseImpl());
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: org.android.agoo.honor.HonorRegister.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ALog.m78457i(HonorRegister.TAG, "register begin", new Object[0]);
                        HonorRegister.getToken(applicationContext);
                    }
                }, 5000L);
            }
        } catch (Throwable th) {
            ALog.m78455e(TAG, "register", th, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void getToken(final Context context) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.honor.HonorRegister.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    HonorPushClient.getInstance().init(context, false);
                    HonorPushClient.getInstance().getPushToken(new HonorPushCallback<String>() { // from class: org.android.agoo.honor.HonorRegister.2.1
                        @Override // com.hihonor.push.sdk.HonorPushCallback
                        public void onSuccess(String str) {
                            ALog.m78457i(HonorRegister.TAG, "onToken", "token", str);
                            if (TextUtils.isEmpty(str)) {
                                return;
                            }
                            NotifManager notifManager = new NotifManager();
                            notifManager.init(context);
                            notifManager.reportThirdPushToken(str, "HONOR_TOKEN");
                        }

                        @Override // com.hihonor.push.sdk.HonorPushCallback
                        public void onFailure(int i, String str) {
                            ALog.m78456e(HonorRegister.TAG, "onToken failed!", "code", Integer.valueOf(i), "msg", str);
                        }
                    });
                } catch (Exception e) {
                    ALog.m78455e(HonorRegister.TAG, "getToken failed.", e, new Object[0]);
                }
            }
        });
    }

    private static boolean isSupport(Context context) {
        try {
            boolean zCheckSupportHonorPush = HonorPushClient.getInstance().checkSupportHonorPush(context);
            ALog.m78456e(TAG, "init honor:" + zCheckSupportHonorPush, new Object[0]);
            return zCheckSupportHonorPush;
        } catch (Exception unused) {
            ALog.m78456e(TAG, "init callback is null", new Object[0]);
            return false;
        }
    }
}
