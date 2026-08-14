package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.kuaishou.weapon.p887p0.C12910an;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.crash.utils.C15326h;
import com.kwad.sdk.p1157k.p1158a.AbstractC15374a;
import com.kwad.sdk.p1157k.p1158a.C15377d;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: renamed from: com.kwad.sdk.utils.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C15631s {
    public static C15377d boM;

    /* JADX INFO: renamed from: com.kwad.sdk.utils.s$b */
    public static class b extends AbstractC15374a {
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.s$c */
    public static class c extends AbstractC15374a {
    }

    @WorkerThread
    /* JADX INFO: renamed from: UE */
    public static synchronized C15377d m71416UE() {
        if (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70130FI()) {
            return null;
        }
        C15377d c15377d = boM;
        if (c15377d != null) {
            return c15377d;
        }
        Context applicationContext = ServiceProvider.getContext().getApplicationContext();
        C15377d c15377d2 = new C15377d(applicationContext);
        boolean zMo70166cG = new d().mo70166cG(applicationContext);
        boolean zMo70166cG2 = new e().mo70166cG(applicationContext);
        boolean zMo70166cG3 = new b().mo70166cG(applicationContext);
        boolean zMo70166cG4 = new a().mo70166cG(applicationContext);
        boolean zMo70166cG5 = new c().mo70166cG(applicationContext);
        c15377d2.m70175cl(zMo70166cG);
        c15377d2.m70176cm(zMo70166cG2);
        c15377d2.m70177cn(zMo70166cG3);
        c15377d2.m70178cp(zMo70166cG4);
        c15377d2.m70179cq(zMo70166cG5);
        boM = c15377d2;
        return c15377d2;
    }

    /* JADX INFO: renamed from: g */
    public static String m71417g(String[] strArr) {
        try {
            return C15326h.m69883c(Runtime.getRuntime().exec(strArr).getInputStream());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.s$d */
    public static class d extends AbstractC15374a {
        public d() {
            m71419UF();
        }

        /* JADX INFO: renamed from: UF */
        private void m71419UF() {
            ArrayList arrayList = new ArrayList();
            this.bms = arrayList;
            arrayList.add(new AbstractC15374a(this.enabled) { // from class: com.kwad.sdk.utils.s.d.1
                @Override // com.kwad.sdk.p1157k.p1158a.AbstractC15374a
                /* JADX INFO: renamed from: cH */
                public final boolean mo70167cH(Context context) {
                    return new File("/system/app/Superuser.apk").exists();
                }
            });
            this.bms.add(new AbstractC15374a(this.enabled) { // from class: com.kwad.sdk.utils.s.d.2
                @Override // com.kwad.sdk.p1157k.p1158a.AbstractC15374a
                /* JADX INFO: renamed from: cH */
                public final boolean mo70167cH(Context context) {
                    String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
                    for (int i = 0; i < 5; i++) {
                        if (new File(strArr[i] + C12930bg.f54285y).exists()) {
                            return true;
                        }
                    }
                    return false;
                }
            });
            this.bms.add(new AbstractC15374a(this.enabled) { // from class: com.kwad.sdk.utils.s.d.3
                @Override // com.kwad.sdk.p1157k.p1158a.AbstractC15374a
                /* JADX INFO: renamed from: cH */
                public final boolean mo70167cH(Context context) {
                    return !TextUtils.isEmpty(C15631s.m71417g(new String[]{"/system/xbin/which", C12930bg.f54285y}));
                }
            });
            this.bms.add(new AbstractC15374a(this.enabled) { // from class: com.kwad.sdk.utils.s.d.4
                @Override // com.kwad.sdk.p1157k.p1158a.AbstractC15374a
                /* JADX INFO: renamed from: cH */
                public final boolean mo70167cH(Context context) {
                    Charset charsetForName = Charset.forName("UTF-8");
                    File file = new File("/data/su_test");
                    try {
                        C15637y.m71461a(file, AtomString.ATOM_ok, charsetForName, false);
                        return C15637y.m71457a(file, charsetForName).equals(AtomString.ATOM_ok);
                    } catch (Throwable unused) {
                        return false;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.s$e */
    public static class e extends AbstractC15374a {
        public e() {
            m71420UF();
        }

        /* JADX INFO: renamed from: UF */
        private void m71420UF() {
            ArrayList arrayList = new ArrayList();
            this.bms = arrayList;
            arrayList.add(new AbstractC15374a(this.enabled) { // from class: com.kwad.sdk.utils.s.e.1
                @Override // com.kwad.sdk.p1157k.p1158a.AbstractC15374a
                /* JADX INFO: renamed from: cH */
                public final boolean mo70167cH(Context context) {
                    return C15566au.m71035aw(context, "de.robv.android.xposed.installer") || C15566au.m71035aw(context, "com.saurik.substrate");
                }
            });
            this.bms.add(new AbstractC15374a(this.enabled) { // from class: com.kwad.sdk.utils.s.e.2
                @Override // com.kwad.sdk.p1157k.p1158a.AbstractC15374a
                /* JADX INFO: renamed from: cH */
                public final boolean mo70167cH(Context context) {
                    try {
                        throw new Exception(DXRecyclerLayout.LOAD_MORE_EMPTY);
                    } catch (Exception e) {
                        boolean z = false;
                        int i = 0;
                        for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                            String className = stackTraceElement.getClassName();
                            String methodName = stackTraceElement.getMethodName();
                            if (className.equals("com.android.internal.os.ZygoteInit") && (i = i + 1) == 2) {
                                z = true;
                            }
                            if (className.equals("com.saurik.substrate.MS$2") && methodName.equals("invoked")) {
                                Log.wtf("HookDetection", "A method on the stack trace has been hooked using Substrate.");
                                z = true;
                            }
                            if (className.equals(C12910an.f54221b) && methodName.equals("main")) {
                                z = true;
                            }
                            if (className.equals(C12910an.f54221b) && methodName.equals("handleHookedMethod")) {
                                z = true;
                            }
                        }
                        return z;
                    }
                }
            });
            this.bms.add(new AbstractC15374a(this.enabled) { // from class: com.kwad.sdk.utils.s.e.3
                @Override // com.kwad.sdk.p1157k.p1158a.AbstractC15374a
                /* JADX INFO: renamed from: cH */
                public final boolean mo70167cH(Context context) throws Throwable {
                    FileReader fileReader;
                    HashSet<String> hashSet;
                    BufferedReader bufferedReader;
                    boolean z = false;
                    BufferedReader bufferedReader2 = null;
                    try {
                        hashSet = new HashSet();
                        fileReader = new FileReader("/proc/" + Process.myPid() + "/maps");
                        try {
                            bufferedReader = new BufferedReader(fileReader);
                        } catch (Exception unused) {
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Exception unused2) {
                        fileReader = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileReader = null;
                    }
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.endsWith(".so") || line.endsWith(".jar")) {
                                hashSet.add(line.substring(line.lastIndexOf(TextNode.PADDING_TEXT) + 1));
                            }
                        } catch (Exception unused3) {
                            bufferedReader2 = bufferedReader;
                            C15320b.closeQuietly(bufferedReader2);
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedReader2 = bufferedReader;
                            C15320b.closeQuietly(bufferedReader2);
                            C15320b.closeQuietly(fileReader);
                            throw th;
                        }
                        C15320b.closeQuietly(fileReader);
                        return z;
                    }
                    for (String str : hashSet) {
                        if (str.contains("com.saurik.substrate")) {
                            Log.wtf("HookDetection", "Substrate shared object found: " + str);
                            z = true;
                        }
                        if (str.contains("XposedBridge.jar")) {
                            Log.wtf("HookDetection", "Xposed JAR found: " + str);
                            z = true;
                        }
                    }
                    C15320b.closeQuietly(bufferedReader);
                    C15320b.closeQuietly(fileReader);
                    return z;
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.s$a */
    public static class a extends AbstractC15374a {
        public a() {
            m71418UF();
        }

        /* JADX INFO: renamed from: UF */
        private void m71418UF() {
            ArrayList arrayList = new ArrayList();
            this.bms = arrayList;
            arrayList.add(new AbstractC15374a(this.enabled) { // from class: com.kwad.sdk.utils.s.a.1
                @Override // com.kwad.sdk.p1157k.p1158a.AbstractC15374a
                /* JADX INFO: renamed from: cH */
                public final boolean mo70167cH(Context context) {
                    String str = Build.PRODUCT;
                    int i = (str.contains("sdk") || str.contains("Andy") || str.contains("ttVM_Hdragon") || str.contains("google_sdk") || str.contains("Droid4X") || str.contains("nox") || str.contains("sdk_x86") || str.contains("sdk_google") || str.contains("vbox86p") || str.contains("aries")) ? 1 : 0;
                    String str2 = Build.MANUFACTURER;
                    if (str2.equals("unknown") || str2.equals("Genymotion") || str2.contains("Andy") || str2.contains("MIT") || str2.contains("nox") || str2.contains("TiantianVM")) {
                        i++;
                    }
                    String str3 = Build.BRAND;
                    if (str3.equals("generic") || str3.equals("generic_x86") || str3.equals("TTVM") || str3.contains("Andy")) {
                        i++;
                    }
                    String str4 = Build.DEVICE;
                    if (str4.contains("generic") || str4.contains("generic_x86") || str4.contains("Andy") || str4.contains("ttVM_Hdragon") || str4.contains("Droid4X") || str4.contains("nox") || str4.contains("generic_x86_64") || str4.contains("vbox86p") || str4.contains("aries")) {
                        i++;
                    }
                    String str5 = Build.MODEL;
                    if (str5.equals("sdk") || str5.contains("Emulator") || str5.equals("google_sdk") || str5.contains("Droid4X") || str5.contains("TiantianVM") || str5.contains("Andy") || str5.equals("Android SDK built for x86_64") || str5.equals("Android SDK built for x86")) {
                        i++;
                    }
                    String str6 = Build.HARDWARE;
                    if (str6.equals("goldfish") || str6.equals("vbox86") || str6.contains("nox") || str6.contains("ttVM_x86")) {
                        i++;
                    }
                    String str7 = Build.FINGERPRINT;
                    if (str7.contains("generic/sdk/generic") || str7.contains("generic_x86/sdk_x86/generic_x86") || str7.contains("Andy") || str7.contains("ttVM_Hdragon") || str7.contains("generic_x86_64") || str7.contains("generic/google_sdk/generic") || str7.contains("vbox86p") || str7.contains("generic/vbox86p/vbox86p")) {
                        i++;
                    }
                    try {
                        if (!C15579be.useStoragePermissionDisable()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(Environment.getExternalStorageDirectory().toString());
                            char c = File.separatorChar;
                            sb.append(c);
                            sb.append("windows");
                            sb.append(c);
                            sb.append("BstSharedFolder");
                            if (new File(sb.toString()).exists()) {
                                i += 10;
                            }
                        }
                    } catch (Exception unused) {
                    }
                    return i > 3;
                }
            });
            this.bms.add(new AbstractC15374a(this.enabled) { // from class: com.kwad.sdk.utils.s.a.2
                @Override // com.kwad.sdk.p1157k.p1158a.AbstractC15374a
                /* JADX INFO: renamed from: cH */
                public final boolean mo70167cH(Context context) {
                    return "1".equals(C15593bs.get("ro.kernel.qemu"));
                }
            });
        }
    }
}
