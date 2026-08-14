package com.alibaba.android.core;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.alibaba.android.halo.monitor.MonitorFactory;
import com.alibaba.android.pay.ICashierAlarmMonitor;
import com.alibaba.android.pay.PayRequest;
import com.alibaba.android.pay.PayResultInfo;
import com.alibaba.android.pay.PayTask;
import com.alibaba.android.request.DataSetting;
import com.alibaba.android.request.bizRequest.AdjustOrderRequester;
import com.alibaba.android.request.bizRequest.BuildOrderRequester;
import com.alibaba.android.request.bizRequest.CreateOrderRequester;
import com.alibaba.android.request.bizRequest.MockBuildOrderRequester;
import com.alibaba.android.ultron.trade.data.request.ApiSetting;
import com.alibaba.android.ultron.trade.event.base.TradeEvent;
import com.alibaba.android.ultron.trade.presenter.BaseDataManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.AbsRequestCallback;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import java.util.Map;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public class CashierDataManager extends BaseDataManager {
    public Activity activity;
    public CashierConfig cashierConfig;
    public DataSetting mDataSetting;
    public PayRequest payRequest;

    public interface ResponseProcessListener {
    }

    public static /* synthetic */ ResponseProcessListener access$200(CashierDataManager cashierDataManager) {
        cashierDataManager.getClass();
        return null;
    }

    public CashierDataManager(Activity activity, CashierPresenter cashierPresenter) {
        super(cashierPresenter);
        this.activity = activity;
        setDataContext(new DMContext(false));
    }

    public void setApiSetting(ApiSetting apiSetting) {
        DataSetting dataSetting;
        if (apiSetting == null || (dataSetting = this.mDataSetting) == null) {
            return;
        }
        dataSetting.mergeApiSettings(apiSetting);
    }

    @Override // com.alibaba.android.ultron.trade.presenter.BaseDataManager
    public void initRequester() {
        this.cashierConfig = ((CashierPresenter) this.mPresenter).getCashierConfig();
        this.mDataSetting = DataSetting.newInstance();
        if (TextUtils.isEmpty(this.cashierConfig.mockInfo)) {
            this.mBuildRequester = new BuildOrderRequester(this, this.mContext, this.mDataSetting.getApiSettings().getBuildOrder());
        } else {
            this.mBuildRequester = new MockBuildOrderRequester(this, this.mContext, this.mDataSetting.getApiSettings().getBuildOrder(), this.cashierConfig.mockInfo);
        }
        this.mAdjustRequester = new AdjustOrderRequester(this, this.mContext, this.mDataSetting.getApiSettings().getAdjustOrder());
        this.mCreateRequester = new CreateOrderRequester(this, this.mContext, this.mDataSetting.getApiSettings().getCreateOrder());
    }

    @Override // com.alibaba.android.ultron.trade.presenter.BaseDataManager
    public void sendRespondRequest(IDMComponent iDMComponent, final TradeEvent tradeEvent, boolean z, AbsRequestCallback absRequestCallback, Object obj) {
        AdjustOrderRequester adjustOrderRequester = (AdjustOrderRequester) getAdjustRequester();
        adjustOrderRequester.setTrigger(iDMComponent);
        ((CashierPresenter) this.mPresenter).getStatusManager().showLoading(2);
        adjustOrderRequester.sendRequest(new AbsRequestCallback() { // from class: com.alibaba.android.core.CashierDataManager.1
            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onError(int i, MtopResponse mtopResponse, Object obj2, boolean z2, Map<String, ? extends Object> map) {
                if (mtopResponse == null) {
                    return;
                }
                TradeEvent tradeEvent2 = tradeEvent;
                if (tradeEvent2 != null) {
                    tradeEvent2.rollback();
                }
                mtopResponse.getRetCode();
                mtopResponse.getRetMsg();
                ((CashierPresenter) CashierDataManager.this.mPresenter).getStatusManager().dismissLoading(2);
                ((CashierPresenter) CashierDataManager.this.mPresenter).getStatusManager().notifyOnError(2, mtopResponse);
                CashierDataManager.access$200(CashierDataManager.this);
            }

            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onSuccess(int i, MtopResponse mtopResponse, Object obj2, IDMContext iDMContext, Map<String, ? extends Object> map) {
                ((CashierPresenter) CashierDataManager.this.mPresenter).getStatusManager().dismissLoading(2);
                byte[] bytedata = mtopResponse.getBytedata();
                if (bytedata == null || bytedata.length == 0) {
                    ((CashierPresenter) CashierDataManager.this.mPresenter).getStatusManager().notifyOnEmpty(2, mtopResponse);
                    UnifyLog.trace(((CashierPresenter) CashierDataManager.this.mPresenter).getModuleName(), "RateDataManager", "respondToLinkage onSuccess data empty", new String[0]);
                } else {
                    ((CashierPresenter) CashierDataManager.this.mPresenter).rebuild(CashierDataManager.this.mDataSource);
                    CashierDataManager.access$200(CashierDataManager.this);
                }
            }
        }, this.mDataContext, null);
    }

    public void build(final AbsRequestCallback absRequestCallback) {
        if (absRequestCallback == null) {
            return;
        }
        this.mBuildRequester.sendRequest(new AbsRequestCallback() { // from class: com.alibaba.android.core.CashierDataManager.2
            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onError(int i, MtopResponse mtopResponse, Object obj, boolean z, Map<String, ? extends Object> map) {
                absRequestCallback.onError(i, mtopResponse, obj, z, map);
                CashierDataManager.access$200(CashierDataManager.this);
            }

            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onSuccess(int i, MtopResponse mtopResponse, Object obj, IDMContext iDMContext, Map<String, ? extends Object> map) {
                absRequestCallback.onSuccess(i, mtopResponse, obj, iDMContext, map);
                CashierDataManager.access$200(CashierDataManager.this);
            }
        }, this.mDataContext, null);
    }

    public void submit() {
        ((CashierPresenter) this.mPresenter).getStatusManager().showLoading(3);
        this.mCreateRequester.sendRequest(new AbsRequestCallback() { // from class: com.alibaba.android.core.CashierDataManager.3
            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onError(int i, MtopResponse mtopResponse, Object obj, boolean z, Map<String, ? extends Object> map) {
                ((CashierPresenter) CashierDataManager.this.mPresenter).getStatusManager().dismissLoading(3);
                CashierDataManager.this.submitPayFailed(mtopResponse.getRetCode(), mtopResponse.getRetMsg(), null);
                CashierDataManager.access$200(CashierDataManager.this);
            }

            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onSuccess(int i, MtopResponse mtopResponse, Object obj, IDMContext iDMContext, Map<String, ? extends Object> map) {
                ((CashierPresenter) CashierDataManager.this.mPresenter).getStatusManager().dismissLoading(3);
                JSONObject jSONObject = JSON.parseObject(new String(mtopResponse.getBytedata())).getJSONObject("data");
                if (jSONObject.containsKey("result")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("result");
                    CashierDataManager.this.payRequest = (PayRequest) JSON.toJavaObject(jSONObject2, PayRequest.class);
                    if (CashierDataManager.this.payRequest.isSucceeded()) {
                        new PayTask().setAlipayExtendParams(CashierDataManager.this.cashierConfig.alipayExtendParams).setWxAppId(CashierDataManager.this.cashierConfig.wxAppId).setMonitor((ICashierAlarmMonitor) MonitorFactory.find("rear_cashier")).setUnionPayMode(CashierDataManager.this.cashierConfig.unionPayMode).setUnionPayMerId(CashierDataManager.this.cashierConfig.unionPayMerId).executePay(CashierDataManager.this.activity, CashierDataManager.this.payRequest, CashierDataManager.this.cashierConfig.payCallback, CashierDataManager.this.cashierConfig.payInterceptor);
                    } else {
                        CashierDataManager cashierDataManager = CashierDataManager.this;
                        cashierDataManager.submitPayFailed(cashierDataManager.payRequest.getErrorCode(), CashierDataManager.this.payRequest.getErrorMessage(), CashierDataManager.this.payRequest);
                    }
                } else {
                    String string = jSONObject.getString("responseCode");
                    String string2 = jSONObject.getString("responseMessage");
                    CashierDataManager cashierDataManager2 = CashierDataManager.this;
                    cashierDataManager2.submitPayFailed(string, string2, cashierDataManager2.payRequest);
                }
                CashierDataManager.access$200(CashierDataManager.this);
            }
        }, this.mDataContext, null);
    }

    public void submitPayFailed(String str, String str2, PayRequest payRequest) {
        this.cashierConfig.payCallback.onPayFailure("", new PayResultInfo(str, str2, payRequest));
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (intent == null || this.cashierConfig.payCallback == null || intent.getExtras() == null) {
            return;
        }
        String string = intent.getExtras().getString("pay_result");
        String string2 = intent.getExtras().getString("result_data");
        if (TextUtils.isEmpty(string) || this.payRequest == null) {
            return;
        }
        if (string.equalsIgnoreCase("success")) {
            this.cashierConfig.payCallback.onPaySuccess(this.payRequest.getSuccessReturnUrl(), new PayResultInfo(string, string2, this.payRequest));
        } else if (string.equalsIgnoreCase("fail")) {
            this.cashierConfig.payCallback.onPayFailure(this.payRequest.getFailReturnUrl(), new PayResultInfo(string, string2, this.payRequest));
        } else if (string.equalsIgnoreCase(EventBusEnum.ResultType.RESULT_CANCEL)) {
            this.cashierConfig.payCallback.onPayAbort(this.payRequest.getUnknownReturnUrl(), new PayResultInfo(string, string2, this.payRequest));
        }
    }
}
