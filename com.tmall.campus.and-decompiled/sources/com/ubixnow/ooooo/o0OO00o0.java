package com.ubixnow.ooooo;

import android.util.Log;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: SpHelper.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0OO00o0 {
    private static final String OooO00o = "SpHelper";
    private static boolean OooO0O0 = false;
    private static String OooO0OO = "android.app.QueuedWork";
    private static String OooO0Oo = "sPendingWorkFinishers";
    private static ConcurrentLinkedQueue<Runnable> OooO0o0;

    public static void OooO00o(String str) {
        if (!OooO0O0) {
            OooO00o();
            OooO0O0 = true;
        }
        Log.d(OooO00o, "beforeSpBlock " + str);
        ConcurrentLinkedQueue<Runnable> concurrentLinkedQueue = OooO0o0;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
    }

    private static void OooO00o() {
        Log.d(OooO00o, "getPendingWorkFinishers");
        try {
            Field declaredField = Class.forName(OooO0OO).getDeclaredField(OooO0Oo);
            declaredField.setAccessible(true);
            OooO0o0 = (ConcurrentLinkedQueue) declaredField.get(null);
            Log.d(OooO00o, "getPendingWorkFinishers success");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
