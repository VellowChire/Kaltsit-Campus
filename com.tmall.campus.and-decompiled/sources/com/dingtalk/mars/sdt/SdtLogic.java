package com.dingtalk.mars.sdt;

import com.dingtalk.mars.Mars;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class SdtLogic {
    public static final String TAG = "bifrost.SdtLogic";
    private static ICallBack callBack;

    public interface ICallBack {
        void reportSignalDetectResults(String str);
    }

    public static native int RequestSdtCheck(String str);

    private static native ArrayList<String> getLoadLibraries();

    public static native void setHttpNetcheckCGI(String str);

    public static void checkLibrary() {
        ArrayList<String> loadLibraries;
        try {
            loadLibraries = getLoadLibraries();
        } catch (Throwable unused) {
            Mars.loadDefaultMarsLibrary();
            loadLibraries = null;
        }
        Mars.checkLoadedModules(loadLibraries, TAG);
    }

    public static void setCallBack(ICallBack iCallBack) {
        callBack = iCallBack;
    }

    public static void reportSignalDetectResults(String str) {
        ICallBack iCallBack = callBack;
        if (iCallBack == null) {
            return;
        }
        iCallBack.reportSignalDetectResults(str);
    }
}
