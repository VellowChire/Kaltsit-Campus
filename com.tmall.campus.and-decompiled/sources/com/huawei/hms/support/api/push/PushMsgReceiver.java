package com.huawei.hms.support.api.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.C12707i;
import com.huawei.hms.push.C12718t;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;

/* JADX INFO: loaded from: classes5.dex */
public class PushMsgReceiver extends BroadcastReceiver {
    /* JADX INFO: renamed from: a */
    public static void m57315a(Context context, Intent intent) {
        if (intent.hasExtra("selfshow_info")) {
            if (!C12718t.m57286a(context)) {
                HMSLog.m57339i("PushMsgReceiver", context.getPackageName() + " disable display notification.");
            }
            C12707i.m57189a(context, intent);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || context == null) {
            return;
        }
        HMSLog.m57339i("PushMsgReceiver", "push receive broadcast message, Intent:" + intent.getAction() + " pkgName:" + context.getPackageName());
        try {
            intent.getStringExtra("TestIntent");
            String action = intent.getAction();
            if (ResourceLoaderUtil.getmContext() == null) {
                ResourceLoaderUtil.setmContext(context.getApplicationContext());
            }
            if ("com.huawei.intent.action.PUSH_DELAY_NOTIFY".equals(action) || ("com.huawei.intent.action.PUSH".equals(action) && HwBuildEx.VERSION.EMUI_SDK_INT < 10)) {
                m57315a(context, intent);
                return;
            }
            HMSLog.m57339i("PushMsgReceiver", "message can't be recognised:" + intent.toUri(0));
        } catch (Exception unused) {
            HMSLog.m57337e("PushMsgReceiver", "intent has some error");
        }
    }
}
