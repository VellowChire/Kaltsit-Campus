package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.DXPageChangeEvent;
import com.taobao.android.dinamicx.expression.event.DXSetPageIndexEvent;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.videoc.core.IDXVideoController;
import com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener;
import com.taobao.android.dinamicx.view.DXLinearLayoutManager;
import com.taobao.android.dinamicx.view.DXNativeAutoLoopRecyclerView;
import com.taobao.android.dinamicx.view.DXNativeProgressIndicator;
import com.taobao.android.dinamicx.view.DXNativeRecyclerView;
import com.taobao.android.dinamicx.view.DXScrollLinearLayoutManager;
import com.taobao.android.dinamicx.widget.DXScrollerLayout;
import com.taobao.android.dinamicx.widget.utils.DXRecyclerViewCacheExtension;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class DXSliderLayout extends DXScrollerLayout {
    public static final long DXSLIDERLAYOUT_AVOIDINCESSANTSCROLL = 6175561478597347134L;
    public static final long DXSLIDERLAYOUT_AVOIDINDEXDELTATOLARGEFIRST_ANDROID = -546983449460568482L;
    public static final long DXSLIDERLAYOUT_AVOIDINDEXDELTATOLARGE_ANDROID = 4501425988663277281L;
    public static final long DXSLIDERLAYOUT_DISABLEPAGESELECTANDSTARTTIMEONPRERENDER = -5411074322938787347L;
    public static final long DXSLIDERLAYOUT_ENABLEINFINITYEDGECHECK = -7668517989997933541L;
    public static final long DXSLIDERLAYOUT_ENABLEPRERENDER = 6042404229400734461L;
    public static final long DXSLIDERLAYOUT_IGNOREPLAYCONTROL = -5610109432173134324L;
    public static final long DXSLIDERLAYOUT_INTERCEPTTOUCHEVENT = -3458159313298372122L;
    public static final int DXSLIDERLAYOUT_INTERCEPTTOUCHEVENT_NONE = 0;
    public static final long DXSLIDERLAYOUT_ISCANPARENTTOUCHWHENEDGE_ANDROID = 2244805349756585284L;
    public static final long DXSLIDERLAYOUT_ISCORRECTIONSLIDEOFFSET_ANDROID = 3230619470895835019L;
    public static final long DXSLIDERLAYOUT_ISENABLEDETACHEDSTOPTIMER_ANDROID = -4421262611787364777L;
    public static final long DXSLIDERLAYOUT_ISENABLEEDGECHECK_ANDROID = -7293179166348573521L;
    public static final long DXSLIDERLAYOUT_ISINTERCEPTMULTIPOINTTOUCH = -4985343460365605412L;
    public static final long DXSLIDERLAYOUT_NEEDMANUALSTOPLOOP = -8807003443392417972L;
    public static final long DXSLIDERLAYOUT_NEEDMANUALSTOPLOOPONMOVE = 1470866451661440934L;
    public static final long DXSLIDERLAYOUT_OVERRIDECANSCROLLHORIZONTALLY = 2622876492584549901L;
    public static final long DXSLIDERLAYOUT_SCROLLWITHPOSTMSG = -7857363928666175735L;
    public static final long DXSLIDERLAYOUT_USERSCROLLTOPOSITIONWHENRENDER_ANDROID = 3751416681290120446L;
    public static final long DX_SLIDER_LAYOUT = 7645421793448373229L;
    public static final long DX_SLIDER_LAYOUT_AUTO_SCROLL = 2618773720063865426L;
    public static final long DX_SLIDER_LAYOUT_AUTO_SCROLL_INTERVAL = 5501313022839937951L;
    public static final long DX_SLIDER_LAYOUT_IS_INFINITE = -3537170322378136036L;
    public static final long DX_SLIDER_LAYOUT_MANUAL_SWITCH_ENABLED = -7107533083539416402L;
    public static final long DX_SLIDER_LAYOUT_ON_PAGE_CHANGE = -8975195222378757716L;
    public static final long DX_SLIDER_LAYOUT_ON_SET_PAGE_INDEX = -3492248032330035060L;
    public static final long DX_SLIDER_LAYOUT_PAGE_INDEX = 7816489696776271262L;
    private static final String TAG = "DXSliderLayout";
    private boolean autoScroll;
    private DXRecyclerViewCacheExtension dxRecyclerViewCacheExtension;
    private boolean isCanParentTouchWhenEdge_Android;
    private boolean isInfinite;
    private int pageIndex;
    private boolean needManualStopLoopOnMove = false;
    private boolean manualSwitchEnabled = true;
    private int autoScrollInterval = 1000;
    private int interceptTouchEvent = 0;
    private boolean avoidIncessantScroll = false;
    private boolean disablePageSelectAndstartTimeOnPreRender = false;
    private boolean avoidIndexDeltaToLarge_Android = false;
    private boolean avoidIndexDeltaToLargeFirst_Android = false;
    private boolean enablePreRender = false;
    private boolean needManualStopLoop = false;
    private boolean enableInfinityEdgeCheck = false;
    private boolean useDefaultScrollFinite = false;
    private boolean isInterceptMultipointTouch = true;
    private boolean scrollWithPostMsg = false;
    private boolean overrideCanScrollHorizontal = false;
    private boolean isEnableEdgeCheck_Android = false;
    private boolean ignorePlayControl = false;
    private boolean isCorrectionSlideOffset_Android = false;
    private boolean isEnableDetachedStopTimer = false;

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase
    public int measureSpecForChild(int i, int i2) {
        return i2;
    }

    public int getPageIndex() {
        return this.pageIndex;
    }

    public void setPageIndex(int i) {
        this.pageIndex = i;
    }

    public void setInterceptMultipointTouch(boolean z) {
        this.isInterceptMultipointTouch = z;
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXSliderLayout();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXSliderLayout();
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXSliderLayout) {
            DXSliderLayout dXSliderLayout = (DXSliderLayout) dXWidgetNode;
            this.isInfinite = dXSliderLayout.isInfinite;
            this.pageIndex = dXSliderLayout.pageIndex;
            this.autoScrollInterval = dXSliderLayout.autoScrollInterval;
            this.autoScroll = dXSliderLayout.autoScroll;
            this.manualSwitchEnabled = dXSliderLayout.manualSwitchEnabled;
            this.disablePageSelectAndstartTimeOnPreRender = dXSliderLayout.disablePageSelectAndstartTimeOnPreRender;
            this.interceptTouchEvent = dXSliderLayout.interceptTouchEvent;
            this.avoidIncessantScroll = dXSliderLayout.avoidIncessantScroll;
            this.isInterceptMultipointTouch = dXSliderLayout.isInterceptMultipointTouch;
            this.avoidIndexDeltaToLarge_Android = dXSliderLayout.avoidIndexDeltaToLarge_Android;
            this.avoidIndexDeltaToLargeFirst_Android = dXSliderLayout.avoidIndexDeltaToLargeFirst_Android;
            this.scrollWithPostMsg = dXSliderLayout.scrollWithPostMsg;
            this.overrideCanScrollHorizontal = dXSliderLayout.overrideCanScrollHorizontal;
            this.isCorrectionSlideOffset_Android = dXSliderLayout.isCorrectionSlideOffset_Android;
            this.isEnableEdgeCheck_Android = dXSliderLayout.isEnableEdgeCheck_Android;
            this.dxRecyclerViewCacheExtension = dXSliderLayout.dxRecyclerViewCacheExtension;
            this.enablePreRender = dXSliderLayout.enablePreRender;
            this.needManualStopLoop = dXSliderLayout.needManualStopLoop;
            this.enableInfinityEdgeCheck = dXSliderLayout.enableInfinityEdgeCheck;
            this.useDefaultScrollFinite = dXSliderLayout.useDefaultScrollFinite;
            this.isCanParentTouchWhenEdge_Android = dXSliderLayout.isCanParentTouchWhenEdge_Android;
            this.ignorePlayControl = dXSliderLayout.ignorePlayControl;
            this.needManualStopLoopOnMove = dXSliderLayout.needManualStopLoopOnMove;
            this.isEnableDetachedStopTimer = dXSliderLayout.isEnableDetachedStopTimer;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.videoc.expose.core.IVideoControlWidgetNode
    public void triggerVideoPlayControl() {
        super.triggerVideoPlayControl();
        if (canAutoPlay() && isEnableNestedPlayControl()) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e(TAG, "startTimer by triggerVideoPlayControl");
            }
            startTimer();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.videoc.expose.core.IVideoControlWidgetNode
    public void stopVideoPlayControl() {
        super.stopVideoPlayControl();
        if (isEnableNestedPlayControl() && this.autoScroll) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e(TAG, "stopTimer by stopVideoPlayControl");
            }
            stopTimer();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildData() {
        super.onBeforeBindChildData();
        if (isEnablePagingPreRender()) {
            this.dxRecyclerViewCacheExtension = new DXRecyclerViewCacheExtension(getDXRuntimeContext().getBizType());
        } else {
            this.dxRecyclerViewCacheExtension = null;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        return new DXNativeAutoLoopRecyclerView(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        DXSliderLayout dXSliderLayout;
        int size;
        super.onRenderView(context, view);
        if ((view instanceof DXNativeAutoLoopRecyclerView) && (dXSliderLayout = (DXSliderLayout) getDXRuntimeContext().getWidgetNode()) != null) {
            final DXNativeAutoLoopRecyclerView dXNativeAutoLoopRecyclerView = (DXNativeAutoLoopRecyclerView) view;
            dXNativeAutoLoopRecyclerView.setOverrideCanScrollHorizontal(this.overrideCanScrollHorizontal);
            dXNativeAutoLoopRecyclerView.setEnableHorizontalEdgeCheck(this.isEnableEdgeCheck_Android);
            dXNativeAutoLoopRecyclerView.setDinamicXEngine(getDXRuntimeContext().getEngineContext().getEngine());
            dXNativeAutoLoopRecyclerView.setNeedManualStopLoopOnMove(this.needManualStopLoopOnMove);
            dXNativeAutoLoopRecyclerView.setEnabled(getEnabled() == 1);
            dXNativeAutoLoopRecyclerView.setNestedType(this.interceptTouchEvent);
            dXNativeAutoLoopRecyclerView.setInterceptMultipointTouch(this.isInterceptMultipointTouch);
            dXNativeAutoLoopRecyclerView.setIsCanParentTouchWhenEdge_Android(this.isCanParentTouchWhenEdge_Android);
            final int iCalculateTargetIndex = calculateTargetIndex(dXSliderLayout, dXSliderLayout.pageIndex);
            if (dXSliderLayout.getMeasuredWidth() != 0 && getOrientation() == 0 && this.isCorrectionSlideOffset_Android) {
                DXScrollerLayout.ScrollListener scrollListener = (DXScrollerLayout.ScrollListener) dXNativeAutoLoopRecyclerView.getTag(DXScrollerLayout.DX_TAG_HAS_SCROLL_LISTENER);
                int measuredWidth = ((scrollListener == null || scrollListener.getScrollerLayout() == null || scrollListener.getScrollerLayout().itemWidgetNodes == null || (size = scrollListener.getScrollerLayout().itemWidgetNodes.size()) <= 0 || iCalculateTargetIndex <= 100) ? iCalculateTargetIndex : iCalculateTargetIndex % size) * dXSliderLayout.getMeasuredWidth();
                dXNativeAutoLoopRecyclerView.setScrolledX(measuredWidth);
                dXNativeAutoLoopRecyclerView.setScrolledY(0);
                scrollListener.setOffsetX(measuredWidth);
                scrollListener.setOffsetY(0);
            }
            if (getDXRuntimeContext().getRootView() == null) {
                return;
            }
            dXNativeAutoLoopRecyclerView.setNeedProcessViewLifeCycle(!r3.hasDXRootViewLifeCycle());
            DXRemoteLog.remoteLoge(TAG, TAG, "onRenderView oldIndex = " + dXNativeAutoLoopRecyclerView.getCurrentIndex() + ";newIndex = " + iCalculateTargetIndex + ";delta = " + (iCalculateTargetIndex - dXNativeAutoLoopRecyclerView.getCurrentIndex()));
            dXNativeAutoLoopRecyclerView.setCurrentIndex(iCalculateTargetIndex);
            DXRecyclerViewCacheExtension.setupWithRecyclerViewWithPosition(dXNativeAutoLoopRecyclerView, this.dxRecyclerViewCacheExtension, iCalculateTargetIndex);
            if (dXSliderLayout.isInfinite) {
                boolean zPostRunnableAndRunOnUIThread = DXRunnableManager.postRunnableAndRunOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXSliderLayout.1
                    @Override // java.lang.Runnable
                    public void run() {
                        dXNativeAutoLoopRecyclerView.scrollToPosition(iCalculateTargetIndex);
                    }
                });
                dXNativeAutoLoopRecyclerView.setEnableInfinityEdgeCheck(this.enableInfinityEdgeCheck);
                if (this.avoidIndexDeltaToLarge_Android && !zPostRunnableAndRunOnUIThread) {
                    DXRemoteLog.remoteLoge(TAG, TAG, "onRenderView scrollToPosition failed, targetIndex = " + iCalculateTargetIndex);
                    DXError dXError = new DXError("dinamicx");
                    DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_RENDER, DXMonitorConstant.RENDER_ERROR, DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RENDER_SCROLL_TO_FAILED);
                    dXErrorInfo.reason = "onRenderView scrollToPosition failed, targetIndex = " + iCalculateTargetIndex;
                    dXError.dxErrorInfoList.add(dXErrorInfo);
                    DXAppMonitor.trackerError(dXError);
                }
            } else {
                scrollToIndexOnIsNotInfinite(dXNativeAutoLoopRecyclerView, dXSliderLayout, iCalculateTargetIndex);
            }
            ArrayList<DXWidgetNode> arrayList = dXSliderLayout.itemWidgetNodes;
            int size2 = arrayList != null ? arrayList.size() : 0;
            dXNativeAutoLoopRecyclerView.setActualCount(size2);
            SliderPageChangeListener sliderPageChangeListener = new SliderPageChangeListener(dXSliderLayout, size2);
            dXNativeAutoLoopRecyclerView.setOnPageChangeListener(sliderPageChangeListener);
            if (!this.disablePageSelectAndstartTimeOnPreRender || !isPreRender()) {
                sliderPageChangeListener.onPageSelected(iCalculateTargetIndex);
            }
            dXNativeAutoLoopRecyclerView.setManualSwitchEnabled(this.manualSwitchEnabled);
            dXNativeAutoLoopRecyclerView.setAvoidIncessantScroll(this.avoidIncessantScroll);
            dXNativeAutoLoopRecyclerView.setAvoidFirstIncessantScroll(this.avoidIndexDeltaToLargeFirst_Android);
            if (dXSliderLayout.canAutoPlay()) {
                dXNativeAutoLoopRecyclerView.setAutoPlay(true);
                if (isEnableNestedPlayControl()) {
                    dXNativeAutoLoopRecyclerView.setNeedProcessViewLifeCycle(false);
                    dXNativeAutoLoopRecyclerView.stopTimer();
                } else {
                    dXNativeAutoLoopRecyclerView.setInterval(dXSliderLayout.autoScrollInterval);
                    if (!this.disablePageSelectAndstartTimeOnPreRender || !isPreRender()) {
                        dXNativeAutoLoopRecyclerView.startTimer();
                    }
                    dXNativeAutoLoopRecyclerView.setNeedProcessViewLifeCycle(!r3.hasDXRootViewLifeCycle());
                }
                DXWidgetNode dXWidgetNode = this.indicatorWidgetNode;
                if (dXWidgetNode instanceof DXPageIndicator) {
                    ((DXPageIndicator) dXWidgetNode).setSectionProgressInterval(this.autoScrollInterval);
                }
                dXNativeAutoLoopRecyclerView.setNeedManualStop(this.needManualStopLoop);
                dXNativeAutoLoopRecyclerView.setTouched(false);
                dXNativeAutoLoopRecyclerView.setOnAutoLoopTimerListener(new DXNativeAutoLoopRecyclerView.OnAutoLoopTimerListener(size2, dXNativeAutoLoopRecyclerView) { // from class: com.taobao.android.dinamicx.widget.DXSliderLayout.2
                    private final int itemCnt;
                    final /* synthetic */ int val$finalItemCount;
                    final /* synthetic */ DXNativeAutoLoopRecyclerView val$recyclerView;

                    {
                        this.val$finalItemCount = size2;
                        this.val$recyclerView = dXNativeAutoLoopRecyclerView;
                        this.itemCnt = size2;
                    }

                    @Override // com.taobao.android.dinamicx.view.DXNativeAutoLoopRecyclerView.OnAutoLoopTimerListener
                    public void onStart(int i, DXNativeProgressIndicator dXNativeProgressIndicator) {
                        DXNativeProgressIndicator dXNativeProgressIndicatorCompensationIndicator = compensationIndicator(dXNativeProgressIndicator, this.val$recyclerView);
                        if (dXNativeProgressIndicatorCompensationIndicator == null) {
                            return;
                        }
                        dXNativeProgressIndicatorCompensationIndicator.setIndexWithAnimation(i % this.itemCnt);
                    }

                    @Override // com.taobao.android.dinamicx.view.DXNativeAutoLoopRecyclerView.OnAutoLoopTimerListener
                    public void onStop(int i, DXNativeProgressIndicator dXNativeProgressIndicator) {
                        DXNativeProgressIndicator dXNativeProgressIndicatorCompensationIndicator = compensationIndicator(dXNativeProgressIndicator, this.val$recyclerView);
                        if (dXNativeProgressIndicatorCompensationIndicator == null) {
                            return;
                        }
                        dXNativeProgressIndicatorCompensationIndicator.setIndex((i % this.itemCnt) + 1);
                    }

                    private DXNativeProgressIndicator compensationIndicator(DXNativeProgressIndicator dXNativeProgressIndicator, DXNativeAutoLoopRecyclerView dXNativeAutoLoopRecyclerView2) {
                        if (dXNativeProgressIndicator != null) {
                            return dXNativeProgressIndicator;
                        }
                        DXSliderLayout dXSliderLayout2 = DXSliderLayout.this;
                        dXSliderLayout2.indicatorWidgetNode = dXSliderLayout2.queryIndicatorNodeByUserId(dXSliderLayout2.indicatorId);
                        DXWidgetNode dXWidgetNode2 = DXSliderLayout.this.indicatorWidgetNode;
                        if (dXWidgetNode2 == null) {
                            return dXNativeProgressIndicator;
                        }
                        View nativeView = dXWidgetNode2.getDXRuntimeContext().getNativeView();
                        if (!(nativeView instanceof DXNativeProgressIndicator)) {
                            return dXNativeProgressIndicator;
                        }
                        DXNativeProgressIndicator dXNativeProgressIndicator2 = (DXNativeProgressIndicator) nativeView;
                        dXNativeAutoLoopRecyclerView2.setIndicator(dXNativeProgressIndicator2);
                        return dXNativeProgressIndicator2;
                    }
                });
            } else {
                dXNativeAutoLoopRecyclerView.stopTimer();
                dXNativeAutoLoopRecyclerView.setAutoPlay(false);
                dXNativeAutoLoopRecyclerView.setOnAutoLoopTimerListener(null);
                dXNativeAutoLoopRecyclerView.setIndicator(null);
            }
            setViewMatrixChanged(false);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener
    public void onCanPlay(@NonNull IDXVideoController<?, IDXVideoListener> iDXVideoController, @NonNull String str) {
        if (this.ignorePlayControl) {
            iDXVideoController.skipToNextVideo(this, str);
        } else {
            super.onCanPlay(iDXVideoController, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout
    public DXScrollerLayout.ScrollListener newScrollListener() {
        return new SliderScrollListener(this.isCorrectionSlideOffset_Android, this.avoidIndexDeltaToLarge_Android);
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout
    @NonNull
    public DXLinearLayoutManager newLinearLayoutManager(Context context) {
        return new DXScrollLinearLayoutManager(context, getOrientation(), false);
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout
    public void setLayoutManager(Context context, DXScrollerLayout dXScrollerLayout, RecyclerView recyclerView) {
        super.setLayoutManager(context, dXScrollerLayout, recyclerView);
        DXScrollLinearLayoutManager dXScrollLinearLayoutManager = (DXScrollLinearLayoutManager) recyclerView.getLayoutManager();
        if (getOrientation() == 1) {
            dXScrollLinearLayoutManager.calculateSpeedPerPixel(getHeight());
        } else {
            dXScrollLinearLayoutManager.calculateSpeedPerPixel(getWidth());
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        ArrayList<DXWidgetNode> arrayList;
        super.onMeasure(i, i2);
        if (!isViewMatrixChanged() || (arrayList = this.itemWidgetNodes) == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<DXWidgetNode> it = this.itemWidgetNodes.iterator();
        while (it.hasNext()) {
            it.next().setViewMatrixChanged(true);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout
    public void setAdapter(DXScrollerLayout dXScrollerLayout, @NonNull RecyclerView recyclerView, Context context) {
        DXSliderLayout dXSliderLayout = (DXSliderLayout) dXScrollerLayout;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (dXSliderLayout.isInfinite) {
            if (adapter instanceof AutoLoopScrollerAdapter) {
                AutoLoopScrollerAdapter autoLoopScrollerAdapter = (AutoLoopScrollerAdapter) adapter;
                autoLoopScrollerAdapter.setDataSource(dXScrollerLayout.itemWidgetNodes);
                autoLoopScrollerAdapter.setScrollerLayout(dXSliderLayout);
                autoLoopScrollerAdapter.notifyDataSetChanged();
                return;
            }
            AutoLoopScrollerAdapter autoLoopScrollerAdapter2 = new AutoLoopScrollerAdapter(context, dXScrollerLayout);
            autoLoopScrollerAdapter2.setDataSource(dXScrollerLayout.itemWidgetNodes);
            recyclerView.setAdapter(autoLoopScrollerAdapter2);
            return;
        }
        if (adapter instanceof AutoLoopScrollerAdapter) {
            recyclerView.setAdapter(null);
            SliderAdapter sliderAdapter = new SliderAdapter(context, dXScrollerLayout);
            sliderAdapter.setHasStableIds(true);
            sliderAdapter.setDataSource(dXScrollerLayout.itemWidgetNodes);
            recyclerView.setAdapter(sliderAdapter);
        } else if (adapter == null) {
            SliderAdapter sliderAdapter2 = new SliderAdapter(context, dXScrollerLayout);
            sliderAdapter2.setHasStableIds(true);
            sliderAdapter2.setDataSource(dXScrollerLayout.itemWidgetNodes);
            recyclerView.setAdapter(sliderAdapter2);
        } else {
            DXScrollerLayout.ScrollerAdapter scrollerAdapter = (DXScrollerLayout.ScrollerAdapter) recyclerView.getAdapter();
            scrollerAdapter.setDataSource(dXScrollerLayout.itemWidgetNodes);
            scrollerAdapter.setScrollerLayout(dXScrollerLayout);
            if (this.pageIndex == 0) {
                ((DXNativeRecyclerView) recyclerView).needScrollAfterLayout(0, 0, dXScrollerLayout.contentHorizontalLength, dXScrollerLayout.contentVerticalLength, this.scrollWithPostMsg);
            }
            Parcelable saveInstanceState = ((DXNativeAutoLoopRecyclerView) recyclerView).getSaveInstanceState();
            if (saveInstanceState != null) {
                recyclerView.getLayoutManager().onRestoreInstanceState(saveInstanceState);
            }
            adapter.notifyDataSetChanged();
        }
        ((DXScrollerLayout.ScrollerAdapter) recyclerView.getAdapter()).setNeedSetLayoutParams(false);
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.IDXNodePropProvider
    public Object getNodePropByKey(String str) {
        if ("pageIndex".equals(str)) {
            return Integer.valueOf(this.pageIndex);
        }
        return super.getNodePropByKey(str);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean onEvent(DXEvent dXEvent) {
        DXRootView rootView;
        final DXNativeAutoLoopRecyclerView dXNativeAutoLoopRecyclerView;
        int measuredWidth;
        int scrolledX;
        if (super.onEvent(dXEvent) || (rootView = getDXRuntimeContext().getRootView()) == null) {
            return true;
        }
        if (!rootView.hasDXRootViewLifeCycle() || (dXNativeAutoLoopRecyclerView = (DXNativeAutoLoopRecyclerView) getDXRuntimeContext().getNativeView()) == null) {
            return false;
        }
        dXNativeAutoLoopRecyclerView.setNeedProcessViewLifeCycle(false);
        dXNativeAutoLoopRecyclerView.setEnableDetachedStopTimer(this.isEnableDetachedStopTimer);
        long eventId = dXEvent.getEventId();
        if (DXHashConstant.DX_VIEW_EVENT_ON_APPEAR != eventId) {
            if (DXHashConstant.DX_VIEW_EVENT_ON_DISAPPEAR == eventId) {
                try {
                    dXNativeAutoLoopRecyclerView.stopTimer();
                    dXNativeAutoLoopRecyclerView.setSaveInstanceState(dXNativeAutoLoopRecyclerView.getLayoutManager().onSaveInstanceState());
                    return true;
                } catch (Throwable th) {
                    DXExceptionUtil.printStack(th);
                }
            }
            return false;
        }
        if (dXNativeAutoLoopRecyclerView.canStartPlay()) {
            dXNativeAutoLoopRecyclerView.startTimer();
        }
        if (!dXNativeAutoLoopRecyclerView.isAutoPlay() && getOrientation() == 0 && !dXNativeAutoLoopRecyclerView.isNeedScrollAfterLayout() && (measuredWidth = getMeasuredWidth()) != 0 && (scrolledX = dXNativeAutoLoopRecyclerView.getScrolledX() % measuredWidth) != 0) {
            int measuredWidth2 = getMeasuredWidth() / 2;
            final int scrolledX2 = dXNativeAutoLoopRecyclerView.getScrolledX() / measuredWidth;
            if (scrolledX > measuredWidth2) {
                dXNativeAutoLoopRecyclerView.scrollBy(measuredWidth - scrolledX, 0);
                scrolledX2++;
            } else {
                dXNativeAutoLoopRecyclerView.scrollBy(-scrolledX, 0);
            }
            DXRemoteLog.remoteLoge(TAG, TAG, "onAppear correct index。  oldIndex = " + dXNativeAutoLoopRecyclerView.getCurrentIndex() + ";newIndex = " + scrolledX2 + ";delta = " + (scrolledX2 - dXNativeAutoLoopRecyclerView.getCurrentIndex()));
            dXNativeAutoLoopRecyclerView.setCurrentIndex(scrolledX2);
            if (this.avoidIndexDeltaToLarge_Android && !DXRunnableManager.postRunnableAndRunOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXSliderLayout.3
                @Override // java.lang.Runnable
                public void run() {
                    dXNativeAutoLoopRecyclerView.scrollToPosition(scrolledX2);
                }
            })) {
                DXRemoteLog.remoteLoge(TAG, TAG, "onAppear correct index scrollToPosition failed, position =  " + scrolledX2);
                DXError dXError = new DXError("dinamicx");
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_RENDER, DXMonitorConstant.RENDER_ERROR, DXError.DX_ERROR_CODE_SLIDER_LAYOUT_APPEAR_SCROLL_TO_FAILED);
                dXErrorInfo.reason = "onAppear correct index scrollToPosition failed, position =  " + scrolledX2;
                dXError.dxErrorInfoList.add(dXErrorInfo);
                DXAppMonitor.trackerError(dXError);
            }
            if (dXNativeAutoLoopRecyclerView.getOnPageChangeListener() != null) {
                dXNativeAutoLoopRecyclerView.getOnPageChangeListener().onPageSelected(scrolledX2);
            }
            final DXScrollerLayout.ScrollListener scrollListener = (DXScrollerLayout.ScrollListener) dXNativeAutoLoopRecyclerView.getTag(DXScrollerLayout.DX_TAG_HAS_SCROLL_LISTENER);
            DXRunnableManager.postRunnableAndRunOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXSliderLayout.4
                @Override // java.lang.Runnable
                public void run() {
                    if (scrolledX2 == 0) {
                        scrollListener.setOffsetX(1);
                        scrollListener.sendAnimationMsg(DXMsgConstant.DX_MSG_ACTION_SCROLLING_BINDINGX);
                        scrollListener.setOffsetX(0);
                    }
                    scrollListener.sendAnimationMsg(DXMsgConstant.DX_MSG_ACTION_SCROLLING_BINDINGX);
                }
            });
        }
        return true;
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == DX_SLIDER_LAYOUT_AUTO_SCROLL) {
            this.autoScroll = i != 0;
            return;
        }
        if (j == DX_SLIDER_LAYOUT_AUTO_SCROLL_INTERVAL) {
            this.autoScrollInterval = Math.max(0, i);
            return;
        }
        if (j == 7816489696776271262L) {
            this.pageIndex = Math.max(0, i);
            return;
        }
        if (j == DX_SLIDER_LAYOUT_IS_INFINITE) {
            this.isInfinite = i != 0;
            return;
        }
        if (j == DX_SLIDER_LAYOUT_MANUAL_SWITCH_ENABLED) {
            this.manualSwitchEnabled = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_DISABLEPAGESELECTANDSTARTTIMEONPRERENDER) {
            this.disablePageSelectAndstartTimeOnPreRender = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_INTERCEPTTOUCHEVENT) {
            this.interceptTouchEvent = i;
            return;
        }
        if (j == DXSLIDERLAYOUT_AVOIDINCESSANTSCROLL) {
            this.avoidIncessantScroll = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_AVOIDINDEXDELTATOLARGE_ANDROID) {
            this.avoidIndexDeltaToLarge_Android = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_AVOIDINDEXDELTATOLARGEFIRST_ANDROID) {
            this.avoidIndexDeltaToLargeFirst_Android = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_ISINTERCEPTMULTIPOINTTOUCH) {
            this.isInterceptMultipointTouch = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_SCROLLWITHPOSTMSG) {
            this.scrollWithPostMsg = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_OVERRIDECANSCROLLHORIZONTALLY) {
            this.overrideCanScrollHorizontal = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_ISCORRECTIONSLIDEOFFSET_ANDROID) {
            this.isCorrectionSlideOffset_Android = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_ISENABLEEDGECHECK_ANDROID) {
            this.isEnableEdgeCheck_Android = i != 0;
            return;
        }
        if (j == 6042404229400734461L) {
            this.enablePreRender = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_NEEDMANUALSTOPLOOP) {
            this.needManualStopLoop = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_ENABLEINFINITYEDGECHECK) {
            this.enableInfinityEdgeCheck = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_USERSCROLLTOPOSITIONWHENRENDER_ANDROID) {
            this.useDefaultScrollFinite = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_ISCANPARENTTOUCHWHENEDGE_ANDROID) {
            this.isCanParentTouchWhenEdge_Android = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_IGNOREPLAYCONTROL) {
            this.ignorePlayControl = i != 0;
            return;
        }
        if (j == DXSLIDERLAYOUT_NEEDMANUALSTOPLOOPONMOVE) {
            this.needManualStopLoopOnMove = i != 0;
        } else if (j == DXSLIDERLAYOUT_ISENABLEDETACHEDSTOPTIMER_ANDROID) {
            this.isEnableDetachedStopTimer = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout, com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == DX_SLIDER_LAYOUT_AUTO_SCROLL) {
            return 0;
        }
        if (j == DX_SLIDER_LAYOUT_AUTO_SCROLL_INTERVAL) {
            return 1000;
        }
        if (j == DX_SLIDER_LAYOUT_IS_INFINITE) {
            return 0;
        }
        if (j == DX_SLIDER_LAYOUT_MANUAL_SWITCH_ENABLED) {
            return 1;
        }
        if (j == DXSLIDERLAYOUT_DISABLEPAGESELECTANDSTARTTIMEONPRERENDER || j == 7816489696776271262L) {
            return 0;
        }
        if (j == DXSLIDERLAYOUT_ISINTERCEPTMULTIPOINTTOUCH) {
            return 1;
        }
        if (j == DXSLIDERLAYOUT_AVOIDINDEXDELTATOLARGE_ANDROID || j == DXSLIDERLAYOUT_SCROLLWITHPOSTMSG || j == DXSLIDERLAYOUT_ISCORRECTIONSLIDEOFFSET_ANDROID || j == DXSLIDERLAYOUT_ISENABLEEDGECHECK_ANDROID) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    public static class SliderScrollListener extends DXScrollerLayout.ScrollListener {
        private final boolean avoidIndexDeltaToLarge_Android;
        private boolean isCorrectionSlideOffset_Android;

        public SliderScrollListener(boolean z, boolean z2) {
            this.avoidIndexDeltaToLarge_Android = z2;
            this.isCorrectionSlideOffset_Android = z;
        }

        @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout.ScrollListener, androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            int size;
            super.onScrollStateChanged(recyclerView, i);
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            final int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            final DXNativeAutoLoopRecyclerView dXNativeAutoLoopRecyclerView = (DXNativeAutoLoopRecyclerView) recyclerView;
            if (i != 0) {
                if (iFindFirstVisibleItemPosition == 0 && iFindLastVisibleItemPosition == 1 && i == 1) {
                    DXRemoteLog.remoteLoge(DXSliderLayout.TAG, DXSliderLayout.TAG, "first = 0 && last = 1 protect index。set current index = " + iFindFirstVisibleItemPosition);
                    dXNativeAutoLoopRecyclerView.setCurrentIndex(iFindFirstVisibleItemPosition);
                    if (dXNativeAutoLoopRecyclerView.getOnPageChangeListener() != null) {
                        dXNativeAutoLoopRecyclerView.getOnPageChangeListener().onPageSelected(iFindFirstVisibleItemPosition);
                        return;
                    }
                    return;
                }
                return;
            }
            if (dXNativeAutoLoopRecyclerView.getCurrentIndex() != iFindFirstVisibleItemPosition && iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                DXRemoteLog.remoteLoge(DXSliderLayout.TAG, DXSliderLayout.TAG, "onScrollStateChanged state idle。 currentIndex = " + dXNativeAutoLoopRecyclerView.getCurrentIndex() + ";firstVisiblePosition = " + iFindFirstVisibleItemPosition + ";delta = " + (iFindFirstVisibleItemPosition - dXNativeAutoLoopRecyclerView.getCurrentIndex()));
                dXNativeAutoLoopRecyclerView.setCurrentIndex(iFindFirstVisibleItemPosition);
                if (this.avoidIndexDeltaToLarge_Android && !DXRunnableManager.postRunnableAndRunOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXSliderLayout.SliderScrollListener.1
                    @Override // java.lang.Runnable
                    public void run() {
                        dXNativeAutoLoopRecyclerView.scrollToPosition(iFindFirstVisibleItemPosition);
                    }
                })) {
                    DXRemoteLog.remoteLoge(DXSliderLayout.TAG, DXSliderLayout.TAG, "onScrollStateChanged state idle scrollToPosition failed, position =  " + iFindFirstVisibleItemPosition);
                    DXError dXError = new DXError("dinamicx");
                    DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_RENDER, DXMonitorConstant.RENDER_ERROR, DXError.DX_ERROR_CODE_SLIDER_LAYOUT_IDLE_SCROLL_TO_FAILED);
                    dXErrorInfo.reason = "onScrollStateChanged state idle scrollToPosition failed, position =  " + iFindFirstVisibleItemPosition;
                    dXError.dxErrorInfoList.add(dXErrorInfo);
                    DXAppMonitor.trackerError(dXError);
                }
                if (dXNativeAutoLoopRecyclerView.getOnPageChangeListener() != null) {
                    dXNativeAutoLoopRecyclerView.getOnPageChangeListener().onPageSelected(iFindFirstVisibleItemPosition);
                }
                if (getScrollerLayout().getOrientation() == 0) {
                    DXScrollerLayout.ScrollListener scrollListener = (DXScrollerLayout.ScrollListener) dXNativeAutoLoopRecyclerView.getTag(DXScrollerLayout.DX_TAG_HAS_SCROLL_LISTENER);
                    int measuredWidth = getScrollerLayout().getMeasuredWidth();
                    if (measuredWidth == 0 || scrollListener.offsetX % measuredWidth == 0) {
                        return;
                    }
                    if (scrollListener.getScrollerLayout() != null && scrollListener.getScrollerLayout().itemWidgetNodes != null && this.isCorrectionSlideOffset_Android && (size = scrollListener.getScrollerLayout().itemWidgetNodes.size()) > 0 && iFindFirstVisibleItemPosition > 100) {
                        iFindFirstVisibleItemPosition %= size;
                    }
                    int measuredWidth2 = iFindFirstVisibleItemPosition * getScrollerLayout().getMeasuredWidth();
                    dXNativeAutoLoopRecyclerView.setScrolledX(measuredWidth2);
                    dXNativeAutoLoopRecyclerView.setScrolledY(0);
                    scrollListener.setOffsetX(measuredWidth2);
                    scrollListener.setOffsetY(0);
                    sendScrollEvent(recyclerView, this.scrollEventOnScroll);
                    sendAnimationMsg(DXMsgConstant.DX_MSG_ACTION_SCROLL_END_BINDINGX);
                    return;
                }
                return;
            }
            if (this.isCorrectionSlideOffset_Android) {
                int measuredWidth3 = getScrollerLayout().getMeasuredWidth();
                DXScrollerLayout.ScrollListener scrollListener2 = (DXScrollerLayout.ScrollListener) dXNativeAutoLoopRecyclerView.getTag(DXScrollerLayout.DX_TAG_HAS_SCROLL_LISTENER);
                int i2 = scrollListener2.offsetX;
                if ((i2 % measuredWidth3 == 0 || iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) && ((i2 / measuredWidth3) % 4 == dXNativeAutoLoopRecyclerView.getCurrentIndex() % 4 || iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition)) {
                    return;
                }
                int currentIndex = (dXNativeAutoLoopRecyclerView.getCurrentIndex() % 4) * getScrollerLayout().getMeasuredWidth();
                dXNativeAutoLoopRecyclerView.setScrolledX(currentIndex);
                dXNativeAutoLoopRecyclerView.setScrolledY(0);
                scrollListener2.setOffsetX(currentIndex);
                scrollListener2.setOffsetY(0);
                sendScrollEvent(recyclerView, this.scrollEventOnScroll);
                sendAnimationMsg(DXMsgConstant.DX_MSG_ACTION_SCROLL_END_BINDINGX);
            }
        }
    }

    public static class SliderPageChangeListener implements DXNativeAutoLoopRecyclerView.OnPageChangeListener {
        private DXPageChangeEvent dxPageChangeEvent = new DXPageChangeEvent(-8975195222378757716L);
        private int itemCount;
        private DXSliderLayout sliderLayout;

        public SliderPageChangeListener(DXSliderLayout dXSliderLayout, int i) {
            this.sliderLayout = dXSliderLayout;
            this.itemCount = i;
        }

        @Override // com.taobao.android.dinamicx.view.DXNativeAutoLoopRecyclerView.OnPageChangeListener
        public void onPageSelected(int i) {
            if (this.itemCount == 0) {
                DXRuntimeContext dXRuntimeContext = this.sliderLayout.getDXRuntimeContext();
                DXError dXError = new DXError(dXRuntimeContext.getBizType());
                dXError.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER, 200000);
                dXErrorInfo.reason = "position=" + i;
                dXError.dxErrorInfoList.add(dXErrorInfo);
                return;
            }
            DXRuntimeContext dXRuntimeContext2 = this.sliderLayout.getDXRuntimeContext();
            if (dXRuntimeContext2 == null) {
                return;
            }
            DXNativeAutoLoopRecyclerView dXNativeAutoLoopRecyclerView = (DXNativeAutoLoopRecyclerView) dXRuntimeContext2.getNativeView();
            if (dXNativeAutoLoopRecyclerView == null) {
                new DXError(dXRuntimeContext2.getBizType()).dxTemplateItem = dXRuntimeContext2.getDxTemplateItem();
                DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER, DXError.DX_ERROR_CODE_SLIDER_LAYOUT_RECYCLER_VIEW_NULL);
                dXErrorInfo2.needTLog = false;
                DXWidgetNode referenceNode = this.sliderLayout.getReferenceNode();
                WeakReference<View> wRView = referenceNode != null ? referenceNode.getWRView() : null;
                StringBuilder sb = new StringBuilder();
                sb.append("flattenWidgetNode is");
                sb.append(referenceNode == null ? "null" : "notNull");
                sb.append("weakReferenceView is");
                sb.append(wRView == null ? "null" : "notNull");
                dXErrorInfo2.reason = sb.toString();
                try {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("thread info:");
                    sb2.append(Thread.currentThread().getName());
                    DXWidgetNode widgetNode = dXRuntimeContext2.getWidgetNode();
                    if (widgetNode != null) {
                        sb2.append("expandedWT != null\n ");
                        if (widgetNode.getReferenceNode() == null) {
                            sb2.append("flatten == null");
                        }
                    } else {
                        sb2.append("expandedWT == null\n ");
                    }
                    StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                    if (stackTrace != null) {
                        for (int i2 = 0; i2 < stackTrace.length; i2++) {
                            sb2.append(stackTrace[i2].getClassName() + "#" + stackTrace[i2].getMethodName() + " #" + stackTrace[i2].getLineNumber() + "\n");
                        }
                    }
                    DXRemoteLog.remoteLoge(sb2.toString());
                    dXErrorInfo2.reason += sb2.toString();
                } finally {
                    try {
                    } finally {
                    }
                }
                return;
            }
            dXNativeAutoLoopRecyclerView.setSaveInstanceState(null);
            if (this.sliderLayout.isInfinite) {
                this.dxPageChangeEvent.setPageIndex(i % this.itemCount, dXNativeAutoLoopRecyclerView.isTouched());
            } else {
                this.dxPageChangeEvent.setPageIndex(i, dXNativeAutoLoopRecyclerView.isTouched());
            }
            DXWidgetNode dXWidgetNode = this.sliderLayout.indicatorWidgetNode;
            if (dXWidgetNode != null) {
                dXWidgetNode.postEvent(this.dxPageChangeEvent);
            }
            this.sliderLayout.setPageIndex(this.dxPageChangeEvent.pageIndex);
            this.sliderLayout.postEvent(this.dxPageChangeEvent);
        }
    }

    public static class AutoLoopScrollerAdapter extends SliderAdapter {
        public AutoLoopScrollerAdapter(Context context, DXScrollerLayout dXScrollerLayout) {
            super(context, dXScrollerLayout);
        }

        @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout.ScrollerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            ArrayList<DXWidgetNode> arrayList = this.dataSource;
            return (arrayList == null || arrayList.size() == 0) ? 0 : Integer.MAX_VALUE;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            ArrayList<DXWidgetNode> arrayList = this.dataSource;
            return arrayList.get(i % arrayList.size()).getAutoId();
        }

        @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout.ScrollerAdapter
        public DXWidgetNode getItem(int i) {
            return super.getItem(i % this.dataSource.size());
        }
    }

    public static class SliderAdapter extends DXScrollerLayout.ScrollerAdapter implements DXRecyclerViewCacheExtension.PreRenderStrategy {
        public SliderAdapter(Context context, DXScrollerLayout dXScrollerLayout) {
            super(context, dXScrollerLayout);
        }

        @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout.ScrollerAdapter
        public View onCreateView(ViewGroup viewGroup, int i) {
            DXScrollerLayout dXScrollerLayout = this.scrollerLayout;
            if (dXScrollerLayout instanceof DXSliderLayout) {
                DXRecyclerViewCacheExtension dXRecyclerViewCacheExtension = ((DXSliderLayout) dXScrollerLayout).dxRecyclerViewCacheExtension;
                if (dXRecyclerViewCacheExtension == null) {
                    return super.onCreateView(viewGroup, i);
                }
                View extraCacheView = dXRecyclerViewCacheExtension.getExtraCacheView(i);
                return extraCacheView != null ? extraCacheView : super.onCreateView(viewGroup, i);
            }
            return super.onCreateView(viewGroup, i);
        }

        @Override // com.taobao.android.dinamicx.widget.DXScrollerLayout.ScrollerAdapter
        public void onAfterRenderItemWidgetNode(DXWidgetNode dXWidgetNode, int i, DXScrollerLayout.ScrollerAdapter.ItemViewHolder itemViewHolder) {
            DXRecyclerViewCacheExtension dXRecyclerViewCacheExtension;
            super.onAfterRenderItemWidgetNode(dXWidgetNode, i, itemViewHolder);
            DXScrollerLayout dXScrollerLayout = this.scrollerLayout;
            if ((dXScrollerLayout instanceof DXSliderLayout) && (dXRecyclerViewCacheExtension = ((DXSliderLayout) dXScrollerLayout).dxRecyclerViewCacheExtension) != null) {
                dXRecyclerViewCacheExtension.tryPreRenderAroundCurrentPosition(i);
            }
        }

        @Override // com.taobao.android.dinamicx.widget.utils.DXRecyclerViewCacheExtension.PreRenderStrategy
        public boolean isItemNeedPreRender(int i) {
            DXWidgetNode item = getItem(i);
            return item != null && item.getDXRuntimeContext().getNativeView() == null;
        }

        @Override // com.taobao.android.dinamicx.widget.utils.DXRecyclerViewCacheExtension.PreRenderStrategy
        @Nullable
        public View onCreateCachedView(RecyclerView recyclerView, int i) {
            DXScrollerLayout.ScrollerAdapter.ItemViewHolder itemViewHolder = (DXScrollerLayout.ScrollerAdapter.ItemViewHolder) onCreateViewHolder(recyclerView, getItemViewType(i));
            super.onRenderItemWidgetNode(getItem(i), i, itemViewHolder);
            return itemViewHolder.itemView;
        }
    }

    public void startTimer() {
        DXNativeAutoLoopRecyclerView dXNativeAutoLoopRecyclerView;
        int i;
        if ((getDXRuntimeContext().getNativeView() instanceof DXNativeAutoLoopRecyclerView) && (dXNativeAutoLoopRecyclerView = (DXNativeAutoLoopRecyclerView) getDXRuntimeContext().getNativeView()) != null && this.isInfinite && (i = this.autoScrollInterval) > 0 && this.autoScroll && this.scrollEnabled) {
            dXNativeAutoLoopRecyclerView.setInterval(i);
            dXNativeAutoLoopRecyclerView.setAutoPlay(true);
            if (!this.disablePageSelectAndstartTimeOnPreRender || !isPreRender()) {
                dXNativeAutoLoopRecyclerView.startTimer();
            }
            dXNativeAutoLoopRecyclerView.setTouched(false);
        }
    }

    public void stopTimer() {
        if (getDXRuntimeContext().getNativeView() instanceof DXNativeAutoLoopRecyclerView) {
            DXNativeAutoLoopRecyclerView dXNativeAutoLoopRecyclerView = (DXNativeAutoLoopRecyclerView) getDXRuntimeContext().getNativeView();
            dXNativeAutoLoopRecyclerView.stopTimer();
            dXNativeAutoLoopRecyclerView.setAutoPlay(false);
        }
    }

    public void scrollToPageIndex(int i) {
        if (getDXRuntimeContext().getNativeView() instanceof DXNativeAutoLoopRecyclerView) {
            final DXNativeAutoLoopRecyclerView dXNativeAutoLoopRecyclerView = (DXNativeAutoLoopRecyclerView) getDXRuntimeContext().getNativeView();
            DXSliderLayout dXSliderLayout = (DXSliderLayout) getDXRuntimeContext().getWidgetNode();
            final int iCalculateTargetIndex = calculateTargetIndex(dXSliderLayout, i);
            if (dXSliderLayout.isInfinite) {
                DXRunnableManager.postRunnableAndRunOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXSliderLayout.5
                    @Override // java.lang.Runnable
                    public void run() {
                        dXNativeAutoLoopRecyclerView.scrollToPosition(iCalculateTargetIndex);
                        dXNativeAutoLoopRecyclerView.setCurrentIndex(iCalculateTargetIndex);
                    }
                });
            } else {
                scrollToIndexOnIsNotInfinite(dXNativeAutoLoopRecyclerView, dXSliderLayout, iCalculateTargetIndex);
            }
            DXNativeAutoLoopRecyclerView.OnPageChangeListener onPageChangeListener = dXNativeAutoLoopRecyclerView.getOnPageChangeListener();
            if (this.disablePageSelectAndstartTimeOnPreRender && isPreRender()) {
                return;
            }
            onPageChangeListener.onPageSelected(iCalculateTargetIndex);
        }
    }

    public void smoothScrollToPosition(int i) {
        if (getDXRuntimeContext().getNativeView() instanceof DXNativeAutoLoopRecyclerView) {
            final DXNativeAutoLoopRecyclerView dXNativeAutoLoopRecyclerView = (DXNativeAutoLoopRecyclerView) getDXRuntimeContext().getNativeView();
            final int iCalculateTargetIndex = calculateTargetIndex((DXSliderLayout) getDXRuntimeContext().getWidgetNode(), i);
            DXRunnableManager.postRunnableAndRunOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXSliderLayout.6
                @Override // java.lang.Runnable
                public void run() {
                    dXNativeAutoLoopRecyclerView.smoothScrollToPosition(iCalculateTargetIndex);
                    dXNativeAutoLoopRecyclerView.setCurrentIndex(iCalculateTargetIndex);
                }
            });
            DXNativeAutoLoopRecyclerView.OnPageChangeListener onPageChangeListener = dXNativeAutoLoopRecyclerView.getOnPageChangeListener();
            if (this.disablePageSelectAndstartTimeOnPreRender && isPreRender()) {
                return;
            }
            onPageChangeListener.onPageSelected(iCalculateTargetIndex);
        }
    }

    private int calculateTargetIndex(DXSliderLayout dXSliderLayout, int i) {
        ArrayList<DXWidgetNode> arrayList = dXSliderLayout.itemWidgetNodes;
        int i2 = 0;
        int size = arrayList != null ? arrayList.size() : 0;
        if (!dXSliderLayout.isInfinite || this.enableInfinityEdgeCheck) {
            i2 = i;
        } else if (size != 0) {
            i2 = ((536870911 / size) * size) + i;
        }
        DXRemoteLog.remoteLoge(TAG, TAG, "calculateTargetIndex = " + i2 + ";pageIndex = " + i + ";itemCount = " + size);
        return i2;
    }

    private void scrollToIndexOnIsNotInfinite(final DXNativeAutoLoopRecyclerView dXNativeAutoLoopRecyclerView, DXSliderLayout dXSliderLayout, final int i) {
        this.useDefaultScrollFinite = true;
        if (getOrientation() == 0 && !this.useDefaultScrollFinite) {
            final DXScrollerLayout.ScrollListener scrollListener = (DXScrollerLayout.ScrollListener) dXNativeAutoLoopRecyclerView.getTag(DXScrollerLayout.DX_TAG_HAS_SCROLL_LISTENER);
            dXNativeAutoLoopRecyclerView.needScrollAfterLayout(i * getMeasuredWidth(), 0, dXSliderLayout.contentHorizontalLength, dXSliderLayout.contentVerticalLength);
            scrollListener.sendScrollEvent(dXNativeAutoLoopRecyclerView, new DXSetPageIndexEvent(DX_SLIDER_LAYOUT_ON_SET_PAGE_INDEX));
            DXRunnableManager.postRunnableAndRunOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXSliderLayout.7
                @Override // java.lang.Runnable
                public void run() {
                    scrollListener.sendAnimationMsg(DXMsgConstant.DX_MSG_ACTION_SCROLLING_BINDINGX);
                }
            });
            return;
        }
        DXRunnableManager.postRunnableAndRunOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXSliderLayout.8
            @Override // java.lang.Runnable
            public void run() {
                dXNativeAutoLoopRecyclerView.scrollToPosition(i);
            }
        });
    }

    private boolean isPreRender() {
        return DXConfigCenter.isFixPreRenderJudgment() ? Thread.currentThread() != Looper.getMainLooper().getThread() : getDXRuntimeContext().getRenderType() == 2;
    }

    public boolean isEnablePagingPreRender() {
        return this.enablePreRender;
    }

    public boolean canAutoPlay() {
        return this.isInfinite && this.autoScrollInterval > 0 && this.autoScroll && this.scrollEnabled;
    }
}
