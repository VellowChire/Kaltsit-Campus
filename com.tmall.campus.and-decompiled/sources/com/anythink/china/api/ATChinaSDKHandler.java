package com.anythink.china.api;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.anythink.china.activity.TransparentActivity;
import com.anythink.odopt.api.ATOaidHandler;
import com.anythink.odopt.api.OaidSDKCallbackListener;
import com.luck.picture.lib.config.FileSizeUnit;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class ATChinaSDKHandler {
    public static void requestPermissionIfNecessary(Context context) {
        String[] strArr = {"android.permission.READ_PHONE_STATE", "android.permission.WRITE_EXTERNAL_STORAGE"};
        if (context != null) {
            int iNextInt = new Random().nextInt(FileSizeUnit.ACCURATE_GB);
            Intent intent = new Intent(context, (Class<?>) TransparentActivity.class);
            intent.putExtra("type", 1000);
            intent.putExtra(TransparentActivity.f10212b, iNextInt);
            intent.putExtra(TransparentActivity.f10214d, strArr);
            intent.setFlags(268435456);
            context.startActivity(intent);
            return;
        }
        Log.i("PermissionManager", "Build.VERSION.SDK_INT below 23 does not require permission");
    }

    public static void handleInitOaidSDK(Context context, OaidSDKCallbackListener oaidSDKCallbackListener) {
        try {
            ATOaidHandler.handleInitOaidSDK(context, oaidSDKCallbackListener);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void setAllowUseMdidSDK(boolean z) {
        try {
            ATOaidHandler.setAllowUseMdidSDK(z);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
