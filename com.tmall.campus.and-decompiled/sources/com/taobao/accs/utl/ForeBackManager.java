package com.taobao.accs.utl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.taobao.accs.asp.AThreadPool;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.init.Launcher_InitAccs;
import com.taobao.agoo.TaobaoRegister;
import java.util.ArrayList;
import java.util.Iterator;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes6.dex */
public class ForeBackManager implements Application.ActivityLifecycleCallbacks {
    static String ACTION_BACK = null;
    static String ACTION_FORE = null;
    public static final String ACTION_STATE_BACK = "ACTION_STATE_BACK";
    public static final String ACTION_STATE_FORE = "ACTION_STATE_FORE";
    private static final int FIRST = 1;
    private static final int LAUNCH = 2;
    public static final int STATE_BACK = 0;
    public static final int STATE_FORE = 1;
    private static final String TAG = "ForeBackManager";
    private static ArrayList<ClickMessageRunnable> clickMessageRunnableArrayList = null;
    private static Application context = null;
    private static volatile ForeBackManager foreBackManager = null;
    private static ArrayList<ForeBackStateListener> foreBackStateListenerArrayList = null;
    private static boolean setFlag = false;
    private boolean isComeFromBg;
    private int flag = 0;
    private int count = 0;
    private int state = 1;

    public interface ForeBackStateListener {
        void onBackState(Context context);

        void onForeState(Context context);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public static ForeBackManager getManager() {
        if (foreBackManager == null) {
            synchronized (ForeBackManager.class) {
                try {
                    if (foreBackManager == null) {
                        foreBackManager = new ForeBackManager();
                    }
                } finally {
                }
            }
        }
        return foreBackManager;
    }

    private ForeBackManager() {
        clickMessageRunnableArrayList = new ArrayList<>();
        foreBackStateListenerArrayList = new ArrayList<>();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        int i = this.flag;
        if ((i & 1) != 1) {
            this.flag = i | 3;
        } else if ((i & 2) == 2) {
            this.flag = i & (-3);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        int i = this.count;
        this.count = i + 1;
        if (i == 0) {
            ALog.m78457i(TAG, "onActivityStarted back to force", new Object[0]);
            this.isComeFromBg = true;
            this.state = 1;
            ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.1
                @Override // java.lang.Runnable
                public void run() {
                    for (ForeBackStateListener foreBackStateListener : ForeBackManager.foreBackStateListenerArrayList) {
                        if (foreBackStateListener != null) {
                            foreBackStateListener.onForeState(ForeBackManager.context);
                        }
                    }
                }
            });
        }
        int i2 = (this.isComeFromBg ? 4 : 0) | ((this.flag & 2) == 2 ? 2 : 1);
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        try {
            Intent intent = activity.getIntent();
            String stringExtra = intent.getStringExtra(AgooConstants.FLAG_FROM_AGOO_MESSAGE_ID);
            if (!TextUtils.isEmpty(stringExtra)) {
                ALog.m78457i(TAG, "onActivityStarted isFromAgoo", new Object[0]);
                intent.removeExtra(AgooConstants.FLAG_FROM_AGOO_MESSAGE_ID);
                final ClickMessageRunnable clickMessageRunnable = new ClickMessageRunnable(stringExtra, i2);
                if (Launcher_InitAccs.mIsInited) {
                    ThreadPoolExecutorFactory.execute(clickMessageRunnable);
                } else {
                    ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ForeBackManager.clickMessageRunnableArrayList.add(clickMessageRunnable);
                        }
                    });
                }
            }
        } catch (Exception e) {
            ALog.m78455e(TAG, "onActivityStarted Error:", e, new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (this.isComeFromBg) {
            AThreadPool.submitSingleTask(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.3
                @Override // java.lang.Runnable
                public void run() {
                    OrangeAdapter.saveLastActiveTime(ForeBackManager.context, System.currentTimeMillis());
                    if (ForeBackManager.setFlag) {
                        return;
                    }
                    OrangeAdapter.setADaemonTriggerType(ForeBackManager.context);
                    OrangeAdapter.setDefaultVersion(ForeBackManager.context);
                    boolean unused = ForeBackManager.setFlag = true;
                }
            });
        }
        this.isComeFromBg = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int iMax = Math.max(0, this.count - 1);
        this.count = iMax;
        if (iMax == 0) {
            this.state = 0;
            ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.utl.ForeBackManager.4
                @Override // java.lang.Runnable
                public void run() {
                    for (ForeBackStateListener foreBackStateListener : ForeBackManager.foreBackStateListenerArrayList) {
                        if (foreBackStateListener != null) {
                            foreBackStateListener.onBackState(ForeBackManager.context);
                        }
                    }
                }
            });
        }
    }

    public void initialize(Application application) {
        if (context == null) {
            GlobalClientInfo.mContext = application;
            context = application;
            ACTION_FORE = context.getPackageName() + "_" + ACTION_STATE_FORE;
            ACTION_BACK = context.getPackageName() + "_" + ACTION_STATE_BACK;
            application.registerActivityLifecycleCallbacks(this);
        }
    }

    public void uninitialize(Application application) {
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this);
        }
    }

    public void registerForeBackStateListener(ForeBackStateListener foreBackStateListener) {
        if (foreBackStateListener != null) {
            foreBackStateListenerArrayList.add(foreBackStateListener);
        }
    }

    public void unregisterForeBackStateListener(ForeBackStateListener foreBackStateListener) {
        if (foreBackStateListener != null) {
            foreBackStateListenerArrayList.remove(foreBackStateListener);
        }
    }

    public void reportSaveClickMessage() {
        ArrayList<ClickMessageRunnable> arrayList = clickMessageRunnableArrayList;
        if (arrayList != null) {
            Iterator<ClickMessageRunnable> it = arrayList.iterator();
            while (it.hasNext()) {
                ThreadPoolExecutorFactory.getScheduledExecutor().execute(it.next());
            }
            clickMessageRunnableArrayList.clear();
        }
    }

    public int getState() {
        return this.state;
    }

    public static class ClickMessageRunnable implements Runnable {
        private long lastActiveTime = OrangeAdapter.getLastActiveTime(ForeBackManager.context);
        private String msgId;
        private int startFlag;

        public ClickMessageRunnable(String str, int i) {
            this.msgId = str;
            this.startFlag = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ALog.m78456e(ForeBackManager.TAG, "click report", "lastActiveTime", Long.valueOf(this.lastActiveTime), "currentActiveTime", Long.valueOf(jCurrentTimeMillis));
            long j = this.lastActiveTime;
            if (j == 0 || UtilityImpl.isSameDay(j, jCurrentTimeMillis)) {
                this.startFlag |= 8;
            }
            TaobaoRegister.clickMessage(ForeBackManager.context, this.msgId, null, this.startFlag, this.lastActiveTime);
        }
    }
}
