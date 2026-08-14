package com.vivo.push.p1583c;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.C24045e;
import com.vivo.push.C24053m;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.p1582b.C23984h;
import com.vivo.push.p1582b.C23993q;
import com.vivo.push.p1582b.C24000x;
import com.vivo.push.util.C24067e;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24081s;
import com.vivo.push.util.C24088z;
import com.vivo.push.util.NotifyAdapterUtil;
import java.util.HashMap;

/* JADX INFO: renamed from: com.vivo.push.c.r */
/* JADX INFO: compiled from: OnNotificationArrivedReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24029r extends AbstractC24036y {

    /* JADX INFO: renamed from: com.vivo.push.c.r$a */
    /* JADX INFO: compiled from: OnNotificationArrivedReceiveTask.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo83468a();

        /* JADX INFO: renamed from: b */
        void mo83469b();
    }

    public C24029r(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    @Override // com.vivo.push.AbstractRunnableC24052l
    /* JADX INFO: renamed from: a */
    public final void mo83440a(AbstractC24057o abstractC24057o) {
        if (abstractC24057o == null) {
            C24077o.m83632a("OnNotificationArrivedTask", "command is null");
            return;
        }
        boolean zIsEnablePush = ClientConfigManagerImpl.getInstance(this.f75759a).isEnablePush();
        C23993q c23993q = (C23993q) abstractC24057o;
        Context context = this.f75759a;
        if (!C24081s.m83661d(context, context.getPackageName())) {
            C24000x c24000x = new C24000x(2101L);
            HashMap<String, String> map = new HashMap<>();
            map.put("messageID", String.valueOf(c23993q.m83434f()));
            Context context2 = this.f75759a;
            String strM83687b = C24088z.m83687b(context2, context2.getPackageName());
            if (!TextUtils.isEmpty(strM83687b)) {
                map.put("remoteAppId", strM83687b);
            }
            c24000x.m83438a(map);
            C24045e.m83498a().m83515a(c24000x);
            return;
        }
        C24045e.m83498a().m83515a(new C23984h(String.valueOf(c23993q.m83434f())));
        C24077o.m83645d("OnNotificationArrivedTask", "PushMessageReceiver " + this.f75759a.getPackageName() + " isEnablePush :" + zIsEnablePush);
        if (!zIsEnablePush) {
            C24000x c24000x2 = new C24000x(1020L);
            HashMap<String, String> map2 = new HashMap<>();
            map2.put("messageID", String.valueOf(c23993q.m83434f()));
            Context context3 = this.f75759a;
            String strM83687b2 = C24088z.m83687b(context3, context3.getPackageName());
            if (!TextUtils.isEmpty(strM83687b2)) {
                map2.put("remoteAppId", strM83687b2);
            }
            c24000x2.m83438a(map2);
            C24045e.m83498a().m83515a(c24000x2);
            return;
        }
        if (C24045e.m83498a().m83534g() && !m83474a(C24088z.m83691d(this.f75759a), c23993q.m83427e(), c23993q.m83435i())) {
            C24000x c24000x3 = new C24000x(1021L);
            HashMap<String, String> map3 = new HashMap<>();
            map3.put("messageID", String.valueOf(c23993q.m83434f()));
            Context context4 = this.f75759a;
            String strM83687b3 = C24088z.m83687b(context4, context4.getPackageName());
            if (!TextUtils.isEmpty(strM83687b3)) {
                map3.put("remoteAppId", strM83687b3);
            }
            c24000x3.m83438a(map3);
            C24045e.m83498a().m83515a(c24000x3);
            return;
        }
        NotificationManager notificationManager = (NotificationManager) this.f75759a.getSystemService(RemoteMessageConst.NOTIFICATION);
        if (notificationManager != null && !notificationManager.areNotificationsEnabled()) {
            C24077o.m83639b("OnNotificationArrivedTask", "pkg name : " + this.f75759a.getPackageName() + " notify switch is false");
            C24077o.m83642b(this.f75759a, "通知开关关闭，导致通知无法展示，请到设置页打开应用通知开关");
            C24000x c24000x4 = new C24000x(2104L);
            HashMap<String, String> map4 = new HashMap<>();
            map4.put("messageID", String.valueOf(c23993q.m83434f()));
            Context context5 = this.f75759a;
            String strM83687b4 = C24088z.m83687b(context5, context5.getPackageName());
            if (!TextUtils.isEmpty(strM83687b4)) {
                map4.put("remoteAppId", strM83687b4);
            }
            c24000x4.m83438a(map4);
            C24045e.m83498a().m83515a(c24000x4);
            return;
        }
        if (notificationManager != null) {
            try {
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel(NotifyAdapterUtil.PRIMARY_CHANNEL);
                if (notificationChannel != null && notificationChannel.getImportance() == 0) {
                    C24077o.m83639b("OnNotificationArrivedTask", "pkg name : " + this.f75759a.getPackageName() + " notify channel switch is false");
                    C24077o.m83642b(this.f75759a, "通知通道开关关闭，导致通知无法展示，请到设置页打开应用通知开关");
                    HashMap map5 = new HashMap();
                    map5.put("messageID", String.valueOf(c23993q.m83434f()));
                    Context context6 = this.f75759a;
                    String strM83687b5 = C24088z.m83687b(context6, context6.getPackageName());
                    if (!TextUtils.isEmpty(strM83687b5)) {
                        map5.put("remoteAppId", strM83687b5);
                    }
                    C24067e.m83603a(2121L, map5);
                    return;
                }
            } catch (Exception unused) {
                C24077o.m83639b("OnNotificationArrivedTask", "判断通知通道出现系统错误");
            }
        }
        InsideNotificationItem insideNotificationItemM83426d = c23993q.m83426d();
        if (insideNotificationItemM83426d == null) {
            C24077o.m83632a("OnNotificationArrivedTask", "notify is null");
            C24077o.m83644c(this.f75759a, "通知内容为空，" + c23993q.m83434f());
            C24067e.m83604a(this.f75759a, c23993q.m83434f(), 1027L);
            return;
        }
        C24077o.m83645d("OnNotificationArrivedTask", "tragetType is " + insideNotificationItemM83426d.getTargetType() + " ; target is " + insideNotificationItemM83426d.getTragetContent());
        C24053m.m83548b(new RunnableC24030s(this, insideNotificationItemM83426d, c23993q));
    }
}
