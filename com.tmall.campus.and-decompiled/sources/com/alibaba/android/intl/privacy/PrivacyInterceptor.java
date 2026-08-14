package com.alibaba.android.intl.privacy;

import android.content.Context;
import android.util.Log;
import com.alibaba.android.intl.privacy.interfaces.PrivacyControlInterface;

/* JADX INFO: loaded from: classes2.dex */
public class PrivacyInterceptor {
    public static PrivacyControlInterface mPrivacyControlImpl;

    public static PrivacyControlInterface getPrivacyControlImpl() {
        return mPrivacyControlImpl;
    }

    public static void init(PrivacyControlInterface privacyControlInterface) {
        mPrivacyControlImpl = privacyControlInterface;
    }

    public static boolean intercept(Context context) {
        if (mPrivacyControlImpl == null) {
            Log.d("PrivacyInterceptor", "please set PrivacyControlInterfaceImpl for PrivacyControlInterface before intercept");
            return false;
        }
        String currentProcessName = ProcessUtil.getCurrentProcessName(context);
        if (currentProcessName.contains(":privacy")) {
            Log.d("PrivacyInterceptor", "This is Process_Privacy,Just Ignore App Init");
            return true;
        }
        if (!PrivacyUtil.isNeedShowPrivacyDialog(context)) {
            return false;
        }
        Log.d("PrivacyInterceptor", "isAgreePrivacy is false,Just Ignore App Init");
        boolean zIsBackgroundStartup = HookUtil.isBackgroundStartup();
        Log.d("PrivacyInterceptor", currentProcessName);
        Log.d("PrivacyInterceptor", "isBackgroundStartup is " + zIsBackgroundStartup);
        if (zIsBackgroundStartup) {
            Log.d("PrivacyInterceptor", "isBackgroundStartup is true,Just Quit App");
            System.exit(0);
        } else {
            Log.d("PrivacyInterceptor", "Start hook NewActivity In Instrumentation");
            HookUtil.hookInstrumentation(context);
        }
        return true;
    }
}
