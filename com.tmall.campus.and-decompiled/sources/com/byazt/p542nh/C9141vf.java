package com.byazt.p542nh;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.byazt.nh.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1579, 16})
public final class C9141vf {

    /* JADX INFO: renamed from: vf */
    public static final Object f40534vf = new Object();

    /* JADX INFO: renamed from: a */
    public static final Map<InterfaceC9139dt, String> f40532a = new WeakHashMap();

    /* JADX INFO: renamed from: t */
    public static final Map<String, Map<InterfaceC9139dt, Set<String>>> f40533t = new HashMap();

    /* JADX INFO: renamed from: vf */
    public static void m42910vf(String str, InterfaceC9139dt interfaceC9139dt) {
        if (TextUtils.isEmpty(str) || interfaceC9139dt == null) {
            return;
        }
        synchronized (f40534vf) {
            try {
                Map<InterfaceC9139dt, String> map = f40532a;
                String str2 = map.get(interfaceC9139dt);
                if (!TextUtils.isEmpty(str2) && !TextUtils.equals(str2, str)) {
                    m42905a(str2, interfaceC9139dt);
                }
                map.put(interfaceC9139dt, str);
                m42903a(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42907vf(InterfaceC9139dt interfaceC9139dt, String str) {
        if (interfaceC9139dt == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (f40534vf) {
            try {
                String str2 = f40532a.get(interfaceC9139dt);
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                Map<InterfaceC9139dt, Set<String>> mapM42903a = m42903a(str2);
                Set<String> hashSet = mapM42903a.get(interfaceC9139dt);
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                    mapM42903a.put(interfaceC9139dt, hashSet);
                }
                hashSet.add(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42904a(InterfaceC9139dt interfaceC9139dt, String str) {
        if (interfaceC9139dt == null) {
            return;
        }
        synchronized (f40534vf) {
            try {
                String str2 = f40532a.get(interfaceC9139dt);
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                Map<InterfaceC9139dt, Set<String>> map = f40533t.get(str2);
                if (map == null) {
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    map.remove(interfaceC9139dt);
                    m42911vf(str2, map);
                    return;
                }
                Set<String> set = map.get(interfaceC9139dt);
                if (set == null) {
                    return;
                }
                set.remove(str);
                if (set.isEmpty()) {
                    map.remove(interfaceC9139dt);
                }
                m42911vf(str2, map);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42908vf(InterfaceC9139dt interfaceC9139dt, String str, String str2, Object obj) {
        Set set;
        if (interfaceC9139dt == null || TextUtils.isEmpty(str2)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (f40534vf) {
            try {
                String str3 = f40532a.get(interfaceC9139dt);
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                Map<InterfaceC9139dt, Set<String>> map = f40533t.get(str3);
                if (map != null && !map.isEmpty()) {
                    for (Map.Entry entry : new ArrayList(map.entrySet())) {
                        InterfaceC9139dt interfaceC9139dt2 = (InterfaceC9139dt) entry.getKey();
                        if (interfaceC9139dt2 != null && interfaceC9139dt2 != interfaceC9139dt && (set = (Set) entry.getValue()) != null && set.contains(str2)) {
                            arrayList.add(interfaceC9139dt2);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC9139dt) it.next()).mo42902vf(str, str2, obj);
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42906vf(InterfaceC9139dt interfaceC9139dt) {
        if (interfaceC9139dt == null) {
            return;
        }
        synchronized (f40534vf) {
            try {
                String strRemove = f40532a.remove(interfaceC9139dt);
                if (TextUtils.isEmpty(strRemove)) {
                    return;
                }
                m42905a(strRemove, interfaceC9139dt);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m42909vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (f40534vf) {
            try {
                Map<InterfaceC9139dt, Set<String>> mapRemove = f40533t.remove(str);
                if (mapRemove != null && !mapRemove.isEmpty()) {
                    Iterator it = new ArrayList(mapRemove.keySet()).iterator();
                    while (it.hasNext()) {
                        f40532a.remove((InterfaceC9139dt) it.next());
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static Map<InterfaceC9139dt, Set<String>> m42903a(String str) {
        Map<String, Map<InterfaceC9139dt, Set<String>>> map = f40533t;
        Map<InterfaceC9139dt, Set<String>> map2 = map.get(str);
        if (map2 != null) {
            return map2;
        }
        WeakHashMap weakHashMap = new WeakHashMap();
        map.put(str, weakHashMap);
        return weakHashMap;
    }

    /* JADX INFO: renamed from: a */
    private static void m42905a(String str, InterfaceC9139dt interfaceC9139dt) {
        Map<InterfaceC9139dt, Set<String>> map = f40533t.get(str);
        if (map == null) {
            return;
        }
        map.remove(interfaceC9139dt);
        m42911vf(str, map);
    }

    /* JADX INFO: renamed from: vf */
    private static void m42911vf(String str, Map<InterfaceC9139dt, Set<String>> map) {
        if (map == null || !map.isEmpty()) {
            return;
        }
        f40533t.remove(str);
    }
}
