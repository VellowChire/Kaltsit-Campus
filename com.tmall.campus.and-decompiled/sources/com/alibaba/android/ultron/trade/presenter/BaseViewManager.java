package com.alibaba.android.ultron.trade.presenter;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.ultron.trade.R$drawable;
import com.alibaba.android.ultron.trade.data.TradeDataSource;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.event.base.TradeEventHandler;
import com.alibaba.android.ultron.trade.event.model.OpenPopupWindowEventModel;
import com.alibaba.android.ultron.trade.monitor.IMonitor;
import com.alibaba.android.ultron.trade.theme.ThemeManager;
import com.alibaba.android.ultron.trade.utils.MonitorUtils;
import com.alibaba.android.ultron.trade.utils.SizeUtils;
import com.alibaba.android.ultron.trade.utils.TypeConvertUtils;
import com.alibaba.android.ultron.vfw.adapter.RecyclerViewAdapter;
import com.alibaba.android.ultron.vfw.core.DataSource;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.alibaba.android.ultron.vfw.event.ComponentLifecycleCallback;
import com.alibaba.android.ultron.vfw.event.OnDynamicEventListener;
import com.alibaba.android.ultron.vfw.popupwindow.PopupWindowManager;
import com.alibaba.android.ultron.vfw.viewholder.IViewHolderCreator;
import com.alibaba.android.ultron.vfw.viewholder.RecyclerViewHolder;
import com.alibaba.android.ultron.vfw.web.IWebEventBridge;
import com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor;
import com.taobao.android.dinamic.exception.DinamicException;
import com.taobao.android.dinamic.expression.parser.AbsDinamicDataParser;
import com.taobao.android.dinamicx.expression.parser.IDXDataParser;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.android.ultron.common.utils.TimeProfileUtil;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.imp.ParseModule;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BaseViewManager {
    public Activity mContext;
    public ViewGroup mFooterView;
    public ViewGroup mHeaderView;
    public PopupWindowManager mPopupWindowManager;
    public Pair<IDMComponent, IDMEvent> mPopupWindowTrigger;
    public IPresenter mPresenter;
    public RecyclerView mRecyclerView;
    public ViewEngine mViewEngine;
    public String mStickyTagInHeader = "";
    public String mTriggerTagForHeader = "";
    public String mBizName = "";

    public void initView(LinearLayout linearLayout, @NonNull RecyclerView recyclerView, LinearLayout linearLayout2) {
    }

    public BaseViewManager(IPresenter iPresenter) {
        if (iPresenter == null) {
            throw new IllegalArgumentException("param presenter can not be null");
        }
        this.mPresenter = iPresenter;
        this.mContext = iPresenter.getContext();
        if (iPresenter instanceof BasePresenter) {
            Activity activity = this.mContext;
            String moduleName = iPresenter.getModuleName();
            ((BasePresenter) iPresenter).getPerfOptConfig();
            this.mViewEngine = new ViewEngine(activity, moduleName, null);
        } else {
            this.mViewEngine = new ViewEngine(this.mContext, iPresenter.getModuleName());
        }
        setDinamicContext();
        init();
    }

    public final void init() {
        this.mViewEngine.setComponentLifecycleCallback(new ComponentLifecycleCallback() { // from class: com.alibaba.android.ultron.trade.presenter.BaseViewManager.1
            @Override // com.alibaba.android.ultron.vfw.event.ComponentLifecycleCallback
            public void onCreateViewHolder(ViewGroup viewGroup, int i, Map<String, Object> map) {
            }

            @Override // com.alibaba.android.ultron.vfw.event.ComponentLifecycleCallback
            public void onBindData(RecyclerViewHolder recyclerViewHolder, IDMComponent iDMComponent, Map<String, Object> map) {
                Map<String, List<IDMEvent>> eventMap;
                List<IDMEvent> list;
                if (iDMComponent == null || (eventMap = iDMComponent.getEventMap()) == null || (list = eventMap.get("exposureItem")) == null) {
                    return;
                }
                TradeEventHandler tradeEventHandler = BaseViewManager.this.mPresenter.getTradeEventHandler();
                for (int i = 0; i < list.size(); i++) {
                    IDMEvent iDMEvent = list.get(i);
                    if (iDMEvent != null) {
                        String type = iDMEvent.getType();
                        if (!TextUtils.isEmpty(type)) {
                            TradeEvent eventType = tradeEventHandler.buildTradeEvent().setEventType(type);
                            eventType.setComponent(iDMComponent);
                            eventType.setTriggerArea("exposureItem");
                            eventType.setEventParams(iDMEvent);
                            tradeEventHandler.dispatchEvent(eventType);
                        }
                    }
                }
            }
        });
    }

    public void setBizName(String str) {
        this.mBizName = str;
        this.mViewEngine.setBizName(str);
    }

    public final void setDinamicContext() {
        this.mViewEngine.addDinamicContextData("dianmicContextKeyPresenter", this.mPresenter);
    }

    public void registerDynamicEventListener(OnDynamicEventListener onDynamicEventListener) {
        this.mViewEngine.registerDynamicEventListener(onDynamicEventListener);
    }

    public void registerViewHolderCreator(String str, IViewHolderCreator iViewHolderCreator) {
        ViewEngine viewEngine = this.mViewEngine;
        if (viewEngine == null) {
            throw new IllegalArgumentException("initView method did not invoked");
        }
        viewEngine.registerNativeViewHolderCreator(str, iViewHolderCreator);
    }

    public void v3RegisterDinamicXParser(long j, @NonNull IDXDataParser iDXDataParser) {
        this.mViewEngine.getDinamicXEngineManager().getDxEngine().registerDataParser(j, iDXDataParser);
    }

    public void v3RegisterDinamicXView(long j, @NonNull IDXBuilderWidgetNode iDXBuilderWidgetNode) {
        this.mViewEngine.getDinamicXEngineManager().getDxEngine().registerWidget(j, iDXBuilderWidgetNode);
    }

    public void v2RegisterDinamicXParser(String str, @NonNull AbsDinamicDataParser absDinamicDataParser) {
        try {
            this.mViewEngine.getDinamicXEngineManager().getDxEngine().v2RegisterParser(str, absDinamicDataParser);
        } catch (DinamicException e) {
            UnifyLog.m78505e("dinamicX", "" + e.getMessage());
        }
    }

    public void v2registerDinamicXView(String str, @NonNull DinamicViewAdvancedConstructor dinamicViewAdvancedConstructor) {
        try {
            this.mViewEngine.getDinamicXEngineManager().getDxEngine().v2RegisterView(str, dinamicViewAdvancedConstructor);
        } catch (DinamicException e) {
            UnifyLog.m78505e("dinamicX", "" + e.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void rebuild(TradeDataSource tradeDataSource) {
        IDMComponent iDMComponent;
        List<IDMComponent> body;
        List<IDMComponent> footer;
        TimeProfileUtil.stage(TimeProfileUtil.KEY_ULTRON_PROFILE, "viewmanager rebuild start");
        UnifyLog.m78505e("BaseViewManager", "rebuild");
        if (tradeDataSource != null) {
            List<IDMComponent> header = tradeDataSource.getHeader();
            int i = 0;
            if (header != null) {
                UnifyLog.m78505e("BaseViewManager", "log component header");
                logComponents(header);
                for (int i2 = 0; i2 < header.size(); i2++) {
                    iDMComponent = tradeDataSource.getHeader().get(i2);
                    if (this.mStickyTagInHeader.equals(iDMComponent.getTag())) {
                        break;
                    }
                }
                iDMComponent = null;
                body = tradeDataSource.getBody();
                if (body != null) {
                    UnifyLog.m78505e("BaseViewManager", "log component body");
                    logComponents(body);
                    while (true) {
                        if (i >= body.size()) {
                            break;
                        }
                        if (this.mTriggerTagForHeader.equals(tradeDataSource.getBody().get(i).getTag()) && iDMComponent != null) {
                            this.mViewEngine.setHeaderStickyInfo(i, iDMComponent);
                            break;
                        }
                        i++;
                    }
                }
                footer = tradeDataSource.getFooter();
                if (footer != null) {
                    UnifyLog.m78505e("BaseViewManager", "log component footer");
                    logComponents(footer);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(tradeDataSource.getHeader());
                arrayList.addAll(tradeDataSource.getBody());
                arrayList.addAll(tradeDataSource.getFooter());
                if (tradeDataSource.getStickyTop() != null) {
                    arrayList.addAll(tradeDataSource.getStickyTop());
                }
                if (tradeDataSource.getStickyBottom() != null) {
                    arrayList.addAll(tradeDataSource.getStickyBottom());
                }
                DataSource dataSource = new DataSource();
                dataSource.setBodyList(tradeDataSource.getBody());
                dataSource.setHeaderList(tradeDataSource.getHeader());
                dataSource.setFooterList(tradeDataSource.getFooter());
                dataSource.setStickyTopList(tradeDataSource.getStickyTop());
                dataSource.setStickyBottomList(tradeDataSource.getStickyBottom());
                this.mViewEngine.setDataSource(dataSource);
                dataSource.setDynamicTemplateList(this.mPresenter.getDataContext().getDynamicTemplateList());
                this.mViewEngine.rebuild(31);
                if (MonitorUtils.isMonitorInterface(this.mContext)) {
                    ((IMonitor) this.mContext).setMonitorStart(true);
                }
            } else {
                iDMComponent = null;
                body = tradeDataSource.getBody();
                if (body != null) {
                }
                footer = tradeDataSource.getFooter();
                if (footer != null) {
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(tradeDataSource.getHeader());
                arrayList2.addAll(tradeDataSource.getBody());
                arrayList2.addAll(tradeDataSource.getFooter());
                if (tradeDataSource.getStickyTop() != null) {
                }
                if (tradeDataSource.getStickyBottom() != null) {
                }
                DataSource dataSource2 = new DataSource();
                dataSource2.setBodyList(tradeDataSource.getBody());
                dataSource2.setHeaderList(tradeDataSource.getHeader());
                dataSource2.setFooterList(tradeDataSource.getFooter());
                dataSource2.setStickyTopList(tradeDataSource.getStickyTop());
                dataSource2.setStickyBottomList(tradeDataSource.getStickyBottom());
                this.mViewEngine.setDataSource(dataSource2);
                dataSource2.setDynamicTemplateList(this.mPresenter.getDataContext().getDynamicTemplateList());
                this.mViewEngine.rebuild(31);
                if (MonitorUtils.isMonitorInterface(this.mContext)) {
                }
            }
        }
        TimeProfileUtil.stage(TimeProfileUtil.KEY_ULTRON_PROFILE, "viewmanager rebuild end");
    }

    public final void logComponents(List<IDMComponent> list) {
        if (list == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            IDMComponent iDMComponent = list.get(i);
            if (iDMComponent != null) {
                sb.append("type: ");
                sb.append(iDMComponent.getType());
                sb.append("tag: ");
                sb.append(iDMComponent.getTag());
                sb.append("containerType: ");
                sb.append(iDMComponent.getContainerType());
                sb.append("\n");
            }
        }
        UnifyLog.m78505e("BaseViewManager", "logComponents", sb.toString());
    }

    public void refreshCurrentContainer() {
        PopupWindowManager popupWindowManager = this.mPopupWindowManager;
        if (popupWindowManager != null && popupWindowManager.isShowing()) {
            this.mPopupWindowManager.refreshBody();
        } else {
            refresh();
        }
    }

    public void refresh() {
        refresh(31);
    }

    public void refresh(int i) {
        this.mViewEngine.refresh(i);
    }

    public void showPopup(List<IDMComponent> list, OpenPopupWindowEventModel openPopupWindowEventModel, PopupWindowManager.OnCancelListener onCancelListener) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (IDMComponent iDMComponent : list) {
            String componentPosition = ParseModule.getComponentPosition(iDMComponent);
            if (ProtocolConst.VAL_POSITION_FOOTER.equals(componentPosition)) {
                arrayList.add(iDMComponent);
            } else if (ProtocolConst.VAL_POSITION_HEADER.equals(componentPosition)) {
                arrayList3.add(iDMComponent);
            } else {
                arrayList2.add(iDMComponent);
            }
        }
        DataSource dataSource = new DataSource();
        dataSource.setBodyList(arrayList2);
        dataSource.setHeaderList(arrayList3);
        dataSource.setFooterList(arrayList);
        showPopup(dataSource, openPopupWindowEventModel, onCancelListener);
    }

    public void showPopup(DataSource dataSource, OpenPopupWindowEventModel openPopupWindowEventModel, PopupWindowManager.OnCancelListener onCancelListener) {
        if (dataSource == null) {
            return;
        }
        if (openPopupWindowEventModel == null) {
            openPopupWindowEventModel = new OpenPopupWindowEventModel();
        }
        PopupWindowManager popupWindowManager = new PopupWindowManager(this.mViewEngine);
        this.mPopupWindowManager = popupWindowManager;
        popupWindowManager.setDataSource(dataSource);
        PopupWindowManager.WindowConfig windowConfig = new PopupWindowManager.WindowConfig();
        windowConfig.setWindowBackgroundColor(-1);
        OpenPopupWindowEventModel.Css css = openPopupWindowEventModel.getCss();
        if (css != null) {
            try {
                windowConfig.setWindowHeight(Float.parseFloat(css.getHeight()));
            } catch (Exception unused) {
            }
        } else {
            windowConfig.setWindowHeight(0.6f);
        }
        OpenPopupWindowEventModel.Options options = openPopupWindowEventModel.getOptions();
        if (options == null || "true".equals(options.getNeedCloseButton())) {
            windowConfig.setCloseImage(this.mContext.getResources().getDrawable(R$drawable.popup_close_btn));
        }
        windowConfig.setShowLocation(80);
        ThemeManager themeManager = this.mPresenter.getThemeManager();
        List<String> themeValue = themeManager.getThemeValue("popupWindowTopRadius");
        int iString2int = 0;
        int iString2int2 = (themeValue == null || themeValue.size() <= 0) ? 0 : TypeConvertUtils.string2int(themeValue.get(0));
        List<String> themeValue2 = themeManager.getThemeValue("popupWindowBottomRadius");
        if (themeValue2 != null && themeValue2.size() > 0) {
            iString2int = TypeConvertUtils.string2int(themeValue2.get(0));
        }
        windowConfig.setWindowCornerRadius(SizeUtils.dp2px(this.mContext, iString2int2), SizeUtils.dp2px(this.mContext, iString2int));
        this.mPopupWindowManager.show(windowConfig);
        this.mPopupWindowManager.setOnCancelListener(onCancelListener);
    }

    public void closePopupWindow(boolean z) {
        PopupWindowManager popupWindowManager = this.mPopupWindowManager;
        if (popupWindowManager == null || !popupWindowManager.isShowing()) {
            return;
        }
        this.mPopupWindowManager.dismiss(z);
    }

    public ViewEngine getViewEngine() {
        return this.mViewEngine;
    }

    public boolean isPopupShowing() {
        PopupWindowManager popupWindowManager = this.mPopupWindowManager;
        return popupWindowManager != null && popupWindowManager.isShowing();
    }

    public void setPopupWindowTrigger(Pair<IDMComponent, IDMEvent> pair) {
        this.mPopupWindowTrigger = pair;
    }

    public Pair<IDMComponent, IDMEvent> getPopupWindowTrigger() {
        return this.mPopupWindowTrigger;
    }

    public void bindViewTree(LinearLayout linearLayout, @NonNull RecyclerView recyclerView, LinearLayout linearLayout2) {
        this.mHeaderView = linearLayout;
        this.mRecyclerView = recyclerView;
        this.mFooterView = linearLayout2;
        this.mViewEngine.bindViewTree(linearLayout, recyclerView, linearLayout2);
    }

    public void setAdapter(RecyclerViewAdapter recyclerViewAdapter) {
        this.mViewEngine.setAdapter(recyclerViewAdapter);
    }

    public void registerWebEventListener(String str, IWebEventBridge iWebEventBridge) {
        this.mViewEngine.registerWebBridge(str, iWebEventBridge);
    }
}
