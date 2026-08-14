package com.kwad.sdk.core.p1113e;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1113e.p1114a.C15016a;
import com.kwad.sdk.core.p1113e.p1114a.C15017b;
import com.kwad.sdk.core.p1113e.p1114a.C15019d;
import com.kwad.sdk.core.p1113e.p1114a.C15020e;
import com.kwad.sdk.core.p1113e.p1114a.C15021f;
import com.kwad.sdk.core.p1113e.p1114a.C15022g;
import com.kwad.sdk.core.p1113e.p1114a.C15025j;
import com.kwad.sdk.core.p1113e.p1114a.C15026k;
import com.kwad.sdk.core.p1113e.p1114a.C15027l;
import com.kwad.sdk.core.p1113e.p1114a.C15028m;
import com.kwad.sdk.core.p1113e.p1114a.C15029n;
import com.kwad.sdk.oaid.NewOAIDSDKHelper;
import com.kwad.sdk.oaid.OADIDSDKHelper25;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15579be;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.C15632t;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15015a {
    private static boolean sGetOaidFail = false;
    private static String sOAID = "";
    private static final AtomicBoolean sInitIng = new AtomicBoolean();
    private static final AtomicBoolean sHasReadSp = new AtomicBoolean();

    /* JADX INFO: renamed from: Il */
    public static /* synthetic */ void m68455Il() {
    }

    public static String getAppOAID(Context context) {
        if (C15579be.useOaidDisable() && !TextUtils.isEmpty(C15579be.getDevOaid())) {
            return C15579be.getDevOaid();
        }
        if (!TextUtils.isEmpty(sOAID)) {
            return sOAID;
        }
        if (C15579be.useOaidDisable() || !C15632t.m71423UI()) {
            String strM68457MN = m68457MN();
            sOAID = strM68457MN;
            return strM68457MN;
        }
        initAsync(context);
        return sOAID;
    }

    private static void initAsync(final Context context) {
        if (context == null || sInitIng.getAndSet(true)) {
            return;
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.e.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                String unused = C15015a.sOAID = C15015a.m68457MN();
                if (TextUtils.isEmpty(C15015a.sOAID)) {
                    C15015a.getOAIDNormal(context);
                    if (NewOAIDSDKHelper.isSupport()) {
                        NewOAIDSDKHelper.m70457a(context, new NewOAIDSDKHelper.InterfaceC15474a() { // from class: com.kwad.sdk.core.e.a.1.1
                            @Override // com.kwad.sdk.oaid.NewOAIDSDKHelper.InterfaceC15474a
                            public final void OnOAIDValid(String str) {
                                String unused2 = C15015a.sOAID = str;
                                C15015a.m68460ff(str);
                                C15015a.m68455Il();
                            }
                        });
                    } else if (OADIDSDKHelper25.isSupport()) {
                        OADIDSDKHelper25.getOAId(context, new OADIDSDKHelper25.InterfaceC15476a() { // from class: com.kwad.sdk.core.e.a.1.2
                            @Override // com.kwad.sdk.oaid.OADIDSDKHelper25.InterfaceC15476a
                            public final void OnOAIDValid(String str) {
                                String unused2 = C15015a.sOAID = str;
                                C15015a.m68460ff(str);
                                C15015a.m68455Il();
                            }
                        });
                    }
                    C15015a.sInitIng.set(false);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: MN */
    public static String m68457MN() {
        if (sHasReadSp.getAndSet(true)) {
            return sOAID;
        }
        String strM70953i = C15554ai.m70953i("ksadsdk_pref", "kasd_oaid_key", "");
        sOAID = strM70953i;
        return strM70953i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ff */
    public static void m68460ff(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C15554ai.m70951h("ksadsdk_pref", "kasd_oaid_key", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void getOAIDNormal(Context context) {
        if (!TextUtils.isEmpty(sOAID) || context == null || sGetOaidFail) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            String upperCase = Build.MANUFACTURER.toUpperCase();
            switch (upperCase) {
                case "HUAWEI":
                    sOAID = new C15019d(applicationContext).getOAID();
                    break;
                case "HONOR":
                    sOAID = new C15017b(applicationContext).getOAID();
                    break;
                case "XIAOMI":
                case "BLACKSHARK":
                    sOAID = new C15028m(applicationContext).getOAID();
                    break;
                case "OPPO":
                case "ONEPLUS":
                    sOAID = new C15025j(applicationContext).getOAID();
                    break;
                case "VIVO":
                    sOAID = new C15027l(applicationContext).getOAID();
                    break;
                case "LENOVO":
                case "MOTOLORA":
                    sOAID = new C15020e(applicationContext).getOAID();
                    break;
                case "MEIZU":
                    sOAID = new C15021f(applicationContext).getOAID();
                    break;
                case "NUBIA":
                    sOAID = new C15022g(applicationContext).getOAID();
                    break;
                case "SAMSUNG":
                    sOAID = new C15026k(applicationContext).getOAID();
                    break;
                case "ASUS":
                    sOAID = new C15016a(applicationContext).getOAID();
                    break;
                case "ZTE":
                case "FERRMEOS":
                case "SSUI":
                    sOAID = new C15029n(applicationContext).getOAID();
                    break;
            }
            C14994c.m68254i("OAIDHelper", "manufacturer:" + upperCase + "--OAID:" + sOAID);
            if (TextUtils.isEmpty(sOAID)) {
                sGetOaidFail = true;
            }
            m68460ff(sOAID);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }
}
