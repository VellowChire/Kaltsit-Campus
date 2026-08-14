package com.alibaba.android.request.bizRequest;

import android.content.Context;
import com.alibaba.android.core.CashierDataManager;
import com.alibaba.android.halo.monitor.AlarmMonitor;
import com.alibaba.android.halo.monitor.MonitorFactory;
import com.alibaba.android.ultron.trade.data.request.Request;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.AbsRequestCallback;
import com.taobao.android.ultron.datamodel.DMRequestBuilder;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.IDMRequester;
import com.taobao.android.ultron.datamodel.IRequestCallback;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public class AdjustOrderRequester extends PurchaseBaseRequester {
    public CashierDataManager mDataManager;
    public IDMComponent mTrigger;

    public AdjustOrderRequester(CashierDataManager cashierDataManager, Context context, Request request) {
        super(cashierDataManager, context, request);
        this.mDataManager = cashierDataManager;
    }

    public void setTrigger(IDMComponent iDMComponent) {
        this.mTrigger = iDMComponent;
    }

    @Override // com.alibaba.android.ultron.trade.data.request.AbsRequester
    public void sendRequest(final AbsRequestCallback absRequestCallback, IDMContext iDMContext, Object obj) {
        if (this.mTrigger == null) {
            throw new IllegalStateException("we find you not call setTrigger() method first before you call AdjustOrderRequester's sendRequest() method");
        }
        IDMRequester iDMRequesterBuildAdjust = new DMRequestBuilder(this.mContext).domain(this.mRequest.getDomain()).api(this.mRequest.getApiName()).version(this.mRequest.getApiVersion()).params(this.mRequest.getParams()).needEcode(this.mRequest.isNeedEcode()).needSession(this.mRequest.isNeedSession()).unitStrategy(this.mRequest.getUnitStrategy()).postMethod(this.mRequest.isPostMethod()).useWua(this.mRequest.isUseWua()).bizId(this.mRequest.getBizId()).requestHeaders(this.mRequest.getHeaders()).buildAdjust(this.mTrigger, iDMContext);
        ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitNetworkRequestStart(AtomString.ATOM_async, getRequest().getApiName());
        iDMRequesterBuildAdjust.execute(new IRequestCallback() { // from class: com.alibaba.android.request.bizRequest.AdjustOrderRequester.1
            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onError(int i, MtopResponse mtopResponse, Object obj2, boolean z, Map<String, ? extends Object> map) {
                try {
                    ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitNetworkRequestFailed(AtomString.ATOM_async, AdjustOrderRequester.this.getRequest().getApiName(), mtopResponse.getHeaderFields().get(HttpHeaderConstant.EAGLE_TRACE_ID).get(0), mtopResponse.getRetCode(), mtopResponse.getRetMsg());
                } catch (Exception unused) {
                }
                AbsRequestCallback absRequestCallback2 = absRequestCallback;
                if (absRequestCallback2 != null) {
                    absRequestCallback2.onError(1, mtopResponse, obj2, z, map);
                }
            }

            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onSuccess(int i, MtopResponse mtopResponse, Object obj2, IDMContext iDMContext2, Map<String, ? extends Object> map) {
                try {
                    ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitNetworkRequestSuccess(AtomString.ATOM_async, AdjustOrderRequester.this.getRequest().getApiName(), mtopResponse.getHeaderFields().get(HttpHeaderConstant.EAGLE_TRACE_ID).get(0));
                } catch (Exception unused) {
                }
                AdjustOrderRequester adjustOrderRequester = AdjustOrderRequester.this;
                adjustOrderRequester.composeComponents(adjustOrderRequester.mDataManager, iDMContext2);
                AbsRequestCallback absRequestCallback2 = absRequestCallback;
                if (absRequestCallback2 != null) {
                    absRequestCallback2.onSuccess(1, mtopResponse, obj2, AdjustOrderRequester.this.mDataManager.getDataContext(), map);
                }
            }
        });
    }
}
