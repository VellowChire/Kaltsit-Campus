package com.ubixnow.ooooo;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ubixnow.utils.BaseUtils;

/* JADX INFO: compiled from: SPUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO00OOOo {
    private static final String OooO00o = BaseUtils.getContext().getPackageName() + "_mdnow_sdk";
    public static final String OooO0O0 = "oaid";
    public static final String OooO0OO = "aid";
    public static final String OooO0Oo = "oaid_save_time";
    public static final String OooO0o = "client_id";
    public static final String OooO0o0 = "aid_save_time";

    /* JADX INFO: compiled from: SPUtils.java */
    public static class OooO implements Runnable {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ Boolean OooO0O0;

        public OooO(String str, Boolean bool) {
            this.OooO00o = str;
            this.OooO0O0 = bool;
        }

        @Override // java.lang.Runnable
        public void run() {
            o00OOO0 o00ooo0 = new o00OOO0();
            o00ooo0.OooO00o = this.OooO00o;
            o00ooo0.OooO0O0 = this.OooO0O0 + "";
            o00OO.OooO00o().OooO00o(o00ooo0);
        }
    }

    /* JADX INFO: compiled from: SPUtils.java */
    public static class OooO00o implements Runnable {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ String OooO0O0;

        public OooO00o(String str, String str2) {
            this.OooO00o = str;
            this.OooO0O0 = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            o00OOO0 o00ooo0 = new o00OOO0();
            o00ooo0.OooO00o = this.OooO00o;
            o00ooo0.OooO0O0 = this.OooO0O0;
            o00OO.OooO00o().OooO00o(o00ooo0);
        }
    }

    /* JADX INFO: compiled from: SPUtils.java */
    public static class OooO0O0 implements Runnable {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ float OooO0O0;

        public OooO0O0(String str, float f) {
            this.OooO00o = str;
            this.OooO0O0 = f;
        }

        @Override // java.lang.Runnable
        public void run() {
            o00OOO0 o00ooo0 = new o00OOO0();
            o00ooo0.OooO00o = this.OooO00o;
            o00ooo0.OooO0O0 = this.OooO0O0 + "";
            o00OO.OooO00o().OooO00o(o00ooo0);
        }
    }

    /* JADX INFO: compiled from: SPUtils.java */
    public static class OooO0OO implements Runnable {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ int OooO0O0;

        public OooO0OO(String str, int i) {
            this.OooO00o = str;
            this.OooO0O0 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            o00OOO0 o00ooo0 = new o00OOO0();
            o00ooo0.OooO00o = this.OooO00o;
            o00ooo0.OooO0O0 = this.OooO0O0 + "";
            o00OO.OooO00o().OooO00o(o00ooo0);
        }
    }

    /* JADX INFO: compiled from: SPUtils.java */
    public static class OooO0o implements Runnable {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ long OooO0O0;

        public OooO0o(String str, long j) {
            this.OooO00o = str;
            this.OooO0O0 = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            o00OOO0 o00ooo0 = new o00OOO0();
            o00ooo0.OooO00o = this.OooO00o;
            o00ooo0.OooO0O0 = this.OooO0O0 + "";
            o00OO.OooO00o().OooO00o(o00ooo0);
        }
    }

    public static int OooO00o(String str, int i) {
        String strOooO00o = o00OO.OooO00o().OooO00o(str);
        if (TextUtils.isEmpty(strOooO00o)) {
            return i;
        }
        try {
            return Integer.parseInt(strOooO00o);
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        }
    }

    public static float OooO0O0(String str) {
        String strOooO00o = o00OO.OooO00o().OooO00o(str);
        if (TextUtils.isEmpty(strOooO00o)) {
            return 0.0f;
        }
        try {
            return Float.parseFloat(strOooO00o);
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0f;
        }
    }

    public static int OooO0OO(String str) {
        String strOooO00o = o00OO.OooO00o().OooO00o(str);
        if (TextUtils.isEmpty(strOooO00o)) {
            return -1;
        }
        try {
            return Integer.parseInt(strOooO00o);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static long OooO0Oo(String str) {
        String strOooO00o = o00OO.OooO00o().OooO00o(str);
        if (TextUtils.isEmpty(strOooO00o)) {
            return -1L;
        }
        try {
            return Long.parseLong(strOooO00o);
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    public static void OooO0o(String str) {
        SharedPreferences.Editor editorEdit = BaseUtils.getContext().getSharedPreferences(OooO00o, 0).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public static String OooO0o0(String str) {
        String strOooO00o;
        try {
            strOooO00o = o00OO.OooO00o().OooO00o(str);
        } catch (Exception unused) {
            strOooO00o = null;
        }
        return strOooO00o == null ? "" : strOooO00o;
    }

    public static Boolean OooO00o(String str) {
        boolean z;
        String strOooO00o = o00OO.OooO00o().OooO00o(str);
        if (TextUtils.isEmpty(strOooO00o)) {
            return Boolean.FALSE;
        }
        try {
            z = Boolean.parseBoolean(strOooO00o);
        } catch (Exception e) {
            e.printStackTrace();
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static void OooO0O0(String str, int i) {
        C23660u.OooO00o("ubixnow_sp").OooO0OO(new OooO0OO(str, i));
    }

    public static void OooO00o(String str, String str2) {
        C23660u.OooO00o("ubixnow_sp").OooO0OO(new OooO00o(str, str2));
    }

    public static void OooO00o(String str, float f) {
        C23660u.OooO00o("ubixnow_sp").OooO0OO(new OooO0O0(str, f));
    }

    public static void OooO00o(String str, long j) {
        C23660u.OooO00o("ubixnow_sp").OooO0OO(new OooO0o(str, j));
    }

    public static void OooO00o(String str, Boolean bool) {
        C23660u.OooO00o("ubixnow_sp").OooO0OO(new OooO(str, bool));
    }

    public static void OooO00o(String... strArr) {
        o00OO.OooO00o().OooO00o(strArr);
    }
}
