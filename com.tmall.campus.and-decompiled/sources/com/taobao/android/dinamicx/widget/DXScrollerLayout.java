package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.DXEngineContext;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DXSimpleRenderPipeline;
import com.taobao.android.dinamicx.ItemSize;
import com.taobao.android.dinamicx.expression.event.DXScrollEvent;
import com.taobao.android.dinamicx.expression.event.DXViewEvent;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.videoc.core.IDXVideoController;
import com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener;
import com.taobao.android.dinamicx.view.DXLinearLayoutManager;
import com.taobao.android.dinamicx.view.DXNativeFrameLayout;
import com.taobao.android.dinamicx.view.DXNativeRecyclerView;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXScrollerLayout extends DXScrollLayoutBase {
    public static final long DXSCROLLERLAYOUT_ANDROIDFIXSCROLLVERTICALCONFLICT = 3042866685285795334L;
    public static final long DXSCROLLERLAYOUT_DISABLECONTENTOFFSETRESET = -7541569833091285454L;
    public static final long DXSCROLLERLAYOUT_ENABLESMOOTHSCROLL = 7492731803194590965L;
    public static final long DXSCROLLERLAYOUT_IGNOREREPEATRENDER = -1510047720479239593L;
    public static final long DXSCROLLERLAYOUT_NESTEDSCROLLINGENABLED = 601161579145018097L;
    public static final long DXSCROLLERLAYOUT_OPENSCROLLERANIMATION = -7123870390816445523L;
    public static final long DXSCROLLERLAYOUT_VELOCITYSPEED = -8777566321444773011L;
    public static final long DX_SCROLLER_LAYOUT = 5192418215958133202L;
    public static final long DX_SCROLLER_LAYOUT_CONTENT_OFFSET = 1750803361827314031L;
    public static final long DX_SCROLLER_LAYOUT_ITEM_PREFETCH = 3722067687195294700L;
    public static final int DX_TAG_HAS_SCROLL_LISTENER = C19660R.id.dx_recycler_view_has_scroll_listener;
    private IDXVideoController<?, IDXVideoListener> dxVideoController;
    private boolean itemPrefetch = true;
    protected int contentOffset = -1;
    private boolean openScrollerAnimation = false;
    private boolean ignoreRepeatRender = false;
    private boolean androidFixScrollVerticalConflict = false;
    private boolean disableContentOffsetReset = false;
    private double velocitySpeed = -1.0d;
    private int nestedScrollingEnabled = -1;
    private boolean enableSmoothScroll = false;
    boolean hasResetScrollerListener = false;
    boolean needCheck = false;

    public int getContentOffset() {
        return this.contentOffset;
    }

    public void setContentOffset(int i) {
        this.contentOffset = i;
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener
    public void onCanPlay(@NonNull IDXVideoController<?, IDXVideoListener> iDXVideoController, @NonNull String str) {
        this.dxVideoController = iDXVideoController;
        triggerVideoPlayControl();
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener
    public void onShouldStop(@NonNull IDXVideoController<?, IDXVideoListener> iDXVideoController, @NonNull String str) {
        this.dxVideoController = null;
        stopVideoPlayControl();
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.videoc.core.listener.IDXVideoContainerListener
    public void onDidFinishPlayingLastItem(int i, boolean z, @NonNull String str, Map<String, Object> map) {
        IDXVideoController<?, IDXVideoListener> iDXVideoController = this.dxVideoController;
        if (iDXVideoController != null) {
            iDXVideoController.playNextVideo(this, str);
        }
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXScrollerLayout();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXScrollerLayout();
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof DXScrollerLayout) {
            DXScrollerLayout dXScrollerLayout = (DXScrollerLayout) dXWidgetNode;
            this.contentOffset = dXScrollerLayout.contentOffset;
            this.itemPrefetch = dXScrollerLayout.itemPrefetch;
            this.openScrollerAnimation = dXScrollerLayout.openScrollerAnimation;
            this.ignoreRepeatRender = dXScrollerLayout.ignoreRepeatRender;
            this.disableContentOffsetReset = dXScrollerLayout.disableContentOffsetReset;
            this.androidFixScrollVerticalConflict = dXScrollerLayout.androidFixScrollVerticalConflict;
            this.velocitySpeed = dXScrollerLayout.velocitySpeed;
            this.nestedScrollingEnabled = dXScrollerLayout.nestedScrollingEnabled;
            this.hasResetScrollerListener = dXScrollerLayout.hasResetScrollerListener;
            this.needCheck = dXScrollerLayout.needCheck;
            this.enableSmoothScroll = dXScrollerLayout.enableSmoothScroll;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == 1750803361827314031L) {
            this.contentOffset = i;
            return;
        }
        if (j == DX_SCROLLER_LAYOUT_ITEM_PREFETCH) {
            this.itemPrefetch = i != 0;
            return;
        }
        if (j == -7123870390816445523L) {
            this.openScrollerAnimation = i == 1;
            return;
        }
        if (j == DXSCROLLERLAYOUT_IGNOREREPEATRENDER) {
            this.ignoreRepeatRender = i != 0;
            return;
        }
        if (j == DXSCROLLERLAYOUT_DISABLECONTENTOFFSETRESET) {
            this.disableContentOffsetReset = i == 1;
            return;
        }
        if (j == DXSCROLLERLAYOUT_ANDROIDFIXSCROLLVERTICALCONFLICT) {
            this.androidFixScrollVerticalConflict = i == 1;
            return;
        }
        if (j == DXSCROLLERLAYOUT_NESTEDSCROLLINGENABLED) {
            this.nestedScrollingEnabled = i;
        } else if (j == 7492731803194590965L) {
            this.enableSmoothScroll = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        DXNativeRecyclerView dXNativeRecyclerView = new DXNativeRecyclerView(context);
        closeDefaultAnimator(dXNativeRecyclerView);
        dXNativeRecyclerView.setEnableSmoothScroll(this.enableSmoothScroll);
        return dXNativeRecyclerView;
    }

    public void closeDefaultAnimator(RecyclerView recyclerView) {
        try {
            recyclerView.getItemAnimator().setAddDuration(0L);
            recyclerView.getItemAnimator().setChangeDuration(0L);
            recyclerView.getItemAnimator().setMoveDuration(0L);
            recyclerView.getItemAnimator().setRemoveDuration(0L);
            ((SimpleItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        } catch (Throwable unused) {
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.IDXNodePropProvider
    public Object getNodePropByKey(String str) {
        if ("contentOffset".equals(str)) {
            return Integer.valueOf(this.contentOffset);
        }
        return super.getNodePropByKey(str);
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        DXScrollerLayout dXScrollerLayout;
        super.onRenderView(context, view);
        this.needCheck = true;
        if ((view instanceof RecyclerView) && (dXScrollerLayout = (DXScrollerLayout) getDXRuntimeContext().getWidgetNode()) != null) {
            DXNativeRecyclerView dXNativeRecyclerView = (DXNativeRecyclerView) view;
            setLayoutManager(context, dXScrollerLayout, dXNativeRecyclerView);
            int i = dXScrollerLayout.contentOffset;
            if (i > -1) {
                if (getOrientation() == 1) {
                    dXNativeRecyclerView.needScrollAfterLayout(0, i, dXScrollerLayout.contentHorizontalLength, dXScrollerLayout.contentVerticalLength);
                } else {
                    dXNativeRecyclerView.needScrollAfterLayout(i, 0, dXScrollerLayout.contentHorizontalLength, dXScrollerLayout.contentVerticalLength);
                }
            }
            dXNativeRecyclerView.setNeedFixScrollConflict(this.androidFixScrollVerticalConflict ? 1 : 0);
            setAdapter(dXScrollerLayout, dXNativeRecyclerView, context);
            setScrollListener(dXScrollerLayout, dXNativeRecyclerView);
            double d = this.velocitySpeed;
            if (d > 0.0d) {
                dXNativeRecyclerView.setVelocitySpeed(d);
            }
            int i2 = this.nestedScrollingEnabled;
            if (i2 >= 0) {
                boolean z = i2 == 1;
                if (z != dXNativeRecyclerView.isNestedScrollingEnabled()) {
                    dXNativeRecyclerView.setNestedScrollingEnabled(z);
                }
            }
        }
    }

    public void setLayoutManager(Context context, DXScrollerLayout dXScrollerLayout, RecyclerView recyclerView) {
        DXLinearLayoutManager dXLinearLayoutManagerNewLinearLayoutManager = (DXLinearLayoutManager) recyclerView.getLayoutManager();
        if (dXLinearLayoutManagerNewLinearLayoutManager == null) {
            dXLinearLayoutManagerNewLinearLayoutManager = newLinearLayoutManager(context);
            recyclerView.setLayoutManager(dXLinearLayoutManagerNewLinearLayoutManager);
        }
        if (getOrientation() == 1) {
            dXLinearLayoutManagerNewLinearLayoutManager.setOrientation(1);
        } else {
            dXLinearLayoutManagerNewLinearLayoutManager.setOrientation(0);
        }
        dXLinearLayoutManagerNewLinearLayoutManager.setItemPrefetchEnabled(dXScrollerLayout.itemPrefetch);
        dXLinearLayoutManagerNewLinearLayoutManager.setScrollEnabled(dXScrollerLayout.scrollEnabled);
    }

    @NonNull
    public DXLinearLayoutManager newLinearLayoutManager(Context context) {
        return new DXLinearLayoutManager(context);
    }

    public void setScrollListener(DXScrollerLayout dXScrollerLayout, RecyclerView recyclerView) {
        int i = DX_TAG_HAS_SCROLL_LISTENER;
        ScrollListener scrollListener = (ScrollListener) recyclerView.getTag(i);
        if (scrollListener == null) {
            ScrollListener scrollListenerNewScrollListener = newScrollListener();
            scrollListenerNewScrollListener.setScrollerLayout(dXScrollerLayout, recyclerView);
            recyclerView.addOnScrollListener(scrollListenerNewScrollListener);
            recyclerView.setTag(i, scrollListenerNewScrollListener);
            scrollListenerNewScrollListener.fireScrollEventWithInit(recyclerView);
            scrollListenerNewScrollListener.initAnimation();
            return;
        }
        scrollListener.setScrollerLayout(dXScrollerLayout, recyclerView);
        scrollListener.fireScrollEventWithInit(recyclerView);
        scrollListener.initAnimation();
    }

    public void resetScrollerListener() {
        View nativeView = getDXRuntimeContext().getNativeView();
        if (nativeView != null && (nativeView.getTag(DX_TAG_HAS_SCROLL_LISTENER) instanceof ScrollListener)) {
            this.hasResetScrollerListener = true;
        }
    }

    public ScrollListener newScrollListener() {
        return new ScrollListener();
    }

    public void setAdapter(DXScrollerLayout dXScrollerLayout, RecyclerView recyclerView, Context context) {
        ScrollerAdapter scrollerAdapter = (ScrollerAdapter) recyclerView.getAdapter();
        if (scrollerAdapter == null) {
            ScrollerAdapter scrollerAdapter2 = new ScrollerAdapter(context, dXScrollerLayout);
            scrollerAdapter2.setHasStableIds(true);
            scrollerAdapter2.setDataSource(dXScrollerLayout.itemWidgetNodes);
            recyclerView.setAdapter(scrollerAdapter2);
            return;
        }
        scrollerAdapter.setDataSource(dXScrollerLayout.itemWidgetNodes);
        scrollerAdapter.setScrollerLayout(dXScrollerLayout);
        if (!this.disableContentOffsetReset && this.contentOffset <= -1) {
            ((DXNativeRecyclerView) recyclerView).needScrollAfterLayout(0, 0, dXScrollerLayout.contentHorizontalLength, dXScrollerLayout.contentVerticalLength);
        }
        scrollerAdapter.notifyDataSetChanged();
    }

    public static class ScrollerAdapter extends RecyclerView.Adapter {
        protected Context context;
        protected DXScrollerLayout scrollerLayout;
        private DXSimpleRenderPipeline simpleRenderPipeline;
        protected ArrayList<DXWidgetNode> dataSource = new ArrayList<>();
        private boolean needSetLayoutParams = true;
        private DXViewEvent appearViewEvent = new DXViewEvent(-8975334121118753601L);
        private DXViewEvent disAppearViewEvent = new DXViewEvent(-5201408949358043646L);

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i) {
            return i;
        }

        public boolean isNeedSetLayoutParams() {
            return this.needSetLayoutParams;
        }

        public void setNeedSetLayoutParams(boolean z) {
            this.needSetLayoutParams = z;
        }

        public ScrollerAdapter(Context context, DXScrollerLayout dXScrollerLayout) {
            this.simpleRenderPipeline = dXScrollerLayout.pipeline;
            this.context = context;
            this.scrollerLayout = dXScrollerLayout;
        }

        public void setDataSource(ArrayList<DXWidgetNode> arrayList) {
            this.dataSource = arrayList;
        }

        public void setScrollerLayout(DXScrollerLayout dXScrollerLayout) {
            this.scrollerLayout = dXScrollerLayout;
            this.simpleRenderPipeline = dXScrollerLayout.pipeline;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new ItemViewHolder(onCreateView(viewGroup, i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            onBindViewHolderInternal(viewHolder, i);
        }

        public void onBindViewHolderInternal(RecyclerView.ViewHolder viewHolder, int i) {
            DXWidgetNode item = getItem(i);
            ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
            if (item.isViewMatrixChanged() || !onBeforeRenderItemWidgetNode(item, i, itemViewHolder)) {
                onRenderItemWidgetNode(item, i, itemViewHolder);
                onAfterRenderItemWidgetNode(item, i, itemViewHolder);
                item.setViewMatrixChanged(false);
            }
        }

        public View onCreateView(ViewGroup viewGroup, int i) {
            DXSimpleRenderPipeline dXSimpleRenderPipeline = this.simpleRenderPipeline;
            if (dXSimpleRenderPipeline == null) {
                return new DXNativeFrameLayout(this.context);
            }
            return dXSimpleRenderPipeline.createDefaultRootView(this.context);
        }

        public boolean onBeforeRenderItemWidgetNode(DXWidgetNode dXWidgetNode, int i, ItemViewHolder itemViewHolder) {
            this.scrollerLayout.removeAppearWidget(itemViewHolder.itemWidgetNode);
            if (this.needSetLayoutParams) {
                ViewGroup.LayoutParams layoutParams = itemViewHolder.itemView.getLayoutParams();
                if (layoutParams instanceof RecyclerView.LayoutParams) {
                    setRecyclerViewParams(i, (RecyclerView.LayoutParams) layoutParams);
                } else {
                    RecyclerView.LayoutParams layoutParams2 = new RecyclerView.LayoutParams(this.scrollerLayout.getMeasuredWidth(), this.scrollerLayout.getMeasuredHeight());
                    itemViewHolder.itemView.setLayoutParams(layoutParams2);
                    setRecyclerViewParams(i, layoutParams2);
                }
            }
            if (itemViewHolder.itemWidgetNode != dXWidgetNode || this.scrollerLayout.ignoreRepeatRender) {
                return false;
            }
            this.appearViewEvent.setItemIndex(i);
            if (dXWidgetNode.getBindingXExecutingMap() != null) {
                dXWidgetNode.getBindingXExecutingMap().clear();
            }
            dXWidgetNode.sendBroadcastEvent(this.appearViewEvent);
            this.scrollerLayout.postEvent(this.appearViewEvent);
            this.scrollerLayout.addAppearWidget(dXWidgetNode);
            return true;
        }

        public void onRenderItemWidgetNode(DXWidgetNode dXWidgetNode, int i, ItemViewHolder itemViewHolder) {
            DXRuntimeContext dXRuntimeContextCloneDxRuntimeContextResetError = cloneDxRuntimeContextResetError(dXWidgetNode);
            this.simpleRenderPipeline.renderWidgetNode(dXWidgetNode, null, itemViewHolder.itemView, dXRuntimeContextCloneDxRuntimeContextResetError, 2, 9, this.scrollerLayout.getOldWidthMeasureSpec(), this.scrollerLayout.getOldHeightMeasureSpec(), i);
            if (dXRuntimeContextCloneDxRuntimeContextResetError.hasError()) {
                DXAppMonitor.trackerError(dXRuntimeContextCloneDxRuntimeContextResetError.getDxError(), true);
            }
        }

        public void onAfterRenderItemWidgetNode(DXWidgetNode dXWidgetNode, int i, ItemViewHolder itemViewHolder) {
            itemViewHolder.itemWidgetNode = dXWidgetNode;
            this.appearViewEvent.setItemIndex(i);
            if (dXWidgetNode.getBindingXExecutingMap() != null) {
                dXWidgetNode.getBindingXExecutingMap().clear();
            }
            dXWidgetNode.sendBroadcastEvent(this.appearViewEvent);
            this.scrollerLayout.postEvent(this.appearViewEvent);
            this.scrollerLayout.addAppearWidget(dXWidgetNode);
        }

        @NonNull
        private DXRuntimeContext cloneDxRuntimeContextResetError(DXWidgetNode dXWidgetNode) {
            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXWidgetNode.getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
            DXError dXError = new DXError(dXRuntimeContextCloneWithWidgetNode.getBizType());
            dXError.dxTemplateItem = dXRuntimeContextCloneWithWidgetNode.getDxTemplateItem();
            dXRuntimeContextCloneWithWidgetNode.setDxError(dXError);
            return dXRuntimeContextCloneWithWidgetNode;
        }

        private void setRecyclerViewParams(int i, RecyclerView.LayoutParams layoutParams) {
            if (this.scrollerLayout.getOrientation() == 0) {
                if (i == 0) {
                    layoutParams.setMargins(this.scrollerLayout.getPaddingLeft(), this.scrollerLayout.getPaddingTop(), 0, this.scrollerLayout.getPaddingBottom());
                    return;
                } else if (i == this.dataSource.size() - 1) {
                    layoutParams.setMargins(0, this.scrollerLayout.getPaddingTop(), this.scrollerLayout.getPaddingRight(), this.scrollerLayout.getPaddingBottom());
                    return;
                } else {
                    layoutParams.setMargins(0, this.scrollerLayout.getPaddingTop(), 0, this.scrollerLayout.getPaddingBottom());
                    return;
                }
            }
            if (i == 0) {
                layoutParams.setMargins(this.scrollerLayout.getPaddingLeft(), this.scrollerLayout.getPaddingTop(), this.scrollerLayout.getPaddingRight(), 0);
            } else if (i == this.dataSource.size() - 1) {
                layoutParams.setMargins(this.scrollerLayout.getPaddingLeft(), 0, this.scrollerLayout.getPaddingRight(), this.scrollerLayout.getPaddingBottom());
            } else {
                layoutParams.setMargins(this.scrollerLayout.getPaddingLeft(), 0, this.scrollerLayout.getPaddingRight(), 0);
            }
        }

        public DXWidgetNode getItem(int i) {
            return this.dataSource.get(i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            ArrayList<DXWidgetNode> arrayList = this.dataSource;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
            this.disAppearViewEvent.setItemIndex(viewHolder.getAdapterPosition());
            this.scrollerLayout.postEvent(this.disAppearViewEvent);
            ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
            DXWidgetNode dXWidgetNode = itemViewHolder.itemWidgetNode;
            if (dXWidgetNode != null) {
                dXWidgetNode.sendBroadcastEvent(this.disAppearViewEvent);
                this.scrollerLayout.removeAppearWidget(itemViewHolder.itemWidgetNode);
            }
        }

        public static class ItemViewHolder extends RecyclerView.ViewHolder {
            public DXWidgetNode itemWidgetNode;

            public ItemViewHolder(View view) {
                super(view);
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetDoubleAttribute(long j, double d) {
        super.onSetDoubleAttribute(j, d);
        if (j == DXSCROLLERLAYOUT_VELOCITYSPEED) {
            this.velocitySpeed = d;
        }
    }

    public static class ScrollListener extends RecyclerView.OnScrollListener {
        private DXEngineContext engineContext;
        private JSONObject msg;
        protected int offsetX;
        protected int offsetY;
        private JSONObject params;
        DXRootView rootView;
        private DXScrollerLayout scrollerLayout;
        protected DXScrollEvent scrollEventOnScroll = new DXScrollEvent(5288751146867425108L);
        private DXScrollEvent scrollEventOnScrollBegin = new DXScrollEvent(9144262755562405950L);
        private DXScrollEvent scrollEventOnScrollEnd = new DXScrollEvent(2691126191158604142L);
        private ItemSize scrollerSize = new ItemSize();
        private ItemSize contentSize = new ItemSize();

        /* JADX INFO: Access modifiers changed from: private */
        public void initAnimation() {
            if (this.scrollerLayout.openScrollerAnimation) {
                JSONObject jSONObject = new JSONObject();
                this.msg = jSONObject;
                jSONObject.put("type", (Object) DXMsgConstant.DX_MSG_TYPE_BNDX);
                JSONObject jSONObject2 = new JSONObject();
                this.params = jSONObject2;
                this.msg.put("params", (Object) jSONObject2);
                this.params.put(DXMsgConstant.DX_MSG_WIDGET, (Object) this.scrollerLayout);
                this.rootView = this.scrollerLayout.getDXRuntimeContext().getRootView();
                this.engineContext = this.scrollerLayout.getDXRuntimeContext().getEngineContext();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            ArrayList<DXWidgetNode> arrayList;
            this.offsetX += i;
            this.offsetY += i2;
            DXScrollerLayout dXScrollerLayout = this.scrollerLayout;
            if (dXScrollerLayout.needCheck && dXScrollerLayout.hasResetScrollerListener && (arrayList = dXScrollerLayout.itemWidgetNodes) != null && arrayList.size() >= 1 && this.offsetX >= this.scrollerLayout.itemWidgetNodes.get(0).getMeasuredWidth()) {
                this.offsetX = i;
            }
            DXScrollerLayout dXScrollerLayout2 = this.scrollerLayout;
            dXScrollerLayout2.needCheck = false;
            dXScrollerLayout2.hasResetScrollerListener = false;
            sendScrollEvent(recyclerView, this.scrollEventOnScroll);
            sendAnimationMsg(DXMsgConstant.DX_MSG_ACTION_SCROLLING_BINDINGX);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (i == 1) {
                sendScrollEvent(recyclerView, this.scrollEventOnScrollBegin);
                sendAnimationMsg(DXMsgConstant.DX_MSG_ACTION_SCROLL_BEGIN_BINDINGX);
            } else if (i == 0) {
                sendScrollEvent(recyclerView, this.scrollEventOnScrollEnd);
                sendAnimationMsg(DXMsgConstant.DX_MSG_ACTION_SCROLL_END_BINDINGX);
            }
        }

        public void fireScrollEventWithInit(RecyclerView recyclerView) {
            DXScrollerLayout dXScrollerLayout = this.scrollerLayout;
            if (!(dXScrollerLayout.needCheck && dXScrollerLayout.hasResetScrollerListener) && (recyclerView instanceof DXNativeRecyclerView)) {
                DXNativeRecyclerView dXNativeRecyclerView = (DXNativeRecyclerView) recyclerView;
                setOffsetX(dXNativeRecyclerView.getScrolledX());
                setOffsetY(dXNativeRecyclerView.getScrolledY());
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXScrollerLayout.ScrollListener.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ScrollListener scrollListener = ScrollListener.this;
                        scrollListener.scrollEventOnScroll.setOffsetX(scrollListener.offsetX);
                        ScrollListener scrollListener2 = ScrollListener.this;
                        scrollListener2.scrollEventOnScroll.setOffsetY(scrollListener2.offsetY);
                        if (ScrollListener.this.scrollerLayout.indicatorWidgetNode != null) {
                            ScrollListener.this.scrollerLayout.indicatorWidgetNode.postEvent(ScrollListener.this.scrollEventOnScroll);
                        }
                        ScrollListener.this.scrollerLayout.postEvent(ScrollListener.this.scrollEventOnScroll);
                    }
                });
            }
        }

        public void sendScrollEvent(RecyclerView recyclerView, DXScrollEvent dXScrollEvent) {
            dXScrollEvent.setOffsetX(this.offsetX);
            dXScrollEvent.setOffsetY(this.offsetY);
            if (this.scrollerLayout.getOrientation() == 0) {
                this.scrollerLayout.contentOffset = this.offsetX;
            } else {
                this.scrollerLayout.contentOffset = this.offsetY;
            }
            DXWidgetNode dXWidgetNode = this.scrollerLayout.indicatorWidgetNode;
            if (dXWidgetNode != null) {
                dXWidgetNode.postEvent(dXScrollEvent);
            }
            this.scrollerLayout.postEvent(dXScrollEvent);
        }

        public void sendAnimationMsg(String str) {
            if (this.scrollerLayout.openScrollerAnimation) {
                this.params.put("offsetX", (Object) Integer.valueOf(this.offsetX));
                this.params.put("offsetY", (Object) Integer.valueOf(this.offsetY));
                this.params.put("action", (Object) str);
                this.params.put(DXMsgConstant.DX_MSG_SOURCE_ID, (Object) this.scrollerLayout.getUserId());
                this.engineContext.postMessage(this.rootView, this.msg);
            }
        }

        public void setOffsetX(int i) {
            this.offsetX = i;
        }

        public void setOffsetY(int i) {
            this.offsetY = i;
        }

        public DXScrollerLayout getScrollerLayout() {
            return this.scrollerLayout;
        }

        public void setScrollerLayout(DXScrollerLayout dXScrollerLayout, RecyclerView recyclerView) {
            this.scrollerLayout = dXScrollerLayout;
            if (dXScrollerLayout.getOrientation() == 0) {
                ItemSize itemSize = this.contentSize;
                itemSize.width = dXScrollerLayout.contentHorizontalLength;
                itemSize.height = dXScrollerLayout.getMeasuredHeight();
                this.scrollEventOnScroll.setContentSize(this.contentSize);
                this.scrollEventOnScrollBegin.setContentSize(this.contentSize);
                this.scrollEventOnScrollEnd.setContentSize(this.contentSize);
            } else {
                this.contentSize.width = dXScrollerLayout.getMeasuredWidth();
                ItemSize itemSize2 = this.contentSize;
                itemSize2.height = dXScrollerLayout.contentVerticalLength;
                this.scrollEventOnScroll.setContentSize(itemSize2);
                this.scrollEventOnScrollBegin.setContentSize(this.contentSize);
                this.scrollEventOnScrollEnd.setContentSize(this.contentSize);
            }
            this.scrollerSize.width = dXScrollerLayout.getMeasuredWidth();
            this.scrollerSize.height = dXScrollerLayout.getMeasuredHeight();
            this.scrollEventOnScroll.setScrollerSize(this.scrollerSize);
            this.scrollEventOnScrollBegin.setScrollerSize(this.scrollerSize);
            this.scrollEventOnScrollEnd.setScrollerSize(this.scrollerSize);
            this.scrollEventOnScroll.setRecyclerView(recyclerView);
            this.scrollEventOnScrollBegin.setRecyclerView(recyclerView);
            this.scrollEventOnScrollEnd.setRecyclerView(recyclerView);
        }
    }

    public boolean isItemPrefetch() {
        return this.itemPrefetch;
    }

    public void setItemPrefetch(boolean z) {
        this.itemPrefetch = z;
    }

    @Override // com.taobao.android.dinamicx.widget.DXScrollLayoutBase, com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == DXSCROLLERLAYOUT_DISABLECONTENTOFFSETRESET || j == DXSCROLLERLAYOUT_ANDROIDFIXSCROLLVERTICALCONFLICT) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }
}
