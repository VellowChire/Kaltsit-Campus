package com.taobao.rxm.produce;

import android.text.TextUtils;
import com.taobao.rxm.common.Releasable;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.request.MultiplexCancelListener;
import com.taobao.rxm.request.RequestContext;
import com.taobao.rxm.schedule.ScheduleResultWrapper;
import com.taobao.tcommon.log.FLog;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class RequestMultiplexProducer<OUT extends Releasable, CONTEXT extends RequestContext> extends BaseChainProducer<OUT, OUT, CONTEXT> implements MultiplexCancelListener {
    public Map<Integer, ArrayList<Consumer<OUT, CONTEXT>>> mConsumerGroups;
    public Map<String, Integer> mKeyToGroupId;
    public Class<OUT> mOutClass;

    public RequestMultiplexProducer(Class<OUT> cls) {
        super(1, 29);
        this.mKeyToGroupId = new ConcurrentHashMap();
        this.mConsumerGroups = new ConcurrentHashMap();
        this.mOutClass = cls;
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public Type getOutType() {
        return this.mOutClass;
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public Type getNextOutType() {
        return this.mOutClass;
    }

    @Override // com.taobao.rxm.produce.ChainProducer
    public boolean conductResult(Consumer<OUT, CONTEXT> consumer) {
        ArrayList<Consumer<OUT, CONTEXT>> arrayList;
        boolean z;
        CONTEXT context = consumer.getContext();
        String multiplexKey = context.getMultiplexKey();
        synchronized (this) {
            try {
                Integer numValueOf = this.mKeyToGroupId.get(multiplexKey);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(context.getId());
                    this.mKeyToGroupId.put(multiplexKey, numValueOf);
                    arrayList = new ArrayList<>(2);
                    this.mConsumerGroups.put(numValueOf, arrayList);
                    z = false;
                } else {
                    arrayList = this.mConsumerGroups.get(numValueOf);
                    z = true;
                }
                context.setMultiplexPipeline(numValueOf.intValue());
                context.setMultiplexCancelListener(this);
                addConsumer2Group(arrayList, consumer);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void addConsumer2Group(ArrayList<Consumer<OUT, CONTEXT>> arrayList, Consumer<OUT, CONTEXT> consumer) {
        arrayList.add(consumer);
        int schedulePriority = consumer.getContext().getSchedulePriority();
        CONTEXT context = getPipelineConsumer(arrayList).getContext();
        if (schedulePriority > context.getSchedulePriority()) {
            context.setSchedulePriority(schedulePriority);
        }
        if (!context.isCancelled() || consumer.getContext().isCancelledInMultiplex()) {
            return;
        }
        context.cancelInMultiplex(false);
    }

    public final Consumer<OUT, CONTEXT> getPipelineConsumer(ArrayList<Consumer<OUT, CONTEXT>> arrayList) {
        return arrayList.get(0);
    }

    public final void dispatchResultByType(Consumer<OUT, CONTEXT> consumer, ScheduleResultWrapper<OUT> scheduleResultWrapper) {
        CONTEXT context = consumer.getContext();
        ArrayList<Consumer<OUT, CONTEXT>> arrayList = this.mConsumerGroups.get(Integer.valueOf(context.getId()));
        String multiplexKey = context.getMultiplexKey();
        if (arrayList == null) {
            FLog.m78601w("RxSysLog", "[RequestMultiplex] group has been removed from multiplex, but pipeline is still producing new result(multiplex:%s, id:%d, pipeline:%d, type:%d)", multiplexKey, Integer.valueOf(context.getId()), Integer.valueOf(context.getMultiplexPipeline()), Integer.valueOf(scheduleResultWrapper.consumeType));
            return;
        }
        synchronized (this) {
            try {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Consumer<OUT, CONTEXT> consumer2 = arrayList.get(i);
                    CONTEXT context2 = consumer2.getContext();
                    if (consumer2 != consumer) {
                        context2.syncFrom(context);
                    }
                    if (!context2.isCancelledInMultiplex()) {
                        int i2 = scheduleResultWrapper.consumeType;
                        if (i2 == 1) {
                            consumer2.onNewResult(scheduleResultWrapper.newResult, scheduleResultWrapper.isLast);
                        } else if (i2 == 4) {
                            consumer2.onProgressUpdate(scheduleResultWrapper.progress);
                        } else if (i2 == 8) {
                            FLog.m78599e("RxSysLog", "[RequestMultiplex] ID=%d consumers of the group were not all cancelled, but pipeline dispatched cancellation result", Integer.valueOf(context2.getId()));
                            consumer2.onCancellation();
                        } else if (i2 == 16) {
                            consumer2.onFailure(scheduleResultWrapper.throwable);
                        }
                    } else {
                        if (scheduleResultWrapper.consumeType == 16) {
                            FLog.m78600i("RxSysLog", "[RequestMultiplex] ID=%d received error after cancellation, throwable=%s", Integer.valueOf(context2.getId()), scheduleResultWrapper.throwable);
                        }
                        consumer2.onCancellation();
                    }
                }
                if (scheduleResultWrapper.isLast) {
                    if (!TextUtils.isEmpty(multiplexKey)) {
                        this.mKeyToGroupId.remove(multiplexKey);
                    }
                    this.mConsumerGroups.remove(Integer.valueOf(context.getId()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isGroupCancelled(ArrayList<Consumer<OUT, CONTEXT>> arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (!arrayList.get(i).getContext().isCancelledInMultiplex()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.taobao.rxm.request.MultiplexCancelListener
    public void onCancelRequest(RequestContext requestContext) {
        ArrayList<Consumer<OUT, CONTEXT>> arrayList;
        Consumer<OUT, CONTEXT> pipelineConsumer;
        boolean z;
        String multiplexKey = requestContext.getMultiplexKey();
        if (this.mKeyToGroupId.containsKey(multiplexKey) && (arrayList = this.mConsumerGroups.get(Integer.valueOf(requestContext.getMultiplexPipeline()))) != null) {
            synchronized (this) {
                try {
                    pipelineConsumer = getPipelineConsumer(arrayList);
                    z = pipelineConsumer.getContext().isCancelled() || isGroupCancelled(arrayList);
                    if (z) {
                        this.mKeyToGroupId.remove(multiplexKey);
                        FLog.m78597d("RxSysLog", "[RequestMultiplex] all of context in group[key:%s] were cancelled, remove it from KeyToGroupId", multiplexKey);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                pipelineConsumer.getContext().cancelInMultiplex(true);
            }
        }
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer
    public void consumeNewResult(Consumer<OUT, CONTEXT> consumer, boolean z, OUT out) {
        ScheduleResultWrapper<OUT> scheduleResultWrapper = new ScheduleResultWrapper<>(1, z);
        scheduleResultWrapper.newResult = out;
        dispatchResultByType(consumer, scheduleResultWrapper);
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer
    public void consumeProgressUpdate(Consumer<OUT, CONTEXT> consumer, float f) {
        ScheduleResultWrapper<OUT> scheduleResultWrapper = new ScheduleResultWrapper<>(4, false);
        scheduleResultWrapper.progress = f;
        dispatchResultByType(consumer, scheduleResultWrapper);
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer
    public void consumeCancellation(Consumer<OUT, CONTEXT> consumer) {
        dispatchResultByType(consumer, new ScheduleResultWrapper<>(8, true));
    }

    @Override // com.taobao.rxm.produce.BaseChainProducer
    public void consumeFailure(Consumer<OUT, CONTEXT> consumer, Throwable th) {
        ScheduleResultWrapper<OUT> scheduleResultWrapper = new ScheduleResultWrapper<>(16, true);
        scheduleResultWrapper.throwable = th;
        dispatchResultByType(consumer, scheduleResultWrapper);
    }
}
