package com.byazt.p688tw;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p364fe.C7763dt;
import com.byazt.p380fy.C7917dt;
import com.byazt.p380fy.C7918t;
import com.byazt.p380fy.C7919vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p472jy.C8581vf;
import com.byazt.p478ke.C8601vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p540nf.C9136vf;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p548no.C9194i;
import com.byazt.p551nt.C9225dt;
import com.byazt.p567om.C9313a;
import com.byazt.p567om.C9315i;
import com.byazt.p567om.C9318vf;
import com.byazt.p575oy.C9420y;
import com.byazt.p590po.C9508vf;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.C10287a;
import com.byazt.p809zf.C11066vf;
import com.byazt.p822zs.C11182dt;
import com.byazt.p824zu.InterfaceC11205vf;
import com.bytedance.msdk.api.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.tw.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 845, 88})
public final class C10161fo {

    /* JADX INFO: renamed from: a */
    public static C10171vf f45914a = null;

    /* JADX INFO: renamed from: dt */
    public static long f45915dt = -1;

    /* JADX INFO: renamed from: t */
    public static long f45916t = -1;

    /* JADX INFO: renamed from: vf */
    public static Context f45917vf;

    /* JADX INFO: renamed from: vf */
    public static void m49535vf(final Activity activity, final List<C10165ju> list, final int i, final int i2) {
        m49541vf(new InterfaceC10169qa() { // from class: com.byazt.tw.fo.1
            @Override // com.byazt.p688tw.InterfaceC10169qa
            /* JADX INFO: renamed from: vf */
            public void mo31493vf() {
                C11182dt.m54866vf().m54887vf(activity, list, i, i2);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m49541vf(InterfaceC10169qa interfaceC10169qa) {
        C8155a.m36855a().m41523vf(interfaceC10169qa);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m49546vf() {
        if (TextUtils.isEmpty(C8157vf.m36867l().m36892ju())) {
            return false;
        }
        return C8155a.m36855a().m41497mp();
    }

    /* JADX INFO: renamed from: vf */
    public static void m49537vf(@NonNull Context context, @NonNull C10171vf c10171vf) {
        if (f45916t == -1) {
            f45916t = System.currentTimeMillis();
            if (c10171vf != null && c10171vf.m49599t()) {
                C8651a.m40006vf();
                C11066vf.m53989vf();
            }
            C8651a.m40000a("TMe", "call init time " + f45916t);
            f45917vf = context;
            f45914a = c10171vf;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m49518a() {
        return f45916t;
    }

    /* JADX INFO: renamed from: t */
    public static long m49531t() {
        return f45915dt;
    }

    /* JADX INFO: renamed from: vf */
    public static void m49545vf(JSONObject jSONObject) {
        if (f45917vf == null || f45914a == null) {
            return;
        }
        if (f45915dt == -1) {
            f45915dt = System.currentTimeMillis();
            C8651a.m40000a("TMe", "call start up time " + f45915dt);
        }
        m49538vf(f45917vf, f45914a, jSONObject);
        C7917dt.m35063a();
    }

    /* JADX INFO: renamed from: vf */
    private static void m49538vf(@NonNull Context context, @NonNull C10171vf c10171vf, JSONObject jSONObject) {
        C8157vf.m36867l().m36907t(c10171vf.m49600vf());
        C8157vf.m36867l().m36909t(c10171vf.m49597lg());
        C8601vf.m39800vf().m39811w();
        C7918t.m35108vf(c10171vf, context.getApplicationContext(), jSONObject);
        C8601vf.m39800vf().m39807mj();
    }

    /* JADX INFO: renamed from: vf */
    public static void m49542vf(C10172w c10172w) {
        C8157vf.m36867l().m36915vf(c10172w, false);
    }

    /* JADX INFO: renamed from: vf */
    public static void m49544vf(String str) {
        C8651a.m40009vf(MediationConstant.TAG, "app运行中setPulisherDid: ".concat(String.valueOf(str)));
        C8157vf.m36867l().m36878dt(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m49540vf(C7763dt c7763dt) {
        C8157vf.m36867l().m36869a().m30023a(C9315i.m44010vf(c7763dt));
        C8157vf.m36867l().m36900p();
        C7918t.m35107vf(C9315i.m44010vf(c7763dt));
    }

    /* JADX INFO: renamed from: vf */
    public static void m49536vf(Context context) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 3);
        C9225dt.m43502vf(context, intent, null);
    }

    /* JADX INFO: renamed from: vf */
    public static void m49539vf(Context context, int[] iArr) {
        Intent intent = new Intent(context, (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 1);
        intent.putExtra("permissions", iArr);
        if (context != null) {
            C9225dt.m43502vf(context, intent, null);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static String m49522dt() {
        return C10287a.m50322a();
    }

    /* JADX INFO: renamed from: vf */
    public static void m49534vf(int i) {
        HashMap map = new HashMap();
        map.put(C9136vf.f40528i, Integer.valueOf(i));
        Map<String, InterfaceC9133dt> mapM43998a = C9313a.m43996vf().m43998a();
        if (mapM43998a == null || mapM43998a.size() == 0) {
            return;
        }
        for (InterfaceC9133dt interfaceC9133dt : C9313a.m43996vf().m43999t()) {
            if (interfaceC9133dt != null) {
                interfaceC9133dt.setThemeStatus(map);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m49533vf(InterfaceC10170t interfaceC10170t) {
        InterfaceC9133dt interfaceC9133dtM44000vf = C9313a.m43996vf().m44000vf("gdt");
        if (interfaceC9133dtM44000vf == null) {
            return 0;
        }
        return interfaceC9133dtM44000vf.showOpenOrInstallAppDialog(interfaceC10170t);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m49527i() {
        return C8157vf.m36867l().m36893lg();
    }

    /* JADX INFO: renamed from: a */
    public static void m49520a(String str) {
        C8157vf.m36867l().m36889i(str);
    }

    @Nullable
    /* JADX INFO: renamed from: w */
    public static String m49549w() {
        return C8157vf.m36867l().m36903qa();
    }

    @Nullable
    /* JADX INFO: renamed from: mj */
    public static Map<String, String> m49530mj() {
        return C8157vf.m36867l().m36876cz();
    }

    /* JADX INFO: renamed from: y */
    public static boolean m49550y() {
        return C9420y.m44864qa().m44931sh();
    }

    @Nullable
    /* JADX INFO: renamed from: t */
    public static String m49532t(String str) {
        str.hashCode();
        switch (str) {
            case "tt_pangle_preview_ext":
                return C9194i.m43273t();
            case "tt_pangle_preview_creative_id":
                return C9194i.m43272a();
            case "tt_pangle_preview_ad_id":
                return C9194i.m43274vf();
            default:
                return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public static String m49525g() {
        return C8157vf.m36867l().m36911tn();
    }

    @Nullable
    /* JADX INFO: renamed from: fo */
    public static String m49524fo() {
        return C8157vf.m36867l().m36892ju();
    }

    @Nullable
    /* JADX INFO: renamed from: z */
    public static String m49551z() {
        return ((InterfaceC9824t) C9619dt.getService("embed_applog")).getOAID(false);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m49547vf(String str, String str2) {
        return C7919vf.m35123vf(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m49521a(String str, String str2) {
        return C7919vf.m35118a(str, str2);
    }

    @Deprecated
    /* JADX INFO: renamed from: dt */
    public static boolean m49523dt(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(C8157vf.m36867l().m36892ju())) {
            return false;
        }
        return C8155a.m36855a().m41512t(str);
    }

    @Nullable
    @Deprecated
    /* JADX INFO: renamed from: i */
    public static C9508vf m49526i(String str) {
        return C9318vf.m44026vf(str);
    }

    @Nullable
    @Deprecated
    /* JADX INFO: renamed from: w */
    public static InterfaceC9133dt m49548w(String str) {
        return C9313a.m43996vf().m44000vf(str);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m49519a(int i) {
        C8155a.m36855a().m41471dt(i);
    }

    @Deprecated
    /* JADX INFO: renamed from: l */
    public static void m49529l() {
        C8155a.m36855a().m41471dt(C8581vf.m39682vf().get("if_test", 0));
    }

    @Nullable
    /* JADX INFO: renamed from: ju */
    public static Map<String, Object> m49528ju() {
        return C8157vf.m36867l().m36905s();
    }

    /* JADX INFO: renamed from: vf */
    public static void m49543vf(InterfaceC11205vf interfaceC11205vf) {
        if (!C7918t.m35086a()) {
            C8157vf.m36867l().m36916vf(interfaceC11205vf);
        } else if (interfaceC11205vf != null) {
            interfaceC11205vf.mo26927vf();
        }
    }
}
