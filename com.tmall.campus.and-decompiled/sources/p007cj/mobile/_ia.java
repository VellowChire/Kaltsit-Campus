package p007cj.mobile;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: loaded from: classes.dex */
public final class _ia {

    /* JADX INFO: renamed from: _c */
    public static final _ia f1381_c = new _ia();

    /* JADX INFO: renamed from: _a */
    public final WeakHashMap f1382_a = new WeakHashMap();

    /* JADX INFO: renamed from: _b */
    public final Object f1383_b = new Object();

    /* JADX INFO: renamed from: _a */
    public final List<_i4> m778_a(Context context, String str, AdSlot adSlot) {
        List<_i4> listEmptyList;
        synchronized (this.f1383_b) {
            try {
                Map map = (Map) this.f1382_a.get(context);
                if (map == null) {
                    map = new HashMap();
                    this.f1382_a.put(context, map);
                }
                String str2 = str + "_" + adSlot.mo1140_w() + "_" + adSlot.getCodeId();
                if (str2 != null) {
                    listEmptyList = (List) map.get(str2);
                    if (listEmptyList == null) {
                        listEmptyList = new ArrayList<>();
                        map.put(str2, listEmptyList);
                    }
                } else {
                    listEmptyList = null;
                }
                synchronized (this.f1383_b) {
                    if (listEmptyList != null) {
                        try {
                            Iterator<_i4> it = listEmptyList.iterator();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            while (it.hasNext()) {
                                _i4 next = it.next();
                                if (next == null || next.f1375_c <= jCurrentTimeMillis) {
                                    it.remove();
                                }
                            }
                        } finally {
                        }
                    }
                }
                if (listEmptyList == null) {
                    listEmptyList = Collections.emptyList();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return listEmptyList;
    }
}
