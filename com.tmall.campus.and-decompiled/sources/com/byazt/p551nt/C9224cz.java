package com.byazt.p551nt;

import android.text.TextUtils;
import com.byazt.p420hs.C8155a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p622rc.C9711fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.byazt.nt.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C9224cz {

    /* JADX INFO: renamed from: vf */
    public static final HashSet f41021vf = new HashSet(Arrays.asList("dalvik.system.VMStack.getThreadStackTrace", "java.lang.Thread.getStackTrace"));

    /* JADX INFO: renamed from: vf */
    public static String m43495vf() {
        StackTraceElement[] stackTrace;
        try {
            stackTrace = Thread.currentThread().getStackTrace();
        } catch (Throwable unused) {
            stackTrace = null;
        }
        if (stackTrace == null || stackTrace.length == 0) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (stackTraceElement != null) {
                    if (f41021vf.contains(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName())) {
                        continue;
                    } else {
                        String className = stackTraceElement.getClassName();
                        if (className != null && className.startsWith("android.app")) {
                            break;
                        }
                        jSONArray.put(stackTraceElement.toString());
                    }
                }
            }
            return jSONArray.toString();
        } catch (OutOfMemoryError e) {
            C8826qa.m41139vf(e);
            return "";
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m43496vf(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : map.keySet()) {
            if (m43500vf(map.get(str))) {
                jSONArray.put(str);
            }
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        try {
            return jSONArray.toString();
        } catch (OutOfMemoryError e) {
            C8826qa.m41139vf(e);
            return "";
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m43500vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m43492a() {
        StackTraceElement[] stackTrace;
        Map<String, List<String>> mapM41463bp;
        try {
            stackTrace = Thread.currentThread().getStackTrace();
        } catch (Throwable unused) {
            stackTrace = null;
        }
        if (stackTrace != null && stackTrace.length != 0 && (mapM41463bp = C8155a.m36855a().m41463bp()) != null && !mapM41463bp.isEmpty()) {
            for (String str : mapM41463bp.keySet()) {
                if (m43501vf(mapM41463bp.get(str), stackTrace)) {
                    return str;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m43501vf(List<String> list, StackTraceElement[] stackTraceElementArr) {
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    if (list.get(i) != null) {
                        try {
                            if (stackTraceElement.toString().contains(list.get(i))) {
                                return true;
                            }
                        } catch (OutOfMemoryError e) {
                            C8826qa.m41139vf(e);
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43499vf(AbstractC10288t abstractC10288t) {
        if (abstractC10288t == null || !abstractC10288t.isCustomAd()) {
            return false;
        }
        return m43493dt();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43498vf(C9711fo c9711fo) {
        if (c9711fo == null || !c9711fo.m46685f()) {
            return false;
        }
        return m43493dt();
    }

    /* JADX INFO: renamed from: dt */
    private static boolean m43493dt() {
        Map<String, List<String>> mapM41463bp = C8155a.m36855a().m41463bp();
        if (mapM41463bp == null || mapM41463bp.size() == 0) {
            return false;
        }
        return m43497vf(C8155a.m36855a().m41500oi());
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m43497vf(double d) {
        return d > 0.0d && Math.random() <= d;
    }

    /* JADX INFO: renamed from: t */
    public static double m43494t() {
        return C8155a.m36855a().m41500oi();
    }
}
