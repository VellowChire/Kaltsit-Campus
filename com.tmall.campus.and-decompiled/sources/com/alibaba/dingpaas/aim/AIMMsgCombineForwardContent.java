package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgCombineForwardContent implements Serializable {
    private static final long serialVersionUID = 3276482746329155296L;
    public ArrayList<AIMMsgCombineForward> combineForward;

    public AIMMsgCombineForwardContent(ArrayList<AIMMsgCombineForward> arrayList) {
        this.combineForward = arrayList;
    }

    public AIMMsgCombineForwardContent() {
    }

    public ArrayList<AIMMsgCombineForward> getCombineForward() {
        return this.combineForward;
    }

    public String toString() {
        return "AIMMsgCombineForwardContent{combineForward=" + this.combineForward + C3781i.f5608d;
    }
}
