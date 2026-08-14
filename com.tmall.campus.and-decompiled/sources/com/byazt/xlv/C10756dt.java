package com.byazt.xlv;

import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.byazt.hwu.C8185t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xlv.C10757i;
import com.byazt.ydj.C10894mj;
import com.byazt.ydj.C10898y;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.io.FileDescriptor;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.xlv.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1009, 71})
public class C10756dt implements C10757i.vf {

    /* JADX INFO: renamed from: a */
    public static volatile Object f49187a;

    /* JADX INFO: renamed from: vf */
    public static volatile IBinder f49188vf;

    /* JADX INFO: renamed from: com.byazt.xlv.dt$vf */
    public interface vf {
    }

    /* JADX INFO: renamed from: vf */
    private static String[] m52796vf(String... strArr) {
        return strArr;
    }

    @Override // com.byazt.xlv.C10757i.vf
    /* JADX INFO: renamed from: vf */
    public boolean mo52797vf(String str, int i) {
        m52790vf();
        m52780a(str, i);
        boolean zM52794vf = m52794vf("speed", str, i);
        m52783t(str, i);
        return zM52794vf;
    }

    /* JADX INFO: renamed from: vf */
    private static void m52790vf() {
        PackageManager packageManager;
        Field fieldM52789vf;
        IBinder iBinderAsBinder;
        if (f49188vf == null && (fieldM52789vf = m52789vf((packageManager = Zeus.getAppApplication().getPackageManager()), "mPM")) != null) {
            Object objM52787vf = m52787vf(fieldM52789vf, packageManager);
            f49187a = objM52787vf;
            if ((objM52787vf instanceof IInterface) && (iBinderAsBinder = ((IInterface) f49187a).asBinder()) != null) {
                f49188vf = iBinderAsBinder;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m52794vf(String str, String str2, int i) {
        String strM37080i = C8185t.m37080i(str2, i);
        String str3 = C8185t.m37092y(str2, i) + File.separator + C10755a.m52774vf(strM37080i);
        for (int i2 = 1; i2 <= 3; i2++) {
            m52793vf(m52795vf(str), (vf) null);
            if (C10755a.m52776vf(str3)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static void m52780a(String str, int i) {
        if (str == null) {
            return;
        }
        String strM37075a = C8185t.m37075a(str, i);
        String strM37080i = C8185t.m37080i(str, i);
        m52791vf(strM37075a, strM37080i);
        m52792vf(Zeus.getAppApplication().getPackageName(), strM37080i, C10755a.m52773vf());
    }

    /* JADX INFO: renamed from: vf */
    private static void m52792vf(String str, String str2, String str3) {
        int i = Build.VERSION.SDK_INT;
        if (i == 30) {
            m52782a(str, str2, str3);
        } else if (i == 29) {
            m52784t(str, str2, str3);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m52782a(String str, String str2, String str3) {
        if (f49187a == null || str == null || str2 == null || str3 == null) {
            return;
        }
        m52786vf(f49187a, "notifyDexLoad", new Object[]{str, Collections.singletonMap(str2, "PCL[]"), str3}, new Class[]{String.class, Map.class, String.class});
    }

    /* JADX INFO: renamed from: t */
    private static void m52784t(String str, String str2, String str3) {
        if (f49187a == null || str == null || str2 == null || str3 == null) {
            return;
        }
        m52786vf(f49187a, "notifyDexLoad", new Object[]{str, Collections.singletonList("dalvik.system.DexClassLoader"), Collections.singletonList(str2), str3}, new Class[]{String.class, List.class, List.class, String.class});
    }

    /* JADX INFO: renamed from: t */
    private static void m52783t(String str, int i) {
        if (str == null) {
            return;
        }
        m52781a(C8185t.m37082mj(str, i), C8185t.m37091w(str, i));
        m52779a(C8185t.m37080i(str, i));
        m52778a();
    }

    /* JADX INFO: renamed from: a */
    private static void m52778a() {
        m52793vf(m52785t(), (vf) null);
    }

    /* JADX INFO: renamed from: vf */
    private static void m52793vf(String[] strArr, vf vfVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        parcelObtain.writeFileDescriptor(FileDescriptor.in);
        parcelObtain.writeFileDescriptor(FileDescriptor.out);
        parcelObtain.writeFileDescriptor(FileDescriptor.err);
        parcelObtain.writeStringArray(strArr);
        parcelObtain.writeStrongBinder(null);
        new a(vfVar).writeToParcel(parcelObtain, 0);
        try {
            f49188vf.transact(1598246212, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } catch (Exception unused) {
        } catch (Throwable th) {
            parcelObtain.recycle();
            parcelObtain2.recycle();
            throw th;
        }
        parcelObtain.recycle();
        parcelObtain2.recycle();
    }

    /* JADX INFO: renamed from: vf */
    private static String[] m52795vf(String str) {
        return m52796vf(AtomString.ATOM_EXT_compile, "-m", str, "-f", "--secondary-dex", Zeus.getAppApplication().getPackageName());
    }

    /* JADX INFO: renamed from: t */
    private static String[] m52785t() {
        return m52796vf("reconcile-secondary-dex-files", Zeus.getAppApplication().getPackageName());
    }

    /* JADX INFO: renamed from: vf */
    private static void m52791vf(String str, String str2) {
        try {
            C10898y.m53200vf(str, str2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m52781a(String str, String str2) {
        try {
            C10894mj.m53187vf(str, str2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m52779a(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: com.byazt.xlv.dt$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 1009, 494})
    public static class a extends ResultReceiver {

        /* JADX INFO: renamed from: vf */
        public vf f49189vf;

        public a(vf vfVar) {
            super(null);
            this.f49189vf = vfVar;
        }

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i, Bundle bundle) {
            super.onReceiveResult(i, bundle);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Field m52789vf(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        return m52788vf(obj.getClass(), str);
    }

    /* JADX INFO: renamed from: vf */
    public static Field m52788vf(Class<?> cls, String str) {
        return FieldUtils.getField(cls, str);
    }

    /* JADX INFO: renamed from: vf */
    public static Object m52787vf(Field field, Object obj) {
        try {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            Object obj2 = field.get(obj);
            field.setAccessible(false);
            return obj2;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Object m52786vf(Object obj, String str, Object[] objArr, Class<?>[] clsArr) {
        try {
            return MethodUtils.invokeMethod(obj, str, objArr, clsArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
