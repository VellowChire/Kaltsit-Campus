package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DXSimpleRenderPipeline;
import com.taobao.android.dinamicx.DXWidgetNodeParser;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.DXScrollLayoutBaseExposeEvent;
import com.taobao.android.dinamicx.expression.event.DXViewEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.videoc.DXVideoControlConfig;
import com.taobao.android.dinamicx.videoc.DXVideoControlManager;
import com.taobao.android.dinamicx.videoc.core.IDXVideoController;
import com.taobao.android.dinamicx.videoc.core.listener.IDXVideoContainerListener;
import com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener;
import com.taobao.android.dinamicx.videoc.expose.core.IExposureWidgetNode;
import com.taobao.android.dinamicx.videoc.expose.core.IVideoControlWidgetNode;
import com.taobao.android.dinamicx.view.CLipRadiusHandler;
import com.taobao.android.dinamicx.view.DXNativeRecyclerView;
import com.taobao.android.dinamicx.view.OnTapListener;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.recycler.event.DXRecyclerLayoutOnExposeEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class DXScrollLayoutBase extends DXLinearLayoutWidgetNode implements IExposureWidgetNode, IVideoControlWidgetNode, IDXVideoListener, IDXVideoContainerListener {
    public static final long DXSCROLLLAYOUTBASE_BLANKCLICKABLE_ANDROID = 4112388971831108280L;
    public static final long DXSCROLLLAYOUTBASE_ENABLENESTEDPLAYCONTROL = -8291646690741297832L;
    public static final long DXSCROLLLAYOUTBASE_EXPOSURECONFIG = 6442732320864020959L;
    public static final long DXSCROLLLAYOUTBASE_VIDEOCONTROLCONFIG = -7801350391660369312L;
    public static final long DX_SCROLL_LAYOUT_BASE = -116275953006946184L;
    public static final long DX_SCROLL_LAYOUT_BASE_INDICATOR_ID = 7196296497982840181L;
    public static final long DX_SCROLL_LAYOUT_BASE_ON_PAGE_APPEAR = -8975334121118753601L;
    public static final long DX_SCROLL_LAYOUT_BASE_ON_PAGE_DISAPPEAR = -5201408949358043646L;
    public static final long DX_SCROLL_LAYOUT_BASE_ON_SCROLL = 5288751146867425108L;
    public static final long DX_SCROLL_LAYOUT_BASE_ON_SCROLL_BEGIN = 9144262755562405950L;
    public static final long DX_SCROLL_LAYOUT_BASE_ON_SCROLL_END = 2691126191158604142L;
    public static final long DX_SCROLL_LAYOUT_BASE_SCROLL_ENABLED = -8352681166307095225L;
    public static final long DX_SCROLL_LAYOUT_BASE_SHOW_INDICATOR = -3765027987112450965L;
    private List<DXWidgetNode> appearWidgets;
    protected int contentHorizontalLength;
    protected int contentVerticalLength;
    private JSONObject exposeConfig;
    protected String indicatorId;
    protected DXWidgetNode indicatorWidgetNode;
    protected ArrayList<DXWidgetNode> itemWidgetNodes;
    protected DXSimpleRenderPipeline pipeline;
    private Object videoControlConfig;
    private DXVideoControlManager videoControlManager;
    protected Map<Integer, DXViewModel> viewModels;
    private boolean enableNestedPlayControl = false;
    private boolean blankClickable = false;
    protected boolean showIndicator = true;
    protected boolean scrollEnabled = true;

    @Override // com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener
    public void onCanPlay(@NonNull IDXVideoController<?, IDXVideoListener> iDXVideoController, @NonNull String str) {
    }

    @Override // com.taobao.android.dinamicx.videoc.core.listener.IDXVideoContainerListener
    public void onDidFinishPlayingLastItem(int i, boolean z, @NonNull String str, Map<String, Object> map) {
    }

    @Override // com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener
    public void onShouldStop(@NonNull IDXVideoController<?, IDXVideoListener> iDXVideoController, @NonNull String str) {
    }

    public DXScrollLayoutBase() {
        this.markContainer = true;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXScrollLayoutBase) {
            DXScrollLayoutBase dXScrollLayoutBase = (DXScrollLayoutBase) dXWidgetNode;
            this.indicatorId = dXScrollLayoutBase.indicatorId;
            this.scrollEnabled = dXScrollLayoutBase.scrollEnabled;
            this.showIndicator = dXScrollLayoutBase.showIndicator;
            this.itemWidgetNodes = dXScrollLayoutBase.itemWidgetNodes;
            this.indicatorWidgetNode = dXScrollLayoutBase.indicatorWidgetNode;
            this.pipeline = dXScrollLayoutBase.pipeline;
            this.contentHorizontalLength = dXScrollLayoutBase.contentHorizontalLength;
            this.contentVerticalLength = dXScrollLayoutBase.contentVerticalLength;
            this.appearWidgets = dXScrollLayoutBase.appearWidgets;
            this.exposeConfig = dXScrollLayoutBase.exposeConfig;
            this.videoControlConfig = dXScrollLayoutBase.videoControlConfig;
            this.videoControlManager = dXScrollLayoutBase.videoControlManager;
            this.enableNestedPlayControl = dXScrollLayoutBase.enableNestedPlayControl;
            this.viewModels = dXScrollLayoutBase.viewModels;
            this.blankClickable = dXScrollLayoutBase.blankClickable;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        if (this.pipeline == null) {
            this.pipeline = new DXSimpleRenderPipeline(getDXRuntimeContext().getEngineContext(), 3, UUID.randomUUID().toString(), isPipelineDefaultCreateRootView());
        }
        ArrayList arrayList = new ArrayList();
        if (this.listData == null) {
            arrayList.addAll(this.children);
        }
        removeAllChild();
        super.onMeasure(i, i2);
        if (this.listData == null) {
            this.children.addAll(arrayList);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildDataWithButter() {
        super.onBeforeBindChildDataWithButter();
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildData() {
        super.onBeforeBindChildData();
        DXWidgetNode dXWidgetNodeQueryIndicatorNodeByUserId = queryIndicatorNodeByUserId(this.indicatorId);
        if (dXWidgetNodeQueryIndicatorNodeByUserId != null) {
            DXWidgetNodeParser.isWidgetNodeGone(dXWidgetNodeQueryIndicatorNodeByUserId);
            if (this.showIndicator) {
                dXWidgetNodeQueryIndicatorNodeByUserId.setVisibility(0);
                this.indicatorWidgetNode = dXWidgetNodeQueryIndicatorNodeByUserId;
            } else {
                dXWidgetNodeQueryIndicatorNodeByUserId.setVisibility(2);
            }
        }
        if (getChildren() != null) {
            ArrayList<DXWidgetNode> arrayList = new ArrayList<>();
            this.itemWidgetNodes = arrayList;
            arrayList.addAll(getChildren());
        } else {
            this.itemWidgetNodes = new ArrayList<>();
        }
        this.viewModels = new HashMap();
        setDisableFlatten(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c A[PHI: r7
  0x004c: PHI (r7v16 boolean) = (r7v8 boolean), (r7v20 boolean) binds: [B:26:0x006f, B:15:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onRenderView(Context context, View view) {
        DXWidgetNode widgetNode;
        boolean z;
        super.onRenderView(context, view);
        if (view instanceof DXNativeRecyclerView) {
            final boolean z2 = false;
            if (isV4Node()) {
                z = (getDxv4Properties().getEventPropertyMap() == null || getDxv4Properties().getEventPropertyMap().get(DXScrollLayoutBaseExposeEvent.DXSCROLLLAYOUTBASE_ONEXPOSURE) == null) ? false : true;
                if (getDxv4Properties().getEventPropertyMap() != null && getDxv4Properties().getEventPropertyMap().get(7221816040243224000L) != null) {
                    z2 = true;
                }
                if (isBlankClickable()) {
                    ((DXNativeRecyclerView) view).setOnTapListener(new OnTapListener() { // from class: com.taobao.android.dinamicx.widget.DXScrollLayoutBase.1
                        @Override // com.taobao.android.dinamicx.view.OnTapListener
                        public void onTap() {
                            DXScrollLayoutBase.this.onTapEvent();
                        }
                    });
                }
                if (z) {
                    ((DXNativeRecyclerView) view).initExposeHelper(this.exposeConfig, new DXNativeRecyclerView.ExposeCallback() { // from class: com.taobao.android.dinamicx.widget.DXScrollLayoutBase.2
                        @Override // com.taobao.android.dinamicx.view.DXNativeRecyclerView.ExposeCallback
                        public void onExpose(int i) {
                            ArrayList<DXWidgetNode> arrayList;
                            if (DXConfigCenter.isDinamicFixSliderExpose()) {
                                ArrayList<DXWidgetNode> arrayList2 = DXScrollLayoutBase.this.itemWidgetNodes;
                                if (arrayList2 == null || arrayList2.size() == 0) {
                                    return;
                                } else {
                                    i %= DXScrollLayoutBase.this.itemWidgetNodes.size();
                                }
                            }
                            DXViewModel viewModel = DXScrollLayoutBase.this.getViewModel(i);
                            if ((viewModel == null || !viewModel.isExposed()) && (arrayList = DXScrollLayoutBase.this.itemWidgetNodes) != null && i < arrayList.size()) {
                                DXWidgetNode dXWidgetNode = DXScrollLayoutBase.this.itemWidgetNodes.get(i);
                                if (dXWidgetNode != null) {
                                    DXScrollLayoutBase.this.postEvent(new DXScrollLayoutBaseExposeEvent(i, dXWidgetNode.getDXRuntimeContext().getSubData()));
                                    dXWidgetNode.postEvent(new DXViewEvent(DXHashConstant.DX_VIEW_ON_EXPOSE));
                                }
                                DXScrollLayoutBase.this.saveExposed(i);
                            }
                        }

                        @Override // com.taobao.android.dinamicx.view.DXNativeRecyclerView.ExposeCallback
                        public void onRepeatExpose(int i) {
                            ArrayList<DXWidgetNode> arrayList;
                            DXViewModel viewModel = DXScrollLayoutBase.this.getViewModel(i);
                            if ((viewModel == null || !viewModel.isRepeatExpose() || z2) && (arrayList = DXScrollLayoutBase.this.itemWidgetNodes) != null && i < arrayList.size()) {
                                DXWidgetNode dXWidgetNode = DXScrollLayoutBase.this.itemWidgetNodes.get(i);
                                if (dXWidgetNode != null) {
                                    DXScrollLayoutBase.this.postEvent(new DXRecyclerLayoutOnExposeEvent(7221816040243224000L, i, dXWidgetNode.getDXRuntimeContext().getSubData()));
                                    DXViewEvent dXViewEvent = new DXViewEvent(DXHashConstant.DX_VIEW_ON_EXPOSE);
                                    HashMap map = new HashMap();
                                    map.put("isRepeat", DXExprVar.ofBool(true));
                                    dXViewEvent.setArgs(map);
                                    dXWidgetNode.postEvent(dXViewEvent);
                                }
                                DXScrollLayoutBase.this.saveCanRepeatExpose(i, true);
                            }
                        }

                        @Override // com.taobao.android.dinamicx.view.DXNativeRecyclerView.ExposeCallback
                        public void onRepeatRemoved(int i) {
                            DXScrollLayoutBase.this.saveCanRepeatExpose(i, false);
                        }
                    });
                }
                view.post(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXScrollLayoutBase.3
                    @Override // java.lang.Runnable
                    public void run() {
                        DXScrollLayoutBase.this.triggerExposure();
                    }
                });
                initVideoPlayControl((RecyclerView) view);
            } else {
                z = (getEventHandlersExprNode() == null || getEventHandlersExprNode().get(DXScrollLayoutBaseExposeEvent.DXSCROLLLAYOUTBASE_ONEXPOSURE) == null) ? false : true;
                if (getEventHandlersExprNode() != null && getEventHandlersExprNode().get(7221816040243224000L) != null) {
                }
                if (isBlankClickable()) {
                }
                if (z) {
                }
                view.post(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXScrollLayoutBase.3
                    @Override // java.lang.Runnable
                    public void run() {
                        DXScrollLayoutBase.this.triggerExposure();
                    }
                });
                initVideoPlayControl((RecyclerView) view);
            }
        }
        if (getChildrenCount() <= 0 || (widgetNode = getDXRuntimeContext().getWidgetNode()) == null) {
            return;
        }
        widgetNode.removeAllChild();
        removeAllChild();
    }

    private void initVideoPlayControl(RecyclerView recyclerView) {
        if (recyclerView != null) {
            try {
                if (this.videoControlManager != null) {
                    return;
                }
                DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
                DXVideoControlManager dxVideoControlManager = dXRuntimeContext.getEngineContext().getEngine().getDxVideoControlManager();
                this.videoControlManager = dxVideoControlManager;
                if (dxVideoControlManager != null && (this.videoControlConfig instanceof DXVideoControlConfig) && dxVideoControlManager.isEnableVideoControl()) {
                    String str = (TextUtils.isEmpty(dXRuntimeContext.getBizType()) ? "" : dXRuntimeContext.getBizType()) + "_" + (TextUtils.isEmpty(this.userId) ? "DXScrollLayoutBase" : this.userId);
                    this.videoControlManager.destroy(recyclerView);
                    this.videoControlManager.makeVideoControl(recyclerView, (DXVideoControlConfig) this.videoControlConfig, str);
                    this.videoControlManager.startAtOnce(recyclerView);
                    this.videoControlManager.forceTriggerPlayControl(recyclerView);
                }
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
            }
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposureWidgetNode
    public void triggerExposure() {
        View nativeView = getDXRuntimeContext().getNativeView();
        if (nativeView instanceof DXNativeRecyclerView) {
            ((DXNativeRecyclerView) nativeView).triggerExpose();
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposureWidgetNode
    public void clearExposureCache() {
        View nativeView = getDXRuntimeContext().getNativeView();
        if (nativeView instanceof DXNativeRecyclerView) {
            ((DXNativeRecyclerView) nativeView).clearExposeCache();
        }
    }

    public void triggerVideoPlayControl() {
        DXVideoControlManager dXVideoControlManager;
        View nativeView = getDXRuntimeContext().getNativeView();
        if ((nativeView instanceof DXNativeRecyclerView) && (dXVideoControlManager = this.videoControlManager) != null) {
            dXVideoControlManager.triggerPlayControl((RecyclerView) nativeView);
        }
    }

    public void stopVideoPlayControl() {
        DXVideoControlManager dXVideoControlManager;
        View nativeView = getDXRuntimeContext().getNativeView();
        if ((nativeView instanceof DXNativeRecyclerView) && (dXVideoControlManager = this.videoControlManager) != null) {
            dXVideoControlManager.clearVideoQueue((RecyclerView) nativeView);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void setBackground(View view) {
        CLipRadiusHandler cLipRadiusHandler;
        if (hasCornerRadius()) {
            DXNativeRecyclerView dXNativeRecyclerView = (DXNativeRecyclerView) view;
            CLipRadiusHandler cLipRadiusHandler2 = new CLipRadiusHandler();
            if (getCornerRadius() > 0) {
                cLipRadiusHandler2.setRadius(view, getCornerRadius());
            } else {
                cLipRadiusHandler2.setRadius(view, getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom());
            }
            dXNativeRecyclerView.setClipRadiusHandler(cLipRadiusHandler2);
        } else if ((view instanceof DXNativeRecyclerView) && (cLipRadiusHandler = ((DXNativeRecyclerView) view).getCLipRadiusHandler()) != null) {
            cLipRadiusHandler.setRadius(view, 0.0f);
        }
        super.setBackground(view);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode
    public void measureHorizontal(int i, int i2) {
        int iMax;
        boolean z;
        ArrayList<DXWidgetNode> arrayList;
        boolean z2;
        int i3 = 0;
        this.mTotalLength = 0;
        int mode = DXWidgetNode.DXMeasureSpec.getMode(i2);
        ArrayList<DXWidgetNode> arrayList2 = this.itemWidgetNodes;
        boolean z3 = true;
        if (arrayList2 != null) {
            iMax = 0;
            int iMax2 = 0;
            z = false;
            boolean z4 = true;
            for (DXWidgetNode dXWidgetNode : arrayList2) {
                if (dXWidgetNode != null && dXWidgetNode.getVisibility() != 2) {
                    measureChildWithMargins(dXWidgetNode, measureSpecForChild(dXWidgetNode.layoutWidth, i), 0, i2, 0);
                    if (mode == 1073741824 || dXWidgetNode.getLayoutHeight() != -1) {
                        z2 = false;
                    } else {
                        z2 = true;
                        z = true;
                    }
                    int marginTop = dXWidgetNode.getMarginTop() + dXWidgetNode.getMarginBottom();
                    int measuredHeight = dXWidgetNode.getMeasuredHeight() + marginTop;
                    iMax = Math.max(iMax, measuredHeight);
                    z4 = z4 && dXWidgetNode.layoutHeight == -1;
                    if (!z2) {
                        marginTop = measuredHeight;
                    }
                    iMax2 = Math.max(iMax2, marginTop);
                    this.contentHorizontalLength += dXWidgetNode.getMeasuredWidth() + dXWidgetNode.getMarginLeft() + dXWidgetNode.getMarginRight();
                }
            }
            i3 = iMax2;
            z3 = z4;
        } else {
            iMax = 0;
            z = false;
        }
        int iResolveSize = DXWidgetNode.resolveSize(Math.max(getLayoutWidth(), getMinWidth()), i);
        if (z3 || mode == 1073741824) {
            i3 = iMax;
        }
        setMeasuredDimension(iResolveSize, DXWidgetNode.resolveSize(Math.max(i3 + getPaddingTop() + getPaddingBottom(), getMinHeight()), i2));
        if (!z || (arrayList = this.itemWidgetNodes) == null) {
            return;
        }
        forceUniformHeight(arrayList, i);
    }

    private void forceUniformHeight(List<DXWidgetNode> list, int i) {
        int iMakeMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (DXWidgetNode dXWidgetNode : list) {
            if (dXWidgetNode != null && dXWidgetNode.getVisibility() != 2 && dXWidgetNode.layoutHeight == -1) {
                int i2 = dXWidgetNode.layoutWidth;
                dXWidgetNode.layoutWidth = dXWidgetNode.getMeasuredWidth();
                measureChildWithMargins(dXWidgetNode, i, 0, iMakeMeasureSpec, 0);
                dXWidgetNode.layoutWidth = i2;
            }
        }
    }

    public int measureSpecForChild(int i, int i2) {
        return i == -2 ? DXWidgetNode.DXMeasureSpec.makeMeasureSpec(8388607, 0) : i2;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode
    public void measureVertical(int i, int i2) {
        int iMax;
        boolean z;
        ArrayList<DXWidgetNode> arrayList;
        boolean z2;
        int i3 = 0;
        this.mTotalLength = 0;
        int mode = DXWidgetNode.DXMeasureSpec.getMode(i);
        ArrayList<DXWidgetNode> arrayList2 = this.itemWidgetNodes;
        boolean z3 = true;
        if (arrayList2 != null) {
            iMax = 0;
            int iMax2 = 0;
            z = false;
            boolean z4 = true;
            for (DXWidgetNode dXWidgetNode : arrayList2) {
                if (dXWidgetNode != null && dXWidgetNode.getVisibility() != 2) {
                    measureChildWithMargins(dXWidgetNode, i, 0, measureSpecForChild(dXWidgetNode.layoutHeight, i2), 0);
                    if (mode == 1073741824 || dXWidgetNode.getLayoutWidth() != -1) {
                        z2 = false;
                    } else {
                        z2 = true;
                        z = true;
                    }
                    int marginLeft = dXWidgetNode.getMarginLeft() + dXWidgetNode.getMarginRight();
                    int measuredWidth = dXWidgetNode.getMeasuredWidth() + marginLeft;
                    iMax = Math.max(iMax, measuredWidth);
                    z4 = z4 && dXWidgetNode.layoutWidth == -1;
                    if (!z2) {
                        marginLeft = measuredWidth;
                    }
                    iMax2 = Math.max(iMax2, marginLeft);
                    this.contentVerticalLength += dXWidgetNode.getMeasuredHeight() + dXWidgetNode.getMarginTop() + dXWidgetNode.getMarginBottom();
                }
            }
            i3 = iMax2;
            z3 = z4;
        } else {
            iMax = 0;
            z = false;
        }
        int iResolveSize = DXWidgetNode.resolveSize(Math.max(getLayoutHeight(), getMinHeight()), i2);
        if (z3 || mode == 1073741824) {
            i3 = iMax;
        }
        setMeasuredDimension(DXWidgetNode.resolveSize(Math.max(i3 + getPaddingLeft() + getPaddingRight(), getMinWidth()), i), iResolveSize);
        if (!z || (arrayList = this.itemWidgetNodes) == null) {
            return;
        }
        forceUniformWidth(arrayList, i2);
    }

    public boolean isPipelineDefaultCreateRootView() {
        return this.videoControlConfig instanceof DXVideoControlConfig;
    }

    private void forceUniformWidth(List<DXWidgetNode> list, int i) {
        int iMakeMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (DXWidgetNode dXWidgetNode : list) {
            if (dXWidgetNode != null && dXWidgetNode.getVisibility() != 2 && dXWidgetNode.layoutWidth == -1) {
                int i2 = dXWidgetNode.layoutHeight;
                dXWidgetNode.layoutHeight = dXWidgetNode.getMeasuredHeight();
                measureChildWithMargins(dXWidgetNode, iMakeMeasureSpec, 0, i, 0);
                dXWidgetNode.layoutHeight = i2;
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void setMapAttribute(long j, JSONObject jSONObject) {
        if (j == 6442732320864020959L) {
            this.exposeConfig = jSONObject;
        } else {
            super.setMapAttribute(j, jSONObject);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetObjAttribute(long j, Object obj) {
        if (j == -7801350391660369312L) {
            this.videoControlConfig = obj;
        } else {
            super.onSetObjAttribute(j, obj);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == -3765027987112450965L) {
            this.showIndicator = i != 0;
            return;
        }
        if (j == -8352681166307095225L) {
            this.scrollEnabled = i != 0;
            return;
        }
        if (j == DXSCROLLLAYOUTBASE_ENABLENESTEDPLAYCONTROL) {
            this.enableNestedPlayControl = i != 0;
        } else if (j == DXSCROLLLAYOUTBASE_BLANKCLICKABLE_ANDROID) {
            this.blankClickable = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == -8352681166307095225L || j == -3765027987112450965L) {
            return 1;
        }
        if (j == DXSCROLLLAYOUTBASE_ENABLENESTEDPLAYCONTROL || j == DXSCROLLLAYOUTBASE_BLANKCLICKABLE_ANDROID) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (j == 7196296497982840181L) {
            this.indicatorId = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public DXWidgetNode queryWTByAutoId(int i) {
        DXWidgetNode dXWidgetNodeQueryWTByAutoId = super.queryWTByAutoId(i);
        if (dXWidgetNodeQueryWTByAutoId == null) {
            ArrayList<DXWidgetNode> arrayList = this.itemWidgetNodes;
            if (arrayList == null) {
                return null;
            }
            Iterator<DXWidgetNode> it = arrayList.iterator();
            while (it.hasNext() && (dXWidgetNodeQueryWTByAutoId = it.next().queryWTByAutoId(i)) == null) {
            }
        }
        return dXWidgetNodeQueryWTByAutoId;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public DXWidgetNode queryWTByUserId(String str) {
        DXWidgetNode dXWidgetNodeQueryWTByUserId = super.queryWTByUserId(str);
        if (dXWidgetNodeQueryWTByUserId == null) {
            ArrayList<DXWidgetNode> arrayList = this.itemWidgetNodes;
            if (arrayList == null) {
                return null;
            }
            Iterator<DXWidgetNode> it = arrayList.iterator();
            while (it.hasNext() && (dXWidgetNodeQueryWTByUserId = it.next().queryWTByUserId(str)) == null) {
            }
        }
        return dXWidgetNodeQueryWTByUserId;
    }

    public DXWidgetNode queryIndicatorNodeByUserId(String str) {
        DXWidgetNode parentWidget;
        if (str == null || (parentWidget = getParentWidget()) == null) {
            return null;
        }
        int i = 0;
        DXWidgetNode dXWidgetNode = null;
        int i2 = -1;
        int i3 = -1;
        for (DXWidgetNode dXWidgetNode2 : parentWidget.getChildren()) {
            if (dXWidgetNode2 == this) {
                i2 = i;
            } else if (str.equals(dXWidgetNode2.getUserId())) {
                i3 = i;
                dXWidgetNode = dXWidgetNode2;
            }
            if (i2 != -1 && i3 != -1) {
                return dXWidgetNode;
            }
            i++;
        }
        return null;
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

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void sendBroadcastEvent(DXEvent dXEvent) {
        if (dXEvent == null) {
            return;
        }
        if (DXHashConstant.DX_VIEW_EVENT_ON_APPEAR == dXEvent.getEventId()) {
            postEvent(dXEvent);
            List<DXWidgetNode> list = this.appearWidgets;
            if (list == null || list.size() == 0) {
                return;
            }
            for (DXWidgetNode dXWidgetNode : this.appearWidgets) {
                DXViewEvent dXViewEvent = new DXViewEvent(-8975334121118753601L);
                dXViewEvent.setItemIndex(dXWidgetNode.getDXRuntimeContext().getSubdataIndex());
                dXWidgetNode.sendBroadcastEvent(dXViewEvent);
            }
            return;
        }
        if (DXHashConstant.DX_VIEW_EVENT_ON_DISAPPEAR == dXEvent.getEventId()) {
            postEvent(dXEvent);
            List<DXWidgetNode> list2 = this.appearWidgets;
            if (list2 == null || list2.size() == 0) {
                return;
            }
            for (DXWidgetNode dXWidgetNode2 : this.appearWidgets) {
                DXViewEvent dXViewEvent2 = new DXViewEvent(-5201408949358043646L);
                dXViewEvent2.setItemIndex(dXWidgetNode2.getDXRuntimeContext().getSubdataIndex());
                dXWidgetNode2.sendBroadcastEvent(dXViewEvent2);
            }
            return;
        }
        postEvent(dXEvent);
        List<DXWidgetNode> list3 = this.appearWidgets;
        if (list3 == null || list3.size() <= 0) {
            return;
        }
        Iterator<DXWidgetNode> it = this.appearWidgets.iterator();
        while (it.hasNext()) {
            it.next().sendBroadcastEvent(dXEvent);
        }
    }

    public void addAppearWidget(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return;
        }
        if (this.appearWidgets == null) {
            this.appearWidgets = new ArrayList();
        }
        this.appearWidgets.add(dXWidgetNode);
    }

    public boolean removeAppearWidget(DXWidgetNode dXWidgetNode) {
        List<DXWidgetNode> list;
        if (dXWidgetNode == null || (list = this.appearWidgets) == null) {
            return false;
        }
        return list.remove(dXWidgetNode);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void updateRefreshType(final int i) {
        if (DXConfigCenter.fixGridLayoutPartRefresh() && getDXRuntimeContext().isRefreshPart() && i == 0) {
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXScrollLayoutBase.4
                @Override // java.lang.Runnable
                public void run() {
                    DXRuntimeContext dXRuntimeContext = DXScrollLayoutBase.this.dXRuntimeContext;
                    if (dXRuntimeContext != null) {
                        dXRuntimeContext.setRefreshType(i);
                    }
                    ArrayList<DXWidgetNode> arrayList = DXScrollLayoutBase.this.itemWidgetNodes;
                    if (arrayList == null) {
                        return;
                    }
                    Iterator<DXWidgetNode> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().updateRefreshType(i);
                    }
                }
            });
            return;
        }
        DXRuntimeContext dXRuntimeContext = this.dXRuntimeContext;
        if (dXRuntimeContext != null) {
            dXRuntimeContext.setRefreshType(i);
        }
        ArrayList<DXWidgetNode> arrayList = this.itemWidgetNodes;
        if (arrayList == null) {
            return;
        }
        Iterator<DXWidgetNode> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().updateRefreshType(i);
        }
    }

    public boolean isEnableNestedPlayControl() {
        return this.enableNestedPlayControl;
    }

    public boolean isBlankClickable() {
        return this.blankClickable;
    }

    @Nullable
    public DXViewModel getViewModel(int i) {
        ArrayList<DXWidgetNode> arrayList;
        if (!DXConfigCenter.isContainerExposeStateStore() || (arrayList = this.itemWidgetNodes) == null || this.viewModels == null || i < 0 || i > arrayList.size() - 1) {
            return null;
        }
        if (this.viewModels.get(Integer.valueOf(i)) == null) {
            this.viewModels.put(Integer.valueOf(i), new DXViewModel());
        }
        return this.viewModels.get(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveExposed(int i) {
        DXViewModel viewModel = getViewModel(i);
        if (viewModel == null) {
            return;
        }
        viewModel.setExposed(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveCanRepeatExpose(int i, boolean z) {
        DXViewModel viewModel = getViewModel(i);
        if (viewModel == null) {
            return;
        }
        viewModel.setRepeatExpose(z);
    }

    public static class DXViewModel {
        private boolean exposed;
        private boolean repeatExpose;

        public void setExposed(boolean z) {
            this.exposed = z;
        }

        public boolean isExposed() {
            return this.exposed;
        }

        public boolean isRepeatExpose() {
            return this.repeatExpose;
        }

        public void setRepeatExpose(boolean z) {
            this.repeatExpose = z;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ArrayList<DXWidgetNode> _getItemWidgetNodes() {
        return this.itemWidgetNodes;
    }
}
