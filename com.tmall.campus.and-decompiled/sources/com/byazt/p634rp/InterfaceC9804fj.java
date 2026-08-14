package com.byazt.p634rp;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rp.fj */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9804fj {

    /* JADX INFO: renamed from: com.byazt.rp.fj$vf */
    public interface vf {
        void handleMsg(Message message);
    }

    void executeFastTask(Runnable runnable);

    void executeFastTask(Runnable runnable, int i);

    void executeNormalTask(Runnable runnable);

    ExecutorService getAIDLExecutor();

    Handler getCsjMainHandler();

    ExecutorService getFastExecutor();

    Handler getIOHandler();

    ExecutorService getIoExecutor();

    Handler getMainHandler();

    ExecutorService getNormalExecutor();

    ScheduledExecutorService getScheduledThreadPool();

    ExecutorService newCachedThreadPool(int i, int i2);

    Handler obtainHandler(vf vfVar, @Nullable String str);

    Handler obtainHandler(@Nullable String str);

    void postIOTask(Runnable runnable);

    void recycleHandler(@NonNull Handler handler);

    void updateSettings(JSONObject jSONObject);
}
