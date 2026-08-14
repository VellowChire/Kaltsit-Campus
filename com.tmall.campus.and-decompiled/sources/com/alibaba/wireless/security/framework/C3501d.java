package com.alibaba.wireless.security.framework;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.framework.utils.C3502a;
import com.alibaba.wireless.security.framework.utils.C3503b;
import com.alibaba.wireless.security.framework.utils.C3506e;
import com.alibaba.wireless.security.framework.utils.FLOG;
import com.alibaba.wireless.security.framework.utils.UserTrackMethodJniBridge;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.initialize.C3510c;
import com.alibaba.wireless.security.open.initialize.ISecurityGuardPlugin;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_ability.modules.WeexZipModule;
import dalvik.system.DexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alibaba.wireless.security.framework.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3501d implements ISGPluginManager {

    /* JADX INFO: renamed from: r */
    private static Boolean f4482r = null;

    /* JADX INFO: renamed from: s */
    private static String[] f4483s = {"armeabi", "armeabi-v7a", "x86", "arm64-v8a", "x86_64"};

    /* JADX INFO: renamed from: t */
    private static String f4484t = null;

    /* JADX INFO: renamed from: u */
    private static volatile boolean f4485u = true;

    /* JADX INFO: renamed from: b */
    private List<Runnable> f4487b;

    /* JADX INFO: renamed from: c */
    private Context f4488c;

    /* JADX INFO: renamed from: a */
    private HandlerThread f4486a = null;

    /* JADX INFO: renamed from: d */
    private final HashMap<String, C3500c> f4489d = new HashMap<>();

    /* JADX INFO: renamed from: e */
    HashMap<Class, Object> f4490e = new HashMap<>();

    /* JADX INFO: renamed from: f */
    private IRouterComponent f4491f = null;

    /* JADX INFO: renamed from: g */
    C3503b f4492g = null;

    /* JADX INFO: renamed from: h */
    private boolean f4493h = true;

    /* JADX INFO: renamed from: i */
    private String f4494i = null;

    /* JADX INFO: renamed from: j */
    private String f4495j = null;

    /* JADX INFO: renamed from: k */
    private C3499b f4496k = null;

    /* JADX INFO: renamed from: l */
    private boolean f4497l = false;

    /* JADX INFO: renamed from: m */
    private boolean f4498m = false;

    /* JADX INFO: renamed from: n */
    private boolean f4499n = false;

    /* JADX INFO: renamed from: o */
    private File f4500o = null;

    /* JADX INFO: renamed from: p */
    private File f4501p = null;

    /* JADX INFO: renamed from: q */
    private File f4502q = null;

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.d$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ File f4503a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f4504b;

        public a(File file, String str) {
            this.f4503a = file;
            this.f4504b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            File filesDir;
            File[] fileArrListFiles;
            File[] fileArrListFiles2;
            try {
                File file = this.f4503a;
                if (file != null && file.isDirectory() && (fileArrListFiles2 = this.f4503a.listFiles()) != null && fileArrListFiles2.length > 0) {
                    for (File file2 : fileArrListFiles2) {
                        if (file2.isDirectory() && file2.getName().startsWith("app_") && !file2.getName().equals(this.f4504b)) {
                            C3501d.this.m2028a(file2);
                        } else if (file2.getName().startsWith("libsg")) {
                            file2.delete();
                        }
                    }
                }
                if (C3501d.this.f4488c == null || (filesDir = C3501d.this.f4488c.getFilesDir()) == null || !filesDir.isDirectory() || (fileArrListFiles = filesDir.listFiles()) == null || fileArrListFiles.length <= 0) {
                    return;
                }
                for (File file3 : fileArrListFiles) {
                    if (file3.getName().startsWith("libsecuritysdk")) {
                        file3.delete();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.d$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f4506a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f4507b;

        public b(String str, String str2) {
            this.f4506a = str;
            this.f4507b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3501d.this.m2048d(this.f4506a, this.f4507b, true);
            } catch (SecException e) {
                FLOG.m2063w("load weak dependency notDelay", e);
            }
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.d$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f4509a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f4510b;

        public c(String str, String str2) {
            this.f4509a = str;
            this.f4510b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3501d.this.m2048d(this.f4509a, this.f4510b, true);
            } catch (SecException e) {
                FLOG.m2063w("load weak dependency", e);
            }
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.d$d */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3501d.this.m2053h();
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.d$e */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f4513a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f4514b;

        public e(String str, int i) {
            this.f4513a = str;
            this.f4514b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3501d.this.m2024a(100048, 199, "Dynamic update rejected", "Arch=" + this.f4513a, "DeployVersion=" + this.f4514b, "", "");
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.d$f */
    public class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f4516a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ File f4517b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ File f4518c;

        public f(String str, File file, File file2) {
            this.f4516a = str;
            this.f4517b = file;
            this.f4518c = file2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3501d.this.m2024a(100179, 4, "updInfo=" + this.f4516a, this.f4517b.getAbsolutePath(), this.f4518c.getAbsolutePath(), "", "");
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.d$g */
    public class g extends Thread {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ File f4520a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, File file) {
            super(str);
            this.f4520a = file;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (this.f4520a.exists()) {
                C3501d.this.m2028a(this.f4520a);
            }
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.d$h */
    public class h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ File f4522a;

        public h(File file) {
            this.f4522a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3501d.this.m2024a(100179, 4, this.f4522a.getAbsolutePath(), "", "", "", "");
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.d$i */
    public class i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ File f4524a;

        public i(File file) {
            this.f4524a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3501d.this.m2024a(100179, 2, this.f4524a.getAbsolutePath(), "", "", "", "");
        }
    }

    /* JADX INFO: renamed from: com.alibaba.wireless.security.framework.d$j */
    public static class j {

        /* JADX INFO: renamed from: a */
        File f4526a;

        /* JADX INFO: renamed from: b */
        File f4527b;

        /* JADX INFO: renamed from: c */
        File f4528c;

        /* JADX INFO: renamed from: d */
        boolean f4529d;

        public j(File file, File file2, File file3, boolean z) {
            this.f4526a = file;
            this.f4527b = file2;
            this.f4528c = file3;
            this.f4529d = z;
        }
    }

    /* JADX INFO: renamed from: a */
    private PackageInfo m2014a(String str, j jVar, String str2) throws SecException {
        PackageInfo packageArchiveInfo;
        try {
            packageArchiveInfo = this.f4488c.getPackageManager().getPackageArchiveInfo(jVar.f4526a.getAbsolutePath(), MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START);
        } catch (Throwable th) {
            String str3 = "" + th;
            String strM2046d = m2046d(jVar.f4526a.getAbsolutePath() + "");
            File file = jVar.f4528c;
            m2024a(100043, 199, "getPackageArchiveInfo failed", str3, strM2046d, file != null ? m2046d(file.getAbsolutePath()) : "", str2);
            if (jVar.f4526a.exists() && !m2050e(jVar.f4526a)) {
                jVar.f4526a.delete();
            }
            packageArchiveInfo = null;
        }
        if (packageArchiveInfo != null) {
            return packageArchiveInfo;
        }
        String str4 = str + "[" + str2 + "]";
        String strM2046d2 = m2046d(jVar.f4526a.getAbsolutePath());
        File file2 = jVar.f4528c;
        m2024a(100043, 199, "packageInfo == null", str4, strM2046d2, file2 != null ? m2046d(file2.getAbsolutePath()) : "", m2054i());
        throw new SecException(199);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x02d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0179 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0251 A[Catch: all -> 0x076e, TRY_ENTER, TryCatch #14 {all -> 0x076e, blocks: (B:52:0x0174, B:60:0x0195, B:81:0x01e8, B:85:0x020f, B:91:0x0264, B:106:0x02d8, B:108:0x02dd, B:90:0x0251), top: B:328:0x0174 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0274  */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22, types: [com.alibaba.wireless.security.framework.d$j] */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v3, types: [com.alibaba.wireless.security.framework.d$j] */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v111 */
    /* JADX WARN: Type inference failed for: r1v112 */
    /* JADX WARN: Type inference failed for: r1v113, types: [int] */
    /* JADX WARN: Type inference failed for: r1v159 */
    /* JADX WARN: Type inference failed for: r1v160 */
    /* JADX WARN: Type inference failed for: r1v161 */
    /* JADX WARN: Type inference failed for: r1v162 */
    /* JADX WARN: Type inference failed for: r1v163 */
    /* JADX WARN: Type inference failed for: r1v164 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v167 */
    /* JADX WARN: Type inference failed for: r41v0, types: [com.alibaba.wireless.security.framework.ISGPluginManager, com.alibaba.wireless.security.framework.d] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C3500c m2015a(String str, j jVar, Context context, String str2) throws SecException {
        String str3;
        j jVar2;
        Throwable th;
        ?? r14;
        Boolean boolValueOf;
        String string;
        String str4;
        String string2;
        String string3;
        String str5;
        boolean z;
        String strOptString;
        String str6;
        ?? r142;
        long j2;
        long j3;
        String str7;
        StringBuilder sb;
        String strM2046d;
        String str8;
        String str9;
        String str10;
        long j4;
        char c2;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        StringBuilder sb2;
        String strM2046d2;
        j jVar3;
        String str16;
        StringBuilder sb3;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        Throwable th2;
        String str23;
        C3500c c3500c;
        SecException secException;
        String str24;
        StringBuilder sb4;
        String strM2046d3;
        C3503b c3503b;
        long j5;
        C3499b c3499b;
        StringBuilder sb5;
        String strM2046d4;
        StringBuilder sb6;
        String strM2046d5;
        String str25 = str;
        String str26 = FLOG.get_currentFuncName();
        long j6 = FLOG.get_currentTime();
        String absolutePath = jVar.f4526a.getAbsolutePath();
        String absolutePath2 = jVar.f4527b.getAbsolutePath();
        Boolean bool = Boolean.FALSE;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(absolutePath2);
        Boolean boolValueOf2 = bool;
        sb7.append(File.separator);
        sb7.append(str25);
        sb7.append("_");
        sb7.append(jVar.f4526a.lastModified() / 1000);
        sb7.append(".pkgInfo");
        C3498a c3498a = new C3498a(sb7.toString());
        ApmMonitorAdapter.jstageStart(str25, "1_0");
        try {
            if (c3498a.m2004b()) {
                try {
                    if (!C3506e.m2092c(this.f4488c)) {
                        try {
                            JSONObject jSONObjectM2002a = c3498a.m2002a();
                            if (jSONObjectM2002a != null) {
                                string = jSONObjectM2002a.getString("version");
                                try {
                                    string2 = jSONObjectM2002a.getString("dependencies");
                                    try {
                                        strOptString = jSONObjectM2002a.optString("keepaliveprocs");
                                        try {
                                            if (strOptString.equals("")) {
                                                strOptString = null;
                                            }
                                            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(jSONObjectM2002a.getString("hasso")));
                                        } catch (JSONException unused) {
                                            str4 = strOptString;
                                            boolValueOf = boolValueOf2;
                                        } catch (Throwable unused2) {
                                            str4 = strOptString;
                                            boolValueOf = boolValueOf2;
                                        }
                                    } catch (JSONException unused3) {
                                        boolValueOf = boolValueOf2;
                                        string = string;
                                        str4 = null;
                                    } catch (Throwable unused4) {
                                        boolValueOf = boolValueOf2;
                                        string = string;
                                        str4 = null;
                                    }
                                } catch (JSONException unused5) {
                                    boolValueOf = boolValueOf2;
                                    str4 = null;
                                    string2 = null;
                                    string3 = null;
                                    str5 = string2;
                                    z = false;
                                    if (z) {
                                    }
                                    ApmMonitorAdapter.jstageEnd(str25, "1_0");
                                    if (str25 != null) {
                                    }
                                    ApmMonitorAdapter.jstageEnd(str25, "1_0");
                                    FLOG.printTimeCost(str25, str26, "getPackageInfo", j6);
                                    j2 = FLOG.get_currentTime();
                                    if (this.f4499n) {
                                        j3 = j2;
                                        FLOG.m2061i("MockTaobaoChannel - keepAliveProcs: " + str4);
                                        StringBuilder sb8 = new StringBuilder();
                                        sb8.append("MockTaobaoChannel - isKeepAliveProcess: ");
                                        sb8.append(this.f4498m ? BQCCameraParam.VALUE_YES : BQCCameraParam.VALUE_NO);
                                        FLOG.m2061i(sb8.toString());
                                        FLOG.m2061i("MockTaobaoChannel - pluginName: " + str25);
                                        str7 = str25 + "(" + str3 + ")";
                                        if (str2.length() == 0) {
                                        }
                                        ?? r143 = "src:";
                                        if (!m2048d(str6, str2.length() == 0 ? str7 : str2 + "->" + str7, false)) {
                                        }
                                        th = th;
                                        r14 = r142;
                                    }
                                    m2025a(r14, str3, str25);
                                    throw th;
                                } catch (Throwable unused6) {
                                    boolValueOf = boolValueOf2;
                                    str4 = null;
                                    string2 = null;
                                    string3 = null;
                                    str5 = string2;
                                    z = false;
                                    if (z) {
                                    }
                                    ApmMonitorAdapter.jstageEnd(str25, "1_0");
                                    if (str25 != null) {
                                    }
                                    ApmMonitorAdapter.jstageEnd(str25, "1_0");
                                    FLOG.printTimeCost(str25, str26, "getPackageInfo", j6);
                                    j2 = FLOG.get_currentTime();
                                    if (this.f4499n) {
                                    }
                                    m2025a(r14, str3, str25);
                                    throw th;
                                }
                                try {
                                    string3 = jSONObjectM2002a.getString("pluginclass");
                                    try {
                                        boolValueOf2 = Boolean.valueOf(jSONObjectM2002a.getBoolean("thirdpartyso"));
                                        str4 = strOptString;
                                        string = string;
                                        str5 = string2;
                                        z = true;
                                    } catch (Throwable unused7) {
                                        str4 = strOptString;
                                        string = string;
                                        str5 = string2;
                                        z = false;
                                    }
                                } catch (JSONException unused8) {
                                    str4 = strOptString;
                                    string = string;
                                    string3 = null;
                                    str5 = string2;
                                    z = false;
                                    if (z) {
                                    }
                                    ApmMonitorAdapter.jstageEnd(str25, "1_0");
                                    if (str25 != null) {
                                    }
                                    ApmMonitorAdapter.jstageEnd(str25, "1_0");
                                    FLOG.printTimeCost(str25, str26, "getPackageInfo", j6);
                                    j2 = FLOG.get_currentTime();
                                    if (this.f4499n) {
                                    }
                                    m2025a(r14, str3, str25);
                                    throw th;
                                } catch (Throwable unused9) {
                                    str4 = strOptString;
                                    string = string;
                                    string3 = null;
                                    str5 = string2;
                                    z = false;
                                    if (z) {
                                    }
                                    ApmMonitorAdapter.jstageEnd(str25, "1_0");
                                    if (str25 != null) {
                                    }
                                    ApmMonitorAdapter.jstageEnd(str25, "1_0");
                                    FLOG.printTimeCost(str25, str26, "getPackageInfo", j6);
                                    j2 = FLOG.get_currentTime();
                                    if (this.f4499n) {
                                    }
                                    m2025a(r14, str3, str25);
                                    throw th;
                                }
                            } else {
                                boolValueOf = boolValueOf2;
                                string = null;
                                str4 = null;
                                z = false;
                                str5 = null;
                                string3 = null;
                            }
                        } catch (JSONException unused10) {
                            boolValueOf = boolValueOf2;
                            string = null;
                        } catch (Throwable unused11) {
                            boolValueOf = boolValueOf2;
                            string = null;
                        }
                        if (z) {
                            str3 = string;
                            str6 = str5;
                        } else {
                            try {
                                PackageInfo packageInfoM2014a = m2014a(str25, jVar, str2);
                                String str27 = packageInfoM2014a.versionName;
                                try {
                                    String string4 = packageInfoM2014a.applicationInfo.metaData.getString("dependencies");
                                    String string5 = packageInfoM2014a.applicationInfo.metaData.getString("keepaliveprocs");
                                    boolValueOf = Boolean.valueOf(packageInfoM2014a.applicationInfo.metaData.getBoolean("hasso", false));
                                    string3 = packageInfoM2014a.applicationInfo.metaData.getString("pluginclass");
                                    Boolean boolValueOf3 = Boolean.valueOf(packageInfoM2014a.applicationInfo.metaData.getBoolean("thirdpartyso", false));
                                    c3498a.f4462c = packageInfoM2014a;
                                    c3498a.m2003a(packageInfoM2014a, str25);
                                    str6 = string4;
                                    str3 = str27;
                                    str4 = string5;
                                    boolValueOf2 = boolValueOf3;
                                } catch (Throwable th3) {
                                    th = th3;
                                    str3 = str25;
                                    r14 = jVar;
                                    str25 = str27;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                str3 = str25;
                                r14 = jVar;
                                str25 = string;
                            }
                        }
                        try {
                            ApmMonitorAdapter.jstageEnd(str25, "1_0");
                            if (str25 != null) {
                                try {
                                    if (str25.equalsIgnoreCase(getMainPluginName())) {
                                        SGApmMonitorManager.getInstance().setMainPluginVersion(str3);
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    r14 = jVar;
                                    String str28 = str3;
                                    str3 = str25;
                                    str25 = str28;
                                }
                            }
                            ApmMonitorAdapter.jstageEnd(str25, "1_0");
                            FLOG.printTimeCost(str25, str26, "getPackageInfo", j6);
                            j2 = FLOG.get_currentTime();
                        } catch (Throwable th6) {
                            th = th6;
                            r142 = jVar;
                            String str29 = str3;
                            str3 = str25;
                            str25 = str29;
                        }
                        if (this.f4499n && str4 != null && getMainPluginName().equals(str25)) {
                            String[] strArrSplit = str4.split(";");
                            String strM2085a = C3506e.m2085a(context);
                            if (strM2085a != null && strArrSplit != null) {
                                j3 = j2;
                                for (String str30 : strArrSplit) {
                                    String strTrim = str30.trim();
                                    if (strTrim.length() != 0 && strM2085a.equals(strTrim)) {
                                        this.f4498m = true;
                                        break;
                                    }
                                }
                            }
                            FLOG.m2061i("MockTaobaoChannel - keepAliveProcs: " + str4);
                            StringBuilder sb82 = new StringBuilder();
                            sb82.append("MockTaobaoChannel - isKeepAliveProcess: ");
                            sb82.append(this.f4498m ? BQCCameraParam.VALUE_YES : BQCCameraParam.VALUE_NO);
                            FLOG.m2061i(sb82.toString());
                            FLOG.m2061i("MockTaobaoChannel - pluginName: " + str25);
                            str7 = str25 + "(" + str3 + ")";
                            if (str2.length() == 0) {
                            }
                            ?? r1432 = "src:";
                            if (!m2048d(str6, str2.length() == 0 ? str7 : str2 + "->" + str7, false)) {
                            }
                            th = th;
                            r14 = r142;
                        } else {
                            j3 = j2;
                            FLOG.m2061i("MockTaobaoChannel - keepAliveProcs: " + str4);
                            StringBuilder sb822 = new StringBuilder();
                            sb822.append("MockTaobaoChannel - isKeepAliveProcess: ");
                            sb822.append(this.f4498m ? BQCCameraParam.VALUE_YES : BQCCameraParam.VALUE_NO);
                            FLOG.m2061i(sb822.toString());
                            FLOG.m2061i("MockTaobaoChannel - pluginName: " + str25);
                            str7 = str25 + "(" + str3 + ")";
                            ?? r14322 = "src:";
                            if (!m2048d(str6, str2.length() == 0 ? str7 : str2 + "->" + str7, false)) {
                                String str31 = str2.length() == 0 ? str7 : str2 + "->" + str7;
                                if (jVar.f4528c != null) {
                                    sb6 = new StringBuilder();
                                    sb6.append("src:");
                                    strM2046d5 = m2046d(jVar.f4528c.getAbsolutePath());
                                } else {
                                    sb6 = new StringBuilder();
                                    sb6.append("zipfile:");
                                    strM2046d5 = m2046d(jVar.f4526a.getAbsolutePath());
                                }
                                sb6.append(strM2046d5);
                                m2024a(100043, 199, "loadRequirements failed", str6, str31, sb6.toString(), "");
                                throw new SecException(199);
                            }
                            try {
                                try {
                                    m2032a(str25, str3);
                                    ApmMonitorAdapter.jstageStart(str25, "1_1");
                                    if (boolValueOf.booleanValue()) {
                                        try {
                                            str9 = "libsg" + str25 + "so-" + str3 + ".so";
                                            str10 = "sg" + str25 + "so-" + str3;
                                            str8 = str3;
                                            j4 = j3;
                                            c2 = 0;
                                            str11 = "1_1";
                                            str12 = "";
                                            str25 = "->";
                                            str13 = absolutePath2;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            str8 = str3;
                                        }
                                        try {
                                            if (!m2033a(absolutePath, absolutePath2, jVar.f4528c, str9, jVar.f4529d)) {
                                                String str32 = str2.length() == 0 ? str7 : str2 + str25 + str7;
                                                if (jVar.f4528c != null) {
                                                    sb2 = new StringBuilder();
                                                    sb2.append("src:");
                                                    strM2046d2 = m2046d(jVar.f4528c.getAbsolutePath());
                                                } else {
                                                    sb2 = new StringBuilder();
                                                    sb2.append("zipfile:");
                                                    strM2046d2 = m2046d(jVar.f4526a.getAbsolutePath());
                                                }
                                                sb2.append(strM2046d2);
                                                m2024a(100043, 107, "", str6, str32, sb2.toString(), "");
                                                throw new SecException(107);
                                            }
                                            str14 = str9;
                                            str15 = str10;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            str3 = str;
                                            th = th;
                                            jVar3 = jVar;
                                            str25 = str8;
                                            r14 = jVar3;
                                            m2025a(r14, str3, str25);
                                            throw th;
                                        }
                                    } else {
                                        c2 = 0;
                                        str12 = "";
                                        str25 = "->";
                                        str8 = str3;
                                        str13 = absolutePath2;
                                        j4 = j3;
                                        str11 = "1_1";
                                        str14 = str12;
                                        str15 = str14;
                                    }
                                    if (string3 == null) {
                                        String str33 = str2.length() == 0 ? str7 : str2 + str25 + str7;
                                        if (jVar.f4528c != null) {
                                            sb5 = new StringBuilder();
                                            sb5.append("src:");
                                            strM2046d4 = m2046d(jVar.f4528c.getAbsolutePath());
                                        } else {
                                            sb5 = new StringBuilder();
                                            sb5.append("zipfile:");
                                            strM2046d4 = m2046d(jVar.f4526a.getAbsolutePath());
                                        }
                                        sb5.append(strM2046d4);
                                        m2024a(100043, 199, "miss pluginclass", str6, str33, sb5.toString(), "");
                                        throw new SecException(199);
                                    }
                                    try {
                                        ApmMonitorAdapter.jstageEnd(str, str11);
                                        String strTrim2 = string3.trim();
                                        String str34 = str14;
                                        String str35 = str15;
                                        FLOG.printTimeCost(str, str26, "extractSoInPlugin", j4);
                                        long j7 = FLOG.get_currentTime();
                                        ApmMonitorAdapter.jstageStart(str, "1_2");
                                        String str36 = str6;
                                        String str37 = str13;
                                        ClassLoader classLoaderM2022a = m2022a(absolutePath, str37, jVar.f4529d);
                                        Class<?> clsM2021a = m2021a(classLoaderM2022a, strTrim2);
                                        FLOG.printTimeCost(str, str26, "createClassLoader", j7);
                                        long j8 = FLOG.get_currentTime();
                                        if (clsM2021a == null) {
                                            try {
                                                FLOG.m2061i("load " + strTrim2 + " failed from plugin ");
                                                String str38 = str2.length() == 0 ? str7 : str2 + str25 + str7;
                                                if (jVar.f4528c != null) {
                                                    try {
                                                        sb3 = new StringBuilder();
                                                        sb3.append("src:");
                                                        sb3.append(m2046d(jVar.f4528c.getAbsolutePath()));
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        str3 = str;
                                                        jVar3 = jVar;
                                                        str25 = str8;
                                                        r14 = jVar3;
                                                        m2025a(r14, str3, str25);
                                                        throw th;
                                                    }
                                                } else {
                                                    sb3 = new StringBuilder();
                                                    sb3.append("zipfile:");
                                                    sb3.append(m2046d(jVar.f4526a.getAbsolutePath()));
                                                }
                                                str16 = str;
                                                try {
                                                    m2024a(100043, 199, "clazz == null", str36, str38, sb3.toString(), strTrim2);
                                                    throw new SecException(199);
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    th = th;
                                                    jVar3 = jVar;
                                                    str3 = str16;
                                                    str25 = str8;
                                                    r14 = jVar3;
                                                    m2025a(r14, str3, str25);
                                                    throw th;
                                                }
                                            } catch (Throwable th11) {
                                                th = th11;
                                                str16 = str;
                                            }
                                        } else {
                                            str3 = str;
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                        } catch (SecException e2) {
                                                            e = e2;
                                                            str17 = str37;
                                                            str18 = str25;
                                                            str19 = "zipfile:";
                                                            str20 = "src:";
                                                            str21 = str7;
                                                            str22 = str34;
                                                        }
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                        str25 = str8;
                                                        r142 = jVar;
                                                        th = th;
                                                        r14 = r142;
                                                        m2025a(r14, str3, str25);
                                                        throw th;
                                                    }
                                                } catch (IllegalAccessException e3) {
                                                    e = e3;
                                                } catch (InstantiationException e4) {
                                                    e = e4;
                                                }
                                                try {
                                                    ISecurityGuardPlugin iSecurityGuardPlugin = (ISecurityGuardPlugin) clsM2021a.newInstance();
                                                    str19 = "zipfile:";
                                                    str20 = "src:";
                                                    str18 = str25;
                                                    str21 = str7;
                                                    str22 = str34;
                                                    str17 = str37;
                                                    try {
                                                        c3500c = new C3500c(absolutePath, this, str, classLoaderM2022a, c3498a, iSecurityGuardPlugin);
                                                        try {
                                                            boolean z2 = this.f4493h;
                                                            if (str3.equalsIgnoreCase(getMainPluginName())) {
                                                                try {
                                                                    ?? r1 = z2;
                                                                    if (this.f4497l) {
                                                                        r1 = (z2 ? 1 : 0) | 2;
                                                                    }
                                                                    String str39 = this.f4494i;
                                                                    ?? r12 = r1;
                                                                    if (str39 != null) {
                                                                        r12 = r1;
                                                                        if (str39.length() > 0) {
                                                                            r12 = (r1 == true ? 1 : 0) | 4;
                                                                        }
                                                                    }
                                                                    ?? r13 = r12;
                                                                    if (C3506e.m2092c(this.f4488c)) {
                                                                        r13 = (r12 == true ? 1 : 0) | 8;
                                                                    }
                                                                    ?? r15 = r13;
                                                                    if (C3506e.m2093d(this.f4488c)) {
                                                                        r15 = (r13 == true ? 1 : 0) | 16;
                                                                    }
                                                                    try {
                                                                        c3499b = this.f4496k;
                                                                    } catch (Throwable unused12) {
                                                                    }
                                                                    String string6 = c3499b != null ? c3499b.m2007a().toString() : str12;
                                                                    Object[] objArr = new Object[4];
                                                                    objArr[c2] = Integer.valueOf((int) r15);
                                                                    objArr[1] = string6;
                                                                    objArr[2] = this.f4501p.getAbsolutePath();
                                                                    objArr[3] = this.f4495j;
                                                                    this.f4491f = iSecurityGuardPlugin.onPluginLoaded(context, null, c3500c, str35, objArr);
                                                                    FLOG.printTimeCost(str3, str26, "onPluginLoaded", j8);
                                                                    j5 = FLOG.get_currentTime();
                                                                } catch (SecException e5) {
                                                                    secException = e5;
                                                                    str25 = str8;
                                                                    File file = new File(str17 + File.separator + str22);
                                                                    if (secException.getErrorCode() != 103) {
                                                                    }
                                                                    th = th;
                                                                    r14 = r142;
                                                                    m2025a(r14, str3, str25);
                                                                    throw th;
                                                                } catch (IllegalAccessException e6) {
                                                                    e = e6;
                                                                    th2 = e;
                                                                    str23 = str12;
                                                                    FLOG.m2063w(str23, th2);
                                                                } catch (InstantiationException e7) {
                                                                    e = e7;
                                                                    th2 = e;
                                                                    str23 = str12;
                                                                    FLOG.m2063w(str23, th2);
                                                                } catch (Throwable th13) {
                                                                    jVar3 = jVar;
                                                                    th = th13;
                                                                }
                                                            } else {
                                                                SGPluginExtras.slot = 0L;
                                                                IRouterComponent iRouterComponent = this.f4491f;
                                                                Object[] objArr2 = new Object[1];
                                                                objArr2[c2] = Integer.valueOf(z2 ? 1 : 0);
                                                                iSecurityGuardPlugin.onPluginLoaded(context, iRouterComponent, c3500c, str35, objArr2);
                                                                j5 = j8;
                                                            }
                                                            ApmMonitorAdapter.jstageEnd(str3, "1_2");
                                                            if (boolValueOf.booleanValue() && !boolValueOf2.booleanValue()) {
                                                                String strM2086a = C3506e.m2086a(classLoaderM2022a, str35);
                                                                ApmMonitorAdapter.jstageStart(str3, "1_3");
                                                                str25 = str8;
                                                                try {
                                                                    this.f4491f.doCommand(10102, str3, str25, strM2086a);
                                                                    ApmMonitorAdapter.jstageEnd(str3, "1_3");
                                                                    FLOG.printTimeCost(str3, str26, "10102", j5);
                                                                } catch (SecException e8) {
                                                                    e = e8;
                                                                    secException = e;
                                                                    File file2 = new File(str17 + File.separator + str22);
                                                                    if (secException.getErrorCode() != 103) {
                                                                    }
                                                                    th = th;
                                                                    r14 = r142;
                                                                    m2025a(r14, str3, str25);
                                                                    throw th;
                                                                } catch (IllegalAccessException e9) {
                                                                    e = e9;
                                                                    th2 = e;
                                                                    str23 = str12;
                                                                    FLOG.m2063w(str23, th2);
                                                                } catch (InstantiationException e10) {
                                                                    e = e10;
                                                                    th2 = e;
                                                                    str23 = str12;
                                                                    FLOG.m2063w(str23, th2);
                                                                }
                                                            }
                                                        } catch (IllegalAccessException e11) {
                                                            e = e11;
                                                        } catch (InstantiationException e12) {
                                                            e = e12;
                                                        }
                                                    } catch (SecException e13) {
                                                        e = e13;
                                                        str25 = str8;
                                                        secException = e;
                                                        File file22 = new File(str17 + File.separator + str22);
                                                        if (secException.getErrorCode() != 103) {
                                                            m2024a(100043, 199, "native exception occurred", secException.toString(), "soName=" + str22 + ", authCode=" + this.f4495j + ", errorCode=" + secException.getErrorCode(), m2046d(jVar.f4526a.getAbsolutePath()), m2046d(file22.getAbsolutePath()));
                                                            throw secException;
                                                        }
                                                        String string7 = secException.toString();
                                                        if (str2.length() == 0) {
                                                            r14322 = jVar;
                                                            str24 = str21;
                                                        } else {
                                                            r14322 = jVar;
                                                            str24 = str2 + str18 + str21;
                                                        }
                                                        if (r14322.f4528c != null) {
                                                            sb4 = new StringBuilder();
                                                            sb4.append(str20);
                                                            strM2046d3 = m2046d(r14322.f4528c.getAbsolutePath());
                                                        } else {
                                                            sb4 = new StringBuilder();
                                                            sb4.append(str19);
                                                            strM2046d3 = m2046d(r14322.f4526a.getAbsolutePath());
                                                        }
                                                        sb4.append(strM2046d3);
                                                        m2024a(100043, 103, "", string7, str24, sb4.toString(), m2046d(file22.getAbsolutePath()));
                                                        try {
                                                            if (!r14322.f4529d) {
                                                                this.f4492g.m2071a();
                                                            }
                                                            if (file22.exists()) {
                                                                file22.delete();
                                                            }
                                                        } catch (Throwable th14) {
                                                            secException = th14;
                                                            if (r14322.f4529d) {
                                                                throw secException;
                                                            }
                                                            c3503b = this.f4492g;
                                                        }
                                                        if (r14322.f4529d) {
                                                            throw secException;
                                                        }
                                                        c3503b = this.f4492g;
                                                        c3503b.m2072b();
                                                        throw secException;
                                                        th = th;
                                                        r14 = r142;
                                                        m2025a(r14, str3, str25);
                                                        throw th;
                                                    }
                                                } catch (IllegalAccessException e14) {
                                                    e = e14;
                                                    th2 = e;
                                                    str23 = str12;
                                                    c3500c = null;
                                                    FLOG.m2063w(str23, th2);
                                                    return c3500c;
                                                } catch (InstantiationException e15) {
                                                    e = e15;
                                                    th2 = e;
                                                    str23 = str12;
                                                    c3500c = null;
                                                    FLOG.m2063w(str23, th2);
                                                    return c3500c;
                                                }
                                                return c3500c;
                                            } catch (Throwable th15) {
                                                th = th15;
                                            }
                                        }
                                    } catch (Throwable th16) {
                                        th = th16;
                                        str3 = str;
                                        r142 = jVar;
                                        str25 = str8;
                                    }
                                    str25 = str8;
                                    r14 = jVar3;
                                } catch (SecException e16) {
                                    String str40 = str6;
                                    String str41 = str7;
                                    if (str2.length() != 0) {
                                        str41 = str2 + "->" + str41;
                                    }
                                    if (jVar.f4528c != null) {
                                        sb = new StringBuilder();
                                        sb.append("src:");
                                        strM2046d = m2046d(jVar.f4528c.getAbsolutePath());
                                    } else {
                                        sb = new StringBuilder();
                                        sb.append("zipfile:");
                                        strM2046d = m2046d(jVar.f4526a.getAbsolutePath());
                                    }
                                    sb.append(strM2046d);
                                    m2024a(100043, 199, "isMeetReverseDependencies failed", str40, str41, sb.toString(), "");
                                    throw e16;
                                }
                            } catch (Throwable th17) {
                                th = th17;
                                r142 = r14322;
                            }
                            th = th;
                            r14 = r142;
                        }
                    }
                } catch (Throwable th18) {
                    th = th18;
                    str3 = str25;
                    jVar2 = jVar;
                    str25 = null;
                    r14 = jVar2;
                }
            }
        } catch (Throwable th19) {
            str3 = str25;
            jVar2 = jVar;
            th = th19;
        }
        try {
            m2025a(r14, str3, str25);
            throw th;
        } finally {
            SGPluginExtras.slot = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private File m2016a(Context context) throws SecException {
        String str;
        if (context == null) {
            m2024a(100038, SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT, "", "", "", "", "");
            throw new SecException(SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT);
        }
        try {
            String str2 = context.getApplicationInfo().sourceDir;
            if (str2 != null) {
                File file = new File(str2);
                if (file.exists()) {
                    str = (file.lastModified() / 1000) + "";
                } else {
                    str = null;
                }
            }
            if (str == null) {
                throw new SecException(SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED);
            }
            File dir = context.getDir("SGLib", 0);
            this.f4501p = dir;
            if (dir == null || !dir.exists()) {
                m2024a(100038, 109, "", "" + this.f4501p, "", "", "");
                throw new SecException(109);
            }
            File file2 = new File(this.f4501p.getAbsolutePath(), "app_" + str);
            if (!file2.exists()) {
                file2.mkdirs();
                if (!file2.exists()) {
                    file2.mkdirs();
                }
            }
            if (f4485u && file2.exists()) {
                f4485u = false;
                m2029a(this.f4501p, "app_" + str);
            }
            if (file2.exists()) {
                return file2;
            }
            m2024a(100038, 114, "", "", "", "", "");
            throw new SecException(114);
        } catch (Throwable th) {
            m2024a(100038, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, "", "" + th, "", "", "");
            throw new SecException(th, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED);
        }
    }

    /* JADX INFO: renamed from: a */
    private File m2017a(Context context, C3499b c3499b) {
        if (C3506e.m2092c(context) || c3499b == null || c3499b.m2008b() == 0 || c3499b.m2009c() == null || c3499b.m2009c().length() <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4501p.getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("upds");
        sb.append(str);
        sb.append("libs");
        sb.append(str);
        sb.append(c3499b.m2008b());
        sb.append(str);
        sb.append(c3499b.m2009c());
        File file = new File(sb.toString());
        if (!file.exists()) {
            file = new File(this.f4500o.getAbsolutePath() + str + "libs" + str + c3499b.m2008b() + str + c3499b.m2009c());
        }
        if (file.exists()) {
            return file;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        com.alibaba.wireless.security.framework.C3501d.f4484t = r7;
        r0 = m2020a(r13, r14, r3, r8);
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private File m2018a(String str, File file) throws Throwable {
        String str2;
        ZipFile zipFile;
        String[] strArr;
        int length;
        int i2;
        ZipFile zipFile2 = null;
        File fileM2020a = null;
        try {
            str2 = this.f4488c.getApplicationInfo().sourceDir;
        } catch (Throwable unused) {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        String str3 = "libsg" + str + ".so";
        try {
            FLOG.m2061i("Plugin not existed in the application library path, maybe installed in x86 phone, or the armeabi-v7a existed");
            zipFile = new ZipFile(str2);
            try {
                try {
                    strArr = f4483s;
                    length = strArr.length;
                    i2 = 0;
                } catch (IOException e2) {
                    e = e2;
                    FLOG.m2063w("getPluginFile throws exception", e);
                    m2024a(100047, 3, e.toString(), str, m2046d(str2), "", "");
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                zipFile2 = zipFile;
            }
        } catch (IOException e3) {
            e = e3;
            zipFile = null;
        } catch (Throwable th2) {
            th = th2;
        }
        while (true) {
            if (i2 < length) {
                String str4 = strArr[i2];
                StringBuilder sb = new StringBuilder();
                sb.append("lib");
                String str5 = File.separator;
                sb.append(str5);
                sb.append(str4);
                sb.append(str5);
                sb.append(str3);
                String string = sb.toString();
                if (zipFile.getEntry(string) != null) {
                    break;
                }
                i2++;
                th = th;
                zipFile2 = zipFile;
                if (zipFile2 != null) {
                    try {
                        zipFile2.close();
                    } catch (Throwable unused3) {
                    }
                }
                throw th;
            }
        }
        try {
            zipFile.close();
        } catch (Throwable unused4) {
        }
        return fileM2020a;
    }

    /* JADX INFO: renamed from: a */
    private File m2019a(String str, File file, String str2, String str3) throws Throwable {
        ZipFile zipFile;
        ZipFile zipFile2 = null;
        fileM2020a = null;
        File fileM2020a = null;
        if (str2 != null) {
            try {
                if (str3 != null) {
                    try {
                        FLOG.m2061i("Plugin not existed in the application library path, maybe installed in x86 phone, or the armeabi-v7a existed");
                        zipFile = new ZipFile(str2);
                        try {
                            fileM2020a = m2020a(str, file, zipFile, str3);
                        } catch (IOException e2) {
                            e = e2;
                            FLOG.m2063w("getPluginFile throws exception", e);
                            m2024a(100047, 3, e.toString(), str, m2046d(str2), "", "");
                            if (zipFile != null) {
                            }
                            return fileM2020a;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        zipFile = null;
                    } catch (Throwable th) {
                        th = th;
                        if (zipFile2 != null) {
                            try {
                                zipFile2.close();
                            } catch (Throwable unused) {
                            }
                        }
                        throw th;
                    }
                    try {
                        zipFile.close();
                    } catch (Throwable unused2) {
                    }
                    return fileM2020a;
                }
            } catch (Throwable th2) {
                th = th2;
                zipFile2 = zipFile;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private File m2020a(String str, File file, ZipFile zipFile, String str2) throws IOException {
        ZipEntry entry;
        if (zipFile != null && str2 != null && (entry = zipFile.getEntry(str2)) != null && C3502a.m2069a(entry.getName())) {
            File file2 = new File(file, "libsg" + str + "_inner" + entry.getTime() + ".zip");
            if ((file2.exists() && file2.length() == entry.getSize()) || C3506e.m2090a(zipFile, entry, file2)) {
                FLOG.m2061i("Extract success");
                return file2;
            }
            FLOG.m2061i("Extract failed!!");
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private Class<?> m2021a(ClassLoader classLoader, String str) {
        Class<?> cls;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            cls = Class.forName(str, true, classLoader);
        } catch (Throwable th) {
            m2024a(100042, 199, "Class.forName failed", "" + th, str, classLoader.toString(), "");
            cls = null;
        }
        FLOG.m2061i("    loadClassFromClassLoader( " + str + " ) used time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        return cls;
    }

    /* JADX INFO: renamed from: a */
    private ClassLoader m2022a(String str, String str2, boolean z) {
        if (!z) {
            try {
                this.f4492g.m2071a();
            } catch (Throwable th) {
                if (!z) {
                    this.f4492g.m2072b();
                }
                throw th;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4488c.getApplicationInfo().nativeLibraryDir);
        String str3 = File.pathSeparator;
        sb.append(str3);
        sb.append(str2);
        String string = sb.toString();
        if (this.f4494i != null) {
            string = string + str3 + this.f4494i;
            FLOG.m2061i("add path to native classloader " + string);
        }
        if (f4484t != null) {
            string = string + str3 + this.f4488c.getApplicationInfo().sourceDir + "!/lib/" + f4484t;
        }
        ClassLoader pathClassLoader = !"6.0.1".equalsIgnoreCase(Build.VERSION.RELEASE) ? new PathClassLoader(str, string, C3501d.class.getClassLoader()) : new DexClassLoader(str, str2, string, C3501d.class.getClassLoader());
        if (!z) {
            this.f4492g.m2072b();
        }
        return pathClassLoader;
    }

    /* JADX INFO: renamed from: a */
    private String m2023a(Class<?> cls) {
        InterfacePluginInfo interfacePluginInfo = (InterfacePluginInfo) cls.getAnnotation(InterfacePluginInfo.class);
        if (interfacePluginInfo == null) {
            return null;
        }
        return interfacePluginInfo.pluginName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m2024a(int i2, int i3, String str, String str2, String str3, String str4, String str5) {
        UserTrackMethodJniBridge.addUtRecord("" + i2, i3, 0, C3510c.m2106a(), 0L, str, str2, str3, str4, str5);
    }

    /* JADX INFO: renamed from: a */
    private void m2025a(j jVar, String str, String str2) throws Throwable {
        if (m2043c(jVar.f4528c)) {
            int iM2008b = this.f4496k.m2008b();
            String str3 = "PluginName=" + str;
            String str4 = "PluginVersion=" + str2;
            String str5 = "LibDeployVersion=" + iM2008b;
            m2024a(100048, 199, "Write dyInit.config", str3, str4, str5, "write success=" + C3502a.m2068a(new File(this.f4500o, "dyInit.config"), Integer.toString(iM2008b)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m2028a(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                m2028a(new File(file, str));
            }
        }
        file.delete();
    }

    /* JADX INFO: renamed from: a */
    private void m2029a(File file, String str) {
        new Thread(new a(file, str), "SGCleanFile").start();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m2031a(File file, File file2) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        File file3 = new File(file2.getAbsolutePath() + ".tmp." + Process.myPid());
        boolean zRenameTo = false;
        try {
            if (file3.exists()) {
                file3.delete();
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                FileChannel channel2 = new FileOutputStream(file3).getChannel();
                try {
                    channel2.transferFrom(channel, 0L, channel.size());
                    channel.close();
                    try {
                        channel2.close();
                        if (file3.length() == file.length()) {
                            if (!file2.exists()) {
                                zRenameTo = file3.renameTo(file2);
                            } else if (file2.length() == file.length()) {
                                zRenameTo = true;
                            } else {
                                file2.delete();
                                zRenameTo = file3.renameTo(file2);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileChannel = null;
                        fileChannel2 = channel2;
                        try {
                            FLOG.m2063w("", th);
                            m2024a(100047, 2, th.toString(), m2046d(file.getAbsolutePath()), m2046d(file2.getAbsolutePath()), m2046d(file3.getAbsolutePath()), "");
                            if (fileChannel != null) {
                            }
                            if (fileChannel2 != null) {
                            }
                        } catch (Throwable th3) {
                            if (fileChannel != null) {
                                try {
                                    fileChannel.close();
                                } catch (Throwable th4) {
                                    FLOG.m2063w("", th4);
                                }
                            }
                            if (fileChannel2 != null) {
                                try {
                                    fileChannel2.close();
                                } catch (Throwable th5) {
                                    FLOG.m2063w("", th5);
                                }
                            }
                            file3.delete();
                            throw th3;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    fileChannel = channel;
                }
            } catch (Throwable th7) {
                th = th7;
                fileChannel2 = null;
                fileChannel = channel;
            }
        } catch (Throwable th8) {
            th = th8;
            fileChannel = null;
            fileChannel2 = null;
            FLOG.m2063w("", th);
            m2024a(100047, 2, th.toString(), m2046d(file.getAbsolutePath()), m2046d(file2.getAbsolutePath()), m2046d(file3.getAbsolutePath()), "");
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Throwable th9) {
                    FLOG.m2063w("", th9);
                }
            }
            if (fileChannel2 != null) {
                try {
                    fileChannel2.close();
                } catch (Throwable th10) {
                    FLOG.m2063w("", th10);
                }
            }
            file3.delete();
            return zRenameTo;
        }
        file3.delete();
        return zRenameTo;
    }

    /* JADX INFO: renamed from: a */
    private boolean m2032a(String str, String str2) throws SecException {
        for (Map.Entry<String, C3500c> entry : this.f4489d.entrySet()) {
            String key = entry.getKey();
            C3500c value = entry.getValue();
            String strM2012a = value.m2012a("reversedependencies");
            if (strM2012a != null) {
                String[] strArrSplit = strM2012a.split(";");
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    String strTrim = strArrSplit[i2].trim();
                    if (strTrim.length() != 0) {
                        String[] strArrSplit2 = strTrim.split(SymbolExpUtil.SYMBOL_COLON);
                        if (strArrSplit2.length != 2) {
                            m2024a(100041, 199, "nameVersionPair.length != 2", str + "(" + str2 + ")", key + "(" + value.getVersion() + ")", m2046d(value.getPluginPath()), strM2012a);
                            throw new SecException(199);
                        }
                        if (strArrSplit2[0].equalsIgnoreCase(str) && m2034b(str2, strArrSplit2[1]) < 0) {
                            String str3 = "plugin " + str + "(" + str2 + ") is not meet the reverse dependency of " + key + "(" + value.getVersion() + "): " + strArrSplit2[0] + "(" + strArrSplit2[1] + ")";
                            m2024a(100041, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, str3, C3501d.class.getClassLoader().toString(), m2046d(value.getPluginPath()), strM2012a, "" + i2);
                            throw new SecException(str3, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x016c A[Catch: all -> 0x0076, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0009, B:9:0x0014, B:14:0x001c, B:16:0x002b, B:18:0x0031, B:20:0x0035, B:24:0x0042, B:30:0x007b, B:33:0x0086, B:39:0x0099, B:54:0x00ce, B:60:0x00e5, B:69:0x0120, B:93:0x016c, B:97:0x0175, B:98:0x017a, B:77:0x012f, B:79:0x013d, B:86:0x014e, B:91:0x0162), top: B:101:0x0009, inners: #1 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized boolean m2033a(String str, String str2, File file, String str3, boolean z) {
        String absolutePath;
        File file2;
        if (C3506e.m2092c(this.f4488c)) {
            return true;
        }
        if (this.f4494i != null) {
            return true;
        }
        if (file != null) {
            if (new File(file.getParent(), str3).exists()) {
                if (!m2043c(file)) {
                    return true;
                }
                if (this.f4497l) {
                    File file3 = new File(str2, str3);
                    if (file3.exists()) {
                        return true;
                    }
                    m2024a(100039, 199, "return true without extraction", "apkPath=" + str + ",srcLibDir=" + file, file3.getAbsolutePath(), str3, C3506e.m2085a(this.f4488c));
                }
            }
            absolutePath = file.getAbsolutePath();
        } else {
            absolutePath = str;
        }
        if (!z) {
            this.f4492g.m2071a();
        }
        try {
            file2 = new File(str2, str3);
            try {
            } catch (Throwable th) {
                th = th;
                try {
                    m2024a(100039, 107, th.toString(), m2054i(), m2046d(absolutePath), file2 != null ? m2046d(file2.getAbsolutePath()) : "", file != null ? m2046d(file.getAbsolutePath()) : "");
                    FLOG.m2063w("", th);
                    if (!z) {
                    }
                } finally {
                    if (!z) {
                        this.f4492g.m2072b();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            file2 = null;
        }
        if (file2.exists()) {
            return true;
        }
        if (C3506e.m2089a(absolutePath, str3, file2)) {
            if (!this.f4497l && m2043c(file)) {
                m2024a(100039, 199, "so extracted in child process", absolutePath, file2.getAbsolutePath(), str3, C3506e.m2085a(this.f4488c));
            }
            if (!z) {
                this.f4492g.m2072b();
            }
            return true;
        }
        if (C3506e.m2089a(this.f4488c.getApplicationInfo().sourceDir, str3, file2)) {
            if (!z) {
                this.f4492g.m2072b();
            }
            return true;
        }
        String[] strArr = this.f4488c.getApplicationInfo().splitSourceDirs;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            FLOG.m2061i("zipFilePath3[" + i2 + "] = " + strArr[i2]);
            if (C3506e.m2089a(strArr[i2], str3, file2)) {
                if (!z) {
                    this.f4492g.m2072b();
                }
                return true;
            }
        }
        if (!z) {
            this.f4492g.m2072b();
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private int m2034b(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int length = strArrSplit.length < strArrSplit2.length ? strArrSplit.length : strArrSplit2.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = Integer.parseInt(strArrSplit[i2]);
            int i4 = Integer.parseInt(strArrSplit2[i2]);
            if (i3 > i4) {
                return 1;
            }
            if (i3 < i4) {
                return -1;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private j m2035b(String str, String str2, boolean z) throws SecException {
        boolean z2;
        File fileM2036b;
        File fileM2037b;
        j jVar;
        String absolutePath;
        File file = this.f4502q;
        int i2 = 0;
        if (file != null) {
            fileM2037b = new File(file, "libsg" + str + ".so");
            if (fileM2037b.exists()) {
                fileM2036b = m2036b(this.f4502q);
                z2 = fileM2036b != this.f4502q;
            } else {
                z2 = false;
                fileM2036b = null;
                fileM2037b = null;
            }
        }
        if (fileM2036b == null) {
            fileM2036b = m2036b(this.f4500o);
            z2 = fileM2036b != this.f4500o;
        }
        if (!z2) {
            this.f4492g.m2071a();
        }
        if (fileM2037b == null) {
            try {
                fileM2037b = m2037b(str);
                if (!m2047d(fileM2037b)) {
                    fileM2037b = null;
                }
            } catch (Throwable th) {
                if (!z2) {
                    this.f4492g.m2072b();
                }
                throw th;
            }
        }
        if (fileM2037b != null && (absolutePath = fileM2037b.getAbsolutePath()) != null && absolutePath.contains("!/")) {
            String[] strArrSplit = absolutePath.split("!/", 2);
            String str3 = strArrSplit[0];
            String str4 = strArrSplit[1];
            String[] strArr = f4483s;
            int length = strArr.length;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                String str5 = strArr[i2];
                StringBuilder sb = new StringBuilder();
                sb.append("lib");
                String str6 = File.separator;
                sb.append(str6);
                sb.append(str5);
                sb.append(str6);
                sb.append("libsg");
                sb.append(str);
                sb.append(".so");
                if (sb.toString().equals(str4)) {
                    f4484t = str5;
                    fileM2037b = m2019a(str, fileM2036b, str3, str4);
                    break;
                }
                i2++;
            }
        }
        if (fileM2037b == null) {
            fileM2037b = m2041c(str);
        }
        if (fileM2037b == null && z) {
            fileM2037b = m2018a(str, fileM2036b);
        }
        if (fileM2037b == null) {
            if (z2) {
                return null;
            }
            this.f4492g.m2072b();
            return null;
        }
        if (fileM2037b.getAbsolutePath().endsWith(".zip")) {
            jVar = new j(fileM2037b, fileM2036b, null, z2);
        } else if (C3506e.m2088a()) {
            jVar = new j(fileM2037b, fileM2036b, fileM2037b, z2);
        } else {
            File file2 = new File(fileM2036b, "libsg" + str + "_" + fileM2037b.lastModified() + ".zip");
            if (file2.exists() && m2050e(file2) && !m2044c(file2, fileM2037b)) {
                jVar = new j(file2, fileM2036b, fileM2037b, z2);
            } else {
                file2.delete();
                if (m2039b(fileM2037b, file2)) {
                    jVar = new j(file2, fileM2036b, fileM2037b, z2);
                } else {
                    File file3 = new File(fileM2036b, "libsg" + str + "_cp" + fileM2037b.lastModified() + ".zip");
                    jVar = ((file3.exists() && file3.length() == fileM2037b.length()) || m2031a(fileM2037b, file3)) ? new j(file3, fileM2036b, fileM2037b, z2) : null;
                }
            }
        }
        if (!z2) {
            this.f4492g.m2072b();
        }
        return jVar;
    }

    /* JADX INFO: renamed from: b */
    private File m2036b(File file) {
        if (!file.exists() || !file.isDirectory() || !this.f4497l) {
            return file;
        }
        File file2 = new File(file, "main");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2.exists() ? file2 : file;
    }

    /* JADX INFO: renamed from: b */
    private File m2037b(String str) {
        if (this.f4494i != null) {
            return null;
        }
        String strM2086a = C3506e.m2086a(C3501d.class.getClassLoader(), "sg" + str);
        if (strM2086a == null || strM2086a.length() <= 0) {
            return null;
        }
        return new File(strM2086a);
    }

    /* JADX INFO: renamed from: b */
    private boolean m2039b(File file, File file2) {
        try {
            Class.forName("android.system.Os").getDeclaredMethod("symlink", String.class, String.class).invoke(null, file.getAbsolutePath(), file2.getAbsolutePath());
            return true;
        } catch (Throwable th) {
            FLOG.m2063w("create symbolic link( " + file2.getAbsolutePath() + " -> " + file.getAbsolutePath() + " ) failed", th);
            m2024a(100047, 1, th.toString(), file.getAbsolutePath(), file2.getAbsolutePath(), "" + Build.VERSION.SDK_INT, "");
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized ISGPluginInfo m2040c(String str, String str2, boolean z) throws SecException {
        File file;
        StringBuilder sb;
        if (this.f4499n && this.f4498m && this.f4489d.get(getMainPluginName()) != null) {
            return this.f4489d.get(str);
        }
        String str3 = FLOG.get_currentFuncName();
        long j2 = FLOG.get_currentTime();
        C3500c c3500c = this.f4489d.get(str);
        if (c3500c != null) {
            return c3500c;
        }
        SGApmMonitorManager.getInstance().monitorStart(str);
        ApmMonitorAdapter.jstageStart(str, "2");
        File file2 = this.f4500o;
        if (file2 == null || !file2.exists()) {
            m2051f();
        }
        ApmMonitorAdapter.jstageEnd(str, "2");
        ApmMonitorAdapter.jstageStart(str, "0");
        j jVarM2035b = m2035b(str, str2, z);
        ApmMonitorAdapter.jstageEnd(str, "0");
        if (jVarM2035b != null && (file = jVarM2035b.f4526a) != null && file.exists()) {
            FLOG.printTimeCost(str, str3, "getPluginFile", j2);
            long j3 = FLOG.get_currentTime();
            ApmMonitorAdapter.jstageStart(str, "1");
            C3500c c3500cM2015a = m2015a(str, jVarM2035b, this.f4488c, str2);
            ApmMonitorAdapter.jstageEnd(str, "1");
            if (this.f4499n && this.f4498m && !getMainPluginName().equals(str)) {
                return this.f4489d.get(str);
            }
            if (c3500cM2015a == null) {
                if (jVarM2035b.f4528c != null) {
                    sb = new StringBuilder();
                    sb.append("src:");
                    sb.append(m2046d(jVarM2035b.f4528c.getAbsolutePath()));
                } else {
                    sb = new StringBuilder();
                    sb.append("zipfile:");
                    sb.append(m2046d(jVarM2035b.f4526a.getAbsolutePath()));
                }
                m2024a(100044, 110, "", str, str2, sb.toString(), "");
                throw new SecException(str, 111);
            }
            FLOG.printTimeCost(str, str3, "loadApk", j3);
            this.f4489d.put(str, c3500cM2015a);
            String str4 = str + "(" + c3500cM2015a.getVersion() + ")";
            String strM2012a = c3500cM2015a.m2012a("weakdependencies");
            String strM2012a2 = c3500cM2015a.m2012a("weakdependenciesNotDelay");
            if (str2.length() != 0) {
                str4 = str2 + "->" + str4;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null || looperMyLooper == Looper.getMainLooper()) {
                FLOG.m2062w("looper of current thread is null, try to create a new thread with a looper");
                if (this.f4486a == null) {
                    HandlerThread handlerThread = new HandlerThread("SGBackgroud");
                    this.f4486a = handlerThread;
                    handlerThread.start();
                }
                looperMyLooper = this.f4486a.getLooper();
            }
            if (looperMyLooper == null) {
                FLOG.m2062w("looper is still null");
                return c3500cM2015a;
            }
            Handler handler = new Handler(looperMyLooper);
            if (strM2012a2 != null && strM2012a2.trim().length() != 0) {
                handler.post(new b(strM2012a2, str4));
            }
            if (strM2012a != null && strM2012a.trim().length() != 0) {
                handler.postDelayed(new c(strM2012a, str4), 60000L);
            }
            handler.postDelayed(new d(), 10000L);
            SGApmMonitorManager.getInstance().monitorEnd(str);
            if (SGApmMonitorManager.getInstance().isAllPluginLoaded()) {
                SGApmMonitorManager.getInstance().monitorEnd("plugin");
            }
            return c3500cM2015a;
        }
        if (!z) {
            return null;
        }
        String str5 = "plugin " + str + " not existed";
        if (str2.length() != 0) {
            str5 = str5 + ", depended by " + str2;
        }
        m2024a(100044, 110, "", str, str2, "", "");
        throw new SecException(str5, 110);
    }

    /* JADX INFO: renamed from: c */
    private File m2041c(String str) {
        String str2 = this.f4494i;
        if (str2 == null) {
            try {
                str2 = this.f4488c.getApplicationInfo().nativeLibraryDir;
            } catch (Throwable unused) {
            }
        }
        if (str2 != null && str2.length() > 0) {
            File file = new File(str2 + File.separator + "libsg" + str + ".so");
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private boolean m2042c() throws Throwable {
        File file = new File(m2058b(), "upds");
        File file2 = new File(file, "update.config");
        File file3 = new File(m2055a(), "update.config");
        if (!file2.isFile()) {
            return false;
        }
        C3499b c3499bM2005a = C3499b.m2005a(file2);
        StringBuilder sb = new StringBuilder();
        sb.append(file);
        String str = File.separator;
        sb.append(str);
        sb.append("libs");
        sb.append(str);
        sb.append(c3499bM2005a.m2008b());
        File file4 = new File(sb.toString(), "FBD");
        HashMap<String, String> mapM2010d = c3499bM2005a.m2010d();
        HashMap<String, String> mapM2049e = m2049e();
        if (file4.exists() || mapM2010d == null || !mapM2010d.equals(mapM2049e)) {
            if (mapM2010d == null) {
                return false;
            }
            new g("SGCleanUpdThread", file).start();
            return false;
        }
        try {
            this.f4492g.m2071a();
            file3.delete();
            String strM2067a = C3502a.m2067a(file2);
            if (strM2067a == null || !C3502a.m2068a(file3, strM2067a)) {
                this.f4487b.add(new f(strM2067a, file3, file2));
                return false;
            }
            this.f4492g.m2072b();
            return true;
        } finally {
            this.f4492g.m2072b();
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m2043c(File file) {
        String canonicalPath;
        if (file == null || file.getParentFile() == null || this.f4502q == null) {
            return false;
        }
        String canonicalPath2 = null;
        try {
            canonicalPath = file.getParentFile().getCanonicalPath();
        } catch (IOException e2) {
            e = e2;
            canonicalPath = null;
        }
        try {
            canonicalPath2 = this.f4502q.getCanonicalPath();
        } catch (IOException e3) {
            e = e3;
            FLOG.m2063w("", e);
        }
        return canonicalPath != null && TextUtils.equals(canonicalPath, canonicalPath2);
    }

    /* JADX INFO: renamed from: c */
    private boolean m2044c(File file, File file2) {
        try {
            return file.getCanonicalPath().equals(file2.getCanonicalPath());
        } catch (Throwable th) {
            FLOG.m2063w("", th);
            m2024a(100046, 0, th.toString(), file.getAbsolutePath(), file2.getAbsolutePath(), "", "");
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private C3499b m2045d() throws Throwable {
        C3499b c3499bM2005a;
        C3499b c3499bM2005a2;
        String strM2067a;
        File file = new File(this.f4500o, "update.config");
        File file2 = new File(this.f4500o, "init.config");
        if (this.f4497l) {
            if (!file2.isFile() && m2052g()) {
                m2042c();
            }
            c3499bM2005a = C3499b.m2005a(file);
            if (c3499bM2005a == null) {
                c3499bM2005a2 = C3499b.m2005a(file2);
                if (c3499bM2005a2 != null || (strM2067a = C3502a.m2067a(new File(this.f4500o, "dyInit.config"))) == null || !strM2067a.equals(Integer.toString(c3499bM2005a2.m2008b()))) {
                    return c3499bM2005a2;
                }
                this.f4487b.add(new e(c3499bM2005a2.m2009c(), c3499bM2005a2.m2008b()));
                return null;
            }
            try {
                this.f4492g.m2071a();
                file2.delete();
                file.renameTo(file2);
            } finally {
            }
        } else {
            try {
                this.f4492g.m2071a();
                c3499bM2005a = C3499b.m2005a(file2);
            } finally {
            }
        }
        this.f4492g.m2072b();
        c3499bM2005a2 = c3499bM2005a;
        return c3499bM2005a2 != null ? c3499bM2005a2 : c3499bM2005a2;
    }

    /* JADX INFO: renamed from: d */
    private String m2046d(String str) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        File file = new File(str);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (m2050e(file)) {
            sb.append("->");
            try {
                sb.append(file.getCanonicalPath());
            } catch (Throwable unused) {
            }
        }
        sb.append('[');
        sb.append("exists:" + file.exists() + SymbolExpUtil.SYMBOL_COMMA);
        sb.append("size:" + file.length() + SymbolExpUtil.SYMBOL_COMMA);
        sb.append("canRead:" + file.canRead() + SymbolExpUtil.SYMBOL_COMMA);
        sb.append("canWrite:" + file.canWrite() + SymbolExpUtil.SYMBOL_COMMA);
        sb.append("totalSpace:" + file.getTotalSpace() + SymbolExpUtil.SYMBOL_COMMA);
        sb.append("freeSpace:" + file.getFreeSpace() + SymbolExpUtil.SYMBOL_COMMA);
        sb.append(']');
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    private boolean m2047d(File file) {
        if (file != null) {
            try {
                String absolutePath = file.getAbsolutePath();
                if (absolutePath != null && absolutePath.length() > 0) {
                    if (!C3506e.m2092c(this.f4488c)) {
                        if (absolutePath.startsWith("/system/")) {
                        }
                    }
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0174 A[PHI: r11
  0x0174: PHI (r11v7 com.alibaba.wireless.security.framework.ISGPluginInfo) = (r11v3 com.alibaba.wireless.security.framework.c), (r11v5 com.alibaba.wireless.security.framework.ISGPluginInfo) binds: [B:35:0x0124, B:39:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m2048d(String str, String str2, boolean z) throws SecException {
        if (str != null && str.trim().length() != 0) {
            String[] strArrSplit = str.split(";");
            char c2 = 0;
            for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                String strTrim = strArrSplit[i2].trim();
                if (strTrim.length() != 0) {
                    String[] strArrSplit2 = strTrim.split(SymbolExpUtil.SYMBOL_COLON);
                    if (strArrSplit2.length != 2) {
                        m2024a(100040, 199, "nameVersionPair.length != 2", strTrim, str2, "" + z, "" + i2);
                        throw new SecException(199);
                    }
                    int iIndexOf = str2.indexOf(strArrSplit2[c2]);
                    if (iIndexOf >= 0) {
                        int iIndexOf2 = str2.indexOf("(", iIndexOf);
                        int iIndexOf3 = str2.indexOf(")", iIndexOf);
                        if (iIndexOf2 < 0 || iIndexOf3 < 0 || iIndexOf2 > iIndexOf3) {
                            m2024a(100040, 199, "indexLeftP < 0 || indexRightP < 0 || indexLeftP > indexRightP", "" + iIndexOf2, "" + iIndexOf3, "", "" + i2);
                            throw new SecException(199);
                        }
                        String strSubstring = str2.substring(iIndexOf2 + 1, iIndexOf3);
                        if (m2034b(strSubstring, strArrSplit2[1]) < 0) {
                            String str3 = "version " + strSubstring + " of " + strArrSplit2[0] + " is not meet the requirement: " + strArrSplit2[1];
                            if (str2.length() != 0) {
                                str3 = str3 + ", depended by: " + str2;
                            }
                            String str4 = str3;
                            if (!z) {
                                m2024a(100040, 113, "versionCompare(parentPluginVersion, nameVersionPair[1]) < 0", strSubstring, strArrSplit2[0], strArrSplit2[1], "" + i2);
                            }
                            throw new SecException(str4, 113);
                        }
                    } else {
                        C3500c c3500cM2040c = this.f4489d.get(strArrSplit2[0]);
                        if (c3500cM2040c == null) {
                            try {
                                c3500cM2040c = m2040c(strArrSplit2[0], str2, !z);
                                th = null;
                            } catch (Throwable th) {
                                th = th;
                            }
                            if (c3500cM2040c == null) {
                                if (!z) {
                                    if (th instanceof SecException) {
                                        throw th;
                                    }
                                    m2024a(100040, 199, "throwable in loadPluginInner", "" + th, str, str2, "" + i2);
                                    throw new SecException(str2, 199);
                                }
                            } else if (m2034b(c3500cM2040c.getVersion(), strArrSplit2[1]) < 0) {
                                String str5 = "version " + c3500cM2040c.getVersion() + " of " + strArrSplit2[0] + " is not meet the requirement: " + strArrSplit2[1];
                                if (str2.length() != 0) {
                                    str5 = str5 + ", depended by: " + str2;
                                }
                                if (!z) {
                                    m2024a(100040, 113, "versionCompare(dependPlugin.getVersion(), nameVersionPair[1]) < 0", c3500cM2040c.getVersion(), strArrSplit2[0], strArrSplit2[1], "" + i2);
                                }
                                throw new SecException(str5, 113);
                            }
                        }
                    }
                    c2 = 0;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private HashMap<String, String> m2049e() {
        String str;
        if (this.f4488c.getApplicationInfo() == null || (str = this.f4488c.getApplicationInfo().nativeLibraryDir) == null) {
            return null;
        }
        String[] strArr = {"libsgmain", "libsgsecuritybody", "libsgmiddletier"};
        HashMap<String, String> map = new HashMap<>();
        for (int i2 = 0; i2 < 3; i2++) {
            String str2 = strArr[i2];
            File file = new File(str, str2 + "so.version.so");
            if (file.isFile()) {
                map.put(str2, C3502a.m2067a(file));
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: e */
    private boolean m2050e(File file) {
        try {
            File canonicalFile = file.getCanonicalFile();
            if (canonicalFile != null) {
                File parentFile = file.getParentFile();
                File parentFile2 = canonicalFile.getParentFile();
                if (parentFile == null || parentFile2 == null || parentFile.getCanonicalPath().equals(parentFile2.getCanonicalPath())) {
                    if (!file.getName().equals(canonicalFile.getName())) {
                    }
                }
                return true;
            }
        } catch (Throwable th) {
            FLOG.m2063w("", th);
            m2024a(100047, 0, th.toString(), file.getAbsolutePath(), "", "", "");
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private void m2051f() throws Throwable {
        File fileM2016a = m2016a(this.f4488c);
        this.f4500o = fileM2016a;
        if (fileM2016a != null) {
            this.f4492g = new C3503b(this.f4488c, this.f4500o + File.separator + "lock.lock");
            C3499b c3499bM2045d = m2045d();
            this.f4496k = c3499bM2045d;
            this.f4502q = m2017a(this.f4488c, c3499bM2045d);
        }
    }

    /* JADX INFO: renamed from: g */
    private boolean m2052g() {
        if (f4482r == null) {
            f4482r = Boolean.valueOf(new File(m2058b(), ".sgdynkp").isFile());
        }
        return f4482r.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m2053h() {
        List<Runnable> list = this.f4487b;
        if (list != null) {
            try {
                Iterator<Runnable> it = list.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
            } catch (Exception unused) {
            }
            this.f4487b.clear();
        }
    }

    /* JADX INFO: renamed from: i */
    private String m2054i() {
        StringBuilder sb = new StringBuilder();
        File file = this.f4500o;
        if (file != null && file.exists() && file.isDirectory()) {
            try {
                sb.append("[");
                File[] fileArrListFiles = file.listFiles();
                for (int i2 = 0; fileArrListFiles != null && i2 < fileArrListFiles.length; i2++) {
                    File file2 = fileArrListFiles[i2];
                    if (file2.getName().startsWith("libsg") && (file2.getName().endsWith(WeexZipModule.NAME) || file2.getName().endsWith(".so"))) {
                        sb.append(file2.getName());
                        sb.append("(");
                        sb.append(m2050e(file2) + " , ");
                        sb.append(file2.length());
                        sb.append(") , ");
                    }
                }
                sb.append("]");
            } catch (Throwable unused) {
            }
        } else {
            sb.append("not exists!");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public File m2055a() {
        return this.f4500o;
    }

    /* JADX INFO: renamed from: a */
    public void m2056a(Context context, String str, String str2, boolean z, Object... objArr) throws Throwable {
        String str3 = "0";
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        this.f4488c = context;
        this.f4495j = str;
        this.f4497l = C3506e.m2091b(context);
        this.f4493h = z;
        this.f4487b = new ArrayList();
        UserTrackMethodJniBridge.init(this.f4488c);
        if (str2 != null && !str2.isEmpty()) {
            this.f4494i = str2;
        }
        try {
            m2051f();
        } catch (SecException unused) {
        }
        boolean zBooleanValue = false;
        try {
            Class<?> cls = Class.forName("com.alibaba.wireless.security.open.securityguardaccsadapter.OrangeListener");
            Method method = cls.getMethod("getOrangeConfig", String.class, String.class, String.class);
            if (method != null) {
                str3 = (String) method.invoke(cls, "securityguard_orange_namespace", "113", "0");
            }
        } catch (Throwable th) {
            FLOG.m2060e("getKeepAliveOrangeSwitch : " + th.getMessage());
        }
        this.f4499n |= "1".equals(str3);
        try {
            Class<?> cls2 = Class.forName("com.taobao.adaemon.ADaemon");
            Method method2 = cls2.getMethod("isChannelMemOptimizeEnable", Context.class);
            if (method2 != null) {
                zBooleanValue = ((Boolean) method2.invoke(cls2, this.f4488c)).booleanValue();
            }
        } catch (Throwable th2) {
            FLOG.m2060e("ADaemon.isChannelMemOptimizeEnable: " + th2.getMessage());
        }
        this.f4499n |= zBooleanValue;
    }

    /* JADX INFO: renamed from: a */
    public void m2057a(String str) {
        if (m2052g()) {
            File file = new File(m2058b(), "upds/libs/" + str);
            if (!file.isDirectory()) {
                this.f4487b.add(new i(file));
                return;
            }
            File file2 = new File(file, "FBD");
            if (C3502a.m2068a(file2, "1")) {
                return;
            }
            this.f4487b.add(new h(file2));
        }
    }

    /* JADX INFO: renamed from: b */
    public File m2058b() {
        return this.f4501p;
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public synchronized <T> T getInterface(Class<T> cls) throws SecException {
        String strM2023a;
        Object obj = this.f4490e.get(cls);
        if (obj != null) {
            return cls.cast(obj);
        }
        C3499b c3499b = this.f4496k;
        if (c3499b != null) {
            strM2023a = c3499b.m2011e();
            if (strM2023a == null || strM2023a.length() == 0) {
                strM2023a = this.f4496k.m2006a(cls.getName());
            }
        } else {
            strM2023a = null;
        }
        if (strM2023a == null || strM2023a.length() == 0) {
            strM2023a = m2023a((Class<?>) cls);
        }
        if (strM2023a == null || strM2023a.length() == 0) {
            throw new SecException(150);
        }
        ISGPluginInfo pluginInfo = getPluginInfo(strM2023a);
        if (pluginInfo == null) {
            if (this.f4498m && getMainPluginName().equals(strM2023a)) {
                throw new SecException(110);
            }
            return null;
        }
        Object obj2 = pluginInfo.getSGPluginEntry().getInterface(cls);
        if (obj2 != null) {
            this.f4490e.put(cls, obj2);
            return cls.cast(obj2);
        }
        m2024a(100045, 112, "", cls.getName(), strM2023a + "(" + pluginInfo.getVersion() + ")", m2046d(pluginInfo.getPluginPath()), "");
        throw new SecException(112);
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public String getMainPluginName() {
        return "main";
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public ISGPluginInfo getPluginInfo(String str) throws SecException {
        FLOG.m2061i("MockTaobaoChannel - getPluginInfo: " + str);
        return m2040c(str, "", true);
    }

    @Override // com.alibaba.wireless.security.framework.ISGPluginManager
    public IRouterComponent getRouter() {
        return this.f4491f;
    }
}
