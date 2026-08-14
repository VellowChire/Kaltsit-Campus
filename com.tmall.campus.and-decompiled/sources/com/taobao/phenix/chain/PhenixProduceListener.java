package com.taobao.phenix.chain;

import android.text.TextUtils;
import com.taobao.android.sopatch.common.Constants;
import com.taobao.phenix.bitmap.BitmapProcessProducer;
import com.taobao.phenix.cache.disk.DiskCacheReader;
import com.taobao.phenix.cache.memory.MemoryCacheProducer;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.decode.DecodeProducer;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.MemCacheMissPhenixEvent;
import com.taobao.phenix.loader.file.LocalImageProducer;
import com.taobao.phenix.loader.network.NetworkImageProducer;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.phenix.request.ImageStatistics;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.produce.ProducerListener;
import com.taobao.rxm.schedule.ScheduleResultWrapper;
import com.taobao.rxm.schedule.ScheduledAction;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.tcommon.core.RuntimeUtil;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class PhenixProduceListener implements ProducerListener<ImageRequest> {
    public final ImageDecodingListener mImageDecodingListener;
    public final IPhenixListener<MemCacheMissPhenixEvent> mMemMissListener;
    public Scheduler mMemMissScheduler;
    public Map<String, Long> mProduceTimeline = new ConcurrentHashMap();
    public final ImageRequest mRequest;
    public ScheduledAction mScheduleAction;

    public static class MonitorNode {
        public ImageStatistics.FromType from;
        public String key;

        public MonitorNode(String str, ImageStatistics.FromType fromType) {
            this.key = str;
            this.from = fromType;
        }
    }

    public PhenixProduceListener(ImageRequest imageRequest, IPhenixListener<MemCacheMissPhenixEvent> iPhenixListener, ImageDecodingListener imageDecodingListener) {
        this.mMemMissListener = iPhenixListener;
        this.mRequest = imageRequest;
        this.mImageDecodingListener = imageDecodingListener;
    }

    public void setMemMissScheduler(Scheduler scheduler) {
        this.mMemMissScheduler = scheduler;
    }

    public final MonitorNode getMonitorNodeFromProducer(Class cls, boolean z) {
        if (cls == MemoryCacheProducer.class) {
            return new MonitorNode("memoryLookup", ImageStatistics.FromType.FROM_MEMORY_CACHE);
        }
        if (cls == LocalImageProducer.class) {
            return new MonitorNode("localFile", ImageStatistics.FromType.FROM_LOCAL_FILE);
        }
        if (cls == DiskCacheReader.class) {
            return new MonitorNode("cacheLookup", ImageStatistics.FromType.FROM_DISK_CACHE);
        }
        if (cls == NetworkImageProducer.class) {
            return new MonitorNode(z ? Constants.Stage.DOWNLOAD : "connect", ImageStatistics.FromType.FROM_NETWORK);
        }
        if (cls == BitmapProcessProducer.class) {
            return new MonitorNode(z ? "bitmapProcess" : "scaleTime", z ? ImageStatistics.FromType.FROM_UNKNOWN : ImageStatistics.FromType.FROM_LARGE_SCALE);
        }
        if (cls == DecodeProducer.class) {
            return new MonitorNode("decode", ImageStatistics.FromType.FROM_UNKNOWN);
        }
        return null;
    }

    @Override // com.taobao.rxm.produce.ProducerListener
    public void onEnterIn(ImageRequest imageRequest, Class cls, boolean z, boolean z2) {
        MonitorNode monitorNodeFromProducer;
        String str;
        if ((z && !z2) || (monitorNodeFromProducer = getMonitorNodeFromProducer(cls, z)) == null || (str = monitorNodeFromProducer.key) == null) {
            return;
        }
        this.mProduceTimeline.put(str, Long.valueOf(0 - System.currentTimeMillis()));
        ImageDecodingListener imageDecodingListener = this.mImageDecodingListener;
        if (imageDecodingListener == null || cls != DecodeProducer.class) {
            return;
        }
        imageDecodingListener.onDecodeStart(imageRequest.getId(), imageRequest.getPath());
    }

    @Override // com.taobao.rxm.produce.ProducerListener
    public void onExitOut(ImageRequest imageRequest, Class cls, boolean z, boolean z2, boolean z3) {
        MonitorNode monitorNodeFromProducer;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        callMemMissListenerIfNeed(cls, z, z2);
        if ((z && !z3) || (monitorNodeFromProducer = getMonitorNodeFromProducer(cls, z)) == null || (str = monitorNodeFromProducer.key) == null) {
            return;
        }
        Long l = this.mProduceTimeline.get(str);
        if (l != null && l.longValue() < 0) {
            this.mProduceTimeline.put(monitorNodeFromProducer.key, Long.valueOf(jCurrentTimeMillis + l.longValue()));
        }
        if (z2 && monitorNodeFromProducer.from != ImageStatistics.FromType.FROM_UNKNOWN) {
            this.mRequest.getStatistics().fromType(monitorNodeFromProducer.from);
        }
        ImageDecodingListener imageDecodingListener = this.mImageDecodingListener;
        if (imageDecodingListener == null || cls != DecodeProducer.class) {
            return;
        }
        imageDecodingListener.onDecodeFinish(imageRequest.getId(), imageRequest.getPath());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void callMemMissListenerIfNeed(Class cls, boolean z, boolean z2) {
        boolean z3;
        if (this.mMemMissListener == null || z || z2 || cls != MemoryCacheProducer.class) {
            return;
        }
        if (!Phenix.instance().isNewCallbackMode() || RuntimeUtil.isMainThread() || this.mRequest.getRequestThreadId() == -1 || TextUtils.isEmpty(this.mRequest.getRequestThreadName())) {
            z3 = false;
        } else {
            z3 = true;
            UnitedLog.m78572e("Phenix", "callMemMissListenerIfNeed", this.mRequest, true);
        }
        Scheduler scheduler = this.mMemMissScheduler;
        if (scheduler != null && ((!scheduler.isScheduleMainThread() || !RuntimeUtil.isMainThread()) && !z3)) {
            if (this.mScheduleAction == null) {
                this.mScheduleAction = new ScheduledAction(3, null, 0 == true ? 1 : 0) { // from class: com.taobao.phenix.chain.PhenixProduceListener.1
                    @Override // com.taobao.rxm.schedule.ScheduledAction
                    public void run(Consumer consumer, ScheduleResultWrapper scheduleResultWrapper) {
                        MemCacheMissPhenixEvent memCacheMissPhenixEvent = new MemCacheMissPhenixEvent(PhenixProduceListener.this.mRequest.getPhenixTicket());
                        memCacheMissPhenixEvent.setUrl(PhenixProduceListener.this.mRequest.getPath());
                        PhenixProduceListener.this.mMemMissListener.onHappen(memCacheMissPhenixEvent);
                    }
                };
            }
            this.mMemMissScheduler.schedule(this.mScheduleAction);
            return;
        }
        this.mMemMissListener.onHappen(new MemCacheMissPhenixEvent(this.mRequest.getPhenixTicket()));
    }

    public Map<String, Long> getProduceTimeline() {
        return this.mProduceTimeline;
    }
}
