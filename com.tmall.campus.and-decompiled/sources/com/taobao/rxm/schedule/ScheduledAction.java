package com.taobao.rxm.schedule;

import android.os.Process;
import androidx.annotation.NonNull;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.request.RequestCancelListener;
import com.taobao.rxm.request.RequestContext;
import com.taobao.tcommon.core.RuntimeUtil;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ScheduledAction implements Runnable, Comparable<ScheduledAction> {
    public static ThreadLocal<ScheduledAction> sActionCallerThreadLocal = new ThreadLocal<>();
    public ScheduledActionPool mActionPool;
    public boolean mAllowedDirectRun;
    public ScheduledActionListener mBranchActionListener;
    public Consumer<?, ? extends RequestContext> mConsumer;
    public boolean mIsNotConsumeAction;
    public ScheduledActionListener mMasterActionListener;
    public int mPriority = 1;
    public Integer mRejectedStackDepth;
    public ScheduleResultWrapper mResultWrapper;
    public long mRunningThreadId;
    public int mState;
    public long mTimeStamp;

    public abstract void run(Consumer consumer, ScheduleResultWrapper scheduleResultWrapper);

    public ScheduledAction(int i, Consumer<?, ? extends RequestContext> consumer, ScheduleResultWrapper scheduleResultWrapper) {
        reset(i, consumer, scheduleResultWrapper);
    }

    public ScheduledAction(int i, Consumer<?, ? extends RequestContext> consumer, ScheduleResultWrapper scheduleResultWrapper, boolean z) {
        reset(i, consumer, scheduleResultWrapper, z);
    }

    public ScheduledAction reset() {
        reset(1, null, null);
        return this;
    }

    public ScheduledAction reset(int i, Consumer<?, ? extends RequestContext> consumer, ScheduleResultWrapper scheduleResultWrapper) {
        return reset(i, consumer, scheduleResultWrapper, true);
    }

    public synchronized ScheduledAction reset(int i, Consumer<?, ? extends RequestContext> consumer, ScheduleResultWrapper scheduleResultWrapper, boolean z) {
        this.mTimeStamp = System.nanoTime();
        this.mPriority = i;
        this.mConsumer = consumer;
        this.mResultWrapper = scheduleResultWrapper;
        this.mAllowedDirectRun = z;
        this.mRejectedStackDepth = null;
        this.mState = 1;
        this.mRunningThreadId = 0L;
        this.mMasterActionListener = null;
        this.mBranchActionListener = null;
        this.mIsNotConsumeAction = false;
        return this;
    }

    public Integer getRejectedStackDepth() {
        return this.mRejectedStackDepth;
    }

    public int getState() {
        return this.mState;
    }

    public long getRunningThreadId() {
        return this.mRunningThreadId;
    }

    public boolean canRunDirectly() {
        return (RuntimeUtil.isMainThread() || mayStackOverflowAfterRejected() || !this.mAllowedDirectRun) ? false : true;
    }

    public boolean mayStackOverflowAfterRejected() {
        ScheduledAction scheduledAction;
        if (this.mRejectedStackDepth == null) {
            if (!RuntimeUtil.isMainThread() && (scheduledAction = sActionCallerThreadLocal.get()) != null && scheduledAction.getState() == 2 && scheduledAction.getRunningThreadId() == Thread.currentThread().getId()) {
                this.mRejectedStackDepth = scheduledAction.getRejectedStackDepth();
            } else {
                this.mRejectedStackDepth = 0;
            }
        }
        Integer num = this.mRejectedStackDepth;
        return num != null && num.intValue() >= 10;
    }

    public int getPriority() {
        return this.mPriority;
    }

    public long getTimeStamp() {
        return this.mTimeStamp;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull ScheduledAction scheduledAction) {
        int priority = scheduledAction.getPriority() - getPriority();
        return priority == 0 ? (int) (this.mTimeStamp - scheduledAction.getTimeStamp()) : priority;
    }

    public void setMasterActionListener(ScheduledActionListener scheduledActionListener) {
        this.mMasterActionListener = scheduledActionListener;
    }

    public void setBranchActionListener(ScheduledActionListener scheduledActionListener) {
        this.mBranchActionListener = scheduledActionListener;
    }

    public synchronized void setScheduledActionPool(ScheduledActionPool scheduledActionPool) {
        this.mActionPool = scheduledActionPool;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.mRunningThreadId = Thread.currentThread().getId();
        if (!RuntimeUtil.isMainThread()) {
            try {
                Process.setThreadPriority(10);
            } catch (Throwable unused) {
            }
            ScheduledAction scheduledAction = sActionCallerThreadLocal.get();
            if (scheduledAction != null && scheduledAction.getState() == 2 && scheduledAction.getRunningThreadId() == Thread.currentThread().getId()) {
                Integer num = this.mRejectedStackDepth;
                this.mRejectedStackDepth = Integer.valueOf((num != null ? num.intValue() : 0) + 1);
            } else {
                this.mRejectedStackDepth = 0;
            }
            sActionCallerThreadLocal.set(this);
        }
        this.mState = 2;
        run(this.mConsumer, this.mResultWrapper);
        if (!RuntimeUtil.isMainThread()) {
            sActionCallerThreadLocal.set(this);
        }
        ScheduledActionListener scheduledActionListener = this.mMasterActionListener;
        if (scheduledActionListener != null) {
            scheduledActionListener.onActionFinished(this);
        }
        ScheduledActionListener scheduledActionListener2 = this.mBranchActionListener;
        if (scheduledActionListener2 != null) {
            scheduledActionListener2.onActionFinished(this);
        }
        this.mState = 3;
        synchronized (this) {
            try {
                ScheduledActionPool scheduledActionPool = this.mActionPool;
                if (scheduledActionPool != null) {
                    scheduledActionPool.recycle(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(hashCode()));
        sb.append("@(");
        Object obj = this.mConsumer;
        if (obj == null) {
            obj = "NullConsumer";
        }
        sb.append(obj);
        sb.append(")[");
        sb.append(this.mPriority);
        sb.append(", ");
        sb.append(this.mTimeStamp);
        sb.append("]");
        return sb.toString();
    }

    public boolean isProduceAction() {
        return this.mResultWrapper == null;
    }

    public boolean isConsumeAction() {
        return (this.mIsNotConsumeAction && this.mResultWrapper == null) ? false : true;
    }

    public void notConsumeAction(boolean z) {
        this.mIsNotConsumeAction = z;
    }

    public final synchronized RequestContext getRequest() {
        Consumer<?, ? extends RequestContext> consumer = this.mConsumer;
        if (consumer == null || consumer.getContext() == null) {
            return null;
        }
        return this.mConsumer.getContext();
    }

    public int getContextId() {
        RequestContext request = getRequest();
        if (request != null) {
            return request.getId();
        }
        return -1;
    }

    public void registerCancelListener(RequestCancelListener requestCancelListener) {
        RequestContext request = getRequest();
        if (request != null) {
            request.registerCancelListener(requestCancelListener);
        }
    }

    public synchronized void unregisterCancelListener(RequestCancelListener requestCancelListener) {
        RequestContext request = getRequest();
        if (request != null) {
            request.unregisterCancelListener(requestCancelListener);
        }
    }

    public synchronized void cancelActing() {
        try {
            ScheduleResultWrapper scheduleResultWrapper = this.mResultWrapper;
            if (scheduleResultWrapper != null) {
                OUT out = scheduleResultWrapper.newResult;
                if (out instanceof Releasable) {
                    ((Releasable) out).release();
                }
            }
            Consumer<?, ? extends RequestContext> consumer = this.mConsumer;
            if (consumer != null) {
                consumer.onCancellation();
                ScheduledActionPool scheduledActionPool = this.mActionPool;
                if (scheduledActionPool != null) {
                    scheduledActionPool.recycle(this);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
