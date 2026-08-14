package com.byazt.p575oy;

import android.os.Bundle;
import android.util.SparseArray;
import androidx.annotation.Keep;
import com.byazt.odb.C9276vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p570oq.C9343a;
import com.byazt.p570oq.C9346vf;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9806g;
import com.byazt.p634rp.InterfaceC9826tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.kuaishou.weapon.p887p0.C13009t;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 37, 804})
public class AdSdkInitializerHolder implements InterfaceC9806g, Function {

    /* JADX INFO: renamed from: a */
    public static volatile Object f41575a;

    /* JADX INFO: renamed from: vf */
    public static volatile C9413t f41576vf;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(0)).intValue() != 1) {
            return null;
        }
        return getInitialInstance((Bundle) sparseArray.get(1));
    }

    @Keep
    public static Object getNewInstance(Bundle bundle) {
        InterfaceC9826tn interfaceC9826tn;
        if (f41576vf == null) {
            synchronized (AdSdkInitializerHolder.class) {
                try {
                    if (f41576vf == null) {
                        f41576vf = new C9413t(bundle);
                        if (C9414td.f41935vf.booleanValue() && (interfaceC9826tn = (InterfaceC9826tn) C9619dt.getService(C13009t.f54752m)) != null) {
                            f41575a = interfaceC9826tn.getDispatchAdSdkInitializer(bundle, f41576vf);
                        }
                    }
                } finally {
                }
            }
        }
        int iM44318vf = bundle.getInt("api_sdk_version", 0);
        if (iM44318vf == 0) {
            iM44318vf = m44318vf();
            C8826qa.m41135vf("wzj,通过反射取apiSdkVersion值=".concat(String.valueOf(iM44318vf)));
            if (iM44318vf == 0) {
                return null;
            }
        }
        C9276vf.m43836vf().m43838vf(iM44318vf);
        if (iM44318vf >= 6803) {
            return f41575a != null ? f41575a : f41576vf;
        }
        if (f41575a != null) {
            return new C9343a((Function) f41575a);
        }
        return new C9346vf(f41576vf);
    }

    /* JADX INFO: renamed from: vf */
    private static int m44318vf() {
        try {
            return TTAdSdk.class.getField("SDK_VERSION_CODE").getInt(null);
        } catch (Throwable th) {
            C10944h.m53426vf().m53487vf("init", th);
            C8826qa.m41139vf(th);
            return 0;
        }
    }

    public static boolean hasDispatchAdSdkInitializer() {
        return f41575a != null;
    }

    public static boolean isSdkInitSuccess() {
        if (f41576vf != null) {
            return f41576vf.isInitSuccess();
        }
        return false;
    }

    @Override // com.byazt.p634rp.InterfaceC9806g
    public Object getInitialInstance(Bundle bundle) {
        return getNewInstance(bundle);
    }
}
