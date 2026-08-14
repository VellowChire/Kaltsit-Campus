package com.alibaba.android.request.bizRequest;

import android.content.Context;
import com.alibaba.android.core.CashierDataManager;
import com.alibaba.android.halo.monitor.AlarmMonitor;
import com.alibaba.android.halo.monitor.MonitorFactory;
import com.alibaba.android.ultron.trade.data.request.Request;
import com.taobao.android.ultron.datamodel.AbsRequestCallback;
import com.taobao.android.ultron.datamodel.DMRequestBuilder;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.IDMRequester;
import com.taobao.android.ultron.datamodel.IRequestCallback;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public class BuildOrderRequester extends PurchaseBaseRequester {
    public CashierDataManager mDataManager;

    public BuildOrderRequester(CashierDataManager cashierDataManager, Context context, Request request) {
        super(cashierDataManager, context, request);
        this.mDataManager = cashierDataManager;
    }

    @Override // com.alibaba.android.ultron.trade.data.request.AbsRequester
    public void sendRequest(final AbsRequestCallback absRequestCallback, IDMContext iDMContext, Object obj) {
        IDMRequester iDMRequesterBuildPage = new DMRequestBuilder(this.mContext).domain(this.mRequest.getDomain()).api(this.mRequest.getApiName()).version(this.mRequest.getApiVersion()).params(this.mRequest.getParams()).needEcode(this.mRequest.isNeedEcode()).needSession(this.mRequest.isNeedSession()).unitStrategy(this.mRequest.getUnitStrategy()).postMethod(this.mRequest.isPostMethod()).useWua(this.mRequest.isUseWua()).bizId(this.mRequest.getBizId()).requestHeaders(this.mRequest.getHeaders()).fromPurchase(true).buildPage(iDMContext);
        ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitNetworkRequestStart("render", getRequest().getApiName());
        iDMRequesterBuildPage.execute(new IRequestCallback() { // from class: com.alibaba.android.request.bizRequest.BuildOrderRequester.1
            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onError(int i, MtopResponse mtopResponse, Object obj2, boolean z, Map<String, ? extends Object> map) {
                try {
                    ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitNetworkRequestFailed(ProtocolConst.KEY_SUBMIT, BuildOrderRequester.this.getRequest().getApiName(), mtopResponse.getHeaderFields().get(HttpHeaderConstant.EAGLE_TRACE_ID).get(0), mtopResponse.getRetCode(), mtopResponse.getRetMsg());
                } catch (Exception unused) {
                }
                AbsRequestCallback absRequestCallback2 = absRequestCallback;
                if (absRequestCallback2 != null) {
                    absRequestCallback2.onError(0, mtopResponse, obj2, z, map);
                }
            }

            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onSuccess(int i, MtopResponse mtopResponse, Object obj2, IDMContext iDMContext2, Map<String, ? extends Object> map) {
                try {
                    ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitNetworkRequestSuccess(ProtocolConst.KEY_SUBMIT, BuildOrderRequester.this.getRequest().getApiName(), mtopResponse.getHeaderFields().get(HttpHeaderConstant.EAGLE_TRACE_ID).get(0));
                } catch (Exception unused) {
                }
                BuildOrderRequester buildOrderRequester = BuildOrderRequester.this;
                buildOrderRequester.composeComponents(buildOrderRequester.mDataManager, iDMContext2);
                AbsRequestCallback absRequestCallback2 = absRequestCallback;
                if (absRequestCallback2 != null) {
                    absRequestCallback2.onSuccess(0, mtopResponse, obj2, BuildOrderRequester.this.mDataManager.getDataContext(), map);
                }
            }
        });
    }
}
