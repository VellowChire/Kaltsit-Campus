package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.IBinder;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.mipush.sdk.MessageHandleService;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.push.C24278el;
import com.xiaomi.push.C24355hj;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.C24526t;
import com.xiaomi.push.EnumC24286ev;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes8.dex */
public class PushMessageHandler extends BaseService {

    /* JADX INFO: renamed from: a */
    public static List<MiPushClient.ICallbackResult> f75925a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public static List<MiPushClient.MiPushClientCallback> f75927b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public static ThreadPoolExecutor f75926a = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: com.xiaomi.mipush.sdk.PushMessageHandler$a */
    public interface InterfaceC24115a extends Serializable {
    }

    /* JADX INFO: renamed from: a */
    public static void m83804a() {
        synchronized (f75927b) {
            f75927b.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83805a(long j, String str, String str2) {
        synchronized (f75927b) {
            try {
                Iterator<MiPushClient.MiPushClientCallback> it = f75927b.iterator();
                while (it.hasNext()) {
                    it.next().onInitializeResult(j, str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83806a(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) PushMessageHandler.class));
        try {
            context.startService(intent);
        } catch (Exception e) {
            AbstractC24090b.m83710a(e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83807a(Context context, Intent intent) {
        AbstractC24090b.m83717c("addjob PushMessageHandler " + intent);
        if (intent != null) {
            m83822c(context, intent);
            m83806a(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83808a(Context context, Intent intent, ResolveInfo resolveInfo, boolean z) {
        try {
            MessageHandleService.C24108a c24108a = new MessageHandleService.C24108a(intent, (PushMessageReceiver) C24526t.m86352a(context, resolveInfo.activityInfo.name).newInstance());
            if (z) {
                MessageHandleService.m83781a(context.getApplicationContext(), c24108a);
            } else {
                MessageHandleService.addJob(context.getApplicationContext(), c24108a);
            }
            MessageHandleService.m83780a(context, new Intent(context.getApplicationContext(), (Class<?>) MessageHandleService.class));
        } catch (Throwable th) {
            AbstractC24090b.m83713a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83809a(Context context, MiPushCommandMessage miPushCommandMessage) {
        synchronized (f75925a) {
            try {
                for (MiPushClient.ICallbackResult iCallbackResult : f75925a) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83810a(Context context, MiPushMessage miPushMessage) {
        synchronized (f75927b) {
            try {
                for (MiPushClient.MiPushClientCallback miPushClientCallback : f75927b) {
                    if (m83816a(miPushMessage.getCategory(), miPushClientCallback.getCategory())) {
                        miPushClientCallback.onReceiveMessage(miPushMessage.getContent(), miPushMessage.getAlias(), miPushMessage.getTopic(), miPushMessage.isNotified());
                        miPushClientCallback.onReceiveMessage(miPushMessage);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83811a(Context context, InterfaceC24115a interfaceC24115a) {
        if (interfaceC24115a instanceof MiPushMessage) {
            m83810a(context, (MiPushMessage) interfaceC24115a);
            return;
        }
        if (interfaceC24115a instanceof MiPushCommandMessage) {
            MiPushCommandMessage miPushCommandMessage = (MiPushCommandMessage) interfaceC24115a;
            String command = miPushCommandMessage.getCommand();
            String str = null;
            if (EnumC24286ev.COMMAND_REGISTER.f76528a.equals(command)) {
                List<String> commandArguments = miPushCommandMessage.getCommandArguments();
                if (commandArguments != null && !commandArguments.isEmpty()) {
                    str = commandArguments.get(0);
                }
                m83805a(miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), str);
                return;
            }
            if (EnumC24286ev.COMMAND_SET_ALIAS.f76528a.equals(command) || EnumC24286ev.COMMAND_UNSET_ALIAS.f76528a.equals(command) || EnumC24286ev.COMMAND_SET_ACCEPT_TIME.f76528a.equals(command)) {
                m83813a(context, miPushCommandMessage.getCategory(), command, miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), miPushCommandMessage.getCommandArguments());
                return;
            }
            if (EnumC24286ev.COMMAND_SUBSCRIBE_TOPIC.f76528a.equals(command)) {
                List<String> commandArguments2 = miPushCommandMessage.getCommandArguments();
                if (commandArguments2 != null && !commandArguments2.isEmpty()) {
                    str = commandArguments2.get(0);
                }
                m83812a(context, miPushCommandMessage.getCategory(), miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), str);
                return;
            }
            if (EnumC24286ev.COMMAND_UNSUBSCRIBE_TOPIC.f76528a.equals(command)) {
                List<String> commandArguments3 = miPushCommandMessage.getCommandArguments();
                if (commandArguments3 != null && !commandArguments3.isEmpty()) {
                    str = commandArguments3.get(0);
                }
                m83820b(context, miPushCommandMessage.getCategory(), miPushCommandMessage.getResultCode(), miPushCommandMessage.getReason(), str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83812a(Context context, String str, long j, String str2, String str3) {
        synchronized (f75927b) {
            try {
                for (MiPushClient.MiPushClientCallback miPushClientCallback : f75927b) {
                    if (m83816a(str, miPushClientCallback.getCategory())) {
                        miPushClientCallback.onSubscribeResult(j, str2, str3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83813a(Context context, String str, String str2, long j, String str3, List<String> list) {
        synchronized (f75927b) {
            try {
                for (MiPushClient.MiPushClientCallback miPushClientCallback : f75927b) {
                    if (m83816a(str, miPushClientCallback.getCategory())) {
                        miPushClientCallback.onCommandResult(str2, j, str3, list);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83814a(MiPushClient.ICallbackResult iCallbackResult) {
        synchronized (f75925a) {
            try {
                if (!f75925a.contains(iCallbackResult)) {
                    f75925a.add(iCallbackResult);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83815a(MiPushClient.MiPushClientCallback miPushClientCallback) {
        synchronized (f75927b) {
            try {
                if (!f75927b.contains(miPushClientCallback)) {
                    f75927b.add(miPushClientCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83816a(String str, String str2) {
        return (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || TextUtils.equals(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m83817b() {
        synchronized (f75925a) {
            f75925a.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m83818b(Context context) {
        try {
            Intent intent = new Intent();
            intent.setPackage(context.getPackageName());
            intent.setAction("action_clicked_activity_finish");
            context.sendBroadcast(intent, C24140d.m83955a(context));
        } catch (Exception e) {
            AbstractC24090b.m83710a("callback sync error" + e);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m83819b(Context context, Intent intent) {
        boolean z = false;
        if (intent != null && intent.getBooleanExtra("is_clicked_activity_call", false)) {
            z = true;
        }
        try {
            ResolveInfo resolveInfo = null;
            if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
                C24151o.m83986a(context, intent, null);
            } else if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
                C24355hj c24355hj = new C24355hj();
                C24388ip.m85765a(c24355hj, intent.getByteArrayExtra("mipush_payload"));
                AbstractC24090b.m83717c("PushMessageHandler.onHandleIntent " + c24355hj.m85172d());
                MiTinyDataClient.upload(context, c24355hj);
            } else if (1 == PushMessageHelper.getPushMode(context)) {
                if (m83821b()) {
                    AbstractC24090b.m83718d("receive a message before application calling initialize");
                    if (z) {
                        m83818b(context);
                        return;
                    }
                    return;
                }
                InterfaceC24115a interfaceC24115aM83844a = C24127al.m83842a(context).m83844a(intent);
                if (interfaceC24115aM83844a != null) {
                    m83811a(context, interfaceC24115aM83844a);
                }
            } else if (!"com.xiaomi.mipush.sdk.SYNC_LOG".equals(intent.getAction())) {
                Intent intent2 = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
                intent2.setPackage(context.getPackageName());
                intent2.putExtras(intent);
                try {
                    List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent2, 32);
                    if (listQueryBroadcastReceivers != null) {
                        Iterator<ResolveInfo> it = listQueryBroadcastReceivers.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            ResolveInfo next = it.next();
                            ActivityInfo activityInfo = next.activityInfo;
                            if (activityInfo != null && activityInfo.packageName.equals(context.getPackageName()) && PushMessageReceiver.class.isAssignableFrom(C24526t.m86352a(context, next.activityInfo.name))) {
                                resolveInfo = next;
                                break;
                            }
                        }
                    }
                    if (resolveInfo != null) {
                        m83808a(context, intent2, resolveInfo, z);
                    } else {
                        AbstractC24090b.m83718d("cannot find the receiver to handler this message, check your manifest");
                        C24278el.m84713a(context).m84717a(context.getPackageName(), intent, AgooConstants.ACK_BODY_NULL);
                    }
                } catch (Exception e) {
                    AbstractC24090b.m83713a(e);
                    C24278el.m84713a(context).m84717a(context.getPackageName(), intent, "9");
                }
            }
        } catch (Throwable th) {
            try {
                AbstractC24090b.m83713a(th);
                C24278el.m84713a(context).m84717a(context.getPackageName(), intent, "10");
                if (!z) {
                }
            } finally {
                if (z) {
                    m83818b(context);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m83820b(Context context, String str, long j, String str2, String str3) {
        synchronized (f75927b) {
            try {
                for (MiPushClient.MiPushClientCallback miPushClientCallback : f75927b) {
                    if (m83816a(str, miPushClientCallback.getCategory())) {
                        miPushClientCallback.onUnsubscribeResult(j, str2, str3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m83821b() {
        return f75927b.isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public static void m83822c(Context context, Intent intent) {
        if (intent == null || f75926a.isShutdown()) {
            return;
        }
        f75926a.execute(new RunnableC24126ak(context, intent));
    }

    @Override // com.xiaomi.mipush.sdk.BaseService
    /* JADX INFO: renamed from: a */
    public boolean mo83775a() {
        ThreadPoolExecutor threadPoolExecutor = f75926a;
        return (threadPoolExecutor == null || threadPoolExecutor.getQueue() == null || f75926a.getQueue().size() <= 0) ? false : true;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
        m83822c(getApplicationContext(), intent);
    }
}
