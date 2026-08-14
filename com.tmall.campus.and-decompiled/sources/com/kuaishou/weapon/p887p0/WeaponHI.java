package com.kuaishou.weapon.p887p0;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class WeaponHI {

    /* JADX INFO: renamed from: as */
    public static boolean f54159as = false;
    public static String cookieData = "";
    public static String encryENV = "";
    public static String hostVersionName = "";

    /* JADX INFO: renamed from: ii */
    public static int f54160ii = 0;
    public static List<Integer> isList = null;
    public static boolean isLoad = true;
    public static Context mContext = null;
    public static IWeaponInitParams mParams = null;
    public static String sChannel = "";
    public static String sKDeviceId = "";
    public static String sKSAppkey = "";
    public static String sKSSdkver = "";
    public static String sKSSecKey = "";
    public static String sUserId = "";
    public static String skProductName = "";

    public static void setPS(final boolean z) {
        try {
            C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.WeaponHI.1
                @Override // java.lang.Runnable
                public final void run() {
                    Context context = WeaponHI.mContext;
                    if (context != null) {
                        C12996h c12996hM58591a = C12996h.m58591a(context, "re_po_rt");
                        boolean z2 = z;
                        if (!z2) {
                            c12996hM58591a.m58597a("a1_p_s_p_s_c_b", Boolean.valueOf(z2));
                            return;
                        }
                        if (c12996hM58591a.m58613e("a1_p_s_p_s_c_b")) {
                            return;
                        }
                        c12996hM58591a.m58597a("a1_p_s_p_s_c_b", Boolean.valueOf(z));
                        try {
                            if (c12996hM58591a.m58607c(C12981dd.f54582bq, 1) == 1) {
                                C12979db.m58487a(WeaponHI.mContext).m58488a(103);
                                C12976cz.m58477a(WeaponHI.mContext).m58478a(103, 0);
                                C12978da.m58484a(WeaponHI.mContext).m58485a(103);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    public static void init(Context context, final IWeaponInitParams iWeaponInitParams) {
        try {
            Context applicationContext = context.getApplicationContext();
            mContext = applicationContext;
            if (applicationContext instanceof Application) {
                C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.WeaponHI.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            IWeaponInitParams iWeaponInitParams2 = iWeaponInitParams;
                            WeaponHI.mParams = iWeaponInitParams2;
                            WeaponHI.sKSAppkey = iWeaponInitParams2.getAppKey();
                            WeaponHI.sKSSecKey = iWeaponInitParams.getSecKey();
                            WeaponHI.sKSSdkver = "5.4.3";
                            WeaponHI.hostVersionName = C12929bf.m58247q(WeaponHI.mContext);
                            WeaponHI.sKDeviceId = iWeaponInitParams.getDeviceId();
                            WeaponHI.skProductName = iWeaponInitParams.getProductName();
                            WeaponHI.sUserId = iWeaponInitParams.getUserId();
                            WeaponHI.sChannel = iWeaponInitParams.getChannel();
                            WeaponHI.f54159as = iWeaponInitParams.getAPPLISTSwitch();
                            WeaponHI.isLoad = iWeaponInitParams.isLoadSo();
                            WeaponHI.cookieData = C12929bf.m58255y(WeaponHI.mContext);
                            try {
                                C12996h c12996hM58591a = C12996h.m58591a(WeaponHI.mContext, "re_po_rt");
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put(C13009t.f54740a, C12961ck.m58399m());
                                jSONObject.put("d", C12961ck.m58398b(WeaponHI.mContext));
                                jSONObject.put("a", C12929bf.m58247q(WeaponHI.mContext));
                                jSONObject.put("p", C12929bf.m58249s(WeaponHI.mContext));
                                jSONObject.put("s", "5.4.3");
                                jSONObject.put("n", TextUtils.isEmpty(c12996hM58591a.m58593a(C12981dd.f54592g)) ? 1 : 0);
                                WeaponHI.encryENV = new C12935bl(WeaponHI.mContext).m58325c(jSONObject.toString());
                                String strM58593a = c12996hM58591a.m58593a(C12981dd.f54606u);
                                if (!TextUtils.isEmpty(strM58593a)) {
                                    WeaponHI.isList = Arrays.asList(strM58593a.split(SymbolExpUtil.SYMBOL_VERTICALBAR));
                                    WeaponHI.f54160ii = c12996hM58591a.m58607c(C12981dd.f54607v, 5);
                                }
                            } catch (Throwable unused) {
                            }
                            WeaponHI.init(WeaponHI.sKSAppkey, WeaponHI.sKSSecKey, iWeaponInitParams.getPrivacySwitch());
                        } catch (Throwable unused2) {
                        }
                    }
                });
            } else {
                Log.e("Risk", "context  is not application！！！");
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void init(String str, String str2, boolean z) {
        try {
            C12996h.m58591a(mContext, "re_po_rt").m58597a("a1_p_s_p_s", Boolean.valueOf(z));
            C13003n.m58645a();
            C12941br.m58347a(mContext);
            C12940bq.m58336a(mContext);
        } catch (Exception unused) {
        }
        C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.WeaponHI.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C13006q c13006qM58687a = C13006q.m58687a(WeaponHI.mContext);
                    if (c13006qM58687a == null) {
                        return;
                    }
                    c13006qM58687a.m58691a();
                } catch (Exception unused2) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: iD */
    public static void m58040iD() {
        try {
            m58041iP(mContext);
        } catch (Throwable unused) {
        }
        try {
            C12976cz.m58477a(mContext).m58478a(100, 0);
            C12972cv.m58460a(mContext).m58461a(100);
            C12979db.m58487a(mContext).m58488a(100);
            C12974cx.m58466a(mContext).m58467a(100);
            C12980dc.m58490a(mContext).m58491a(100);
            C12975cy.m58469a(mContext).m58475a();
            C12978da.m58484a(mContext).m58485a(100);
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: iP */
    public static void m58041iP(Context context) {
        try {
            long jM58498b = C12981dd.m58492a(context).m58498b();
            long jCurrentTimeMillis = (System.currentTimeMillis() - jM58498b) - (((long) C12996h.m58591a(context, "re_po_rt").m58607c(C12981dd.f54593h, 12)) * C12930bg.f54279s);
            if (jM58498b < 1 || jCurrentTimeMillis > 0) {
                C13003n.m58645a().m58647a(new RunnableC12971cu(context));
            }
        } catch (Throwable unused) {
        }
    }
}
