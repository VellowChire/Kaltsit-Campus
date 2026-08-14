package com.p1574uc.webview.base;

import android.text.TextUtils;
import android.util.Log;
import com.p1574uc.webview.base.annotations.Interface;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public class GlobalSettings extends C23691d {
    private static Set<Observer> sObservers = new HashSet();

    /* JADX INFO: compiled from: U4Source */
    @Interface
    public interface Observer {
        void onValueChanged(int i, String str);
    }

    public static void addObserver(Observer observer) {
        synchronized (sObservers) {
            sObservers.add(observer);
        }
    }

    public static boolean getBoolValue(int i) {
        return get(i, false);
    }

    public static boolean get(int i, boolean z) {
        if (i >= 0 && i < KeyIdMap.f74045a.length) {
            try {
                return Boolean.valueOf(get(i, Boolean.toString(z))).booleanValue();
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    public static int getIntValue(int i) {
        return get(i, 0);
    }

    public static int get(int i, int i2) {
        if (i >= 0 && i < KeyIdMap.f74045a.length) {
            try {
                return Integer.valueOf(get(i, Integer.toString(i2))).intValue();
            } catch (Throwable unused) {
            }
        }
        return i2;
    }

    public static float getFloatValue(int i) {
        return get(i, 0.0f);
    }

    public static float get(int i, float f) {
        if (i >= 0 && i < KeyIdMap.f74045a.length) {
            try {
                return Float.valueOf(get(i, Float.toString(f))).floatValue();
            } catch (Throwable unused) {
            }
        }
        return f;
    }

    public static String getStringValue(int i) {
        return get(i, "");
    }

    public static String get(int i, String str) {
        if (i < 0 || i >= KeyIdMap.f74045a.length) {
            return str;
        }
        String str2 = C23691d.sImpl.get().get(i);
        return TextUtils.isEmpty(str2) ? str : str2;
    }

    public static boolean isAccessible(int i, String str) {
        if (i < 0 || i >= KeyIdMap.f74045a.length) {
            return false;
        }
        return C23691d.sImpl.get().isAccessible(i, str);
    }

    public static boolean set(int i, boolean z) {
        if (i < 0 || i >= KeyIdMap.f74045a.length) {
            return false;
        }
        return setValue(i, Boolean.toString(z));
    }

    public static boolean set(int i, int i2) {
        if (i < 0 || i >= KeyIdMap.f74045a.length) {
            return false;
        }
        int[] iArr = KeyIdMap.f74049e.get(Integer.valueOf(i));
        if (iArr != null && iArr.length > 0) {
            int i3 = 0;
            while (i3 < iArr.length && i2 != iArr[i3]) {
                i3++;
            }
            if (i3 == iArr.length) {
                Log.m81517e("GlobalSettings", String.format("set %s setting failure, \"%d\" is not one of %s", KeyIdMap.f74045a[i], Integer.valueOf(i2), Arrays.toString(iArr)));
                return false;
            }
        }
        return setImpl(i, Integer.toString(i2));
    }

    public static boolean set(int i, float f) {
        if (i < 0 || i >= KeyIdMap.f74045a.length) {
            return false;
        }
        return setValue(i, Float.toString(f));
    }

    public static boolean set(int i, String str) {
        if (i < 0 || i >= KeyIdMap.f74045a.length) {
            return false;
        }
        return setValue(i, str);
    }

    public static boolean setValue(int i, String str) {
        if (i < 0 || i >= KeyIdMap.f74045a.length) {
            return false;
        }
        int[] iArr = KeyIdMap.f74047c[1];
        if (i >= iArr[0] && i < iArr[1]) {
            try {
                return set(i, Integer.valueOf(str).intValue());
            } catch (Throwable unused) {
                return false;
            }
        }
        return setImpl(i, str);
    }

    public static boolean setValue(int i, String[] strArr) {
        return setValue(i, listToString(strArr));
    }

    private static boolean setImpl(int i, String str) {
        boolean z = C23691d.sImpl.get().set(i, str);
        if (z) {
            synchronized (sObservers) {
                try {
                    Iterator<Observer> it = sObservers.iterator();
                    while (it.hasNext()) {
                        it.next().onValueChanged(i, str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Log.i("GlobalSettings", "set: " + KeyIdMap.f74045a[i] + " = \"" + Log.m81508a(str) + "\"");
        }
        return z;
    }

    private static String listToString(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty()) {
                sb.append(strTrim);
                sb.append("^^");
            }
        }
        return sb.toString();
    }
}
