package com.octopus.p1218ad.internal;

import android.content.Context;
import android.text.TextUtils;
import com.octopus.p1218ad.internal.p1260c.AbstractC17236d;
import com.octopus.p1218ad.internal.p1260c.C17237e;
import com.octopus.p1218ad.internal.p1260c.C17247o;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.p1232d.p1256b.C17180i;
import com.octopus.p1218ad.p1232d.p1256b.RunnableC17173b;
import com.octopus.p1218ad.utils.ThreadUtils;

/* JADX INFO: renamed from: com.octopus.ad.internal.m */
/* JADX INFO: compiled from: GetPkgList.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17302m extends AbstractC17236d {

    /* JADX INFO: renamed from: a */
    private final String f64183a;

    public C17302m(String str) {
        super(true);
        this.f64183a = str;
    }

    @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d
    /* JADX INFO: renamed from: a */
    public void mo75039a(C17237e c17237e) {
        Context contextM75598l = C17306q.m75560a().m75598l();
        if (c17237e != null && !TextUtils.isEmpty(c17237e.m75088d())) {
            try {
                if (!"{}".equals(c17237e.m75088d())) {
                    C17247o.m75138a(contextM75598l, "responseBody", c17237e.m75088d());
                }
                C17247o.m75138a(contextM75598l, "lastReqTime", Long.valueOf(C17180i.m74476d()));
            } catch (Exception e) {
                C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            }
        }
        ThreadUtils.runOnThreadPool(new RunnableC17173b(contextM75598l));
    }

    @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d
    /* JADX INFO: renamed from: a */
    public String mo75038a() {
        return this.f64183a;
    }
}
