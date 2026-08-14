package anet.channel.util;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.fulltrace.AnalysisFactory;
import anet.channel.thread.ThreadPoolExecutorFactory;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IApmEventListener;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public class AppLifecycle {
    public static CopyOnWriteArraySet<AppLifecycleListener> listeners = new CopyOnWriteArraySet<>();
    public static volatile long lastEnterBackgroundTime = 0;

    public interface AppLifecycleListener {
        void background();

        void forground();
    }

    public static void onForeground() {
        GlobalAppRuntimeInfo.setBackground(false);
        notifyListener(true);
    }

    public static void onBackground() {
        GlobalAppRuntimeInfo.setBackground(true);
        lastEnterBackgroundTime = System.currentTimeMillis();
        notifyListener(false);
    }

    public static void initialize() {
        ALog.m356e("awcn.AppLifeCycle", "registerApmEventListener", null, new Object[0]);
        registerApmEventListener();
    }

    public static void registerLifecycleListener(AppLifecycleListener appLifecycleListener) {
        if (appLifecycleListener != null) {
            listeners.add(appLifecycleListener);
        }
    }

    public static void unregisterLifecycleListener(AppLifecycleListener appLifecycleListener) {
        listeners.remove(appLifecycleListener);
    }

    public static void registerApmEventListener() {
        try {
            ApmManager.addApmEventListener(new IApmEventListener() { // from class: anet.channel.util.AppLifecycle.1
                @Override // com.taobao.application.common.IApmEventListener
                public void onEvent(int i) {
                    if (i == 1) {
                        AppLifecycle.onBackground();
                    } else {
                        if (i != 2) {
                            return;
                        }
                        AppLifecycle.onForeground();
                    }
                }
            });
        } catch (Exception e) {
            ALog.m355e("awcn.AppLifeCycle", "registerApmEventListener exception. e=" + e.toString(), null, e, new Object[0]);
        }
    }

    public static void notifyListener(final boolean z) {
        ALog.m356e("awcn.AppLifeCycle", "notifyListener", null, "foreground", Boolean.valueOf(z));
        AnalysisFactory.getV3Instance().recordAppStatus("Lifecycle", z ? "foreground" : AtomString.ATOM_EXT_background);
        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.util.AppLifecycle.2
            @Override // java.lang.Runnable
            public void run() {
                for (AppLifecycleListener appLifecycleListener : AppLifecycle.listeners) {
                    try {
                        if (z) {
                            appLifecycleListener.forground();
                        } else {
                            appLifecycleListener.background();
                        }
                    } catch (Exception e) {
                        ALog.m355e("awcn.AppLifeCycle", "notifyListener exception. e=" + e.toString(), null, e, new Object[0]);
                    }
                }
            }
        });
    }
}
