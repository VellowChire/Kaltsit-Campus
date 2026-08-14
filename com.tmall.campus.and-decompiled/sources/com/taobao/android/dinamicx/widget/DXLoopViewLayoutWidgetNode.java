package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.UiThread;
import com.alibaba.fastjson.JSONArray;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DXSimpleRenderPipeline;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.DXViewEvent;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.timer.DXTimerListener;
import com.taobao.android.dinamicx.view.DXNativeFrameLayout;
import com.taobao.android.dinamicx.widget.DXNativeLoopViewLayout;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.utils.Debuggable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXLoopViewLayoutWidgetNode extends DXFrameLayoutWidgetNode implements DXTimerListener {
    public static final long DXLOOPVIEWLAYOUT_AUTOLOOP = 1174195018790483035L;
    public static final long DXLOOPVIEWLAYOUT_LAYERORDER = 2392273351067921955L;
    public static final int DXLOOPVIEWLAYOUT_LAYERORDER_NORMAL = 0;
    public static final int DXLOOPVIEWLAYOUT_LAYERORDER_REVERSE = 1;
    public static final long DXLOOPVIEWLAYOUT_LOOPBEGINTIME = 3376036431954601531L;
    public static final long DXLOOPVIEWLAYOUT_LOOPINTERVAL = 7318592948653306891L;
    public static final long DXLOOPVIEWLAYOUT_LOOPVIEWLAYOUT = -2740032205478963263L;
    public static final long DXLOOPVIEWLAYOUT_ONPAGEAPPEAR = -8975334121118753601L;
    public static final long DXLOOPVIEWLAYOUT_ONPAGEDISAPPEAR = -5201408949358043646L;
    public static final long DXLOOPVIEWLAYOUT_STARTPLAY = -7438709554197156915L;
    private static final String TAG = "LoopViewLayout";
    private LoopItemAdapter adapter;
    private boolean autoLoopRunning;
    private boolean hasRegisterLifecycleListener;
    private ArrayList<DXWidgetNode> itemWidgetNodes;
    private LoopRollLifeManager loopRollLifeManager;
    private int pageIndex;
    private DXSimpleRenderPipeline pipeline;
    private Timer timer;
    private boolean autoLoop = true;
    private int layerOrder = 0;
    private long loopBeginTime = 0;
    private long loopInterval = 0;
    private final DXNativeLoopViewLayout.AbstractLoopViewLayoutLifecycleListener loopViewLayoutLifecycle = new DXNativeLoopViewLayout.AbstractLoopViewLayoutLifecycleListener() { // from class: com.taobao.android.dinamicx.widget.DXLoopViewLayoutWidgetNode.1
        @Override // com.taobao.android.dinamicx.widget.DXNativeLoopViewLayout.AbstractLoopViewLayoutLifecycleListener
        public void onWindowVisibilityChanged(int i) {
            DXLoopViewLayoutWidgetNode.this.onWindowVisibilityChanged(i);
        }

        @Override // com.taobao.android.dinamicx.widget.DXNativeLoopViewLayout.AbstractLoopViewLayoutLifecycleListener
        public void onScreenOff() {
            DXLoopViewLayoutWidgetNode.this.onScreenOff();
        }

        @Override // com.taobao.android.dinamicx.widget.DXNativeLoopViewLayout.AbstractLoopViewLayoutLifecycleListener
        public void onScreenOn() {
            DXLoopViewLayoutWidgetNode.this.onScreenOn();
        }
    };

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXLoopViewLayoutWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXLoopViewLayoutWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        if (dXWidgetNode instanceof DXLoopViewLayoutWidgetNode) {
            super.onClone(dXWidgetNode, z);
            DXLoopViewLayoutWidgetNode dXLoopViewLayoutWidgetNode = (DXLoopViewLayoutWidgetNode) dXWidgetNode;
            if (this.itemWidgetNodes != null) {
                if (Debuggable.isDebug()) {
                    Log.w(TAG, "DXLoopViewLayout#onClone#unexpected_change_item", new RuntimeException());
                }
                DXRemoteLog.remoteLoge("DXLoopViewLayout#onClone#unexpected_change_item#" + DXExceptionUtil.getStackTrace(new RuntimeException()));
            }
            this.autoLoop = dXLoopViewLayoutWidgetNode.autoLoop;
            this.layerOrder = dXLoopViewLayoutWidgetNode.layerOrder;
            this.loopBeginTime = dXLoopViewLayoutWidgetNode.loopBeginTime;
            this.loopInterval = dXLoopViewLayoutWidgetNode.loopInterval;
            this.itemWidgetNodes = dXLoopViewLayoutWidgetNode.itemWidgetNodes;
            this.pipeline = dXLoopViewLayoutWidgetNode.pipeline;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildData() {
        super.onBeforeBindChildData();
        unregisterLoopViewLayoutLifecycle();
        stopAutoLoop();
        if (this.itemWidgetNodes != null) {
            if (Debuggable.isDebug()) {
                Log.w(TAG, "DXLoopViewLayout#onClone#unexpected_change_item", new RuntimeException());
            }
            DXRemoteLog.remoteLoge("DXLoopViewLayout#onBeforeBindChildData#unexpected_change_item#" + DXExceptionUtil.getStackTrace(new RuntimeException()));
        }
        this.pageIndex = 0;
        this.adapter = null;
        this.loopRollLifeManager = null;
        this.autoLoopRunning = false;
        List<DXWidgetNode> children = getChildren();
        this.itemWidgetNodes = children == null ? new ArrayList<>() : new ArrayList<>(children);
        setDisableFlatten(true);
    }

    @Override // com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        return new DXNativeLoopViewLayout(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        super.onRenderView(context, view);
        Log.d(TAG, this + " onRenderView");
        if (view instanceof DXNativeLoopViewLayout) {
            DXNativeLoopViewLayout dXNativeLoopViewLayout = (DXNativeLoopViewLayout) view;
            if (this.loopRollLifeManager == null) {
                initLoopRollLifeManager();
            }
            DinamicXEngine engine = getDXRuntimeContext().getEngineContext().getEngine();
            ArrayList<DXWidgetNode> arrayList = this.itemWidgetNodes;
            if ((arrayList == null || arrayList.isEmpty()) && engine != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new DXError.DXErrorInfo("DXLoopViewLayout", "data_error", DXError.DX_ERROR_BIZ_CODE));
                DinamicXEngine.commitFail(engine.getBizType(), getDXRuntimeContext().getDxTemplateItem(), arrayList2);
            }
            if (this.adapter == null) {
                LoopItemAdapter loopItemAdapter = new LoopItemAdapter(this.pipeline, context, this);
                this.adapter = loopItemAdapter;
                loopItemAdapter.setDataSource(this.itemWidgetNodes);
            }
            if (this.timer == null) {
                this.timer = new Timer(engine);
            }
            dXNativeLoopViewLayout.bindData(getMeasuredWidth(), getMeasuredHeight(), this.adapter, this.pageIndex, this.layerOrder);
        }
    }

    private void initLoopRollLifeManager() {
        DXRootView rootView = getDXRuntimeContext().getRootView();
        if (rootView == null) {
            Log.w(TAG, "fail to initLoopRollLifeManager: can't get DXRootView");
            this.loopRollLifeManager = null;
        } else {
            LoopRollLifeManager loopRollLifeManager = LoopRollLifeManager.get(rootView);
            this.loopRollLifeManager = loopRollLifeManager;
            loopRollLifeManager.reset();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(Context context, View view, long j) {
        super.onBindEvent(context, view, j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        if (this.pipeline == null) {
            this.pipeline = new DXSimpleRenderPipeline(getDXRuntimeContext().getEngineContext(), 3, UUID.randomUUID().toString());
        }
        if (getChildrenCount() > 0 && !(getChildAt(0) instanceof DXLayout)) {
            super.onMeasure(i, i2);
            removeAllChild();
        } else {
            removeAllChild();
            super.onMeasure(i, i2);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void bindRuntimeContext(DXRuntimeContext dXRuntimeContext, boolean z) {
        ArrayList<DXWidgetNode> arrayList;
        super.bindRuntimeContext(dXRuntimeContext, z);
        if (dXRuntimeContext == null || (arrayList = this.itemWidgetNodes) == null) {
            return;
        }
        Iterator<DXWidgetNode> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().bindRuntimeContext(dXRuntimeContext, z);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXFrameLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == DXLOOPVIEWLAYOUT_AUTOLOOP) {
            this.autoLoop = i != 0;
        } else if (j == DXLOOPVIEWLAYOUT_LAYERORDER) {
            this.layerOrder = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetLongAttribute(long j, long j2) {
        if (j == DXLOOPVIEWLAYOUT_LOOPBEGINTIME) {
            this.loopBeginTime = j2;
            if (j2 < 0) {
                this.loopBeginTime = getDefaultValueForLongAttr(j);
                return;
            }
            return;
        }
        if (j == DXLOOPVIEWLAYOUT_LOOPINTERVAL) {
            this.loopInterval = j2;
            if (j2 < 0) {
                this.loopInterval = getDefaultValueForLongAttr(j);
                return;
            }
            return;
        }
        super.onSetLongAttribute(j, j2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetListAttribute(long j, JSONArray jSONArray) {
        if (4399723831998020670L == j && jSONArray != null && jSONArray.size() == 2) {
            jSONArray.add(jSONArray.get(0));
            jSONArray.add(jSONArray.get(1));
        }
        super.onSetListAttribute(j, jSONArray);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == DXLOOPVIEWLAYOUT_AUTOLOOP) {
            return 1;
        }
        if (j == DXLOOPVIEWLAYOUT_LAYERORDER) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public long getDefaultValueForLongAttr(long j) {
        if (j == DXLOOPVIEWLAYOUT_LOOPBEGINTIME || j == DXLOOPVIEWLAYOUT_LOOPINTERVAL) {
            return 0L;
        }
        return super.getDefaultValueForLongAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean onEvent(DXEvent dXEvent) {
        if (!dXEvent.isPrepareBind()) {
            long eventId = dXEvent.getEventId();
            Log.d(TAG, this + " onEvent " + eventId);
            if (eventId == DXHashConstant.DX_VIEW_EVENT_ON_APPEAR) {
                onAppear(dXEvent);
            } else if (eventId == DXHashConstant.DX_VIEW_EVENT_ON_DISAPPEAR) {
                onDisappear(dXEvent);
            } else if (eventId == DXLOOPVIEWLAYOUT_STARTPLAY) {
                startPlay();
            }
        }
        return super.onEvent(dXEvent);
    }

    private void startPlay() {
        if (this.autoLoop) {
            return;
        }
        onTimerCallback();
    }

    private DXWidgetNode getViewBindWidgetNode(View view) {
        Object tag = view.getTag(DXWidgetNode.TAG_WIDGET_NODE);
        if (tag instanceof DXWidgetNode) {
            return ((DXWidgetNode) tag).getDXRuntimeContext().getWidgetNode();
        }
        return null;
    }

    private void onAppear(DXEvent dXEvent) {
        sendBroadcastEventToCurrentChild(dXEvent);
        if (this.autoLoop) {
            registerLoopViewLayoutLifecycle();
            startAutoLoop();
        }
    }

    private void onDisappear(DXEvent dXEvent) {
        sendBroadcastEventToCurrentChild(dXEvent);
        if (this.autoLoop) {
            stopAutoLoop();
            unregisterLoopViewLayoutLifecycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScreenOn() {
        Log.d(TAG, this + " onScreenOn");
        if (this.autoLoop) {
            startAutoLoop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScreenOff() {
        Log.d(TAG, this + " onScreenOff");
        if (this.autoLoop) {
            stopAutoLoop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWindowVisibilityChanged(int i) {
        Log.d(TAG, this + " onWindowVisibilityChanged " + i);
        if (i == 0) {
            startAutoLoop();
        } else {
            stopAutoLoop();
        }
    }

    private void registerLoopViewLayoutLifecycle() {
        if (this.hasRegisterLifecycleListener) {
            return;
        }
        this.hasRegisterLifecycleListener = true;
        DXNativeLoopViewLayout nativeLayout = getNativeLayout();
        if (nativeLayout == null || getViewBindWidgetNode(nativeLayout) != this) {
            return;
        }
        Log.d(TAG, this + " registerLoopViewLayoutLifecycle " + nativeLayout);
        nativeLayout.setLifecycleListener(this.loopViewLayoutLifecycle);
    }

    private void unregisterLoopViewLayoutLifecycle() {
        if (this.hasRegisterLifecycleListener) {
            this.hasRegisterLifecycleListener = false;
            DXNativeLoopViewLayout nativeLayout = getNativeLayout();
            if (nativeLayout == null || getViewBindWidgetNode(nativeLayout) != this) {
                return;
            }
            Log.d(TAG, this + " unregisterLoopViewLayoutLifecycle " + nativeLayout);
            nativeLayout.setLifecycleListener(null);
        }
    }

    private void startAutoLoop() {
        LoopRollLifeManager loopRollLifeManager = this.loopRollLifeManager;
        if (loopRollLifeManager == null || this.timer == null || this.loopInterval <= 0 || this.autoLoopRunning) {
            return;
        }
        this.autoLoopRunning = true;
        loopRollLifeManager.startRollLife();
        this.timer.setRepeating(this.loopRollLifeManager.getNextLoopDelayTime(this.loopBeginTime, this.loopInterval), this.loopInterval, new Timer.IntervalTimeCalibration() { // from class: com.taobao.android.dinamicx.widget.DXLoopViewLayoutWidgetNode.2
            @Override // com.taobao.android.dinamicx.widget.DXLoopViewLayoutWidgetNode.Timer.IntervalTimeCalibration
            public long calibrate(long j) {
                return DXLoopViewLayoutWidgetNode.this.loopRollLifeManager == null ? j : DXLoopViewLayoutWidgetNode.this.loopRollLifeManager.getNextLoopDelayTime(DXLoopViewLayoutWidgetNode.this.loopBeginTime, j);
            }
        }, this);
    }

    private void stopAutoLoop() {
        if (this.autoLoopRunning) {
            LoopRollLifeManager loopRollLifeManager = this.loopRollLifeManager;
            if (loopRollLifeManager != null) {
                loopRollLifeManager.stopRollLife();
            }
            Timer timer = this.timer;
            if (timer != null) {
                timer.cancel();
            }
            this.autoLoopRunning = false;
        }
    }

    private void sendBroadcastEventToCurrentChild(DXEvent dXEvent) {
        LoopItemAdapter loopItemAdapter = this.adapter;
        DXWidgetNode item = loopItemAdapter != null ? loopItemAdapter.getItem(this.pageIndex) : null;
        if (item == null) {
            return;
        }
        Log.d(TAG, this + " broadcast event " + dXEvent.getEventId() + " to child " + item);
        item.sendBroadcastEvent(dXEvent);
    }

    @Override // com.taobao.android.dinamicx.timer.DXTimerListener
    public void onTimerCallback() {
        DXTemplateItem dxTemplateItem;
        DXNativeLoopViewLayout nativeLayout;
        try {
            LoopItemAdapter loopItemAdapter = this.adapter;
            if (loopItemAdapter == null || loopItemAdapter.getItemCount() < 3 || (nativeLayout = getNativeLayout()) == null) {
                return;
            }
            if (getViewBindWidgetNode(nativeLayout) != this) {
                if (this.autoLoop) {
                    unregisterLoopViewLayoutLifecycle();
                    stopAutoLoop();
                    return;
                }
                return;
            }
            nativeLayout.roll();
            int i = this.pageIndex;
            this.pageIndex = i + 1;
            DXWidgetNode item = this.adapter.getItem(i);
            DXWidgetNode item2 = this.adapter.getItem(this.pageIndex);
            item.sendBroadcastEvent(new DXViewEvent(-5201408949358043646L));
            item2.sendBroadcastEvent(new DXViewEvent(-8975334121118753601L));
            item.sendBroadcastEvent(new DXViewEvent(DXHashConstant.DX_VIEW_EVENT_ON_DISAPPEAR));
            item2.sendBroadcastEvent(new DXViewEvent(DXHashConstant.DX_VIEW_EVENT_ON_APPEAR));
            if (Debuggable.isDebug()) {
                Log.d(TAG, this + " broadcast event -5201408949358043646 to child " + item);
                Log.d(TAG, this + " broadcast event -8975334121118753601 to child " + item2);
                Log.d(TAG, this + " broadcast event " + DXHashConstant.DX_VIEW_EVENT_ON_DISAPPEAR + " to child " + item);
                Log.d(TAG, this + " broadcast event " + DXHashConstant.DX_VIEW_EVENT_ON_APPEAR + " to child " + item2);
            }
        } catch (Throwable th) {
            Log.e(TAG, "", th);
            DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
            String bizType = "unknown";
            if (dXRuntimeContext != null) {
                DinamicXEngine engine = getDXRuntimeContext().getEngineContext().getEngine();
                if (engine != null) {
                    bizType = engine.getBizType();
                }
                dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
            } else {
                dxTemplateItem = null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new DXError.DXErrorInfo("DXLoopViewLayout", "catch_error", DXError.DX_ERROR_BIZ_CODE));
            DinamicXEngine.commitFail(bizType, dxTemplateItem, arrayList);
        }
    }

    private DXNativeLoopViewLayout getNativeLayout() {
        View nativeView = getDXRuntimeContext().getNativeView();
        if (nativeView instanceof DXNativeLoopViewLayout) {
            return (DXNativeLoopViewLayout) nativeView;
        }
        return null;
    }

    public static class LoopItemAdapter extends DXNativeLoopViewLayout.AbstractAdapter<DXNativeLoopViewLayout.ViewHolder, DXWidgetNode> {
        private Context context;
        private ArrayList<DXWidgetNode> itemWidgetNodes;
        private DXLoopViewLayoutWidgetNode loopViewLayoutWidgetNode;
        private DXSimpleRenderPipeline simpleRenderPipeline;

        @Override // com.taobao.android.dinamicx.widget.DXNativeLoopViewLayout.AbstractAdapter
        public int getItemViewType(int i) {
            return 0;
        }

        public LoopItemAdapter(DXSimpleRenderPipeline dXSimpleRenderPipeline, Context context, DXLoopViewLayoutWidgetNode dXLoopViewLayoutWidgetNode) {
            this.simpleRenderPipeline = dXSimpleRenderPipeline;
            this.context = context;
            this.loopViewLayoutWidgetNode = dXLoopViewLayoutWidgetNode;
        }

        public void setDataSource(ArrayList<DXWidgetNode> arrayList) {
            this.itemWidgetNodes = arrayList;
        }

        @Override // com.taobao.android.dinamicx.widget.DXNativeLoopViewLayout.AbstractAdapter
        public DXNativeLoopViewLayout.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new DXNativeLoopViewLayout.ViewHolder(new DXNativeFrameLayout(this.context));
        }

        @Override // com.taobao.android.dinamicx.widget.DXNativeLoopViewLayout.AbstractAdapter
        public void onBindViewHolder(DXNativeLoopViewLayout.ViewHolder viewHolder, int i) {
            DXWidgetNode item = getItem(i);
            if (item == null) {
                return;
            }
            this.simpleRenderPipeline.renderWidgetNode(item, null, viewHolder.itemView, item.getDXRuntimeContext(), 2, 9, DXWidgetNode.DXMeasureSpec.makeMeasureSpec(this.loopViewLayoutWidgetNode.getMeasuredWidth(), 1073741824), DXWidgetNode.DXMeasureSpec.makeMeasureSpec(this.loopViewLayoutWidgetNode.getMeasuredHeight(), 1073741824), i);
            DXRuntimeContext dXRuntimeContext = item.getDXRuntimeContext();
            DinamicXEngine engine = dXRuntimeContext.getEngineContext().getEngine();
            if (engine == null || !dXRuntimeContext.hasError()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(dXRuntimeContext.getDxError().dxErrorInfoList);
            arrayList.add(new DXError.DXErrorInfo("DXLoopViewLayout", "child_render_error", DXError.DX_ERROR_BIZ_CODE));
            DinamicXEngine.commitFail(engine.getBizType(), dXRuntimeContext.getDxTemplateItem(), arrayList);
        }

        public DXWidgetNode getItem(int i) {
            ArrayList<DXWidgetNode> arrayList = this.itemWidgetNodes;
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            ArrayList<DXWidgetNode> arrayList2 = this.itemWidgetNodes;
            return arrayList2.get(i % arrayList2.size());
        }

        @Override // com.taobao.android.dinamicx.widget.DXNativeLoopViewLayout.AbstractAdapter
        public int getItemCount() {
            ArrayList<DXWidgetNode> arrayList = this.itemWidgetNodes;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }
    }

    public static class LoopRollLifeManager {
        private static final long INVALID_TIME = -1;
        private static WeakHashMap<View, LoopRollLifeManager> sDXRootView2LoopRollLifeManager = new WeakHashMap<>();
        private boolean isSleep;
        private long sleepLength;
        private long sleepTime;
        private long startTime;

        private LoopRollLifeManager() {
        }

        @UiThread
        public static LoopRollLifeManager get(DXRootView dXRootView) {
            LoopRollLifeManager loopRollLifeManager = sDXRootView2LoopRollLifeManager.get(dXRootView);
            if (loopRollLifeManager != null) {
                return loopRollLifeManager;
            }
            LoopRollLifeManager loopRollLifeManager2 = new LoopRollLifeManager();
            sDXRootView2LoopRollLifeManager.put(dXRootView, loopRollLifeManager2);
            return loopRollLifeManager2;
        }

        public void reset() {
            this.startTime = -1L;
            this.sleepTime = -1L;
            this.sleepLength = 0L;
        }

        public void startRollLife() {
            if (this.startTime == -1) {
                this.startTime = SystemClock.elapsedRealtime();
            }
            if (this.isSleep) {
                this.isSleep = false;
                if (this.sleepTime != -1) {
                    this.sleepLength += SystemClock.elapsedRealtime() - this.sleepTime;
                    this.sleepTime = -1L;
                }
            }
        }

        public void stopRollLife() {
            if (this.isSleep) {
                return;
            }
            this.isSleep = true;
            this.sleepTime = SystemClock.elapsedRealtime();
        }

        public long getNextLoopDelayTime(long j, long j2) {
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.startTime) - this.sleepLength;
            if (jElapsedRealtime <= j) {
                return j - jElapsedRealtime;
            }
            long j3 = jElapsedRealtime - j;
            return ((((j3 + j2) - 1) / j2) * j2) - j3;
        }
    }

    public static class Timer implements DXTimerListener {
        private DinamicXEngine dinamicXEngine;
        private DXTimerListener dxTimerListener;
        private Handler handler = new Handler(Looper.getMainLooper());
        private long interval;
        private IntervalTimeCalibration intervalTimeCalibration;
        private boolean isRepeating;
        private boolean isTimerCallbackRunning;

        public interface IntervalTimeCalibration {
            long calibrate(long j);
        }

        public Timer(DinamicXEngine dinamicXEngine) {
            this.dinamicXEngine = dinamicXEngine;
        }

        public void setRepeating(long j, long j2, IntervalTimeCalibration intervalTimeCalibration, DXTimerListener dXTimerListener) {
            if (this.isRepeating) {
                return;
            }
            this.isRepeating = true;
            this.interval = j2;
            this.intervalTimeCalibration = intervalTimeCalibration;
            this.dxTimerListener = dXTimerListener;
            if (j <= 0) {
                dXTimerListener.onTimerCallback();
                this.dinamicXEngine.registerTimerListener(this, j2);
            } else {
                this.dinamicXEngine.registerTimerListener(this, j);
            }
        }

        @Override // com.taobao.android.dinamicx.timer.DXTimerListener
        public void onTimerCallback() {
            if (this.isTimerCallbackRunning) {
                return;
            }
            this.isTimerCallbackRunning = true;
            this.handler.post(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXLoopViewLayoutWidgetNode.Timer.1
                @Override // java.lang.Runnable
                public void run() {
                    Timer.this.isTimerCallbackRunning = false;
                    if (Timer.this.isRepeating) {
                        Timer.this.dinamicXEngine.unregisterTimerListener(Timer.this);
                        long jCalibrate = Timer.this.intervalTimeCalibration.calibrate(Timer.this.interval);
                        if (jCalibrate == 0) {
                            jCalibrate = Timer.this.interval;
                        }
                        Timer.this.dinamicXEngine.registerTimerListener(Timer.this, jCalibrate);
                        Timer.this.dxTimerListener.onTimerCallback();
                    }
                }
            });
        }

        public void cancel() {
            if (this.isRepeating) {
                this.isRepeating = false;
                this.dinamicXEngine.unregisterTimerListener(this);
                this.intervalTimeCalibration = null;
                this.dxTimerListener = null;
            }
        }
    }
}
