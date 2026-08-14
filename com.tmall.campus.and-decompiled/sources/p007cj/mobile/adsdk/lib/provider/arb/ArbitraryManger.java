package p007cj.mobile.adsdk.lib.provider.arb;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public class ArbitraryManger {

    /* JADX INFO: renamed from: _a */
    public static String[][] f2651_a = {new String[]{"Y29tLndpbmRtaWxsLnNkay5jdXN0b20uV01DdXN0b21BZGFwdGVyUHJveHk=", "1"}, new String[]{"Y29tLmFueXRoaW5rLmNvcmUuYXBpLkFUSW5pdE1lZGlhdGlvbg==", "2"}, new String[]{"Y29tLmJ5dGVkYW5jZS5zZGsub3BlbmFkc2RrLm1lZGlhdGlvbi5icmlkZ2UuY3VzdG9tLk1lZGlhdGlvbkN1c3RvbUluaXRMb2FkZXI=", "3"}};

    /* JADX INFO: renamed from: _b */
    public static volatile String[] f2652_b = new String[0];

    /* JADX INFO: renamed from: _c */
    public static final C1963_a f2653_c = new C1963_a();

    /* JADX INFO: renamed from: _d */
    public static final Object f2654_d = new Object();

    /* JADX INFO: renamed from: _e */
    public static final HashMap f2655_e = new HashMap();
    private static String currentPlatform = "";

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider.arb.ArbitraryManger$_a */
    public class C1963_a implements InterfaceC1964_b {
        /* JADX INFO: renamed from: _a */
        public static Object m1196_a(Object obj, String str) {
            Class<?> type;
            if (obj == null) {
                return null;
            }
            try {
                if (str.length() == 0) {
                    return null;
                }
                String str2 = "." + str;
                for (Class<?> superclass = obj.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                    try {
                        for (Field field : superclass.getDeclaredFields()) {
                            if (field != null && (type = field.getType()) != null && (str.equals(type.getSimpleName()) || type.getName().endsWith(str2))) {
                                field.setAccessible(true);
                                Object obj2 = field.get(obj);
                                if (obj2 != null) {
                                    return obj2;
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable unused2) {
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00a3 A[Catch: all -> 0x00dc, TryCatch #4 {all -> 0x00dc, blocks: (B:40:0x008d, B:43:0x0098, B:44:0x009b, B:46:0x00a3, B:49:0x00a8, B:52:0x00b3, B:54:0x00b9, B:56:0x00bf, B:59:0x00ca, B:63:0x00d6), top: B:93:0x008d }] */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0105  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x010c A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:85:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:99:0x0079 A[SYNTHETIC] */
        /* JADX INFO: renamed from: _a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String m1197_a(Object obj) {
            String str;
            String str2;
            Field declaredField;
            if (obj == null) {
                return null;
            }
            String strM1212_a = C1973_a.m1212_a("V2luZE1pbGxBZFJlcXVlc3Q=");
            String strM1212_a2 = C1973_a.m1212_a("Z2V0TG9hZElk");
            String strM1212_a3 = C1973_a.m1212_a("dGhpcyQw");
            String strM1212_a4 = C1973_a.m1212_a("dGhpcyQ=");
            if (obj instanceof Error) {
                ArrayDeque arrayDeque = new ArrayDeque();
                IdentityHashMap identityHashMap = new IdentityHashMap();
                arrayDeque.add(obj);
                while (!arrayDeque.isEmpty() && identityHashMap.size() < 64) {
                    Object objPoll = arrayDeque.poll();
                    if (objPoll != null && identityHashMap.put(objPoll, Boolean.TRUE) == null) {
                        Object objM1196_a = m1196_a(objPoll, strM1212_a);
                        if (objM1196_a == null || strM1212_a2.length() == 0) {
                            str2 = null;
                            if (TextUtils.isEmpty(str2)) {
                                return str2;
                            }
                            try {
                                for (Class<?> superclass = objPoll.getClass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                                    try {
                                        declaredField = superclass.getDeclaredField(strM1212_a3);
                                    } catch (Throwable unused) {
                                        declaredField = null;
                                    }
                                    if (declaredField != null) {
                                        try {
                                            declaredField.setAccessible(true);
                                            Object obj2 = declaredField.get(objPoll);
                                            if (obj2 != null && obj2 != objPoll) {
                                                arrayDeque.add(obj2);
                                            }
                                            for (Field field : superclass.getDeclaredFields()) {
                                                if (field != null && !Modifier.isStatic(field.getModifiers()) && (field.isSynthetic() || (field.getName() != null && field.getName().startsWith(strM1212_a4)))) {
                                                    field.setAccessible(true);
                                                    Object obj3 = field.get(objPoll);
                                                    if (obj3 != null && obj3 != objPoll) {
                                                        arrayDeque.add(obj3);
                                                    }
                                                }
                                            }
                                        } catch (Throwable unused2) {
                                        }
                                    } else {
                                        while (i < r12) {
                                        }
                                    }
                                }
                            } catch (Throwable unused3) {
                            }
                        } else {
                            try {
                                Object objInvoke = objM1196_a.getClass().getMethod(strM1212_a2, new Class[0]).invoke(objM1196_a, new Object[0]);
                                if (objInvoke instanceof String) {
                                    str2 = (String) objInvoke;
                                }
                            } catch (Throwable unused4) {
                            }
                            if (TextUtils.isEmpty(str2)) {
                            }
                        }
                    }
                }
            } else {
                Object objM1196_a2 = m1196_a(obj, strM1212_a);
                if (objM1196_a2 == null || strM1212_a2.length() == 0) {
                    str = null;
                    if (TextUtils.isEmpty(str)) {
                        return str;
                    }
                } else {
                    try {
                        Object objInvoke2 = objM1196_a2.getClass().getMethod(strM1212_a2, new Class[0]).invoke(objM1196_a2, new Object[0]);
                        if (objInvoke2 instanceof String) {
                            str = (String) objInvoke2;
                        }
                    } catch (Throwable unused5) {
                    }
                    if (TextUtils.isEmpty(str)) {
                    }
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider.arb.ArbitraryManger$_b */
    public interface InterfaceC1964_b {
    }

    private ArbitraryManger() {
    }

    public static void addValue(String str, long j) {
        if (str == null || str.length() == 0 || getStrategy() == null) {
            return;
        }
        addValueInternal("1", str, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void addValueInternal(String str, String str2, long j) {
        synchronized (f2654_d) {
            try {
                Map<String, ArrayList<Long>> platformMapLocked = getPlatformMapLocked(str, true);
                ArrayList<Long> arrayList = platformMapLocked.get(str2);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    platformMapLocked.put(str2, arrayList);
                }
                arrayList.add(Long.valueOf(j));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void clear() {
        if (getStrategy() == null) {
            return;
        }
        clearInternal();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clearInternal() {
        synchronized (f2654_d) {
            f2655_e.clear();
        }
    }

    public static void forceSetCurrentPlatform(String str) {
        currentPlatform = str;
    }

    public static String getId(Object obj) {
        InterfaceC1964_b strategy = getStrategy();
        if (strategy == null) {
            return null;
        }
        return ((C1963_a) strategy).m1197_a(obj);
    }

    public static Long getMaV(String str) {
        if (str == null || str.length() == 0 || getStrategy() == null) {
            return null;
        }
        return getMaVInternal("1", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Long getMaVInternal(String str, String str2) {
        synchronized (f2654_d) {
            try {
                Map<String, ArrayList<Long>> platformMapLocked = getPlatformMapLocked(str, false);
                if (platformMapLocked == null) {
                    return null;
                }
                ArrayList<Long> arrayList = platformMapLocked.get(str2);
                if (arrayList != null && !arrayList.isEmpty()) {
                    long jLongValue = arrayList.get(0).longValue();
                    for (int i = 1; i < arrayList.size(); i++) {
                        long jLongValue2 = arrayList.get(i).longValue();
                        if (jLongValue2 > jLongValue) {
                            jLongValue = jLongValue2;
                        }
                    }
                    return Long.valueOf(jLongValue);
                }
                return null;
            } finally {
            }
        }
    }

    public static Long getMiV(String str) {
        if (str == null || str.length() == 0 || getStrategy() == null) {
            return null;
        }
        return getMiVInternal("1", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Long getMiVInternal(String str, String str2) {
        synchronized (f2654_d) {
            try {
                Map<String, ArrayList<Long>> platformMapLocked = getPlatformMapLocked(str, false);
                if (platformMapLocked == null) {
                    return null;
                }
                ArrayList<Long> arrayList = platformMapLocked.get(str2);
                if (arrayList != null && !arrayList.isEmpty()) {
                    long jLongValue = arrayList.get(0).longValue();
                    for (int i = 1; i < arrayList.size(); i++) {
                        long jLongValue2 = arrayList.get(i).longValue();
                        if (jLongValue2 < jLongValue) {
                            jLongValue = jLongValue2;
                        }
                    }
                    return Long.valueOf(jLongValue);
                }
                return null;
            } finally {
            }
        }
    }

    public static String getPlatform() {
        return currentPlatform;
    }

    public static String getPlatformList() {
        if (f2652_b == null || f2652_b.length <= 0) {
            return "";
        }
        try {
            return new JSONArray(f2652_b).toString();
        } catch (Exception unused) {
            return "";
        }
    }

    private static Map<String, ArrayList<Long>> getPlatformMapLocked(String str, boolean z) {
        HashMap map = f2655_e;
        Map<String, ArrayList<Long>> map2 = (Map) map.get(str);
        if (map2 != null || !z) {
            return map2;
        }
        HashMap map3 = new HashMap();
        map.put(str, map3);
        return map3;
    }

    public static List<Long> getPriceList(String str) {
        if (str == null || str.length() == 0) {
            return new ArrayList();
        }
        synchronized (f2654_d) {
            try {
                if (getStrategy() == null) {
                    return new ArrayList();
                }
                Map<String, ArrayList<Long>> platformMapLocked = getPlatformMapLocked("1", false);
                if (platformMapLocked == null) {
                    return new ArrayList();
                }
                ArrayList<Long> arrayList = platformMapLocked.get(str);
                if (arrayList == null) {
                    return new ArrayList();
                }
                return new ArrayList(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static InterfaceC1964_b getStrategy() {
        String str = currentPlatform;
        if (str == null || str.length() == 0 || !"1".equals(currentPlatform)) {
            return null;
        }
        return f2653_c;
    }

    public static void identifyPlatform() {
        if (TextUtils.isEmpty(currentPlatform)) {
            ArrayList arrayList = new ArrayList();
            String[][] strArr = f2651_a;
            String str = "";
            for (int i = 0; i < 3; i++) {
                String[] strArr2 = strArr[i];
                if (isClassPresent(C1973_a.m1212_a(strArr2[0]))) {
                    arrayList.add(strArr2[1]);
                    if (TextUtils.isEmpty(str)) {
                        str = strArr2[1];
                    }
                }
            }
            f2652_b = (String[]) arrayList.toArray(new String[0]);
            if (TextUtils.isEmpty(currentPlatform)) {
                setCurrentPlatform(str);
            }
        }
    }

    private static boolean isClassPresent(String str) {
        try {
            Class.forName(str, false, ArbitraryManger.class.getClassLoader());
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void remove(String str) {
        if (str == null || str.length() == 0 || getStrategy() == null) {
            return;
        }
        removeInternal("1", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void removeInternal(String str, String str2) {
        synchronized (f2654_d) {
            try {
                Map<String, ArrayList<Long>> platformMapLocked = getPlatformMapLocked(str, false);
                if (platformMapLocked == null) {
                    return;
                }
                platformMapLocked.remove(str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setCurrentPlatform(String str) {
        if (TextUtils.isEmpty(currentPlatform)) {
            currentPlatform = str;
        }
    }
}
