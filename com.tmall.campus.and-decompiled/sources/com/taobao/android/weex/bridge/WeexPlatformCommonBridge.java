package com.taobao.android.weex.bridge;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex.WeexEngineImpl;
import com.taobao.android.weex.WeexFactory;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.inspector.WeexInspector;
import com.taobao.android.weex.storage.IWeexStorage;
import com.taobao.android.weex.storage.WeexStorageCenter;
import com.taobao.android.weex.util.WeexValuePack;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.p1469ui.UINodeRegistry;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.CalledByNative;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.WeexConfigUtil;
import com.taobao.android.weex_framework.util.WeexTracing;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
@CalledByNative
@Keep
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexPlatformCommonBridge implements Serializable {
    private static final int ACTION_MASK = 65535;
    private static final int SIZE_SHIFT = 16;

    public static boolean WXPlayBackEnable() {
        return false;
    }

    private static native boolean WXPlayBackEnableNative();

    private static native void addEngineInfoTagNative(int i, String str);

    public static boolean executeInstruction(int i, String str) {
        return false;
    }

    private static native boolean executeInstructionNative(int i, String str);

    private static native void nativeCreateCppArrayBuffer(byte[] bArr, long j);

    private static native void nativeCreateCppBoolean(boolean z, long j);

    private static native void nativeCreateCppDouble(double d, long j);

    private static native void nativeCreateCppLong(long j, long j2);

    private static native void nativeCreateCppNull(long j);

    private static native void nativeCreateCppString(String str, long j);

    private static native void nativeCreateCppUndefined(long j);

    private static native void nativeCreateCppValuePack(byte[] bArr, Object[] objArr, long j);

    private static native void nativeInitAfterSDKLoad();

    private static native void nativeRegisterUINode(String str, String str2, String str3, String str4);

    public static void recordSnapShot(int i, WeexValue weexValue) {
    }

    private static native void recordSnapShotNative(int i, WeexValue weexValue);

    public static void recordViewFrame(int i, int i2, int i3, int i4, int i5) {
    }

    private static native void recordViewFrameNative(int i, int i2, int i3, int i4, int i5);

    private static native void registerZCacheAPINative(long j);

    private static native void reportExceptionInnerInfoNative(int i, int i2, String str, String str2);

    private static native void reportExceptionNative(boolean z, int i, int i2, String str, String str2);

    private static native void setExceptionArgNative(int i, String str, String str2);

    private static native void updateGlobalSystemEnvNative(String str);

    public static void createCppString(String str, long j) {
        try {
            nativeCreateCppString(str, j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void createCppNull(long j) {
        try {
            nativeCreateCppNull(j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void createCppUndefined(long j) {
        try {
            nativeCreateCppUndefined(j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void createCppLong(long j, long j2) {
        try {
            nativeCreateCppLong(j, j2);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void createCppBoolean(boolean z, long j) {
        try {
            nativeCreateCppBoolean(z, j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void createCppDouble(double d, long j) {
        try {
            nativeCreateCppDouble(d, j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void createCppArrayBuffer(byte[] bArr, long j) {
        try {
            nativeCreateCppArrayBuffer(bArr, j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    public static void createCppValuePack(byte[] bArr, Object[] objArr, long j) {
        try {
            nativeCreateCppValuePack(bArr, objArr, j);
        } catch (UnsatisfiedLinkError e) {
            MUSLog.m78528e(e);
        }
    }

    @CalledByNative
    public static Object CreateJavaValueByCppPack(byte[] bArr, @Nullable String[] strArr, @Nullable Object[] objArr) {
        return WeexValuePack.unpack(bArr, strArr, objArr);
    }

    @CalledByNative
    public static Object CreateJavaValueByUndefined() {
        return WeexValueImpl.ofNull();
    }

    @CalledByNative
    public static Object CreateJavaValueByNull() {
        return WeexValueImpl.ofNull();
    }

    @CalledByNative
    public static Object CreateJavaValueByInt(int i) {
        return WeexValueImpl.ofInt(i);
    }

    @CalledByNative
    public static Object CreateJavaValueByBool(boolean z) {
        return WeexValueImpl.ofBool(z);
    }

    @CalledByNative
    public static Object CreateJavaValueByLong(long j) {
        return WeexValueImpl.ofLong(j);
    }

    @CalledByNative
    public static Object CreateJavaValueByDouble(double d) {
        return WeexValueImpl.ofDouble(d);
    }

    @CalledByNative
    public static Object CreateJavaValueByString(String str) {
        return WeexValueImpl.ofString(str);
    }

    @CalledByNative
    public static Object CreateJavaValueByAtomString(int i) {
        return WeexValueImpl.ofString(AtomString.toString(i));
    }

    @CalledByNative
    public static Object CreateJavaValueByFunction(int i) {
        return WeexValueImpl.ofFunction(i);
    }

    @CalledByNative
    public static Object CreateJavaValueByArrayBuffer(byte[] bArr) {
        return WeexValueImpl.ofArrayBuffer(bArr);
    }

    public static void registerUINode(String str, String str2, String str3, String str4) {
        try {
            nativeRegisterUINode(str, str2, str3, str4);
        } catch (Throwable th) {
            MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
        }
    }

    public static void registerZCacheAPI(long j) {
        try {
            registerZCacheAPINative(j);
        } catch (Throwable th) {
            MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
        }
    }

    public static void initAfterSDKLoad() {
        try {
            nativeInitAfterSDKLoad();
        } catch (Throwable th) {
            MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
        }
    }

    public static void updateGlobalSystemEnv(String str) {
        try {
            updateGlobalSystemEnvNative(str);
        } catch (Throwable th) {
            MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
        }
    }

    public static void addEngineInfoTag(int i, String str) {
        try {
            addEngineInfoTagNative(i, str);
        } catch (Throwable th) {
            MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
        }
    }

    public static void reportException(boolean z, int i, int i2, String str, String str2) {
        try {
            reportExceptionNative(z, i, i2, str, str2);
        } catch (Throwable th) {
            MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
        }
    }

    public static void reportExceptionInnerInfo(int i, int i2, String str, String str2) {
        try {
            reportExceptionInnerInfoNative(i, i2, str, str2);
        } catch (Throwable th) {
            MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
        }
    }

    public static void setExceptionArg(int i, String str, String str2) {
        try {
            setExceptionArgNative(i, str, str2);
        } catch (Throwable th) {
            MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
        }
    }

    @CalledByNative
    public static void RequireUINode(String str) {
        try {
            UINodeRegistry.requireUINode(str);
        } catch (Throwable th) {
            MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
        }
    }

    @CalledByNative
    public static WeexValue GetEnvironment(int i, String str) {
        String str2;
        try {
            if (i == 0) {
                str2 = "system";
            } else if (i == 1) {
                str2 = "app";
            } else if (i == 2) {
                str2 = "sdk";
            } else {
                return WeexValueImpl.ofUndefined();
            }
            return MUSEnvironment.getTypeConfig(str2, str);
        } catch (Throwable th) {
            MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
            return null;
        }
    }

    @CalledByNative
    public static String GetOrangeConfig(String str) {
        try {
            return WeexConfigUtil.getRawStringByKey(str, "", null);
        } catch (Throwable th) {
            MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
            return null;
        }
    }

    @CalledByNative
    public static String GetABTest(String str, String str2) {
        WeexTracing.sysTraceBegin("WeexGetABTest");
        try {
            return WeexConfigUtil.getABTest(str, str2);
        } catch (Throwable th) {
            try {
                MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
                WeexTracing.sysTraceEnd();
                return null;
            } finally {
                WeexTracing.sysTraceEnd();
            }
        }
    }

    @CalledByNative
    public static int GetDeviceLevel() {
        WeexTracing.sysTraceBegin("WeexGetDeviceLevel");
        try {
            return WeexEngineConfig.getDeviceLevel();
        } catch (Throwable th) {
            try {
                MUSLog.m78528e(th);
                WeexTracing.sysTraceEnd();
                return 0;
            } finally {
                WeexTracing.sysTraceEnd();
            }
        }
    }

    @CalledByNative
    public static String GetPreference(String str) {
        WeexTracing.sysTraceBegin("WeexGetPreference");
        try {
            Application application = MUSEnvironment.getApplication();
            if (application == null) {
                MUSLog.m78524e("GetPreference without application");
                application = WeexEngineImpl.getGlobalApplication();
            }
            if (application == null) {
                MUSLog.m78524e("GetPreference application is null, wxf not init");
                return null;
            }
            return application.getSharedPreferences("weex_2_preference", 0).getString(str, null);
        } catch (Throwable th) {
            try {
                MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
                return null;
            } finally {
                WeexTracing.sysTraceEnd();
            }
        }
    }

    @CalledByNative
    public static void SetPreference(String str, String str2) {
        WeexTracing.sysTraceBegin("WeexSetPreference");
        try {
            SharedPreferences.Editor editorEdit = MUSEnvironment.getApplication().getSharedPreferences("weex_2_preference", 0).edit();
            if (str2 == null) {
                editorEdit.remove(str);
            } else {
                editorEdit.putString(str, str2);
            }
            editorEdit.apply();
        } catch (Throwable th) {
            try {
                MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
            } finally {
                WeexTracing.sysTraceEnd();
            }
        }
    }

    @CalledByNative
    public static WeexValue GetStorage(String str, String str2) {
        WeexTracing.sysTraceBegin("WeexGetStorage");
        try {
            Object objLoad = WeexStorageCenter.getStorage(str).load(str2);
            if (objLoad == null) {
                return WeexValueImpl.ofUndefined();
            }
            return WeexFactory.value().convert(objLoad);
        } catch (Throwable th) {
            try {
                MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
                WeexTracing.sysTraceEnd();
                return null;
            } finally {
                WeexTracing.sysTraceEnd();
            }
        }
    }

    @CalledByNative
    public static void SetStorage(String str, String str2, WeexValue weexValue) {
        WeexTracing.sysTraceBegin("WeexSetStorage");
        try {
            IWeexStorage storage = WeexStorageCenter.getStorage(str);
            if (weexValue == null || weexValue.isUndefinedOrNull()) {
                storage.removeCache(str2);
            } else {
                storage.save(str2, weexValue.getValue());
            }
        } catch (Throwable th) {
            try {
                MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
            } finally {
                WeexTracing.sysTraceEnd();
            }
        }
    }

    @CalledByNative
    public static void MakeDebugToast(String str) {
        try {
            MUSLog.makeToast(str);
        } catch (Throwable th) {
            MUSLog.m78526e(MUSLog.TAG, "bridge error", th);
        }
    }

    @CalledByNative
    public static void SetNetworkCacheDisabled(boolean z) {
        WeexInspector.setCacheDisabled(z);
    }
}
