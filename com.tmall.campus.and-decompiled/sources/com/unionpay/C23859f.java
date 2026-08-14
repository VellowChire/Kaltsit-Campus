package com.unionpay;

import java.util.Comparator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.unionpay.f */
/* JADX INFO: loaded from: classes8.dex */
final class C23859f implements Comparator {

    /* JADX INFO: renamed from: a */
    String f75411a;

    public C23859f(String str) {
        this.f75411a = str;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        long jOptLong = ((JSONObject) obj).optLong(this.f75411a);
        long jOptLong2 = ((JSONObject) obj2).optLong(this.f75411a);
        if (jOptLong < jOptLong2) {
            return -1;
        }
        return jOptLong > jOptLong2 ? 1 : 0;
    }
}
