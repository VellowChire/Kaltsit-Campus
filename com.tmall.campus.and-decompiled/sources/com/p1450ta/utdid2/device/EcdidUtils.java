package com.p1450ta.utdid2.device;

import com.p1450ta.audid.Variables;
import com.p1450ta.audid.upload.UtdidKeyFile;
import com.p1450ta.audid.utils.FileUtils;
import com.p1450ta.audid.utils.UtdidLogger;
import com.taobao.android.weex_framework.event.MUSEvent;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
class EcdidUtils {
    public static String readUtdidFromEcdid() {
        String ecdidUtdidFile = readEcdidUtdidFile();
        if (UTUtdid.isValidUtdid(ecdidUtdidFile)) {
            return ecdidUtdidFile;
        }
        sendMessage1();
        return readEcdidUtdidFile();
    }

    private static String readEcdidUtdidFile() throws Throwable {
        String ecdidUtdidPath = UtdidKeyFile.getEcdidUtdidPath();
        UtdidLogger.m78451sd("", "readEcdidUtdidFile path", ecdidUtdidPath);
        String file = FileUtils.readFile(ecdidUtdidPath);
        UtdidLogger.m78449d("", "readEcdidUtdidFile", file);
        return file;
    }

    public static void writeEcdidUtdidFile(String str) {
        String ecdidUtdidPath = UtdidKeyFile.getEcdidUtdidPath();
        UtdidLogger.m78449d("", "writeEcdidUtdidFile", str);
        UtdidLogger.m78451sd("", "writeEcdidUtdidFile path", ecdidUtdidPath);
        FileUtils.saveFile(ecdidUtdidPath, str);
        sendMessage2();
    }

    public static void sendMessage1() {
        sendMessage(0);
        sendMessage(1);
    }

    public static void sendMessage2() {
        sendMessage(0);
        sendMessage(2);
    }

    private static String sendMessage(int i) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
        } catch (Throwable th) {
            UtdidLogger.m78452se("", th, new Object[0]);
        }
        if (i == 0) {
            str = (String) play(0, 2, 72634, Variables.getInstance().getContext());
        } else {
            if (i != 1) {
                if (i == 2) {
                    str = (String) play(0, 2, 4636617, null);
                }
                str = "";
                UtdidLogger.m78449d("", "sendMessage", Integer.valueOf(i), "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                return str;
            }
            str = (String) play(0, 2, 61501799, 130502);
        }
        UtdidLogger.m78449d("", "sendMessage", Integer.valueOf(i), "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return str;
    }

    private static Object play(int i, int i2, int i3, Object obj) {
        Object[] objArr = {Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), obj};
        Class cls = Integer.TYPE;
        return invokeStaticMethodByClassName("com.alibaba.one.android.sdk.OneMain", MUSEvent.ON_PLAY, objArr, cls, cls, cls, Object.class);
    }

    private static Object invokeStaticMethodByClassName(String str, String str2, Object[] objArr, Class... clsArr) {
        try {
            return invokeStaticMethod(Class.forName(str), str2, objArr, clsArr);
        } catch (ClassNotFoundException e) {
            UtdidLogger.m78452se("", e, new Object[0]);
            return null;
        }
    }

    private static Object invokeStaticMethod(Class cls, String str, Object[] objArr, Class... clsArr) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, objArr);
        } catch (Throwable unused) {
            return null;
        }
    }
}
