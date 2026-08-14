package com.taobao.rxm.produce;

import android.text.TextUtils;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.ConsumeType;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.consume.DelegateConsumerPool;
import com.taobao.rxm.request.RequestContext;
import com.taobao.rxm.schedule.ScheduleResultWrapper;
import com.taobao.rxm.schedule.ScheduledAction;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.tcommon.core.Preconditions;
import com.taobao.tcommon.log.FLog;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ChainProducer<OUT, NEXT_OUT extends Releasable, CONTEXT extends RequestContext> implements Producer<OUT, CONTEXT> {
    public Scheduler mConsumeScheduler;
    public final ConsumeType mConsumeType;
    public Type[] mGenericTypes;
    public final String mName;
    public Producer<NEXT_OUT, CONTEXT> mNextProducer;
    public Scheduler mProduceScheduler;
    public final int mProduceType;

    public boolean conductResult(Consumer<OUT, CONTEXT> consumer) {
        return false;
    }

    public abstract DelegateConsumerPool<OUT, NEXT_OUT, CONTEXT> getDelegateConsumerPool();

    public abstract void scheduleConductingResult(Scheduler scheduler, Consumer<OUT, CONTEXT> consumer, ScheduleResultWrapper<NEXT_OUT> scheduleResultWrapper, boolean z);

    public ChainProducer(String str, int i, int i2) {
        this.mName = getDefaultName(str);
        this.mProduceType = i;
        this.mConsumeType = new ConsumeType(i2);
    }

    public final String getDefaultName(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String name = getClass().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf != -1 ? name.substring(iLastIndexOf + 1) : name;
    }

    public final boolean isChainEndNode() {
        return this.mProduceType == 2;
    }

    public boolean maySkipResultConsume() {
        return (isChainEndNode() || getConsumeType().activeOn(1)) ? false : true;
    }

    public final void onProduceStart(Consumer<OUT, CONTEXT> consumer, boolean z, boolean z2) {
        ProducerListener producerListener = consumer.getContext().getProducerListener();
        if (producerListener != null) {
            producerListener.onEnterIn(consumer.getContext(), getClass(), z, z2);
        }
    }

    public final void onProduceFinish(Consumer<OUT, CONTEXT> consumer, boolean z, boolean z2, boolean z3) {
        ProducerListener producerListener = consumer.getContext().getProducerListener();
        if (producerListener != null) {
            producerListener.onExitOut(consumer.getContext(), getClass(), z, z2, z3);
        }
    }

    public void onConductStart(Consumer<OUT, CONTEXT> consumer) {
        onProduceStart(consumer, false, false);
    }

    public void onConductFinish(Consumer<OUT, CONTEXT> consumer, boolean z) {
        onProduceFinish(consumer, false, z, false);
    }

    public void onConsumeStart(Consumer<OUT, CONTEXT> consumer, boolean z) {
        onProduceStart(consumer, true, z);
    }

    public void onConsumeFinish(Consumer<OUT, CONTEXT> consumer, boolean z, boolean z2) {
        onProduceFinish(consumer, true, z, z2);
    }

    public boolean conductResult(Consumer<OUT, CONTEXT> consumer, ScheduledAction scheduledAction) {
        return conductResult(consumer);
    }

    public int getProduceType() {
        return this.mProduceType;
    }

    public ConsumeType getConsumeType() {
        return this.mConsumeType;
    }

    public ChainProducer<OUT, NEXT_OUT, CONTEXT> produceOn(Scheduler scheduler) {
        this.mProduceScheduler = scheduler;
        return this;
    }

    public ChainProducer<OUT, NEXT_OUT, CONTEXT> consumeOn(Scheduler scheduler) {
        this.mConsumeScheduler = scheduler;
        return this;
    }

    public Scheduler getProduceScheduler() {
        return this.mProduceScheduler;
    }

    public Scheduler getConsumeScheduler() {
        return this.mConsumeScheduler;
    }

    public final boolean ensureGenericTypes() {
        if (this.mGenericTypes != null) {
            return true;
        }
        try {
            this.mGenericTypes = ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments();
            return true;
        } catch (Exception e) {
            FLog.m78599e("RxSysLog", "chain producer get generic types error=%s", e);
            return false;
        }
    }

    public Type getOutType() {
        if (ensureGenericTypes()) {
            return this.mGenericTypes[0];
        }
        return null;
    }

    public Type getNextOutType() {
        if (!ensureGenericTypes()) {
            return null;
        }
        Type[] typeArr = this.mGenericTypes;
        Type type = typeArr[1];
        return type == RequestContext.class ? typeArr[0] : type;
    }

    public Producer<NEXT_OUT, CONTEXT> getNextProducer() {
        return this.mNextProducer;
    }

    public <NN_OUT extends Releasable> ChainProducer setNextProducer(ChainProducer<NEXT_OUT, NN_OUT, CONTEXT> chainProducer) {
        Preconditions.checkNotNull(chainProducer);
        this.mNextProducer = chainProducer;
        return chainProducer;
    }

    public String getName() {
        return this.mName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void scheduleNewResult(Consumer<OUT, CONTEXT> consumer, boolean z, NEXT_OUT next_out, boolean z2) {
        ScheduleResultWrapper<NEXT_OUT> scheduleResultWrapper = new ScheduleResultWrapper<>(1, z);
        scheduleResultWrapper.newResult = next_out;
        scheduleConductingResult(this.mConsumeScheduler, consumer, scheduleResultWrapper, z2);
    }

    public void scheduleNewResult(Consumer<OUT, CONTEXT> consumer, boolean z, NEXT_OUT next_out) {
        scheduleNewResult(consumer, z, next_out, true);
    }

    public void scheduleProgressUpdate(Consumer<OUT, CONTEXT> consumer, float f) {
        ScheduleResultWrapper<NEXT_OUT> scheduleResultWrapper = new ScheduleResultWrapper<>(4, false);
        scheduleResultWrapper.progress = f;
        scheduleConductingResult(this.mConsumeScheduler, consumer, scheduleResultWrapper);
    }

    public void scheduleCancellation(Consumer<OUT, CONTEXT> consumer) {
        scheduleConductingResult(this.mConsumeScheduler, consumer, new ScheduleResultWrapper<>(8, true));
    }

    public void scheduleFailure(Consumer<OUT, CONTEXT> consumer, Throwable th) {
        ScheduleResultWrapper<NEXT_OUT> scheduleResultWrapper = new ScheduleResultWrapper<>(16, true);
        scheduleResultWrapper.throwable = th;
        scheduleConductingResult(this.mConsumeScheduler, consumer, scheduleResultWrapper);
    }

    public void scheduleConductingResult(Scheduler scheduler, Consumer<OUT, CONTEXT> consumer, ScheduleResultWrapper<NEXT_OUT> scheduleResultWrapper) {
        scheduleConductingResult(scheduler, consumer, scheduleResultWrapper, true);
    }
}
