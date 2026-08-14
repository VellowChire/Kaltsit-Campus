package com.byazt.nqo;

import android.text.TextUtils;
import com.byazt.p505ln.C8832w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.event.MUSEvent;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.byazt.nqo.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 892, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public final class C9208y {

    /* JADX INFO: renamed from: a */
    public static volatile String f40995a;

    /* JADX INFO: renamed from: dt */
    public static final String[] f40996dt = {"android.app", "android.os", "android.view.Choreographer", "android.view.View.perform", "android.view.ViewRootImpl", "androidx.compose", "androidx.activity.compose", "androidx.recyclerview.widget.LinearLayoutManager", "androidx.recyclerview.widget.GridLayoutManager", "androidx.recyclerview.widget.StaggeredGridLayoutManager", "androidx.recyclerview.widget.LinearLayoutManager", "androidx.recyclerview.widget.GridLayoutManager", "androidx.recyclerview.widget.StaggeredGridLayoutManager"};

    /* JADX INFO: renamed from: t */
    public static volatile String f40997t;

    /* JADX INFO: renamed from: vf */
    public static volatile String f40998vf;

    private C9208y() {
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m43432vf(String str) {
        if (str == null) {
            return true;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == 'd') {
            if (str.startsWith("dalvik.")) {
                return true;
            }
        } else if (cCharAt == 'j') {
            if (str.startsWith("java.lang.Thread") || str.startsWith("java.lang.reflect.") || str.startsWith("javax")) {
                return true;
            }
        } else if (cCharAt == 'c') {
            if (str.startsWith("com.android.")) {
                return true;
            }
        } else {
            if (cCharAt != 'a') {
                if (cCharAt != 'k' || (!str.startsWith("kotlin.") && !str.startsWith("kotlinx."))) {
                    break;
                }
                return true;
            }
            int i = 0;
            while (true) {
                String[] strArr = f40996dt;
                if (i >= strArr.length) {
                    break;
                }
                if (str.startsWith(strArr[i])) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private static String m43423vf(int i) {
        if (i == 1) {
            return f40998vf;
        }
        if (i == 2) {
            return f40995a;
        }
        if (i == 3) {
            return f40997t;
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    private static void m43429vf(int i, String str) {
        if (i == 1) {
            f40998vf = str;
        } else if (i == 2) {
            f40995a = str;
        } else {
            if (i != 3) {
                return;
            }
            f40997t = str;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m43424vf(int i, String str, int i2) {
        String strM43423vf = m43423vf(i);
        if (!TextUtils.isEmpty(strM43423vf)) {
            return strM43423vf;
        }
        String strM43425vf = m43425vf(str, i2);
        m43429vf(i, strM43425vf);
        return strM43425vf;
    }

    /* JADX INFO: renamed from: a */
    private static String m43422a() {
        return m43424vf(1, C9208y.class.getName(), 2);
    }

    /* JADX INFO: renamed from: vf */
    private static String m43425vf(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length < 2) {
            return "";
        }
        if (strArrSplit.length < i || !"com".equals(strArrSplit[0])) {
            i = Math.min(i, strArrSplit.length - 1);
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append('.');
            }
            sb.append(strArrSplit[i2]);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m43433vf(String str, String str2) {
        int length;
        int length2;
        if (TextUtils.isEmpty(str2) || (length = str.length()) < (length2 = str2.length()) || str.charAt(0) != str2.charAt(0)) {
            return false;
        }
        if (length2 <= 1 || length <= 1 || str.charAt(1) == str2.charAt(1)) {
            return str.startsWith(str2);
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43430vf(float f, String str) {
        if (f <= 0.0f) {
            return false;
        }
        if (f >= 1.0f) {
            return true;
        }
        return ((str != null ? str.hashCode() : (int) System.nanoTime()) & Integer.MAX_VALUE) % 1000000 < ((int) (f * 1000000.0f));
    }

    /* JADX INFO: renamed from: vf */
    public static StackTraceElement[] m43434vf() {
        return Thread.currentThread().getStackTrace();
    }

    /* JADX INFO: renamed from: vf */
    public static JSONArray m43427vf(StackTraceElement[] stackTraceElementArr, int i) {
        return m43428vf(stackTraceElementArr, i, false, true);
    }

    /* JADX INFO: renamed from: vf */
    public static String m43426vf(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        return C8832w.m41168a(jSONArray.toString());
    }

    /* JADX INFO: renamed from: vf */
    private static JSONArray m43428vf(StackTraceElement[] stackTraceElementArr, int i, boolean z, boolean z2) {
        String className;
        StringBuilder sb;
        JSONArray jSONArray = new JSONArray();
        if (i > 0 && stackTraceElementArr != null && stackTraceElementArr.length != 0) {
            String strM43422a = m43422a();
            boolean z3 = !TextUtils.isEmpty(strM43422a);
            int i2 = 0;
            for (int i3 = 0; i3 < stackTraceElementArr.length && i2 < i; i3++) {
                StackTraceElement stackTraceElement = stackTraceElementArr[i3];
                if (stackTraceElement != null && (className = stackTraceElement.getClassName()) != null && className.length() != 0 && !m43432vf(className) && ((!z3 || !m43433vf(className, strM43422a) || m43431vf(stackTraceElement)) && !m43433vf(className, "com.byazt"))) {
                    if (z) {
                        String fileName = stackTraceElement.getFileName();
                        int lineNumber = stackTraceElement.getLineNumber();
                        sb = new StringBuilder(className.length() + 24);
                        sb.append(className);
                        sb.append('.');
                        sb.append(stackTraceElement.getMethodName());
                        sb.append(DinamicTokenizer.TokenLPR);
                        if (fileName != null) {
                            sb.append(fileName);
                        }
                        sb.append(':');
                        sb.append(lineNumber);
                        sb.append(DinamicTokenizer.TokenRPR);
                    } else {
                        sb = new StringBuilder(className.length() + 8);
                        sb.append(className);
                        sb.append('.');
                        sb.append(stackTraceElement.getMethodName());
                    }
                    jSONArray.put(sb.toString());
                    i2++;
                }
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m43431vf(StackTraceElement stackTraceElement) {
        if (stackTraceElement == null) {
            return false;
        }
        String methodName = stackTraceElement.getMethodName();
        if (TextUtils.isEmpty(methodName)) {
            return false;
        }
        return methodName.startsWith(MUSEvent.ON_LOAD) ? methodName.endsWith("Ad") || "loadStream".equals(methodName) : "showRewardVideoAd".equals(methodName) || "showFullScreenVideoAd".equals(methodName) || "showSplashView".equals(methodName) || "getAdView".equals(methodName) || "getExpressAdView".equals(methodName) || "getSplashView".equals(methodName) || "getSplashCardView".equals(methodName);
    }
}
