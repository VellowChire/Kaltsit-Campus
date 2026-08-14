package com.ubix.ssp.open.comm;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.ubix.ssp.p1504ad.p1509e.p1510n.C23183b;
import com.ubix.ssp.p1504ad.p1509e.p1510n.C23187f;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g.C23188a;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g.C23189b;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1511g.C23190c;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1512h.C23191a;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1513i.C23193a;
import com.ubix.ssp.p1504ad.p1509e.p1510n.p1513i.RunnableC23194b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23321l;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.util.HashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class DownloadService extends Service {
    private static final int CORE_POOL_SIZE;
    private static final int CPU_COUNT;
    private static final long KEEP_ALIVE_TIME = 0;
    private static final int MAX_POOL_SIZE;
    public static final String TAG = "DownloadService";
    public static boolean canRequest = true;
    private C23193a mExecutor = new C23193a(CORE_POOL_SIZE, MAX_POOL_SIZE, 0, TimeUnit.MILLISECONDS, new LinkedBlockingDeque());
    private HashMap<String, RunnableC23194b> mTasks = new HashMap<>();
    private DownloadBinder binder = new DownloadBinder(this);

    public static class DownloadBinder extends Binder {
        DownloadService downloadService;

        public DownloadBinder(DownloadService downloadService) {
            this.downloadService = downloadService;
        }

        public RunnableC23194b getDownloadTask(int i, int i2) {
            return (RunnableC23194b) this.downloadService.mTasks.get(i2 + "");
        }

        public void pauseTask(int i, int i2) {
            RunnableC23194b runnableC23194b = (RunnableC23194b) this.downloadService.mTasks.get(i2 + "");
            if (runnableC23194b != null) {
                runnableC23194b.m79342f();
            }
        }

        public void resumeTask(int i, int i2) {
            RunnableC23194b runnableC23194b = (RunnableC23194b) this.downloadService.mTasks.get(i2 + "");
            if (runnableC23194b != null) {
                runnableC23194b.m79343g();
            }
        }

        public void runTask(Intent intent) {
            try {
                final C23190c c23190cMo79263a = C23183b.m79260b().mo79263a(intent.getIntExtra("service_intent_notify_id", -1));
                if (c23190cMo79263a != null) {
                    c23190cMo79263a.m79325b().m79300a(C23187f.m79289a(this.downloadService, c23190cMo79263a.m79325b()));
                    this.downloadService.mExecutor.execute(new Runnable() { // from class: com.ubix.ssp.open.comm.DownloadService.DownloadBinder.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DownloadBinder.this.downloadService.executeDownload(c23190cMo79263a);
                        }
                    });
                }
            } catch (Exception e) {
                C23329t.m80221d(DownloadService.TAG, "onStartCommand()-> 接受数据,启动线程中发生异常");
                e.printStackTrace();
            }
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = iAvailableProcessors;
        int iMax = Math.max(3, iAvailableProcessors / 2);
        CORE_POOL_SIZE = iMax;
        MAX_POOL_SIZE = iMax * 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void executeDownload(C23190c c23190c) {
        C23193a c23193a;
        try {
            C23188a c23188aM79325b = c23190c.m79325b();
            RunnableC23194b runnableC23194b = this.mTasks.get(c23188aM79325b.m79304e() + "");
            C23191a c23191a = new C23191a(getBaseContext());
            C23189b c23189bM79332b = c23191a.m79332b(c23188aM79325b.m79304e() + "");
            if (runnableC23194b != null) {
                C23189b c23189bM79301b = c23188aM79325b.m79301b();
                C23188a c23188aM79338b = runnableC23194b.m79338b();
                C23189b c23189bM79301b2 = c23188aM79338b.m79301b();
                if (c23189bM79301b.m79310b() == 45) {
                    if (c23189bM79332b == null) {
                        runnableC23194b.m79338b().m79301b().m79311b(42);
                    }
                    runnableC23194b.m79343g();
                    this.mExecutor.m79333a(runnableC23194b);
                    Intent intent = new Intent();
                    intent.putExtra("service_intent_unique_id", c23188aM79338b.m79304e());
                    intent.putExtra("service_intent_notify_id", c23188aM79338b.m79303d());
                    intent.setAction("ACTION_RESUME");
                    C23321l.m80121a(getApplicationContext()).m80126b(intent);
                } else if (c23189bM79301b.m79310b() == 46) {
                    if (c23188aM79338b.m79298a().exists()) {
                        if (c23188aM79338b.m79303d() != -1) {
                            this.mTasks.remove(c23188aM79338b.m79304e() + "");
                            Intent intent2 = new Intent();
                            c23188aM79338b.m79299a(c23189bM79301b2);
                            intent2.setAction("ACTION_COMPLETE");
                            intent2.putExtra("service_intent_unique_id", c23188aM79338b.m79304e());
                            intent2.putExtra("service_intent_notify_id", c23188aM79338b.m79303d());
                            C23321l.m80121a(getApplicationContext()).m80126b(intent2);
                        }
                        return;
                    }
                    runnableC23194b.m79339c().m79311b(42);
                    c23193a = this.mExecutor;
                } else if (this.mExecutor.m79333a(runnableC23194b) != 0) {
                    Intent intent3 = new Intent();
                    intent3.setAction("ACTION_BIND");
                    intent3.putExtra("service_intent_unique_id", runnableC23194b.m79338b().m79304e());
                    intent3.putExtra("service_intent_notify_id", c23190c.m79327c());
                    intent3.putExtra("service_intent_fellow_notify_ids", runnableC23194b.m79338b().m79304e());
                    runnableC23194b.m79337a(intent3);
                }
            }
            if (c23189bM79332b != null && c23189bM79332b.m79310b() == 46) {
                c23188aM79325b.m79301b();
                if (c23188aM79325b.m79298a().exists()) {
                    if (c23188aM79325b.m79303d() != -1) {
                        Intent intent4 = new Intent();
                        c23188aM79325b.m79299a(c23189bM79332b);
                        intent4.setAction("ACTION_COMPLETE");
                        intent4.putExtra("service_intent_unique_id", c23188aM79325b.m79304e());
                        intent4.putExtra("service_intent_notify_id", c23188aM79325b.m79303d());
                        C23321l.m80121a(getApplicationContext()).m80126b(intent4);
                    }
                    return;
                }
            }
            c23188aM79325b.m79301b().m79311b(42);
            runnableC23194b = new RunnableC23194b(this, c23188aM79325b, c23191a, c23190c.m79328d());
            this.mTasks.put(c23188aM79325b.m79304e() + "", runnableC23194b);
            c23193a = this.mExecutor;
            c23193a.m79333a(runnableC23194b);
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean isAllStopped() {
        HashMap<String, RunnableC23194b> map = this.mTasks;
        if (map == null || map.size() <= 0) {
            return true;
        }
        for (RunnableC23194b runnableC23194b : this.mTasks.values()) {
            if (runnableC23194b != null && runnableC23194b.m79340d() == 44) {
                return false;
            }
        }
        return true;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.binder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent == null) {
            return 1;
        }
        try {
            if (intent.getAction() == null || !intent.getAction().equals("ACTION_USER_OPERATION")) {
                return 1;
            }
            C23321l.m80121a(this).m80126b(intent);
            return 1;
        } catch (Throwable th) {
            th.printStackTrace();
            return 1;
        }
    }
}
