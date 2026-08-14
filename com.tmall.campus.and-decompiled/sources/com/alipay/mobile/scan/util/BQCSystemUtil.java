package com.alipay.mobile.scan.util;

import com.alipay.mobile.bqcscanservice.MPaasLogger;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes2.dex */
public class BQCSystemUtil {
    public static String reflectSystemProperties(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (ClassNotFoundException unused) {
            MPaasLogger.m2338e("reflectSystemProperties", "ClassNotFoundException error");
            return null;
        } catch (IllegalAccessException unused2) {
            MPaasLogger.m2338e("reflectSystemProperties", "IllegalAccessException error");
            return null;
        } catch (NoSuchMethodException unused3) {
            MPaasLogger.m2338e("reflectSystemProperties", "NoSuchMethodException error");
            return null;
        } catch (InvocationTargetException unused4) {
            MPaasLogger.m2338e("reflectSystemProperties", "InvocationTargetException error");
            return null;
        } catch (Exception e) {
            MPaasLogger.m2338e("reflectSystemProperties", "error " + e.getMessage());
            return null;
        }
    }
}
