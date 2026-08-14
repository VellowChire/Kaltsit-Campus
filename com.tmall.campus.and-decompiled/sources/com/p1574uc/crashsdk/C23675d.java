package com.p1574uc.crashsdk;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.p1574uc.crashsdk.export.ICrashClient;
import com.p1574uc.crashsdk.p1575a.C23665a;
import com.p1574uc.crashsdk.p1575a.C23671g;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.aranger.constant.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.uc.crashsdk.d */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public final class C23675d {

    /* JADX INFO: renamed from: a */
    private static ICrashClient f73940a = null;

    /* JADX INFO: renamed from: b */
    private static int f73941b = 3;

    /* JADX INFO: renamed from: c */
    private static volatile List<ValueCallback<Bundle>> f73942c;

    /* JADX INFO: renamed from: d */
    private static volatile List<ValueCallback<Bundle>> f73943d;

    /* JADX INFO: renamed from: e */
    private static volatile List<ValueCallback<Bundle>> f73944e;

    /* JADX INFO: renamed from: f */
    private static volatile List<ValueCallback<Bundle>> f73945f;

    /* JADX INFO: renamed from: g */
    private static final Object f73946g = new Object();

    /* JADX INFO: renamed from: a */
    public static void m81235a(ICrashClient iCrashClient) {
        f73940a = iCrashClient;
    }

    /* JADX INFO: renamed from: a */
    public static void m81237a(String str, String str2, String str3) {
        if (C23671g.m81087a(str)) {
            C23665a.m81031a("crashsdk", "onLogGenerated file name is null!", null);
            return;
        }
        boolean zEquals = C23676e.m81344h().equals(str2);
        if (f73940a != null) {
            File file = new File(str);
            try {
                if (zEquals) {
                    f73940a.onLogGenerated(file, str3);
                } else {
                    f73940a.onClientProcessLogGenerated(str2, file, str3);
                }
            } catch (Throwable th) {
                C23671g.m81082a(th);
            }
        }
        List<ValueCallback<Bundle>> list = f73942c;
        if (!zEquals) {
            list = f73943d;
        }
        if (list != null) {
            synchronized (list) {
                try {
                } catch (Throwable th2) {
                    C23671g.m81082a(th2);
                } finally {
                }
                for (ValueCallback<Bundle> valueCallback : list) {
                    Bundle bundle = new Bundle();
                    bundle.putString("filePathName", str);
                    if (!zEquals) {
                        bundle.putString(Constants.PARAM_PROCESS_NAME, str2);
                    }
                    bundle.putString("logType", str3);
                    valueCallback.onReceiveValue(bundle);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static File m81233a(File file) {
        ICrashClient iCrashClient = f73940a;
        if (iCrashClient != null) {
            try {
                return iCrashClient.onBeforeUploadLog(file);
            } catch (Throwable th) {
                C23671g.m81082a(th);
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: a */
    public static void m81238a(boolean z) {
        ICrashClient iCrashClient = f73940a;
        if (iCrashClient != null) {
            try {
                iCrashClient.onCrashRestarting(z);
            } catch (Throwable th) {
                C23671g.m81082a(th);
            }
        }
        if (f73944e != null) {
            synchronized (f73944e) {
                try {
                    for (ValueCallback<Bundle> valueCallback : f73944e) {
                        try {
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("isJava", z);
                            valueCallback.onReceiveValue(bundle);
                        } catch (Throwable th2) {
                            C23671g.m81082a(th2);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81236a(String str, int i, int i2) {
        ICrashClient iCrashClient = f73940a;
        if (iCrashClient != null) {
            iCrashClient.onAddCrashStats(str, i, i2);
        }
        if (f73945f != null) {
            synchronized (f73945f) {
                try {
                    for (ValueCallback<Bundle> valueCallback : f73945f) {
                        try {
                            Bundle bundle = new Bundle();
                            bundle.putString(Constants.PARAM_PROCESS_NAME, str);
                            bundle.putInt("key", i);
                            bundle.putInt(MUSMonitor.MODULE_MEASURE_KEY_COUNT, i2);
                            valueCallback.onReceiveValue(bundle);
                        } catch (Throwable th) {
                            C23671g.m81082a(th);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m81234a(String str, boolean z) {
        ICrashClient iCrashClient = f73940a;
        if (iCrashClient != null) {
            return iCrashClient.onGetCallbackInfo(str, z);
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81239a(ValueCallback<Bundle> valueCallback) {
        if (f73942c == null) {
            synchronized (f73946g) {
                try {
                    if (f73942c == null) {
                        f73942c = new ArrayList();
                    }
                } finally {
                }
            }
        }
        synchronized (f73942c) {
            try {
                if (f73942c.size() >= f73941b) {
                    return false;
                }
                f73942c.add(valueCallback);
                return true;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81240b(ValueCallback<Bundle> valueCallback) {
        if (f73943d == null) {
            synchronized (f73946g) {
                try {
                    if (f73943d == null) {
                        f73943d = new ArrayList();
                    }
                } finally {
                }
            }
        }
        synchronized (f73943d) {
            try {
                if (f73943d.size() >= f73941b) {
                    return false;
                }
                f73943d.add(valueCallback);
                return true;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m81241c(ValueCallback<Bundle> valueCallback) {
        if (f73944e == null) {
            synchronized (f73946g) {
                try {
                    if (f73944e == null) {
                        f73944e = new ArrayList();
                    }
                } finally {
                }
            }
        }
        synchronized (f73944e) {
            try {
                if (f73944e.size() >= f73941b) {
                    return false;
                }
                f73944e.add(valueCallback);
                return true;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m81242d(ValueCallback<Bundle> valueCallback) {
        if (f73945f == null) {
            synchronized (f73946g) {
                try {
                    if (f73945f == null) {
                        f73945f = new ArrayList();
                    }
                } finally {
                }
            }
        }
        synchronized (f73945f) {
            try {
                if (f73945f.size() >= f73941b) {
                    return false;
                }
                f73945f.add(valueCallback);
                return true;
            } finally {
            }
        }
    }
}
