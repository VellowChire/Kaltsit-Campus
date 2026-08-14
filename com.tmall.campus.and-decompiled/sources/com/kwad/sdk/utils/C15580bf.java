package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.kuaishou.weapon.p887p0.C12995g;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.app.AppPackageInfo;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.InterfaceC14525p;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1147e.C15333b;
import com.kwad.sdk.p1147e.InterfaceC15334c;
import com.kwad.sdk.p1157k.p1158a.C15375b;
import com.kwad.sdk.p1157k.p1158a.C15379f;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.C15613cf;
import com.kwad.sdk.utils.p1172c.C15605d;
import com.kwad.sdk.utils.p1173d.C15616a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bf */
/* JADX INFO: loaded from: classes5.dex */
public final class C15580bf {
    public static String bqc = "";

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ String m71084A(Context context, boolean z) {
        return m71116ea(context);
    }

    /* JADX INFO: renamed from: cA */
    public static /* synthetic */ String m71092cA(boolean z) {
        return m71098cv(true);
    }

    /* JADX INFO: renamed from: cB */
    public static /* synthetic */ String m71093cB(boolean z) {
        return m71099cw(true);
    }

    /* JADX INFO: renamed from: cC */
    public static /* synthetic */ String m71094cC(boolean z) {
        return m71089Wj();
    }

    /* JADX INFO: renamed from: cD */
    public static /* synthetic */ String m71095cD(boolean z) {
        return m71090Wk();
    }

    /* JADX INFO: renamed from: cE */
    public static /* synthetic */ String m71096cE(boolean z) {
        return m71091Wl();
    }

    /* JADX INFO: renamed from: cx */
    public static /* synthetic */ String m71100cx(boolean z) {
        return m71097cu(true);
    }

    /* JADX INFO: renamed from: cy */
    public static /* synthetic */ String m71101cy(boolean z) {
        return m71087Wh();
    }

    /* JADX INFO: renamed from: cz */
    public static /* synthetic */ String m71102cz(boolean z) {
        return m71088Wi();
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ String m71127q(Context context, boolean z) {
        return m71119j(context, true);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ String m71128r(Context context, boolean z) {
        return m71120k(context, true);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ String m71129s(Context context, boolean z) {
        return m71121l(context, true);
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ String m71130t(Context context, boolean z) {
        return m71122m(context, true);
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ String m71131u(Context context, boolean z) {
        return m71123n(context, true);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ String m71132v(Context context, boolean z) {
        return m71124o(context, true);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ String m71133w(Context context, boolean z) {
        return m71126p(context, true);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ String m71134x(Context context, boolean z) {
        return m71111dW(context);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ String m71135y(Context context, boolean z) {
        return m71113dY(context);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ String m71136z(Context context, boolean z) {
        return m71117eb(context);
    }

    public static void init(Context context) {
        C15333b.m69906a(m71118ec(context));
    }

    /* JADX INFO: renamed from: dO */
    public static String m71103dO(Context context) {
        return m71119j(context, false);
    }

    /* JADX INFO: renamed from: j */
    private static String m71119j(Context context, boolean z) {
        String strM71219B = C15594bt.m71219B(context, z);
        if (!z) {
            return TextUtils.isEmpty(strM71219B) ? "" : strM71219B;
        }
        if (!TextUtils.isEmpty(strM71219B)) {
            return C15333b.m69905a(C15579be.usePhoneStateDisable() && !TextUtils.isEmpty(C15579be.getDevImei()), strM71219B, 0);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return C15333b.m69905a(false, strM71219B, 4);
        }
        if (C15579be.usePhoneStateDisable() || !C15632t.m71427UM()) {
            return C15333b.m69905a(false, strM71219B, 1);
        }
        return C15333b.m69905a(false, strM71219B, SystemUtil.m70674eo(context) ? 3 : 1);
    }

    public static String getOaid() {
        return m71097cu(false);
    }

    /* JADX INFO: renamed from: cu */
    private static String m71097cu(boolean z) {
        String strM71244cF = C15594bt.m71244cF(z);
        if (!z) {
            return TextUtils.isEmpty(strM71244cF) ? "" : strM71244cF;
        }
        if (!TextUtils.isEmpty(strM71244cF)) {
            return C15333b.m69905a(C15579be.useOaidDisable() && !TextUtils.isEmpty(C15579be.getDevOaid()), strM71244cF, 0);
        }
        if (C15579be.useOaidDisable() || !C15632t.m71423UI()) {
            return C15333b.m69905a(false, strM71244cF, 1);
        }
        return C15333b.m69905a(false, strM71244cF, 5);
    }

    /* JADX INFO: renamed from: dP */
    public static String m71104dP(Context context) {
        return m71120k(context, false);
    }

    /* JADX INFO: renamed from: k */
    private static String m71120k(Context context, boolean z) {
        String strM71245dP = C15594bt.m71245dP(context);
        if (!z) {
            return TextUtils.isEmpty(strM71245dP) ? "" : strM71245dP;
        }
        if (!TextUtils.isEmpty(strM71245dP)) {
            return C15333b.m69905a(C15579be.usePhoneStateDisable() && !TextUtils.isEmpty(C15579be.getDevAndroidId()), strM71245dP, 0);
        }
        if (C15579be.usePhoneStateDisable() || !C15632t.m71421UG()) {
            return C15333b.m69905a(false, strM71245dP, 1);
        }
        return C15333b.m69905a(false, strM71245dP, 5);
    }

    /* JADX INFO: renamed from: dQ */
    public static String m71105dQ(Context context) {
        return m71121l(context, false);
    }

    /* JADX INFO: renamed from: l */
    private static String m71121l(Context context, boolean z) {
        String strM71305eI = C15605d.m71305eI(context);
        if (!z) {
            return TextUtils.isEmpty(strM71305eI) ? "" : strM71305eI;
        }
        if (!TextUtils.isEmpty(strM71305eI)) {
            return C15333b.m69905a(C15579be.useMacAddressDisable() && !TextUtils.isEmpty(C15579be.getDevMacAddress()), strM71305eI.toLowerCase(), 0);
        }
        if (C15579be.useMacAddressDisable() || !C15632t.m71422UH()) {
            return C15333b.m69905a(false, strM71305eI, 0);
        }
        return C15333b.m69905a(false, strM71305eI, C15568aw.m71051aA(context, C12995g.f54643d) == 0 ? 3 : 1);
    }

    /* JADX INFO: renamed from: dR */
    public static String m71106dR(Context context) {
        return m71122m(context, false);
    }

    /* JADX INFO: renamed from: m */
    private static String m71122m(Context context, boolean z) {
        String[] strArrM71258ew = C15594bt.m71258ew(context);
        String str = (strArrM71258ew == null || strArrM71258ew.length <= 0) ? null : strArrM71258ew[0];
        if (!z) {
            return TextUtils.isEmpty(str) ? "" : str;
        }
        if (!TextUtils.isEmpty(str)) {
            return C15333b.m69905a(C15579be.usePhoneStateDisable() && !TextUtils.isEmpty(C15579be.getDevImei()), str, 0);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return C15333b.m69905a(false, str, 4);
        }
        if (C15579be.usePhoneStateDisable() || !C15632t.m71427UM()) {
            return C15333b.m69905a(false, str, 1);
        }
        return C15333b.m69905a(false, str, SystemUtil.m70674eo(context) ? 3 : 1);
    }

    /* JADX INFO: renamed from: dS */
    public static String m71107dS(Context context) {
        return m71123n(context, false);
    }

    /* JADX INFO: renamed from: n */
    private static String m71123n(Context context, boolean z) {
        String[] strArrM71258ew = C15594bt.m71258ew(context);
        String str = (strArrM71258ew == null || strArrM71258ew.length <= 1) ? null : strArrM71258ew[1];
        if (!z) {
            return TextUtils.isEmpty(str) ? "" : str;
        }
        if (!TextUtils.isEmpty(str)) {
            return C15333b.m69905a(C15579be.usePhoneStateDisable() && !TextUtils.isEmpty(C15579be.getDevImei()), str, 0);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return C15333b.m69905a(false, str, 4);
        }
        if (C15579be.usePhoneStateDisable() || !C15632t.m71427UM()) {
            return C15333b.m69905a(false, str, 1);
        }
        return C15333b.m69905a(false, str, SystemUtil.m70674eo(context) ? 3 : 1);
    }

    /* JADX INFO: renamed from: dT */
    public static String m71108dT(Context context) {
        return m71124o(context, false);
    }

    /* JADX INFO: renamed from: o */
    private static String m71124o(Context context, boolean z) {
        String strM71246dT = C15594bt.m71246dT(context);
        if (!z) {
            return TextUtils.isEmpty(strM71246dT) ? "" : strM71246dT;
        }
        if (!TextUtils.isEmpty(strM71246dT)) {
            return C15333b.m69905a(C15579be.usePhoneStateDisable(), strM71246dT, 0);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return C15333b.m69905a(false, strM71246dT, 4);
        }
        if (C15579be.usePhoneStateDisable() || !C15632t.m71428UN()) {
            return C15333b.m69905a(false, strM71246dT, 1);
        }
        return C15333b.m69905a(false, strM71246dT, SystemUtil.m70674eo(context) ? 3 : 1);
    }

    /* JADX INFO: renamed from: dU */
    public static String m71109dU(Context context) {
        return m71126p(context, false);
    }

    /* JADX INFO: renamed from: p */
    private static String m71126p(Context context, boolean z) {
        String strM71261ez = C15594bt.m71261ez(context);
        if (!z) {
            return TextUtils.isEmpty(strM71261ez) ? "" : strM71261ez;
        }
        if (!TextUtils.isEmpty(strM71261ez)) {
            return C15333b.m69905a(C15579be.usePhoneStateDisable(), strM71261ez, 0);
        }
        if (C15579be.usePhoneStateDisable() || !C15632t.m71429UO()) {
            return C15333b.m69905a(false, strM71261ez, 1);
        }
        return C15333b.m69905a(false, strM71261ez, SystemUtil.m70674eo(context) ? 3 : 1);
    }

    /* JADX INFO: renamed from: dV */
    public static int m71110dV(Context context) {
        return C15594bt.m71259ex(context);
    }

    /* JADX INFO: renamed from: dW */
    private static String m71111dW(Context context) {
        int iM71259ex = C15594bt.m71259ex(context);
        if (iM71259ex > 0) {
            return C15333b.m69905a(false, String.valueOf(iM71259ex), 0);
        }
        return C15333b.m69905a(false, String.valueOf(iM71259ex), 3);
    }

    /* JADX INFO: renamed from: TC */
    public static C15379f m71086TC() {
        return C15379f.m70182TC();
    }

    /* JADX INFO: renamed from: dX */
    public static int m71112dX(Context context) {
        return C15594bt.m71260ey(context);
    }

    /* JADX INFO: renamed from: Wh */
    private static String m71087Wh() {
        C15379f c15379fM70182TC = C15379f.m70182TC();
        int i = c15379fM70182TC != null ? c15379fM70182TC.bmF : -1;
        if (i >= 0) {
            return C15333b.m69905a(false, String.valueOf(i), 0);
        }
        if (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70127FF()) {
            return C15333b.m69905a(false, String.valueOf(i), 1);
        }
        return C15333b.m69905a(false, String.valueOf(i), 2);
    }

    /* JADX INFO: renamed from: TB */
    public static C15375b m71085TB() {
        return C15375b.m70168TB();
    }

    /* JADX INFO: renamed from: Wi */
    private static String m71088Wi() {
        C15375b c15375bM70168TB = C15375b.m70168TB();
        if (c15375bM70168TB != null) {
            return C15333b.m69905a(false, c15375bM70168TB.toJson(), 0);
        }
        if (!((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70129FH()) {
            return C15333b.m69905a(false, "", 1);
        }
        return C15333b.m69905a(false, "", 2);
    }

    public static String getDeviceId() {
        return m71098cv(false);
    }

    /* JADX INFO: renamed from: cv */
    private static String m71098cv(boolean z) {
        if (C14250a.f59543pe.booleanValue() && !TextUtils.isEmpty(C15595bu.getDeviceId())) {
            return C15595bu.getDeviceId();
        }
        String deviceId = C15594bt.getDeviceId();
        if (!z) {
            return TextUtils.isEmpty(deviceId) ? "" : deviceId;
        }
        if (!TextUtils.isEmpty(deviceId)) {
            return C15333b.m69905a(C15579be.usePhoneStateDisable() && !TextUtils.isEmpty(C15579be.getDevAndroidId()), deviceId, 0);
        }
        if (C15579be.usePhoneStateDisable() || !C15632t.m71421UG()) {
            return C15333b.m69905a(false, deviceId, 1);
        }
        return C15333b.m69905a(false, deviceId, 5);
    }

    /* JADX INFO: renamed from: cw */
    private static String m71099cw(boolean z) {
        String strM71239WY = C15594bt.m71239WY();
        if (!z) {
            return TextUtils.isEmpty(strM71239WY) ? "" : strM71239WY;
        }
        if (!TextUtils.isEmpty(strM71239WY)) {
            return C15333b.m69905a(C15579be.useNetworkStateDisable(), strM71239WY, 0);
        }
        if (C15579be.useNetworkStateDisable() || ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(8L)) {
            return C15333b.m69905a(false, strM71239WY, 1);
        }
        return C15333b.m69905a(false, strM71239WY, 2);
    }

    /* JADX INFO: renamed from: o */
    public static List<C15613cf.a> m71125o(Context context, int i) {
        List<C15613cf.a> listM71328o = C15613cf.m71328o(context, 15);
        if (listM71328o != null) {
            C14994c.m68256w("SDKPrivateSafetyDataUtil", "getWifiList: " + listM71328o.size());
        }
        return listM71328o;
    }

    /* JADX INFO: renamed from: dY */
    private static String m71113dY(Context context) {
        List<C15613cf.a> listM71125o = m71125o(context, 15);
        if (listM71125o != null && listM71125o.size() > 0) {
            return C15333b.m69905a(C15579be.useNetworkStateDisable(), C15548ac.m70812Y(listM71125o), 0);
        }
        if (C15579be.useNetworkStateDisable() || ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(32L)) {
            return C15333b.m69905a(false, "", 1);
        }
        return C15333b.m69905a(false, "", C15613cf.m71327eG(context) ? 1 : 3);
    }

    /* JADX INFO: renamed from: dZ */
    private static Map<String, AppPackageInfo> m71114dZ(Context context) {
        InterfaceC14525p interfaceC14525p = (InterfaceC14525p) C14513d.m67002f(InterfaceC14525p.class);
        if (interfaceC14525p != null && C15632t.m71425UK()) {
            return interfaceC14525p.mo60088P(context);
        }
        return new HashMap();
    }

    /* JADX INFO: renamed from: ea */
    private static String m71116ea(Context context) {
        C14962b.m68046LW();
        if (!C14962b.isAppOnForeground()) {
            return C15333b.m69905a(false, "", 5);
        }
        Map<String, AppPackageInfo> mapM71114dZ = m71114dZ(context);
        if (mapM71114dZ.size() > 0) {
            boolean z = C15579be.readInstalledPackagesDisable() && C15579be.getDevInstalledPackages() != null;
            InterfaceC14525p interfaceC14525p = (InterfaceC14525p) C14513d.m67002f(InterfaceC14525p.class);
            if (interfaceC14525p != null && C15632t.m71425UK()) {
                return C15333b.m69905a(z, interfaceC14525p.mo60091c(mapM71114dZ), 0);
            }
        }
        if (C15579be.readInstalledPackagesDisable() || !C15632t.m71425UK()) {
            return C15333b.m69905a(false, "", 1);
        }
        return C15333b.m69905a(false, "", C15594bt.m71251eE(context) ? 3 : 1);
    }

    /* JADX INFO: renamed from: dg */
    public static C15616a m71115dg(Context context) {
        return C15638z.m71482dg(context);
    }

    /* JADX INFO: renamed from: eb */
    private static String m71117eb(Context context) {
        C15616a c15616aM71482dg = C15638z.m71482dg(context);
        if (c15616aM71482dg != null && c15616aM71482dg.bsT != null) {
            HashMap map = new HashMap();
            map.put("latitude", String.valueOf(c15616aM71482dg.bsT.getLatitude()));
            map.put("longitude", String.valueOf(c15616aM71482dg.bsT.getLongitude()));
            return C15333b.m69905a(C15579be.readLocationDisable() && C15579be.m71082Wf() != null, C15548ac.parseMap2JSON(map), 0);
        }
        if (C15579be.readLocationDisable() || ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70161ao(64L)) {
            return C15333b.m69905a(false, "", 1);
        }
        return C15333b.m69905a(false, "", ContextCompat.checkSelfPermission(context, C12995g.f54646g) == 0 ? 3 : 1);
    }

    /* JADX INFO: renamed from: Wj */
    private static String m71089Wj() {
        return C15333b.m69905a(false, "1", 0);
    }

    private static String getSdkVersion() {
        return BuildConfig.VERSION_NAME;
    }

    /* JADX INFO: renamed from: Wk */
    private static String m71090Wk() {
        return C15333b.m69905a(false, String.valueOf(getSdkVersion()), 0);
    }

    private static String getAppId() {
        return ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).getAppId();
    }

    /* JADX INFO: renamed from: Wl */
    private static String m71091Wl() {
        return C15333b.m69905a(false, String.valueOf(getAppId()), 0);
    }

    @NonNull
    /* JADX INFO: renamed from: ec */
    private static InterfaceC15334c m71118ec(final Context context) {
        return new InterfaceC15334c() { // from class: com.kwad.sdk.utils.bf.1
            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            public final String getIMEI() {
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getIMEI:" + C15580bf.m71127q(context, true));
                return C15580bf.m71127q(context, true);
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            public final String getOaid() {
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getOaid:" + C15580bf.m71100cx(true));
                return C15580bf.m71100cx(true);
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            /* JADX INFO: renamed from: QO */
            public final String mo69893QO() {
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getAndroidID:" + C15580bf.m71128r(context, true));
                return C15580bf.m71128r(context, true);
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            public final String getMac() {
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getMac:" + C15580bf.m71129s(context, true));
                return C15580bf.m71129s(context, true);
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            /* JADX INFO: renamed from: QP */
            public final String mo69894QP() {
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getIMEI2:" + C15580bf.m71130t(context, true));
                return C15580bf.m71130t(context, true);
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            /* JADX INFO: renamed from: QQ */
            public final String mo69895QQ() {
                String strM71131u = C15580bf.m71131u(context, true);
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getIMEI2:" + strM71131u);
                return strM71131u;
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            /* JADX INFO: renamed from: QR */
            public final String mo69896QR() {
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getIMSI:" + C15580bf.m71132v(context, true));
                return C15580bf.m71132v(context, true);
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            public final String getIccId() {
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getIccId:" + C15580bf.m71133w(context, true));
                return C15580bf.m71133w(context, true);
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            /* JADX INFO: renamed from: QS */
            public final String mo69897QS() {
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getSimCardPhoneCount:" + C15580bf.m71134x(context, true));
                return C15580bf.m71134x(context, true);
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            /* JADX INFO: renamed from: QT */
            public final String mo69898QT() {
                String strM71101cy = C15580bf.m71101cy(true);
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getSimCardActivePhoneCount:" + strM71101cy);
                return strM71101cy;
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            /* JADX INFO: renamed from: QU */
            public final String mo69899QU() {
                String strM71102cz = C15580bf.m71102cz(true);
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getBaseStationInfo:" + strM71102cz);
                return strM71102cz;
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            public final String getDeviceId() {
                String strM71092cA = C15580bf.m71092cA(true);
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getDeviceId:" + strM71092cA);
                return strM71092cA;
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            public final String getIp() {
                String strM71093cB = C15580bf.m71093cB(true);
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getIp:" + strM71093cB);
                return strM71093cB;
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            /* JADX INFO: renamed from: QV */
            public final String mo69900QV() {
                String strM71135y = C15580bf.m71135y(context, true);
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getWifiList:" + strM71135y);
                return strM71135y;
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            public final String getLocation() {
                String strM71136z = C15580bf.m71136z(context, true);
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getLocation:" + strM71136z);
                return strM71136z;
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            /* JADX INFO: renamed from: QW */
            public final String mo69901QW() {
                String strM71084A = C15580bf.m71084A(context, true);
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getAppList:" + strM71084A);
                return strM71084A;
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            /* JADX INFO: renamed from: QX */
            public final String mo69902QX() {
                String strM71094cC = C15580bf.m71094cC(true);
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getSdkType:" + strM71094cC);
                return strM71094cC;
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            public final String getSdkVersion() {
                String strM71095cD = C15580bf.m71095cD(true);
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getSdkVersion:" + strM71095cD);
                return strM71095cD;
            }

            @Override // com.kwad.sdk.p1147e.InterfaceC15332a
            public final String getAppId() {
                String strM71096cE = C15580bf.m71096cE(true);
                C14994c.m68247d("SDKPrivateSafetyDataUtil", "getAppId:" + strM71096cE);
                return strM71096cE;
            }
        };
    }
}
