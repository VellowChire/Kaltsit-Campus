package com.beizi.fusion;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.ob */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC6462ob {
    /* JADX INFO: renamed from: a */
    void mo23497a(Map map);

    /* JADX INFO: renamed from: b */
    void mo23498b(Map map);

    int getECPM();

    /* JADX INFO: renamed from: com.beizi.fusion.ob$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Map m23499a(int i, int i2, String str, int i3) {
            HashMap map = new HashMap();
            map.put("winPrice", String.valueOf(i));
            map.put("secHighPrice", String.valueOf(i2));
            map.put("adnId", str);
            map.put("expectPrice", String.valueOf(i3));
            return map;
        }

        /* JADX INFO: renamed from: a */
        public static Map m23500a(int i, int i2, String str, String str2, int i3) {
            HashMap map = new HashMap();
            map.put("winPrice", String.valueOf(i));
            map.put("secHighPrice", String.valueOf(i2));
            map.put("lossReason", str2);
            map.put("adnId", str);
            map.put("expectPrice", String.valueOf(i3));
            return map;
        }
    }
}
