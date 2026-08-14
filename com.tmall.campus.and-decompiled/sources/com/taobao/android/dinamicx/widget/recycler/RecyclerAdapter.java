package com.taobao.android.dinamicx.widget.recycler;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.p1452v3.FalcoContainerSpan;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DXSimpleRenderPipeline;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXViewEvent;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.opentracer.DXOpenTracerUtil;
import com.taobao.android.dinamicx.view.DXNativeFrameLayout;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.recycler.loadmore.DXAbsOnLoadMoreView;
import com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceBaseManager;
import com.taobao.android.dinamicx.widget.utils.DXRecyclerViewCacheExtension;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class RecyclerAdapter extends BaseStickyAdapter implements DXRecyclerViewCacheExtension.PreRenderStrategy {
    public static final String LOADMORE_TITLE = "load_more_title";
    public static final String TAG = "RecyclerAdapter";
    public static final int TYPE_FOOTER_VIEW = -1;
    protected DXViewEvent appearViewEvent;
    protected Context context;
    protected ArrayList<DXWidgetNode> dataSource;
    protected DXDataSourceBaseManager dataSourceManager;
    private DXViewEvent disAppearViewEvent;
    private boolean fixUpdateGapError;
    private boolean isOpenLoadMore;
    protected boolean isUseRLLruDataSource;
    private Map<String, Integer> itemTypes;
    private String loadMoreFailText;
    private String loadMoreLoadingText;
    private String loadMoreNoMoreDataText;
    private ProgressBar loadMoreProgressBar;
    private int loadMoreStatus;
    private TextView loadMoreTV;
    private int loadMoreTextColor;
    private int loadMoreTextSize;
    View loadMoreView;
    DXAbsOnLoadMoreView loadMoreViewUserDefine;
    private boolean optimizeConfigDisableAppear;
    private boolean optimizeConfigDisableDisAppear;
    protected DXRecyclerLayout recyclerLayout;
    protected DXSimpleRenderPipeline simpleRenderPipeline;
    private Map<Integer, String> typeToKey;

    public RecyclerAdapter(Context context, boolean z) {
        this(context, z, false);
    }

    public RecyclerAdapter(Context context, boolean z, boolean z2) {
        this.dataSource = new ArrayList<>();
        this.appearViewEvent = new DXViewEvent(-8975334121118753601L);
        this.disAppearViewEvent = new DXViewEvent(-5201408949358043646L);
        this.loadMoreFailText = "太火爆啦，点我再尝试下吧";
        this.loadMoreLoadingText = "";
        this.loadMoreNoMoreDataText = "亲，已经到底了哦";
        this.loadMoreTextColor = 0;
        this.loadMoreTextSize = 0;
        this.loadMoreStatus = 1;
        this.optimizeConfigDisableAppear = false;
        this.optimizeConfigDisableDisAppear = false;
        this.fixUpdateGapError = false;
        this.context = context;
        this.isOpenLoadMore = z;
        this.itemTypes = new HashMap();
        this.typeToKey = new HashMap();
        if (this.isOpenLoadMore) {
            this.loadMoreView = new LinearLayout(context);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            int iDpToPx = (int) dpToPx(context, 10.0f);
            this.loadMoreView.setPadding(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
            ((LinearLayout) this.loadMoreView).setGravity(17);
            this.loadMoreView.setLayoutParams(layoutParams);
            this.loadMoreProgressBar = new ProgressBar(context);
            int iDpToPx2 = (int) dpToPx(context, 20.0f);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iDpToPx2, iDpToPx2);
            layoutParams2.rightMargin = iDpToPx;
            this.loadMoreProgressBar.setVisibility(8);
            ((LinearLayout) this.loadMoreView).addView(this.loadMoreProgressBar, layoutParams2);
            TextView textView = new TextView(context);
            this.loadMoreTV = textView;
            textView.setTextSize(14.0f);
            this.loadMoreTV.setTextColor(Color.parseColor("#A5A5A5"));
            ((LinearLayout) this.loadMoreView).addView(this.loadMoreTV, new LinearLayout.LayoutParams(-2, -2));
        }
        this.isUseRLLruDataSource = z2;
    }

    private float dpToPx(Context context, float f) {
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public void setOptimizeConfigDisableAppear(boolean z) {
        this.optimizeConfigDisableAppear = z;
    }

    public void setOptimizeConfigDisableDisAppear(boolean z) {
        this.optimizeConfigDisableDisAppear = z;
    }

    public void setRecyclerLayout(DXRecyclerLayout dXRecyclerLayout) {
        this.recyclerLayout = dXRecyclerLayout;
        if (dXRecyclerLayout == null || this.simpleRenderPipeline != null) {
            return;
        }
        this.simpleRenderPipeline = new DXSimpleRenderPipeline(dXRecyclerLayout.getDXRuntimeContext().getEngineContext(), 3, UUID.randomUUID().toString(), dXRecyclerLayout.isEnableVideoControl());
        DXEngineConfig config = dXRecyclerLayout.getDXRuntimeContext().getEngineContext().getConfig();
        if (config != null && config.getDxContainerBaseConfig() != null) {
            this.loadMoreViewUserDefine = config.getDxContainerBaseConfig().getOnLoadMoreView(dXRecyclerLayout.getUserId());
        }
        this.fixUpdateGapError = DXConfigCenter.fixUpdateRLGap(dXRecyclerLayout.getDXRuntimeContext().getBizType());
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.IStickyAdapter
    public void onStickyChange(int i, boolean z) {
        DXWidgetNode item = getItem(i);
        if (item instanceof DXTemplateWidgetNode) {
            ((DXTemplateWidgetNode) item).triggerOnStickyChange(i, z);
        }
        this.recyclerLayout.triggerOnStickyChange(i, z);
    }

    private boolean isDataSourceEmpty() {
        if (this.isUseRLLruDataSource) {
            DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
            return dXDataSourceBaseManager == null || dXDataSourceBaseManager.getRealCount() <= 0;
        }
        ArrayList<DXWidgetNode> arrayList = this.dataSource;
        return arrayList == null || arrayList.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoadMoreFailClick(View view) {
        if (3 == this.loadMoreStatus) {
            onLoadMore(-1);
        }
    }

    public void onLoadMore(int i) {
        int i2;
        DXRecyclerLayout dXRecyclerLayout;
        int i3;
        if (!this.isOpenLoadMore || (i2 = this.loadMoreStatus) == 2 || i2 == 5 || isDataSourceEmpty() || (dXRecyclerLayout = this.recyclerLayout) == null || (i3 = this.loadMoreStatus) == 6 || i3 == 2) {
            return;
        }
        if (i < 0) {
            dXRecyclerLayout.onLoadMore();
        } else {
            if (i <= 0 || getItemCount() - (i + 1) > this.recyclerLayout.getEndReachedThreshold()) {
                return;
            }
            this.recyclerLayout.onLoadMore();
        }
    }

    public void setOpenLoadMore(boolean z) {
        this.isOpenLoadMore = z;
    }

    public int getLoadMoreStatus() {
        return this.loadMoreStatus;
    }

    public void updateStatus(int i) {
        if (this.isOpenLoadMore && this.loadMoreStatus != i) {
            this.loadMoreStatus = i;
            int i2 = this.loadMoreTextColor;
            if (i2 != 0) {
                this.loadMoreTV.setTextColor(i2);
            }
            int i3 = this.loadMoreTextSize;
            if (i3 != 0) {
                this.loadMoreTV.setTextSize(0, i3);
            }
            switch (i) {
                case 1:
                case 6:
                    if (this.loadMoreViewUserDefine != null) {
                        this.loadMoreViewUserDefine.onLoadMoreStatusUpdate(i, new JSONObject());
                    } else {
                        this.loadMoreProgressBar.setVisibility(8);
                        this.loadMoreTV.setText("");
                    }
                    break;
                case 2:
                    if (this.loadMoreViewUserDefine != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("load_more_title", (Object) this.loadMoreLoadingText);
                        this.loadMoreViewUserDefine.onLoadMoreStatusUpdate(i, jSONObject);
                    } else {
                        this.loadMoreProgressBar.setVisibility(0);
                        this.loadMoreTV.setVisibility(0);
                        this.loadMoreTV.setText(this.loadMoreLoadingText);
                    }
                    break;
                case 3:
                    if (this.loadMoreViewUserDefine != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("load_more_title", (Object) this.loadMoreFailText);
                        this.loadMoreViewUserDefine.onLoadMoreStatusUpdate(i, jSONObject2);
                    } else {
                        this.loadMoreProgressBar.setVisibility(8);
                        this.loadMoreTV.setVisibility(0);
                        this.loadMoreTV.setText(this.loadMoreFailText);
                    }
                    break;
                case 4:
                    if (this.loadMoreViewUserDefine != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("load_more_title", (Object) "");
                        this.loadMoreViewUserDefine.onLoadMoreStatusUpdate(i, jSONObject3);
                    } else {
                        this.loadMoreProgressBar.setVisibility(8);
                        this.loadMoreTV.setVisibility(0);
                        this.loadMoreTV.setText("");
                    }
                    break;
                case 5:
                    if (this.loadMoreViewUserDefine != null) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("load_more_title", (Object) this.loadMoreNoMoreDataText);
                        this.loadMoreViewUserDefine.onLoadMoreStatusUpdate(i, jSONObject4);
                    } else {
                        this.loadMoreProgressBar.setVisibility(8);
                        this.loadMoreTV.setVisibility(0);
                        this.loadMoreTV.setText(this.loadMoreNoMoreDataText);
                    }
                    break;
            }
            DXRecyclerLayout dXRecyclerLayout = this.recyclerLayout;
            if (dXRecyclerLayout == null || !DXConfigCenter.isOpenRLLoadViewGone(dXRecyclerLayout.getDXRuntimeContext().getBizType()) || this.loadMoreView == null) {
                return;
            }
            DXLog.m78477e("RLLoadMore", "HitRLLoadMoreGone");
            if (i == 6 || i == 4 || (i == 5 && TextUtils.isEmpty(this.loadMoreNoMoreDataText))) {
                this.loadMoreView.setVisibility(8);
            } else {
                this.loadMoreView.setVisibility(0);
            }
        }
    }

    private int getFooterViewCount() {
        return (!this.isOpenLoadMore || isDataSourceEmpty()) ? 0 : 1;
    }

    public void setLoadMoreFailText(String str) {
        this.loadMoreFailText = str;
    }

    public void setLoadMoreLoadingText(String str) {
        this.loadMoreLoadingText = str;
    }

    public void setLoadMoreNoMoreDataText(String str) {
        this.loadMoreNoMoreDataText = str;
    }

    public void setDataSource(ArrayList<DXWidgetNode> arrayList) {
        this.dataSource = arrayList;
        setUpStickyPosition();
    }

    public void setDataSource(List<DXWidgetNode> list) {
        setDataSource((ArrayList<DXWidgetNode>) list);
    }

    public void setDataSourceManager(DXDataSourceBaseManager dXDataSourceBaseManager) {
        this.dataSourceManager = dXDataSourceBaseManager;
        setUpStickyPosition();
    }

    public void setLoadMoreTextColor(int i) {
        this.loadMoreTextColor = i;
    }

    public void setLoadMoreTextSize(int i) {
        this.loadMoreTextSize = i;
    }

    private boolean isFooterView(int i) {
        return this.isOpenLoadMore && i >= getItemCount() - getFooterViewCount();
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.IStickyAdapter
    public boolean isSticky(int i) {
        DXWidgetNode item = getItem(i);
        if (item instanceof DXTemplateWidgetNode) {
            return ((DXTemplateWidgetNode) item).isSticky();
        }
        return false;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.IStickyAdapter
    public int getStickyOffset(int i) {
        int stickyPosition;
        if (isSticky(i)) {
            DXWidgetNode item = getItem(i);
            if (item instanceof DXTemplateWidgetNode) {
                return ((DXTemplateWidgetNode) item).getStickyOffset();
            }
            return 0;
        }
        if (!hasPreSticky(i) || (stickyPosition = getStickyPosition(i)) < 0) {
            return 0;
        }
        DXWidgetNode item2 = getItem(stickyPosition);
        if (item2 instanceof DXTemplateWidgetNode) {
            return ((DXTemplateWidgetNode) item2).getStickyOffset();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        DXSimpleRenderPipeline dXSimpleRenderPipeline;
        if (i == -1) {
            RelativeLayout relativeLayout = new RelativeLayout(this.context);
            DXAbsOnLoadMoreView dXAbsOnLoadMoreView = this.loadMoreViewUserDefine;
            if (dXAbsOnLoadMoreView != null) {
                relativeLayout.addView(dXAbsOnLoadMoreView, new ViewGroup.LayoutParams(-1, -2));
            } else {
                View view = this.loadMoreView;
                if (view != null) {
                    relativeLayout.addView(view, new ViewGroup.LayoutParams(-1, -2));
                }
            }
            StaggeredGridLayoutManager.LayoutParams layoutParams = new StaggeredGridLayoutManager.LayoutParams(-2, -2);
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = getTabHeight();
            layoutParams.setFullSpan(true);
            relativeLayout.setLayoutParams(layoutParams);
            ItemViewHolder itemViewHolder = new ItemViewHolder(relativeLayout);
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.taobao.android.dinamicx.widget.recycler.RecyclerAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    RecyclerAdapter.this.onLoadMoreFailClick(view2);
                }
            });
            return itemViewHolder;
        }
        View cachedView = getCachedView(i);
        if (cachedView == null) {
            if (!this.recyclerLayout.isEnableVideoControl() || (dXSimpleRenderPipeline = this.simpleRenderPipeline) == null) {
                cachedView = new DXNativeFrameLayout(this.context);
            } else {
                cachedView = dXSimpleRenderPipeline.createDefaultRootView(this.context);
            }
        }
        cachedView.setLayoutParams(new StaggeredGridLayoutManager.LayoutParams(-2, -2));
        return new ItemViewHolder(cachedView);
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.BaseStickyAdapter
    public void onBindViewHolderForUnSticky(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolderForUnStickyInternal(viewHolder, i);
    }

    public void onBindViewHolderForUnStickyInternal(RecyclerView.ViewHolder viewHolder, int i) {
        DXWidgetNode item;
        ItemViewHolder itemViewHolder;
        String templateInfo;
        boolean z;
        if (getItemViewType(i) != -1) {
            FalcoContainerSpan span = null;
            try {
                item = getItem(i, true);
                itemViewHolder = (ItemViewHolder) viewHolder;
                if (!(item instanceof DXTemplateWidgetNode)) {
                    templateInfo = "";
                    z = false;
                } else {
                    boolean zIsFullSpan = ((DXTemplateWidgetNode) item).isFullSpan();
                    span = ((DXTemplateWidgetNode) item).getSpan();
                    z = zIsFullSpan;
                    templateInfo = ((DXTemplateWidgetNode) item).getTemplateInfo();
                }
            } finally {
                try {
                } finally {
                }
            }
            if (item != null && this.simpleRenderPipeline != null) {
                onBeforeRenderItemWidgetNode(i, item, span, templateInfo, itemViewHolder);
                onRenderItemWidgetNode(i, item, z, itemViewHolder);
                onAfterRenderItemWidgetNode(i, item, span, itemViewHolder);
            }
            DXLog.m78477e(TAG, "get item null!");
            DXOpenTracerUtil.setErrorMsg(span, "get item null!");
            return;
        }
        onLoadMore(i);
    }

    private void processTemplateProperties(DXWidgetNode dXWidgetNode, ItemViewHolder itemViewHolder) {
        View view;
        if (!(dXWidgetNode instanceof DXTemplateWidgetNode) || itemViewHolder == null || (view = itemViewHolder.itemView) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = dXWidgetNode.getMarginTop();
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = dXWidgetNode.getMarginBottom();
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = dXWidgetNode.getMarginLeft();
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = dXWidgetNode.getMarginRight();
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
        try {
            if (getItemViewType(i) == -1) {
                return null;
            }
            ItemViewHolder itemViewHolder = (ItemViewHolder) onCreateViewHolder(recyclerView, i);
            boolean z = true;
            DXWidgetNode item = getItem(i, true);
            if (!(item instanceof DXTemplateWidgetNode) || !((DXTemplateWidgetNode) item).isFullSpan()) {
                z = false;
            }
            onRenderItemWidgetNode(i, item, z, itemViewHolder);
            return itemViewHolder.itemView;
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            return null;
        }
    }

    public void onBeforeRenderItemWidgetNode(int i, DXWidgetNode dXWidgetNode, FalcoContainerSpan falcoContainerSpan, String str, ItemViewHolder itemViewHolder) {
        DXOpenTracerUtil.setTracerTag(falcoContainerSpan, "onBindStart-cellInfo", "  pos  " + i + "  itemInfo  " + str + "  rlId  " + this.recyclerLayout.getUserId());
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onRenderItemWidgetNode(int i, DXWidgetNode dXWidgetNode, boolean z, ItemViewHolder itemViewHolder) {
        int iMakeMeasureSpec;
        DXWidgetNode childAt;
        DXWidgetNode childAt2;
        DXRuntimeContext dXRuntimeContextCloneDxRuntimeContextResetError = cloneDxRuntimeContextResetError(dXWidgetNode);
        DXWidgetNode dXWidgetNode2 = itemViewHolder.itemWidgetNode;
        if ((dXWidgetNode2 instanceof DXTemplateWidgetNode) && (childAt = dXWidgetNode2.getChildAt(0)) != null && childAt.getDXRuntimeContext() != null && childAt.getDXRuntimeContext().getInstanceId() > 0 && (dXWidgetNode instanceof DXTemplateWidgetNode) && (childAt2 = dXWidgetNode.getChildAt(0)) != null && childAt2.getDXRuntimeContext() != null) {
            childAt2.getDXRuntimeContext().setInstanceId(childAt.getDXRuntimeContext().getInstanceId());
        }
        int measuredWidth = this.recyclerLayout.getMeasuredWidth();
        if (!z) {
            measuredWidth = (((measuredWidth - ((this.recyclerLayout.getColumnCount() - 1) * this.recyclerLayout.getColumnGap())) - this.recyclerLayout.getLeftGap()) - this.recyclerLayout.getRightGap()) / this.recyclerLayout.getColumnCount();
        } else if (this.recyclerLayout.isEnableLeftGapWhenSingleColumn()) {
            measuredWidth = (measuredWidth - this.recyclerLayout.getLeftGap()) - this.recyclerLayout.getRightGap();
        }
        int iMakeMeasureSpec2 = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        dXWidgetNode.setLayoutWidth(-1);
        if (dXWidgetNode instanceof DXTemplateWidgetNode) {
            DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) dXWidgetNode;
            if (dXTemplateWidgetNode.getAspectRatio() > 0.0d) {
                int aspectRatio = (int) (((double) measuredWidth) * (1.0d / dXTemplateWidgetNode.getAspectRatio()));
                iMakeMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(aspectRatio, 1073741824);
                dXWidgetNode.setLayoutHeight(aspectRatio);
            } else {
                iMakeMeasureSpec = DXWidgetNode.DXMeasureSpec.makeMeasureSpec(8388607, 0);
                dXWidgetNode.setLayoutHeight(-2);
            }
        }
        int i2 = iMakeMeasureSpec;
        if (dXWidgetNode.getDXRuntimeContext().isRefreshPart() && dXWidgetNode != itemViewHolder.itemWidgetNode) {
            dXWidgetNode.updateRefreshType(0);
            dXRuntimeContextCloneDxRuntimeContextResetError.setRefreshType(0);
        }
        if (dXWidgetNode.getMeasuredWidth() > 0 && dXWidgetNode.getMeasuredWidth() != measuredWidth && this.fixUpdateGapError) {
            dXWidgetNode.setStatFlag(1);
        }
        this.simpleRenderPipeline.renderWidgetNode(dXWidgetNode, null, itemViewHolder.itemView, dXRuntimeContextCloneDxRuntimeContextResetError, 2, 9, iMakeMeasureSpec2, i2, i);
        if (itemViewHolder.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams) {
            if (z) {
                ((StaggeredGridLayoutManager.LayoutParams) itemViewHolder.itemView.getLayoutParams()).setFullSpan(true);
            } else {
                ((StaggeredGridLayoutManager.LayoutParams) itemViewHolder.itemView.getLayoutParams()).setFullSpan(false);
            }
        }
        processTemplateProperties(dXWidgetNode, itemViewHolder);
        if (dXRuntimeContextCloneDxRuntimeContextResetError.hasError()) {
            DXAppMonitor.trackerError(dXRuntimeContextCloneDxRuntimeContextResetError.getDxError(), true);
        }
    }

    public void onAfterRenderItemWidgetNode(int i, DXWidgetNode dXWidgetNode, FalcoContainerSpan falcoContainerSpan, ItemViewHolder itemViewHolder) {
        itemViewHolder.itemWidgetNode = dXWidgetNode;
        this.appearViewEvent.setItemIndex(i);
        if (dXWidgetNode.getBindingXExecutingMap() != null) {
            dXWidgetNode.getBindingXExecutingMap().clear();
        }
        if (!this.optimizeConfigDisableAppear) {
            dXWidgetNode.sendBroadcastEvent(this.appearViewEvent);
        }
        this.recyclerLayout.postEvent(this.appearViewEvent);
        this.recyclerLayout.addAppearWidget(dXWidgetNode);
        View view = itemViewHolder.itemView;
        if (view == null || (!(view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() > 0)) {
            this.recyclerLayout.trackError(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_ON_BINDHOLDER, "onbindViewholder返回的view是空");
            DXOpenTracerUtil.setErrorMsg(falcoContainerSpan, "onbindViewholder返回的view是空: " + i);
        }
        DXOpenTracerUtil.setTracerTag(falcoContainerSpan, "onBindEnd", System.currentTimeMillis());
        if (dXWidgetNode.getDXRuntimeContext().isRefreshPart()) {
            dXWidgetNode.updateRefreshType(0);
        }
        tryPreRenderAroundCurrentPosition(i);
    }

    public void tryPreRenderAroundCurrentPosition(int i) {
        DXRecyclerViewCacheExtension dxRecyclerViewCacheExtension;
        DXRecyclerLayout dXRecyclerLayout = this.recyclerLayout;
        if (dXRecyclerLayout == null || (dxRecyclerViewCacheExtension = dXRecyclerLayout.getDxRecyclerViewCacheExtension()) == null) {
            return;
        }
        dxRecyclerViewCacheExtension.tryPreRenderAroundCurrentPosition(i);
    }

    public View getCachedView(int i) {
        DXRecyclerViewCacheExtension dxRecyclerViewCacheExtension;
        DXRecyclerLayout dXRecyclerLayout = this.recyclerLayout;
        if (dXRecyclerLayout == null || (dxRecyclerViewCacheExtension = dXRecyclerLayout.getDxRecyclerViewCacheExtension()) == null) {
            return null;
        }
        return dxRecyclerViewCacheExtension.getExtraCacheView(i);
    }

    @NonNull
    public DXRuntimeContext cloneDxRuntimeContextResetError(DXWidgetNode dXWidgetNode) {
        DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXWidgetNode.getDXRuntimeContext().cloneWithWidgetNode(dXWidgetNode);
        DXError dXError = new DXError(dXRuntimeContextCloneWithWidgetNode.getBizType());
        dXError.dxTemplateItem = dXRuntimeContextCloneWithWidgetNode.getDxTemplateItem();
        dXRuntimeContextCloneWithWidgetNode.setDxError(dXError);
        return dXRuntimeContextCloneWithWidgetNode;
    }

    public DXWidgetNode getItem(int i) {
        return getItem(i, false);
    }

    public DXWidgetNode getItem(int i, boolean z) {
        if (this.isUseRLLruDataSource) {
            DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
            if (dXDataSourceBaseManager == null) {
                return null;
            }
            DXWidgetNode item = dXDataSourceBaseManager.getItem(i);
            if (item == null && z && this.recyclerLayout != null && this.dataSourceManager.getDataSource() != null) {
                if (i >= 0 && i < this.dataSourceManager.getDataSource().size()) {
                    Object obj = this.dataSourceManager.getDataSource().get(i);
                    DXDataSourceBaseManager dXDataSourceBaseManager2 = this.dataSourceManager;
                    item = dXDataSourceBaseManager2.generateItemWithData(this.recyclerLayout, obj, dXDataSourceBaseManager2.getDataSource(), this.recyclerLayout.getOriginWidgetNodes(), i, null);
                    this.recyclerLayout.rebuildItemIndexMapping(item, i, true);
                    if (item == null || this.dataSourceManager.addWidgetNodeOnly(i, item)) {
                    }
                }
                return null;
            }
            return item;
        }
        ArrayList<DXWidgetNode> arrayList = this.dataSource;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return null;
        }
        return this.dataSource.get(i);
    }

    public void setItem(int i, DXWidgetNode dXWidgetNode) {
        if (this.isUseRLLruDataSource) {
            DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
            if (dXDataSourceBaseManager != null) {
                dXDataSourceBaseManager.setItem(i, dXWidgetNode);
                return;
            }
            return;
        }
        ArrayList<DXWidgetNode> arrayList = this.dataSource;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        this.dataSource.set(i, dXWidgetNode);
    }

    public int dataSourceSize() {
        if (this.isUseRLLruDataSource) {
            DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
            if (dXDataSourceBaseManager == null) {
                return 0;
            }
            return dXDataSourceBaseManager.getRealCount();
        }
        ArrayList<DXWidgetNode> arrayList = this.dataSource;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        String templateInfo;
        if (isFooterView(i)) {
            return -1;
        }
        DXWidgetNode item = getItem(i, true);
        if (item instanceof DXTemplateWidgetNode) {
            DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) item;
            if (!TextUtils.isEmpty(dXTemplateWidgetNode.getReuseIdentifier())) {
                templateInfo = dXTemplateWidgetNode.getReuseIdentifier();
            } else {
                templateInfo = dXTemplateWidgetNode.getTemplateInfo();
            }
            if (this.itemTypes.containsKey(templateInfo)) {
                return this.itemTypes.get(templateInfo).intValue();
            }
            int size = this.itemTypes.size();
            this.itemTypes.put(templateInfo, Integer.valueOf(size));
            this.typeToKey.put(Integer.valueOf(size), templateInfo);
            return size;
        }
        if (this.itemTypes.containsKey("default")) {
            return this.itemTypes.get("default").intValue();
        }
        int size2 = this.itemTypes.size();
        this.itemTypes.put("default", Integer.valueOf(size2));
        this.typeToKey.put(Integer.valueOf(size2), "default");
        return size2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int size;
        int footerViewCount;
        if (this.isUseRLLruDataSource) {
            DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
            if (dXDataSourceBaseManager == null || (size = dXDataSourceBaseManager.getRealCount()) <= 0) {
                return 0;
            }
            footerViewCount = getFooterViewCount();
        } else {
            ArrayList<DXWidgetNode> arrayList = this.dataSource;
            if (arrayList == null || arrayList.isEmpty()) {
                return 0;
            }
            size = this.dataSource.size();
            footerViewCount = getFooterViewCount();
        }
        return size + footerViewCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        DXWidgetNode item;
        if (isFooterView(i)) {
            return 2147483647L;
        }
        DXRecyclerLayout dXRecyclerLayout = this.recyclerLayout;
        return (dXRecyclerLayout == null || dXRecyclerLayout.getDXRuntimeContext() == null || !DXConfigCenter.isTemplateReuseAutoId(this.recyclerLayout.getDXRuntimeContext().getBizType()) || (item = getItem(i, true)) == null) ? i : item.getAutoId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
        this.disAppearViewEvent.setItemIndex(viewHolder.getAdapterPosition());
        this.recyclerLayout.postEvent(this.disAppearViewEvent);
        ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
        DXWidgetNode dXWidgetNode = itemViewHolder.itemWidgetNode;
        if (dXWidgetNode != null) {
            if (!this.optimizeConfigDisableDisAppear) {
                dXWidgetNode.sendBroadcastEvent(this.disAppearViewEvent);
            }
            this.recyclerLayout.removeAppearWidget(itemViewHolder.itemWidgetNode);
            if (itemViewHolder.itemWidgetNode.getDXRuntimeContext() == null || itemViewHolder.itemWidgetNode.getDXRuntimeContext().getEngineContext() == null || itemViewHolder.itemWidgetNode.getDXRuntimeContext().getEngineContext().getEngine() == null || itemViewHolder.itemWidgetNode.getDXRuntimeContext().getEngineContext().getEngine().getDXJSEngine() == null) {
                return;
            }
            itemViewHolder.itemWidgetNode.getDXRuntimeContext().getEngineContext().getEngine().getDXJSEngine().destroy(itemViewHolder.itemWidgetNode.getDXRuntimeContext().getInstanceId());
        }
    }

    public static class ItemViewHolder extends RecyclerView.ViewHolder {
        public DXWidgetNode itemWidgetNode;

        public ItemViewHolder(View view) {
            super(view);
        }
    }

    private int getTabHeight() {
        DXRecyclerLayout dXRecyclerLayout = this.recyclerLayout;
        if (dXRecyclerLayout == null || dXRecyclerLayout.getDXRuntimeContext() == null || this.recyclerLayout.getDXRuntimeContext().getRootView() == null || this.recyclerLayout.getDXRuntimeContext().getRootView().getDxNestedScrollerView(this.recyclerLayout.getDXRuntimeContext()) == null || this.recyclerLayout.getDXRuntimeContext().getRootView().getDxNestedScrollerView(this.recyclerLayout.getDXRuntimeContext()).getmChildList() == null) {
            return 0;
        }
        return this.recyclerLayout.getDXRuntimeContext().getRootView().getDxNestedScrollerView(this.recyclerLayout.getDXRuntimeContext()).getStickyHeight();
    }

    public DXRecyclerLayout getRecyclerLayout() {
        return this.recyclerLayout;
    }
}
