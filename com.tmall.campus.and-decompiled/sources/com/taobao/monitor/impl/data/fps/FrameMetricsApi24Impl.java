package com.taobao.monitor.impl.data.fps;

import android.annotation.SuppressLint;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.application.common.impl.ApmImpl;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.util.LimitedQueue;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"NewApi"})
public class FrameMetricsApi24Impl implements Window.OnFrameMetricsAvailableListener {
    public volatile boolean isScrolling;
    public final LimitedQueue<FrameMetrics> mBlockFrameMetricsQueue;
    public final List<Page> mListenPageList;
    public volatile String scrollType;

    public FrameMetricsApi24Impl(@NonNull Page page) {
        ArrayList arrayList = new ArrayList();
        this.mListenPageList = arrayList;
        this.isScrolling = false;
        this.mBlockFrameMetricsQueue = new LimitedQueue<>(5);
        arrayList.add(page);
    }

    public void listenSubPage(@NonNull final Page page) {
        Global.instance().frameMetricsHandler().post(new Runnable() { // from class: com.taobao.monitor.impl.data.fps.FrameMetricsApi24Impl.1
            @Override // java.lang.Runnable
            public void run() {
                FrameMetricsApi24Impl.this.mListenPageList.add(page);
            }
        });
    }

    public void unlistenSubPage(final Page page) {
        Global.instance().frameMetricsHandler().post(new Runnable() { // from class: com.taobao.monitor.impl.data.fps.FrameMetricsApi24Impl.2
            @Override // java.lang.Runnable
            public void run() {
                FrameMetricsApi24Impl.this.mListenPageList.remove(page);
            }
        });
    }

    public void onScrollStart(String str) {
        this.scrollType = str;
        this.isScrolling = true;
    }

    public void onScrollEnd() {
        this.isScrolling = false;
        this.mBlockFrameMetricsQueue.clear();
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        String str;
        FrameMetrics frameMetrics2 = new FrameMetrics(frameMetrics);
        long metric = frameMetrics2.getMetric(8);
        long j = metric / C11367C.MICROS_PER_SECOND;
        if (j > 250) {
            HashMap map = new HashMap();
            String strRelatedMainCauses = relatedMainCauses(frameMetrics2, metric, map);
            strRelatedImportantCausesStat = "DEFAULT".equals(strRelatedMainCauses) ? relatedImportantCausesStat(frameMetrics2, metric) : null;
            map.put("totalDurationNs", Long.valueOf(metric));
            ApmImpl.instance().getApmBlockListenerGroup().onBlock(map);
            this.mBlockFrameMetricsQueue.add(frameMetrics2);
            str = strRelatedImportantCausesStat;
            strRelatedImportantCausesStat = strRelatedMainCauses;
        } else {
            str = null;
        }
        for (Page page : this.mListenPageList) {
            if (page == null) {
                return;
            }
            page.incrementFrameMetricsCount();
            page.incrementFrameMetricsDropCount(i);
            if (this.isScrolling) {
                page.incrementScrollFrameMetricsCount();
                if (j > 250) {
                    page.incrementBlockFrameMetricsCount();
                    page.setMainBlockFrameCauses(strRelatedImportantCausesStat);
                    page.setImportantBlockFrameCauses(str);
                }
                if (j > 700) {
                    page.incrementFrozenFrameMetricsCount();
                }
            }
        }
        if (j > DynamicConstants.logFrameMetricsThreshold) {
            logFrameDetailData(frameMetrics2);
        }
    }

    public final String relatedMainCauses(FrameMetrics frameMetrics, long j, Map<String, Object> map) {
        String str;
        long j2 = j / 2;
        long metric = frameMetrics.getMetric(0);
        long jMax = -1;
        if (metric <= j2) {
            str = "DEFAULT";
        } else {
            jMax = Math.max(-1L, metric);
            str = "UNKNOWN_DELAY";
        }
        long metric2 = frameMetrics.getMetric(1);
        if (metric2 > j2) {
            jMax = Math.max(jMax, metric2);
            str = "INPUT_HANDLING";
        }
        long metric3 = frameMetrics.getMetric(2);
        if (metric3 > j2) {
            jMax = Math.max(jMax, metric3);
            str = "ANIMATION";
        }
        long metric4 = frameMetrics.getMetric(3);
        if (metric4 > j2) {
            jMax = Math.max(jMax, metric4);
            str = "LAYOUT_MEASURE";
        }
        long metric5 = frameMetrics.getMetric(4);
        if (metric5 > j2) {
            jMax = Math.max(jMax, metric5);
            str = "DRAW";
        }
        long metric6 = frameMetrics.getMetric(5);
        if (metric6 > j2) {
            jMax = Math.max(jMax, metric6);
            str = "SYNC";
        }
        long metric7 = frameMetrics.getMetric(6);
        if (metric7 > j2) {
            jMax = Math.max(jMax, metric7);
            str = "COMMAND_ISSUE";
        }
        long metric8 = frameMetrics.getMetric(7);
        if (metric8 > j2) {
            jMax = Math.max(jMax, metric8);
            str = "SWAP_BUFFERS";
        }
        if (map != null) {
            map.put("mainCause", str);
            map.put("mainCauseCostNs", Long.valueOf(jMax));
        }
        return str;
    }

    public final String relatedImportantCausesStat(FrameMetrics frameMetrics, long j) {
        long j2 = (long) (j * 0.3d);
        if (frameMetrics.getMetric(0) > j2) {
            return "UNKNOWN_DELAY";
        }
        if (frameMetrics.getMetric(1) > j2) {
            return "INPUT_HANDLING";
        }
        if (frameMetrics.getMetric(2) > j2) {
            return "ANIMATION";
        }
        if (frameMetrics.getMetric(3) > j2) {
            return "LAYOUT_MEASURE";
        }
        if (frameMetrics.getMetric(4) > j2) {
            return "DRAW";
        }
        if (frameMetrics.getMetric(5) > j2) {
            return "SYNC";
        }
        if (frameMetrics.getMetric(6) > j2) {
            return "COMMAND_ISSUE";
        }
        if (frameMetrics.getMetric(7) > j2) {
            return "SWAP_BUFFERS";
        }
        return null;
    }

    public final void logFrameDetailData(FrameMetrics frameMetrics) {
        StringBuilder sb = new StringBuilder();
        sb.append("FrameMetrics: isScrolling ");
        sb.append(this.isScrolling);
        sb.append("scrollType ");
        sb.append(this.scrollType);
        sb.append("MainBlockCause：");
        sb.append(relatedMainCauses(frameMetrics, frameMetrics.getMetric(8), null));
        DataLoggerUtils.log("FrameMetricsApi24", "FrameMetrics", sb);
    }

    public Queue<FrameMetrics> blockSnapshot() {
        return new ConcurrentLinkedQueue(this.mBlockFrameMetricsQueue);
    }

    @SuppressLint({"WrongConstant"})
    public static void toFrameMetricsString(StringBuilder sb, FrameMetrics frameMetrics) {
        sb.append("FIRST_DRAW_FRAME(绘制的该帧是否是第一帧, 0 不是, 1 是) ");
        sb.append(frameMetrics.getMetric(9));
        sb.append("\n");
        sb.append("UNKNOWN_DELAY_DURATION(UI线程响应并开始处理渲染的等待时间) ");
        sb.append(frameMetrics.getMetric(0) / C11367C.MICROS_PER_SECOND);
        sb.append("ms\n");
        sb.append("INPUT_HANDLING_DURATION(处理输入事件耗时) ");
        sb.append(frameMetrics.getMetric(1) / C11367C.MICROS_PER_SECOND);
        sb.append("ms\n");
        sb.append("ANIMATION_DURATION(动画执行回调耗时) ");
        sb.append(frameMetrics.getMetric(2) / C11367C.MICROS_PER_SECOND);
        sb.append("ms\n");
        sb.append("LAYOUT_MEASURE_DURATION(measure和layout耗时) ");
        sb.append(frameMetrics.getMetric(3) / C11367C.MICROS_PER_SECOND);
        sb.append("ms\n");
        sb.append("DRAW_DURATION(draw耗时) ");
        sb.append(frameMetrics.getMetric(4) / C11367C.MICROS_PER_SECOND);
        sb.append("ms\n");
        sb.append("SYNC_DURATION(render线程同步耗时) ");
        sb.append(frameMetrics.getMetric(5) / C11367C.MICROS_PER_SECOND);
        sb.append("ms\n");
        sb.append("COMMAND_ISSUE_DURATION(向GPU发送绘制命令耗时) ");
        sb.append(frameMetrics.getMetric(6) / C11367C.MICROS_PER_SECOND);
        sb.append("ms\n");
        sb.append("SWAP_BUFFERS_DURATION(交换缓冲队列耗时) ");
        sb.append(frameMetrics.getMetric(7) / C11367C.MICROS_PER_SECOND);
        sb.append("ms\n");
        sb.append("TOTAL_DURATION(总耗时) ");
        sb.append(frameMetrics.getMetric(8) / C11367C.MICROS_PER_SECOND);
        sb.append("ms\n");
        sb.append("VSYNC_TIMESTAMP ");
        sb.append(frameMetrics.getMetric(11));
        sb.append("\n");
        sb.append("INTENDED_VSYNC_TIMESTAMP ");
        sb.append(frameMetrics.getMetric(10));
        sb.append("\n");
    }
}
