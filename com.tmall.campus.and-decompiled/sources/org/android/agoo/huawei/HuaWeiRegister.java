package org.android.agoo.huawei;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.push.HmsMessaging;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.BaseNotifyClickActivity;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.control.NotifManager;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class HuaWeiRegister {
    public static boolean isChannelRegister = false;

    public static void register(Context context) {
        registerBundle(context, false);
    }

    public static void registerBundle(final Context context, boolean z) {
        try {
            isChannelRegister = z;
            if (!z && !UtilityImpl.isMainProcess(context)) {
                ALog.m78456e("HuaWeiRegister", "register not in main process, return", new Object[0]);
            } else if (!checkDevice()) {
                ALog.m78456e("HuaWeiRegister", "register checkDevice false", new Object[0]);
            } else {
                BaseNotifyClickActivity.addNotifyListener(new HuaweiMsgParseImpl());
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: org.android.agoo.huawei.HuaWeiRegister.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ALog.m78457i("HuaWeiRegister", "register begin", "isChannel", Boolean.valueOf(HuaWeiRegister.isChannelRegister));
                        HuaWeiRegister.getToken(context.getApplicationContext());
                    }
                }, 5000L);
            }
        } catch (Throwable th) {
            ALog.m78455e("HuaWeiRegister", "register", th, new Object[0]);
        }
    }

    public static void getToken(final Context context) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.huawei.HuaWeiRegister.2
            @Override // java.lang.Runnable
            public void run() {
                String token;
                try {
                    String string = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("com.huawei.hms.client.appid");
                    String strReplace = TextUtils.isEmpty(string) ? "" : string.replace("appid=", "");
                    ALog.m78457i("HuaWeiRegister", "onToken", "appId", strReplace);
                    if (TextUtils.isEmpty(strReplace)) {
                        token = HmsInstanceId.getInstance(context).getToken();
                    } else {
                        token = HmsInstanceId.getInstance(context).getToken(strReplace, HmsMessaging.DEFAULT_TOKEN_SCOPE);
                    }
                    if (TextUtils.isEmpty(token)) {
                        return;
                    }
                    ALog.m78457i("HuaWeiRegister", "onToken", "token", token);
                    NotifManager notifManager = new NotifManager();
                    notifManager.init(context);
                    notifManager.reportThirdPushToken(token, "HW_TOKEN");
                } catch (Exception e) {
                    Log.e("HuaWeiRegister", "getToken failed.", e);
                }
            }
        });
    }

    public static boolean checkDevice() {
        String str = Build.BRAND;
        return str.equalsIgnoreCase(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) || str.equalsIgnoreCase("honor");
    }
}
