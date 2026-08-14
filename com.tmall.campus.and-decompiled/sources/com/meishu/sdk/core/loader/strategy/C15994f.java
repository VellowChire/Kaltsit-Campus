package com.meishu.sdk.core.loader.strategy;

import com.meishu.sdk.core.loader.cache.CacheManager;
import com.meishu.sdk.core.loader.concurrent.C15981c;
import com.meishu.sdk.core.loader.concurrent.C15983e;
import com.meishu.sdk.core.loader.loadbean.C15988a;
import com.meishu.sdk.core.safe.RunnableC16036l;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.strategy.f */
/* JADX INFO: compiled from: PriceFirstStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15994f extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15993e f59979a;

    public C15994f(C15993e c15993e) {
        this.f59979a = c15993e;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            if (this.f59979a.f59949b.getCache() > 0) {
                String cacheKey = this.f59979a.f59949b.getCacheKey();
                if (this.f59979a.f59964q.size() > 0) {
                    HashSet hashSet = new HashSet(this.f59979a.f59964q);
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    this.f59979a.m71743a(arrayList);
                    for (int i = 0; i < this.f59979a.f59964q.size(); i++) {
                        if (i != 0 || this.f59979a.f59965r) {
                            C15988a c15988a = this.f59979a.f59964q.get(i);
                            if (c15988a.f59942g) {
                                C15983e c15983e = (C15983e) this.f59979a.f59958k;
                                c15983e.f59927i.post(new C15981c(c15983e));
                            } else {
                                C15993e.m71736b(this.f59979a, c15988a);
                            }
                        }
                    }
                }
                CacheManager cacheManager = CacheManager.INSTANCE;
                C15993e c15993e = this.f59979a;
                cacheManager.handleCurrentList(cacheKey, c15993e.f59950c, c15993e.f59949b.getCache());
                C15993e.m71731a(this.f59979a);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
