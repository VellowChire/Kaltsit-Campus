package com.p1574uc.webview.export.multiprocess;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import com.p1574uc.webview.export.media.MessageID;
import com.p1574uc.webview.export.multiprocess.IChildProcessSetup;
import com.p1574uc.webview.export.multiprocess.helper.C23739b;
import com.p1574uc.webview.export.multiprocess.helper.C23740c;
import com.p1574uc.webview.export.multiprocess.helper.C23742e;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class SandboxedProcessService extends Service {

    /* JADX INFO: renamed from: l */
    private static int f74239l;

    /* JADX INFO: renamed from: a */
    boolean f74240a;

    /* JADX INFO: renamed from: b */
    boolean f74241b;

    /* JADX INFO: renamed from: c */
    Constructor<?> f74242c;

    /* JADX INFO: renamed from: d */
    Method f74243d;

    /* JADX INFO: renamed from: e */
    Method f74244e;

    /* JADX INFO: renamed from: f */
    Method f74245f;

    /* JADX INFO: renamed from: g */
    IBinder f74246g;

    /* JADX INFO: renamed from: h */
    Object f74247h;

    /* JADX INFO: renamed from: i */
    Intent f74248i;

    /* JADX INFO: renamed from: j */
    private long[] f74249j = {0, 0, 0};

    /* JADX INFO: renamed from: k */
    private final IChildProcessSetup.Stub f74250k = new IChildProcessSetup.Stub() { // from class: com.uc.webview.export.multiprocess.SandboxedProcessService.1
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v0 */
        /* JADX WARN: Type inference failed for: r12v13 */
        /* JADX WARN: Type inference failed for: r15v0, types: [android.content.Context, com.uc.webview.export.multiprocess.SandboxedProcessService, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.ClassLoader] */
        /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Class, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v36 */
        /* JADX WARN: Type inference failed for: r2v37 */
        /* JADX WARN: Type inference failed for: r2v43 */
        /* JADX WARN: Type inference failed for: r2v9 */
        /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.StringBuilder] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.p1574uc.webview.export.multiprocess.IChildProcessSetup
        @Api
        public IBinder preSetupConnection(Bundle bundle) {
            ParcelFileDescriptor[] parcelFileDescriptorArr;
            ParcelFileDescriptor[] parcelFileDescriptorArr2;
            int i;
            long j;
            ?? r2;
            ?? r22;
            Class<?> cls;
            boolean z;
            ClassLoader classLoaderM81738a;
            boolean z2;
            C23740c.m81754b("Service", "preSetupConnection - %s", C23742e.m81761a(bundle));
            if (SandboxedProcessService.this.f74248i.getExtras() == null) {
                SandboxedProcessService.this.f74248i.putExtras(bundle);
                SandboxedProcessService.this.m81728b();
            }
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundle.getParcelable("dex.fd");
            Parcelable[] parcelableArray = bundle.getParcelableArray("lib.fd");
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) bundle.getParcelable("crash.fd");
            if (parcelableArray != null) {
                ParcelFileDescriptor[] parcelFileDescriptorArr3 = new ParcelFileDescriptor[parcelableArray.length];
                System.arraycopy(parcelableArray, 0, parcelFileDescriptorArr3, 0, parcelableArray.length);
                parcelFileDescriptorArr = parcelFileDescriptorArr3;
            } else {
                parcelFileDescriptorArr = null;
            }
            C23740c.m81754b("Service", "preSetupConnection, dex.fd: %s , lib.fd: %s, crash.fd: %s", C23742e.m81762a(parcelFileDescriptor), C23742e.m81765a(parcelFileDescriptorArr), C23742e.m81762a(parcelFileDescriptor2));
            try {
                ?? r15 = SandboxedProcessService.this;
                if (!r15.f74240a) {
                    r15.f74241b = C23739b.m81742a();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C23740c.m81754b("Service", "doInit 0/3 - setCrashSdkHostFd(%s)...", C23742e.m81762a(parcelFileDescriptor2));
                    SandboxedProcessService.m81727a(parcelFileDescriptor2);
                    long jM81731a = r15.m81731a(0, jCurrentTimeMillis);
                    C23740c.m81754b("Service", "doInit 1/3 - initServiceClassIfNeeded(%s)...", C23742e.m81762a(parcelFileDescriptor));
                    String stringExtra = r15.f74248i.getStringExtra("dex.path");
                    String stringExtra2 = r15.f74248i.getStringExtra("odex.path");
                    String stringExtra3 = r15.f74248i.getStringExtra("lib.path");
                    String stringExtra4 = r15.f74248i.getStringExtra("source.dir");
                    String stringExtra5 = r15.f74248i.getStringExtra("source.dir.prior");
                    boolean booleanExtra = r15.f74248i.getBooleanExtra("dex.dlloader.enable", false);
                    if (stringExtra == null || stringExtra.length() == 0) {
                        parcelFileDescriptorArr2 = parcelFileDescriptorArr;
                        i = 1;
                        j = jM81731a;
                        r2 = 0;
                    } else {
                        try {
                        } catch (Throwable th) {
                            C23740c.m81749a("Service", "DexFile(" + stringExtra5 + ") exception", th);
                        }
                        DexFile dexFile = (r15.f74241b && stringExtra5 != null && new File(stringExtra5).exists()) ? new DexFile(stringExtra5) : null;
                        try {
                            parcelFileDescriptorArr2 = parcelFileDescriptorArr;
                            j = jM81731a;
                            z = true;
                            z2 = true;
                            try {
                                classLoaderM81738a = C23736a.m81738a(stringExtra, stringExtra2, stringExtra3, r15.getClass().getClassLoader(), parcelFileDescriptor, dexFile == null ? stringExtra4 : stringExtra5, dexFile, booleanExtra);
                            } catch (Throwable th2) {
                                th = th2;
                                r15.m81735a("new DexFileClassLoader failed.", th);
                                classLoaderM81738a = null;
                                z2 = z;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            parcelFileDescriptorArr2 = parcelFileDescriptorArr;
                            z = true;
                            j = jM81731a;
                        }
                        if (parcelFileDescriptor != null && r15.f74241b) {
                            r15.f74248i.putExtra("isolated", z2);
                        }
                        r2 = classLoaderM81738a;
                        i = z2;
                    }
                    try {
                        if (r2 != 0) {
                            cls = Class.forName("org.chromium.content.app.ContentChildProcessService", false, r2);
                        } else {
                            cls = Class.forName("org.chromium.content.app.ContentChildProcessService");
                        }
                        r2 = cls;
                        r22 = r2;
                    } catch (Throwable th4) {
                        StringBuilder sb = new StringBuilder("Class.forName(org.chromium.content.app.ContentChildProcessService");
                        sb.append(r2 == 0 ? "" : ", ".concat(String.valueOf((Object) r2)));
                        sb.append(") failed.");
                        r15.m81735a(sb.toString(), th4);
                        r22 = 0;
                    }
                    r15.f74242c = r15.m81733a(r22);
                    r15.f74243d = r15.m81734a(r22, MessageID.onDestroy, new Class[0]);
                    Class[] clsArr = new Class[2];
                    clsArr[0] = Context.class;
                    clsArr[i] = ParcelFileDescriptor[].class;
                    r15.f74245f = r15.m81734a(r22, "initializeEngine", clsArr);
                    Class[] clsArr2 = new Class[i];
                    clsArr2[0] = Intent.class;
                    r15.f74244e = r15.m81734a(r22, "onBind", clsArr2);
                    try {
                        r15.f74247h = r15.f74242c.newInstance(new Object[0]);
                    } catch (Exception e) {
                        r15.m81735a("init service class with " + r22 + " failed", e);
                    }
                    long jM81731a2 = r15.m81731a(i, j);
                    Object[] objArr = new Object[i];
                    objArr[0] = C23742e.m81765a(parcelFileDescriptorArr2);
                    C23740c.m81754b("Service", "doInit 2/3 - doInitService(%s)...", objArr);
                    if (r15.f74247h == null) {
                        r15.m81735a("doInitService: Service instance is null", new RuntimeException("Service instance is null"));
                    }
                    try {
                        Method method = r15.f74245f;
                        Object obj = r15.f74247h;
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = r15.getApplicationContext();
                        objArr2[i] = parcelFileDescriptorArr2;
                        method.invoke(obj, objArr2);
                    } catch (Exception e2) {
                        r15.m81735a("doInitService: invoke " + r15.f74245f + " of " + r15.f74247h + " failed.", e2);
                    }
                    try {
                        r15.f74248i.putExtra("initTimes", r15.m81732a());
                        Object[] objArr3 = new Object[2];
                        Intent intent = r15.f74248i;
                        objArr3[0] = intent;
                        objArr3[i] = C23742e.m81761a(intent.getExtras());
                        C23740c.m81754b("Service", "doInitService, intent: %s, extras: %s", objArr3);
                        Method method2 = r15.f74244e;
                        Object obj2 = r15.f74247h;
                        Object[] objArr4 = new Object[i];
                        objArr4[0] = r15.f74248i;
                        r15.f74246g = (IBinder) method2.invoke(obj2, objArr4);
                    } catch (Exception e3) {
                        r15.m81735a("doInitService: invoke onBind failed.", e3);
                    }
                    r15.m81731a(2, jM81731a2);
                    Object[] objArr5 = new Object[i];
                    objArr5[0] = r15.m81732a();
                    C23740c.m81754b("Service", "doInit done - times: %s", objArr5);
                    if (r15.f74247h != null) {
                        C23740c.m81754b("Service", "main process version: %s, %s", r15.f74248i.getStringExtra("info.sdk.version"), r15.f74248i.getStringExtra("info.core.version"));
                    }
                    r15.m81736a(C23740c.f74258a, false);
                    r15.f74240a = i;
                }
                return SandboxedProcessService.this.f74246g;
            } catch (Throwable th5) {
                C23740c.m81753b("Service", "preSetupConnection.init exception", th5);
                throw th5;
            }
        }
    };

    /* JADX INFO: renamed from: a */
    public final long m81731a(int i, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f74249j[i] = jCurrentTimeMillis - j;
        return jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: a */
    public final String m81732a() {
        return String.format(Locale.getDefault(), "i0.%d,i1.%d,i2.%d", Long.valueOf(this.f74249j[0]), Long.valueOf(this.f74249j[1]), Long.valueOf(this.f74249j[2]));
    }

    /* JADX INFO: renamed from: a */
    private static Object m81726a(String str) {
        try {
            Method declaredMethod = Class.forName(str).getDeclaredMethod("getInstance", new Class[0]);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81727a(ParcelFileDescriptor parcelFileDescriptor) {
        Method declaredMethod;
        if (parcelFileDescriptor == null) {
            C23740c.m81752b("Service", "setCrashSdkHostFd: crashFd is null");
            return;
        }
        String str = "com.uc.crashsdk.export.CrashApi";
        Object objM81726a = m81726a("com.uc.crashsdk.export.CrashApi");
        if (objM81726a == null) {
            str = "com.uc2.crashsdk.export.CrashApi";
            objM81726a = m81726a("com.uc2.crashsdk.export.CrashApi");
        }
        if (objM81726a == null) {
            C23740c.m81752b("Service", "setCrashSdkHostFd: api is null");
            return;
        }
        try {
            Class<?> cls = Class.forName(str);
            try {
                declaredMethod = cls.getDeclaredMethod("setHostFd", ParcelFileDescriptor.class);
            } catch (Throwable unused) {
                declaredMethod = cls.getDeclaredMethod("setIsolatedHostFd", ParcelFileDescriptor.class);
            }
            declaredMethod.invoke(objM81726a, parcelFileDescriptor);
        } catch (Throwable th) {
            C23740c.m81749a("Service", "setCrashSdkHostFd: init crashsdk failed.", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m81735a(String str, Throwable th) {
        C23740c.m81753b("Service", str, th);
        m81736a(true, true);
        throw new Error(str, th);
    }

    @Override // android.app.Service
    @Api
    public void onCreate() {
        super.onCreate();
        C23740c.m81748a("Service", "onCreate");
    }

    @Override // android.app.Service
    @Api
    public IBinder onBind(Intent intent) {
        C23740c.m81754b("Service", "onBind - intent: %s, extras: %s", intent, C23742e.m81761a(intent.getExtras()));
        this.f74248i = intent;
        stopSelf();
        m81728b();
        return this.f74250k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m81728b() {
        Intent intent = this.f74248i;
        if (intent.getExtras() == null) {
            C23740c.m81748a("Service", "tryToHandleIntent - extras is null(maybe in pre startup mode), init delay");
            return;
        }
        C23740c.f74258a = intent.getBooleanExtra("log.enable", false);
        String stringExtra = intent.getStringExtra("org.chromium.base.process_launcher.proc_type");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = DXMonitorConstant.DX_MONITOR_RENDER;
        }
        String stringExtra2 = intent.getStringExtra("org.chromium.base.process_launcher.browser_proc_name");
        if (TextUtils.isEmpty(stringExtra2)) {
            stringExtra2 = "Unknown";
        }
        C23740c.m81747a(stringExtra, intent.getIntExtra("proc.id", 0), intent.getIntExtra("org.chromium.base.process_launcher.browser_proc_pid", 0));
        int i = f74239l + 1;
        f74239l = i;
        C23740c.m81754b("Service", "tryToHandleIntent - %s, call count %d, %s", stringExtra2, Integer.valueOf(i), intent);
    }

    @Override // android.app.Service
    @Api
    public void onDestroy() {
        C23740c.m81748a("Service", "SandboxedProcessService.onDestroy");
        super.onDestroy();
        if (this.f74246g != null) {
            Method method = this.f74243d;
            if (method != null) {
                try {
                    method.invoke(this.f74247h, new Object[0]);
                } catch (Throwable th) {
                    C23740c.m81753b("Service", "onDestroy: onDestroy failed.", th);
                }
            }
            this.f74247h = null;
            this.f74246g = null;
        }
        System.exit(0);
    }

    /* JADX INFO: renamed from: a */
    public final void m81736a(boolean z, boolean z2) {
        String[] stringArrayExtra;
        String stringExtra = this.f74248i.getStringExtra("dex.path");
        String stringExtra2 = this.f74248i.getStringExtra("odex.path");
        String stringExtra3 = this.f74248i.getStringExtra("lib.path");
        String stringExtra4 = this.f74248i.getStringExtra("source.dir");
        String stringExtra5 = this.f74248i.getStringExtra("source.dir.prior");
        C23740c.m81754b("Service", "core info:\n        dexPath: %s\n       odexPath: %s\n        libPath: %s\n      sourceDir: %s\n sourceDirPrior: %s\n     isIsolated: %b", stringExtra, stringExtra2, stringExtra3, stringExtra4, stringExtra5, Boolean.valueOf(this.f74241b));
        if (!z || this.f74241b) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(stringExtra);
        arrayList.add(stringExtra2);
        arrayList.add(stringExtra4);
        arrayList.add(stringExtra5);
        arrayList.add(stringExtra3);
        if (!TextUtils.isEmpty(stringExtra3) && !stringExtra3.equals(getApplicationInfo().nativeLibraryDir) && (stringArrayExtra = this.f74248i.getStringArrayExtra("info.core.libs")) != null) {
            for (String str : stringArrayExtra) {
                if (!TextUtils.isEmpty(str)) {
                    if (str.endsWith(".so")) {
                        arrayList.add(new File(stringExtra3, str).getPath());
                    } else {
                        arrayList.add(new File(stringExtra3, "lib" + str + ".so").getPath());
                    }
                }
            }
        }
        C23742e.m81768a("Service", (ArrayList<String>) arrayList, z2);
    }

    /* JADX INFO: renamed from: a */
    public final Constructor<?> m81733a(Class<?> cls) {
        Constructor<?> declaredConstructor;
        try {
            try {
                declaredConstructor = cls.getConstructor(new Class[0]);
            } catch (Throwable unused) {
                declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            }
            declaredConstructor.setAccessible(true);
            return declaredConstructor;
        } catch (Throwable th) {
            m81735a("getConstructor from " + cls + " failure", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Method m81734a(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return C23742e.m81766a(cls, str, clsArr);
        } catch (Throwable th) {
            m81735a("method " + str + " not found in class " + cls, th);
            return null;
        }
    }
}
