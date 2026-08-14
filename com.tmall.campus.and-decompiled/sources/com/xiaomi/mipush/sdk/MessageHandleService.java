package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.ali.user.mobile.exception.ErrorCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24278el;
import com.xiaomi.push.EnumC24286ev;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public class MessageHandleService extends BaseService {

    /* JADX INFO: renamed from: a */
    public static ConcurrentLinkedQueue<C24108a> f75908a = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: a */
    public static ExecutorService f75909a = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: com.xiaomi.mipush.sdk.MessageHandleService$a */
    public static class C24108a {

        /* JADX INFO: renamed from: a */
        public Intent f75910a;

        /* JADX INFO: renamed from: a */
        public PushMessageReceiver f75911a;

        public C24108a(Intent intent, PushMessageReceiver pushMessageReceiver) {
            this.f75911a = pushMessageReceiver;
            this.f75910a = intent;
        }

        /* JADX INFO: renamed from: a */
        public Intent m83784a() {
            return this.f75910a;
        }

        /* JADX INFO: renamed from: a */
        public PushMessageReceiver m83785a() {
            return this.f75911a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m83780a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        m83782b(context);
    }

    /* JADX INFO: renamed from: a */
    public static void m83781a(Context context, C24108a c24108a) {
        String[] stringArrayExtra;
        if (c24108a == null) {
            return;
        }
        try {
            PushMessageReceiver pushMessageReceiverM83785a = c24108a.m83785a();
            Intent intentM83784a = c24108a.m83784a();
            int intExtra = intentM83784a.getIntExtra(RemoteMessageConst.MSGTYPE, 1);
            if (intExtra == 1) {
                PushMessageHandler.InterfaceC24115a interfaceC24115aM83844a = C24127al.m83842a(context).m83844a(intentM83784a);
                int intExtra2 = intentM83784a.getIntExtra("eventMessageType", -1);
                if (interfaceC24115aM83844a == null) {
                    return;
                }
                if (interfaceC24115aM83844a instanceof MiPushMessage) {
                    MiPushMessage miPushMessage = (MiPushMessage) interfaceC24115aM83844a;
                    if (!miPushMessage.isArrivedMessage()) {
                        pushMessageReceiverM83785a.onReceiveMessage(context, miPushMessage);
                    }
                    if (miPushMessage.getPassThrough() == 1) {
                        C24278el.m84713a(context.getApplicationContext()).m84716a(context.getPackageName(), intentM83784a, 2004, (String) null);
                        AbstractC24090b.m83719e("begin execute onReceivePassThroughMessage from " + miPushMessage.getMessageId());
                        pushMessageReceiverM83785a.onReceivePassThroughMessage(context, miPushMessage);
                        return;
                    }
                    if (!miPushMessage.isNotified()) {
                        AbstractC24090b.m83719e("begin execute onNotificationMessageArrived from " + miPushMessage.getMessageId());
                        pushMessageReceiverM83785a.onNotificationMessageArrived(context, miPushMessage);
                        return;
                    }
                    if (intExtra2 == 1000) {
                        C24278el.m84713a(context.getApplicationContext()).m84716a(context.getPackageName(), intentM83784a, 1007, (String) null);
                    } else {
                        C24278el.m84713a(context.getApplicationContext()).m84716a(context.getPackageName(), intentM83784a, ErrorCode.USER_CANCEL, (String) null);
                    }
                    AbstractC24090b.m83719e("begin execute onNotificationMessageClicked from\u3000" + miPushMessage.getMessageId());
                    pushMessageReceiverM83785a.onNotificationMessageClicked(context, miPushMessage);
                    return;
                }
                if (!(interfaceC24115aM83844a instanceof MiPushCommandMessage)) {
                    return;
                }
                MiPushCommandMessage miPushCommandMessage = (MiPushCommandMessage) interfaceC24115aM83844a;
                AbstractC24090b.m83719e("begin execute onCommandResult, command=" + miPushCommandMessage.getCommand() + ", resultCode=" + miPushCommandMessage.getResultCode() + ", reason=" + miPushCommandMessage.getReason());
                pushMessageReceiverM83785a.onCommandResult(context, miPushCommandMessage);
                if (!TextUtils.equals(miPushCommandMessage.getCommand(), EnumC24286ev.COMMAND_REGISTER.f76528a)) {
                    return;
                }
                pushMessageReceiverM83785a.onReceiveRegisterResult(context, miPushCommandMessage);
                PushMessageHandler.m83809a(context, miPushCommandMessage);
                if (miPushCommandMessage.getResultCode() != 0) {
                    return;
                }
            } else {
                if (intExtra != 3) {
                    if (intExtra == 5 && "error_lack_of_permission".equals(intentM83784a.getStringExtra("error_type")) && (stringArrayExtra = intentM83784a.getStringArrayExtra("error_message")) != null) {
                        AbstractC24090b.m83719e("begin execute onRequirePermissions, lack of necessary permissions");
                        pushMessageReceiverM83785a.onRequirePermissions(context, stringArrayExtra);
                        return;
                    }
                    return;
                }
                MiPushCommandMessage miPushCommandMessage2 = (MiPushCommandMessage) intentM83784a.getSerializableExtra("key_command");
                AbstractC24090b.m83719e("(Local) begin execute onCommandResult, command=" + miPushCommandMessage2.getCommand() + ", resultCode=" + miPushCommandMessage2.getResultCode() + ", reason=" + miPushCommandMessage2.getReason());
                pushMessageReceiverM83785a.onCommandResult(context, miPushCommandMessage2);
                if (!TextUtils.equals(miPushCommandMessage2.getCommand(), EnumC24286ev.COMMAND_REGISTER.f76528a)) {
                    return;
                }
                pushMessageReceiverM83785a.onReceiveRegisterResult(context, miPushCommandMessage2);
                PushMessageHandler.m83809a(context, miPushCommandMessage2);
                if (miPushCommandMessage2.getResultCode() != 0) {
                    return;
                }
            }
            C24145i.m83972b(context);
        } catch (RuntimeException e) {
            AbstractC24090b.m83713a(e);
        }
    }

    public static void addJob(Context context, C24108a c24108a) {
        if (c24108a != null) {
            f75908a.add(c24108a);
            m83782b(context);
            startService(context);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m83782b(Context context) {
        if (f75909a.isShutdown()) {
            return;
        }
        f75909a.execute(new RunnableC24161y(context));
    }

    /* JADX INFO: renamed from: c */
    public static void m83783c(Context context) {
        try {
            m83781a(context, f75908a.poll());
        } catch (RuntimeException e) {
            AbstractC24090b.m83713a(e);
        }
    }

    public static void startService(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) MessageHandleService.class));
        C24173aj.m84029a(context).m84034a(new RunnableC24160x(context, intent));
    }

    @Override // com.xiaomi.mipush.sdk.BaseService
    /* JADX INFO: renamed from: a */
    public boolean mo83775a() {
        ConcurrentLinkedQueue<C24108a> concurrentLinkedQueue = f75908a;
        return concurrentLinkedQueue != null && concurrentLinkedQueue.size() > 0;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.xiaomi.mipush.sdk.BaseService, android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
    }
}
