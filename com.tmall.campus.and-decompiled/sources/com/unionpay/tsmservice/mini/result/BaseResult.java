package com.unionpay.tsmservice.mini.result;

import android.os.Parcelable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
abstract class BaseResult implements Parcelable {
    public abstract void initWithJSONObject(JSONObject jSONObject);

    public abstract JSONObject toJSONObject();
}
