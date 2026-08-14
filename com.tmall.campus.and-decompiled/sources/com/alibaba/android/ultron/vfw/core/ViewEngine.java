package com.alibaba.android.ultron.vfw.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.ultron.listener.CheckHiddenListener;
import com.alibaba.android.ultron.listener.CheckMutexListener;
import com.alibaba.android.ultron.listener.IDMComponentChangedListener;
import com.alibaba.android.ultron.vfw.adapter.RecyclerViewAdapter;
import com.alibaba.android.ultron.vfw.dinamicx.DinamicXEngineManager;
import com.alibaba.android.ultron.vfw.event.ComponentLifecycleCallback;
import com.alibaba.android.ultron.vfw.event.OnDynamicEventListener;
import com.alibaba.android.ultron.vfw.perf.PerfOpt;
import com.alibaba.android.ultron.vfw.template.TemplateDownloadListener;
import com.alibaba.android.ultron.vfw.template.TemplateDownloadResult;
import com.alibaba.android.ultron.vfw.template.TemplateProviderManager;
import com.alibaba.android.ultron.vfw.util.ConfigUtils;
import com.alibaba.android.ultron.vfw.util.IDMComponentUtils;
import com.alibaba.android.ultron.vfw.util.UMLLUtil;
import com.alibaba.android.ultron.vfw.util.WriteRenderDataUtil;
import com.alibaba.android.ultron.vfw.viewholder.IViewHolderCreator;
import com.alibaba.android.ultron.vfw.viewholder.RecyclerViewHolder;
import com.alibaba.android.ultron.vfw.viewholder.ViewHolderProviderManager;
import com.alibaba.android.ultron.vfw.web.IWebEventBridge;
import com.alibaba.fastjson.JSONObject;
import com.p1574uc.webview.export.media.CommandID;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.utils.TimeProfileUtil;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.imp.ParseModule;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.ultron.datamodel.util.TimeTrace;
import com.taobao.android.ultron.message.MessageChannel;
import com.taobao.android.ultron.message.MessageManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ViewEngine {
    public static boolean mUseRenderErrorAlert = false;
    public static boolean sWriteRenderData = false;
    public final Map<String, IDMComponentChangedListener> componentChangedListenerMap;
    public int containerRefreshType;
    public RecyclerViewAdapter mAdapter;
    public String mBizName;
    public Context mContext;
    public DataSource mDataSource;
    public Map<String, Object> mDinamicContextMap;
    public TemplateDownloadListener mDinamicTemplateDownloadListener;
    public DinamicXEngineManager mDinamicXEngineManager;
    public ViewGroup mFooterView;
    public List<RecyclerViewHolder> mFooterViewHolders;
    public ViewGroup mHeaderView;
    public List<RecyclerViewHolder> mHeaderViewHolders;
    public TemplateDownloadListener mInnerDXTemplateDownloadListener;
    public int mMarkType;
    public String mModuleName;
    public int mRawComponentIndexForFooter;
    public int mRawComponentIndexForHeader;
    public RecyclerView mRecyclerView;
    public Map<Class<?>, Object> mServiceMap;
    public IDMComponent mStickyComponentInFooter;
    public IDMComponent mStickyComponentInHeader;
    public boolean mStickyComponentInitVisible;
    public RecyclerViewHolder mStickyHolderInFooter;
    public RecyclerViewHolder mStickyHolderInHeader;
    public TemplateProviderManager mTemplateProviderManager;
    public ViewHolderProviderManager mViewHolderProviderManager;
    public Map<String, IWebEventBridge> mWebBridgeMap;
    public final MessageManager messageManager;
    public int oldFirstPosition;
    public int oldLastPosition;

    public PerfOpt getPerfOpt() {
        return null;
    }

    public ViewEngine(Context context, String str) {
        this(context, str, null);
    }

    public ViewEngine(Context context, String str, PerfOpt.Config config) {
        this.mServiceMap = new HashMap();
        this.mHeaderViewHolders = new ArrayList();
        this.mFooterViewHolders = new ArrayList();
        this.mStickyComponentInitVisible = false;
        this.mRawComponentIndexForHeader = -1;
        this.mRawComponentIndexForFooter = -1;
        this.mModuleName = IAKPopRender.RenderType.ULTRON;
        this.mBizName = "default";
        this.containerRefreshType = 1;
        this.messageManager = new MessageManager();
        this.componentChangedListenerMap = new HashMap();
        this.mInnerDXTemplateDownloadListener = new TemplateDownloadListener() { // from class: com.alibaba.android.ultron.vfw.core.ViewEngine.5
            @Override // com.alibaba.android.ultron.vfw.template.TemplateDownloadListener
            public void onFinished(TemplateDownloadResult templateDownloadResult) {
                ArrayList<DynamicTemplate> arrayList;
                if (ViewEngine.this.mDinamicTemplateDownloadListener != null) {
                    ViewEngine.this.mDinamicTemplateDownloadListener.onFinished(templateDownloadResult);
                }
                if (templateDownloadResult == null || (arrayList = templateDownloadResult.failedTemplates) == null || arrayList.size() <= 0) {
                    return;
                }
                UMLLUtil.logErrorUltronTemplateDownload(ViewEngine.this.getBizName(), null, templateDownloadResult.failedTemplates);
            }
        };
        this.mContext = context;
        if (!TextUtils.isEmpty(str)) {
            this.mModuleName = str;
        }
        this.mDinamicXEngineManager = DinamicXEngineManager.create(this);
        ViewHolderProviderManager viewHolderProviderManager = new ViewHolderProviderManager(this);
        this.mViewHolderProviderManager = viewHolderProviderManager;
        registerService(ViewHolderProviderManager.class, viewHolderProviderManager);
        TemplateProviderManager templateProviderManager = new TemplateProviderManager(this);
        this.mTemplateProviderManager = templateProviderManager;
        registerService(TemplateProviderManager.class, templateProviderManager);
        HashMap map = new HashMap();
        this.mDinamicContextMap = map;
        map.put("ViewEngine", this);
        this.mDataSource = new DataSource();
        initSwitch();
        try {
            registerIDMComponentChangedListeners();
        } catch (Throwable th) {
            UnifyLog.m78505e("ViewEngine", "registerIDMComponentChangedListeners", th.getMessage());
        }
    }

    public final void initSwitch() {
        boolean zDownloadRefresh = ConfigUtils.downloadRefresh(this.mContext);
        UnifyLog.m78505e("ViewEngine", "downloadRefresh: " + zDownloadRefresh);
        this.containerRefreshType = zDownloadRefresh ? 2 : 1;
    }

    public void setComponentLifecycleCallback(ComponentLifecycleCallback componentLifecycleCallback) {
        this.mViewHolderProviderManager.setComponentLifecycleCallback(componentLifecycleCallback);
    }

    public void registerWebBridge(String str, IWebEventBridge iWebEventBridge) {
        if (this.mWebBridgeMap == null) {
            this.mWebBridgeMap = new HashMap();
        }
        this.mWebBridgeMap.put(str, iWebEventBridge);
    }

    public void bindViewTree(LinearLayout linearLayout, @NonNull RecyclerView recyclerView, LinearLayout linearLayout2) {
        this.mHeaderView = linearLayout;
        this.mRecyclerView = recyclerView;
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.alibaba.android.ultron.vfw.core.ViewEngine.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                super.onScrolled(recyclerView2, i, i2);
                Log.e("ViewEngine", "onScrolled:" + i2);
                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                if (layoutManager instanceof LinearLayoutManager) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    if (!ViewEngine.this.mStickyComponentInitVisible) {
                        if (iFindFirstVisibleItemPosition > ViewEngine.this.mRawComponentIndexForHeader) {
                            ViewEngine viewEngine = ViewEngine.this;
                            viewEngine.showStickyView(viewEngine.mStickyHolderInHeader);
                        } else {
                            ViewEngine viewEngine2 = ViewEngine.this;
                            viewEngine2.hideStickyView(viewEngine2.mStickyHolderInHeader);
                        }
                    }
                    if (iFindFirstVisibleItemPosition > ViewEngine.this.mRawComponentIndexForFooter) {
                        ViewEngine viewEngine3 = ViewEngine.this;
                        viewEngine3.showStickyView(viewEngine3.mStickyHolderInFooter);
                    } else {
                        ViewEngine viewEngine4 = ViewEngine.this;
                        viewEngine4.hideStickyView(viewEngine4.mStickyHolderInFooter);
                    }
                    try {
                        ViewEngine.this.handleVisibilityChangedComponent(linearLayoutManager, i2);
                    } catch (Throwable th) {
                        UnifyLog.m78505e("ViewEngine", "组件隐藏展示通知", th.getMessage());
                    }
                }
            }
        });
        this.mFooterView = linearLayout2;
    }

    public final void handleVisibilityChangedComponent(LinearLayoutManager linearLayoutManager, int i) {
        List<IDMComponent> bodyList;
        ArrayList arrayList;
        if (ConfigUtils.disableScrollVisibilityCheck() || (bodyList = this.mDataSource.getBodyList()) == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int i2 = this.oldFirstPosition;
        ArrayList arrayList2 = null;
        if (i2 > iFindFirstVisibleItemPosition) {
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = iFindFirstVisibleItemPosition; i3 < this.oldFirstPosition; i3++) {
                if (i3 >= 0 && i3 < bodyList.size()) {
                    arrayList3.add(bodyList.get(i3));
                }
            }
            arrayList2 = arrayList3;
            arrayList = null;
        } else if (i2 < iFindFirstVisibleItemPosition) {
            arrayList = new ArrayList();
            for (int i4 = this.oldFirstPosition; i4 < iFindFirstVisibleItemPosition; i4++) {
                if (i4 >= 0 && i4 < bodyList.size()) {
                    arrayList.add(bodyList.get(i4));
                }
            }
        } else {
            arrayList = null;
        }
        int i5 = this.oldLastPosition;
        if (i5 < iFindLastVisibleItemPosition) {
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            for (int i6 = this.oldLastPosition; i6 < iFindLastVisibleItemPosition; i6++) {
                if (i6 >= 0 && i6 < bodyList.size()) {
                    arrayList2.add(bodyList.get(i6));
                }
            }
        } else if (i5 > iFindLastVisibleItemPosition) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            for (int i7 = iFindLastVisibleItemPosition; i7 < this.oldLastPosition; i7++) {
                if (i7 >= 0 && i7 < bodyList.size()) {
                    arrayList.add(bodyList.get(i7));
                }
            }
        }
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                onComponentDisplay((IDMComponent) it.next());
            }
        }
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                onComponentDismiss((IDMComponent) it2.next());
            }
        }
        this.oldFirstPosition = iFindFirstVisibleItemPosition;
        this.oldLastPosition = iFindLastVisibleItemPosition;
    }

    public final void initComponentVisibility() {
        List<IDMComponent> bodyList;
        if (ConfigUtils.disableScrollVisibilityCheck() || !(this.mRecyclerView.getLayoutManager() instanceof LinearLayoutManager) || (bodyList = this.mDataSource.getBodyList()) == null) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.mRecyclerView.getLayoutManager();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        for (int i = 0; i < bodyList.size(); i++) {
            if (i >= iFindFirstVisibleItemPosition && i <= iFindLastVisibleItemPosition) {
                onComponentDisplay(bodyList.get(i));
            } else {
                onComponentDismiss(bodyList.get(i));
            }
        }
    }

    public final void onComponentDisplay(IDMComponent iDMComponent) {
        List<IDMEvent> list;
        if (iDMComponent.getEventMap() == null || (list = iDMComponent.getEventMap().get("display")) == null) {
            return;
        }
        Iterator<IDMEvent> it = list.iterator();
        while (it.hasNext()) {
            JSONObject fields = it.next().getFields();
            if (fields != null) {
                this.messageManager.postMessage(fields.getString("target"), fields);
            }
        }
    }

    public final void onComponentDismiss(IDMComponent iDMComponent) {
        List<IDMEvent> list;
        if (iDMComponent.getEventMap() == null || (list = iDMComponent.getEventMap().get("dismiss")) == null) {
            return;
        }
        Iterator<IDMEvent> it = list.iterator();
        while (it.hasNext()) {
            JSONObject fields = it.next().getFields();
            if (fields != null) {
                this.messageManager.postMessage(fields.getString("target"), fields);
            }
        }
    }

    public void setAdapter(RecyclerViewAdapter recyclerViewAdapter) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            throw new NullPointerException("The bindViewTree method must be called before setAdapter method.");
        }
        this.mAdapter = recyclerViewAdapter;
        recyclerView.setAdapter(recyclerViewAdapter);
    }

    public void addDinamicContextData(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mDinamicContextMap.put(str, obj);
    }

    public Map<String, Object> getDinamicContextMap() {
        return this.mDinamicContextMap;
    }

    public void setDataSource(DataSource dataSource) {
        this.mDataSource = dataSource;
        try {
            setupMessageChannel(dataSource.getAllList());
        } catch (Throwable th) {
            UnifyLog.m78505e("ViewEngine", CommandID.setDataSource, th.getMessage());
        }
        if (sWriteRenderData) {
            WriteRenderDataUtil.writeRenderFile(dataSource, this.mContext);
        }
    }

    public DataSource getDataSource() {
        return this.mDataSource;
    }

    public DinamicXEngineManager getDinamicXEngineManager() {
        return this.mDinamicXEngineManager;
    }

    public void rebuild(int i) {
        UMLLUtil.logInfoUltronPageRefresh(this.mBizName, null);
        TimeProfileUtil.stage(TimeProfileUtil.KEY_ULTRON_PROFILE, "viewengine rebuild start");
        TimeProfileUtil.start("ViewEngine.rebuild", "viewengine rebuild start");
        TimeTrace.beginSection("downloadTemplates");
        downloadTemplates();
        TimeTrace.endSection("downloadTemplates");
        TimeProfileUtil.stage("ViewEngine.rebuild", "download template");
        if ((i & 1) != 0) {
            rebuildHeader();
        }
        TimeProfileUtil.stage("ViewEngine.rebuild", "rebuildHeader");
        if ((i & 2) != 0) {
            rebuildBody();
        }
        TimeProfileUtil.stage("ViewEngine.rebuild", "rebuildBody");
        if ((i & 4) != 0) {
            rebuildFooter();
        }
        TimeProfileUtil.end("ViewEngine.rebuild", "rebuildFooter");
        TimeProfileUtil.stage(TimeProfileUtil.KEY_ULTRON_PROFILE, "viewengine rebuild end");
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || recyclerView.getViewTreeObserver() == null) {
            return;
        }
        this.mRecyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.alibaba.android.ultron.vfw.core.ViewEngine.4
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    if (ViewEngine.this.mRecyclerView.getViewTreeObserver() != null) {
                        ViewEngine.this.mRecyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                    ViewEngine.this.initComponentVisibility();
                } catch (Throwable th) {
                    UnifyLog.m78505e("ViewEngine", "组件是否显示初始化", th.getMessage());
                }
            }
        });
    }

    public final void rebuildHeader() {
        ViewGroup viewGroup = this.mHeaderView;
        if (viewGroup == null) {
            return;
        }
        if (viewGroup.getChildCount() > 0) {
            this.mHeaderView.removeAllViews();
        }
        if (this.mHeaderViewHolders.size() > 0) {
            this.mHeaderViewHolders.clear();
        }
        List<IDMComponent> headerList = this.mDataSource.getHeaderList();
        if (headerList == null || headerList.isEmpty()) {
            return;
        }
        for (IDMComponent iDMComponent : headerList) {
            RecyclerViewHolder recyclerViewHolderCreateViewHolder = this.mViewHolderProviderManager.createViewHolder(this.mHeaderView, this.mViewHolderProviderManager.getItemViewType(iDMComponent));
            View view = recyclerViewHolderCreateViewHolder.itemView;
            if (view != null) {
                this.mHeaderView.addView(view);
                this.mHeaderViewHolders.add(recyclerViewHolderCreateViewHolder);
            }
            this.mViewHolderProviderManager.bindData(recyclerViewHolderCreateViewHolder, iDMComponent);
            if (iDMComponent == this.mStickyComponentInHeader) {
                this.mStickyHolderInHeader = recyclerViewHolderCreateViewHolder;
                if (iDMComponent.getStatus() == 0) {
                    modifyStickyStatus(iDMComponent);
                    hideStickyView(recyclerViewHolderCreateViewHolder);
                } else {
                    this.mStickyComponentInitVisible = true;
                }
            }
        }
    }

    public final void modifyStickyStatus(IDMComponent iDMComponent) {
        iDMComponent.getData().put("status", "normal");
        ArrayList arrayList = new ArrayList();
        arrayList.add(iDMComponent);
        refreshComponents(arrayList);
    }

    public final void rebuildBody() {
        this.mAdapter.setData(this.mDataSource.getBodyList());
        this.mAdapter.notifyDataSetChanged();
    }

    public final void rebuildFooter() {
        ViewGroup viewGroup = this.mFooterView;
        if (viewGroup != null) {
            if (viewGroup.getChildCount() > 0) {
                this.mFooterView.removeAllViews();
            }
            if (this.mFooterViewHolders.size() > 0) {
                this.mFooterViewHolders.clear();
            }
            List<IDMComponent> footerList = this.mDataSource.getFooterList();
            if (footerList == null || footerList.size() <= 0) {
                return;
            }
            for (IDMComponent iDMComponent : footerList) {
                RecyclerViewHolder recyclerViewHolderCreateViewHolder = this.mViewHolderProviderManager.createViewHolder(this.mFooterView, this.mViewHolderProviderManager.getItemViewType(iDMComponent));
                View view = recyclerViewHolderCreateViewHolder.itemView;
                if (view != null) {
                    this.mFooterView.addView(view);
                    this.mFooterViewHolders.add(recyclerViewHolderCreateViewHolder);
                }
                this.mViewHolderProviderManager.bindData(recyclerViewHolderCreateViewHolder, iDMComponent);
                if (iDMComponent == this.mStickyComponentInFooter) {
                    this.mStickyHolderInFooter = recyclerViewHolderCreateViewHolder;
                    hideStickyView(recyclerViewHolderCreateViewHolder);
                }
            }
        }
    }

    public void refresh(int i) {
        if ((i & 1) != 0) {
            refreshHeader();
        }
        if ((i & 2) != 0) {
            refreshBody();
        }
        if ((i & 4) != 0) {
            refreshFooter();
        }
    }

    public final void refreshHeader() {
        List<IDMComponent> headerList = this.mDataSource.getHeaderList();
        for (int i = 0; i < headerList.size(); i++) {
            this.mViewHolderProviderManager.bindData(this.mHeaderViewHolders.get(i), headerList.get(i));
        }
    }

    public final void refreshBody() {
        this.mAdapter.notifyDataSetChanged();
    }

    public final void refreshFooter() {
        List<IDMComponent> footerList = this.mDataSource.getFooterList();
        for (int i = 0; i < footerList.size(); i++) {
            this.mViewHolderProviderManager.bindData(this.mFooterViewHolders.get(i), footerList.get(i));
        }
    }

    public void registerNativeViewHolderCreator(String str, IViewHolderCreator iViewHolderCreator) {
        this.mViewHolderProviderManager.registerNativeViewHolder(str, iViewHolderCreator);
    }

    public void setHeaderStickyInfo(int i, IDMComponent iDMComponent) {
        this.mRawComponentIndexForHeader = i;
        this.mStickyComponentInHeader = iDMComponent;
    }

    public final void showStickyView(RecyclerViewHolder recyclerViewHolder) {
        View view;
        if (recyclerViewHolder == null || (view = recyclerViewHolder.itemView) == null) {
            return;
        }
        view.setVisibility(0);
    }

    public final void hideStickyView(RecyclerViewHolder recyclerViewHolder) {
        View view;
        if (recyclerViewHolder == null || (view = recyclerViewHolder.itemView) == null) {
            return;
        }
        view.setVisibility(8);
    }

    public void registerDynamicEventListener(OnDynamicEventListener onDynamicEventListener) {
        registerService(OnDynamicEventListener.class, onDynamicEventListener);
    }

    public final void downloadTemplates() {
        UMLLUtil.logInfoUltronTemplateDownload(getBizName(), null);
        HashMap map = new HashMap();
        for (DynamicTemplate dynamicTemplate : this.mDataSource.getDynamicTemplateList()) {
            String str = dynamicTemplate.containerType;
            if (!TextUtils.equals("native", str)) {
                if (map.containsKey(str)) {
                    ((List) map.get(str)).add(dynamicTemplate);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dynamicTemplate);
                    map.put(str, arrayList);
                }
            }
        }
        if (map.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.mTemplateProviderManager.downloadTemplates((String) entry.getKey(), (List) entry.getValue(), this.mInnerDXTemplateDownloadListener);
        }
    }

    public int getContainerRefreshType() {
        return this.containerRefreshType;
    }

    public Context getContext() {
        return this.mContext;
    }

    public <T> void registerService(@NonNull Class<T> cls, @NonNull T t) {
        this.mServiceMap.put(cls, t);
    }

    public <T> T getService(@NonNull Class<T> cls) {
        Object obj = this.mServiceMap.get(cls);
        if (obj != null) {
            return cls.cast(obj);
        }
        return null;
    }

    public void setMarkType(int i) {
        this.mMarkType = i;
    }

    public void setUseRenderErrorAlert(boolean z) {
        mUseRenderErrorAlert = z;
    }

    public boolean getUseRenderErrorAlert() {
        return mUseRenderErrorAlert;
    }

    public int getMarkType() {
        return this.mMarkType;
    }

    public String getModuleName() {
        return this.mModuleName;
    }

    public String getBizName() {
        return this.mBizName;
    }

    public void setBizName(String str) {
        this.mBizName = str;
    }

    public void refreshComponents(List<IDMComponent> list) {
        if (list != null && (this.mRecyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            List<IDMComponent> bodyList = this.mDataSource.getBodyList();
            this.mAdapter.setData(bodyList);
            List<IDMComponent> headerList = this.mDataSource.getHeaderList();
            List<IDMComponent> footerList = this.mDataSource.getFooterList();
            List<IDMComponent> stickyTopList = this.mDataSource.getStickyTopList();
            List<IDMComponent> stickyBottomList = this.mDataSource.getStickyBottomList();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            for (IDMComponent iDMComponent : list) {
                if (bodyList.contains(iDMComponent)) {
                    arrayList.add(Integer.valueOf(bodyList.indexOf(iDMComponent)));
                }
                if (headerList.contains(iDMComponent)) {
                    i = 1;
                }
                if (footerList.contains(iDMComponent)) {
                    z = true;
                }
                if (stickyTopList != null && stickyTopList.contains(iDMComponent)) {
                    z2 = true;
                }
                if (stickyBottomList != null && stickyBottomList.contains(iDMComponent)) {
                    z3 = true;
                }
            }
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList);
                int iIntValue = ((Integer) arrayList.get(0)).intValue();
                this.mAdapter.notifyItemRangeChanged(iIntValue, (((Integer) arrayList.get(arrayList.size() - 1)).intValue() - iIntValue) + 1);
            }
            refresh((z ? 4 : 0) | i | (z2 ? 8 : 0) | (z3 ? 16 : 0));
        }
    }

    public void removeComponents(List<IDMComponent> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        List<IDMComponent> bodyList = this.mDataSource.getBodyList();
        int iIndexOf = bodyList.indexOf(list.get(0));
        this.mAdapter.notifyItemRangeRemoved(iIndexOf, list.size());
        bodyList.removeAll(list);
        this.mAdapter.setData(bodyList);
        this.mAdapter.notifyItemRangeChanged(iIndexOf, this.mDataSource.getBodyList().size() - 1);
    }

    public void insertComponents(List<IDMComponent> list, IDMComponent iDMComponent) {
        if (list == null || list.size() == 0) {
            return;
        }
        List<IDMComponent> bodyList = this.mDataSource.getBodyList();
        int iIndexOf = iDMComponent != null ? bodyList.indexOf(iDMComponent) + 1 : 0;
        this.mAdapter.notifyItemRangeInserted(iIndexOf, list.size());
        bodyList.addAll(iIndexOf, list);
        this.mAdapter.setData(bodyList);
        this.mAdapter.notifyItemRangeChanged(iIndexOf, this.mDataSource.getBodyList().size() - 1);
    }

    public final void setupMessageChannel(List<IDMComponent> list) {
        if (list == null) {
            return;
        }
        for (final IDMComponent iDMComponent : list) {
            String key = iDMComponent.getKey();
            if (!TextUtils.isEmpty(key)) {
                MessageChannel messageChannel = new MessageChannel(key, this.messageManager) { // from class: com.alibaba.android.ultron.vfw.core.ViewEngine.6
                    @Override // com.taobao.android.ultron.message.MessageChannel
                    public void onMessage(Object obj) {
                        try {
                            ViewEngine.this.handleMessage(iDMComponent, obj);
                            super.onMessage(obj);
                        } catch (Throwable th) {
                            UnifyLog.m78505e("ViewEngine", "onMessage", th.getMessage());
                        }
                    }
                };
                iDMComponent.setMessageChannel(messageChannel);
                this.messageManager.registerChannel(messageChannel);
            }
        }
    }

    public final void handleMessage(IDMComponent iDMComponent, Object obj) {
        IDMComponentChangedListener iDMComponentChangedListener;
        if (obj instanceof JSONObject) {
            handleUpdateMessage(iDMComponent, (JSONObject) obj);
            return;
        }
        if (obj instanceof Map) {
            try {
                Map map = (Map) obj;
                JSONObject listener = IDMComponentUtils.getListener(iDMComponent);
                if (listener == null) {
                    return;
                }
                IDMComponent iDMComponent2 = (IDMComponent) map.get("postModel");
                JSONObject jSONObject = listener.getJSONObject(iDMComponent2.getKey());
                if (jSONObject == null) {
                    return;
                }
                String string = jSONObject.getString("type");
                if (TextUtils.isEmpty(string) || (iDMComponentChangedListener = this.componentChangedListenerMap.get(string)) == null) {
                    return;
                }
                iDMComponentChangedListener.onIDMComponentChanged(iDMComponent, iDMComponent2, jSONObject.getJSONObject(ProtocolConst.KEY_FIELDS));
            } catch (Throwable th) {
                UnifyLog.m78505e("ViewEngine", th.toString());
            }
        }
    }

    public final void handleUpdateMessage(IDMComponent iDMComponent, JSONObject jSONObject) {
        JSONObject data;
        if (TextUtils.equals(jSONObject.getString("type"), "updateItem")) {
            String componentPosition = ParseModule.getComponentPosition(iDMComponent);
            if (TextUtils.equals(componentPosition, ProtocolConst.VAL_POSITION_STICKY_TOP) || TextUtils.equals(componentPosition, ProtocolConst.VAL_POSITION_STICKY_BOTTOM)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("message");
                if (jSONObject2 != null && (data = iDMComponent.getData()) != null) {
                    data.putAll(jSONObject2);
                    iDMComponent.writeBackData(data, false);
                }
                if (TextUtils.equals(componentPosition, ProtocolConst.VAL_POSITION_STICKY_TOP)) {
                    refresh(8);
                } else if (TextUtils.equals(componentPosition, ProtocolConst.VAL_POSITION_STICKY_BOTTOM)) {
                    refresh(16);
                }
            }
        }
    }

    public void registerIDMComponentChangedListener(String str, IDMComponentChangedListener iDMComponentChangedListener) {
        if (TextUtils.isEmpty(str) || iDMComponentChangedListener == null) {
            return;
        }
        this.componentChangedListenerMap.put(str, iDMComponentChangedListener);
    }

    public final void registerIDMComponentChangedListeners() {
        registerIDMComponentChangedListener("check_mutex", new CheckMutexListener());
        registerIDMComponentChangedListener("check_hidden", new CheckHiddenListener());
    }

    public MessageManager getMessageManager() {
        return this.messageManager;
    }
}
