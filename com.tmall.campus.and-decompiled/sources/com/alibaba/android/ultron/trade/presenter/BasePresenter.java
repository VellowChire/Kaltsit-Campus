package com.alibaba.android.ultron.trade.presenter;

import android.app.Activity;
import android.content.Intent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.ultron.trade.bridge.ClosePopupBridge;
import com.alibaba.android.ultron.trade.bridge.GetComponentData;
import com.alibaba.android.ultron.trade.data.TradeDataSource;
import com.alibaba.android.ultron.trade.dinamicX.constructor.TradePriceViewConstructor;
import com.alibaba.android.ultron.trade.dinamicX.constructor.TradeRichTextViewConstructor;
import com.alibaba.android.ultron.trade.dinamicX.constructor.TradeTextInputConstructor;
import com.alibaba.android.ultron.trade.dinamicX.parser.GradientColor;
import com.alibaba.android.ultron.trade.dinamicX.parser.Platform;
import com.alibaba.android.ultron.trade.dinamicX.parser.Theme;
import com.alibaba.android.ultron.trade.dinamicx3.constructor.TDTextInputWidgetNode;
import com.alibaba.android.ultron.trade.dinamicx3.constructor.TDTradePriceWidgetNode;
import com.alibaba.android.ultron.trade.dinamicx3.parser.TDColor;
import com.alibaba.android.ultron.trade.dinamicx3.parser.TDPlatform;
import com.alibaba.android.ultron.trade.dinamicx3.parser.TDTheme;
import com.alibaba.android.ultron.trade.event.base.EventSubscribeUtil;
import com.alibaba.android.ultron.trade.event.base.ISubscriber;
import com.alibaba.android.ultron.trade.event.base.TradeEventHandler;
import com.alibaba.android.ultron.trade.theme.ThemeManager;
import com.alibaba.android.ultron.vfw.perf.PerfOpt;
import com.alibaba.android.ultron.vfw.viewholder.IViewHolderCreator;
import com.alibaba.android.ultron.vfw.web.IWebEventBridge;
import com.taobao.android.dinamicx.template.utils.DXHashUtil;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.utils.TimeProfileUtil;
import com.taobao.android.ultron.datamodel.IDMContext;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BasePresenter implements IPresenter {
    public String mBizName = "default";
    public Activity mContext;
    public BaseDataManager mDataManager;
    public ThemeManager mThemeManager;
    public TradeEventHandler mTradeEventHandler;
    public BaseViewManager mViewManager;

    public PerfOpt.Config getPerfOptConfig() {
        return null;
    }

    public BasePresenter(Activity activity) {
        this.mContext = activity;
        TimeProfileUtil.stage(TimeProfileUtil.KEY_ULTRON_PROFILE, "BasePresenter start");
    }

    public void init(BaseDataManager baseDataManager, BaseViewManager baseViewManager) {
        this.mDataManager = baseDataManager;
        this.mViewManager = baseViewManager;
        this.mThemeManager = new ThemeManager(this.mContext);
        TradeEventHandler tradeEventHandler = new TradeEventHandler(this);
        this.mTradeEventHandler = tradeEventHandler;
        this.mViewManager.registerDynamicEventListener(tradeEventHandler);
        registerDinamicXView();
        registerDinamicXParser();
        initEventSubscriber();
        registerBridge();
    }

    public void registerBridge() {
        registerWebEventListener("closePopup", new ClosePopupBridge(this));
        registerWebEventListener("getComponentData", new GetComponentData(this));
    }

    public void registerDinamicXView() {
        this.mViewManager.v2registerDinamicXView("TradePriceView", new TradePriceViewConstructor());
        this.mViewManager.v2registerDinamicXView("TradeRichTextView", new TradeRichTextViewConstructor());
        this.mViewManager.v2registerDinamicXView("TradeTextInput", new TradeTextInputConstructor());
        this.mViewManager.v3RegisterDinamicXView(TDTextInputWidgetNode.DX_WIDGET_ID, new TDTextInputWidgetNode.Builder());
        this.mViewManager.v3RegisterDinamicXView(TDTradePriceWidgetNode.DX_WIDGET_ID, new TDTradePriceWidgetNode.Builder());
    }

    public void registerDinamicXParser() {
        this.mViewManager.v2RegisterDinamicXParser("gradient", new GradientColor());
        this.mViewManager.v2RegisterDinamicXParser("theme", new Theme());
        this.mViewManager.v2RegisterDinamicXParser("platform", new Platform());
        this.mViewManager.v3RegisterDinamicXParser(DXHashUtil.hash("tdPlatform"), new TDPlatform());
        this.mViewManager.v3RegisterDinamicXParser(DXHashUtil.hash("tdcolor"), new TDColor());
        this.mViewManager.v3RegisterDinamicXParser(DXHashUtil.hash("theme"), new TDTheme());
    }

    public void initEventSubscriber() {
        Map<String, Class<? extends ISubscriber>> eventsToSubscribe = EventSubscribeUtil.getEventsToSubscribe();
        if (eventsToSubscribe == null || eventsToSubscribe.isEmpty()) {
            return;
        }
        try {
            for (Map.Entry<String, Class<? extends ISubscriber>> entry : eventsToSubscribe.entrySet()) {
                this.mTradeEventHandler.addSubscriber(entry.getKey(), entry.getValue().newInstance());
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.alibaba.android.ultron.trade.presenter.IPresenter
    public Activity getContext() {
        return this.mContext;
    }

    @Override // com.alibaba.android.ultron.trade.presenter.IPresenter
    public TradeEventHandler getTradeEventHandler() {
        return this.mTradeEventHandler;
    }

    @Override // com.alibaba.android.ultron.trade.presenter.IPresenter
    public ThemeManager getThemeManager() {
        return this.mThemeManager;
    }

    @Override // com.alibaba.android.ultron.trade.presenter.IPresenter
    public BaseDataManager getDataManager() {
        return this.mDataManager;
    }

    @Override // com.alibaba.android.ultron.trade.presenter.IPresenter
    public void respondToLinkage(IDMComponent iDMComponent) {
        this.mDataManager.respondToLinkage(iDMComponent);
    }

    @Override // com.alibaba.android.ultron.trade.presenter.IPresenter
    public BaseViewManager getViewManager() {
        return this.mViewManager;
    }

    @Override // com.alibaba.android.ultron.trade.presenter.IPresenter
    public IDMContext getDataContext() {
        return this.mDataManager.getDataContext();
    }

    public void initView(LinearLayout linearLayout, @NonNull RecyclerView recyclerView, LinearLayout linearLayout2) {
        this.mViewManager.initView(linearLayout, recyclerView, linearLayout2);
    }

    public void rebuild(TradeDataSource tradeDataSource) {
        this.mTradeEventHandler.checkNeedAutoJump(tradeDataSource);
        this.mViewManager.rebuild(tradeDataSource);
    }

    public void registerViewHolderCreator(String str, IViewHolderCreator iViewHolderCreator) {
        this.mViewManager.registerViewHolderCreator(str, iViewHolderCreator);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        this.mTradeEventHandler.handleActivityResult(i, i2, intent);
    }

    public void registerWebEventListener(String str, IWebEventBridge iWebEventBridge) {
        this.mViewManager.registerWebEventListener(str, iWebEventBridge);
    }
}
