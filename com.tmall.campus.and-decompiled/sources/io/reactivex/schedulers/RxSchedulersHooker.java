package io.reactivex.schedulers;

import com.taobao.android.virtual_thread.rxjava.schedulers.ComputationVirtualScheduler;
import com.taobao.android.virtual_thread.rxjava.schedulers.IoVirtualScheduler;
import com.taobao.android.virtual_thread.rxjava.schedulers.NewVirtualThreadScheduler;
import com.taobao.android.virtual_thread.rxjava.schedulers.SingleScheduler;
import io.reactivex.Scheduler;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes8.dex */
public final class RxSchedulersHooker {

    public static final class ComputationHolder {
        static final Scheduler DEFAULT = new ComputationVirtualScheduler();
    }

    public static final class IoHolder {
        static final Scheduler DEFAULT = new IoVirtualScheduler();
    }

    public static final class NewThreadHolder {
        static final Scheduler DEFAULT = NewVirtualThreadScheduler.instance();
    }

    public static final class SingleHolder {
        static final Scheduler DEFAULT = new SingleScheduler();
    }

    private static /* synthetic */ Scheduler lambda$rollback$4(Scheduler scheduler) throws Exception {
        return scheduler;
    }

    private static /* synthetic */ Scheduler lambda$rollback$5(Scheduler scheduler) throws Exception {
        return scheduler;
    }

    private static /* synthetic */ Scheduler lambda$rollback$6(Scheduler scheduler) throws Exception {
        return scheduler;
    }

    private static /* synthetic */ Scheduler lambda$rollback$7(Scheduler scheduler) throws Exception {
        return scheduler;
    }

    public static void commit() {
        RxJavaPlugins.setSingleSchedulerHandler(new RxSchedulersHooker$$ExternalSyntheticLambda0());
        RxJavaPlugins.setComputationSchedulerHandler(new RxSchedulersHooker$$ExternalSyntheticLambda0());
        RxJavaPlugins.setIoSchedulerHandler(new RxSchedulersHooker$$ExternalSyntheticLambda0());
        RxJavaPlugins.setNewThreadSchedulerHandler(new RxSchedulersHooker$$ExternalSyntheticLambda0());
    }

    public static void rollback() {
        RxJavaPlugins.setSingleSchedulerHandler(new RxSchedulersHooker$$ExternalSyntheticLambda0());
        RxJavaPlugins.setComputationSchedulerHandler(new RxSchedulersHooker$$ExternalSyntheticLambda0());
        RxJavaPlugins.setIoSchedulerHandler(new RxSchedulersHooker$$ExternalSyntheticLambda0());
        RxJavaPlugins.setNewThreadSchedulerHandler(new RxSchedulersHooker$$ExternalSyntheticLambda0());
    }
}
