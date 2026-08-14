package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24381ii;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class PushMessageHelper {
    public static int pushMode;

    public static MiPushCommandMessage generateCommandMessage(String str, List<String> list, long j, String str2, String str3) {
        MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
        miPushCommandMessage.setCommand(str);
        miPushCommandMessage.setCommandArguments(list);
        miPushCommandMessage.setResultCode(j);
        miPushCommandMessage.setReason(str2);
        miPushCommandMessage.setCategory(str3);
        return miPushCommandMessage;
    }

    public static MiPushMessage generateMessage(C24381ii c24381ii, C24364hs c24364hs, boolean z) {
        MiPushMessage miPushMessage = new MiPushMessage();
        miPushMessage.setMessageId(c24381ii.m85641a());
        if (!TextUtils.isEmpty(c24381ii.m85650d())) {
            miPushMessage.setMessageType(1);
            miPushMessage.setAlias(c24381ii.m85650d());
        } else if (!TextUtils.isEmpty(c24381ii.m85648c())) {
            miPushMessage.setMessageType(2);
            miPushMessage.setTopic(c24381ii.m85648c());
        } else if (TextUtils.isEmpty(c24381ii.m85654f())) {
            miPushMessage.setMessageType(0);
        } else {
            miPushMessage.setMessageType(3);
            miPushMessage.setUserAccount(c24381ii.m85654f());
        }
        miPushMessage.setCategory(c24381ii.m85652e());
        if (c24381ii.m85640a() != null) {
            miPushMessage.setContent(c24381ii.m85640a().m85241c());
        }
        if (c24364hs != null) {
            if (TextUtils.isEmpty(miPushMessage.getMessageId())) {
                miPushMessage.setMessageId(c24364hs.m85267a());
            }
            if (TextUtils.isEmpty(miPushMessage.getTopic())) {
                miPushMessage.setTopic(c24364hs.m85277b());
            }
            miPushMessage.setDescription(c24364hs.m85289d());
            miPushMessage.setTitle(c24364hs.m85285c());
            miPushMessage.setNotifyType(c24364hs.m85260a());
            miPushMessage.setNotifyId(c24364hs.m85282c());
            miPushMessage.setPassThrough(c24364hs.m85274b());
            miPushMessage.setExtra(c24364hs.m85268a());
        }
        miPushMessage.setNotified(z);
        return miPushMessage;
    }

    public static int getPushMode(Context context) {
        if (pushMode == 0) {
            setPushMode(isUseCallbackPushMode(context) ? 1 : 2);
        }
        return pushMode;
    }

    public static boolean isIntentAvailable(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (listQueryBroadcastReceivers != null) {
                if (!listQueryBroadcastReceivers.isEmpty()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    public static boolean isUseCallbackPushMode(Context context) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setClassName(context.getPackageName(), "com.xiaomi.mipush.sdk.PushServiceReceiver");
        return isIntentAvailable(context, intent);
    }

    public static void sendCommandMessageBroadcast(Context context, MiPushCommandMessage miPushCommandMessage) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        intent.putExtra(RemoteMessageConst.MSGTYPE, 3);
        intent.putExtra("key_command", miPushCommandMessage);
        new PushServiceReceiver().onReceive(context, intent);
    }

    public static void setPushMode(int i) {
        pushMode = i;
    }
}
