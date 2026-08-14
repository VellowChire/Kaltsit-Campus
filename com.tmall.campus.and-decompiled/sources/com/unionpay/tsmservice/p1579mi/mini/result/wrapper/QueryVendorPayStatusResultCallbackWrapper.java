package com.unionpay.tsmservice.p1579mi.mini.result.wrapper;

import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Base64;
import com.anythink.core.common.inner.p124b.C4691b;
import com.unionpay.tsmservice.p1579mi.mini.ITsmCallback;
import com.unionpay.tsmservice.p1579mi.mini.result.QueryVendorPayStatusResult;

/* JADX INFO: loaded from: classes8.dex */
public class QueryVendorPayStatusResultCallbackWrapper extends BaseResultCallbackWrapper {
    public QueryVendorPayStatusResultCallbackWrapper(int i, ITsmCallback iTsmCallback) {
        super(i, iTsmCallback);
    }

    private void getCallbackResultData(Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        String string = bundle.getString("result");
        if (!TextUtils.isEmpty(string)) {
            byte[] bArrDecode = Base64.decode(string, 0);
            if (bArrDecode != null && bArrDecode.length != 0) {
                parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
                parcelObtain.setDataPosition(0);
            }
            if (parcelObtain.dataSize() == 0) {
                bundle.putString("errorCode", "010001");
            } else {
                QueryVendorPayStatusResult queryVendorPayStatusResult = (QueryVendorPayStatusResult) parcelObtain.readParcelable(QueryVendorPayStatusResult.class.getClassLoader());
                bundle.putString("errorCode", C4691b.f13847b);
                bundle.putParcelable("result", queryVendorPayStatusResult);
            }
        }
        parcelObtain.recycle();
    }

    @Override // com.unionpay.tsmservice.p1579mi.mini.result.wrapper.BaseResultCallbackWrapper
    public Bundle convertResult(Bundle bundle) {
        new QueryVendorPayStatusResult().setQueryVendorPayStatusResult(bundle);
        getCallbackResultData(bundle);
        return bundle;
    }
}
