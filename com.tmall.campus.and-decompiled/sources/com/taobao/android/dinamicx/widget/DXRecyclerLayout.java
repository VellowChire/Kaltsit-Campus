package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.p1452v3.FalcoAbilitySpan;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXContainerBaseConfig;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXEngineContext;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.taobao.android.dinamicx.expression.event.DXEvent;
import com.taobao.android.dinamicx.expression.event.DXMsgCenterEvent;
import com.taobao.android.dinamicx.expression.event.DXRecyclerLayoutLoadMoreEvent;
import com.taobao.android.dinamicx.expression.event.DXScrollLayoutBaseExposeEvent;
import com.taobao.android.dinamicx.expression.event.DXViewEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprVar;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.model.DXScreenConfig;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.opentracer.DXOpenTracerUtil;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.util.DXEventChainUtil;
import com.taobao.android.dinamicx.util.JSONUtils;
import com.taobao.android.dinamicx.videoc.DXVideoControlConfig;
import com.taobao.android.dinamicx.videoc.DXVideoControlManager;
import com.taobao.android.dinamicx.videoc.expose.core.IExposureWidgetNode;
import com.taobao.android.dinamicx.videoc.expose.core.IVideoControlWidgetNode;
import com.taobao.android.dinamicx.view.CLipRadiusHandler;
import com.taobao.android.dinamicx.widget.pagersnap.CellPagerSnapHelper;
import com.taobao.android.dinamicx.widget.pagersnap.SnapHelperProvider;
import com.taobao.android.dinamicx.widget.recycler.DXRecyclerLayoutOnTouchListener;
import com.taobao.android.dinamicx.widget.recycler.IDXRecyclerOnScrollToPos;
import com.taobao.android.dinamicx.widget.recycler.PrefetchRecyclerAdapter;
import com.taobao.android.dinamicx.widget.recycler.PullRefreshListener;
import com.taobao.android.dinamicx.widget.recycler.RecyclerAdapter;
import com.taobao.android.dinamicx.widget.recycler.ScrollListener;
import com.taobao.android.dinamicx.widget.recycler.WaterfallLayout;
import com.taobao.android.dinamicx.widget.recycler.event.DXRecyclerLayoutOnExposeEvent;
import com.taobao.android.dinamicx.widget.recycler.event.DXRecyclerLayoutOnStayEvent;
import com.taobao.android.dinamicx.widget.recycler.expose.ExposeHelper;
import com.taobao.android.dinamicx.widget.recycler.expose.ExposeHelperBuilder;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeCallback;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeDistinctCallback;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeFilterCallback;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeStayCallback;
import com.taobao.android.dinamicx.widget.recycler.expose.listener.IRepeatExposeCallback;
import com.taobao.android.dinamicx.widget.recycler.manager.DXRecyclerTemplateUtil;
import com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceBaseManager;
import com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceCommonManager;
import com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceLruManager;
import com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceModel;
import com.taobao.android.dinamicx.widget.recycler.manager.datasource.DXDataSourceOneDimManager;
import com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerJsOperator;
import com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorBase;
import com.taobao.android.dinamicx.widget.recycler.manager.operator.DXRecyclerOperatorCommon;
import com.taobao.android.dinamicx.widget.recycler.nested.DXNestedScrollerView;
import com.taobao.android.dinamicx.widget.recycler.view.DXRecyclerView;
import com.taobao.android.dinamicx.widget.refresh.header.DXAbsRefreshHeader;
import com.taobao.android.dinamicx.widget.refresh.header.DXLoadMoreHeader;
import com.taobao.android.dinamicx.widget.scroller.IDXScrollableLoadMoreListener;
import com.taobao.android.dinamicx.widget.utils.DXRecyclerViewCacheExtension;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import com.taobao.android.dinamicx_v4.animation.util.DXAnimationSpecFactory;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.StringTokenizer;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: loaded from: classes6.dex */
public class DXRecyclerLayout extends DXAbsContainerBaseLayout implements IDXScrollableLoadMoreListener, IExposureWidgetNode, IVideoControlWidgetNode {
    public static final String ABILITY_SPAN = "ability_span";
    private static final String DELIMITER = " .[]";
    public static final long DXRECYCLERLAYOUT_ADAPTERTYPE = 4719559293862423182L;
    public static final int DXRECYCLERLAYOUT_ADAPTERTYPE_COMMON = 0;
    public static final int DXRECYCLERLAYOUT_ADAPTERTYPE_DATACOPY = 1;
    public static final int DXRECYCLERLAYOUT_ADAPTERTYPE_TWODIMENSIONALARRAY = 2;
    public static final long DXRECYCLERLAYOUT_ANDROIDDISABLESTICKYRECYCLE = 5334270420150067950L;
    public static final long DXRECYCLERLAYOUT_ANDROIDSUPPORT = -690082685604518676L;
    public static final int DXRECYCLERLAYOUT_ANDROIDSUPPORT_SUPPORTV7 = 0;
    public static final int DXRECYCLERLAYOUT_ANDROIDSUPPORT_SUPPORTX = 1;
    public static final long DXRECYCLERLAYOUT_COLUMNCOUNT = 4480460401770252962L;
    public static final long DXRECYCLERLAYOUT_COLUMNGAP = 7523322875951878575L;
    public static final long DXRECYCLERLAYOUT_DATASOURCE = -5948810534719014123L;
    public static final long DXRECYCLERLAYOUT_DEFAULTLOADMORESTATUS = 4192478880209527953L;
    public static final long DXRECYCLERLAYOUT_DISABLEBOUNCES = -7721339152929171023L;
    public static final long DXRECYCLERLAYOUT_ENABLELEFTGAPWHENSINGLECOLUMN = 3569509988477778057L;
    public static final int DXRECYCLERLAYOUT_ENABLELEFTGAPWHENSINGLECOLUMN_FALSE = 0;
    public static final int DXRECYCLERLAYOUT_ENABLELEFTGAPWHENSINGLECOLUMN_TRUE = 1;
    public static final long DXRECYCLERLAYOUT_ENABLEPRERENDER = 6042404229400734461L;
    public static final int DXRECYCLERLAYOUT_ENABLEPRERENDER_FALSE = 0;
    public static final int DXRECYCLERLAYOUT_ENABLEPRERENDER_TRUE = 1;
    public static final long DXRECYCLERLAYOUT_ENABLETRACKSTAYTIME = 1118607339767866271L;
    public static final int DXRECYCLERLAYOUT_ENABLETRACKSTAYTIME_FALSE = 0;
    public static final int DXRECYCLERLAYOUT_ENABLETRACKSTAYTIME_TRUE = 1;
    public static final long DXRECYCLERLAYOUT_ENDREACHEDTHRESHOLD = 5205069215281796771L;
    public static final long DXRECYCLERLAYOUT_EXPOSURESPACEFACTOR = -277183941220263719L;
    public static final long DXRECYCLERLAYOUT_EXPOSURETIMEFACTOR = -2576277436099050373L;
    public static final long DXRECYCLERLAYOUT_FIXVERTICALSCROLLCONFLICT = 8809657122981937979L;
    public static final long DXRECYCLERLAYOUT_ISOPENLOADMORE = 2380170249149374095L;
    public static final int DXRECYCLERLAYOUT_ISOPENLOADMORE_TRUE = 1;
    public static final long DXRECYCLERLAYOUT_ISOPENPULLTOREFRESH = 1110502637440832944L;
    public static final int DXRECYCLERLAYOUT_ISOPENPULLTOREFRESH_TRUE = 1;
    public static final long DXRECYCLERLAYOUT_LEFTGAP = 5063678658862152906L;
    public static final long DXRECYCLERLAYOUT_LOADMOREFAILTEXT = 7321446999712924516L;
    public static final long DXRECYCLERLAYOUT_LOADMORELOADINGTEXT = -3963239569560963927L;
    public static final long DXRECYCLERLAYOUT_LOADMORENOMOREDATATEXT = -7969714938924101192L;
    public static final long DXRECYCLERLAYOUT_LOADMORESTRATEGY = -7008782084175683434L;
    public static final long DXRECYCLERLAYOUT_LOADMORETEXTCOLOR = 3416394884019274728L;
    public static final long DXRECYCLERLAYOUT_LOADMORETEXTSIZE = 8369659249760268163L;
    public static final long DXRECYCLERLAYOUT_MAX_STREAM_RENDER_COUNT = 5167700514768438063L;
    public static final long DXRECYCLERLAYOUT_NEEDITEMANIMATION = -3924891868525265444L;
    public static final int DXRECYCLERLAYOUT_NEEDITEMANIMATION_FALSE = 0;
    public static final int DXRECYCLERLAYOUT_NEEDITEMANIMATION_TRUE = 1;
    public static final long DXRECYCLERLAYOUT_NEEDSCHEDULEONPREFETCH = 5008706079063077581L;
    public static final long DXRECYCLERLAYOUT_ONREPEATEXPOSE = 7221816040243224000L;
    public static final long DXRECYCLERLAYOUT_ONSTARTREACHED = -1945209666977474139L;
    public static final long DXRECYCLERLAYOUT_ONSTAY = 9859236201376900L;
    public static final long DXRECYCLERLAYOUT_ONSTICKYCHANGE = 2228800223520853672L;
    public static final long DXRECYCLERLAYOUT_OPENPREFETCH = 149121233077571055L;
    public static final int DXRECYCLERLAYOUT_OPENPREFETCH_FALSE = 0;
    public static final int DXRECYCLERLAYOUT_OPENPREFETCH_TRUE = 1;
    public static final long DXRECYCLERLAYOUT_OPTIMIZECONFIG = -7263929804585542187L;
    public static final long DXRECYCLERLAYOUT_OPTIMIZEINSERTITEMSANDROID = -8245943836193482557L;
    public static final long DXRECYCLERLAYOUT_ORIENTATION = -7199229155167727177L;
    public static final long DXRECYCLERLAYOUT_PAGINGENABLED = 8689803490594880558L;
    public static final long DXRECYCLERLAYOUT_PAGINGMODE = 919553102374151685L;
    public static final int DXRECYCLERLAYOUT_PAGINGMODE_CELL = 2;
    public static final int DXRECYCLERLAYOUT_PAGINGMODE_DEFAULT = 1;
    public static final int DXRECYCLERLAYOUT_PAGINGMODE_NONE = 0;
    public static final long DXRECYCLERLAYOUT_PREFETCHBATCHSIZE = 2756224129729260223L;
    public static final long DXRECYCLERLAYOUT_PREFETCHTYPE = -2067158110578807297L;
    public static final long DXRECYCLERLAYOUT_RECYCLERLAYOUT = -1365643441053437243L;
    public static final long DXRECYCLERLAYOUT_REFRESHFAILTEXT = -6298250044496356833L;
    public static final long DXRECYCLERLAYOUT_REFRESHLOADINGTEXT = 4423553470726895972L;
    public static final long DXRECYCLERLAYOUT_REFRESHNODATATEXT = 7669516849954401244L;
    public static final long DXRECYCLERLAYOUT_REFRESHPULLTEXT = 4728312954970318656L;
    public static final long DXRECYCLERLAYOUT_REFRESHRELEASETEXT = -5282950348472280217L;
    public static final long DXRECYCLERLAYOUT_REFRESHTEXTCOLOR = -3609244052663020381L;
    public static final long DXRECYCLERLAYOUT_REFRESHTEXTSIZE = 4290871577176589886L;
    public static final long DXRECYCLERLAYOUT_REFRESHTYPE = -3528588221250320484L;
    public static final int DXRECYCLERLAYOUT_REFRESHTYPE_PULLREFRESH = 0;
    public static final int DXRECYCLERLAYOUT_REFRESHTYPE_REFRESHMORE = 1;
    public static final long DXRECYCLERLAYOUT_RIGHTGAP = 6166552115852018494L;
    public static final long DXRECYCLERLAYOUT_SCROLLCONTROLCONFIG = 1689985387858694873L;
    public static final long DXRECYCLERLAYOUT_STARTREACHEDTHRESHOLD = -6236604739320595556L;
    public static final long DXRECYCLERLAYOUT_STREAM_RENDER_ANDROID = 8448128948058733248L;
    public static final long DXRECYCLERLAYOUT_VIDEOCONTROLCONFIG = -7801350391660369312L;
    public static final long DXSCROLLLAYOUTBASE_EXPOSURECONFIG = 6442732320864020959L;
    protected static final String ITEM_DATA = "item_data";
    public static final String LOAD_MORE_EMPTY = "empty";
    public static final String LOAD_MORE_FAIL_STRING = "failed";
    public static final String LOAD_MORE_LOADING_STRING = "loading";
    public static final String LOAD_MORE_NO_DATA_STRING = "noMore";
    public static final String LOAD_MORE_STOPED = "stopped";
    public static final int LOAD_MORE_STRATEGY_DEPRECATED = 0;
    public static final int LOAD_MORE_STRATEGY_NEW = 1;
    public static final int LOAD_MORE_STRATEGY_NEW_WITHOUT_AUTO_LOADING = 2;
    public static final String MSG_METHOD_APPEND_ITEMS = "DXRecyclerLayout#appendItems";
    public static final String MSG_METHOD_DELETE_HEADER = "DXRecyclerLayout#deleteHeader";
    public static final String MSG_METHOD_DELETE_ITEMS = "DXRecyclerLayout#deleteItems";
    public static final String MSG_METHOD_INSERT_ITEMS = "DXRecyclerLayout#insertItems";
    public static final String MSG_METHOD_INSERT_ITEMS_BY_OFFSET = "DXRecyclerLayout#insertItemsByOffset";
    public static final String MSG_METHOD_LOAD_MORE = "DXRecyclerLayout#loadMore";
    public static final String MSG_METHOD_MODIFY_CURRENT_ITEM_DATA = "DXRecyclerLayout#modifyCurrentItemData";
    public static final String MSG_METHOD_PULL_LOAD_MORE = "DXRecyclerLayout#pullLoadMore";
    public static final String MSG_METHOD_PULL_TO_REFRESH = "DXRecyclerLayout#refresh";
    public static final String MSG_METHOD_REFRESH_DATA = "DXRecyclerLayout#refreshData";
    public static final String MSG_METHOD_UPDATE_ALL = "DXRecyclerLayout#updateAll";
    public static final String MSG_METHOD_UPDATE_CURRENT = "DXRecyclerLayout#updateCurrent";
    public static final String MSG_METHOD_UPDATE_HEADER = "DXRecyclerLayout#updateHeader";
    public static final String MSG_METHOD_UPDATE_ITEMS = "DXRecyclerLayout#updateItems";
    public static final String MSG_METHOD_UPDATE_STYLE = "DXRecyclerLayout#updateStyle";
    private static final String OPERATOR_ACTION_MERGE = "merge";
    private static final String OPERATOR_ACTION_MODIFY = "modify";
    private static final String OPERATOR_ACTION_REMOVE = "remove";
    private static final String OPTIMIZE_CONFIG_DISABLED_APPEAR = "disableAppear";
    private static final String OPTIMIZE_CONFIG_DISABLED_DISAPPEAR = "disableDisAppear";
    private static final String OPTIMIZE_CONFIG_DISABLED_EXPOSURE_WORK_THREAD = "exposureOnWorkThread";
    protected static final String PATH_ACTIONS = "actions";
    private static final String PATH_KEY = "key";
    private static final String PATH_OPERATOR = "operator";
    private static final String PATH_VALUE = "value";
    public static final int PREFETCH_TYPE_COMMON = 0;
    public static final int PREFETCH_TYPE_REVERSER = 1;
    private static final String REFRESH_TYPE = "refreshType";
    private static final String REFRESH_TYPE_ALL = "all";
    private static final String REFRESH_TYPE_PART = "part";
    public static final String TAG = "DXRecyclerLayout";
    private int adapterType;
    private boolean androidDisableStickyRecycle;
    protected int columnGap;
    DXDataSourceBaseManager dataSourceManager;
    protected int disableBounces;
    DXRecyclerJsOperator dxRecyclerJsOperator;
    DXRecyclerOperatorBase dxRecyclerOperator;
    private DXRecyclerViewCacheExtension dxRecyclerViewCacheExtension;
    protected int endReachedThreshold;
    private JSONArray exportMethods;
    private JSONObject exposeConfig;
    private boolean exposeUseDefinedExposeUniqueId;
    private boolean fixVerticalScrollConflict;
    private IDXRecyclerOnScrollToPos idxRecyclerOnScrollToPos;
    protected int isOpenLoadMore;
    protected int isOpenPullToRefresh;
    protected int leftGap;
    protected String loadMoreFailText;
    protected String loadMoreLoadingText;
    protected String loadMoreNoMoreDataText;
    private int loadMoreStrategy;
    private int loadMoreTextColor;
    private int loadMoreTextSize;
    private ExposeHelper mExposeHelper;
    private PagerSnapHelper mPagerSnapHelper;
    private boolean mShouldScroll;
    private int mToPosition;
    private DXRecyclerLayoutOnTouchListener onTouchListener;
    private int openPrefetch;
    private JSONObject optimizeConfig;
    private boolean pagingEnabled;
    private int preFetchBatchSize;
    private PullRefreshListener pullRefreshListener;
    private String refreshFailText;
    private String refreshNoDataText;
    private int refreshTextColor;
    private int refreshTextSize;
    protected int rightGap;
    private JSONObject scrollControlConfig;
    private ScrollListener scrollListener;
    private Object videoControlConfig;
    protected int columnCount = 1;
    protected String refreshLoadingText = "加载中...";
    protected String refreshPullText = "下拉即可刷新...";
    protected String refreshReleaseText = "释放即可刷新...";
    private int refreshType = 0;
    private boolean enableTrackStayTime = true;
    private int pagingMode = 0;
    private double exposureSpaceFactor = 0.5d;
    private long exposureTimeFactor = 300;
    private ExposeHelperBuilder.REPEAT_MODE exposeRepeatMode = ExposeHelperBuilder.REPEAT_MODE.NONE;
    private boolean enableLeftGapWhenSingleColumn = true;
    private int defaultLoadMoreStatus = 1;
    private int prefetchType = 0;
    private boolean needItemAnimation = false;
    private int enablePreRender = 0;
    private boolean optimizeConfigDisableAppear = false;
    private boolean optimizeConfigDisableDisAppear = false;
    private boolean optimizeConfigExposureOnWorkThread = false;
    private int startReachedThreshold = -1;
    private int androidSupport = 0;
    private boolean optimizeInsertItemsAndroid = false;
    private boolean streamRenderAndroid = false;
    private int maxStreamRenderCount = 6;
    Map<String, Integer> cellUserId2PositionMap = new HashMap();
    private boolean needScheduleOnPrefetch = true;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LoadMoreStatus {
    }

    @Deprecated
    public DXRecyclerLayout() {
        setOrientation(1);
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new DXRecyclerLayout();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout
    public void setScrollPosition(int i) {
        this.scrollPosition = i;
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout
    public int getScrollPosition() {
        return this.scrollPosition;
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(Object obj) {
        return new DXRecyclerLayout();
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeforeBindChildData() {
        initDataSourceManager();
        initOperator();
        setOrientation(getOrientation());
        List<Object> list = this.dataSource;
        if (list == null || list.size() == 0) {
            DXRemoteLog.remoteLoge("this.dataSource == null || this.dataSource.size() == 0");
        }
        super.onBeforeBindChildData();
        if (!DXConfigCenter.isOpenFixTmallTempScroll()) {
            rebuildMapping(true);
        }
        List<DXWidgetNode> itemWidgetNodes = getItemWidgetNodes();
        if (itemWidgetNodes == null || itemWidgetNodes.size() == 0) {
            List<Object> list2 = this.dataSource;
            if (list2 != null && list2.size() > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("生成的子节点为空，或者数量为 0 。 dataSource: ");
                List<Object> list3 = this.dataSource;
                sb.append(list3 == null ? " null " : Integer.valueOf(list3.size()));
                trackError(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_ON_BEFORE_DATA, sb.toString());
            }
        } else {
            Iterator<DXWidgetNode> it = itemWidgetNodes.iterator();
            while (it.hasNext()) {
                bindSpanCtx(it.next());
            }
        }
        if (isEnablePagingPreRender()) {
            this.dxRecyclerViewCacheExtension = new DXRecyclerViewCacheExtension(getDXRuntimeContext().getBizType());
        } else {
            this.dxRecyclerViewCacheExtension = null;
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onDiff(DXWidgetNode dXWidgetNode) {
        super.onDiff(dXWidgetNode);
        if (DXConfigCenter.isRlCancelOldEventChain()) {
            DXEventChainUtil.cancelOldWidgetEventChain(this, dXWidgetNode);
        }
    }

    public boolean isEventCanceled(DXEvent dXEvent, String str) {
        if (!DXConfigCenter.isRlCancelOldEventChain()) {
            return false;
        }
        boolean zIsEventCanceled = DXEventChainUtil.isEventCanceled(this, dXEvent);
        if (zIsEventCanceled || !DXConfigCenter.isRlEventCancelNotSameNode()) {
            return zIsEventCanceled;
        }
        View nativeView = getDXRuntimeContext().getNativeView();
        if (nativeView == null) {
            return false;
        }
        DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(nativeView);
        if (nodeFromTagWidgetNodeOnView == null || ((DXRecyclerLayout) nodeFromTagWidgetNodeOnView).getReferenceNode() == this) {
            return zIsEventCanceled;
        }
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("RecyclerLayoutTest", "onEvent: " + str + " not same node");
        }
        return true;
    }

    private void bindSpanCtx(DXWidgetNode dXWidgetNode) {
        if (!(dXWidgetNode instanceof DXTemplateWidgetNode) || getDXRuntimeContext().getOpenTracerSpan() == null) {
            return;
        }
        Map<String, String> openTracerContext = DXOpenTracerUtil.getOpenTracerContext(getDXRuntimeContext().getOpenTracerSpan());
        DXTemplateWidgetNode dXTemplateWidgetNode = (DXTemplateWidgetNode) dXWidgetNode;
        if (dXTemplateWidgetNode.getSpan() == null) {
            dXTemplateWidgetNode.setSpan(DXOpenTracerUtil.buildContainerOpenTrackSpan(openTracerContext, "DX", TAG));
        }
    }

    private void rebuildMapping(boolean z) {
        rebuildMapping(z, -1, -1);
    }

    private void rebuildMapping(boolean z, int i, int i2) {
        if (i < 0) {
            this.cellUserId2PositionMap.clear();
        }
        if (this.dataSourceManager == null) {
            return;
        }
        int iMax = Math.max(i, 0);
        int realCount = this.dataSourceManager.getRealCount();
        if (realCount <= 0 || realCount <= iMax) {
            return;
        }
        while (iMax < realCount) {
            rebuildItemIndexMapping(this.dataSourceManager.getItem(iMax), iMax, z);
            iMax++;
        }
    }

    public void rebuildItemIndexMapping(DXWidgetNode dXWidgetNode, int i, boolean z) {
        if (dXWidgetNode instanceof DXTemplateWidgetNode) {
            if (!TextUtils.isEmpty(dXWidgetNode.getUserId())) {
                this.cellUserId2PositionMap.put(dXWidgetNode.getUserId(), Integer.valueOf(i));
            }
            if (z) {
                ((DXTemplateWidgetNode) dXWidgetNode).dataIndex = i;
            }
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public DXWidgetNode queryWTByAutoId(int i) {
        return super.queryWTByAutoId(i);
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public DXWidgetNode queryWTByUserId(String str) {
        return super.queryWTByUserId(str);
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.scroller.IDXScrollableLoadMoreListener
    public void onLoadMore() {
        if (DinamicXEngine.isDebug()) {
            float f = (float) ((Runtime.getRuntime().totalMemory() * 1.0d) / 1048576.0d);
            float fFreeMemory = (float) ((Runtime.getRuntime().freeMemory() * 1.0d) / 1048576.0d);
            String[] strArr = new String[1];
            StringBuilder sb = new StringBuilder();
            sb.append("内存优化");
            sb.append(getDXRuntimeContext().getEngineContext().isUseRLLruDataSource() ? "开" : "关");
            sb.append(" dataSource ");
            List<Object> list = this.dataSource;
            sb.append(list == null ? "null" : Integer.valueOf(list.size()));
            sb.append(" / totalMem ");
            sb.append(f);
            sb.append(" / freeMem ");
            sb.append(fFreeMemory);
            strArr[0] = sb.toString();
            DXLog.m78478i("RLMemPerf", strArr);
        }
        if (this.loadMoreStrategy != 2) {
            updateLoadMoreStatus(2);
        }
        postOnLoadMoreEvent();
    }

    private void postOnLoadMoreEvent() {
        postEvent(new DXRecyclerLayoutLoadMoreEvent(this.userId));
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public boolean onEvent(DXEvent dXEvent) {
        if (dXEvent instanceof DXMsgCenterEvent) {
            DXMsgCenterEvent dXMsgCenterEvent = (DXMsgCenterEvent) dXEvent;
            if (dXMsgCenterEvent.getType().equalsIgnoreCase(DXMsgConstant.DX_MSG_TYPE_GENERAL)) {
                String method = dXMsgCenterEvent.getMethod();
                JSONObject params = dXMsgCenterEvent.getParams();
                boolean zOnPullLoadMore = false;
                if (params == null) {
                    return false;
                }
                FalcoAbilitySpan abilitySpanFromParams = getAbilitySpanFromParams(params);
                DXOpenTracerUtil.setTracerTag(abilitySpanFromParams, MSG_METHOD_UPDATE_CURRENT, "start");
                if (isEventCanceled(dXEvent, method)) {
                    return true;
                }
                method.hashCode();
                switch (method) {
                    case "DXRecyclerLayout#pullLoadMore":
                        zOnPullLoadMore = onPullLoadMore(params);
                        break;
                    case "DXRecyclerLayout#insertItemsByOffset":
                        DXRecyclerOperatorBase dXRecyclerOperatorBase = this.dxRecyclerOperator;
                        if (dXRecyclerOperatorBase != null) {
                            zOnPullLoadMore = dXRecyclerOperatorBase.insertItemsByOffset(this, params, abilitySpanFromParams);
                            break;
                        }
                        break;
                    case "DXRecyclerLayout#appendItems":
                        DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
                        if (dXDataSourceBaseManager != null && this.dataSource != dXDataSourceBaseManager.getDataSource() && !DXScreenConfig.isPhone()) {
                            this.dataSource = this.dataSourceManager.getDataSource();
                        }
                        DXRecyclerOperatorBase dXRecyclerOperatorBase2 = this.dxRecyclerOperator;
                        if (dXRecyclerOperatorBase2 != null) {
                            dXRecyclerOperatorBase2.appendItems(this, params, abilitySpanFromParams);
                        }
                        return true;
                    case "DXRecyclerLayout#refreshData":
                        zOnPullLoadMore = refreshData(params);
                        break;
                    case "DXRecyclerLayout#updateAll":
                        DXRecyclerOperatorBase dXRecyclerOperatorBase3 = this.dxRecyclerOperator;
                        if (dXRecyclerOperatorBase3 != null) {
                            zOnPullLoadMore = dXRecyclerOperatorBase3.updateAll(this, params, abilitySpanFromParams);
                            break;
                        }
                        break;
                    case "DXRecyclerLayout#deleteItems":
                        DXRecyclerOperatorBase dXRecyclerOperatorBase4 = this.dxRecyclerOperator;
                        if (dXRecyclerOperatorBase4 != null) {
                            dXRecyclerOperatorBase4.deleteItems(this, params);
                        }
                        return true;
                    case "DXRecyclerLayout#updateCurrent":
                        DXRecyclerOperatorBase dXRecyclerOperatorBase5 = this.dxRecyclerOperator;
                        if (dXRecyclerOperatorBase5 != null) {
                            zOnPullLoadMore = dXRecyclerOperatorBase5.updateCurrent(this, params, false, (FalcoSpan) abilitySpanFromParams);
                            break;
                        }
                        break;
                    case "DXRecyclerLayout#updateItems":
                        DXRecyclerOperatorBase dXRecyclerOperatorBase6 = this.dxRecyclerOperator;
                        if (dXRecyclerOperatorBase6 != null) {
                            zOnPullLoadMore = dXRecyclerOperatorBase6.updateItems(this, params);
                            break;
                        }
                        break;
                    case "DXRecyclerLayout#updateStyle":
                        zOnPullLoadMore = updateStyle(params);
                        break;
                    case "DXRecyclerLayout#insertItems":
                        DXRecyclerOperatorBase dXRecyclerOperatorBase7 = this.dxRecyclerOperator;
                        if (dXRecyclerOperatorBase7 != null) {
                            zOnPullLoadMore = dXRecyclerOperatorBase7.insertItems(this, params, abilitySpanFromParams);
                            break;
                        }
                        break;
                    case "DXRecyclerLayout#refresh":
                        zOnPullLoadMore = onRefresh(params);
                        break;
                    case "DXRecyclerLayout#modifyCurrentItemData":
                        DXRecyclerOperatorBase dXRecyclerOperatorBase8 = this.dxRecyclerOperator;
                        if (dXRecyclerOperatorBase8 != null) {
                            zOnPullLoadMore = dXRecyclerOperatorBase8.updateCurrent(this, params, true, (FalcoSpan) abilitySpanFromParams);
                            break;
                        }
                        break;
                    case "DXRecyclerLayout#loadMore":
                        zOnPullLoadMore = onLoadMore(params);
                        break;
                }
                DXOpenTracerUtil.setTracerTag(abilitySpanFromParams, method, "end " + zOnPullLoadMore);
                DXOpenTracerUtil.openTracerFinish(abilitySpanFromParams);
                return zOnPullLoadMore;
            }
        }
        return super.onEvent(dXEvent);
    }

    public void updateItemWithData(Object obj, int i, FalcoSpan falcoSpan) {
        DXWidgetNode dXWidgetNodeGenerateItemWithData;
        List<Object> list = this.dataSource;
        if (list != null && i >= 0 && i < list.size()) {
            this.dataSource.set(i, obj);
        }
        if (isItemsNull() || i < 0 || i >= getRealCount() || (dXWidgetNodeGenerateItemWithData = generateItemWithData(obj, this.originWidgetNodes, i, falcoSpan)) == null) {
            return;
        }
        setItem(i, dXWidgetNodeGenerateItemWithData);
    }

    private void parseFieldNamePathQueue(String str, Queue<String> queue) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, " .[]", false);
        while (stringTokenizer.hasMoreTokens()) {
            queue.offer(stringTokenizer.nextToken());
        }
    }

    private boolean refreshData(JSONObject jSONObject) {
        String str;
        FalcoAbilitySpan abilitySpanFromParams = getAbilitySpanFromParams(jSONObject);
        JSONArray jSONArray = null;
        try {
            jSONArray = jSONObject.getJSONArray("data");
            if (jSONArray == null || jSONArray.size() <= 0) {
                DXOpenTracerUtil.setTracerTag(abilitySpanFromParams, MSG_METHOD_REFRESH_DATA, " dataSize null or 0");
            } else {
                if (getExposeHelper() != null) {
                    this.mExposeHelper.setSourceData(jSONArray);
                }
                triggerStayTime();
                clearExposureCache();
                DXOpenTracerUtil.setTracerTag(abilitySpanFromParams, MSG_METHOD_REFRESH_DATA, "dataSize:" + jSONArray.size());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        if (this.loadMoreStrategy == 0) {
            resetLoadMoreStatus();
        }
        if (JSONUtils.getBoolean("resetScroll", jSONObject, Boolean.FALSE).booleanValue() && getScrollListener() != null) {
            getScrollListener().reset();
        }
        reloadRecycler(jSONArray, abilitySpanFromParams);
        List<DXWidgetNode> itemWidgetNodes = getItemWidgetNodes();
        if (itemWidgetNodes == null) {
            str = "null";
        } else {
            str = " itemSize " + itemWidgetNodes.size() + "";
        }
        DXOpenTracerUtil.setTracerTag(abilitySpanFromParams, MSG_METHOD_REFRESH_DATA, str);
        DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.1
            @Override // java.lang.Runnable
            public void run() {
                DXRecyclerLayout.this.resumeStayTime();
            }
        }, 300L);
        isRefreshControlConfig();
        return true;
    }

    private void isRefreshControlConfig() {
        Object obj = this.videoControlConfig;
        if (obj != null && (obj instanceof DXVideoControlConfig) && ((DXVideoControlConfig) obj).getIsRefreshVideoPlayControl()) {
            stopVideoPlayControl();
            triggerVideoPlayControl();
        }
    }

    private boolean onRefresh(@NonNull JSONObject jSONObject) {
        WaterfallLayout waterfallLayout;
        String string = jSONObject.getString("status");
        string.hashCode();
        if (string.equals(LOAD_MORE_STOPED)) {
            WaterfallLayout waterfallLayout2 = this.waterfallLayout;
            if (waterfallLayout2 == null) {
                return false;
            }
            waterfallLayout2.stopRefresh();
            return true;
        }
        if (!string.equals("triggered") || (waterfallLayout = this.waterfallLayout) == null) {
            return false;
        }
        waterfallLayout.startRefresh();
        return true;
    }

    private boolean onLoadMore(@NonNull JSONObject jSONObject) {
        String string = jSONObject.getString("status");
        string.hashCode();
        switch (string) {
            case "stopped":
                return updateLoadMoreStatus(4);
            case "failed":
                return updateLoadMoreStatus(3);
            case "noMore":
                return updateLoadMoreStatus(5);
            case "empty":
                return updateLoadMoreStatus(6);
            case "loading":
                return updateLoadMoreStatus(2);
            default:
                return false;
        }
    }

    private boolean onPullLoadMore(@NonNull JSONObject jSONObject) {
        String string = jSONObject.getString("status");
        string.hashCode();
        switch (string) {
            case "stopped":
                return updatePullLoadMoreStatus(4);
            case "failed":
                return updatePullLoadMoreStatus(3);
            case "noMore":
                return updatePullLoadMoreStatus(5);
            case "loading":
                return updatePullLoadMoreStatus(2);
            default:
                return false;
        }
    }

    public int getEndReachedThreshold() {
        return this.endReachedThreshold;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void notifyData(RecyclerView.Adapter adapter, String str, int i, int i2, String str2) {
        byte b;
        if (adapter == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(str) && !"all".equals(str) && i >= 0 && !TextUtils.isEmpty(str2)) {
                if (!str.equals(REFRESH_TYPE_PART)) {
                    adapter.notifyDataSetChanged();
                    return;
                }
                switch (str2.hashCode()) {
                    case -1472811200:
                        b = !str2.equals(MSG_METHOD_APPEND_ITEMS) ? (byte) -1 : (byte) 3;
                        break;
                    case -708482225:
                        if (str2.equals(MSG_METHOD_DELETE_ITEMS)) {
                            b = 0;
                            break;
                        }
                        break;
                    case -232077206:
                        if (str2.equals(MSG_METHOD_UPDATE_CURRENT)) {
                            b = 1;
                            break;
                        }
                        break;
                    case -160105743:
                        if (str2.equals(MSG_METHOD_UPDATE_ITEMS)) {
                            b = 2;
                            break;
                        }
                        break;
                    case 310191873:
                        if (str2.equals(MSG_METHOD_INSERT_ITEMS)) {
                            b = 4;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                if (b == 0) {
                    ((RecyclerAdapter) adapter).setUpStickyPosition();
                    adapter.notifyItemRangeRemoved(i, i2);
                    return;
                }
                if (b == 1 || b == 2) {
                    adapter.notifyItemRangeChanged(i, i2);
                    return;
                }
                if (b == 3) {
                    adapter.notifyItemRangeInserted(i, i2);
                    return;
                }
                if (b == 4) {
                    adapter.notifyItemInserted(i);
                    if (this.optimizeInsertItemsAndroid) {
                        adapter.notifyItemRangeChanged(i, this.dataSource.size() - i);
                        return;
                    }
                    return;
                }
                adapter.notifyDataSetChanged();
                return;
            }
            ((RecyclerAdapter) adapter).setUpStickyPosition();
            adapter.notifyDataSetChanged();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    private DXTemplateWidgetNode getParentTemplateWidgetNode(DXWidgetNode dXWidgetNode) {
        return DXRecyclerTemplateUtil.getParentTemplateWidgetNode(dXWidgetNode);
    }

    public int getDataIndex(DXWidgetNode dXWidgetNode) {
        DXTemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode(dXWidgetNode);
        if (parentTemplateWidgetNode == null || parentTemplateWidgetNode.getDXRuntimeContext() == null) {
            return -1;
        }
        return parentTemplateWidgetNode.dataIndex;
    }

    public int getCellIndexByTemplateUserId(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (this.cellUserId2PositionMap.containsKey(str)) {
            return this.cellUserId2PositionMap.get(str).intValue();
        }
        return -2;
    }

    public Map<String, Integer> getCellUserId2PositionMap() {
        return this.cellUserId2PositionMap;
    }

    private void refresh() {
        refresh(false, "all", -1, 0, null, true);
    }

    private void refresh(String str, int i, int i2, String str2) {
        refresh(false, str, i, i2, str2, true);
    }

    private void refresh(String str, int i, int i2, String str2, boolean z) {
        refresh(false, str, i, i2, str2, z);
    }

    public void refresh(final boolean z, final String str, final int i, final int i2, final String str2, boolean z2) {
        try {
            if (this.waterfallLayout != null) {
                triggerExposure();
                this.waterfallLayout.setReachBottomEdge(false);
                RecyclerView recycler = this.waterfallLayout.getRecycler();
                if (recycler == null) {
                    return;
                }
                final RecyclerView.Adapter adapter = recycler.getAdapter();
                if (!(adapter instanceof RecyclerAdapter)) {
                    return;
                }
                if (DXConfigCenter.isRlRefreshPerfWhiteList(getDXRuntimeContext().getBizType())) {
                    if (!recycler.isComputingLayout()) {
                        if (z) {
                            setDataSource((RecyclerAdapter) adapter, getItemWidgetNodes());
                        }
                        notifyData(adapter, str, i, i2, str2);
                    } else {
                        DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (z) {
                                    DXRecyclerLayout dXRecyclerLayout = DXRecyclerLayout.this;
                                    dXRecyclerLayout.setDataSource((RecyclerAdapter) adapter, dXRecyclerLayout.getItemWidgetNodes());
                                }
                                DXRecyclerLayout.this.notifyData(adapter, str, i, i2, str2);
                            }
                        });
                    }
                } else if (recycler.getScrollState() == 0 && !recycler.isComputingLayout()) {
                    if (z) {
                        setDataSource((RecyclerAdapter) adapter, getItemWidgetNodes());
                    }
                    notifyData(adapter, str, i, i2, str2);
                } else {
                    DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (z) {
                                DXRecyclerLayout dXRecyclerLayout = DXRecyclerLayout.this;
                                dXRecyclerLayout.setDataSource((RecyclerAdapter) adapter, dXRecyclerLayout.getItemWidgetNodes());
                            }
                            DXRecyclerLayout.this.notifyData(adapter, str, i, i2, str2);
                        }
                    });
                }
                DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.4
                    @Override // java.lang.Runnable
                    public void run() {
                        DXRecyclerLayout.this.addVisibleStayTag();
                    }
                }, 100L);
            }
            if (getExposeHelper() != null) {
                this.mExposeHelper.setSourceData(this.dataSource);
            }
            if (z2) {
                rebuildMapping(true, i, i2);
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    private void refreshWithRange(final boolean z) {
        final RecyclerView.Adapter adapter;
        try {
            WaterfallLayout waterfallLayout = this.waterfallLayout;
            if (waterfallLayout != null) {
                RecyclerView recycler = waterfallLayout.getRecycler();
                if (recycler != null && (adapter = recycler.getAdapter()) != null && (adapter instanceof RecyclerAdapter)) {
                    if (recycler.getScrollState() != 0 || recycler.isComputingLayout()) {
                        DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.5
                            @Override // java.lang.Runnable
                            public void run() {
                                if (z) {
                                    DXRecyclerLayout dXRecyclerLayout = DXRecyclerLayout.this;
                                    dXRecyclerLayout.setDataSource((RecyclerAdapter) adapter, dXRecyclerLayout.getItemWidgetNodes());
                                }
                            }
                        });
                    } else if (z) {
                        setDataSource((RecyclerAdapter) adapter, getItemWidgetNodes());
                    }
                }
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout
    public boolean updateLoadMoreStatus(int i) {
        RecyclerView recycler;
        RecyclerAdapter recyclerAdapter;
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout == null || (recycler = waterfallLayout.getRecycler()) == null || (recyclerAdapter = (RecyclerAdapter) recycler.getAdapter()) == null) {
            return false;
        }
        recyclerAdapter.updateStatus(i);
        return true;
    }

    public boolean updatePullLoadMoreStatus(int i) {
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout == null) {
            return false;
        }
        if (i == 4) {
            waterfallLayout.stopPullLoadMore();
            return true;
        }
        if (i == 3) {
            waterfallLayout.failPullLoadMore();
            return true;
        }
        if (i == 5) {
            waterfallLayout.noDataPullLoadMore();
            return true;
        }
        if (i != 2) {
            return true;
        }
        waterfallLayout.startPullLoadMore();
        return true;
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void bindRuntimeContext(DXRuntimeContext dXRuntimeContext, boolean z) {
        super.bindRuntimeContext(dXRuntimeContext, z);
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        DXDataSourceBaseManager dXDataSourceBaseManager;
        if (dXWidgetNode instanceof DXRecyclerLayout) {
            super.onClone(dXWidgetNode, z);
            DXRecyclerLayout dXRecyclerLayout = (DXRecyclerLayout) dXWidgetNode;
            this.androidDisableStickyRecycle = dXRecyclerLayout.androidDisableStickyRecycle;
            this.columnCount = dXRecyclerLayout.columnCount;
            this.columnGap = dXRecyclerLayout.columnGap;
            this.disableBounces = dXRecyclerLayout.disableBounces;
            this.isOpenLoadMore = dXRecyclerLayout.isOpenLoadMore;
            this.loadMoreFailText = dXRecyclerLayout.loadMoreFailText;
            this.loadMoreLoadingText = dXRecyclerLayout.loadMoreLoadingText;
            this.loadMoreNoMoreDataText = dXRecyclerLayout.loadMoreNoMoreDataText;
            this.dataSource = dXRecyclerLayout.dataSource;
            if (DXConfigCenter.isFixDatasourceManagerClone()) {
                this.dataSourceManager = dXRecyclerLayout.dataSourceManager;
            }
            setItemWidgetNodes(dXRecyclerLayout.getItemWidgetNodes());
            this.appearWidgets = dXRecyclerLayout.appearWidgets;
            this.disableBounces = dXRecyclerLayout.disableBounces;
            this.endReachedThreshold = dXRecyclerLayout.endReachedThreshold;
            this.isOpenLoadMore = dXRecyclerLayout.isOpenLoadMore;
            this.isOpenPullToRefresh = dXRecyclerLayout.isOpenPullToRefresh;
            this.leftGap = dXRecyclerLayout.leftGap;
            this.loadMoreTextColor = dXRecyclerLayout.loadMoreTextColor;
            this.loadMoreTextSize = dXRecyclerLayout.loadMoreTextSize;
            this.refreshLoadingText = dXRecyclerLayout.refreshLoadingText;
            this.refreshPullText = dXRecyclerLayout.refreshPullText;
            this.refreshReleaseText = dXRecyclerLayout.refreshReleaseText;
            this.refreshFailText = dXRecyclerLayout.refreshFailText;
            this.refreshNoDataText = dXRecyclerLayout.refreshNoDataText;
            this.refreshTextColor = dXRecyclerLayout.refreshTextColor;
            this.refreshTextSize = dXRecyclerLayout.refreshTextSize;
            this.refreshType = dXRecyclerLayout.refreshType;
            this.rightGap = dXRecyclerLayout.rightGap;
            this.scrollControlConfig = dXRecyclerLayout.scrollControlConfig;
            this.scrollListener = dXRecyclerLayout.scrollListener;
            this.exposureTimeFactor = dXRecyclerLayout.exposureTimeFactor;
            this.exposureSpaceFactor = dXRecyclerLayout.exposureSpaceFactor;
            ExposeHelper exposeHelper = dXRecyclerLayout.mExposeHelper;
            this.mExposeHelper = exposeHelper;
            this.enableLeftGapWhenSingleColumn = dXRecyclerLayout.enableLeftGapWhenSingleColumn;
            this.defaultLoadMoreStatus = dXRecyclerLayout.defaultLoadMoreStatus;
            this.idxRecyclerOnScrollToPos = dXRecyclerLayout.idxRecyclerOnScrollToPos;
            this.enableTrackStayTime = dXRecyclerLayout.enableTrackStayTime;
            if (exposeHelper != null) {
                exposeHelper.setSourceData(this.dataSource);
            }
            this.openPrefetch = dXRecyclerLayout.openPrefetch;
            this.preFetchBatchSize = dXRecyclerLayout.preFetchBatchSize;
            this.startReachedThreshold = dXRecyclerLayout.startReachedThreshold;
            this.needItemAnimation = dXRecyclerLayout.needItemAnimation;
            this.fixVerticalScrollConflict = dXRecyclerLayout.fixVerticalScrollConflict;
            this.videoControlConfig = dXRecyclerLayout.videoControlConfig;
            this.adapterType = dXRecyclerLayout.adapterType;
            if (!DXConfigCenter.isFixDatasourceManagerClone()) {
                this.dataSourceManager = dXRecyclerLayout.dataSourceManager;
            }
            DXRecyclerOperatorBase dXRecyclerOperatorBase = dXRecyclerLayout.dxRecyclerOperator;
            if (dXRecyclerOperatorBase != null) {
                this.dxRecyclerOperator = dXRecyclerOperatorBase;
            }
            DXRecyclerJsOperator dXRecyclerJsOperator = dXRecyclerLayout.dxRecyclerJsOperator;
            if (dXRecyclerJsOperator != null) {
                this.dxRecyclerJsOperator = dXRecyclerJsOperator;
            }
            this.androidSupport = dXRecyclerLayout.androidSupport;
            this.pagingEnabled = dXRecyclerLayout.pagingEnabled;
            this.pagingMode = dXRecyclerLayout.pagingMode;
            this.mPagerSnapHelper = dXRecyclerLayout.mPagerSnapHelper;
            this.dxRecyclerViewCacheExtension = dXRecyclerLayout.dxRecyclerViewCacheExtension;
            this.exposeConfig = dXRecyclerLayout.exposeConfig;
            this.exposeRepeatMode = dXRecyclerLayout.exposeRepeatMode;
            this.enablePreRender = dXRecyclerLayout.enablePreRender;
            this.loadMoreStrategy = dXRecyclerLayout.loadMoreStrategy;
            if (!DXScreenConfig.isPhone() && this.dataSource == null && (dXDataSourceBaseManager = this.dataSourceManager) != null && dXDataSourceBaseManager.getDataSource() != null) {
                this.dataSource = this.dataSourceManager.getDataSource();
            }
            this.exposeUseDefinedExposeUniqueId = dXRecyclerLayout.exposeUseDefinedExposeUniqueId;
            this.optimizeConfig = dXRecyclerLayout.optimizeConfig;
            this.optimizeConfigDisableAppear = dXRecyclerLayout.optimizeConfigDisableDisAppear;
            this.optimizeConfigDisableAppear = dXRecyclerLayout.optimizeConfigDisableAppear;
            this.optimizeConfigExposureOnWorkThread = dXRecyclerLayout.optimizeConfigExposureOnWorkThread;
            this.prefetchType = dXRecyclerLayout.prefetchType;
            this.needScheduleOnPrefetch = dXRecyclerLayout.needScheduleOnPrefetch;
            this.optimizeInsertItemsAndroid = dXRecyclerLayout.optimizeInsertItemsAndroid;
            this.streamRenderAndroid = dXRecyclerLayout.streamRenderAndroid;
            this.maxStreamRenderCount = dXRecyclerLayout.maxStreamRenderCount;
        }
    }

    public int getColumnCount() {
        return this.columnCount;
    }

    public int getColumnGap() {
        return this.columnGap;
    }

    public int getLeftGap() {
        return this.leftGap;
    }

    public int getRightGap() {
        return this.rightGap;
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public JSONArray exportMethods() {
        if (this.exportMethods == null) {
            this.exportMethods = new JSONArray() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.6
                {
                    add("insert");
                    add("remove");
                    add("append");
                    add(C25842a.f78984d);
                    add(ProtocolConst.KEY_RELOAD);
                    add("stopLoading");
                    add("finishedLoading");
                    add("beginUpdates");
                    add("endUpdates");
                    add("scrollTo");
                }
            };
            this.exportMethods.addAll(super.exportMethods());
        }
        return this.exportMethods;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public JSONObject invokeRefMethod(String str, JSONArray jSONArray) {
        str.hashCode();
        switch (str) {
            case "stopPullLoading":
                updatePullLoadMoreStatus(4);
                return null;
            case "append":
                this.dxRecyclerJsOperator.appendItemsByRef(this, jSONArray);
                return null;
            case "insert":
                this.dxRecyclerJsOperator.insertItemsByRef(this, jSONArray);
                return null;
            case "finishedLoading":
                updateLoadMoreStatus(5);
                return null;
            case "beginUpdates":
            case "endUpdates":
                return null;
            case "stopLoading":
                updateLoadMoreStatus(4);
                WaterfallLayout waterfallLayout = this.waterfallLayout;
                if (waterfallLayout != null) {
                    waterfallLayout.stopRefresh();
                }
                return null;
            case "reload":
                if (jSONArray != null && jSONArray.size() > 0) {
                    Object obj = jSONArray.get(0);
                    if (obj == null) {
                        reloadRecycler(null, null);
                    } else if (obj instanceof JSONArray) {
                        reloadRecycler((JSONArray) obj, null);
                    }
                }
                return null;
            case "remove":
                this.dxRecyclerJsOperator.removeItemsByRef(this, jSONArray);
                return null;
            case "update":
                this.dxRecyclerJsOperator.updateItemsByRef(this, jSONArray);
                return null;
            case "scrollTo":
                scrollTo(jSONArray);
                return null;
            case "finishedPullLoading":
                updatePullLoadMoreStatus(5);
                return super.invokeRefMethod(str, jSONArray);
            default:
                return super.invokeRefMethod(str, jSONArray);
        }
    }

    private void scrollTo(JSONArray jSONArray) {
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout == null || waterfallLayout.getRecycler() == null || jSONArray == null || jSONArray.size() <= 0 || !(jSONArray.get(0) instanceof Integer)) {
            return;
        }
        int iIntValue = ((Integer) jSONArray.get(0)).intValue();
        if (jSONArray.size() <= 1 || !(jSONArray.get(1) instanceof Boolean) || jSONArray.getBooleanValue(1)) {
            smoothMoveToPosition(this.waterfallLayout.getRecycler(), iIntValue);
            return;
        }
        this.waterfallLayout.getRecycler().scrollToPosition(iIntValue);
        if (this.waterfallLayout.getRecycler().getLayoutManager() instanceof StaggeredGridLayoutManager) {
            ((StaggeredGridLayoutManager) this.waterfallLayout.getRecycler().getLayoutManager()).scrollToPositionWithOffset(iIntValue, 0);
        }
    }

    private void smoothMoveToPosition(RecyclerView recyclerView, int i) {
        if (recyclerView == null) {
            return;
        }
        int childLayoutPosition = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(0));
        int childLayoutPosition2 = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(recyclerView.getChildCount() - 1));
        if (i < childLayoutPosition) {
            recyclerView.smoothScrollToPosition(i);
            return;
        }
        if (i <= childLayoutPosition2) {
            int i2 = i - childLayoutPosition;
            if (i2 < 0 || i2 >= recyclerView.getChildCount()) {
                return;
            }
            recyclerView.smoothScrollBy(0, recyclerView.getChildAt(i2).getTop());
            return;
        }
        recyclerView.smoothScrollToPosition(i);
        this.mToPosition = i;
        this.mShouldScroll = true;
    }

    public void triggerScrollToWhenScrollByFinish(RecyclerView recyclerView) {
        if (this.mShouldScroll) {
            this.mShouldScroll = false;
            smoothMoveToPosition(recyclerView, this.mToPosition);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void sendBroadcastEvent(DXEvent dXEvent) {
        if (DXConfigCenter.enableAutoPlayControlForRLEvent()) {
            if (dXEvent.getEventId() == DXHashConstant.DX_VIEW_EVENT_ON_APPEAR) {
                triggerVideoPlayControl();
            } else if (dXEvent.getEventId() == DXHashConstant.DX_VIEW_EVENT_ON_DISAPPEAR) {
                stopVideoPlayControl();
            }
        }
        super.sendBroadcastEvent(dXEvent);
    }

    public void updateItem(DXTemplateWidgetNode dXTemplateWidgetNode) {
        DXDataSourceBaseManager dXDataSourceBaseManager;
        int iIndexOfItem;
        if (dXTemplateWidgetNode == null || (dXDataSourceBaseManager = this.dataSourceManager) == null || (iIndexOfItem = dXDataSourceBaseManager.indexOfItem(dXTemplateWidgetNode)) < 0 || dXTemplateWidgetNode.getDXRuntimeContext() == null || !(dXTemplateWidgetNode.getDXRuntimeContext().getSubData() instanceof JSONObject)) {
            return;
        }
        updateItemWithData((JSONObject) dXTemplateWidgetNode.getDXRuntimeContext().getSubData(), iIndexOfItem, null);
        refresh();
    }

    private void reloadRecycler(JSONArray jSONArray, FalcoAbilitySpan falcoAbilitySpan) {
        initDataSourceManager();
        initOperator();
        this.dataSource = jSONArray;
        setItemWidgetNodes(generateWidgetNodeByData(jSONArray, this.originWidgetNodes, 0, jSONArray.size(), falcoAbilitySpan));
        if (DXConfigCenter.isOpenFixTmallTempScroll()) {
            refresh(true, "all", -1, 0, null, false);
        } else {
            refresh(true, "all", -1, 0, null, true);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        postEvent(new DXEvent(5288680013941347641L));
        DXEngineConfig config = getDXRuntimeContext().getEngineContext().getConfig();
        DXContainerBaseConfig dxContainerBaseConfig = config == null ? null : config.getDxContainerBaseConfig();
        WaterfallLayout.Builder builder = new WaterfallLayout.Builder();
        DXNestedScrollerView dxNestedScrollerView = getDXRuntimeContext().getRootView().getDxNestedScrollerView(getDXRuntimeContext());
        if (dxNestedScrollerView != null) {
            dxNestedScrollerView.setFixVerticalScrollConflict(this.fixVerticalScrollConflict);
        }
        boolean zIsUseNewRefreshLayout = false;
        this.waterfallLayout = builder.columnCount(this.columnCount).columnGap(this.columnGap).marginLeft(getMarginLeft()).marginRight(getMarginRight()).leftGap(this.leftGap).rightGap(this.rightGap).disableBounces(this.disableBounces == 1).enablePullRefresh(isEnablePullToRefresh()).enablePullLoadMore(isEnablePullLoadMore()).refreshTips(createRefreshTips()).refreshTipColor(this.refreshTextColor).refreshTipSize(this.refreshTextSize).tbAbsRefreshHeader(dxContainerBaseConfig != null ? dxContainerBaseConfig.getRefreshHeaderView(getUserId()) : null).dxAbsRefreshHeader(createDXAbsRefreshHeader(dxContainerBaseConfig)).dxNestedScrollerView(dxNestedScrollerView).enableLeftGapWhenSingleColumn(this.enableLeftGapWhenSingleColumn).needItemAnimation(this.needItemAnimation).withOrientation(getOrientation()).disableStickyRecycler(this.androidDisableStickyRecycle).withContainerBaseConfig(dxContainerBaseConfig).bizType(getDXRuntimeContext().getBizType()).build();
        if (getDXRuntimeContext() != null && getDXRuntimeContext().getEngineContext() != null) {
            zIsUseNewRefreshLayout = getDXRuntimeContext().getEngineContext().isUseNewRefreshLayout();
        }
        View viewCreateView = this.waterfallLayout.createView(context, zIsUseNewRefreshLayout);
        viewCreateView.setTag(C19660R.id.dx_recycler_layout_view_tag, this.waterfallLayout);
        this.pullRefreshListener = new PullRefreshListener(this);
        ScrollListener scrollListener = new ScrollListener(this.androidSupport, this);
        this.scrollListener = scrollListener;
        scrollListener.setScrollControlConfig(this.scrollControlConfig, getDXRuntimeContext());
        if (dxContainerBaseConfig != null) {
            this.scrollListener.addExtraListener(dxContainerBaseConfig.getExtraScrollerListener(getUserId()));
            this.pullRefreshListener.addExtraListener(dxContainerBaseConfig.getExtraPullRefreshListener(getUserId()));
        }
        this.waterfallLayout.setOnRefreshListener(this.pullRefreshListener);
        this.waterfallLayout.setOnScrollListener(this.scrollListener);
        initExpose(this.waterfallLayout.getRecycler());
        initVideoPlayControl(this.waterfallLayout.getRecycler());
        return viewCreateView;
    }

    private String[] createRefreshTips() {
        return new String[]{this.refreshPullText, this.refreshReleaseText, this.refreshLoadingText, "刷新完成", this.refreshFailText, this.refreshNoDataText};
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeginParser(boolean z) {
        super.onBeginParser(z);
    }

    private DXAbsRefreshHeader createDXAbsRefreshHeader(DXContainerBaseConfig dXContainerBaseConfig) {
        DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
        if (dXRuntimeContext == null || dXRuntimeContext.getEngineContext() == null || !dXRuntimeContext.getEngineContext().isUseNewRefreshLayout() || !isEnablePullLoadMore() || dXContainerBaseConfig == null) {
            return null;
        }
        return new DXLoadMoreHeader(getDXRuntimeContext().getContext(), dXContainerBaseConfig.getOnRefreshLoadMoreView(dXRuntimeContext.getContext(), this.userId));
    }

    private void initVideoPlayControl(RecyclerView recyclerView) {
        if (recyclerView == null) {
            return;
        }
        try {
            DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
            DXVideoControlManager dxVideoControlManager = dXRuntimeContext.getEngineContext().getEngine().getDxVideoControlManager();
            if (dxVideoControlManager != null && isEnableVideoControl() && dxVideoControlManager.isEnableVideoControl()) {
                String str = (TextUtils.isEmpty(dXRuntimeContext.getBizType()) ? "" : dXRuntimeContext.getBizType()) + "_" + (TextUtils.isEmpty(this.userId) ? TAG : this.userId);
                dxVideoControlManager.makeVideoControl(recyclerView, (DXVideoControlConfig) this.videoControlConfig, str);
                dxVideoControlManager.start(recyclerView, str);
            }
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
        }
    }

    private void initScrollListener() {
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout != null && (waterfallLayout.getOnScrollListener() instanceof ScrollListener)) {
            ScrollListener scrollListener = (ScrollListener) this.waterfallLayout.getOnScrollListener();
            this.scrollListener = scrollListener;
            scrollListener.setScrollControlConfig(this.scrollControlConfig, getDXRuntimeContext());
            this.scrollListener.reset();
            return;
        }
        DXEngineConfig config = getDXRuntimeContext().getEngineContext().getConfig();
        DXContainerBaseConfig dxContainerBaseConfig = config == null ? null : config.getDxContainerBaseConfig();
        ScrollListener scrollListener2 = new ScrollListener(this.androidSupport, this);
        this.scrollListener = scrollListener2;
        scrollListener2.setScrollControlConfig(this.scrollControlConfig, getDXRuntimeContext());
        if (dxContainerBaseConfig != null) {
            this.scrollListener.addExtraListener(dxContainerBaseConfig.getExtraScrollerListener(getUserId()));
            this.pullRefreshListener.addExtraListener(dxContainerBaseConfig.getExtraPullRefreshListener(getUserId()));
        }
        this.waterfallLayout.setOnScrollListener(this.scrollListener);
    }

    private void initOnTouchListener() {
        if (isV4Node()) {
            if (getDxv4Properties().getEventPropertyMap() == null) {
                return;
            }
            if (getDxv4Properties().getEventPropertyMap().get(DXHashConstant.DX_VIEWEVENT_ONTAP) == null && getDxv4Properties().getEventPropertyMap().get(DXHashConstant.DX_VIEWEVENT_ONLONGTAP) == null) {
                return;
            }
        } else {
            if (getEventHandlersExprNode() == null) {
                return;
            }
            if (getEventHandlersExprNode().get(DXHashConstant.DX_VIEWEVENT_ONTAP) == null && getEventHandlersExprNode().get(DXHashConstant.DX_VIEWEVENT_ONLONGTAP) == null) {
                return;
            }
        }
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout != null && (waterfallLayout.getOnTouchListener() instanceof DXRecyclerLayoutOnTouchListener)) {
            DXRecyclerLayoutOnTouchListener onTouchListener = this.waterfallLayout.getOnTouchListener();
            this.onTouchListener = onTouchListener;
            onTouchListener.setRecyclerLayout(this);
        } else {
            DXRecyclerLayoutOnTouchListener dXRecyclerLayoutOnTouchListener = new DXRecyclerLayoutOnTouchListener(this);
            this.onTouchListener = dXRecyclerLayoutOnTouchListener;
            this.waterfallLayout.setOnTouchListener(dXRecyclerLayoutOnTouchListener);
        }
    }

    public void postOnStartReachedEvent() {
        if (this.waterfallLayout != null && isEnablePullLoadMore()) {
            if (this.waterfallLayout.isPullLoading() || this.waterfallLayout.isPullNoData()) {
                return;
            } else {
                this.waterfallLayout.startPullLoadMore();
            }
        }
        postEvent(new DXEvent(DXRECYCLERLAYOUT_ONSTARTREACHED));
    }

    public RecyclerView getRecyclerView() {
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout != null) {
            return waterfallLayout.getRecycler();
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        RecyclerView recycler;
        getDXRuntimeContext().getEngineContext().getEngine().getConfig();
        super.onRenderView(context, view);
        if (view == null) {
            return;
        }
        if (getChildrenCount() > 0) {
            DXWidgetNode widgetNode = getDXRuntimeContext().getWidgetNode();
            if (widgetNode == null) {
                return;
            }
            widgetNode.removeAllChild();
            removeAllChild();
        }
        if (this.waterfallLayout == null) {
            Object tag = view.getTag(C19660R.id.dx_recycler_layout_view_tag);
            if (tag instanceof WaterfallLayout) {
                this.waterfallLayout = (WaterfallLayout) tag;
            }
        }
        if (this.scrollListener == null) {
            initScrollListener();
        }
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout != null && (recycler = waterfallLayout.getRecycler()) != null) {
            setAdapter(recycler, this.waterfallLayout, context);
            int i = this.pagingMode;
            if (i == 2) {
                PagerSnapHelper pagerSnapHelper = this.mPagerSnapHelper;
                if (!(pagerSnapHelper instanceof CellPagerSnapHelper)) {
                    resetPagerSnapHelper(pagerSnapHelper);
                    this.mPagerSnapHelper = getSnapHelpProvider().createCellPagerSnapHelper();
                }
            } else if (i == 1 || this.pagingEnabled) {
                PagerSnapHelper pagerSnapHelper2 = this.mPagerSnapHelper;
                if (pagerSnapHelper2 == null || (pagerSnapHelper2 instanceof CellPagerSnapHelper)) {
                    resetPagerSnapHelper(pagerSnapHelper2);
                    this.mPagerSnapHelper = getSnapHelpProvider().createPagerSnapHelper();
                }
            } else {
                resetPagerSnapHelper(this.mPagerSnapHelper);
                this.mPagerSnapHelper = null;
            }
            PagerSnapHelper pagerSnapHelper3 = this.mPagerSnapHelper;
            if (pagerSnapHelper3 != null) {
                resetPagerSnapHelper(pagerSnapHelper3);
                try {
                    this.mPagerSnapHelper.attachToRecyclerView(recycler);
                } catch (Throwable th) {
                    DXRemoteLog.remoteLoge(th.getLocalizedMessage());
                }
            }
            DXRecyclerViewCacheExtension.setupWithRecyclerViewWithPosition(recycler, this.dxRecyclerViewCacheExtension, 0);
            DXUtils.setTagWidgetNodeOnView(recycler, this);
        }
        if (getExposeHelper() != null) {
            this.mExposeHelper.setSourceData(this.dataSource);
        }
        ScrollListener scrollListener = this.scrollListener;
        if (scrollListener != null) {
            scrollListener.reset();
        }
        if (DXConfigCenter.isFixScrollListenerRLInstance()) {
            ScrollListener scrollListener2 = this.scrollListener;
            if (scrollListener2 != null) {
                scrollListener2.setRecyclerLayout(this);
            }
            PullRefreshListener pullRefreshListener = this.pullRefreshListener;
            if (pullRefreshListener != null) {
                pullRefreshListener.setRecyclerLayout(this);
            }
        }
        initOnTouchListener();
    }

    private SnapHelperProvider getSnapHelpProvider() {
        DXEngineConfig config = getDXRuntimeContext().getEngineContext().getConfig();
        return config == null ? new SnapHelperProvider() : config.getSnapHelpProvider();
    }

    private void resetPagerSnapHelper(PagerSnapHelper pagerSnapHelper) {
        if (pagerSnapHelper != null) {
            pagerSnapHelper.attachToRecyclerView(null);
        }
    }

    public void setAdapter(RecyclerView recyclerView, WaterfallLayout waterfallLayout, Context context) {
        RecyclerAdapter recyclerAdapterCreateAdapter;
        boolean z;
        RecyclerAdapter recyclerAdapter;
        RecyclerAdapter recyclerAdapterCreateAdapter2;
        RecyclerAdapter recyclerAdapter2 = (RecyclerAdapter) recyclerView.getAdapter();
        if (recyclerAdapter2 == null) {
            if (isOpenPrefetch()) {
                PrefetchRecyclerAdapter prefetchRecyclerAdapterCreatePrefetchAdapter = createPrefetchAdapter(context);
                prefetchRecyclerAdapterCreatePrefetchAdapter.setBatchSize(this.preFetchBatchSize);
                prefetchRecyclerAdapterCreatePrefetchAdapter.setNeedScheduleOnPrefetch(this.needScheduleOnPrefetch);
                prefetchRecyclerAdapterCreatePrefetchAdapter.setPrefetchType(this.prefetchType);
                recyclerAdapterCreateAdapter2 = prefetchRecyclerAdapterCreatePrefetchAdapter;
            } else {
                recyclerAdapterCreateAdapter2 = createAdapter(context);
            }
            reInitAdapter(recyclerAdapterCreateAdapter2);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        waterfallLayout.refresh(this.columnCount, -1, this.columnGap, this.leftGap, this.rightGap, paddingLeft, paddingRight, getPaddingTop(), paddingBottom, getMarginLeft(), getMarginRight(), isEnablePullToRefresh(), false, createRefreshTips(), null, this.disableBounces == 1, this.enableLeftGapWhenSingleColumn, this.refreshTextColor, this.refreshTextSize, this.dXRuntimeContext.isRefreshPart());
        if (recyclerAdapter2 instanceof PrefetchRecyclerAdapter) {
            if (isOpenPrefetch()) {
                ((PrefetchRecyclerAdapter) recyclerAdapter2).setBatchSize(this.preFetchBatchSize);
                z = true;
                recyclerAdapter = recyclerAdapter2;
            } else {
                recyclerAdapterCreateAdapter = createAdapter(context);
                z = false;
                recyclerAdapter = recyclerAdapterCreateAdapter;
            }
        } else {
            if (isOpenPrefetch()) {
                PrefetchRecyclerAdapter prefetchRecyclerAdapterCreatePrefetchAdapter2 = createPrefetchAdapter(context);
                prefetchRecyclerAdapterCreatePrefetchAdapter2.setBatchSize(this.preFetchBatchSize);
                recyclerAdapterCreateAdapter = prefetchRecyclerAdapterCreatePrefetchAdapter2;
                z = false;
                recyclerAdapter = recyclerAdapterCreateAdapter;
            }
            z = true;
            recyclerAdapter = recyclerAdapter2;
        }
        if (z) {
            setDataSource(recyclerAdapter, getItemWidgetNodes(), false);
            recyclerAdapter.setRecyclerLayout(this);
            recyclerAdapter.setLoadMoreFailText(this.loadMoreFailText);
            recyclerAdapter.setLoadMoreLoadingText(this.loadMoreLoadingText);
            recyclerAdapter.setLoadMoreNoMoreDataText(this.loadMoreNoMoreDataText);
            recyclerAdapter.setLoadMoreTextColor(this.loadMoreTextColor);
            recyclerAdapter.setLoadMoreTextSize(this.loadMoreTextSize);
            recyclerAdapter.setOpenLoadMore(this.isOpenLoadMore == 1);
            if (this.loadMoreStrategy == 0 && recyclerAdapter.getLoadMoreStatus() == 2 && DXConfigCenter.isRlCancelOldEventChain()) {
                recyclerAdapter.updateStatus(this.defaultLoadMoreStatus);
            }
            recyclerAdapter.notifyDataSetChanged();
            return;
        }
        waterfallLayout.prepareRecycler(recyclerView, context);
        reInitAdapter(recyclerAdapter);
    }

    public RecyclerAdapter createAdapter(Context context) {
        RecyclerAdapter recyclerAdapter = new RecyclerAdapter(context, this.isOpenLoadMore == 1, getDXRuntimeContext().getEngineContext().isUseRLLruDataSource());
        recyclerAdapter.setOptimizeConfigDisableAppear(this.optimizeConfigDisableAppear);
        recyclerAdapter.setOptimizeConfigDisableDisAppear(this.optimizeConfigDisableDisAppear);
        return recyclerAdapter;
    }

    public PrefetchRecyclerAdapter createPrefetchAdapter(Context context) {
        PrefetchRecyclerAdapter prefetchRecyclerAdapter = new PrefetchRecyclerAdapter(context, this.isOpenLoadMore == 1, getDXRuntimeContext().getEngineContext().isUseRLLruDataSource());
        prefetchRecyclerAdapter.setOptimizeConfigDisableAppear(this.optimizeConfigDisableAppear);
        prefetchRecyclerAdapter.setOptimizeConfigDisableDisAppear(this.optimizeConfigDisableDisAppear);
        return prefetchRecyclerAdapter;
    }

    public WaterfallLayout getWaterfallLayout() {
        return this.waterfallLayout;
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void setBackground(View view) {
        if (this.waterfallLayout == null && view != null) {
            Object tag = view.getTag(C19660R.id.dx_recycler_layout_view_tag);
            if (tag instanceof WaterfallLayout) {
                this.waterfallLayout = (WaterfallLayout) tag;
            }
        }
        if (this.waterfallLayout != null) {
            if (hasCornerRadius()) {
                int cornerRadius = getCornerRadius();
                WaterfallLayout.WaterfallLayoutClipRadiusHandler waterfallLayoutClipRadiusHandler = new WaterfallLayout.WaterfallLayoutClipRadiusHandler();
                if (cornerRadius > 0) {
                    waterfallLayoutClipRadiusHandler.setRadius(view, cornerRadius);
                } else {
                    waterfallLayoutClipRadiusHandler.setRadius(view, getCornerRadiusLeftTop(), getCornerRadiusRightTop(), getCornerRadiusLeftBottom(), getCornerRadiusRightBottom());
                }
                this.waterfallLayout.setClipRadiusHandler(waterfallLayoutClipRadiusHandler);
            } else {
                CLipRadiusHandler cLipRadiusHandler = this.waterfallLayout.getCLipRadiusHandler();
                if (cLipRadiusHandler != null) {
                    cLipRadiusHandler.setRadius(view, 0.0f);
                }
            }
        }
        super.setBackground(view);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBindEvent(Context context, View view, long j) {
        super.onBindEvent(context, view, j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onMeasure(int i, int i2) {
        removeAllChild();
        super.onMeasure(i, i2);
    }

    @Override // com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetListAttribute(long j, JSONArray jSONArray) {
        if (j == -5948810534719014123L) {
            this.dataSource = jSONArray;
            this.propertyInitFlag |= 2;
        } else {
            super.onSetListAttribute(j, jSONArray);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (j == DXRECYCLERLAYOUT_LOADMOREFAILTEXT) {
            this.loadMoreFailText = str;
            return;
        }
        if (j == DXRECYCLERLAYOUT_LOADMORELOADINGTEXT) {
            this.loadMoreLoadingText = str;
            return;
        }
        if (j == DXRECYCLERLAYOUT_LOADMORENOMOREDATATEXT) {
            this.loadMoreNoMoreDataText = str;
            return;
        }
        if (j == DXRECYCLERLAYOUT_REFRESHLOADINGTEXT) {
            this.refreshLoadingText = str;
            return;
        }
        if (j == DXRECYCLERLAYOUT_REFRESHPULLTEXT) {
            this.refreshPullText = str;
            return;
        }
        if (j == DXRECYCLERLAYOUT_REFRESHRELEASETEXT) {
            this.refreshReleaseText = str;
            return;
        }
        if (j == DXRECYCLERLAYOUT_REFRESHFAILTEXT) {
            this.refreshFailText = str;
        } else if (j == DXRECYCLERLAYOUT_REFRESHNODATATEXT) {
            this.refreshNoDataText = str;
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetLongAttribute(long j, long j2) {
        if (j == DXRECYCLERLAYOUT_EXPOSURETIMEFACTOR) {
            this.exposureTimeFactor = j2;
        } else {
            super.onSetLongAttribute(j, j2);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetDoubleAttribute(long j, double d) {
        if (j == DXRECYCLERLAYOUT_EXPOSURESPACEFACTOR) {
            this.exposureSpaceFactor = d;
        } else {
            super.onSetDoubleAttribute(j, d);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXLinearLayoutWidgetNode, com.taobao.android.dinamicx.widget.DXLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == 4480460401770252962L) {
            this.columnCount = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_COLUMNGAP) {
            this.columnGap = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_DISABLEBOUNCES) {
            this.disableBounces = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_ENDREACHEDTHRESHOLD) {
            this.endReachedThreshold = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_ISOPENLOADMORE) {
            this.isOpenLoadMore = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_ISOPENPULLTOREFRESH) {
            this.isOpenPullToRefresh = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_LEFTGAP) {
            this.leftGap = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_LOADMORETEXTCOLOR) {
            this.loadMoreTextColor = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_LOADMORETEXTSIZE) {
            this.loadMoreTextSize = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_RIGHTGAP) {
            this.rightGap = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_ENABLELEFTGAPWHENSINGLECOLUMN) {
            this.enableLeftGapWhenSingleColumn = i != 0;
            return;
        }
        if (j == DXRECYCLERLAYOUT_DEFAULTLOADMORESTATUS) {
            this.defaultLoadMoreStatus = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_ENABLETRACKSTAYTIME) {
            this.enableTrackStayTime = i == 1;
            return;
        }
        if (j == DXRECYCLERLAYOUT_OPENPREFETCH) {
            this.openPrefetch = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_PREFETCHBATCHSIZE) {
            this.preFetchBatchSize = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_STARTREACHEDTHRESHOLD) {
            this.startReachedThreshold = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_NEEDITEMANIMATION) {
            this.needItemAnimation = i == 1;
            return;
        }
        if (j == DXRECYCLERLAYOUT_FIXVERTICALSCROLLCONFLICT) {
            this.fixVerticalScrollConflict = i == 1;
            return;
        }
        if (j == DXRECYCLERLAYOUT_ADAPTERTYPE) {
            this.adapterType = i;
            return;
        }
        if (DXRECYCLERLAYOUT_ANDROIDSUPPORT == j) {
            this.androidSupport = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_PAGINGENABLED) {
            this.pagingEnabled = i == 1;
            return;
        }
        if (j == DXRECYCLERLAYOUT_PAGINGMODE) {
            this.pagingMode = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_ANDROIDDISABLESTICKYRECYCLE) {
            this.androidDisableStickyRecycle = i == 1;
            return;
        }
        if (j == DXRECYCLERLAYOUT_REFRESHTEXTCOLOR) {
            this.refreshTextColor = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_REFRESHTEXTSIZE) {
            this.refreshTextSize = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_REFRESHTYPE) {
            this.refreshType = i;
            return;
        }
        if (j == 6042404229400734461L) {
            this.enablePreRender = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_LOADMORESTRATEGY) {
            this.loadMoreStrategy = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_PREFETCHTYPE) {
            this.prefetchType = i;
            return;
        }
        if (j == DXRECYCLERLAYOUT_NEEDSCHEDULEONPREFETCH) {
            this.needScheduleOnPrefetch = i == 1;
            return;
        }
        if (j == DXRECYCLERLAYOUT_OPTIMIZEINSERTITEMSANDROID) {
            this.optimizeInsertItemsAndroid = i == 1;
            return;
        }
        if (j == DXRECYCLERLAYOUT_STREAM_RENDER_ANDROID) {
            this.streamRenderAndroid = i == 1;
        } else if (j == DXRECYCLERLAYOUT_MAX_STREAM_RENDER_COUNT) {
            this.maxStreamRenderCount = i;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetMapAttribute(long j, JSONObject jSONObject) {
        if (j == DXRECYCLERLAYOUT_SCROLLCONTROLCONFIG) {
            this.scrollControlConfig = jSONObject;
            return;
        }
        if (j == 6442732320864020959L) {
            this.exposeConfig = jSONObject;
            return;
        }
        if (j == DXRECYCLERLAYOUT_OPTIMIZECONFIG) {
            this.optimizeConfig = jSONObject;
            if (jSONObject != null) {
                this.optimizeConfigDisableAppear = jSONObject.getBooleanValue(OPTIMIZE_CONFIG_DISABLED_APPEAR);
                this.optimizeConfigDisableDisAppear = this.optimizeConfig.getBooleanValue(OPTIMIZE_CONFIG_DISABLED_DISAPPEAR);
                this.optimizeConfigExposureOnWorkThread = this.optimizeConfig.getBooleanValue(OPTIMIZE_CONFIG_DISABLED_EXPOSURE_WORK_THREAD);
                return;
            }
            return;
        }
        super.onSetMapAttribute(j, jSONObject);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetObjAttribute(long j, Object obj) {
        if (j == -7801350391660369312L) {
            this.videoControlConfig = obj;
        } else {
            super.onSetObjAttribute(j, obj);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public String getDefaultValueForStringAttr(long j) {
        return super.getDefaultValueForStringAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public int getDefaultValueForIntAttr(long j) {
        if (j == 4480460401770252962L || j == DXRECYCLERLAYOUT_ENABLETRACKSTAYTIME) {
            return 1;
        }
        if (j == DXRECYCLERLAYOUT_REFRESHTYPE || j == 6042404229400734461L) {
            return 0;
        }
        return super.getDefaultValueForIntAttr(j);
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void updateRefreshType(final int i) {
        if (DXConfigCenter.fixGridLayoutPartRefresh() && getDXRuntimeContext().isRefreshPart() && i == 0) {
            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.7
                @Override // java.lang.Runnable
                public void run() {
                    DXRuntimeContext dXRuntimeContext = DXRecyclerLayout.this.dXRuntimeContext;
                    if (dXRuntimeContext != null) {
                        dXRuntimeContext.setRefreshType(i);
                    }
                    if (DXRecyclerLayout.this.getItemWidgetNodes() != null) {
                        Iterator<DXWidgetNode> it = DXRecyclerLayout.this.getItemWidgetNodes().iterator();
                        while (it.hasNext()) {
                            it.next().updateRefreshType(i);
                        }
                    }
                }
            });
            return;
        }
        DXRuntimeContext dXRuntimeContext = this.dXRuntimeContext;
        if (dXRuntimeContext != null) {
            dXRuntimeContext.setRefreshType(i);
        }
        if (getItemWidgetNodes() != null) {
            Iterator<DXWidgetNode> it = getItemWidgetNodes().iterator();
            while (it.hasNext()) {
                it.next().updateRefreshType(i);
            }
        }
    }

    public ScrollListener getScrollListener() {
        return this.scrollListener;
    }

    public boolean updateCurrent(DXWidgetNode dXWidgetNode) {
        JSONObject data;
        if ((dXWidgetNode instanceof DXTemplateWidgetNode) && dXWidgetNode.getDXRuntimeContext().getSubData() != null) {
            data = (JSONObject) dXWidgetNode.getDXRuntimeContext().getSubData();
        } else {
            data = dXWidgetNode.getDXRuntimeContext().getData();
        }
        return updateCurrent(dXWidgetNode, data);
    }

    public boolean updateCurrent(DXWidgetNode dXWidgetNode, JSONObject jSONObject, boolean z) {
        DXTemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode(dXWidgetNode);
        if (parentTemplateWidgetNode == null) {
            return false;
        }
        int iIndexOfItem = indexOfItem(parentTemplateWidgetNode);
        if (iIndexOfItem < 0) {
            trackError(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230005, "index: " + iIndexOfItem);
            return false;
        }
        updateItemWithData(jSONObject, iIndexOfItem, null);
        if (z) {
            return true;
        }
        if (DXConfigCenter.isOpenFixTmallTempScroll()) {
            refresh(REFRESH_TYPE_PART, iIndexOfItem, 1, MSG_METHOD_UPDATE_CURRENT, false);
            return true;
        }
        refresh(REFRESH_TYPE_PART, iIndexOfItem, 1, MSG_METHOD_UPDATE_CURRENT, true);
        return true;
    }

    public boolean updateHeader(JSONObject jSONObject) {
        DXWidgetNode dXWidgetNodeGenerateHeaderByData;
        if (!isItemsNull()) {
            DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
            if ((dXDataSourceBaseManager instanceof DXDataSourceCommonManager) && ((DXDataSourceCommonManager) dXDataSourceBaseManager).getHeader() > 0 && (dXWidgetNodeGenerateHeaderByData = ((DXDataSourceCommonManager) this.dataSourceManager).generateHeaderByData(this, jSONObject, getOriginWidgetNodes(), null, false)) != null) {
                setItem(0, dXWidgetNodeGenerateHeaderByData);
                if (DXConfigCenter.isOpenFixTmallTempScroll()) {
                    refresh(REFRESH_TYPE_PART, 0, 1, MSG_METHOD_UPDATE_CURRENT, false);
                    return true;
                }
                refresh(REFRESH_TYPE_PART, 0, 1, MSG_METHOD_UPDATE_CURRENT, true);
                return true;
            }
        }
        return false;
    }

    public boolean deleteHeader() {
        DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
        if (dXDataSourceBaseManager != null && !dXDataSourceBaseManager.isItemsNull() && !this.dataSourceManager.isItemsEmpty()) {
            DXDataSourceBaseManager dXDataSourceBaseManager2 = this.dataSourceManager;
            if ((dXDataSourceBaseManager2 instanceof DXDataSourceCommonManager) && ((DXDataSourceCommonManager) dXDataSourceBaseManager2).getHeader() != 0) {
                removeItem(0);
                refresh(REFRESH_TYPE_PART, 0, 1, MSG_METHOD_DELETE_HEADER, true);
                ((DXDataSourceCommonManager) this.dataSourceManager).setHeader(0);
                return true;
            }
        }
        return false;
    }

    public boolean updateCurrent(DXWidgetNode dXWidgetNode, JSONObject jSONObject) {
        return updateCurrent(dXWidgetNode, jSONObject, false);
    }

    public boolean refreshCurrentNode(DXWidgetNode dXWidgetNode) {
        if ((dXWidgetNode instanceof DXTemplateWidgetNode) && dXWidgetNode.getDXRuntimeContext().getSubData() != null) {
        } else {
            dXWidgetNode.getDXRuntimeContext().getData();
        }
        DXTemplateWidgetNode parentTemplateWidgetNode = getParentTemplateWidgetNode(dXWidgetNode);
        if (parentTemplateWidgetNode == null) {
            return false;
        }
        int iIndexOfItem = indexOfItem(parentTemplateWidgetNode);
        if (iIndexOfItem < 0) {
            trackError(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230007, "index: " + iIndexOfItem);
            return false;
        }
        DXRemoteLog.remoteLogi(" updateCurrent 获取到的index 为" + iIndexOfItem);
        refresh(REFRESH_TYPE_PART, iIndexOfItem, 1, MSG_METHOD_UPDATE_CURRENT);
        return true;
    }

    public void triggerOnStickyChange(int i, boolean z) {
        DXEvent dXEvent = new DXEvent(2228800223520853672L);
        HashMap map = new HashMap();
        map.put("index", DXExprVar.ofInt(i));
        map.put(AtomString.ATOM_EXT_sticky, DXExprVar.ofBool(z));
        dXEvent.setArgs(map);
        postEvent(dXEvent);
    }

    private void initExpose(final RecyclerView recyclerView) {
        if (isV4Node()) {
            if (getDxv4Properties().getEventPropertyMap() == null) {
                return;
            }
            if (getDxv4Properties().getEventPropertyMap().get(DXScrollLayoutBaseExposeEvent.DXSCROLLLAYOUTBASE_ONEXPOSURE) == null && getDxv4Properties().getEventPropertyMap().get(9859236201376900L) == null) {
                return;
            }
        } else {
            if (getEventHandlersExprNode() == null) {
                return;
            }
            if (getEventHandlersExprNode().get(DXScrollLayoutBaseExposeEvent.DXSCROLLLAYOUTBASE_ONEXPOSURE) == null && getEventHandlersExprNode().get(9859236201376900L) == null) {
                return;
            }
        }
        JSONObject jSONObject = this.exposeConfig;
        boolean z = true;
        if (jSONObject != null) {
            this.exposureTimeFactor = jSONObject.getLong(DXDataParserVideoControlConfig.PLAY_DELAY).longValue();
            this.exposureSpaceFactor = this.exposeConfig.getFloat(DXDataParserVideoControlConfig.VIEW_AREA_PERCENT).floatValue();
            if (this.exposeConfig.containsKey("useDefinedExposeUniqueId")) {
                this.exposeUseDefinedExposeUniqueId = this.exposeConfig.getBoolean("useDefinedExposeUniqueId").booleanValue();
            }
            if (this.exposeConfig.getInteger(DXAnimationSpecFactory.REPEAT_MODE).intValue() == 1) {
                this.exposeRepeatMode = ExposeHelperBuilder.REPEAT_MODE.CELL_REPEAT;
            } else {
                this.exposeRepeatMode = ExposeHelperBuilder.REPEAT_MODE.NONE;
            }
        }
        if (!isV4Node() ? getEventHandlersExprNode().get(9859236201376900L) == null || !this.enableTrackStayTime : getDxv4Properties().getEventPropertyMap().get(9859236201376900L) == null || !this.enableTrackStayTime) {
            z = false;
        }
        ExposeHelper exposeHelperBuild = new ExposeHelperBuilder(recyclerView, new IExposeCallback() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.11
            @Override // com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeCallback
            public void expose(final int i) {
                DXDataSourceModel viewModel = DXRecyclerLayout.this.getViewModel(i);
                if (viewModel != null && viewModel.isExposed()) {
                    if (DXRecyclerLayout.this.mExposeHelper.getRepeatExposeCallback() == null || !viewModel.isCanRepeatExpose()) {
                        return;
                    }
                    DXRecyclerLayout.this.mExposeHelper.getRepeatExposeCallback().repeatExpose(i);
                    return;
                }
                if (DinamicXEngine.isDebug()) {
                    DXLog.m78477e("nov_expose", "userId:" + DXRecyclerLayout.this.userId + " pos:" + i + " repeat false");
                }
                if (DXRecyclerLayout.this.optimizeConfigExposureOnWorkThread && DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
                    DXRunnableManager.runOnWorkThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.11.1
                        @Override // java.lang.Runnable
                        public void run() {
                            int i2;
                            C1987811 c1987811 = C1987811.this;
                            if (recyclerView == null || DXRecyclerLayout.this.mExposeHelper == null) {
                                return;
                            }
                            List<Object> sourceData = DXRecyclerLayout.this.mExposeHelper.getSourceData();
                            if (sourceData != null && (i2 = i) >= 0 && i2 < sourceData.size()) {
                                Object obj = sourceData.get(i);
                                if (obj instanceof JSONObject) {
                                    DXRecyclerLayout.this.postEvent(new DXRecyclerLayoutOnExposeEvent(i, (JSONObject) obj));
                                    return;
                                } else {
                                    if (DXRecyclerLayout.this.getDXRuntimeContext() != null && DXRecyclerLayout.this.getDXRuntimeContext().supportDataProxy() && (obj instanceof Object)) {
                                        DXRecyclerLayout.this.postEvent(new DXRecyclerLayoutOnExposeEvent(i, obj));
                                        return;
                                    }
                                    return;
                                }
                            }
                            DXRecyclerLayout dXRecyclerLayout = DXRecyclerLayout.this;
                            StringBuilder sb = new StringBuilder();
                            sb.append("发送曝光条件异常 ds: ");
                            sb.append(sourceData == null ? "null" : Integer.valueOf(sourceData.size()));
                            sb.append(" pos ");
                            sb.append(i);
                            dXRecyclerLayout.trackError(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230006, sb.toString());
                        }
                    });
                } else {
                    DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.11.2
                        @Override // java.lang.Runnable
                        public void run() {
                            int i2;
                            C1987811 c1987811 = C1987811.this;
                            if (recyclerView == null || DXRecyclerLayout.this.mExposeHelper == null) {
                                return;
                            }
                            List<Object> sourceData = DXRecyclerLayout.this.mExposeHelper.getSourceData();
                            if (sourceData != null && (i2 = i) >= 0 && i2 < sourceData.size()) {
                                Object obj = sourceData.get(i);
                                if (obj instanceof JSONObject) {
                                    DXRecyclerLayout.this.postEvent(new DXRecyclerLayoutOnExposeEvent(i, (JSONObject) obj));
                                    return;
                                } else {
                                    if (DXRecyclerLayout.this.getDXRuntimeContext() != null && DXRecyclerLayout.this.getDXRuntimeContext().supportDataProxy() && (obj instanceof Object)) {
                                        DXRecyclerLayout.this.postEvent(new DXRecyclerLayoutOnExposeEvent(i, obj));
                                        return;
                                    }
                                    return;
                                }
                            }
                            DXRecyclerLayout dXRecyclerLayout = DXRecyclerLayout.this;
                            StringBuilder sb = new StringBuilder();
                            sb.append("发送曝光条件异常 ds: ");
                            sb.append(sourceData == null ? "null" : Integer.valueOf(sourceData.size()));
                            sb.append(" pos ");
                            sb.append(i);
                            dXRecyclerLayout.trackError(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230006, sb.toString());
                        }
                    });
                }
                DXRecyclerLayout.this.postExposeEvent(i, false);
                DXRecyclerLayout.this.saveExposed(i);
            }
        }).distinct(new IExposeDistinctCallback() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.10
            @Override // com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeDistinctCallback
            public String distinct(int i) {
                if (DXRecyclerLayout.this.exposeUseDefinedExposeUniqueId && DXRecyclerLayout.this.getRecyclerView() != null && DXRecyclerLayout.this.getRecyclerView().getAdapter() != null) {
                    DXWidgetNode item = ((RecyclerAdapter) DXRecyclerLayout.this.getRecyclerView().getAdapter()).getItem(i);
                    if (item instanceof DXTemplateWidgetNode) {
                        String uniqueId = ((DXTemplateWidgetNode) item).getUniqueId();
                        if (!TextUtils.isEmpty(uniqueId)) {
                            return uniqueId;
                        }
                    }
                }
                return i + "";
            }
        }).filter(new IExposeFilterCallback() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.9
            @Override // com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeFilterCallback
            public boolean filter(int i) {
                RecyclerView.Adapter adapter;
                return (DXRecyclerLayout.this.getRecyclerView() == null || (adapter = DXRecyclerLayout.this.getRecyclerView().getAdapter()) == null || adapter.getItemViewType(i) != -1) ? false : true;
            }
        }).repeatExposeCallback(this.exposeRepeatMode, new IRepeatExposeCallback() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.8
            @Override // com.taobao.android.dinamicx.widget.recycler.expose.listener.IRepeatExposeCallback
            public void repeatExpose(int i) {
                List<Object> sourceData;
                DXDataSourceModel viewModel = DXRecyclerLayout.this.getViewModel(i);
                if (viewModel == null || viewModel.isCanRepeatExpose()) {
                    if (DinamicXEngine.isDebug()) {
                        DXLog.m78477e("nov_expose", "userId:" + DXRecyclerLayout.this.userId + " pos:" + i + " repeat true");
                    }
                    if (recyclerView != null && DXRecyclerLayout.this.mExposeHelper != null && (sourceData = DXRecyclerLayout.this.mExposeHelper.getSourceData()) != null && i >= 0 && i < sourceData.size()) {
                        Object obj = sourceData.get(i);
                        if (obj instanceof JSONObject) {
                            DXRecyclerLayout.this.postEvent(new DXRecyclerLayoutOnExposeEvent(7221816040243224000L, i, (JSONObject) obj));
                        } else if (DXRecyclerLayout.this.getDXRuntimeContext() != null && DXRecyclerLayout.this.getDXRuntimeContext().supportDataProxy() && (obj instanceof Object)) {
                            DXRecyclerLayout.this.postEvent(new DXRecyclerLayoutOnExposeEvent(7221816040243224000L, i, obj));
                        }
                    }
                    DXRecyclerLayout.this.postExposeEvent(i, true);
                    DXRecyclerLayout.this.saveCanRepeatExpose(i, false);
                }
            }

            @Override // com.taobao.android.dinamicx.widget.recycler.expose.listener.IRepeatExposeCallback
            public void repeatRemoved(int i) {
                DXRecyclerLayout.this.saveCanRepeatExpose(i, true);
            }
        }).timeFactor(this.exposureTimeFactor).spaceFactor((float) this.exposureSpaceFactor).exposeStay(z ? new IExposeStayCallback() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.12
            @Override // com.taobao.android.dinamicx.widget.recycler.expose.listener.IExposeStayCallback
            public void exposeStay(final int i, final long j) {
                List<Object> sourceData;
                if (DinamicXEngine.isDebug()) {
                    DXLog.m78477e("nov_expose_stay", "userId:" + DXRecyclerLayout.this.userId + " pos:" + i + " stayTime: " + j);
                }
                if (recyclerView == null || DXRecyclerLayout.this.mExposeHelper == null || (sourceData = DXRecyclerLayout.this.mExposeHelper.getSourceData()) == null || i < 0 || i >= sourceData.size()) {
                    return;
                }
                final Object obj = sourceData.get(i);
                if (obj instanceof JSONObject) {
                    if (DXRecyclerLayout.this.optimizeConfigExposureOnWorkThread && DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
                        DXRunnableManager.runOnWorkThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.12.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DXRecyclerLayout.this.postEvent(new DXRecyclerLayoutOnStayEvent(i, (JSONObject) obj, j));
                            }
                        });
                        return;
                    } else {
                        DXRecyclerLayout.this.postEvent(new DXRecyclerLayoutOnStayEvent(i, (JSONObject) obj, j));
                        return;
                    }
                }
                if (DXRecyclerLayout.this.getDXRuntimeContext() != null && DXRecyclerLayout.this.getDXRuntimeContext().supportDataProxy() && (obj instanceof Object)) {
                    if (DXRecyclerLayout.this.optimizeConfigExposureOnWorkThread && DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
                        DXRunnableManager.runOnWorkThread(new Runnable() { // from class: com.taobao.android.dinamicx.widget.DXRecyclerLayout.12.2
                            @Override // java.lang.Runnable
                            public void run() {
                                DXRecyclerLayout.this.postEvent(new DXRecyclerLayoutOnStayEvent(i, obj, j));
                            }
                        });
                    } else {
                        DXRecyclerLayout.this.postEvent(new DXRecyclerLayoutOnStayEvent(i, obj, j));
                    }
                }
            }
        } : null).build();
        this.mExposeHelper = exposeHelperBuild;
        if (recyclerView instanceof DXRecyclerView) {
            ((DXRecyclerView) recyclerView).setExposeHelper(exposeHelperBuild);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postExposeEvent(int i, boolean z) {
        DXDataSourceBaseManager dataSourceManager;
        DXWidgetNode item;
        DXRecyclerLayout dXRecyclerLayout = (DXRecyclerLayout) DXUtils.getNodeFromTagWidgetNodeOnView(getRecyclerView());
        if (dXRecyclerLayout == null || (dataSourceManager = dXRecyclerLayout.getDataSourceManager()) == null || (item = dataSourceManager.getItem(i)) == null) {
            return;
        }
        DXViewEvent dXViewEvent = new DXViewEvent(DXHashConstant.DX_VIEW_ON_EXPOSE);
        HashMap map = new HashMap();
        map.put("isRepeat", DXExprVar.ofBool(z));
        dXViewEvent.setArgs(map);
        item.postEvent(dXViewEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveExposed(int i) {
        DXDataSourceModel viewModel = getViewModel(i);
        if (viewModel == null) {
            return;
        }
        viewModel.setExposed(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveCanRepeatExpose(int i, boolean z) {
        DXDataSourceModel viewModel = getViewModel(i);
        if (viewModel == null) {
            return;
        }
        viewModel.setCanRepeatExpose(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DXDataSourceModel getViewModel(int i) {
        DXDataSourceBaseManager dataSourceManager;
        if (!DXConfigCenter.isContainerExposeStateStore() || DXUtils.getNodeFromTagWidgetNodeOnView(getRecyclerView()) == null || (dataSourceManager = ((DXRecyclerLayout) DXUtils.getNodeFromTagWidgetNodeOnView(getRecyclerView())).getDataSourceManager()) == null) {
            return null;
        }
        return dataSourceManager.getViewModel(i);
    }

    private ExposeHelper getExposeHelper() {
        if (this.mExposeHelper == null) {
            WaterfallLayout waterfallLayout = this.waterfallLayout;
            if (waterfallLayout == null || waterfallLayout.getRecycler() == null || !(this.waterfallLayout.getRecycler() instanceof DXRecyclerView)) {
                return null;
            }
            ExposeHelper exposeHelper = ((DXRecyclerView) this.waterfallLayout.getRecycler()).getExposeHelper();
            this.mExposeHelper = exposeHelper;
            if (exposeHelper == null) {
                initExpose(this.waterfallLayout.getRecycler());
            }
            ExposeHelper exposeHelper2 = this.mExposeHelper;
            if (exposeHelper2 != null && exposeHelper2.getSourceData() == null) {
                this.mExposeHelper.setSourceData(this.dataSource);
            }
        }
        return this.mExposeHelper;
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IVideoControlWidgetNode
    public void triggerVideoPlayControl() {
        DinamicXEngine engine;
        DXVideoControlManager dxVideoControlManager;
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView == null || (engine = getDXRuntimeContext().getEngineContext().getEngine()) == null || (dxVideoControlManager = engine.getDxVideoControlManager()) == null) {
            return;
        }
        dxVideoControlManager.triggerPlayControl(recyclerView);
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IVideoControlWidgetNode
    public void stopVideoPlayControl() {
        DinamicXEngine engine;
        DXVideoControlManager dxVideoControlManager;
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView == null || (engine = getDXRuntimeContext().getEngineContext().getEngine()) == null || (dxVideoControlManager = engine.getDxVideoControlManager()) == null) {
            return;
        }
        dxVideoControlManager.clearVideoQueue(recyclerView);
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposureWidgetNode
    public void triggerExposure() {
        if (getExposeHelper() != null) {
            getExposeHelper().exposeCache();
        }
        try {
            DXRecyclerLayout currentChildRecyclerLayout = getCurrentChildRecyclerLayout();
            if (currentChildRecyclerLayout != null && currentChildRecyclerLayout != this) {
                currentChildRecyclerLayout.triggerExposure();
            }
        } catch (Throwable th) {
            DXLog.m78474e(TAG, "triggerExposure ", th);
            DXExceptionUtil.printStack(th);
        }
    }

    public void triggerStayTime() {
        if (getExposeHelper() != null) {
            getExposeHelper().forceExposeStay();
        }
        try {
            DXRecyclerLayout currentChildRecyclerLayout = getCurrentChildRecyclerLayout();
            if (currentChildRecyclerLayout == null) {
                return;
            }
            currentChildRecyclerLayout.triggerStayTime();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public void resumeStayTime() {
        if (getExposeHelper() != null) {
            getExposeHelper().resumeExposeStay();
        }
        try {
            DXRecyclerLayout currentChildRecyclerLayout = getCurrentChildRecyclerLayout();
            if (currentChildRecyclerLayout == null) {
                return;
            }
            currentChildRecyclerLayout.resumeStayTime();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public void addVisibleStayTag() {
        if (getExposeHelper() != null) {
            getExposeHelper().addVisibleStayTag();
        }
        try {
            DXRecyclerLayout currentChildRecyclerLayout = getCurrentChildRecyclerLayout();
            if (currentChildRecyclerLayout == null) {
                return;
            }
            currentChildRecyclerLayout.addVisibleStayTag();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.IExposureWidgetNode
    public void clearExposureCache() {
        if (getExposeHelper() != null) {
            getExposeHelper().refreshCache();
        }
        try {
            DXRecyclerLayout currentChildRecyclerLayout = getCurrentChildRecyclerLayout();
            if (currentChildRecyclerLayout == null) {
                return;
            }
            currentChildRecyclerLayout.clearExposureCache();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public DXRecyclerLayout getCurrentChildRecyclerLayout() {
        DXRecyclerLayout dXRecyclerLayout;
        RecyclerView recyclerView = getDXRuntimeContext().getRootView().getDxNestedScrollerView(getDXRuntimeContext()).getmChildList();
        if ((recyclerView instanceof DXRecyclerView) && (dXRecyclerLayout = (DXRecyclerLayout) DXUtils.getNodeFromTagWidgetNodeOnView((DXRecyclerView) recyclerView)) != this) {
            return dXRecyclerLayout;
        }
        return null;
    }

    private void resetLoadMoreStatus() {
        updateLoadMoreStatus(4);
    }

    public void resetLoadMoreStatus(int i) {
        updateLoadMoreStatus(i);
    }

    private boolean updateStyle(JSONObject jSONObject) {
        int i = JSONUtils.getInt("leftGap", jSONObject, getLeftGap());
        int i2 = JSONUtils.getInt("rightGap", jSONObject, getRightGap());
        int i3 = JSONUtils.getInt("columnGap", jSONObject, getColumnGap());
        if (i == getLeftGap() && i2 == getRightGap() && i3 == getColumnGap()) {
            return false;
        }
        setNeedRender(getDXRuntimeContext().getContext());
        return true;
    }

    public boolean isReachTop() {
        WaterfallLayout waterfallLayout = this.waterfallLayout;
        if (waterfallLayout != null) {
            return waterfallLayout.isReachTopEdge;
        }
        return false;
    }

    public int getStartReachedThreshold() {
        return this.startReachedThreshold;
    }

    public void setStartReachedThreshold(int i) {
        this.startReachedThreshold = i;
    }

    public void scrollToPosForAbility(boolean z, int i) {
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView == null) {
            return;
        }
        ((StaggeredGridLayoutManager) recyclerView.getLayoutManager()).scrollToPositionWithOffset(i, 0);
        IDXRecyclerOnScrollToPos iDXRecyclerOnScrollToPos = this.idxRecyclerOnScrollToPos;
        if (iDXRecyclerOnScrollToPos != null) {
            iDXRecyclerOnScrollToPos.onScrollToPos(i);
        }
    }

    public IDXRecyclerOnScrollToPos getIdxRecyclerOnScrollToPos() {
        return this.idxRecyclerOnScrollToPos;
    }

    public void setIdxRecyclerOnScrollToPos(IDXRecyclerOnScrollToPos iDXRecyclerOnScrollToPos) {
        this.idxRecyclerOnScrollToPos = iDXRecyclerOnScrollToPos;
    }

    public void trackError(int i, String str) {
        trackError(i, str + " rlId: " + getUserId(), DXMonitorConstant.DX_MONITOR_RECYCLER, DXMonitorConstant.DX_MONITOR_RECYCLER_ERROR);
    }

    public FalcoAbilitySpan getAbilitySpanFromParams(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Object obj = jSONObject.get(ABILITY_SPAN);
        if (obj instanceof FalcoAbilitySpan) {
            return (FalcoAbilitySpan) obj;
        }
        return null;
    }

    public boolean isEnableLeftGapWhenSingleColumn() {
        return this.enableLeftGapWhenSingleColumn;
    }

    public boolean isEnableVideoControl() {
        return this.videoControlConfig instanceof DXVideoControlConfig;
    }

    public boolean isEnablePullLoadMore() {
        DXEngineContext engineContext;
        DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
        return (dXRuntimeContext == null || (engineContext = dXRuntimeContext.getEngineContext()) == null || engineContext.isUseNewRefreshLayout()) && this.isOpenPullToRefresh == 1 && this.refreshType == 1;
    }

    public boolean isEnablePullToRefresh() {
        return this.isOpenPullToRefresh == 1 && this.refreshType == 0;
    }

    private boolean isOpenPrefetch() {
        return this.openPrefetch == 1 && DXConfigCenter.isOpenRecyclerLayoutPrefetch();
    }

    private void reInitAdapter(RecyclerAdapter recyclerAdapter) {
        recyclerAdapter.setHasStableIds(true);
        recyclerAdapter.setRecyclerLayout(this);
        setDataSource(recyclerAdapter, getItemWidgetNodes());
        recyclerAdapter.setUp();
        recyclerAdapter.setLoadMoreFailText(this.loadMoreFailText);
        recyclerAdapter.setLoadMoreLoadingText(this.loadMoreLoadingText);
        recyclerAdapter.setLoadMoreNoMoreDataText(this.loadMoreNoMoreDataText);
        recyclerAdapter.setLoadMoreTextColor(this.loadMoreTextColor);
        recyclerAdapter.setLoadMoreTextSize(this.loadMoreTextSize);
        recyclerAdapter.updateStatus(this.defaultLoadMoreStatus);
        recyclerAdapter.setStreamRender(this.streamRenderAndroid);
        recyclerAdapter.setMaxStreamCount(this.maxStreamRenderCount);
        recyclerAdapter.setOptimizeConfigDisableAppear(this.optimizeConfigDisableAppear);
        recyclerAdapter.setOptimizeConfigDisableDisAppear(this.optimizeConfigDisableDisAppear);
        this.waterfallLayout.setAdapter(recyclerAdapter);
    }

    public List<DXWidgetNode> generateSectionItemWithData(@NonNull JSONObject jSONObject, List<DXWidgetNode> list, int i, FalcoSpan falcoSpan) {
        DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
        if (dXDataSourceBaseManager != null) {
            return dXDataSourceBaseManager.generateSectionItemWithData(this, jSONObject, this.dataSource, list, 0, i, falcoSpan);
        }
        return null;
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout
    public ArrayList<DXWidgetNode> generateWidgetNodeByData(List<Object> list, List<DXWidgetNode> list2, int i, int i2, FalcoSpan falcoSpan) {
        if (this.dataSourceManager == null) {
            return null;
        }
        boolean zIsHeaderWidgetNode = isHeaderWidgetNode(list2.get(0));
        ArrayList<DXWidgetNode> arrayListGenerateWidgetNodeByData = this.dataSourceManager.generateWidgetNodeByData(this, this.dataSource, list2, i, i2, falcoSpan);
        if (zIsHeaderWidgetNode) {
            DXWidgetNode dXWidgetNodeGenerateHeaderByData = ((DXDataSourceCommonManager) this.dataSourceManager).generateHeaderByData(this, this.dXRuntimeContext.getData(), list2, falcoSpan, false);
            if (dXWidgetNodeGenerateHeaderByData != null) {
                arrayListGenerateWidgetNodeByData.add(0, dXWidgetNodeGenerateHeaderByData);
            }
        }
        return arrayListGenerateWidgetNodeByData;
    }

    public DXWidgetNode generateItemWithData(@NonNull Object obj, List<DXWidgetNode> list, int i, FalcoSpan falcoSpan) {
        DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
        if (dXDataSourceBaseManager != null) {
            return dXDataSourceBaseManager.generateItemWithData(this, obj, this.dataSource, list, i, falcoSpan);
        }
        return null;
    }

    private void initDataSourceManager() {
        DXDataSourceLruManager dXDataSourceLruManager = getDXRuntimeContext().getEngineContext().isUseRLLruDataSource() ? new DXDataSourceLruManager(getDXRuntimeContext().getEngineContext().getRLLruMaxSize()) : null;
        int i = this.adapterType;
        if (i == 0) {
            this.dataSourceManager = new DXDataSourceCommonManager(dXDataSourceLruManager);
        } else if (i == 1) {
            this.dataSourceManager = new DXDataSourceOneDimManager(dXDataSourceLruManager);
        }
    }

    public ArrayList<DXWidgetNode> getOriginWidgetNodes() {
        return this.originWidgetNodes;
    }

    public void initOperator() {
        if (this.adapterType == 0) {
            this.dxRecyclerOperator = new DXRecyclerOperatorCommon();
        }
        this.dxRecyclerJsOperator = new DXRecyclerJsOperator();
    }

    private void resetOperatorLayout(DXRecyclerLayout dXRecyclerLayout) {
        if (this.dxRecyclerJsOperator == null) {
            this.dxRecyclerJsOperator = new DXRecyclerJsOperator();
        }
        if (this.dxRecyclerOperator == null && this.adapterType == 0) {
            this.dxRecyclerOperator = new DXRecyclerOperatorCommon();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDataSource(RecyclerAdapter recyclerAdapter, List<DXWidgetNode> list) {
        setDataSource(recyclerAdapter, list, true);
    }

    private void setDataSource(RecyclerAdapter recyclerAdapter, List<DXWidgetNode> list, boolean z) {
        if (getDXRuntimeContext().getEngineContext().isUseRLLruDataSource()) {
            recyclerAdapter.setDataSourceManager(this.dataSourceManager);
        } else {
            recyclerAdapter.setDataSource(list);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout
    public void setItemWidgetNodes(List<DXWidgetNode> list) {
        DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
        if (dXDataSourceBaseManager != null) {
            dXDataSourceBaseManager.setItemWidgetNodes(list);
            this.dataSourceManager.setDataSource(this.dataSource);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXAbsContainerBaseLayout
    @Deprecated
    public List<DXWidgetNode> getItemWidgetNodes() {
        DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
        if (dXDataSourceBaseManager != null) {
            return dXDataSourceBaseManager.getItemWidgetNodes();
        }
        return null;
    }

    private boolean isItemsNull() {
        if (!getDXRuntimeContext().getEngineContext().isUseRLLruDataSource()) {
            return getItemWidgetNodes() == null;
        }
        DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
        if (dXDataSourceBaseManager != null) {
            return dXDataSourceBaseManager.isItemsNull();
        }
        return true;
    }

    private int indexOfItem(DXWidgetNode dXWidgetNode) {
        if (getDXRuntimeContext().getEngineContext().isUseRLLruDataSource()) {
            DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
            if (dXDataSourceBaseManager != null) {
                return dXDataSourceBaseManager.indexOfItem(dXWidgetNode);
            }
            return -1;
        }
        if (getItemWidgetNodes() != null) {
            return getItemWidgetNodes().indexOf(dXWidgetNode);
        }
        return -1;
    }

    private void setItem(int i, DXWidgetNode dXWidgetNode) {
        if (getDXRuntimeContext().getEngineContext().isUseRLLruDataSource()) {
            DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
            if (dXDataSourceBaseManager != null) {
                dXDataSourceBaseManager.setItem(i, dXWidgetNode);
                return;
            }
            return;
        }
        getItemWidgetNodes().set(i, dXWidgetNode);
    }

    private void getItem(int i) {
        if (getDXRuntimeContext().getEngineContext().isUseRLLruDataSource()) {
            DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
            if (dXDataSourceBaseManager != null) {
                dXDataSourceBaseManager.getItem(i);
                return;
            }
            return;
        }
        getItemWidgetNodes().get(i);
    }

    private void removeItem(int i) {
        if (getDXRuntimeContext().getEngineContext().isUseRLLruDataSource()) {
            DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
            if (dXDataSourceBaseManager != null) {
                dXDataSourceBaseManager.removeItem(i);
                return;
            }
            return;
        }
        getItemWidgetNodes().remove(i);
    }

    private int getRealCount() {
        if (getDXRuntimeContext().getEngineContext().isUseRLLruDataSource()) {
            DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
            if (dXDataSourceBaseManager != null) {
                return dXDataSourceBaseManager.getRealCount();
            }
            return 0;
        }
        return getItemWidgetNodes().size();
    }

    public DXDataSourceBaseManager getDataSourceManager() {
        return this.dataSourceManager;
    }

    public DXRecyclerViewCacheExtension getDxRecyclerViewCacheExtension() {
        return this.dxRecyclerViewCacheExtension;
    }

    public boolean isEnablePagingPreRender() {
        if (getDXRuntimeContext() == null) {
            return false;
        }
        return (this.pagingEnabled || this.pagingMode != 0) && this.enablePreRender == 1;
    }

    private boolean isHeaderWidgetNode(DXWidgetNode dXWidgetNode) {
        if (!DXRecyclerTemplateUtil.getIfValue(dXWidgetNode, getDXRuntimeContext())) {
            return false;
        }
        DXDataSourceBaseManager dXDataSourceBaseManager = this.dataSourceManager;
        if (!(dXDataSourceBaseManager instanceof DXDataSourceCommonManager)) {
            return false;
        }
        if (((DXDataSourceCommonManager) dXDataSourceBaseManager).getHeader() > 0) {
            return true;
        }
        if (!(dXWidgetNode instanceof DXTemplateWidgetNode) || !((DXTemplateWidgetNode) dXWidgetNode).isHeader()) {
            return false;
        }
        ((DXDataSourceCommonManager) this.dataSourceManager).setHeader(1);
        return true;
    }
}
