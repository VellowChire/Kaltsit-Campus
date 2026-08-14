package com.mobile.auth.gatewayauth.utils.security;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.annotations.SafeProtector;
import com.mobile.auth.gatewayauth.utils.O0000Oo;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
@SafeProtector
public class EmulatorDetector {
    private static final String TAG = "EmulatorDetector";
    private static int rating = -1;

    private static final String getProp(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
            return (String) clsLoadClass.getMethod("get", String.class).invoke(clsLoadClass, str);
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static boolean isEmulator(Context context) {
        try {
            if (isEmulatorAbsoluly(context)) {
                return true;
            }
            if (rating < 0) {
                String str = Build.PRODUCT;
                int i = (str.contains("sdk") || str.contains("Andy") || str.contains("ttVM_Hdragon") || str.contains("google_sdk") || str.contains("Droid4X") || str.contains("nox") || str.contains("sdk_x86") || str.contains("sdk_google") || str.contains("vbox86p") || str.contains("aries")) ? 1 : 0;
                String str2 = Build.MANUFACTURER;
                if ("unknown".equals(str2) || "Genymotion".equals(str2) || str2.contains("Andy") || str2.contains("MIT") || str2.contains("nox") || str2.contains("TiantianVM")) {
                    i++;
                }
                String str3 = Build.BRAND;
                if ("generic".equals(str3) || "generic_x86".equals(str3) || "TTVM".equals(str3) || str3.contains("Andy")) {
                    i++;
                }
                String str4 = Build.DEVICE;
                if (str4.contains("generic") || str4.contains("generic_x86") || str4.contains("Andy") || str4.contains("ttVM_Hdragon") || str4.contains("Droid4X") || str4.contains("nox") || str4.contains("generic_x86_64") || str4.contains("vbox86p") || str4.contains("aries")) {
                    i++;
                }
                String str5 = Build.MODEL;
                if ("sdk".equals(str5) || str5.contains("Emulator") || "google_sdk".equals(str5) || str5.contains("Droid4X") || str5.contains("TiantianVM") || str5.contains("Andy") || "Android SDK built for x86_64".equals(str5) || "Android SDK built for x86".equals(str5)) {
                    i++;
                }
                String str6 = Build.HARDWARE;
                if ("goldfish".equals(str6) || "vbox86".equals(str6) || str6.contains("nox") || str6.contains("ttVM_x86")) {
                    i++;
                }
                String str7 = Build.FINGERPRINT;
                if (str7.contains("generic/sdk/generic") || str7.contains("generic_x86/sdk_x86/generic_x86") || str7.contains("Andy") || str7.contains("ttVM_Hdragon") || str7.contains("generic_x86_64") || str7.contains("generic/google_sdk/generic") || str7.contains("vbox86p") || str7.contains("generic/vbox86p/vbox86p")) {
                    i++;
                }
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(Environment.getExternalStorageDirectory().toString());
                    char c = File.separatorChar;
                    sb.append(c);
                    sb.append("windows");
                    sb.append(c);
                    sb.append("BstSharedFolder");
                    if (new File(sb.toString()).exists()) {
                        i += 10;
                    }
                } catch (Exception e) {
                    O0000Oo.O000000o(e);
                }
                rating = i;
            }
            return rating > 3;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    private static boolean isEmulatorAbsoluly(Context context) {
        try {
            if (mayOnEmulatorViaQEMU(context)) {
                return true;
            }
            String str = Build.PRODUCT;
            if (!str.contains("sdk") && !str.contains("sdk_x86") && !str.contains("sdk_google") && !str.contains("Andy") && !str.contains("Droid4X") && !str.contains("nox") && !str.contains("vbox86p") && !str.contains("aries")) {
                String str2 = Build.MANUFACTURER;
                if ("Genymotion".equals(str2) || str2.contains("Andy") || str2.contains("nox") || str2.contains("TiantianVM") || Build.BRAND.contains("Andy")) {
                    return true;
                }
                String str3 = Build.DEVICE;
                if (!str3.contains("Andy") && !str3.contains("Droid4X") && !str3.contains("nox") && !str3.contains("vbox86p") && !str3.contains("aries")) {
                    String str4 = Build.MODEL;
                    if (!str4.contains("Emulator") && !"google_sdk".equals(str4) && !str4.contains("Droid4X") && !str4.contains("TiantianVM") && !str4.contains("Andy") && !"Android SDK built for x86_64".equals(str4) && !"Android SDK built for x86".equals(str4)) {
                        String str5 = Build.HARDWARE;
                        if (!"vbox86".equals(str5) && !str5.contains("nox") && !str5.contains("ttVM_x86")) {
                            String str6 = Build.FINGERPRINT;
                            if (!str6.contains("generic/sdk/generic") && !str6.contains("generic_x86/sdk_x86/generic_x86") && !str6.contains("Andy") && !str6.contains("ttVM_Hdragon") && !str6.contains("generic/google_sdk/generic") && !str6.contains("vbox86p")) {
                                if (!str6.contains("generic/vbox86p/vbox86p")) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    private static final boolean mayOnEmulatorViaQEMU(Context context) {
        try {
            return "1".equals(getProp(context, "ro.kernel.qemu"));
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }
}
