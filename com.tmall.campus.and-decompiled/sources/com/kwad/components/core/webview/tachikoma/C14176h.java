package com.kwad.components.core.webview.tachikoma;

import android.text.TextUtils;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C14176h {
    private final Map<String, HashMap<Integer, String>> ass = new ConcurrentHashMap();
    private Map<String, Integer> ast = new ConcurrentSkipListMap();
    private int asu = 0;

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.h$a */
    public static class a {
        private static final C14176h asv = new C14176h();
    }

    /* JADX INFO: renamed from: yK */
    public static C14176h m65277yK() {
        return a.asv;
    }

    /* JADX INFO: renamed from: b */
    public final void m65278b(String str, int i, String str2) {
        if (TextUtils.isEmpty(str2) || C14969e.m68205a(C14967c.aPX) == 0) {
            return;
        }
        if (this.ass.containsKey(str)) {
            HashMap<Integer, String> map = this.ass.get(str);
            if (map != null && map.containsKey(Integer.valueOf(i))) {
                return;
            } else {
                this.ass.remove(str);
            }
        }
        m65275cg(m65274bJ(str2));
        HashMap<Integer, String> map2 = new HashMap<>();
        map2.put(Integer.valueOf(i), str2);
        this.ass.put(str, map2);
        m65276t(str, str2);
    }

    /* JADX INFO: renamed from: o */
    public final String m65279o(String str, int i) {
        HashMap<Integer, String> map;
        return (C14969e.m68205a(C14967c.aPX) != 0 && this.ass.containsKey(str) && (map = this.ass.get(str)) != null && map.containsKey(Integer.valueOf(i))) ? map.get(Integer.valueOf(i)) : "";
    }

    /* JADX INFO: renamed from: bJ */
    private static int m65274bJ(String str) {
        return ((str.length() * 2) + 44) / 1024;
    }

    /* JADX INFO: renamed from: t */
    private void m65276t(String str, String str2) {
        int iM65274bJ = m65274bJ(str2);
        this.asu += iM65274bJ;
        this.ast.put(str, Integer.valueOf(iM65274bJ));
    }

    /* JADX INFO: renamed from: cg */
    private void m65275cg(int i) {
        try {
            if (this.asu + i > C14969e.m68205a(C14967c.aPX)) {
                ArrayList arrayList = new ArrayList();
                Iterator<Map.Entry<String, Integer>> it = this.ast.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, Integer> next = it.next();
                    arrayList.add(next.getKey());
                    this.asu -= next.getValue().intValue();
                    it.remove();
                    if (this.asu <= C14969e.m68205a(C14967c.aPX) - i) {
                        break;
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    this.ass.remove((String) it2.next());
                }
            }
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
    }
}
