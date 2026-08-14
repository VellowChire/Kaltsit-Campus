package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMGroupSilencedInfo implements Serializable {
    private static final long serialVersionUID = -3506472172727837191L;
    public ArrayList<AIMGroupSilencedBlackListMemberInfo> blacklistInfo;
    public String cid;
    public ArrayList<AIMGroupSilencedWhiteListMemberInfo> whitelist;

    public AIMGroupSilencedInfo(String str, ArrayList<AIMGroupSilencedBlackListMemberInfo> arrayList, ArrayList<AIMGroupSilencedWhiteListMemberInfo> arrayList2) {
        this.cid = str;
        this.blacklistInfo = arrayList;
        this.whitelist = arrayList2;
    }

    public AIMGroupSilencedInfo() {
    }

    public String getCid() {
        return this.cid;
    }

    public ArrayList<AIMGroupSilencedBlackListMemberInfo> getBlacklistInfo() {
        return this.blacklistInfo;
    }

    public ArrayList<AIMGroupSilencedWhiteListMemberInfo> getWhitelist() {
        return this.whitelist;
    }

    public String toString() {
        return "AIMGroupSilencedInfo{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "blacklistInfo=" + this.blacklistInfo + SymbolExpUtil.SYMBOL_COMMA + "whitelist=" + this.whitelist + C3781i.f5608d;
    }
}
