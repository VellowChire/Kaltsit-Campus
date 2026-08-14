package com.anythink.odopt.p222a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.odopt.api.ATOaidBindHandler;
import com.anythink.odopt.p222a.p223a.C5553b;
import com.anythink.odopt.p222a.p223a.C5555d;
import com.anythink.odopt.p222a.p223a.C5559h;
import com.anythink.odopt.p222a.p223a.C5562k;
import com.anythink.odopt.p222a.p223a.C5564m;
import com.anythink.odopt.p222a.p223a.C5565n;
import com.anythink.odopt.p222a.p223a.C5566o;
import com.anythink.odopt.p222a.p223a.C5568q;
import com.anythink.odopt.p222a.p223a.C5571t;
import com.anythink.odopt.p222a.p223a.C5572u;
import com.anythink.odopt.p222a.p223a.C5574w;
import com.anythink.odopt.p222a.p223a.ServiceConnectionC5554c;
import com.anythink.odopt.p222a.p223a.ServiceConnectionC5557f;
import com.anythink.odopt.p225b.C5577a;
import com.bun.miitmdid.interfaces.IdSupplier;
import java.lang.reflect.Method;
import java.util.Arrays;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.anythink.odopt.a.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5575b {
    /* JADX INFO: renamed from: a */
    public static void m17134a(Context context, InterfaceC5547a interfaceC5547a) {
        String strM17139b;
        try {
            strM17139b = m17139b(context);
            try {
            } catch (Throwable th) {
                th = th;
                if (TextUtils.isEmpty(strM17139b)) {
                    C5577a.m17148a(5, th.getMessage());
                }
            }
        } catch (Throwable th2) {
            th = th2;
            strM17139b = "";
        }
        if (!TextUtils.isEmpty(strM17139b)) {
            interfaceC5547a.mo17049a(strM17139b, false);
            return;
        }
        String str = Build.MANUFACTURER;
        String strM17133a = m17133a("ro.build.freeme.label");
        if (!TextUtils.isEmpty(strM17133a) && strM17133a.equalsIgnoreCase("FREEMEOS")) {
            str = "FERRMEOS";
        } else {
            String strM17133a2 = m17133a("ro.ssui.product");
            if (!TextUtils.isEmpty(strM17133a2) && !strM17133a2.equalsIgnoreCase("unknown")) {
                str = "SSUI";
            } else {
                String strM17133a3 = m17133a("ro.build.freeme.label");
                if (!TextUtils.isEmpty(strM17133a3) && !strM17133a3.equalsIgnoreCase("unknown")) {
                    str = "FREEME";
                } else if (m17138a(context)) {
                    str = "COOLPAD";
                } else if (m17133a("ro.odm.manufacturer").equalsIgnoreCase("PRIZE")) {
                    str = "COOLSEA";
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            String upperCase = str.toUpperCase();
            if (!Arrays.asList("ASUS", "HUAWEI", "OPPO", "ONEPLUS", "SAMSUNG", "MEIZU", "MOTOLORA", "LENOVO", "FREEME", "COOLPAD", "COOLSEA", RomHelper.MANUFACTURER_HONOR, "REALME").contains(upperCase)) {
                if ("VIVO".equals(upperCase)) {
                    strM17139b = new C5572u(context).m17129a();
                } else if ("NUBIA".equals(upperCase)) {
                    strM17139b = new C5565n(context).m17110a();
                } else {
                    ATOaidBindHandler.handleInitOaidBind(context, interfaceC5547a);
                }
            } else {
                C5185d.m14395a().m14404a(new AnonymousClass1(interfaceC5547a, context, upperCase));
            }
        }
        if (TextUtils.isEmpty(strM17139b)) {
            return;
        }
        interfaceC5547a.mo17049a(strM17139b, false);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m17137a() {
        String strM17133a = m17133a("ro.build.freeme.label");
        return !TextUtils.isEmpty(strM17133a) && strM17133a.equalsIgnoreCase("FREEMEOS");
    }

    /* JADX INFO: renamed from: b */
    private static boolean m17141b() {
        String strM17133a = m17133a("ro.ssui.product");
        return (TextUtils.isEmpty(strM17133a) || strM17133a.equalsIgnoreCase("unknown")) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m17143c() {
        String strM17133a = m17133a("ro.build.freeme.label");
        return (TextUtils.isEmpty(strM17133a) || strM17133a.equalsIgnoreCase("unknown")) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m17138a(Context context) {
        try {
            context.getPackageManager().getPackageInfo("com.coolpad.deviceidsupport", 0);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m17144d() {
        return m17133a("ro.odm.manufacturer").equalsIgnoreCase("PRIZE");
    }

    /* JADX INFO: renamed from: a */
    private static String m17133a(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "unknown");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.anythink.odopt.a.b$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC5547a f20288a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f20289b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f20290c;

        public AnonymousClass1(InterfaceC5547a interfaceC5547a, Context context, String str) {
            this.f20288a = interfaceC5547a;
            this.f20289b = context;
            this.f20290c = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x009e  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            InterfaceC5547a interfaceC5547a = new InterfaceC5547a() { // from class: com.anythink.odopt.a.b.1.1
                @Override // com.anythink.odopt.p222a.InterfaceC5547a
                /* JADX INFO: renamed from: a */
                public final void mo17049a(String str, boolean z) {
                    InterfaceC5547a interfaceC5547a2 = AnonymousClass1.this.f20288a;
                    if (interfaceC5547a2 != null) {
                        interfaceC5547a2.mo17049a(str, z);
                    }
                }

                @Override // com.anythink.odopt.p222a.InterfaceC5547a
                /* JADX INFO: renamed from: a */
                public final void mo17048a(String str) {
                    C5577a.m17148a(5, str);
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    ATOaidBindHandler.handleInitOaidBind(anonymousClass1.f20289b, anonymousClass1.f20288a);
                }
            };
            try {
                switch (this.f20290c) {
                    case "ASUS":
                        new C5553b(this.f20289b).m17067a(interfaceC5547a);
                        break;
                    case "OPPO":
                    case "ONEPLUS":
                    case "REALME":
                        if (!new C5566o(this.f20289b).m17117a(interfaceC5547a)) {
                            new C5568q(this.f20289b).m17124a(interfaceC5547a);
                            break;
                        }
                        break;
                    case "HUAWEI":
                        new C5559h(this.f20289b).m17087a(interfaceC5547a);
                        break;
                    case "SAMSUNG":
                        new C5571t(this.f20289b).m17128a(interfaceC5547a);
                        break;
                    case "LENOVO":
                    case "MOTOLORA":
                        new C5574w(this.f20289b).m17132a(interfaceC5547a);
                        break;
                    case "MEIZU":
                        new C5564m(this.f20289b).m17109a(interfaceC5547a);
                        break;
                    case "FREEME":
                        new ServiceConnectionC5557f(this.f20289b).m17076a(interfaceC5547a);
                        break;
                    case "COOLPAD":
                        new ServiceConnectionC5554c(this.f20289b).m17068a(interfaceC5547a);
                        break;
                    case "COOLSEA":
                        new C5555d(this.f20289b).m17069a(interfaceC5547a);
                        break;
                    case "HONOR":
                        new C5562k(this.f20289b).m17101a(interfaceC5547a);
                        break;
                    default:
                        ATOaidBindHandler.handleInitOaidBind(this.f20289b, this.f20288a);
                        break;
                }
            } catch (Throwable th) {
                C5577a.m17148a(5, th.getMessage());
                InterfaceC5547a interfaceC5547a2 = this.f20288a;
                if (interfaceC5547a2 != null) {
                    interfaceC5547a2.mo17048a(th.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m17135a(Context context, String str, InterfaceC5547a interfaceC5547a) {
        C5185d.m14395a().m14404a(new AnonymousClass1(interfaceC5547a, context, str));
    }

    /* JADX INFO: renamed from: b */
    private static void m17140b(Context context, InterfaceC5547a interfaceC5547a) {
        ATOaidBindHandler.handleInitOaidBind(context, interfaceC5547a);
    }

    /* JADX INFO: renamed from: a */
    private static void m17136a(IdSupplier idSupplier, InterfaceC5547a interfaceC5547a) {
        String oaid = idSupplier != null ? idSupplier.getOAID() : "";
        if (TextUtils.isEmpty(oaid)) {
            if (interfaceC5547a != null) {
                interfaceC5547a.mo17048a("No Support Oaid.");
            }
        } else if (interfaceC5547a != null) {
            interfaceC5547a.mo17049a(oaid, false);
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m17139b(Context context) {
        try {
            return new a(context).f20295a;
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: com.anythink.odopt.a.b$a */
    @SuppressLint({"PrivateApi"})
    public static final class a {

        /* JADX INFO: renamed from: b */
        private static Object f20292b;

        /* JADX INFO: renamed from: c */
        private static Class<?> f20293c;

        /* JADX INFO: renamed from: d */
        private static Method f20294d;

        /* JADX INFO: renamed from: a */
        final String f20295a;

        static {
            try {
                Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
                f20293c = cls;
                f20292b = cls.newInstance();
                f20294d = f20293c.getMethod("getOAID", Context.class);
            } catch (Throwable unused) {
            }
        }

        public a(Context context) {
            this.f20295a = m17145a(context, f20294d);
        }

        /* JADX INFO: renamed from: a */
        private static boolean m17146a() {
            return (f20293c == null || f20292b == null) ? false : true;
        }

        /* JADX INFO: renamed from: a */
        private static String m17145a(Context context, Method method) {
            Object obj = f20292b;
            if (obj == null || method == null) {
                return null;
            }
            try {
                Object objInvoke = method.invoke(obj, context);
                if (objInvoke != null) {
                    return (String) objInvoke;
                }
                return null;
            } catch (Throwable unused) {
                return null;
            }
        }
    }
}
