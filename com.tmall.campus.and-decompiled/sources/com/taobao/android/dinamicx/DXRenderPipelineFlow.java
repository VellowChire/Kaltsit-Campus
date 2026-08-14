package com.taobao.android.dinamicx;

import android.view.View;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.DXTraceContant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.IDXFlattenNode;
import com.taobao.android.dinamicx_v4.loader.DXExtensionSectionLoader;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXRenderPipelineFlow {
    public static final String DATA_PARSE_TIME = "dataParseTime";
    public static final int DX_PIPELINE_MODE_RENDER = 0;
    public static final int DX_PIPELINE_MODE_SIZE = 1;
    public static final String END_STAGE = "endStage";
    public static final String FLATTEN_TIME = "flattenTime";
    public static final String FROM_STAGE = "fromStage";
    public static final String LAYOUT_TIME = "layoutTime";
    public static final String LOAD_BINARY_TIME = "loadBinaryTime";
    public static final String MEASURE_TIME = "measureTime";
    public static final String PIPELINE_TYPE = "pipelineType";
    public static final String RENDER_TIME = "renderTime";
    protected IDXFlattenNode flattenWidgetNode;
    private RenderPipelineFlowListener flowListener;
    protected int heightSpec;
    private final boolean isFixSimplePipelineViewRef = DXConfigCenter.isFixSimplePipelineViewRef();
    protected int pipelineMode;
    protected View rootView;
    protected WeakReference<View> rootViewRef;
    protected DXRuntimeContext runtimeContext;
    protected int stage;
    protected int stageFrom;
    protected int stageTo;
    protected DXWidgetNode widgetNode;
    protected int widthSpec;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DXPipelineMode {
    }

    public interface RenderPipelineFlowListener {
        void renderDidDiff();

        void renderDidFlatten();

        void renderDidLayout();

        void renderDidLoad();

        void renderDidMeasure();

        void renderDidParse();

        void renderDidRender();

        void renderWillDiff();

        void renderWillFlatten();

        void renderWillLayout();

        void renderWillLoad();

        void renderWillMeasure();

        void renderWillParse();

        void renderWillRender();
    }

    public DXRenderPipelineFlow() {
    }

    public DXRenderPipelineFlow(RenderPipelineFlowListener renderPipelineFlowListener) {
        this.flowListener = renderPipelineFlowListener;
    }

    public void run(int i, int i2) {
        run(i, i2, null, null);
    }

    public void run(int i, int i2, @Nullable DXRenderOptions dXRenderOptions) {
        run(i, i2, dXRenderOptions, null);
    }

    public void run(int i, int i2, @Nullable DXRenderOptions dXRenderOptions, @Nullable SimplePipelineMonitorMap simplePipelineMonitorMap) {
        DXWidgetNode childAt;
        if (i > i2) {
            return;
        }
        try {
            this.stageFrom = i;
            this.stageTo = i2;
            if (simplePipelineMonitorMap == null) {
                simplePipelineMonitorMap = new SimplePipelineMonitorMap();
            }
            simplePipelineMonitorMap.extraParamMapPut("pipelineType", 2);
            simplePipelineMonitorMap.extraParamMapPut("fromStage", Integer.valueOf(i));
            simplePipelineMonitorMap.extraParamMapPut("endStage", Integer.valueOf(i2));
            simplePipelineMonitorMap.extraParamMapPut("renderType", Integer.valueOf(this.runtimeContext.getRefreshType()));
            this.runtimeContext.putPerformTrackerData(DXRenderPipeline.THREAD_NAME, Thread.currentThread().getName());
            DXWidgetNode dXWidgetNode = this.widgetNode;
            String templateId = (dXWidgetNode == null || dXWidgetNode.getDXRuntimeContext() == null) ? null : this.widgetNode.getDXRuntimeContext().getTemplateId();
            this.stage = i;
            while (this.stage <= i2) {
                if (dXRenderOptions != null && ((dXRenderOptions.getRenderType() == 1 || dXRenderOptions.getRenderType() == 2) && dXRenderOptions.isCanceled())) {
                    return;
                }
                switch (this.stage) {
                    case 0:
                    case 1:
                        DXTraceUtil.beginSection(DXTraceContant.DX_SIMPLE_PIPELINE_RENDER_WT_LOAD, " : ", templateId);
                        if (doLoad() == null) {
                            return;
                        } else {
                            DXTraceUtil.endSection();
                        }
                        break;
                    case 2:
                        DXTraceUtil.beginSection(DXTraceContant.DX_SIMPLE_PIPELINE_RENDER_WT_PARSER, " : ", templateId);
                        long jNanoTime = System.nanoTime();
                        if (doParse() == null) {
                            return;
                        }
                        simplePipelineMonitorMap.consumeTimeMapPut("dataParseTime", Long.valueOf(System.nanoTime() - jNanoTime));
                        DXTraceUtil.endSection();
                        break;
                    case 3:
                        DXTraceUtil.beginSection(DXTraceContant.DX_SIMPLE_PIPELINE_RENDER_WT_MEASURE, " : ", templateId);
                        long jNanoTime2 = System.nanoTime();
                        if (doMeasure() == null) {
                            return;
                        }
                        simplePipelineMonitorMap.consumeTimeMapPut("measureTime", Long.valueOf(System.nanoTime() - jNanoTime2));
                        DXTraceUtil.endSection();
                        break;
                    case 4:
                        DXTraceUtil.beginSection(DXTraceContant.DX_SIMPLE_PIPELINE_RENDER_WT_LAYOUT, " : ", templateId);
                        long jNanoTime3 = System.nanoTime();
                        if (doLayout() == null) {
                            return;
                        }
                        simplePipelineMonitorMap.consumeTimeMapPut("layoutTime", Long.valueOf(System.nanoTime() - jNanoTime3));
                        DXTraceUtil.endSection();
                        break;
                    case 5:
                        DXTraceUtil.beginSection(DXTraceContant.DX_SIMPLE_PIPELINE_RENDER_WT_FLATTEN, " : ", templateId);
                        long jNanoTime4 = System.nanoTime();
                        if (doFlatten() == null) {
                            return;
                        }
                        simplePipelineMonitorMap.consumeTimeMapPut("flattenTime", Long.valueOf(System.nanoTime() - jNanoTime4));
                        DXTraceUtil.endSection();
                        break;
                    case 6:
                        if (doDiff() == null) {
                            return;
                        }
                        break;
                    case 7:
                        long jNanoTime5 = System.nanoTime();
                        if (doRender(dXRenderOptions) == null) {
                            return;
                        } else {
                            simplePipelineMonitorMap.consumeTimeMapPut("renderTime", Long.valueOf(System.nanoTime() - jNanoTime5));
                        }
                        break;
                    case 8:
                        DXWidgetNode dXWidgetNode2 = this.widgetNode;
                        if ((dXWidgetNode2 instanceof DXTemplateWidgetNode) && dXWidgetNode2.getChildrenCount() > 0 && (childAt = this.widgetNode.getChildAt(0)) != null && childAt.isV4Node() && !childAt.getStatInPrivateFlags(1048576)) {
                            List<DXExtensionSectionLoader.DXEffectBase> dXLaunchedEffectList = childAt.getDxv4Properties().getDXLaunchedEffectList();
                            if (dXLaunchedEffectList != null) {
                                Iterator<DXExtensionSectionLoader.DXEffectBase> it = dXLaunchedEffectList.iterator();
                                while (it.hasNext()) {
                                    it.next().executeEvent(null, childAt.getDXRuntimeContext(), null);
                                }
                            }
                            childAt.setStatFlag(1048576);
                        }
                        break;
                }
                this.stage++;
            }
        } catch (Throwable th) {
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, DXMonitorConstant.DX_SIMPLE_PIPELINE_CRASH, DXError.DX_SIMPLE_PIPELINE_CRASH);
            dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
            DXRuntimeContext dXRuntimeContext = this.runtimeContext;
            if (dXRuntimeContext != null && dXRuntimeContext.getDxError() != null && this.runtimeContext.getDxError().dxErrorInfoList != null) {
                this.runtimeContext.getDxError().dxErrorInfoList.add(dXErrorInfo);
            }
            DXExceptionUtil.printStack(th);
        }
    }

    public void setRootView(View view) {
        if (this.isFixSimplePipelineViewRef) {
            this.rootViewRef = new WeakReference<>(view);
        } else {
            this.rootView = view;
        }
    }

    public View getRootView() {
        if (this.isFixSimplePipelineViewRef) {
            WeakReference<View> weakReference = this.rootViewRef;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return this.rootView;
    }

    public final DXWidgetNode doLoad() {
        RenderPipelineFlowListener renderPipelineFlowListener = this.flowListener;
        if (renderPipelineFlowListener != null) {
            renderPipelineFlowListener.renderWillLoad();
        }
        this.widgetNode = onLoad();
        RenderPipelineFlowListener renderPipelineFlowListener2 = this.flowListener;
        if (renderPipelineFlowListener2 != null) {
            renderPipelineFlowListener2.renderDidLoad();
        }
        return this.widgetNode;
    }

    public final DXWidgetNode doParse() {
        RenderPipelineFlowListener renderPipelineFlowListener = this.flowListener;
        if (renderPipelineFlowListener != null) {
            renderPipelineFlowListener.renderWillParse();
        }
        this.widgetNode = onParse();
        RenderPipelineFlowListener renderPipelineFlowListener2 = this.flowListener;
        if (renderPipelineFlowListener2 != null) {
            renderPipelineFlowListener2.renderDidParse();
        }
        return this.widgetNode;
    }

    public final DXWidgetNode doMeasure() {
        RenderPipelineFlowListener renderPipelineFlowListener = this.flowListener;
        if (renderPipelineFlowListener != null) {
            renderPipelineFlowListener.renderWillMeasure();
        }
        this.widgetNode = onMeasure();
        RenderPipelineFlowListener renderPipelineFlowListener2 = this.flowListener;
        if (renderPipelineFlowListener2 != null) {
            renderPipelineFlowListener2.renderDidMeasure();
        }
        return this.widgetNode;
    }

    public final DXWidgetNode doLayout() {
        RenderPipelineFlowListener renderPipelineFlowListener = this.flowListener;
        if (renderPipelineFlowListener != null) {
            renderPipelineFlowListener.renderWillLayout();
        }
        this.widgetNode = onLayout();
        RenderPipelineFlowListener renderPipelineFlowListener2 = this.flowListener;
        if (renderPipelineFlowListener2 != null) {
            renderPipelineFlowListener2.renderDidLayout();
        }
        return this.widgetNode;
    }

    public final IDXFlattenNode doFlatten() {
        RenderPipelineFlowListener renderPipelineFlowListener = this.flowListener;
        if (renderPipelineFlowListener != null) {
            renderPipelineFlowListener.renderWillFlatten();
        }
        this.flattenWidgetNode = onFlatten();
        RenderPipelineFlowListener renderPipelineFlowListener2 = this.flowListener;
        if (renderPipelineFlowListener2 != null) {
            renderPipelineFlowListener2.renderDidFlatten();
        }
        return this.flattenWidgetNode;
    }

    public final IDXFlattenNode doDiff() {
        RenderPipelineFlowListener renderPipelineFlowListener = this.flowListener;
        if (renderPipelineFlowListener != null) {
            renderPipelineFlowListener.renderWillDiff();
        }
        this.flattenWidgetNode = onDiff();
        RenderPipelineFlowListener renderPipelineFlowListener2 = this.flowListener;
        if (renderPipelineFlowListener2 != null) {
            renderPipelineFlowListener2.renderDidDiff();
        }
        return this.flattenWidgetNode;
    }

    public final View doRender(DXRenderOptions dXRenderOptions) {
        RenderPipelineFlowListener renderPipelineFlowListener = this.flowListener;
        if (renderPipelineFlowListener != null) {
            renderPipelineFlowListener.renderWillRender();
        }
        setRootView(onRender(dXRenderOptions));
        RenderPipelineFlowListener renderPipelineFlowListener2 = this.flowListener;
        if (renderPipelineFlowListener2 != null) {
            renderPipelineFlowListener2.renderDidRender();
        }
        return getRootView();
    }

    public DXWidgetNode onLoad() {
        return this.widgetNode;
    }

    public DXWidgetNode onParse() {
        return this.widgetNode;
    }

    public DXWidgetNode onMeasure() {
        return this.widgetNode;
    }

    public DXWidgetNode onLayout() {
        return this.widgetNode;
    }

    public IDXFlattenNode onFlatten() {
        return this.flattenWidgetNode;
    }

    public IDXFlattenNode onDiff() {
        return this.flattenWidgetNode;
    }

    public View onRender(DXRenderOptions dXRenderOptions) {
        return getRootView();
    }
}
