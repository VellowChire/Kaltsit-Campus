package com.beizi.fusion;

import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.s */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6561s {
    /* JADX INFO: renamed from: a */
    public static boolean m24340a(Map map, String str, boolean z) {
        if (map != null) {
            Object obj = map.get(str);
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public static String m24339a(Map map, String str) {
        if (map != null) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                return (String) obj;
            }
            return "";
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static int m24338a(Map map, String str, int i) {
        Object obj;
        if (map != null && (obj = map.get(str)) != null) {
            try {
                return Integer.parseInt(obj.toString());
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }
}
