package com.alibaba.idst.nui;

import com.alibaba.idst.nui.Constants;

/* JADX INFO: loaded from: classes2.dex */
public final class KwsResult {
    public String kws;
    public Constants.WuwType type;

    public KwsResult(int type, String kws) {
        this.type = Constants.WuwType.TYPE_UNKNOWN;
        this.type = Constants.WuwType.fromInt(type);
        this.kws = kws;
    }
}
