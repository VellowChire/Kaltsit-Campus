package com.alibaba.android.intl.privacy;

import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.util.Log;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class HookUtil {
    public static void hookInstrumentation(Context context) {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getDeclaredMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mInstrumentation");
            declaredField.setAccessible(true);
            declaredField.set(objInvoke, new ProxyInstrumentation((Instrumentation) declaredField.get(objInvoke), context));
        } catch (Throwable th) {
            Log.d("HookUtil", th.toString());
        }
    }

    public static boolean isBackgroundStartup() {
        try {
            MessageQueue queue = Looper.getMainLooper().getQueue();
            Field declaredField = MessageQueue.class.getDeclaredField("mMessages");
            declaredField.setAccessible(true);
            Message message = (Message) declaredField.get(queue);
            int i = 0;
            boolean z = false;
            while (i < 5 && message != null) {
                if (!isBackgroundMessage(message)) {
                    return false;
                }
                Field declaredField2 = Message.class.getDeclaredField("next");
                declaredField2.setAccessible(true);
                message = (Message) declaredField2.get(message);
                i++;
                z = true;
            }
            if (z) {
                return true;
            }
        } catch (Throwable unused) {
        }
        Log.d("HookUtil", "isBackgroundStartup in last case.");
        return false;
    }

    public static boolean isBackgroundMessage(Message message) {
        Object obj;
        if (message == null || (obj = message.obj) == null) {
            return false;
        }
        Log.d("HookUtil", "isBackgroundMessage case " + obj.getClass().getSimpleName());
        switch (obj.getClass().getSimpleName()) {
            case "CreateServiceData":
            case "ServiceArgsData":
            case "ReceiverData":
            case "BindServiceData":
                return true;
            case "ClientTransaction":
                return isBackgroundClientTransaction(obj);
            default:
                return false;
        }
    }

    public static boolean isBackgroundClientTransaction(Object obj) {
        try {
            Field declaredField = obj.getClass().getDeclaredField("mActivityCallbacks");
            declaredField.setAccessible(true);
            List list = (List) declaredField.get(obj);
            if (list != null && !list.isEmpty()) {
                boolean z = false;
                for (Object obj2 : list) {
                    Log.e("HookUtil", "handleClientTransaction case " + obj2.getClass().getSimpleName());
                    if ("LaunchActivityItem".equals(obj2.getClass().getSimpleName())) {
                        return false;
                    }
                    z = true;
                }
                if (z) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static Intent wrapperIntent(Intent intent, Intent intent2) {
        intent.putExtra("INTENT_ORI_INTENT_DATA", intent2);
        intent.putExtra("INTENT_ORI_CLASS_NAME", intent2.getComponent().getClassName());
        return intent;
    }

    public static String getIntentOriClassName(Intent intent) {
        if (intent != null) {
            return intent.getStringExtra("INTENT_ORI_CLASS_NAME");
        }
        return null;
    }

    public static Intent getIntentOriIntentData(Intent intent) {
        if (intent != null) {
            return (Intent) intent.getParcelableExtra("INTENT_ORI_INTENT_DATA");
        }
        return null;
    }
}
