package com.alibaba.dingpaas.aim;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class AIMMsgStructContent implements Serializable {
    private static final long serialVersionUID = -1843939469045446360L;
    public ArrayList<AIMMsgStructElement> elements;

    public AIMMsgStructContent(ArrayList<AIMMsgStructElement> arrayList) {
        this.elements = arrayList;
    }

    public AIMMsgStructContent() {
    }

    public ArrayList<AIMMsgStructElement> getElements() {
        return this.elements;
    }

    public String toString() {
        return "AIMMsgStructContent{elements=" + this.elements + C3781i.f5608d;
    }
}
