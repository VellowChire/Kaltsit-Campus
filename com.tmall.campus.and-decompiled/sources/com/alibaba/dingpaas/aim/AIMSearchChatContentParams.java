package com.alibaba.dingpaas.aim;

import com.alibaba.dingpaas.base.DPSUserId;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.LongCompanionObject;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMSearchChatContentParams implements Serializable {
    private static final long serialVersionUID = -5209136422969300815L;
    public ArrayList<String> bizTags;
    public ArrayList<String> cids;
    public long endTime;
    public boolean isAsc;
    public boolean isAutoHighlight;
    public String keyword;
    public int maxNum;
    public int offset;
    public ArrayList<DPSUserId> senderIds;
    public long startTime;
    public ArrayList<AIMMsgContentType> supportMsgTypes;
    public ArrayList<Integer> supportSubTypes;

    public AIMSearchChatContentParams(String str, int i, int i2, long j, long j2, boolean z, boolean z2, ArrayList<AIMMsgContentType> arrayList, ArrayList<Integer> arrayList2, ArrayList<String> arrayList3, ArrayList<String> arrayList4, ArrayList<DPSUserId> arrayList5) {
        this.keyword = str;
        this.offset = i;
        this.maxNum = i2;
        this.startTime = j;
        this.endTime = j2;
        this.isAutoHighlight = z;
        this.isAsc = z2;
        this.supportMsgTypes = arrayList;
        this.supportSubTypes = arrayList2;
        this.bizTags = arrayList3;
        this.cids = arrayList4;
        this.senderIds = arrayList5;
    }

    public AIMSearchChatContentParams() {
        this.offset = 0;
        this.maxNum = 20;
        this.startTime = 0L;
        this.endTime = LongCompanionObject.MAX_VALUE;
        this.isAutoHighlight = true;
        this.isAsc = true;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public int getOffset() {
        return this.offset;
    }

    public int getMaxNum() {
        return this.maxNum;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public boolean getIsAutoHighlight() {
        return this.isAutoHighlight;
    }

    public boolean getIsAsc() {
        return this.isAsc;
    }

    public ArrayList<AIMMsgContentType> getSupportMsgTypes() {
        return this.supportMsgTypes;
    }

    public ArrayList<Integer> getSupportSubTypes() {
        return this.supportSubTypes;
    }

    public ArrayList<String> getBizTags() {
        return this.bizTags;
    }

    public ArrayList<String> getCids() {
        return this.cids;
    }

    public ArrayList<DPSUserId> getSenderIds() {
        return this.senderIds;
    }

    public String toString() {
        return "AIMSearchChatContentParams{keyword=" + this.keyword + SymbolExpUtil.SYMBOL_COMMA + "offset=" + this.offset + SymbolExpUtil.SYMBOL_COMMA + "maxNum=" + this.maxNum + SymbolExpUtil.SYMBOL_COMMA + "startTime=" + this.startTime + SymbolExpUtil.SYMBOL_COMMA + "endTime=" + this.endTime + SymbolExpUtil.SYMBOL_COMMA + "isAutoHighlight=" + this.isAutoHighlight + SymbolExpUtil.SYMBOL_COMMA + "isAsc=" + this.isAsc + SymbolExpUtil.SYMBOL_COMMA + "supportMsgTypes=" + this.supportMsgTypes + SymbolExpUtil.SYMBOL_COMMA + "supportSubTypes=" + this.supportSubTypes + SymbolExpUtil.SYMBOL_COMMA + "bizTags=" + this.bizTags + SymbolExpUtil.SYMBOL_COMMA + "cids=" + this.cids + SymbolExpUtil.SYMBOL_COMMA + "senderIds=" + this.senderIds + C3781i.f5608d;
    }
}
