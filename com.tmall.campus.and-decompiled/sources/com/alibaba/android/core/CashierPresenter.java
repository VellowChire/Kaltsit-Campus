package com.alibaba.android.core;

import android.app.Activity;
import android.content.Intent;
import android.widget.RelativeLayout;
import com.alibaba.android.dinamicx.DXDataParserHaloTheme;
import com.alibaba.android.events.CashierOpenPopupWindowSubscriber;
import com.alibaba.android.events.SelectAndAsyncSubscriber;
import com.alibaba.android.events.SelectArrayAndAsyncSubscriber;
import com.alibaba.android.events.SelectIndexOfArraySubscriber;
import com.alibaba.android.events.ShowMorePaymentSubscriber;
import com.alibaba.android.events.ShowPriceDetailSubscriber;
import com.alibaba.android.events.SubmitSubscriber;
import com.alibaba.android.halo.monitor.MonitorFactory;
import com.alibaba.android.halo.monitor.bean.ModuleInfo;
import com.alibaba.android.status.StatusManager;
import com.alibaba.android.ultron.trade.data.request.ApiSetting;
import com.alibaba.android.ultron.trade.data.request.Request;
import com.alibaba.android.ultron.trade.presenter.BasePresenter;
import com.alibaba.android.ultron.trade.utils.TraceInfoUtils;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.alibaba.android.ultron.vfw.viewholder.AbsViewHolder;
import com.alibaba.android.ultron.vfw.viewholder.IViewHolderCreator;
import com.alibaba.android.utils.CashierAlarmMonitor;
import com.alibaba.android.widget.BundleLineComponent;
import com.alibaba.android.widget.CashierBundleLineViewHolder;
import com.alibaba.android.widget.DXHaloHtmlViewWidgetNode;
import com.taobao.android.ultron.datamodel.AbsRequestCallback;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Map;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public class CashierPresenter extends BasePresenter {
    public Activity activity;
    public CashierConfig cashierConfig;
    public RelativeLayout cashierErrorView;
    public CashierDataManager mDataManager;
    public StatusManager mStatusManager;
    public CashierViewManager mViewManager;

    public final void setTimeProfileListener(CashierAlarmMonitor cashierAlarmMonitor) {
    }

    public CashierPresenter(Activity activity) {
        super(activity);
        this.activity = activity;
    }

    public void setUp(CashierConfig cashierConfig) {
        this.cashierConfig = cashierConfig;
        this.mDataManager = createDataManager();
        CashierViewManager cashierViewManagerCreateViewManager = createViewManager();
        this.mViewManager = cashierViewManagerCreateViewManager;
        init(this.mDataManager, cashierViewManagerCreateViewManager);
        cashierConfig.initReqParams(this.activity);
        setApiSetting();
        this.mStatusManager = createStatusManager();
        initMonitor();
    }

    public final void initMonitor() {
        MonitorFactory.setUp(this.activity);
        CashierAlarmMonitor cashierAlarmMonitor = new CashierAlarmMonitor();
        cashierAlarmMonitor.setDebug(false).setCommitToRemote(this.cashierConfig.commitArmsToRemote).setUp(new ModuleInfo("halo-trade-sdk", "rear_cashier", "3.1.5", this.cashierConfig.bizCode, "cashier", ""));
        MonitorFactory.register("rear_cashier", cashierAlarmMonitor);
        setTimeProfileListener(cashierAlarmMonitor);
    }

    @Override // com.alibaba.android.ultron.trade.presenter.BasePresenter
    public void initEventSubscriber() {
        super.initEventSubscriber();
        this.mTradeEventHandler.addSubscriber("selectAndAsync", new SelectAndAsyncSubscriber());
        this.mTradeEventHandler.addSubscriber("showMorePayment", new ShowMorePaymentSubscriber());
        this.mTradeEventHandler.addSubscriber(ProtocolConst.KEY_SUBMIT, new SubmitSubscriber());
        this.mTradeEventHandler.addSubscriber("showPriceDetail", new ShowPriceDetailSubscriber());
        this.mTradeEventHandler.addSubscriber("selectArrayAndAsync", new SelectArrayAndAsyncSubscriber());
        this.mTradeEventHandler.addSubscriber("selectIndexOfArray", new SelectIndexOfArraySubscriber());
        this.mTradeEventHandler.replaceSubscriber("openPopupWindow", new CashierOpenPopupWindowSubscriber());
    }

    @Override // com.alibaba.android.ultron.trade.presenter.BasePresenter
    public void registerDinamicXParser() {
        super.registerDinamicXParser();
        registerViewHolderCreator(BundleLineComponent.COMPONENT_TAG, new IViewHolderCreator() { // from class: com.alibaba.android.core.CashierPresenter$$ExternalSyntheticLambda0
            @Override // com.alibaba.android.ultron.vfw.viewholder.IViewHolderCreator
            public final AbsViewHolder create(ViewEngine viewEngine) {
                return new CashierBundleLineViewHolder(viewEngine);
            }
        });
        this.mViewManager.v3RegisterDinamicXParser(-1680736961695715936L, new DXDataParserHaloTheme(getContext(), this.cashierConfig.theme));
        this.mViewManager.v3RegisterDinamicXView(7021935364608586944L, new DXHaloHtmlViewWidgetNode());
    }

    public CashierDataManager createDataManager() {
        return new CashierDataManager(this.activity, this);
    }

    public CashierViewManager createViewManager() {
        return new CashierViewManager(this);
    }

    public StatusManager createStatusManager() {
        StatusManager statusManager = this.cashierConfig.statusManager;
        return statusManager != null ? statusManager : new StatusManager(this);
    }

    public StatusManager getStatusManager() {
        return this.mStatusManager;
    }

    @Override // com.alibaba.android.ultron.trade.presenter.IPresenter
    public String getModuleName() {
        return "purchase";
    }

    public void setApiSetting() {
        ApiSetting apiSettingNewInstance = ApiSetting.newInstance();
        apiSettingNewInstance.setBuildOrder(Request.newInstance().appendParams(this.cashierConfig.reqParams));
        this.mDataManager.setApiSetting(apiSettingNewInstance);
    }

    public CashierConfig getCashierConfig() {
        return this.cashierConfig;
    }

    public void build() {
        this.cashierErrorView.setVisibility(8);
        this.mDataManager.build(new AbsRequestCallback() { // from class: com.alibaba.android.core.CashierPresenter.1
            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onError(int i, MtopResponse mtopResponse, Object obj, boolean z, Map<String, ? extends Object> map) {
                CashierPresenter.this.mStatusManager.dismissLoading(1);
                CashierPresenter.this.cashierErrorView.setVisibility(0);
                if (mtopResponse == null) {
                    return;
                }
                CashierPresenter.this.mStatusManager.notifyOnError(1, mtopResponse);
            }

            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onSuccess(int i, MtopResponse mtopResponse, Object obj, IDMContext iDMContext, Map<String, ? extends Object> map) {
                CashierPresenter.this.mStatusManager.dismissLoading(1);
                if (mtopResponse == null) {
                    return;
                }
                byte[] bytedata = mtopResponse.getBytedata();
                TraceInfoUtils.getTraceIds(mtopResponse);
                if (bytedata == null || bytedata.length == 0) {
                    CashierPresenter.this.mStatusManager.notifyOnEmpty(1, mtopResponse);
                } else {
                    CashierPresenter cashierPresenter = CashierPresenter.this;
                    cashierPresenter.rebuild(cashierPresenter.mDataManager.getDataSource());
                }
            }
        });
        this.mStatusManager.showLoading(1);
    }

    public void setCashierErrorView(RelativeLayout relativeLayout) {
        this.cashierErrorView = relativeLayout;
    }

    @Override // com.alibaba.android.ultron.trade.presenter.BasePresenter
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.mDataManager.onActivityResult(i, i2, intent);
    }
}
