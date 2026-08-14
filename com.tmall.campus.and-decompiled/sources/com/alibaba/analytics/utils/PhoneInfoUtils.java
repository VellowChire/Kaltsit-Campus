package com.alibaba.analytics.utils;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.UnsupportedEncodingException;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class PhoneInfoUtils {
    public static final Random s_random = new Random();
    public static String mSystemImei = "";
    public static String mSystemImsi = "";

    public static final String getUniqueID() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        Random random = s_random;
        int iNextInt = random.nextInt();
        int iNextInt2 = random.nextInt();
        byte[] bytes = IntUtils.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = IntUtils.getBytes(iNanoTime);
        byte[] bytes3 = IntUtils.getBytes(iNextInt);
        byte[] bytes4 = IntUtils.getBytes(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, 4);
        System.arraycopy(bytes2, 0, bArr, 4, 4);
        System.arraycopy(bytes3, 0, bArr, 8, 4);
        System.arraycopy(bytes4, 0, bArr, 12, 4);
        return Base64.encodeToString(bArr, 2);
    }

    public static String getImei(Context context) {
        String imeiBySystem;
        if (context != null) {
            try {
                String string = context.getSharedPreferences("UTCommon", 0).getString("_ie", "");
                if (!StringUtils.isEmpty(string)) {
                    String str = new String(Base64.decode(string.getBytes(), 2), "UTF-8");
                    if (!StringUtils.isEmpty(str)) {
                        return str;
                    }
                }
            } catch (Exception unused) {
            }
            imeiBySystem = getImeiBySystem(context);
        } else {
            imeiBySystem = null;
        }
        if (StringUtils.isEmpty(imeiBySystem)) {
            imeiBySystem = getUniqueID();
        }
        if (context != null) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
                editorEdit.putString("_ie", new String(Base64.encode(imeiBySystem.getBytes("UTF-8"), 2)));
                editorEdit.commit();
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        return imeiBySystem;
    }

    public static String getImsi(Context context) {
        String imsiBySystem;
        if (context != null) {
            try {
                String string = context.getSharedPreferences("UTCommon", 0).getString("_is", "");
                if (!StringUtils.isEmpty(string)) {
                    String str = new String(Base64.decode(string.getBytes(), 2), "UTF-8");
                    if (!StringUtils.isEmpty(str)) {
                        return str;
                    }
                }
            } catch (Exception unused) {
            }
            imsiBySystem = getImsiBySystem(context);
        } else {
            imsiBySystem = null;
        }
        if (StringUtils.isEmpty(imsiBySystem)) {
            imsiBySystem = getUniqueID();
        }
        if (context != null) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
                editorEdit.putString("_is", new String(Base64.encode(imsiBySystem.getBytes("UTF-8"), 2)));
                editorEdit.commit();
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        return imsiBySystem;
    }

    public static synchronized String getImeiBySystem(Context context) {
        return mSystemImei;
    }

    public static synchronized String getImsiBySystem(Context context) {
        return mSystemImsi;
    }
}
