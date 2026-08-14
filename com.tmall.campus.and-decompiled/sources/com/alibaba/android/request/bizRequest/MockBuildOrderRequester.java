package com.alibaba.android.request.bizRequest;

import android.content.Context;
import android.os.Handler;
import com.alibaba.android.core.CashierDataManager;
import com.alibaba.android.halo.monitor.AlarmMonitor;
import com.alibaba.android.halo.monitor.MonitorFactory;
import com.alibaba.android.ultron.trade.data.request.Request;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.datamodel.AbsRequestCallback;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.DMContext;
import com.taobao.android.ultron.datamodel.imp.ParseResponseHelper;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public class MockBuildOrderRequester extends BuildOrderRequester {
    public String mockInfo;

    public MockBuildOrderRequester(CashierDataManager cashierDataManager, Context context, Request request, String str) {
        super(cashierDataManager, context, request);
        this.mockInfo = str;
    }

    @Override // com.alibaba.android.request.bizRequest.BuildOrderRequester, com.alibaba.android.ultron.trade.data.request.AbsRequester
    public void sendRequest(AbsRequestCallback absRequestCallback, IDMContext iDMContext, Object obj) {
        ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitNetworkRequestStart("render", getRequest().getApiName());
        useLocalMockData(absRequestCallback, iDMContext, obj);
    }

    public final void useLocalMockData(final AbsRequestCallback absRequestCallback, final IDMContext iDMContext, Object obj) {
        new Handler().postDelayed(new Runnable() { // from class: com.alibaba.android.request.bizRequest.MockBuildOrderRequester.1
            @Override // java.lang.Runnable
            public void run() {
                IDMContext iDMContext2 = iDMContext;
                DMContext dMContext = iDMContext2 != null ? (DMContext) iDMContext2 : new DMContext(true);
                ParseResponseHelper parseResponseHelper = new ParseResponseHelper(dMContext);
                JSONObject object = JSON.parseObject(MockBuildOrderRequester.this.mockInfo);
                MtopResponse mtopResponse = new MtopResponse();
                mtopResponse.setBytedata(MockBuildOrderRequester.this.mockInfo.getBytes());
                parseResponseHelper.parseResponse(object);
                if (parseResponseHelper.isSuccess()) {
                    try {
                        ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitNetworkRequestFailed("render", MockBuildOrderRequester.this.getRequest().getApiName(), mtopResponse.getHeaderFields().get(HttpHeaderConstant.EAGLE_TRACE_ID).get(0), mtopResponse.getRetCode(), mtopResponse.getRetMsg());
                    } catch (Exception unused) {
                    }
                    MockBuildOrderRequester mockBuildOrderRequester = MockBuildOrderRequester.this;
                    mockBuildOrderRequester.composeComponents(((BuildOrderRequester) mockBuildOrderRequester).mDataManager, dMContext);
                    AbsRequestCallback absRequestCallback2 = absRequestCallback;
                    if (absRequestCallback2 != null) {
                        absRequestCallback2.onSuccess(0, mtopResponse, null, dMContext, null);
                        return;
                    }
                    return;
                }
                try {
                    ((AlarmMonitor) MonitorFactory.find("rear_cashier")).commitNetworkRequestFailed("render", MockBuildOrderRequester.this.getRequest().getApiName(), mtopResponse.getHeaderFields().get(HttpHeaderConstant.EAGLE_TRACE_ID).get(0), mtopResponse.getRetCode(), mtopResponse.getRetMsg());
                } catch (Exception unused2) {
                }
                AbsRequestCallback absRequestCallback3 = absRequestCallback;
                if (absRequestCallback3 != null) {
                    absRequestCallback3.onError(0, new MtopResponse("parse error", "parse error"), null, true, null);
                }
            }
        }, 100L);
    }
}
