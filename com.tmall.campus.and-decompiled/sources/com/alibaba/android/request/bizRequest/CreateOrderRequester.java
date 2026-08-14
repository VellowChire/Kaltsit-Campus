package com.alibaba.android.request.bizRequest;

import android.content.Context;
import android.util.Log;
import com.alibaba.android.core.CashierDataManager;
import com.alibaba.android.halo.monitor.AlarmMonitor;
import com.alibaba.android.halo.monitor.MonitorFactory;
import com.alibaba.android.ultron.trade.data.request.Request;
import com.taobao.android.ultron.datamodel.AbsRequestCallback;
import com.taobao.android.ultron.datamodel.DMRequestBuilder;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.IRequestCallback;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public class CreateOrderRequester extends PurchaseBaseRequester {
    public Class mClazz;

    public CreateOrderRequester(CashierDataManager cashierDataManager, Context context, Request request) {
        super(cashierDataManager, context, request);
    }

    @Override // com.alibaba.android.ultron.trade.data.request.AbsRequester
    public void sendRequest(final AbsRequestCallback absRequestCallback, IDMContext iDMContext, Object obj) {
        if (this.mClazz == null) {
            Log.w(getClass().getName(), "we recommend you to call setResponseReflectedClass() method to reflect the network data into a high data structure");
        }
        DMContext dMContext = (DMContext) iDMContext;
        this.mRequest.getParams().put(ProtocolConst.KEY_SUBMIT, dMContext.getEngine().submitRequestData(dMContext));
        DMRequestBuilder dMRequestBuilderRequestHeaders = new DMRequestBuilder(this.mContext).domain(this.mRequest.getDomain()).api(this.mRequest.getApiName()).version(this.mRequest.getApiVersion()).params(this.mRequest.getParams()).needEcode(this.mRequest.isNeedEcode()).needSession(this.mRequest.isNeedSession()).unitStrategy(this.mRequest.getUnitStrategy()).postMethod(this.mRequest.isPostMethod()).useWua(this.mRequest.isUseWua()).bizId(this.mRequest.getBizId()).requestHeaders(this.mRequest.getHeaders());
        dMRequestBuilderRequestHeaders.setGzip(false);
        ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitNetworkRequestStart(ProtocolConst.KEY_SUBMIT, getRequest().getApiName());
        dMRequestBuilderRequestHeaders.buildSubmit(this.mClazz, iDMContext).execute(new IRequestCallback() { // from class: com.alibaba.android.request.bizRequest.CreateOrderRequester.1
            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onError(int i, MtopResponse mtopResponse, Object obj2, boolean z, Map<String, ? extends Object> map) {
                try {
                    ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitNetworkRequestFailed(ProtocolConst.KEY_SUBMIT, CreateOrderRequester.this.getRequest().getApiName(), mtopResponse.getHeaderFields().get(HttpHeaderConstant.EAGLE_TRACE_ID).get(0), mtopResponse.getRetCode(), mtopResponse.getRetMsg());
                } catch (Exception unused) {
                }
                AbsRequestCallback absRequestCallback2 = absRequestCallback;
                if (absRequestCallback2 != null) {
                    absRequestCallback2.onError(2, mtopResponse, obj2, z, map);
                }
            }

            @Override // com.taobao.android.ultron.datamodel.IRequestCallback
            public void onSuccess(int i, MtopResponse mtopResponse, Object obj2, IDMContext iDMContext2, Map<String, ? extends Object> map) {
                try {
                    ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitNetworkRequestSuccess(ProtocolConst.KEY_SUBMIT, CreateOrderRequester.this.getRequest().getApiName(), mtopResponse.getHeaderFields().get(HttpHeaderConstant.EAGLE_TRACE_ID).get(0));
                } catch (Exception unused) {
                }
                AbsRequestCallback absRequestCallback2 = absRequestCallback;
                if (absRequestCallback2 != null) {
                    absRequestCallback2.onSuccess(2, mtopResponse, obj2, CreateOrderRequester.this.mDataManager.getDataContext(), map);
                }
            }
        });
    }
}
