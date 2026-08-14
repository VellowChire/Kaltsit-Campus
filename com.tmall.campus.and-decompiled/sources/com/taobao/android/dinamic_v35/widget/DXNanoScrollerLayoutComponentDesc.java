package com.taobao.android.dinamic_v35.widget;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.collection.LongSparseArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic_v35.AbsComponentDescription;
import com.taobao.android.dinamic_v35.DXWrapperNanoContext;
import com.taobao.android.dinamic_v35.DXWrapperNanoCoordinator;
import com.taobao.android.dinamic_v35.DXWrapperNanoEventEmitter;
import com.taobao.android.dinamic_v35.ICoordinator;
import com.taobao.android.dinamic_v35.NanoEventEmitter;
import com.taobao.android.dinamic_v35.view.DXNanoHorizontalScrollView;
import com.taobao.android.dinamicx.DXEngineContext;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.ItemSize;
import com.taobao.android.dinamicx.expression.event.DXPageChangeEvent;
import com.taobao.android.dinamicx.expression.event.DXScrollEvent;
import com.taobao.android.dinamicx.expression.event.DXViewEvent;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx_smooth_butter.DXConstAttribute;

/* JADX INFO: loaded from: classes6.dex */
public class DXNanoScrollerLayoutComponentDesc extends AbsComponentDescription<DXNanoHorizontalScrollView, DXNanoScrollerLayoutProps> {
    private int getLayoutParamsGravity(int i) {
        switch (i) {
            case 1:
                return 19;
            case 2:
                return 83;
            case 3:
                return 49;
            case 4:
                return 17;
            case 5:
                return 81;
            case 6:
                return 53;
            case 7:
                return 21;
            case 8:
                return 85;
            default:
                return 51;
        }
    }

    @Override // com.taobao.android.dinamic_v35.AbsComponentDescription
    public DXNanoHorizontalScrollView makeView(DXWrapperNanoContext dXWrapperNanoContext) {
        return new DXNanoHorizontalScrollView(dXWrapperNanoContext.getContext());
    }

    @Override // com.taobao.android.dinamic_v35.AbsComponentDescription
    public void updateView(DXWrapperNanoContext dXWrapperNanoContext, DXNanoHorizontalScrollView dXNanoHorizontalScrollView, DXNanoScrollerLayoutProps dXNanoScrollerLayoutProps, DXNanoScrollerLayoutProps dXNanoScrollerLayoutProps2) {
        int i = dXNanoScrollerLayoutProps2.contentOffset;
        if (i > -1 && i != dXNanoScrollerLayoutProps.contentOffset) {
            dXNanoHorizontalScrollView.setContentOffset(i, dXNanoScrollerLayoutProps2.enableSmoothScroll);
        }
        DXScrollerCoordinator dXScrollerCoordinator = (DXScrollerCoordinator) dXWrapperNanoContext.getCoordinator();
        if (!TextUtils.equals(dXNanoScrollerLayoutProps2.indicatorId, dXNanoScrollerLayoutProps.indicatorId)) {
            dXScrollerCoordinator.setIndicatorId(dXNanoScrollerLayoutProps2.indicatorId);
        }
        dXScrollerCoordinator.setShowIndicator(dXNanoScrollerLayoutProps2.showIndicator);
        dXScrollerCoordinator.setOpenScrollerAnimation(dXNanoScrollerLayoutProps2.openScrollerAnimation);
        dXNanoHorizontalScrollView.resetVisibilityStates();
    }

    @Override // com.taobao.android.dinamic_v35.AbsComponentDescription
    public DXNanoScrollerLayoutProps makeProps() {
        return new DXNanoScrollerLayoutProps();
    }

    @Override // com.taobao.android.dinamic_v35.AbsComponentDescription
    public ICoordinator makeCoordinator(DXWrapperNanoContext dXWrapperNanoContext) {
        return new DXScrollerCoordinator(dXWrapperNanoContext);
    }

    @Override // com.taobao.android.dinamic_v35.AbsComponentDescription
    public NanoEventEmitter makeEventEmitter(DXWrapperNanoContext dXWrapperNanoContext) {
        return new DXWrapperNanoEventEmitter(dXWrapperNanoContext);
    }

    @Override // com.taobao.android.dinamic_v35.AbsComponentDescription
    public ViewGroup.LayoutParams generateLayoutParams(DXWidgetNode dXWidgetNode) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dXWidgetNode.getLayoutWidth(), dXWidgetNode.getLayoutHeight());
        layoutParams.leftMargin = dXWidgetNode.getMarginLeft();
        layoutParams.rightMargin = dXWidgetNode.getMarginRight();
        layoutParams.topMargin = dXWidgetNode.getMarginTop();
        layoutParams.bottomMargin = dXWidgetNode.getMarginBottom();
        int layoutGravity = dXWidgetNode.getLayoutGravity();
        if (layoutGravity != 0) {
            layoutParams.gravity = getLayoutParamsGravity(layoutGravity);
        }
        return layoutParams;
    }

    @Override // com.taobao.android.dinamic_v35.AbsComponentDescription
    public boolean updateLayoutParams(ViewGroup.LayoutParams layoutParams, DXWidgetNode dXWidgetNode) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            int layoutParamsGravity = getLayoutParamsGravity(dXWidgetNode.getLayoutGravity());
            if (layoutParams2.width == dXWidgetNode.getLayoutWidth() && layoutParams2.height == dXWidgetNode.getLayoutHeight() && layoutParams2.leftMargin == dXWidgetNode.getMarginLeft() && layoutParams2.rightMargin == dXWidgetNode.getMarginRight() && layoutParams2.topMargin == dXWidgetNode.getMarginTop() && layoutParams2.bottomMargin == dXWidgetNode.getMarginBottom() && layoutParams2.gravity == layoutParamsGravity) {
                return false;
            }
            layoutParams2.leftMargin = dXWidgetNode.getMarginLeft();
            layoutParams2.rightMargin = dXWidgetNode.getMarginRight();
            layoutParams2.topMargin = dXWidgetNode.getMarginTop();
            layoutParams2.bottomMargin = dXWidgetNode.getMarginBottom();
            layoutParams2.width = dXWidgetNode.getLayoutWidth();
            layoutParams2.height = dXWidgetNode.getLayoutHeight();
            layoutParams2.gravity = layoutParamsGravity;
        }
        return true;
    }

    @Override // com.taobao.android.dinamic_v35.AbsComponentDescription
    public void onDisappear(DXWrapperNanoContext dXWrapperNanoContext) {
        ((DXScrollerCoordinator) dXWrapperNanoContext.getCoordinator()).onDisappear(dXWrapperNanoContext);
    }

    @Override // com.taobao.android.dinamic_v35.AbsComponentDescription
    public void onAppear(DXWrapperNanoContext dXWrapperNanoContext) {
        ((DXScrollerCoordinator) dXWrapperNanoContext.getCoordinator()).onAppear(dXWrapperNanoContext);
    }

    public static class DXScrollerCoordinator extends DXWrapperNanoCoordinator {
        public static final long DX_SCROLL_LAYOUT_BASE_ON_PAGE_APPEAR = -8975334121118753601L;
        public static final long DX_SCROLL_LAYOUT_BASE_ON_PAGE_DISAPPEAR = -5201408949358043646L;
        public static final long DX_SCROLL_LAYOUT_BASE_ON_SCROLL = 5288751146867425108L;
        public static final long DX_SCROLL_LAYOUT_BASE_ON_SCROLL_BEGIN = 9144262755562405950L;
        public static final long DX_SCROLL_LAYOUT_BASE_ON_SCROLL_END = 2691126191158604142L;
        public static final long DX_SLIDER_LAYOUT_ON_PAGE_CHANGE = -8975195222378757716L;
        private final ItemSize contentSize;
        private final DXPageChangeEvent dxPageChangeEvent;
        private DXEngineContext engineContext;
        private final DXWrapperNanoEventEmitter eventEmitter;
        private DXWidgetNode indicatorWidgetNode;
        private JSONObject msg;
        private boolean openScrollerAnimation;
        private JSONObject params;
        private DXRootView rootView;
        private final DXScrollEvent scrollEventOnScroll;
        private final DXScrollEvent scrollEventOnScrollBegin;
        private final DXScrollEvent scrollEventOnScrollEnd;
        private final ItemSize scrollerSize;
        private final DXViewEvent viewEventOnPageAppear;
        private final DXViewEvent viewEventOnPageDisappear;

        public DXScrollerCoordinator(DXWrapperNanoContext dXWrapperNanoContext) {
            super(dXWrapperNanoContext);
            this.dxPageChangeEvent = new DXPageChangeEvent(-8975195222378757716L);
            this.scrollEventOnScroll = new DXScrollEvent(5288751146867425108L);
            this.scrollEventOnScrollBegin = new DXScrollEvent(9144262755562405950L);
            this.scrollEventOnScrollEnd = new DXScrollEvent(2691126191158604142L);
            this.viewEventOnPageAppear = new DXViewEvent(-8975334121118753601L);
            this.viewEventOnPageDisappear = new DXViewEvent(-5201408949358043646L);
            this.scrollerSize = new ItemSize();
            this.contentSize = new ItemSize();
            this.eventEmitter = (DXWrapperNanoEventEmitter) dXWrapperNanoContext.getEventEmitter();
        }

        @Override // com.taobao.android.dinamic_v35.DXWrapperNanoCoordinator
        public void listenForEvents() {
            DXNanoHorizontalScrollView dXNanoHorizontalScrollView = (DXNanoHorizontalScrollView) this.nanoContext.getView();
            dXNanoHorizontalScrollView.setOnLayoutListener(new DXNanoHorizontalScrollView.OnLayoutListener() { // from class: com.taobao.android.dinamic_v35.widget.DXNanoScrollerLayoutComponentDesc.DXScrollerCoordinator.1
                @Override // com.taobao.android.dinamic_v35.view.DXNanoHorizontalScrollView.OnLayoutListener
                public void onLayout(View view, int i, int i2, int i3, int i4) {
                    DXScrollerCoordinator.this.onLayout(view);
                }
            });
            dXNanoHorizontalScrollView.setOnVisibilityChangeListener(new DXNanoHorizontalScrollView.OnVisibilityChangeListener() { // from class: com.taobao.android.dinamic_v35.widget.DXNanoScrollerLayoutComponentDesc.DXScrollerCoordinator.2
                @Override // com.taobao.android.dinamic_v35.view.DXNanoHorizontalScrollView.OnVisibilityChangeListener
                public void onVisible(View view, int i) {
                    DXScrollerCoordinator.this.onPageAppear(view);
                }

                @Override // com.taobao.android.dinamic_v35.view.DXNanoHorizontalScrollView.OnVisibilityChangeListener
                public void onInvisible(View view, int i) {
                    DXScrollerCoordinator.this.onPageDisappear(view);
                }
            });
        }

        public void onDisappear(DXWrapperNanoContext dXWrapperNanoContext) {
            DXNanoHorizontalScrollView dXNanoHorizontalScrollView = (DXNanoHorizontalScrollView) dXWrapperNanoContext.getView();
            boolean[] childVisibilityStates = dXNanoHorizontalScrollView.getChildVisibilityStates();
            if (childVisibilityStates == null) {
                return;
            }
            for (int i = 0; i < childVisibilityStates.length; i++) {
                if (childVisibilityStates[i]) {
                    onPageDisappear(dXNanoHorizontalScrollView.getRealChildAt(i));
                }
            }
        }

        public void onPageAppear(View view) {
            DXWidgetNode dXWidgetNode = (DXWidgetNode) view.getTag(DXWidgetNode.TAG_WIDGET_NODE);
            if (dXWidgetNode != null) {
                this.viewEventOnPageAppear.setItemIndex(dXWidgetNode.getDXRuntimeContext().getSubdataIndex());
                dXWidgetNode.sendBroadcastEvent(this.viewEventOnPageAppear);
                this.eventEmitter.emit(this.viewEventOnPageAppear);
            }
        }

        public void onPageDisappear(View view) {
            DXWidgetNode dXWidgetNode = (DXWidgetNode) view.getTag(DXWidgetNode.TAG_WIDGET_NODE);
            if (dXWidgetNode != null) {
                this.viewEventOnPageDisappear.setItemIndex(dXWidgetNode.getDXRuntimeContext().getSubdataIndex());
                dXWidgetNode.sendBroadcastEvent(this.viewEventOnPageDisappear);
                this.eventEmitter.emit(this.viewEventOnPageDisappear);
            }
        }

        public void onAppear(DXWrapperNanoContext dXWrapperNanoContext) {
            DXNanoHorizontalScrollView dXNanoHorizontalScrollView = (DXNanoHorizontalScrollView) dXWrapperNanoContext.getView();
            boolean[] childVisibilityStates = dXNanoHorizontalScrollView.getChildVisibilityStates();
            if (childVisibilityStates == null) {
                return;
            }
            for (int i = 0; i < childVisibilityStates.length; i++) {
                if (childVisibilityStates[i]) {
                    onPageAppear(dXNanoHorizontalScrollView.getRealChildAt(i));
                }
            }
        }

        public void onLayout(View view) {
            DXNanoHorizontalScrollView dXNanoHorizontalScrollView = (DXNanoHorizontalScrollView) view;
            this.contentSize.width = dXNanoHorizontalScrollView.getContainerWidth();
            this.contentSize.height = dXNanoHorizontalScrollView.getContainerHeight();
            this.scrollEventOnScroll.setContentSize(this.contentSize);
            this.scrollerSize.width = dXNanoHorizontalScrollView.getWidth();
            this.scrollerSize.height = dXNanoHorizontalScrollView.getHeight();
            this.scrollEventOnScroll.setScrollerSize(this.scrollerSize);
        }

        public void sendAnimationMsg(String str) {
            DXRootView dXRootView;
            DXNanoHorizontalScrollView dXNanoHorizontalScrollView = (DXNanoHorizontalScrollView) this.nanoContext.getView();
            if (this.openScrollerAnimation) {
                this.params.put("offsetX", (Object) Float.valueOf(dXNanoHorizontalScrollView.getX()));
                this.params.put("offsetY", (Object) 0);
                this.params.put("action", (Object) str);
                this.params.put(DXMsgConstant.DX_MSG_SOURCE_ID, (Object) this.nanoContext.getWidgetNode().getUserId());
                DXEngineContext dXEngineContext = this.engineContext;
                if (dXEngineContext == null || (dXRootView = this.rootView) == null) {
                    return;
                }
                dXEngineContext.postMessage(dXRootView, this.msg);
            }
        }

        private DXWidgetNode findIndicator(String str) {
            DXWidgetNode widgetNode;
            DXWidgetNode parentWidget;
            DXConstAttribute dXConstAttribute;
            if (str == null || (widgetNode = this.nanoContext.getWidgetNode()) == null || (parentWidget = widgetNode.getParentWidget()) == null) {
                return null;
            }
            for (DXWidgetNode dXWidgetNode : parentWidget.getChildren()) {
                LongSparseArray<DXConstAttribute> constAttributeMap = dXWidgetNode.getConstAttributeMap();
                if (constAttributeMap != null && (dXConstAttribute = constAttributeMap.get(DXHashConstant.DX_VIEW_USERID)) != null && str.equals(dXConstAttribute.stringValue)) {
                    return dXWidgetNode;
                }
            }
            return null;
        }

        public void setOpenScrollerAnimation(boolean z) {
            this.openScrollerAnimation = z;
            if (z) {
                JSONObject jSONObject = new JSONObject();
                this.msg = jSONObject;
                jSONObject.put("type", (Object) DXMsgConstant.DX_MSG_TYPE_BNDX);
                JSONObject jSONObject2 = new JSONObject();
                this.params = jSONObject2;
                this.msg.put("params", (Object) jSONObject2);
                this.params.put(DXMsgConstant.DX_MSG_WIDGET, (Object) this.nanoContext.getWidgetNode());
                DXRuntimeContext dXRuntimeContext = this.nanoContext.getWidgetNode().getDXRuntimeContext();
                if (dXRuntimeContext != null) {
                    this.engineContext = dXRuntimeContext.getEngineContext();
                    this.rootView = dXRuntimeContext.getRootView();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void sendScrollEvent(DXScrollEvent dXScrollEvent, int i, int i2) {
            dXScrollEvent.setOffsetX(i);
            dXScrollEvent.setOffsetY(i2);
            DXWidgetNode dXWidgetNode = this.indicatorWidgetNode;
            if (dXWidgetNode != null) {
                dXWidgetNode.postEvent(dXScrollEvent);
            }
            this.eventEmitter.emit(dXScrollEvent);
        }

        public void setIndicatorId(String str) {
            if (this.indicatorWidgetNode != null || str == null || this.nanoContext.getWidgetNode() == null) {
                return;
            }
            this.indicatorWidgetNode = findIndicator(str);
        }

        public void setShowIndicator(boolean z) {
            DXWidgetNode dXWidgetNode = this.indicatorWidgetNode;
            if (dXWidgetNode != null) {
                if (z) {
                    dXWidgetNode.setRealVisibility(0);
                } else {
                    dXWidgetNode.setRealVisibility(2);
                }
            }
        }

        @Override // com.taobao.android.dinamic_v35.DXWrapperNanoCoordinator
        public void listenForEvent(long j) {
            DXNanoHorizontalScrollView dXNanoHorizontalScrollView = (DXNanoHorizontalScrollView) this.nanoContext.getView();
            if (j == -8975195222378757716L) {
                dXNanoHorizontalScrollView.setOnPageChangeListener(new DXNanoHorizontalScrollView.OnPageChangeListener() { // from class: com.taobao.android.dinamic_v35.widget.DXNanoScrollerLayoutComponentDesc.DXScrollerCoordinator.3
                    @Override // com.taobao.android.dinamic_v35.view.DXNanoHorizontalScrollView.OnPageChangeListener
                    public void onPageSelected(int i) {
                        DXScrollerCoordinator.this.dxPageChangeEvent.setPageIndex(i);
                        DXScrollerCoordinator.this.eventEmitter.emit(DXScrollerCoordinator.this.dxPageChangeEvent);
                    }
                });
                return;
            }
            if (j == 5288751146867425108L) {
                dXNanoHorizontalScrollView.setOnScrollChangeListener(new DXNanoHorizontalScrollView.OnScrollChangeListener() { // from class: com.taobao.android.dinamic_v35.widget.DXNanoScrollerLayoutComponentDesc.DXScrollerCoordinator.4
                    @Override // com.taobao.android.dinamic_v35.view.DXNanoHorizontalScrollView.OnScrollChangeListener
                    public void onScrollChange(int i, int i2, int i3, int i4) {
                        DXScrollerCoordinator dXScrollerCoordinator = DXScrollerCoordinator.this;
                        dXScrollerCoordinator.sendScrollEvent(dXScrollerCoordinator.scrollEventOnScroll, i, i2);
                        DXScrollerCoordinator.this.sendAnimationMsg(DXMsgConstant.DX_MSG_ACTION_SCROLLING_BINDINGX);
                    }
                });
            } else if (j == 9144262755562405950L || j == 2691126191158604142L) {
                dXNanoHorizontalScrollView.setOnStateChangeListener(new DXNanoHorizontalScrollView.OnScrollStateChangeListener() { // from class: com.taobao.android.dinamic_v35.widget.DXNanoScrollerLayoutComponentDesc.DXScrollerCoordinator.5
                    @Override // com.taobao.android.dinamic_v35.view.DXNanoHorizontalScrollView.OnScrollStateChangeListener
                    public void onStateChanged(int i) {
                        DXNanoHorizontalScrollView dXNanoHorizontalScrollView2 = (DXNanoHorizontalScrollView) ((DXWrapperNanoCoordinator) DXScrollerCoordinator.this).nanoContext.getView();
                        if (i == 0) {
                            DXScrollerCoordinator.this.scrollEventOnScrollEnd.setOffsetX(dXNanoHorizontalScrollView2.getScrollX());
                            DXScrollerCoordinator.this.scrollEventOnScrollEnd.setOffsetY(0);
                            DXScrollerCoordinator dXScrollerCoordinator = DXScrollerCoordinator.this;
                            dXScrollerCoordinator.sendScrollEvent(dXScrollerCoordinator.scrollEventOnScrollEnd, dXNanoHorizontalScrollView2.getScrollX(), 0);
                            DXScrollerCoordinator.this.sendAnimationMsg(DXMsgConstant.DX_MSG_ACTION_SCROLL_END_BINDINGX);
                            return;
                        }
                        if (i != 1) {
                            return;
                        }
                        DXScrollerCoordinator.this.scrollEventOnScrollBegin.setOffsetX(dXNanoHorizontalScrollView2.getScrollX());
                        DXScrollerCoordinator.this.scrollEventOnScrollBegin.setOffsetY(0);
                        DXScrollerCoordinator dXScrollerCoordinator2 = DXScrollerCoordinator.this;
                        dXScrollerCoordinator2.sendScrollEvent(dXScrollerCoordinator2.scrollEventOnScrollBegin, dXNanoHorizontalScrollView2.getScrollX(), 0);
                        DXScrollerCoordinator.this.sendAnimationMsg(DXMsgConstant.DX_MSG_ACTION_SCROLL_BEGIN_BINDINGX);
                    }
                });
            }
        }
    }
}
