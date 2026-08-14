package com.taobao.accs.init;

import android.app.Application;
import android.text.TextUtils;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class Launcher_Login implements Serializable {
    public void init(final Application application, final HashMap<String, Object> map) {
        ALog.m78457i("Launcher_Login", "login", new Object[0]);
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.init.Launcher_Login.1
            /* JADX WARN: Removed duplicated region for block: B:26:0x0059 A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:24:0x0053, B:26:0x0059, B:29:0x0065, B:23:0x004c), top: B:33:0x004c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                String str;
                Throwable th;
                int iIntValue;
                String str2;
                try {
                    iIntValue = ((Integer) map.get("envIndex")).intValue();
                    str = (String) map.get("onlineAppKey");
                } catch (Throwable th2) {
                    str = null;
                    th = th2;
                }
                try {
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        ALog.m78455e("Launcher_Login", "login get param error", th, new Object[0]);
                    } catch (Throwable th4) {
                        ALog.m78455e("Launcher_Login", "login", th4, new Object[0]);
                        return;
                    }
                }
                if (iIntValue == 1) {
                    str2 = (String) map.get("preAppKey");
                } else {
                    if ((iIntValue == 2) | (iIntValue == 3)) {
                        str2 = (String) map.get("dailyAppkey");
                    }
                    if (TextUtils.isEmpty(str)) {
                        ALog.m78456e("Launcher_Login", "login get appkey null", new Object[0]);
                        str = "21646297";
                    }
                    Launcher_InitAccs.mContext = application;
                    Launcher_InitAccs.mAppkey = str;
                    Launcher_InitAccs.mForceBindUser = true;
                    Launcher_InitAccs.mUserId = (String) map.get("userId");
                    Launcher_InitAccs.mSid = (String) map.get("sid");
                    ACCSClient.getAccsClient().bindApp((String) map.get("ttid"), Launcher_InitAccs.mAppReceiver);
                }
                str = str2;
                if (TextUtils.isEmpty(str)) {
                }
                Launcher_InitAccs.mContext = application;
                Launcher_InitAccs.mAppkey = str;
                Launcher_InitAccs.mForceBindUser = true;
                Launcher_InitAccs.mUserId = (String) map.get("userId");
                Launcher_InitAccs.mSid = (String) map.get("sid");
                ACCSClient.getAccsClient().bindApp((String) map.get("ttid"), Launcher_InitAccs.mAppReceiver);
            }
        });
    }
}
