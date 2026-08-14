package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgReadStatus implements Serializable {
    private static final long serialVersionUID = 6096691280199839022L;
    public String cid;
    public String mid;
    public ArrayList<DPSUserId> readUids;
    public ArrayList<DPSUserId> unreadUids;

    public AIMMsgReadStatus(String str, String str2, ArrayList<DPSUserId> arrayList, ArrayList<DPSUserId> arrayList2) {
        this.cid = str;
        this.mid = str2;
        this.readUids = arrayList;
        this.unreadUids = arrayList2;
    }

    public AIMMsgReadStatus() {
    }

    public String getCid() {
        return this.cid;
    }

    public String getMid() {
        return this.mid;
    }

    public ArrayList<DPSUserId> getReadUids() {
        return this.readUids;
    }

    public ArrayList<DPSUserId> getUnreadUids() {
        return this.unreadUids;
    }

    public String toString() {
        return "AIMMsgReadStatus{cid=" + this.cid + SymbolExpUtil.SYMBOL_COMMA + "mid=" + this.mid + SymbolExpUtil.SYMBOL_COMMA + "readUids=" + this.readUids + SymbolExpUtil.SYMBOL_COMMA + "unreadUids=" + this.unreadUids + C3781i.f5608d;
    }
}
