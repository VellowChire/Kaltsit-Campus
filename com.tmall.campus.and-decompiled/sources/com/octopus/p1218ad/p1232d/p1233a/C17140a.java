package com.octopus.p1218ad.p1232d.p1233a;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.p1232d.p1233a.p1255b.C17160k;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: renamed from: com.octopus.ad.d.a.a */
/* JADX INFO: compiled from: DeviceID.java */
/* JADX INFO: loaded from: classes6.dex */
public final class C17140a implements InterfaceC17166c {

    /* JADX INFO: renamed from: a */
    private static boolean f62998a = true;

    /* JADX INFO: renamed from: b */
    private static String f62999b = "";

    /* JADX INFO: renamed from: c */
    private Application f63000c;

    /* JADX INFO: renamed from: d */
    private String f63001d;

    /* JADX INFO: renamed from: e */
    private String f63002e;

    /* JADX INFO: renamed from: com.octopus.ad.d.a.a$a */
    /* JADX INFO: compiled from: DeviceID.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        static final C17140a f63003a = new C17140a();
    }

    /* JADX INFO: renamed from: a */
    public static void m74318a(Application application) {
        if (application == null) {
            return;
        }
        C17140a c17140a = a.f63003a;
        c17140a.f63000c = application;
        m74319a(application, c17140a);
    }

    /* JADX INFO: renamed from: a */
    public static String m74316a() {
        String str = a.f63003a.f63002e;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: a */
    public static void m74319a(Context context, InterfaceC17166c interfaceC17166c) {
        try {
            C17160k.m74397a(context).mo74392a(interfaceC17166c);
        } catch (Throwable th) {
            C17169f.m74406a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m74317a(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            C17169f.m74406a("IMEI/MEID not allowed on Android 10+");
            return "";
        }
        if (context == null) {
            return "";
        }
        if (context.checkSelfPermission("android.permission.READ_PHONE_STATE") != 0) {
            C17169f.m74406a("android.permission.READ_PHONE_STATE not granted");
            return "";
        }
        return m74326d(context);
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    /* JADX INFO: renamed from: d */
    private static String m74326d(Context context) {
        return "";
    }

    @SuppressLint({"HardwareIds"})
    /* JADX INFO: renamed from: b */
    public static String m74322b(Context context) {
        if (f62998a) {
            f62998a = false;
            if (Octopus.getCustomController() == null || Octopus.getCustomController().isCanUsePhoneState()) {
                String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                f62999b = string;
                if (string == null) {
                    f62999b = "";
                }
            }
        }
        return f62999b;
    }

    /* JADX INFO: renamed from: b */
    public static String m74321b() {
        StringBuilder sb = new StringBuilder();
        sb.append(Build.BOARD.length() % 10);
        sb.append(Arrays.deepToString(Build.SUPPORTED_ABIS).length() % 10);
        sb.append(Build.DEVICE.length() % 10);
        sb.append(Build.DISPLAY.length() % 10);
        sb.append(Build.HOST.length() % 10);
        sb.append(Build.ID.length() % 10);
        sb.append(Build.MANUFACTURER.length() % 10);
        sb.append(Build.BRAND.length() % 10);
        sb.append(Build.MODEL.length() % 10);
        sb.append(Build.PRODUCT.length() % 10);
        sb.append(Build.BOOTLOADER.length() % 10);
        sb.append(Build.HARDWARE.length() % 10);
        sb.append(Build.TAGS.length() % 10);
        sb.append(Build.TYPE.length() % 10);
        sb.append(Build.USER.length() % 10);
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m74324c(Context context) {
        String strM74327e = m74327e(context);
        if (TextUtils.isEmpty(strM74327e)) {
            strM74327e = m74328f(context);
        }
        if (TextUtils.isEmpty(strM74327e)) {
            strM74327e = m74330h(context);
        }
        if (!TextUtils.isEmpty(strM74327e)) {
            return strM74327e;
        }
        String string = UUID.randomUUID().toString();
        C17169f.m74406a("Generate uuid by random: " + string);
        m74325c(context, string);
        m74320a(context, string);
        m74323b(context, string);
        return string;
    }

    /* JADX INFO: renamed from: e */
    private static String m74327e(Context context) {
        if (context == null) {
            return "";
        }
        String string = Settings.System.getString(context.getContentResolver(), "GUID_uuid");
        C17169f.m74406a("Get uuid from system settings: " + string);
        return string;
    }

    /* JADX INFO: renamed from: a */
    private static void m74320a(Context context, String str) {
        if (context == null) {
            return;
        }
        if (Settings.System.canWrite(context)) {
            try {
                Settings.System.putString(context.getContentResolver(), "GUID_uuid", str);
                C17169f.m74406a("Save uuid to system settings: " + str);
                return;
            } catch (Exception e) {
                C17169f.m74406a(e);
                return;
            }
        }
        C17169f.m74406a("android.permission.WRITE_SETTINGS not granted");
    }

    /* JADX INFO: renamed from: f */
    private static String m74328f(Context context) {
        String line = "";
        if (context == null) {
            return "";
        }
        File fileM74329g = m74329g(context);
        if (fileM74329g != null) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(fileM74329g));
                try {
                    line = bufferedReader.readLine();
                    bufferedReader.close();
                } finally {
                }
            } catch (Exception e) {
                C17169f.m74406a(e);
            }
        }
        C17169f.m74406a("Get uuid from external storage: " + line);
        return line;
    }

    /* JADX INFO: renamed from: b */
    private static void m74323b(Context context, String str) {
        if (context == null) {
            return;
        }
        File fileM74329g = m74329g(context);
        if (fileM74329g == null) {
            C17169f.m74406a("UUID file in external storage is null");
            return;
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileM74329g));
            try {
                if (!fileM74329g.exists()) {
                    fileM74329g.createNewFile();
                }
                bufferedWriter.write(str);
                bufferedWriter.flush();
                C17169f.m74406a("Save uuid to external storage: " + str);
                bufferedWriter.close();
            } finally {
            }
        } catch (Exception e) {
            C17169f.m74406a(e);
        }
    }

    /* JADX INFO: renamed from: g */
    private static File m74329g(Context context) {
        if (Build.VERSION.SDK_INT < 30 && context != null && context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0 && "mounted".equals(Environment.getExternalStorageState())) {
            return new File(Environment.getExternalStorageDirectory(), "Android/.GUID_uuid");
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static void m74325c(Context context, String str) {
        if (context == null) {
            return;
        }
        context.getSharedPreferences("GUID", 0).edit().putString(AlipayConstant.SSO_ALIPAY_UUID_KEY, str).apply();
        C17169f.m74406a("Save uuid to shared preferences: " + str);
    }

    /* JADX INFO: renamed from: h */
    private static String m74330h(Context context) {
        if (context == null) {
            return "";
        }
        String string = context.getSharedPreferences("GUID", 0).getString(AlipayConstant.SSO_ALIPAY_UUID_KEY, "");
        C17169f.m74406a("Get uuid from shared preferences: " + string);
        return string;
    }

    private C17140a() {
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c
    /* JADX INFO: renamed from: a */
    public void mo74332a(String str) {
        if (TextUtils.isEmpty(str)) {
            mo74331a(new C17168e("OAID is empty"));
            return;
        }
        this.f63001d = str;
        this.f63002e = str;
        C17169f.m74406a("Client id is OAID: " + this.f63001d);
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c
    /* JADX INFO: renamed from: a */
    public void mo74331a(Exception exc) {
        C17169f.m74406a("onOAIDGetError: " + exc.getMessage());
        String strM74322b = m74322b(this.f63000c);
        if (!TextUtils.isEmpty(strM74322b)) {
            this.f63001d = strM74322b;
            C17169f.m74406a("Client id is AndroidID: " + this.f63001d);
            return;
        }
        String strM74317a = m74317a((Context) this.f63000c);
        if (!TextUtils.isEmpty(strM74317a)) {
            this.f63001d = strM74317a;
            C17169f.m74406a("Client id is IMEI/MEID: " + this.f63001d);
            return;
        }
        String strM74321b = m74321b();
        if (!TextUtils.isEmpty(strM74321b)) {
            this.f63001d = strM74321b;
            C17169f.m74406a("Client id is PseudoID: " + this.f63001d);
            return;
        }
        this.f63001d = m74324c(this.f63000c);
        C17169f.m74406a("Client id is GUID: " + this.f63001d);
    }
}
