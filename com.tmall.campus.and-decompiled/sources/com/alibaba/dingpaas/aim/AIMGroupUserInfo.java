package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupUserInfo implements Serializable {
    private static final long serialVersionUID = -5704363618879953386L;
    public HashMap<String, String> extension;
    public String nickName;
    public DPSUserId uid;

    public AIMGroupUserInfo(DPSUserId dPSUserId, String str, HashMap<String, String> map) {
        this.uid = dPSUserId;
        this.nickName = str;
        this.extension = map;
    }

    public AIMGroupUserInfo() {
    }

    public DPSUserId getUid() {
        return this.uid;
    }

    public String getNickName() {
        return this.nickName;
    }

    public HashMap<String, String> getExtension() {
        return this.extension;
    }

    public String toString() {
        return "AIMGroupUserInfo{uid=" + this.uid + SymbolExpUtil.SYMBOL_COMMA + "nickName=" + this.nickName + SymbolExpUtil.SYMBOL_COMMA + "extension=" + this.extension + C3781i.f5608d;
    }
}
