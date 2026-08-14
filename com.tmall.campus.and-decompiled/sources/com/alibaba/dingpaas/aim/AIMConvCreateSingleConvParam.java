package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMConvCreateSingleConvParam implements Serializable {
    private static final long serialVersionUID = 4976323072992755946L;
    public String bizType;
    public String cid;
    public HashMap<String, String> ctx;
    public HashMap<String, String> ext;
    public boolean isLocal;
    public String pairFirstParentId;
    public String pairSecondParentId;
    public ArrayList<DPSUserId> uids;

    public AIMConvCreateSingleConvParam(String str, String str2, HashMap<String, String> map, ArrayList<DPSUserId> arrayList, HashMap<String, String> map2, boolean z, String str3, String str4) {
        this.cid = str;
        this.bizType = str2;
        this.ext = map;
        this.uids = arrayList;
        this.ctx = map2;
        this.isLocal = z;
        this.pairFirstParentId = str3;
        this.pairSecondParentId = str4;
    }

    public AIMConvCreateSingleConvParam() {
        this.isLocal = false;
    }

    public String getCid() {
        return this.cid;
    }

    public String getBizType() {
        return this.bizType;
    }

    public HashMap<String, String> getExt() {
        return this.ext;
    }

    public ArrayList<DPSUserId> getUids() {
        return this.uids;
    }

    public HashMap<String, String> getCtx() {
        return this.ctx;
    }

    public boolean getIsLocal() {
        return this.isLocal;
    }

    public String getPairFirstParentId() {
        return this.pairFirstParentId;
    }

    public String getPairSecondParentId() {
        return this.pairSecondParentId;
    }

    public String toString() {
        return "AIMConvCreateSingleConvParam{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "bizType=" + this.bizType + SymbolExpUtil.SYMBOL_COMMA + "ext=" + this.ext + SymbolExpUtil.SYMBOL_COMMA + "uids=" + this.uids + SymbolExpUtil.SYMBOL_COMMA + "ctx=" + this.ctx + SymbolExpUtil.SYMBOL_COMMA + "isLocal=" + this.isLocal + SymbolExpUtil.SYMBOL_COMMA + "pairFirstParentId=" + this.pairFirstParentId + SymbolExpUtil.SYMBOL_COMMA + "pairSecondParentId=" + this.pairSecondParentId + C3781i.f5608d;
    }
}
