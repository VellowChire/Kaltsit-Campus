package com.tmall.campus.launcher.proxy;

import android.content.Context;
import com.alibaba.android.common.ILogger;
import com.alibaba.android.common.IThreadPool;
import com.alibaba.android.common.ServiceProxy;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.tmall.campus.launcher.proxy.GlobalProxy;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GlobalProxy.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\f\rB\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/launcher/proxy/GlobalProxy;", "Lcom/alibaba/android/common/ServiceProxy;", "", "serviceName", "", "getService", "(Ljava/lang/String;)Ljava/lang/Object;", "Landroid/content/Context;", "getApplicationContext", "()Landroid/content/Context;", "<init>", "()V", "InitThreadPool", "TempLogger", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class GlobalProxy implements ServiceProxy {

    /* JADX INFO: compiled from: GlobalProxy.kt */
    @Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/launcher/proxy/GlobalProxy$InitThreadPool;", "Lcom/alibaba/android/common/IThreadPool;", "T", "Ljava/util/concurrent/Callable;", "task", "", RemoteMessageConst.Notification.PRIORITY, "Ljava/util/concurrent/Future;", ProtocolConst.KEY_SUBMIT, "(Ljava/util/concurrent/Callable;I)Ljava/util/concurrent/Future;", "Ljava/lang/Runnable;", "(Ljava/lang/Runnable;I)Ljava/util/concurrent/Future;", "Ljava/util/concurrent/atomic/AtomicInteger;", "threadIndex", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/ThreadFactory;", "threadFactory", "Ljava/util/concurrent/ThreadFactory;", "Ljava/util/concurrent/ExecutorService;", "pool", "Ljava/util/concurrent/ExecutorService;", "<init>", "()V", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class InitThreadPool implements IThreadPool {

        @NotNull
        public static ExecutorService pool;

        @NotNull
        public static final ThreadFactory threadFactory;

        @NotNull
        public static final InitThreadPool INSTANCE = new InitThreadPool();

        @NotNull
        public static final AtomicInteger threadIndex = new AtomicInteger(0);

        static {
            ThreadFactory threadFactory2 = new ThreadFactory() { // from class: com.tmall.campus.launcher.proxy.GlobalProxy$InitThreadPool$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return GlobalProxy.InitThreadPool.threadFactory$lambda$0(runnable);
                }
            };
            threadFactory = threadFactory2;
            ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(threadFactory2);
            Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
            pool = executorServiceNewCachedThreadPool;
        }

        public static final Thread threadFactory$lambda$0(Runnable runnable) {
            return new Thread(runnable, "campus-init-" + threadIndex.incrementAndGet());
        }

        @Override // com.alibaba.android.common.IThreadPool
        @NotNull
        public <T> Future<T> submit(@NotNull Callable<T> task, int priority) {
            Intrinsics.checkNotNullParameter(task, "task");
            Future<T> futureSubmit = pool.submit(task);
            Intrinsics.checkNotNullExpressionValue(futureSubmit, "submit(...)");
            return futureSubmit;
        }

        @Override // com.alibaba.android.common.IThreadPool
        @Nullable
        public Future<?> submit(@NotNull Runnable task, int priority) {
            Intrinsics.checkNotNullParameter(task, "task");
            return pool.submit(task);
        }
    }

    @Override // com.alibaba.android.common.ServiceProxy
    @Nullable
    public Object getService(@Nullable String serviceName) {
        if (Intrinsics.areEqual(serviceName, "common_logger")) {
            return TempLogger.INSTANCE;
        }
        if (Intrinsics.areEqual(serviceName, "common_thread_pool")) {
            return InitThreadPool.INSTANCE;
        }
        return null;
    }

    @Override // com.alibaba.android.common.ServiceProxy
    @NotNull
    public Context getApplicationContext() {
        return AppInfo.getAppContext();
    }

    /* JADX INFO: compiled from: GlobalProxy.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/launcher/proxy/GlobalProxy$TempLogger;", "Lcom/alibaba/android/common/ILogger;", "", "tag", "message", "", "logd", "(Ljava/lang/String;Ljava/lang/String;)V", "parseLog", "(Ljava/lang/String;)V", "Lkotlin/text/Regex;", "regex1", "Lkotlin/text/Regex;", "regex2", "<init>", "()V", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class TempLogger implements ILogger {

        @NotNull
        public static final TempLogger INSTANCE = new TempLogger();

        @NotNull
        public static final Regex regex1 = new Regex("(\\w+)---Job list (\\d+), finish blocking job :(\\w+), time cost\\(ms\\): (\\d+)");

        @NotNull
        public static final Regex regex2 = new Regex("(\\w+)---Job list (\\d+), finish  job :(\\w+), time cost\\(ms\\): (\\d+)");

        @Override // com.alibaba.android.common.ILogger
        public void logd(@NotNull String tag, @NotNull String message) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            parseLog(message);
        }

        public final void parseLog(String message) {
            MatchResult matchResultFind$default = Regex.find$default(regex1, message, 0, 2, null);
            if (matchResultFind$default == null) {
                matchResultFind$default = Regex.find$default(regex2, message, 0, 2, null);
            }
            if (matchResultFind$default != null) {
                String str = matchResultFind$default.getGroupValues().get(1);
                String str2 = matchResultFind$default.getGroupValues().get(2);
                String str3 = matchResultFind$default.getGroupValues().get(3);
                String str4 = matchResultFind$default.getGroupValues().get(4);
                Logger.info("taskInit", str3, str4, str2, str);
                Logger.d$default(Logger.INSTANCE, "taskInit", "process: " + str + ", task name: " + str3 + ", priority: " + str2 + ", cost: " + str4 + " ms", null, 4, null);
            }
        }
    }
}
