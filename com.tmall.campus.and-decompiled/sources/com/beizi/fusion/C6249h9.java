package com.beizi.fusion;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.events.EventCar;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.Manager;
import com.beizi.fusion.model.ResponseInfo;
import com.beizi.fusion.model.TaskBean;
import com.beizi.fusion.model.TaskConfig;
import com.beizi.fusion.widget.JSView;
import com.beizi.fusion.widget.LandingView;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.h9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6249h9 {

    /* JADX INFO: renamed from: i */
    private static Context f24374i = null;

    /* JADX INFO: renamed from: j */
    private static ResponseInfo f24375j = null;

    /* JADX INFO: renamed from: k */
    private static TaskBean f24376k = null;

    /* JADX INFO: renamed from: l */
    private static boolean f24377l = false;

    /* JADX INFO: renamed from: m */
    private static boolean f24378m = false;

    /* JADX INFO: renamed from: n */
    private static C6249h9 f24379n;

    /* JADX INFO: renamed from: a */
    private ScheduledExecutorService f24380a;

    /* JADX INFO: renamed from: b */
    private long f24381b;

    /* JADX INFO: renamed from: c */
    private long f24382c;

    /* JADX INFO: renamed from: d */
    private long f24383d;

    /* JADX INFO: renamed from: e */
    private final b f24384e;

    /* JADX INFO: renamed from: f */
    private ScheduledExecutorService f24385f;

    /* JADX INFO: renamed from: g */
    private ScheduledExecutorService f24386g;

    /* JADX INFO: renamed from: h */
    private boolean f24387h = true;

    /* JADX INFO: renamed from: com.beizi.fusion.h9$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private int f24388a;

        /* JADX INFO: renamed from: com.beizi.fusion.h9$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class RunnableC25932a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f24390a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ TaskBean.BackTaskArrayBean f24391b;

            public RunnableC25932a(int i, TaskBean.BackTaskArrayBean backTaskArrayBean) {
                this.f24390a = i;
                this.f24391b = backTaskArrayBean;
            }

            @Override // java.lang.Runnable
            public void run() {
                int i = this.f24390a;
                if (i == 8) {
                    C6677w3.m25192b().m25196e().execute(new RunnableC6564s2(C6249h9.f24374i, this.f24391b));
                    return;
                }
                if (i == 1) {
                    C6677w3.m25192b().m25197f().execute(new RunnableC6799yo(C6249h9.f24374i, this.f24391b));
                    return;
                }
                if (i == 2) {
                    C6300j5.m22386a(C6249h9.f24374i).m22387a(this.f24391b);
                    return;
                }
                if (i == 3) {
                    AbstractC6421mq.m23148a(C6249h9.f24374i);
                    new LandingView(C6249h9.f24374i, this.f24391b).load();
                } else {
                    if (i != 4) {
                        return;
                    }
                    AbstractC6421mq.m23148a(C6249h9.f24374i);
                    new JSView(C6249h9.f24374i, this.f24391b).load();
                }
            }
        }

        public a(int i) {
            this.f24388a = i;
        }

        /* JADX INFO: renamed from: a */
        private void m21806a() {
            long j;
            if (C6249h9.f24376k != null) {
                long expired = C6249h9.f24376k.getExpired();
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<TaskBean.BackTaskArrayBean> backTaskArray = C6249h9.f24376k.getBackTaskArray();
                if (backTaskArray != null && backTaskArray.size() > 0) {
                    EventCar.getInstance(C6249h9.f24374i).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "500.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), "", String.valueOf(backTaskArray.size())));
                    int i = 0;
                    while (i < backTaskArray.size()) {
                        if (System.currentTimeMillis() - jCurrentTimeMillis > expired) {
                            j = expired;
                            EventCar.getInstance(C6249h9.f24374i).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "530.500", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), "", String.valueOf(backTaskArray.size() - i)));
                        } else {
                            j = expired;
                            TaskBean.BackTaskArrayBean backTaskArrayBean = backTaskArray.get(i);
                            C6249h9.this.f24384e.post(new RunnableC25932a(backTaskArrayBean.getType(), backTaskArrayBean));
                            try {
                                Thread.sleep(backTaskArrayBean.getSleepTime());
                            } catch (InterruptedException unused) {
                            }
                        }
                        i++;
                        expired = j;
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            TaskConfig taskConfig;
            int i = this.f24388a;
            if (i == 2) {
                if (!C6249h9.this.m21801e().booleanValue()) {
                    C6249h9.this.f24387h = false;
                    EventCar.getInstance(C6249h9.f24374i).goRoad(new EventBean(C6508q1.f25814u, "", "310.210", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                    return;
                }
                if (C6249h9.this.f24387h || !C6508q1.m23854i().m23876q() || AbstractC6670vo.m25121o(C6249h9.f24374i)) {
                    C6249h9.this.f24387h = false;
                    Log.d("BeiZis", "config is expire:" + Thread.currentThread().getName());
                    Message message = new Message();
                    message.what = 1;
                    message.arg1 = 1;
                    C6249h9.this.f24384e.sendMessage(message);
                    EventCar.getInstance(C6249h9.f24374i).goRoad(new EventBean(C6508q1.f25814u, "", "310.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                    return;
                }
                return;
            }
            if (i == 3) {
                EventCar.getInstance(C6249h9.f24374i).doUpLoadLogs();
                return;
            }
            if (i != 4) {
                if (i != 5) {
                    return;
                }
                Log.d("BeiZis", "config is expire:" + Thread.currentThread().getName());
                Message message2 = new Message();
                message2.what = 1;
                message2.arg1 = 5;
                C6249h9.this.f24384e.sendMessage(message2);
                EventCar.getInstance(C6249h9.f24374i).goRoad(new EventBean(C6508q1.f25814u, "", "310.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
                return;
            }
            Log.d("BeiZis", "taskConfig:" + Thread.currentThread().getName());
            if (C6249h9.f24375j.getTaskConfig() == null || (taskConfig = C6249h9.f24375j.getTaskConfig()) == null || taskConfig.getUrl() == null) {
                return;
            }
            String strM23491a = AbstractC6460o9.m23491a(C6249h9.f24374i, taskConfig.getUrl(), C6508q1.m23854i().m23867c(), Boolean.TRUE);
            if (TextUtils.isEmpty(strM23491a) || strM23491a.length() <= 0) {
                return;
            }
            try {
                String strOptString = new JSONObject(strM23491a).optString("data");
                if (TextUtils.isEmpty(strOptString) || strOptString.equals("null")) {
                    return;
                }
                String strM22199a = AbstractC6297j2.m22199a(AbstractC6606tg.m24640b(), strOptString);
                if (TextUtils.isEmpty(strM22199a)) {
                    return;
                }
                TaskBean unused = C6249h9.f24376k = TaskBean.objectFromData(strM22199a);
                if (C6249h9.f24376k != null) {
                    m21806a();
                }
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.h9$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b extends Handler {

        /* JADX INFO: renamed from: a */
        private final WeakReference f24393a;

        public b(C6249h9 c6249h9) {
            super(Looper.getMainLooper());
            this.f24393a = new WeakReference(c6249h9);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (C6249h9.f24378m) {
                return;
            }
            boolean unused = C6249h9.f24378m = true;
            try {
                C6249h9 c6249h9 = (C6249h9) this.f24393a.get();
                if (c6249h9 == null) {
                    boolean unused2 = C6249h9.f24378m = false;
                    return;
                }
                AsyncTaskC6277i9 asyncTaskC6277i9 = new AsyncTaskC6277i9(C6249h9.f24374i, c6249h9);
                if (C6249h9.f24375j.getConfigurator() != null) {
                    asyncTaskC6277i9.executeOnExecutor(C6677w3.m25192b().m25195c(), C6249h9.f24375j.getConfigurator().getConfigUrl());
                } else {
                    asyncTaskC6277i9.executeOnExecutor(C6677w3.m25192b().m25195c(), new String[0]);
                }
            } catch (RejectedExecutionException | Exception unused3) {
            }
        }
    }

    private C6249h9(Context context) {
        this.f24381b = 60000L;
        this.f24382c = 60000L;
        this.f24383d = 0L;
        f24374i = context.getApplicationContext();
        this.f24384e = new b(this);
        if (f24375j == null) {
            ResponseInfo responseInfo = ResponseInfo.getInstance(f24374i);
            f24375j = responseInfo;
            if (!responseInfo.isInit()) {
                f24375j.init();
            }
            if (f24375j.getConfigurator() != null) {
                long checkInterval = f24375j.getConfigurator().getCheckInterval();
                if (checkInterval != 0) {
                    this.f24381b = checkInterval;
                }
            }
            if (f24375j.getMessenger() != null) {
                long checkInterval2 = f24375j.getMessenger().getCheckInterval();
                if (checkInterval2 != 0) {
                    this.f24382c = checkInterval2;
                }
            }
            if (f24375j.getTaskConfig() != null) {
                long checkInterval3 = f24375j.getTaskConfig().getCheckInterval();
                if (checkInterval3 != 0) {
                    this.f24383d = checkInterval3;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public Boolean m21801e() {
        Manager manager = f24375j.getManager();
        if (manager == null) {
            return Boolean.TRUE;
        }
        List<AdSpacesBean> adSpaces = manager.getAdSpaces();
        if (adSpaces == null) {
            return Boolean.TRUE;
        }
        if (adSpaces.size() == 0) {
            return Boolean.TRUE;
        }
        String strM23867c = C6508q1.m23854i().m23867c();
        AdSpacesBean adSpacesBean = adSpaces.get(0);
        if (!strM23867c.equals(adSpacesBean.getAppId())) {
            return Boolean.TRUE;
        }
        if (adSpacesBean.getComponent() == null) {
            return Boolean.TRUE;
        }
        if (f24375j.getConfigurator() == null) {
            Log.d("BeiZis", "first launch and heartConfig is null return true!");
            return Boolean.TRUE;
        }
        long jLongValue = ((Long) AbstractC6236go.m21583a(f24374i, "lastUpdateTime", (Object) Long.valueOf(new Date(0L).getTime()))).longValue();
        long expireTime = f24375j.getExpireTime();
        long maxValidTime = f24375j.getMaxValidTime();
        if (maxValidTime == 0) {
            maxValidTime = 2592000000L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
        return Boolean.valueOf(jCurrentTimeMillis > expireTime || jCurrentTimeMillis > maxValidTime);
    }

    /* JADX INFO: renamed from: f */
    private void m21802f() {
        if (this.f24380a == null) {
            this.f24380a = Executors.newScheduledThreadPool(2);
        }
        if (this.f24385f == null) {
            this.f24385f = Executors.newScheduledThreadPool(2);
        }
        if (this.f24386g != null || this.f24383d == 0) {
            return;
        }
        this.f24386g = Executors.newScheduledThreadPool(2);
    }

    /* JADX INFO: renamed from: c */
    private void m21799c(int i) {
        C6284ih c6284ihM22101a = C6284ih.m22101a(f24374i);
        Intent intent = new Intent("com.ad.action.UPDATE_CONFIG_SUCCESS");
        intent.putExtra("updateResult", i);
        c6284ihM22101a.m22106a(intent);
    }

    /* JADX INFO: renamed from: b */
    public void m21805b(int i) {
        m21802f();
        if (i != 0) {
            if (i != 5) {
                return;
            }
            Log.d("BeiZis", "heartbeatTime:" + this.f24381b);
            f24377l = true;
            if (!f24378m) {
                Message message = new Message();
                message.what = 1;
                message.arg1 = 5;
                this.f24384e.sendMessage(message);
            }
            EventCar.getInstance(f24374i).goRoad(new EventBean(C6508q1.f25814u, "", "310.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
            return;
        }
        Log.d("BeiZis", this.f24381b + ":heartbeatTime=============start===================:logCheckTime:" + this.f24382c);
        ScheduledExecutorService scheduledExecutorService = this.f24380a;
        a aVar = new a(2);
        long j = this.f24381b;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        scheduledExecutorService.scheduleWithFixedDelay(aVar, 0L, j, timeUnit);
        this.f24385f.scheduleWithFixedDelay(new a(3), 0L, this.f24382c, timeUnit);
        ScheduledExecutorService scheduledExecutorService2 = this.f24386g;
        if (scheduledExecutorService2 != null && this.f24383d != 0) {
            scheduledExecutorService2.scheduleWithFixedDelay(new a(4), 0L, this.f24383d, timeUnit);
            EventCar.getInstance(f24374i).goRoad(new EventBean(C6508q1.f25814u, "", "500.000", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
        }
        EventCar.getInstance(f24374i).goRoad(new EventBean(C6508q1.f25814u, "", "300.000", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
    }

    /* JADX INFO: renamed from: a */
    public void m21804a(Object obj) {
        Log.d("BeiZis", "heartbeat logSuccess!");
        if (((C6221g9) obj) != null) {
            ResponseInfo responseInfo = ResponseInfo.getInstance(f24374i);
            f24375j = responseInfo;
            responseInfo.init();
            if (f24377l) {
                m21799c(1);
                f24377l = false;
            }
            EventCar.getInstance(f24374i).goRoad(new EventBean(C6508q1.f25814u, "", "320.200", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
        }
        f24378m = false;
    }

    /* JADX INFO: renamed from: a */
    public void m21803a(int i) {
        Log.d("BeiZis", "heartbeat fail:" + i);
        if (f24377l) {
            m21799c(0);
            f24377l = false;
        }
        EventCar.getInstance(f24374i).goRoad(new EventBean(C6508q1.f25814u, "", "320.500", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
        f24378m = false;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C6249h9 m21790a(Context context) {
        try {
            if (f24379n == null) {
                f24379n = new C6249h9(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f24379n;
    }
}
