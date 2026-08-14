package com.unionpay.tsmservice.p1579mi.mini.request.wrapper;

import com.unionpay.tsmservice.p1579mi.mini.request.QueryVendorPayStatusRequestParams;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class QueryVendorPayStatusRequestParamsWrapper extends BaseRequestParamsWrapper {
    public QueryVendorPayStatusRequestParamsWrapper(QueryVendorPayStatusRequestParams queryVendorPayStatusRequestParams) {
        super(queryVendorPayStatusRequestParams);
    }

    @Override // com.unionpay.tsmservice.p1579mi.mini.request.wrapper.BaseRequestParamsWrapper
    public JSONObject getRequestJSONObject() {
        return new JSONObject();
    }

    @Override // com.unionpay.tsmservice.p1579mi.mini.request.wrapper.BaseRequestParamsWrapper
    public boolean isParamsValid() {
        return this.target != null;
    }
}
