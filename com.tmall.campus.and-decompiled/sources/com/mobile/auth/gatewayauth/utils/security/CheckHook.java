package com.mobile.auth.gatewayauth.utils.security;

import android.os.Process;
import com.kuaishou.weapon.p887p0.C12910an;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.annotations.SafeProtector;
import com.mobile.auth.gatewayauth.utils.O0000Oo;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashSet;

/* JADX INFO: loaded from: classes5.dex */
public class CheckHook {
    private static int O000000o = -1;
    private static int O00000Oo = -1;

    @SafeProtector
    public static synchronized boolean isHookByJar() {
        try {
            if (O00000Oo == -1) {
                O00000Oo = 0;
                try {
                    HashSet<String> hashSet = new HashSet();
                    BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/maps"));
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.endsWith(".so") || line.endsWith(".jar")) {
                            hashSet.add(line.substring(line.lastIndexOf(TextNode.PADDING_TEXT) + 1));
                        }
                    }
                    for (String str : hashSet) {
                        if (str.contains("XposedBridge.jar")) {
                            O0000Oo.O00000o0("HookDetection, Xposed JAR found: " + str);
                            O00000Oo = 1;
                        }
                        if (str.contains("Xposed") || str.contains("xposed") || str.contains("xposed_art")) {
                            O0000Oo.O00000o0("HookDetection, Xposed JAR found: " + str);
                            O00000Oo = 1;
                        }
                    }
                    bufferedReader.close();
                } catch (Exception e) {
                    O0000Oo.O00000o0("HookDetection" + e.toString());
                }
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
        return O00000Oo == 1;
    }

    @SafeProtector
    public static synchronized boolean isHookByStack() {
        try {
            if (O000000o == -1) {
                try {
                    O000000o = 0;
                    throw new Exception("blah");
                } catch (Exception e) {
                    int i = 0;
                    for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                        if ("com.android.internal.os.ZygoteInit".equals(stackTraceElement.getClassName()) && (i = i + 1) == 2) {
                            O0000Oo.O00000o0("HookDetection, Substrate is active on the device.");
                            O000000o = 1;
                        }
                        if (C12910an.f54221b.equals(stackTraceElement.getClassName()) && "main".equals(stackTraceElement.getMethodName())) {
                            O0000Oo.O00000o0("HookDetection, Xposed is active on the device.");
                            O000000o = 1;
                        }
                        if (C12910an.f54221b.equals(stackTraceElement.getClassName()) && "handleHookedMethod".equals(stackTraceElement.getMethodName())) {
                            O0000Oo.O00000o0("HookDetection, A method on the stack trace has been hooked using Xposed.");
                            O000000o = 1;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
        return O000000o == 1;
    }
}
