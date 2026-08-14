package com.p1574uc.crashsdk;

import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import com.alibaba.wireless.security.SecExceptionCode;
import com.anythink.china.p097a.C4422c;
import com.p1574uc.crashsdk.export.CustomInfo;
import com.p1574uc.crashsdk.export.VersionInfo;
import com.p1574uc.crashsdk.p1575a.C23665a;
import com.p1574uc.crashsdk.p1575a.C23668d;
import com.p1574uc.crashsdk.p1575a.C23671g;
import com.p1574uc.crashsdk.p1575a.C23672h;
import java.io.File;
import java.lang.reflect.Field;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.uc.crashsdk.g */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
public class C23678g {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f74025a = true;

    /* JADX INFO: renamed from: b */
    private static CustomInfo f74026b;

    /* JADX INFO: renamed from: c */
    private static VersionInfo f74027c;

    /* JADX INFO: renamed from: e */
    private static String f74029e;

    /* JADX INFO: renamed from: f */
    private static String f74030f;

    /* JADX INFO: renamed from: g */
    private static String f74031g;

    /* JADX INFO: renamed from: h */
    private static String f74032h;

    /* JADX INFO: renamed from: d */
    private static final Object f74028d = new Object();

    /* JADX INFO: renamed from: i */
    private static final Object f74033i = new Object();

    /* JADX INFO: renamed from: a */
    public static void m81447a(CustomInfo customInfo, VersionInfo versionInfo) {
        CustomInfo customInfo2 = new CustomInfo(customInfo);
        f74026b = customInfo2;
        m81453c(customInfo2);
        f74027c = new VersionInfo(versionInfo);
        if (C23673b.m81169L()) {
            return;
        }
        try {
            m81445a();
        } catch (Throwable th) {
            C23671g.m81082a(th);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m81453c(CustomInfo customInfo) {
        if (customInfo.mZippedLogExtension == null) {
            customInfo.mZippedLogExtension = "";
        }
        if (customInfo.mZippedLogExtension.equals(".tmp")) {
            throw new IllegalArgumentException("mZippedLogExtension can not be '.tmp'!");
        }
        if (customInfo.mOmitJavaCrash) {
            customInfo.mCallJavaDefaultHandler = false;
        }
        if (customInfo.mOmitNativeCrash) {
            customInfo.mCallNativeDefaultHandler = false;
        }
        long jM81302b = C23676e.m81302b();
        if (jM81302b >= 1) {
            customInfo.mMaxBuiltinLogFilesCount = 200;
            customInfo.mMaxCustomLogFilesCount = 100;
            customInfo.mMaxUploadBytesPerDay = C4422c.f10184C;
            customInfo.mMaxUploadBuiltinLogCountPerDay = 2000;
            customInfo.mMaxUploadCustomLogCountPerDay = 2000;
            customInfo.mMaxCustomLogCountPerTypePerDay = 100;
            customInfo.mMaxAnrLogCountPerProcess = 100;
            customInfo.mAnrTraceStrategy = 2;
            if (jM81302b >= 2) {
                customInfo.mSyncUploadSetupCrashLogs = true;
                customInfo.mSyncUploadLogs = true;
                if (jM81302b >= 3) {
                    customInfo.mBackupLogs = true;
                    customInfo.mPrintStackInfos = true;
                    customInfo.mDebug = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81446a(CustomInfo customInfo) {
        boolean z = f74025a;
        if (!z && customInfo.mTagFilesFolderName == null) {
            throw new AssertionError();
        }
        if (!z && customInfo.mCrashLogsFolderName == null) {
            throw new AssertionError();
        }
        if (customInfo.mTagFilesFolderName.equals(customInfo.mCrashLogsFolderName)) {
            throw new IllegalArgumentException("mTagFilesFolderName and mCrashLogsFolderName can not be set to the same!");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81448a(VersionInfo versionInfo) {
        synchronized (f74028d) {
            try {
                f74027c = new VersionInfo(versionInfo);
                C23676e.m81316c();
                if (C23673b.f73915d) {
                    JNIBridge.set(109, m81434R());
                    JNIBridge.set(110, m81435S());
                    JNIBridge.set(111, m81436T());
                    JNIBridge.set(112, "200915125514");
                    JNIBridge.cmd(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81445a() {
        C23673b.m81229y();
        C23673b.m81228x();
        if (f74026b.mBackupLogs) {
            File file = new File(m81439W());
            if (file.exists()) {
                return;
            }
            file.mkdirs();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81451b() {
        JNIBridge.set(103, C23671g.m81089b());
        JNIBridge.set(104, f74026b.mTagFilesFolderName);
        JNIBridge.set(105, f74026b.mCrashLogsFolderName);
        JNIBridge.set(106, m81439W());
        JNIBridge.set(107, C23676e.m81344h());
        JNIBridge.set(108, C23673b.m81185a());
        JNIBridge.set(109, m81434R());
        JNIBridge.set(110, m81435S());
        JNIBridge.set(111, m81436T());
        JNIBridge.set(112, "200915125514");
        JNIBridge.set(SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT, Build.MODEL);
        JNIBridge.set(SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, Build.VERSION.RELEASE);
        JNIBridge.set(118, C23676e.m81362q());
        JNIBridge.set(5, f74026b.mCallNativeDefaultHandler);
        JNIBridge.set(6, f74026b.mDumpUserSolibBuildId);
        JNIBridge.set(7, f74026b.mReservedNativeMemoryBytes);
        JNIBridge.set(100, f74026b.mNativeCrashLogFileName);
        JNIBridge.set(101, f74026b.mUnexpCrashLogFileName);
        JNIBridge.set(35, f74026b.mEnableMemoryGroup);
        JNIBridge.set(36, f74026b.mEnableLibcMallocDetail);
        JNIBridge.set(131, f74026b.mLibcMallocDetailConfig);
        JNIBridge.set(102, f74026b.mAppId);
    }

    /* JADX INFO: renamed from: c */
    public static void m81452c() {
        JNIBridge.set(11, m81430N());
        JNIBridge.set(12, f74026b.mBackupLogs);
        JNIBridge.set(13, f74026b.mCrashRestartInterval);
        JNIBridge.set(14, f74026b.mMaxBuiltinLogFilesCount);
        JNIBridge.set(15, f74026b.mMaxNativeLogcatLineCount);
        JNIBridge.set(16, f74026b.mMaxUnexpLogcatLineCount);
        JNIBridge.set(31, f74026b.mMaxAnrLogcatLineCount);
        JNIBridge.set(18, m81429M());
        JNIBridge.set(20, Build.VERSION.SDK_INT);
        JNIBridge.set(21, f74026b.mOmitNativeCrash);
        JNIBridge.set(32, f74026b.mMaxAnrLogCountPerProcess);
        JNIBridge.set(8, f74026b.mDisableSignals);
        JNIBridge.set(9, f74026b.mDisableBackgroundSignals);
        CustomInfo customInfo = f74026b;
        JNIBridge.nativeSet(3, customInfo.mZipLog ? 1L : 0L, customInfo.mZippedLogExtension, null);
        JNIBridge.set(4, f74026b.mLogMaxBytesLimit);
        JNIBridge.set(SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, Build.FINGERPRINT);
    }

    /* JADX INFO: renamed from: d */
    public static void m81454d() {
        JNIBridge.set(23, f74026b.mIsInternational);
        if (C23673b.m81165H()) {
            JNIBridge.set(34, true);
        }
        if (C23676e.m81347i()) {
            JNIBridge.set(1, true);
        }
        JNIBridge.set(10, f74026b.mFdDumpMinLimit);
        JNIBridge.nativeCmd(3, f74026b.mReservedNativeFileHandleCount, null, null);
        JNIBridge.nativeSetForeground(C23673b.m81159B());
        JNIBridge.set(2, C23673b.m81163F());
        C23664a.m81017e();
        C23664a.m81019g();
        C23664a.m81021i();
        C23664a.m81023k();
        JNIBridge.set(113, C23664a.f73795a);
        JNIBridge.cmd(1);
        JNIBridge.set(22, f74026b.mThreadsDumpMinLimit);
        JNIBridge.set(122, C23664a.m80997a());
        JNIBridge.set(33, C23664a.m81014c());
        m81441Y();
        C23673b.m81168K();
        C23673b.m81161D();
        C23671g.m81106k();
    }

    /* JADX INFO: renamed from: e */
    public static String m81455e() {
        return f74026b.mAppId;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m81456f() {
        if (C23671g.m81092b(f74026b.mJavaCrashLogFileName) || C23671g.m81092b(f74026b.mNativeCrashLogFileName)) {
            return true;
        }
        return C23671g.m81092b(f74026b.mUnexpCrashLogFileName);
    }

    /* JADX INFO: renamed from: g */
    public static String m81457g() {
        return f74026b.mJavaCrashLogFileName;
    }

    /* JADX INFO: renamed from: h */
    public static int m81458h() {
        return f74026b.mCrashRestartInterval;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m81459i() {
        return f74026b.mCallJavaDefaultHandler;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m81460j() {
        return f74026b.mDumpHprofDataForJavaOOM;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m81461k() {
        return f74026b.mRenameFileToDefaultName;
    }

    /* JADX INFO: renamed from: l */
    public static int m81462l() {
        return f74026b.mMaxBuiltinLogFilesCount;
    }

    /* JADX INFO: renamed from: m */
    public static int m81463m() {
        return f74026b.mMaxCustomLogFilesCount;
    }

    /* JADX INFO: renamed from: n */
    public static int m81464n() {
        return f74026b.mMaxJavaLogcatLineCount;
    }

    /* JADX INFO: renamed from: o */
    public static int m81465o() {
        return f74026b.mUnexpDelayMillSeconds;
    }

    /* JADX INFO: renamed from: p */
    public static int m81466p() {
        return f74026b.mUnexpSubTypes;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m81467q() {
        return f74026b.mBackupLogs;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m81468r() {
        return f74026b.mSyncUploadSetupCrashLogs;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m81469s() {
        return f74026b.mSyncUploadLogs;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m81470t() {
        return f74026b.mOmitJavaCrash;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m81471u() {
        return f74026b.mAutoDeleteOldVersionStats;
    }

    /* JADX INFO: renamed from: v */
    public static boolean m81472v() {
        return f74026b.mZipLog;
    }

    /* JADX INFO: renamed from: w */
    public static String m81473w() {
        return f74026b.mZippedLogExtension;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m81474x() {
        return f74026b.mEncryptLog;
    }

    /* JADX INFO: renamed from: y */
    public static int m81475y() {
        return f74026b.mLogMaxBytesLimit;
    }

    /* JADX INFO: renamed from: z */
    public static int m81476z() {
        return f74026b.mLogMaxUploadBytesLimit;
    }

    /* JADX INFO: renamed from: A */
    public static long m81417A() {
        return f74026b.mMaxUploadBytesPerDay;
    }

    /* JADX INFO: renamed from: B */
    public static int m81418B() {
        return f74026b.mMaxUploadBuiltinLogCountPerDay;
    }

    /* JADX INFO: renamed from: C */
    public static int m81419C() {
        return f74026b.mMaxUploadCustomLogCountPerDay;
    }

    /* JADX INFO: renamed from: D */
    public static int m81420D() {
        return f74026b.mMaxCustomLogCountPerTypePerDay;
    }

    /* JADX INFO: renamed from: E */
    public static int m81421E() {
        return f74026b.mInfoUpdateInterval;
    }

    /* JADX INFO: renamed from: F */
    public static int m81422F() {
        return f74026b.mInfoSaveFrequency;
    }

    /* JADX INFO: renamed from: G */
    public static int m81423G() {
        return f74026b.mReservedJavaFileHandleCount;
    }

    /* JADX INFO: renamed from: H */
    public static int m81424H() {
        return f74026b.mFdDumpMinLimit;
    }

    /* JADX INFO: renamed from: I */
    public static int m81425I() {
        return f74026b.mThreadsDumpMinLimit;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m81426J() {
        return f74026b.mAutoDetectLifeCycle;
    }

    /* JADX INFO: renamed from: K */
    public static boolean m81427K() {
        return f74026b.mMonitorBattery;
    }

    /* JADX INFO: renamed from: L */
    public static int m81428L() {
        return f74026b.mAnrTraceStrategy;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m81429M() {
        CustomInfo customInfo = f74026b;
        return customInfo == null || customInfo.mDebug;
    }

    /* JADX INFO: renamed from: N */
    public static boolean m81430N() {
        CustomInfo customInfo = f74026b;
        return customInfo == null || customInfo.mPrintStackInfos;
    }

    /* JADX INFO: renamed from: O */
    public static boolean m81431O() {
        return f74026b.mEnableStatReport;
    }

    /* JADX INFO: renamed from: P */
    public static boolean m81432P() {
        return f74026b.mIsInternational;
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m81433Q() {
        return f74026b.mAddPvForNewDay;
    }

    /* JADX INFO: renamed from: R */
    public static String m81434R() {
        if (C23671g.m81087a(f74027c.mVersion)) {
            return C23664a.m80997a();
        }
        return m81444a(f74027c.mVersion);
    }

    /* JADX INFO: renamed from: S */
    public static String m81435S() {
        if (C23671g.m81087a(f74027c.mSubVersion)) {
            return "release";
        }
        return f74027c.mSubVersion;
    }

    /* JADX INFO: renamed from: T */
    public static String m81436T() {
        if (C23671g.m81087a(f74027c.mBuildId)) {
            return m81440X();
        }
        return m81444a(f74027c.mBuildId);
    }

    /* JADX INFO: renamed from: a */
    private static String m81444a(String str) {
        return (str == null || !str.contains("_")) ? str : str.replaceAll("_", "-");
    }

    /* JADX INFO: renamed from: X */
    private static String m81440X() {
        ZipFile zipFile;
        Throwable th;
        String str = f74029e;
        if (str != null) {
            return str;
        }
        try {
            try {
                zipFile = new ZipFile(C23671g.m81094c());
                try {
                    f74029e = Long.toHexString(zipFile.getEntry("classes.dex").getCrc());
                    C23665a.m81030a("crashsdk", "version unique build id: " + f74029e);
                    zipFile.close();
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        f74029e = "";
                        C23671g.m81082a(th);
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        return f74029e;
                    } catch (Throwable th3) {
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (Throwable unused) {
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable th4) {
            zipFile = null;
            th = th4;
        }
        return f74029e;
    }

    /* JADX INFO: renamed from: U */
    public static String m81437U() {
        if (f74030f == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(C23671g.m81089b());
            char c = File.separatorChar;
            sb.append(c);
            sb.append(f74026b.mTagFilesFolderName);
            sb.append(c);
            f74030f = sb.toString();
        }
        return f74030f;
    }

    /* JADX INFO: renamed from: V */
    public static String m81438V() {
        if (f74031g == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(C23671g.m81089b());
            char c = File.separatorChar;
            sb.append(c);
            sb.append(f74026b.mCrashLogsFolderName);
            sb.append(c);
            f74031g = sb.toString();
        }
        return f74031g;
    }

    /* JADX INFO: renamed from: W */
    public static String m81439W() {
        String path;
        if (f74032h == null) {
            if (!C23671g.m81087a(f74026b.mLogsBackupPathName)) {
                String strTrim = f74026b.mLogsBackupPathName.trim();
                String str = File.separator;
                if (!strTrim.endsWith(str)) {
                    strTrim = strTrim + str;
                }
                f74032h = strTrim;
            } else if (!C23673b.m81169L()) {
                try {
                    path = Environment.getExternalStorageDirectory().getPath();
                } catch (Throwable th) {
                    C23671g.m81082a(th);
                    path = "/sdcard";
                }
                StringBuilder sb = new StringBuilder();
                sb.append(path);
                char c = File.separatorChar;
                sb.append(c);
                sb.append(f74026b.mCrashLogsFolderName);
                sb.append(c);
                f74032h = sb.toString();
            } else {
                path = "/sdcard";
                StringBuilder sb2 = new StringBuilder();
                sb2.append(path);
                char c2 = File.separatorChar;
                sb2.append(c2);
                sb2.append(f74026b.mCrashLogsFolderName);
                sb2.append(c2);
                f74032h = sb2.toString();
            }
        }
        return f74032h;
    }

    /* JADX INFO: renamed from: a */
    public static CustomInfo m81442a(CustomInfo customInfo, Bundle bundle) {
        if (customInfo == null) {
            CustomInfo customInfo2 = f74026b;
            if (customInfo2 == null) {
                customInfo = new CustomInfo();
            } else {
                customInfo = new CustomInfo(customInfo2);
            }
        }
        Field[] fields = customInfo.getClass().getFields();
        for (String str : bundle.keySet()) {
            for (Field field : fields) {
                if (field.getName().equals(str)) {
                    Object obj = bundle.get(str);
                    try {
                        field.set(customInfo, obj);
                    } catch (Exception e) {
                        C23671g.m81082a(e);
                        StringBuilder sb = new StringBuilder("Field ");
                        sb.append(str);
                        sb.append(" must be a ");
                        sb.append(field.getType().getName());
                        sb.append(", but give a ");
                        sb.append(obj != null ? obj.getClass().getName() : "(null)");
                        throw new IllegalArgumentException(sb.toString());
                    }
                }
            }
        }
        return customInfo;
    }

    /* JADX INFO: renamed from: a */
    public static VersionInfo m81443a(Bundle bundle) {
        VersionInfo versionInfo;
        VersionInfo versionInfo2 = f74027c;
        if (versionInfo2 == null) {
            versionInfo = new VersionInfo();
        } else {
            versionInfo = new VersionInfo(versionInfo2);
        }
        String string = bundle.getString("mVersion");
        if (!C23671g.m81087a(string)) {
            versionInfo.mVersion = string;
        }
        String string2 = bundle.getString("mSubVersion");
        if (!C23671g.m81087a(string2)) {
            versionInfo.mSubVersion = string2;
        }
        String string3 = bundle.getString("mBuildId");
        if (!C23671g.m81087a(string3)) {
            versionInfo.mBuildId = string3;
        }
        String string4 = bundle.getString("crver");
        if (!C23671g.m81087a(string4)) {
            C23664a.f73796b = string4;
            m81441Y();
        }
        return versionInfo;
    }

    /* JADX INFO: renamed from: Y */
    private static void m81441Y() {
        if (C23673b.f73915d) {
            JNIBridge.nativeSet(24, 1L, C23664a.f73796b, null);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m81449a(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    /* JADX INFO: renamed from: b */
    public static int m81450b(CustomInfo customInfo) {
        int i;
        int i2;
        boolean z;
        synchronized (f74033i) {
            i = 0;
            if (customInfo != null) {
                try {
                    m81453c(customInfo);
                    if (f74026b == null) {
                        f74026b = new CustomInfo();
                    }
                    CustomInfo customInfo2 = f74026b;
                    boolean z2 = true;
                    if (m81449a(customInfo.mAppId, customInfo2.mAppId)) {
                        i2 = 0;
                    } else {
                        String str = customInfo.mAppId;
                        customInfo2.mAppId = str;
                        if (C23673b.f73915d) {
                            JNIBridge.set(102, str);
                        }
                        i2 = 1;
                    }
                    int i3 = i2;
                    if (!m81449a(customInfo.mJavaCrashLogFileName, customInfo2.mJavaCrashLogFileName)) {
                        customInfo2.mJavaCrashLogFileName = customInfo.mJavaCrashLogFileName;
                        i2++;
                    }
                    if (!m81449a(customInfo.mNativeCrashLogFileName, customInfo2.mNativeCrashLogFileName)) {
                        String str2 = customInfo.mNativeCrashLogFileName;
                        customInfo2.mNativeCrashLogFileName = str2;
                        if (C23673b.f73915d) {
                            JNIBridge.set(100, str2);
                        }
                        i2++;
                        i3 = 1;
                    }
                    if (!m81449a(customInfo.mUnexpCrashLogFileName, customInfo2.mUnexpCrashLogFileName)) {
                        String str3 = customInfo.mUnexpCrashLogFileName;
                        customInfo2.mUnexpCrashLogFileName = str3;
                        if (C23673b.f73915d) {
                            JNIBridge.set(101, str3);
                        }
                        i2++;
                        i3 = 1;
                    }
                    if (i3 != 0) {
                        C23676e.m81316c();
                        if (C23673b.f73915d) {
                            JNIBridge.cmd(2);
                        }
                    }
                    boolean z3 = customInfo2.mPrintStackInfos;
                    boolean z4 = customInfo.mPrintStackInfos;
                    if (z3 != z4) {
                        customInfo2.mPrintStackInfos = z4;
                        if (C23673b.f73915d) {
                            JNIBridge.set(11, z4);
                        }
                        i2++;
                    }
                    boolean z5 = customInfo2.mDebug;
                    boolean z6 = customInfo.mDebug;
                    if (z5 != z6) {
                        customInfo2.mDebug = z6;
                        if (C23673b.f73915d) {
                            JNIBridge.set(18, z6);
                        }
                        i2++;
                    }
                    boolean z7 = customInfo2.mBackupLogs;
                    boolean z8 = customInfo.mBackupLogs;
                    if (z7 != z8) {
                        customInfo2.mBackupLogs = z8;
                        if (C23673b.f73915d) {
                            JNIBridge.set(12, z8);
                        }
                        i2++;
                    }
                    boolean z9 = customInfo2.mOmitNativeCrash;
                    boolean z10 = customInfo.mOmitNativeCrash;
                    if (z9 != z10) {
                        customInfo2.mOmitNativeCrash = z10;
                        if (C23673b.f73915d) {
                            JNIBridge.set(21, z10);
                        }
                        i2++;
                    }
                    int i4 = customInfo2.mCrashRestartInterval;
                    int i5 = customInfo.mCrashRestartInterval;
                    if (i4 != i5) {
                        customInfo2.mCrashRestartInterval = i5;
                        if (C23673b.f73915d) {
                            JNIBridge.set(13, i5);
                        }
                        if (customInfo2.mCrashRestartInterval >= 0) {
                            C23673b.m81170M();
                        }
                        i2++;
                    }
                    int i6 = customInfo2.mMaxBuiltinLogFilesCount;
                    int i7 = customInfo.mMaxBuiltinLogFilesCount;
                    if (i6 != i7) {
                        customInfo2.mMaxBuiltinLogFilesCount = i7;
                        if (C23673b.f73915d) {
                            JNIBridge.set(14, i7);
                        }
                        i2++;
                    }
                    int i8 = customInfo2.mMaxNativeLogcatLineCount;
                    int i9 = customInfo.mMaxNativeLogcatLineCount;
                    if (i8 != i9) {
                        customInfo2.mMaxNativeLogcatLineCount = i9;
                        if (C23673b.f73915d) {
                            JNIBridge.set(15, i9);
                        }
                        i2++;
                    }
                    int i10 = customInfo2.mMaxJavaLogcatLineCount;
                    int i11 = customInfo.mMaxJavaLogcatLineCount;
                    if (i10 != i11) {
                        customInfo2.mMaxJavaLogcatLineCount = i11;
                        i2++;
                    }
                    int i12 = customInfo2.mMaxUnexpLogcatLineCount;
                    int i13 = customInfo.mMaxUnexpLogcatLineCount;
                    if (i12 != i13) {
                        customInfo2.mMaxUnexpLogcatLineCount = i13;
                        if (C23673b.f73915d) {
                            JNIBridge.set(16, i13);
                        }
                        i2++;
                    }
                    int i14 = customInfo2.mMaxAnrLogcatLineCount;
                    int i15 = customInfo.mMaxAnrLogcatLineCount;
                    if (i14 != i15) {
                        customInfo2.mMaxAnrLogcatLineCount = i15;
                        if (C23673b.f73915d) {
                            JNIBridge.set(31, i15);
                        }
                        i2++;
                    }
                    boolean z11 = customInfo2.mZipLog;
                    boolean z12 = customInfo.mZipLog;
                    if (z11 != z12) {
                        customInfo2.mZipLog = z12;
                        i2++;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (m81449a(customInfo.mZippedLogExtension, customInfo2.mZippedLogExtension)) {
                        z2 = z;
                    } else {
                        customInfo2.mZippedLogExtension = customInfo.mZippedLogExtension;
                        i2++;
                    }
                    if (z2 && C23673b.f73915d) {
                        JNIBridge.nativeSet(3, customInfo2.mZipLog ? 1L : 0L, customInfo2.mZippedLogExtension, null);
                    }
                    int i16 = customInfo2.mLogMaxBytesLimit;
                    int i17 = customInfo.mLogMaxBytesLimit;
                    if (i16 != i17) {
                        customInfo2.mLogMaxBytesLimit = i17;
                        if (C23673b.f73915d) {
                            JNIBridge.set(4, i17);
                        }
                        i2++;
                    }
                    boolean z13 = customInfo2.mEncryptLog;
                    boolean z14 = customInfo.mEncryptLog;
                    if (z13 != z14) {
                        customInfo2.mEncryptLog = z14;
                        i2++;
                    }
                    boolean z15 = customInfo2.mSyncUploadSetupCrashLogs;
                    boolean z16 = customInfo.mSyncUploadSetupCrashLogs;
                    if (z15 != z16) {
                        customInfo2.mSyncUploadSetupCrashLogs = z16;
                        i2++;
                    }
                    boolean z17 = customInfo2.mSyncUploadLogs;
                    boolean z18 = customInfo.mSyncUploadLogs;
                    if (z17 != z18) {
                        customInfo2.mSyncUploadLogs = z18;
                        i2++;
                    }
                    int i18 = customInfo2.mMaxCustomLogFilesCount;
                    int i19 = customInfo.mMaxCustomLogFilesCount;
                    if (i18 != i19) {
                        customInfo2.mMaxCustomLogFilesCount = i19;
                        i2++;
                    }
                    boolean z19 = customInfo2.mOmitJavaCrash;
                    boolean z20 = customInfo.mOmitJavaCrash;
                    if (z19 != z20) {
                        customInfo2.mOmitJavaCrash = z20;
                        i2++;
                    }
                    int i20 = customInfo2.mLogMaxUploadBytesLimit;
                    int i21 = customInfo.mLogMaxUploadBytesLimit;
                    if (i20 != i21) {
                        customInfo2.mLogMaxUploadBytesLimit = i21;
                        i2++;
                    }
                    long j = customInfo2.mMaxUploadBytesPerDay;
                    long j2 = customInfo.mMaxUploadBytesPerDay;
                    if (j != j2) {
                        customInfo2.mMaxUploadBytesPerDay = j2;
                        i2++;
                    }
                    int i22 = customInfo2.mMaxUploadBuiltinLogCountPerDay;
                    int i23 = customInfo.mMaxUploadBuiltinLogCountPerDay;
                    if (i22 != i23) {
                        customInfo2.mMaxUploadBuiltinLogCountPerDay = i23;
                        i2++;
                    }
                    int i24 = customInfo2.mMaxUploadCustomLogCountPerDay;
                    int i25 = customInfo.mMaxUploadCustomLogCountPerDay;
                    if (i24 != i25) {
                        customInfo2.mMaxUploadCustomLogCountPerDay = i25;
                        i2++;
                    }
                    int i26 = customInfo2.mMaxCustomLogCountPerTypePerDay;
                    int i27 = customInfo.mMaxCustomLogCountPerTypePerDay;
                    if (i26 != i27) {
                        customInfo2.mMaxCustomLogCountPerTypePerDay = i27;
                        i2++;
                    }
                    int i28 = customInfo2.mMaxAnrLogCountPerProcess;
                    int i29 = customInfo.mMaxAnrLogCountPerProcess;
                    if (i28 != i29) {
                        customInfo2.mMaxAnrLogCountPerProcess = i29;
                        if (C23673b.f73915d) {
                            JNIBridge.set(32, f74026b.mMaxAnrLogCountPerProcess);
                        }
                        i2++;
                    }
                    boolean z21 = customInfo2.mCallJavaDefaultHandler;
                    boolean z22 = customInfo.mCallJavaDefaultHandler;
                    if (z21 != z22) {
                        customInfo2.mCallJavaDefaultHandler = z22;
                        i2++;
                    }
                    boolean z23 = customInfo2.mCallNativeDefaultHandler;
                    boolean z24 = customInfo.mCallNativeDefaultHandler;
                    if (z23 != z24) {
                        customInfo2.mCallNativeDefaultHandler = z24;
                        i2++;
                        if (C23673b.f73915d) {
                            JNIBridge.set(5, f74026b.mCallNativeDefaultHandler);
                        }
                    }
                    boolean z25 = customInfo2.mDumpUserSolibBuildId;
                    boolean z26 = customInfo.mDumpUserSolibBuildId;
                    if (z25 != z26) {
                        customInfo2.mDumpUserSolibBuildId = z26;
                        i2++;
                        if (C23673b.f73915d) {
                            JNIBridge.set(6, f74026b.mDumpUserSolibBuildId);
                        }
                    }
                    boolean z27 = customInfo2.mDumpHprofDataForJavaOOM;
                    boolean z28 = customInfo.mDumpHprofDataForJavaOOM;
                    if (z27 != z28) {
                        customInfo2.mDumpHprofDataForJavaOOM = z28;
                        i2++;
                    }
                    boolean z29 = customInfo2.mRenameFileToDefaultName;
                    boolean z30 = customInfo.mRenameFileToDefaultName;
                    if (z29 != z30) {
                        customInfo2.mRenameFileToDefaultName = z30;
                        i2++;
                    }
                    boolean z31 = customInfo2.mAutoDeleteOldVersionStats;
                    boolean z32 = customInfo.mAutoDeleteOldVersionStats;
                    if (z31 != z32) {
                        customInfo2.mAutoDeleteOldVersionStats = z32;
                        i2++;
                    }
                    int i30 = customInfo2.mFdDumpMinLimit;
                    int i31 = customInfo.mFdDumpMinLimit;
                    if (i30 != i31) {
                        customInfo2.mFdDumpMinLimit = i31;
                        if (C23673b.f73915d) {
                            JNIBridge.set(10, i31);
                        }
                        i2++;
                    }
                    int i32 = customInfo2.mThreadsDumpMinLimit;
                    int i33 = customInfo.mThreadsDumpMinLimit;
                    if (i32 != i33) {
                        customInfo2.mThreadsDumpMinLimit = i33;
                        if (C23673b.f73915d) {
                            JNIBridge.set(22, i33);
                        }
                        i2++;
                    }
                    int i34 = customInfo2.mInfoUpdateInterval;
                    int i35 = customInfo.mInfoUpdateInterval;
                    if (i34 != i35) {
                        if (i34 <= 0 && i35 > 0) {
                            C23664a.m81008a(false);
                        }
                        customInfo2.mInfoUpdateInterval = customInfo.mInfoUpdateInterval;
                        i2++;
                    }
                    int i36 = customInfo2.mInfoSaveFrequency;
                    int i37 = customInfo.mInfoSaveFrequency;
                    if (i36 != i37) {
                        customInfo2.mInfoSaveFrequency = i37;
                        i2++;
                    }
                    long j3 = customInfo2.mDisableBackgroundSignals;
                    long j4 = customInfo.mDisableBackgroundSignals;
                    if (j3 != j4) {
                        customInfo2.mDisableBackgroundSignals = j4;
                        if (C23673b.f73915d) {
                            JNIBridge.set(9, j4);
                        }
                        i2++;
                    }
                    boolean z33 = customInfo2.mEnableStatReport;
                    boolean z34 = customInfo.mEnableStatReport;
                    if (z33 != z34) {
                        customInfo2.mEnableStatReport = z34;
                        if (z34) {
                            C23676e.m81244B();
                        }
                        i2++;
                    }
                    boolean z35 = customInfo2.mIsInternational;
                    boolean z36 = customInfo.mIsInternational;
                    if (z35 != z36) {
                        customInfo2.mIsInternational = z36;
                        if (C23673b.f73915d) {
                            JNIBridge.set(23, z36);
                        }
                        C23676e.m81353l();
                        C23668d.m81058c();
                        C23672h.m81144k();
                        i2++;
                    }
                    boolean z37 = customInfo2.mAutoDetectLifeCycle;
                    boolean z38 = customInfo.mAutoDetectLifeCycle;
                    if (z37 != z38) {
                        customInfo2.mAutoDetectLifeCycle = z38;
                        if (z38) {
                            C23673b.m81160C();
                        }
                        i2++;
                    }
                    boolean z39 = customInfo2.mMonitorBattery;
                    boolean z40 = customInfo.mMonitorBattery;
                    if (z39 != z40) {
                        customInfo2.mMonitorBattery = z40;
                        C23676e.m81319c(C23673b.m81159B());
                        i2++;
                    }
                    int i38 = customInfo2.mUnexpSubTypes;
                    int i39 = customInfo.mUnexpSubTypes;
                    if (i38 != i39) {
                        customInfo2.mUnexpSubTypes = i39;
                        i2++;
                    }
                    boolean z41 = customInfo2.mEnableMemoryGroup;
                    boolean z42 = customInfo.mEnableMemoryGroup;
                    if (z41 != z42) {
                        customInfo2.mEnableMemoryGroup = z42;
                        if (C23673b.f73915d) {
                            JNIBridge.set(35, z42);
                        }
                        i2++;
                    }
                    boolean z43 = customInfo2.mEnableLibcMallocDetail;
                    boolean z44 = customInfo.mEnableLibcMallocDetail;
                    if (z43 != z44) {
                        customInfo2.mEnableLibcMallocDetail = z44;
                        if (C23673b.f73915d) {
                            JNIBridge.set(36, z44);
                        }
                        i2++;
                    }
                    String str4 = customInfo2.mLibcMallocDetailConfig;
                    String str5 = customInfo.mLibcMallocDetailConfig;
                    if (str4 != str5) {
                        customInfo2.mLibcMallocDetailConfig = str5;
                        if (C23673b.f73915d) {
                            JNIBridge.set(131, str5);
                        }
                        i2++;
                    }
                    i = i2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return i;
    }
}
