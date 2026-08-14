package com.kwad.sdk.mobileid;

import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.kuaishou.weapon.p887p0.C12995g;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.mobileid.p1166a.C15455a;
import com.kwad.sdk.mobileid.p1166a.p1167a.C15456a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15579be;
import com.kwad.sdk.utils.C15580bf;
import com.kwad.sdk.utils.C15621i;
import java.util.concurrent.TimeUnit;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.kwad.sdk.mobileid.a */
/* JADX INFO: loaded from: classes5.dex */
public class C15454a {
    private static String TAG = "MobileIdManager";
    public static C15456a biT;
    private static Context mContext;

    public static void init(Context context) {
        mContext = context;
        C15461d c15461dM70338Sh = m70338Sh();
        if (c15461dM70338Sh.isSuccess()) {
            c15461dM70338Sh = m70335Se();
            C14994c.m68247d(TAG, "init success :" + c15461dM70338Sh);
        } else {
            C14994c.m68247d(TAG, "init error: " + c15461dM70338Sh.m70379Sm());
        }
        C15460c.m70372a(context, c15461dM70338Sh);
    }

    /* JADX INFO: renamed from: Se */
    private static C15461d m70335Se() {
        C15461d c15461d;
        Context context = mContext;
        int iM70995e = C15562aq.m70995e(context, C15580bf.m71108dT(context), C15579be.useNetworkStateDisable());
        try {
            if (!C15562aq.isWifiConnected(mContext)) {
                c15461d = new C15461d(true, "uaidTokenCanRequest");
                new C15455a().mo70349cD(mContext);
                C14994c.m68256w(TAG, "requestMobileIdByMobileData");
            } else {
                boolean z = iM70995e == 1;
                boolean z2 = !m70336Sf();
                if (z && z2) {
                    c15461d = new C15461d(true, "uaidTokenCanRequestByWifi");
                    C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.mobileid.a.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C15454a.m70342cC(C15454a.mContext);
                            C14994c.m68256w(C15454a.TAG, "requestMobileIdChangeToyMobileData");
                            C15621i.schedule(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.mobileid.a.1.1
                                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                                public final void doTask() {
                                    C15454a.m70337Sg();
                                    C14994c.m68256w(C15454a.TAG, "schedule unbindNetwork");
                                }
                            }, 2L, TimeUnit.SECONDS);
                        }
                    }, C14969e.m68156KH(), TimeUnit.SECONDS);
                } else if (z) {
                    c15461d = new C15461d(false, "noRequestByBrand");
                } else if (z2) {
                    c15461d = new C15461d(false, "noRequestByNoCMCC");
                } else {
                    c15461d = new C15461d(false, "noRequestByBrandAndCMCC");
                }
            }
            return c15461d;
        } catch (Exception e) {
            C15461d c15461d2 = new C15461d(false, "noRequestByException");
            c15461d2.m70381hb(e.getMessage());
            ServiceProvider.reportSdkCaughtException(e);
            return c15461d2;
        }
    }

    /* JADX INFO: renamed from: Sf */
    private static boolean m70336Sf() {
        String str = Build.MANUFACTURER;
        C14994c.m68256w(TAG, "isHuaweiOrHonorDevice manufacturer: " + str);
        return "HUAWEI".equalsIgnoreCase(str) || RomHelper.MANUFACTURER_HONOR.equalsIgnoreCase(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cC */
    public static void m70342cC(final Context context) {
        if (biT == null) {
            biT = new C15456a();
        }
        C15460c.m70376b(context, new C15461d(true, "uaidTokenCanRequestByWifiPre"));
        biT.m70364a(context, new C15456a.a() { // from class: com.kwad.sdk.mobileid.a.2
            @Override // com.kwad.sdk.mobileid.p1166a.p1167a.C15456a.a
            /* JADX INFO: renamed from: Sl */
            public final void mo70343Sl() {
                new C15455a().m70350d(context, true);
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public static void m70337Sg() {
        synchronized (C15454a.class) {
            try {
                if (biT != null) {
                    C14994c.m68256w(TAG, "unbindNetwork");
                    biT.m70363Sg();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Sh */
    private static C15461d m70338Sh() {
        String str;
        boolean zM70870Vg = C15554ai.m70870Vg();
        boolean z = zM70870Vg && !C15554ai.m70882Vs() && m70339Si();
        if (!zM70870Vg) {
            str = "noRequestByUaidEnable";
        } else if (C15554ai.m70882Vs()) {
            str = "noRequestByUaidExist";
        } else if (m70339Si()) {
            str = "uaidTokenCanRequest";
        } else {
            str = "noNetworkPermission";
        }
        return new C15461d(z, str);
    }

    /* JADX INFO: renamed from: Si */
    private static boolean m70339Si() {
        String[] strArr = {C12995g.f54641b, C12995g.f54643d, "android.permission.CHANGE_NETWORK_STATE", C12995g.f54640a};
        for (int i = 0; i < 4; i++) {
            if (ContextCompat.checkSelfPermission(ServiceProvider.getContext(), strArr[i]) != 0) {
                return false;
            }
        }
        return true;
    }
}
