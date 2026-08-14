package com.kwad.sdk.utils.p1172c;

import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15554ai;

/* JADX INFO: renamed from: com.kwad.sdk.utils.c.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15602a<T, P> {
    private String bsK;
    private boolean bsL = false;

    /* JADX INFO: renamed from: b */
    public void mo71295b(T t, P p) {
    }

    public abstract String dataToString(T t);

    /* JADX INFO: renamed from: iA */
    public abstract T mo71296iA(String str);

    /* JADX INFO: renamed from: x */
    public abstract T mo71297x(P p);

    public AbstractC15602a(String str) {
        this.bsK = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T m71294a(P p, boolean z) {
        T tM71292v;
        if (z) {
            tM71292v = m71291XG();
            if (tM71292v != null) {
                this.bsL = true;
                mo71295b(tM71292v, p);
            }
            if (tM71292v == null) {
            }
        } else {
            tM71292v = m71292v(p);
        }
        C14994c.m68247d("AbstractFetcher", this.bsK + " fetchData: " + tM71292v + ", isFetchFromCache: " + this.bsL);
        return tM71292v;
    }

    /* JADX INFO: renamed from: v */
    private T m71292v(P p) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        T tMo71297x = mo71297x(p);
        m71293w(tMo71297x);
        C14994c.m68247d("AbstractFetcher", this.bsK + " fetchAndSave cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return tMo71297x;
    }

    /* JADX INFO: renamed from: w */
    private void m71293w(T t) {
        if (t == null) {
            return;
        }
        C15554ai.m70951h("ksadsdk_long_cost_api_cache", this.bsK, dataToString(t));
    }

    /* JADX INFO: renamed from: XG */
    private T m71291XG() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strM70953i = C15554ai.m70953i("ksadsdk_long_cost_api_cache", this.bsK, "");
        if (TextUtils.isEmpty(strM70953i)) {
            return null;
        }
        T tMo71296iA = mo71296iA(strM70953i);
        C14994c.m68247d("AbstractFetcher", this.bsK + " readFromLocal cost: " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return tMo71296iA;
    }
}
