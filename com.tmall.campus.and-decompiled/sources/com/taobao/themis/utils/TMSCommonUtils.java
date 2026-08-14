package com.taobao.themis.utils;

import android.app.Application;
import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.anythink.core.common.p202v.C5202p;
import com.taobao.android.autosize.TBDeviceUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.security.MessageDigest;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class TMSCommonUtils {
    public static int compareVersion(String str, String str2) {
        if (str != null) {
            try {
                if (str.length() == 0) {
                    if (str2 == null && str2.length() != 0) {
                        return -1;
                    }
                } else {
                    if (str2 != null && str2.length() != 0) {
                        if (!str.contains(AtomString.ATOM__star_) && !str2.contains(AtomString.ATOM__star_)) {
                            String[] strArrSplit = str.split("\\.");
                            String[] strArrSplit2 = str2.split("\\.");
                            int length = strArrSplit.length;
                            int length2 = strArrSplit2.length;
                            int iMin = Math.min(length, length2);
                            for (int i = 0; i < iMin; i++) {
                                long j = TMSTypeUtils.parseLong(strArrSplit[i]);
                                long j2 = TMSTypeUtils.parseLong(strArrSplit2[i]);
                                if (j > j2) {
                                    return 1;
                                }
                                if (j < j2) {
                                    return -1;
                                }
                            }
                            if (length > length2) {
                                while (iMin < length) {
                                    if (TMSTypeUtils.parseLong(strArrSplit[iMin]) > 0) {
                                        return 1;
                                    }
                                    iMin++;
                                }
                            } else if (length < length2) {
                                while (iMin < length2) {
                                    if (TMSTypeUtils.parseLong(strArrSplit2[iMin]) > 0) {
                                        return -1;
                                    }
                                    iMin++;
                                }
                            }
                        }
                        return 0;
                    }
                    return 1;
                }
            } catch (Exception e) {
                Log.e(C5202p.f17777a, "compareVersion exception!", e);
            }
        } else if (str2 == null) {
        }
        return 0;
    }

    public static boolean isApkDebug(Application application) {
        if (application == null) {
            return false;
        }
        try {
            return (application.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isApkDebug(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return (context.getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    @Nullable
    public static Integer parseColor(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                try {
                    return Integer.valueOf(Color.parseColor(str));
                } catch (Exception unused) {
                    return Integer.valueOf(Integer.parseInt(str));
                }
            } catch (Exception e) {
                Log.e(C5202p.f17777a, "parseColor", e);
            }
        }
        return null;
    }

    public static String getFromSystemProperties(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls.newInstance(), str);
        } catch (Exception unused) {
            return "";
        }
    }

    public static long convertSystemCurrentTimeToSystemUpTime(String str) {
        long j;
        try {
            j = Long.parseLong(str);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            j = -1;
        }
        return convertSystemCurrentTimeToSystemUpTime(j);
    }

    public static boolean parseBoolean(String str) {
        try {
            return Boolean.parseBoolean(str);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static long convertSystemCurrentTimeToSystemUpTime(long j) {
        return j > 0 ? j - (System.currentTimeMillis() - SystemClock.uptimeMillis()) : j;
    }

    public static String stringToMD5(String str) {
        try {
            return bytesToHex(MessageDigest.getInstance("MD5").digest(str.getBytes(SymbolExpUtil.CHARSET_UTF8)));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String bytesToHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static boolean isPadOrFold(Context context) {
        return TBDeviceUtils.isTablet(context) || TBDeviceUtils.isFoldDevice(context);
    }

    public static boolean isFold(Context context) {
        return TBDeviceUtils.isFoldDevice(context);
    }
}
