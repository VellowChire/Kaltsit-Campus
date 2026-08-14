package com.anythink.core.common.p121h;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.h.af */
/* JADX INFO: loaded from: classes2.dex */
public final class C4607af {

    /* JADX INFO: renamed from: a */
    HashMap<String, List<C4605ad>> f12478a = new HashMap<>(2);

    /* JADX INFO: renamed from: a */
    public final synchronized void m8897a(String str, C4605ad c4605ad) {
        try {
            List<C4605ad> arrayList = this.f12478a.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f12478a.put(str, arrayList);
            }
            arrayList.add(c4605ad);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C4605ad m8896a(String str) {
        try {
            HashMap<String, List<C4605ad>> map = this.f12478a;
            C4605ad c4605ad = null;
            if (map == null) {
                return null;
            }
            List<C4605ad> list = map.get(str);
            if (list != null && list.size() != 0) {
                for (C4605ad c4605ad2 : list) {
                    if (c4605ad == null || c4605ad2.price > c4605ad.price) {
                        c4605ad = c4605ad2;
                    }
                }
                if (c4605ad != null) {
                    list.remove(c4605ad);
                }
                return c4605ad;
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
