package com.amap.api.col.p0933l;

import com.autonavi.base.p230ae.gmap.style.StyleItem;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.amap.api.col.3l.da */
/* JADX INFO: compiled from: StyleParserResult.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3886da {

    /* JADX INFO: renamed from: a */
    public Map<Integer, StyleItem> f6254a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public Object f6255b = null;

    /* JADX INFO: renamed from: c */
    public StyleItem[] f6256c;

    /* JADX INFO: renamed from: a */
    public final Map<Integer, StyleItem> m3821a() {
        return this.f6254a;
    }

    /* JADX INFO: renamed from: b */
    public final StyleItem[] m3822b() {
        Map<Integer, StyleItem> map = this.f6254a;
        if (map != null && map.size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (StyleItem styleItem : this.f6254a.values()) {
                if (styleItem.isValid()) {
                    arrayList.add(styleItem);
                }
            }
            int size = arrayList.size();
            if (size > 0) {
                StyleItem[] styleItemArr = (StyleItem[]) arrayList.toArray(new StyleItem[size]);
                this.f6256c = styleItemArr;
                return styleItemArr;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final StyleItem[] m3823c() {
        return this.f6256c;
    }

    /* JADX INFO: renamed from: d */
    public final Object m3824d() {
        return this.f6255b;
    }
}
