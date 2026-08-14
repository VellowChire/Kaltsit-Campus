package com.taobao.android.virtual_thread.adapter.p1467tb;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.android.boutique.fastsp.face.OptSharedPreferencesUtils;
import com.taobao.android.virtual_thread.adapter.common.Constants;
import com.taobao.android.virtual_thread.adapter.strategy.GrayScaleExperimentVirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.task.AsyncTaskTask;
import com.taobao.android.virtual_thread.adapter.task.GroupTask;
import com.taobao.android.virtual_thread.adapter.task.OkHttpTask;
import com.taobao.android.virtual_thread.adapter.task.OptHuaweiTask;
import com.taobao.android.virtual_thread.adapter.task.RedexExecutorTask;
import com.taobao.android.virtual_thread.adapter.task.RoomTask;
import com.taobao.android.virtual_thread.adapter.task.RxJavaTask;
import com.taobao.android.virtual_thread.adapter.task.StubVirtualThreadTask;
import com.taobao.android.virtual_thread.adapter.task.ThreadLocalTask;
import com.taobao.android.virtual_thread.adapter.task.VTLottieTask;
import com.taobao.android.virtual_thread.adapter.task.VirtualThreadConfigTask;
import com.taobao.android.virtual_thread.adapter.trans.File2MapTransfer;
import com.taobao.android.virtual_thread.adapter.utils.EnvUtils;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;
import com.taobao.android.virtual_thread.logger.Logger;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class VirtualThreadLauncher {
    private static final String TAG = "VirtualThreadLauncher";
    private static volatile boolean isInited = false;

    public static void init(Application application, HashMap<String, Object> map) {
        if (isInited) {
            return;
        }
        isInited = true;
        initHuaweiTask(application, map);
        Logger.m78509e(TAG, "init", "succ");
    }

    private static void initHuaweiTask(Application application, HashMap<String, Object> map) {
        Switcher switcher = new Switcher(loadConfig(application));
        if (EnvUtils.shouldVirtualThread(switcher)) {
            VirtualThreadStrategy virtualThreadStrategyCreateStrategy = createStrategy(application, switcher, map);
            Logger.m78509e(TAG, virtualThreadStrategyCreateStrategy.getClass().getSimpleName());
            new GroupTask().addTask(new VirtualThreadConfigTask(switcher, virtualThreadStrategyCreateStrategy)).addTask(new AsyncTaskTask(switcher, virtualThreadStrategyCreateStrategy)).addTask(new RedexExecutorTask(switcher, map)).addTask(new RxJavaTask(switcher, virtualThreadStrategyCreateStrategy)).addTask(new StubVirtualThreadTask(switcher, virtualThreadStrategyCreateStrategy)).addTask(new OkHttpTask(switcher, virtualThreadStrategyCreateStrategy)).addTask(new RoomTask(switcher, virtualThreadStrategyCreateStrategy)).addTask(new ThreadLocalTask(switcher, virtualThreadStrategyCreateStrategy)).addTask(new VTLottieTask(switcher, virtualThreadStrategyCreateStrategy)).addTask(new OptHuaweiTask(switcher, virtualThreadStrategyCreateStrategy)).execute();
        }
    }

    private static VirtualThreadStrategy createStrategy(Context context, Switcher switcher, HashMap map) {
        if (map == null) {
            map = new HashMap();
        }
        Switcher switcher2 = new Switcher(map);
        if (!EnvUtils.isRunning64Bit() || isFirstOpen(context)) {
            return new GrayScaleExperimentVirtualThreadStrategy(switcher);
        }
        String strValue = switcher2.value("appVersion", "1.0.0");
        Logger.m78509e(TAG, strValue);
        if (strValue.split("\\.").length > 3) {
            return new GrayScaleExperimentVirtualThreadStrategy(switcher);
        }
        return new VirtualThreadStrategy(switcher);
    }

    private static boolean isFirstOpen(Context context) {
        SharedPreferences sharedPreferencesCreate = OptSharedPreferencesUtils.create(context, "Virtual_Thread", 0);
        boolean z = !sharedPreferencesCreate.contains("isFirstOpen");
        if (!z) {
            sharedPreferencesCreate.edit().putString("isFirstOpen", "false").apply();
        }
        return z;
    }

    public static Map<String, String> loadConfig(Application application) {
        try {
            Map<String, String> mapLoad = File2MapTransfer.create().load(new File("/data/local/tmp/", Constants.LOCAL_FILE_CONFIG));
            if (mapLoad.size() > 0) {
                return mapLoad;
            }
            return File2MapTransfer.create().load(new File(application.getFilesDir(), Constants.LOCAL_FILE_CONFIG));
        } catch (Throwable th) {
            Logger.printThrowable(th);
            return new HashMap();
        }
    }
}
