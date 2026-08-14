package com.taobao.android.virtual_thread.adapter.task;

import com.ali.user.mobile.ability.excutor.BaseExecutor;
import com.taobao.android.virtual_thread.VirtualThreadPoolExecutor;
import com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;
import com.taobao.android.virtual_thread.logger.Logger;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class OkHttpTask implements Task {
    private static final String TAG = "OkHttpTask";
    private final VirtualThreadStrategy strategy;
    private final Switcher switcher;

    public OkHttpTask(Switcher switcher, VirtualThreadStrategy virtualThreadStrategy) {
        this.switcher = switcher;
        this.strategy = virtualThreadStrategy;
    }

    @Override // com.taobao.android.virtual_thread.adapter.task.Task
    public void execute() {
        if (this.switcher.value("useOkHttpVirtualThread", true)) {
            replaceFramedConnectionThread();
            replaceConnectionPoolThread();
            Logger.m78509e(TAG, "succ");
            return;
        }
        Logger.m78509e(TAG, "failed");
    }

    private void replaceFramedConnectionThread() {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            declaredMethod.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "com.android.okhttp.internal.framed.FramedConnection");
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Field field = (Field) declaredMethod2.invoke(cls, BaseExecutor.EXECUTOR_SUFFIX);
            field.setAccessible(true);
            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) field.get(null);
            int corePoolSize = threadPoolExecutor.getCorePoolSize();
            int maximumPoolSize = threadPoolExecutor.getMaximumPoolSize();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            field.set(null, new VirtualThreadPoolExecutor(corePoolSize, maximumPoolSize, threadPoolExecutor.getKeepAliveTime(timeUnit), timeUnit, threadPoolExecutor.getQueue(), threadPoolExecutor.getThreadFactory()));
            Logger.m78509e(TAG, "Okhttp FramedConnection", "in virtual thread");
        } catch (Throwable th) {
            Logger.m78509e("replaceFramedConnectionThread", "exception");
            Logger.printThrowable(th);
        }
    }

    private void replaceConnectionPoolThread() {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
            declaredMethod.setAccessible(true);
            Class cls = (Class) declaredMethod.invoke(null, "com.android.okhttp.ConnectionPool");
            Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            declaredMethod2.setAccessible(true);
            Method method = (Method) declaredMethod3.invoke(cls, "getDefault", new Class[0]);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, new Object[0]);
            Field field = (Field) declaredMethod2.invoke(cls, BaseExecutor.EXECUTOR_SUFFIX);
            field.setAccessible(true);
            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) field.get(objInvoke);
            int corePoolSize = threadPoolExecutor.getCorePoolSize();
            int maximumPoolSize = threadPoolExecutor.getMaximumPoolSize();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            field.set(objInvoke, new VirtualThreadPoolExecutor(corePoolSize, maximumPoolSize, threadPoolExecutor.getKeepAliveTime(timeUnit), timeUnit, threadPoolExecutor.getQueue(), threadPoolExecutor.getThreadFactory()));
            Logger.m78509e(TAG, "Okhttp ConnectionPool", "in virtual thread");
        } catch (Throwable th) {
            Logger.m78509e("replaceConnectionPoolThread", "exception");
            Logger.printThrowable(th);
        }
    }
}
