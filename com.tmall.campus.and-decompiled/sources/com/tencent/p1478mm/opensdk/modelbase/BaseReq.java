package com.tencent.p1478mm.opensdk.modelbase;

import android.os.Bundle;
import com.tencent.p1478mm.opensdk.channel.p1479a.C21072a;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseReq {
    public String openId;
    public String transaction;

    public abstract boolean checkArgs();

    public void fromBundle(Bundle bundle) {
        this.transaction = C21072a.m78628a(bundle, "_wxapi_basereq_transaction");
        this.openId = C21072a.m78628a(bundle, "_wxapi_basereq_openid");
    }

    public abstract int getType();

    public void toBundle(Bundle bundle) {
        bundle.putInt("_wxapi_command_type", getType());
        bundle.putString("_wxapi_basereq_transaction", this.transaction);
        bundle.putString("_wxapi_basereq_openid", this.openId);
    }
}
