package com.unionpay.tsmservice.p1579mi.mini.result.wrapper;

import android.os.Bundle;
import com.anythink.core.common.inner.p124b.C4691b;
import com.unionpay.tsmservice.p1579mi.mini.ITsmCallback;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseResultCallbackWrapper extends ITsmCallback.Stub {
    protected int interfaceId;
    protected ITsmCallback target;

    public BaseResultCallbackWrapper(int i, ITsmCallback iTsmCallback) {
        this.target = iTsmCallback;
        this.interfaceId = i;
    }

    public abstract Bundle convertResult(Bundle bundle);

    @Override // com.unionpay.tsmservice.p1579mi.mini.ITsmCallback
    public void onError(String str, String str2) {
        ITsmCallback iTsmCallback = this.target;
        if (iTsmCallback != null) {
            iTsmCallback.onError(str, str2);
        }
    }

    @Override // com.unionpay.tsmservice.p1579mi.mini.ITsmCallback
    public void onResult(Bundle bundle) {
        try {
            convertResult(bundle);
            bundle.remove("interfaceId");
        } catch (JSONException e) {
            e.printStackTrace();
            bundle.putString("errorCode", this.interfaceId + "00001");
        }
        if (C4691b.f13847b.equalsIgnoreCase(bundle.getString("errorCode"))) {
            ITsmCallback iTsmCallback = this.target;
            if (iTsmCallback != null) {
                iTsmCallback.onResult(bundle);
                return;
            }
            return;
        }
        ITsmCallback iTsmCallback2 = this.target;
        if (iTsmCallback2 != null) {
            iTsmCallback2.onError(bundle.getString("errorCode"), bundle.getString("errorDesc"));
        }
    }
}
