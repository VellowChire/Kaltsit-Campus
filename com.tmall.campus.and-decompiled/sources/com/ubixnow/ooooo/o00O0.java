package com.ubixnow.ooooo;

import android.text.TextUtils;
import com.ubixnow.core.api.UbixDefaultConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: CacheManager.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o00O0 {
    private static final String OooO00o = "-------广告_Cache：";
    public static CopyOnWriteArrayList<oo00o> OooO0O0 = new CopyOnWriteArrayList<>();

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0025 A[Catch: all -> 0x000b, Exception -> 0x0022, TRY_ENTER, TryCatch #2 {Exception -> 0x0022, blocks: (B:9:0x000e, B:13:0x0017, B:18:0x0025, B:21:0x002b, B:23:0x0033, B:25:0x003d, B:26:0x00ad, B:29:0x00b7, B:30:0x00c5, B:32:0x00cd, B:34:0x00e7, B:37:0x00f1, B:41:0x011e, B:42:0x013d, B:52:0x015f), top: B:63:0x000e, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized ConcurrentHashMap<String, oo00o> OooO00o(o000O0 o000o0, ConcurrentHashMap<String, oo00o> concurrentHashMap) {
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            try {
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
            }
            if (o000o0.OooO0OO.OooOOO != 2) {
                oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("c6"));
                return concurrentHashMap;
            }
            if (oO00o00O.OooO00o) {
                for (int i = 0; i < OooO0O0.size(); i++) {
                    oo00o oo00oVar = OooO0O0.get(i);
                    oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("c7") + oo00oVar.OooO0OO + oO00o00O.OooO0OO("b4") + oo0o0O0.OooO00o(oo00oVar.OooO0OO) + oO00o00O.OooO0OO("b5") + oo00oVar.OooO00o + oO00o00O.OooO0OO("b6") + oo00oVar.OooO0O0.mBaseAdConfig.OooO00o.OooO0OO + "   cacheKey:" + oo00oVar.OooO0oo + "   uid:" + oo00oVar.OooO0oO + "   requestId:" + oo00oVar.OooO);
                }
            }
            if (OooO0O0.size() > 0) {
                oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("c8"));
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < OooO0O0.size(); i2++) {
                    oo00o oo00oVar2 = OooO0O0.get(i2);
                    o0OOOO00 o0oooo00 = oo00oVar2.OooO0O0.mBaseAdConfig.OooO00o;
                    if (oo00oVar2.OooO0oO.equals(o000o0.OooO0OO.OooOO0O) && !concurrentHashMap.containsKey(oo00oVar2.OooO0oo)) {
                        oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("c9") + oo00oVar2.OooO0oo);
                        if (System.currentTimeMillis() - oo00oVar2.OooO0OO < oo00oVar2.OooO0Oo * 60000) {
                            oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("c10") + oo00oVar2.OooO0oo);
                            concurrentHashMap.put(oo00oVar2.OooO0oo, oo00oVar2);
                        }
                        arrayList.add(oo00oVar2);
                    }
                }
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        OooO0O0.remove((oo00o) it.next());
                    }
                    arrayList.clear();
                } catch (Exception e2) {
                    oO00o00O.OooO00o(e2);
                }
                return concurrentHashMap;
            }
            return concurrentHashMap;
        }
        if (o000o0.OooO0OO.OooOOO != 2) {
        }
    }

    public static synchronized void OooO00o(o000O0 o000o0, Map<String, oo00o> map) {
        try {
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        if (o000o0.OooO0OO.OooOOO == 2) {
            oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("c11"));
            Iterator<Map.Entry<String, oo00o>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().OooO0O0.destory();
            }
            return;
        }
        if (UbixDefaultConstants.cacheLimitCount <= 0) {
            return;
        }
        if (map != null) {
            for (Map.Entry<String, oo00o> entry : map.entrySet()) {
                Set<Integer> set = o000o0.OooO0OO.OooOOOO;
                if (set != null && set.size() > 0 && o000o0.OooO0OO.OooOOOO.contains(Integer.valueOf(entry.getValue().OooO0O0.mBaseAdConfig.OooO00o.OooO0OO))) {
                    oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("b1") + entry.getValue().OooO0O0.mBaseAdConfig.OooO00o.OooO0OO + oO00o00O.OooO0OO("b2") + entry.getValue().OooO0O0.mBaseAdConfig.OooO00o.OooO0o0);
                } else {
                    oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("b3") + entry.getValue().OooO0OO + oO00o00O.OooO0OO("b4") + oo0o0O0.OooO00o(entry.getValue().OooO0OO) + oO00o00O.OooO0OO("b5") + entry.getValue().OooO00o + oO00o00O.OooO0OO("b6") + entry.getValue().OooO0O0.mBaseAdConfig.OooO00o.OooO0OO + "   cacheKey:" + entry.getValue().OooO0oo + "   uid:" + entry.getValue().OooO0oO + "   requestId:" + entry.getValue().OooO);
                    OooO0O0.add(entry.getValue());
                }
            }
            List listAsList = Arrays.asList(OooO0O0.toArray());
            Collections.sort(listAsList);
            OooO0O0.clear();
            OooO0O0.addAll(listAsList);
            int size = OooO0O0.size() - UbixDefaultConstants.cacheLimitCount;
            if (size > 0) {
                for (int i = 0; i < size; i++) {
                    String strOooO0OO = oO00o00O.OooO0OO("c1");
                    StringBuilder sb = new StringBuilder();
                    sb.append(OooO0O0.get(r4.size() - 1).OooO0OO);
                    sb.append("");
                    oO00o00O.OooO0O0(strOooO0OO, sb.toString());
                    OooO0O0.get(r2.size() - 1).OooO0O0.destory();
                    OooO0O0.remove(r2.size() - 1);
                }
            }
        }
        oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("c2") + OooO0O0.size());
        if (oO00o00O.OooO00o) {
            for (int i2 = 0; i2 < OooO0O0.size(); i2++) {
                oo00o oo00oVar = OooO0O0.get(i2);
                oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("c3") + oo00oVar.OooO0OO + oO00o00O.OooO0OO("b4") + oo0o0O0.OooO00o(oo00oVar.OooO0OO) + oO00o00O.OooO0OO("b5") + oo00oVar.OooO00o + oO00o00O.OooO0OO("b6") + oo00oVar.OooO0O0.mBaseAdConfig.OooO00o.OooO0OO + "   cacheKey:" + oo00oVar.OooO0oo + "   uid:" + oo00oVar.OooO0oO + "   requestId:" + oo00oVar.OooO);
            }
        }
    }

    public static synchronized void OooO00o(o000O0 o000o0, o0O0ooO o0o0ooo) {
        o000O000 o000o000;
        long j;
        try {
            o000o000 = o000o0.OooO0OO;
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        if (o000o000.OooOOO == 2) {
            oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("c4"));
            o0o0ooo.destory();
            return;
        }
        if (UbixDefaultConstants.cacheLimitCount <= 0) {
            o0o0ooo.destory();
            return;
        }
        Set<Integer> set = o000o000.OooOOOO;
        if (set != null && set.size() > 0 && o000o0.OooO0OO.OooOOOO.contains(Integer.valueOf(o0o0ooo.mBaseAdConfig.OooO00o.OooO0OO))) {
            o0o0ooo.destory();
            oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("c5") + o0o0ooo.mBaseAdConfig.OooO00o.OooO0OO + oO00o00O.OooO0OO("b7") + o0o0ooo.mBaseAdConfig.OooO00o.OooO0o0);
            return;
        }
        o0000O o0000o = o0o0ooo.mBaseAdConfig;
        int i = o0000o.OooO00o.OooOO0O;
        if (i != 0 && i != 2) {
            j = o0000o.OooO0o;
        } else {
            j = o0000o.OooO0OO;
        }
        oo00o oo00oVar = new oo00o();
        oo00oVar.OooO0OO = System.currentTimeMillis();
        oo00oVar.OooO00o = j;
        oo00oVar.OooO0O0 = o0o0ooo;
        oo00oVar.OooO0o = o000o0.OooO0Oo.OooO0OO;
        oo00oVar.OooO0o0 = o000o0.OooOO0o;
        oo00oVar.OooO = o000o0.OooO00o;
        o000O000 o000o0002 = o000o0.OooO0OO;
        oo00oVar.OooO0Oo = o000o0002.OooOOO0;
        oo00oVar.OooO0oO = o000o0002.OooOO0O;
        oo00oVar.OooO0oo = o000o0.OooO0OO.OooOO0O + o0o0ooo.mBaseAdConfig.OooO00o.OooO0o0;
        OooO0O0.add(0, oo00oVar);
        if (OooO0O0.size() > UbixDefaultConstants.cacheLimitCount) {
            StringBuilder sb = new StringBuilder();
            sb.append("QA_移除广告源 ");
            sb.append(OooO0O0.get(r1.size() - 1).OooO0oo);
            oO00o00O.OooO0O0(OooO00o, sb.toString());
            OooO0O0.get(r6.size() - 1).OooO0O0.destory();
            OooO0O0.remove(r6.size() - 1);
        }
        oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("c12") + OooO0O0.size());
    }

    public static Set<Integer> OooO00o(o0O00o0 o0o00o0) {
        HashSet hashSet = new HashSet();
        if (o0o00o0 != null && !TextUtils.isEmpty(o0o00o0.OooO0o0)) {
            for (String str : o0o00o0.OooO0o0.split("#")) {
                try {
                    hashSet.add(Integer.valueOf(Integer.parseInt(str)));
                } catch (Exception unused) {
                }
            }
        }
        return hashSet;
    }

    public static void OooO00o(o000O0 o000o0, Set<Integer> set) {
        if (set == null) {
            set = new HashSet<>();
        }
        if (o000o0.OooO0Oo.OooO0O0.equals("1")) {
            set.add(18);
            set.add(9);
            set.add(2);
            set.add(14);
            set.add(30);
            return;
        }
        if (o000o0.OooO0Oo.OooO0O0.equals("5")) {
            set.add(15);
            set.add(14);
            set.add(30);
        }
    }
}
