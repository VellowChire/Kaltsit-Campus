package com.meishu.sdk.core.loader.strategy;

import com.meishu.sdk.core.loader.loadbean.C15988a;
import java.util.Comparator;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.strategy.d */
/* JADX INFO: compiled from: PriceFirstStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15992d implements Comparator<C15988a> {
    public C15992d(C15993e c15993e) {
    }

    @Override // java.util.Comparator
    public int compare(C15988a c15988a, C15988a c15988a2) {
        return c15988a2.m71730a() - c15988a.m71730a();
    }
}
