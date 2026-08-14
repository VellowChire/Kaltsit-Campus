package com.byazt.ens;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.app.NotificationCompat;
import com.ali.user.mobile.login.action.LoginResActions;
import com.amap.api.services.district.DistrictSearchQuery;
import com.byazt.cxp.C7461dt;
import com.byazt.dht.C7507a;
import com.byazt.dht.C7508dt;
import com.byazt.dht.C7509t;
import com.byazt.dht.C7510vf;
import com.byazt.orr.C9359a;
import com.byazt.p271az.C7079gq;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8831vf;
import com.byazt.p505ln.C8832w;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11143tn;
import com.byazt.xjb.C10735vf;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.kuaishou.weapon.p887p0.C12995g;
import com.mobile.auth.gatewayauth.Constant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.byazt.ens.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, LoginResActions.LoginFailCode.LOGIN_CONTEXT_NULL_EXCEPTION, 16})
public class C7656vf {

    /* JADX INFO: renamed from: ju */
    public static final List<String> f32625ju = Arrays.asList("-10001", Constant.CODE_ERROR_UNKNOWN_FAIL, "103111", "105002", "-5", "-2", "-15", "-10", "-11");

    /* JADX INFO: renamed from: vf */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C7656vf f32626vf;

    /* JADX INFO: renamed from: a */
    public final Context f32627a;

    /* JADX INFO: renamed from: dt */
    public final C7079gq f32628dt;

    /* JADX INFO: renamed from: i */
    public final C7461dt f32631i;

    /* JADX INFO: renamed from: t */
    public final C7509t f32634t;

    /* JADX INFO: renamed from: y */
    public String[] f32636y;

    /* JADX INFO: renamed from: mj */
    public final AtomicBoolean f32633mj = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g */
    public long f32630g = 0;

    /* JADX INFO: renamed from: fo */
    public long f32629fo = 0;

    /* JADX INFO: renamed from: z */
    public long f32637z = 0;

    /* JADX INFO: renamed from: l */
    public long f32632l = 0;

    /* JADX INFO: renamed from: w */
    public boolean f32635w = true;

    private C7656vf(Context context) {
        this.f32627a = context;
        this.f32634t = C7509t.m32113vf(context);
        C7461dt c7461dtM31667vf = C7461dt.m31667vf();
        this.f32631i = c7461dtM31667vf;
        if (c7461dtM31667vf != null) {
            String strM31697t = c7461dtM31667vf.m31697t("cr", 3300000L);
            if (!TextUtils.isEmpty(strM31697t)) {
                this.f32628dt = new C7079gq(c7461dtM31667vf.m31697t("vd", m33228vf(strM31697t)), c7461dtM31667vf.m31697t(NotificationCompat.CATEGORY_ERROR, m33228vf(strM31697t)), c7461dtM31667vf.m31697t(Common.tkStr, m33228vf(strM31697t)), c7461dtM31667vf.m31697t("cr", m33228vf(strM31697t)));
            } else {
                this.f32628dt = new C7079gq("", "", "", "");
            }
            m33227t();
            return;
        }
        this.f32628dt = new C7079gq("", BiddingConst.ADN_ID.OTHER, "", "");
    }

    /* JADX INFO: renamed from: vf */
    private long m33228vf(String str) {
        String str2;
        switch (str.hashCode()) {
            case 49:
                str2 = "1";
                break;
            case 50:
                return str.equals("2") ? 50000L : 3300000L;
            case 51:
                str2 = "3";
                break;
            default:
                return 3300000L;
        }
        str.equals(str2);
        return 3300000L;
    }

    /* JADX INFO: renamed from: a */
    private boolean m33222a() {
        C7461dt c7461dt = this.f32631i;
        if (c7461dt != null) {
            String strM31697t = c7461dt.m31697t("cr", 3300000L);
            if (!TextUtils.isEmpty(strM31697t) && !TextUtils.isEmpty(this.f32631i.m31697t(Common.tkStr, m33228vf(strM31697t)))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    private void m33227t() {
        C7461dt c7461dt = this.f32631i;
        if (c7461dt != null) {
            this.f32629fo = c7461dt.m31669a("uni_fir_ts", 0L);
            if (C11136po.m54569vf(System.currentTimeMillis(), this.f32629fo)) {
                this.f32637z = this.f32631i.m31669a("uni_times", 0L);
                this.f32632l = this.f32631i.m31669a("uni_ts", 0L);
            } else {
                this.f32637z = 0L;
                this.f32632l = 0L;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7656vf m33231vf(Context context) {
        if (f32626vf == null) {
            synchronized (C7656vf.class) {
                try {
                    if (f32626vf == null) {
                        f32626vf = new C7656vf(context);
                    }
                } finally {
                }
            }
        }
        return f32626vf;
    }

    /* JADX INFO: renamed from: vf */
    public C7079gq m33236vf() {
        if (m33222a() || !this.f32635w) {
            return this.f32628dt;
        }
        if (!this.f32633mj.compareAndSet(false, true)) {
            return this.f32628dt;
        }
        C8811fo.m41000vf().post(new Runnable() { // from class: com.byazt.ens.vf.1
            /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00ea  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                int iM32117vf;
                String strConcat;
                final ArrayList arrayList = new ArrayList();
                if (C9359a.m44236vf(C7656vf.this.f32627a, C12995g.f54641b) != -1) {
                    iM32117vf = C7656vf.this.f32634t.m32117vf();
                    if (iM32117vf != 3 || C9359a.m44236vf(C7656vf.this.f32627a, "android.permission.CHANGE_NETWORK_STATE") != -1) {
                        if (iM32117vf != 3 && iM32117vf != 2) {
                            strConcat = "4".concat(String.valueOf(iM32117vf));
                        } else {
                            String simOperatorCode = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getSimOperatorCode();
                            simOperatorCode.hashCode();
                            switch (simOperatorCode) {
                                case "0":
                                    C7656vf.this.f32635w = false;
                                    strConcat = "3";
                                    break;
                                case "1":
                                    arrayList.add("https://msg.cmpassport.com/h5/getMobile");
                                    strConcat = "";
                                    break;
                                case "2":
                                    arrayList.add("https://nisportal.10010.com:9001/api?appid=1554778161154");
                                    strConcat = "";
                                    break;
                                case "3":
                                    arrayList.add("https://id6.me/gw/preuniq.do");
                                    strConcat = "";
                                    break;
                                case "4":
                                case "6":
                                    arrayList.add("https://msg.cmpassport.com/h5/getMobile");
                                    arrayList.add("https://id6.me/gw/preuniq.do");
                                    arrayList.add("https://nisportal.10010.com:9001/api?appid=1554778161154");
                                    strConcat = "";
                                    break;
                                default:
                                    C7656vf.this.f32635w = false;
                                    strConcat = "2";
                                    break;
                            }
                        }
                    }
                    if (TextUtils.isEmpty(strConcat)) {
                        C7656vf.this.f32628dt.m27989vf("", strConcat, "", "");
                        C7656vf.this.f32633mj.set(false);
                        return;
                    }
                    C7656vf.this.f32628dt.m27989vf("", "1", "", "");
                    if (iM32117vf == 3) {
                        C7656vf.this.f32634t.m32118vf(new C7509t.vf() { // from class: com.byazt.ens.vf.1.1
                            @Override // com.byazt.dht.C7509t.vf
                            /* JADX INFO: renamed from: vf */
                            public void mo32120vf(Network network) {
                                if (network == null) {
                                    C7656vf.this.m33224dt();
                                } else {
                                    C7656vf.this.m33233vf(network, (List<String>) arrayList);
                                }
                            }
                        });
                        return;
                    } else {
                        C7656vf.this.m33233vf((Network) null, arrayList);
                        return;
                    }
                }
                iM32117vf = 0;
                C7656vf.this.f32635w = false;
                strConcat = "5";
                if (TextUtils.isEmpty(strConcat)) {
                }
            }
        });
        return this.f32628dt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010b A[ADDED_TO_REGION, EDGE_INSN: B:76:0x010b->B:58:0x010b BREAK  A[LOOP:0: B:3:0x0007->B:79:0x0007], REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m33233vf(Network network, List<String> list) {
        int iHashCode;
        byte b;
        String str;
        String str2;
        String strM32111vf;
        String str3;
        String strM32109vf;
        for (String str4 : list) {
            try {
                iHashCode = str4.hashCode();
            } catch (Exception unused) {
                this.f32628dt.m27989vf("", "6", "", "");
            }
            if (iHashCode == 15305274) {
                if (str4.equals("https://msg.cmpassport.com/h5/getMobile")) {
                    b = 0;
                }
                if (b != 0) {
                }
                m33232vf(network, strM32111vf, strM32109vf, str, str3, str2);
                if (!TextUtils.isEmpty(this.f32628dt.m27984a())) {
                }
            } else {
                if (iHashCode != 899606572) {
                    b = (iHashCode == 1964448447 && str4.equals("https://id6.me/gw/preuniq.do")) ? (byte) 1 : (byte) -1;
                    if (b != 0) {
                        if (b == 1) {
                            String strM41164vf = C8831vf.m41164vf(8);
                            str2 = strM41164vf;
                            str = "3";
                            strM32109vf = null;
                            str3 = "1";
                            strM32111vf = C7508dt.m32111vf(str4, strM41164vf);
                        } else {
                            if (b == 2) {
                                long j = this.f32637z + 1;
                                this.f32637z = j;
                                C7461dt c7461dt = this.f32631i;
                                if (c7461dt != null) {
                                    c7461dt.m31705vf("uni_times", j);
                                    if (this.f32637z == 1) {
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        this.f32629fo = jCurrentTimeMillis;
                                        this.f32631i.m31705vf("uni_fir_ts", jCurrentTimeMillis);
                                    }
                                }
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                str = "2";
                                if (C11136po.m54569vf(jCurrentTimeMillis2, this.f32629fo) && this.f32637z >= 30 && jCurrentTimeMillis2 - this.f32632l < 3000000) {
                                    this.f32628dt.m27989vf("2", "7", "", "2");
                                } else {
                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    this.f32632l = jCurrentTimeMillis3;
                                    C7461dt c7461dt2 = this.f32631i;
                                    if (c7461dt2 != null) {
                                        c7461dt2.m31705vf("uni_ts", jCurrentTimeMillis3);
                                    }
                                    strM32111vf = str4;
                                    strM32109vf = null;
                                    str2 = null;
                                    str3 = "2";
                                }
                            } else {
                                this.f32633mj.set(false);
                                return;
                            }
                            if (!TextUtils.isEmpty(this.f32628dt.m27984a()) || (!TextUtils.isEmpty(this.f32628dt.m27987vf()) && !f32625ju.contains(this.f32628dt.m27987vf()))) {
                                break;
                            }
                        }
                    } else {
                        str = "1";
                        str2 = null;
                        strM32111vf = str4;
                        str3 = "0";
                        strM32109vf = C7508dt.m32109vf();
                    }
                    m33232vf(network, strM32111vf, strM32109vf, str, str3, str2);
                    if (!TextUtils.isEmpty(this.f32628dt.m27984a())) {
                        break;
                    }
                    break;
                    break;
                }
                if (str4.equals("https://nisportal.10010.com:9001/api?appid=1554778161154")) {
                    b = 2;
                }
                if (b != 0) {
                }
                m33232vf(network, strM32111vf, strM32109vf, str, str3, str2);
                if (!TextUtils.isEmpty(this.f32628dt.m27984a())) {
                }
            }
        }
        if (!TextUtils.isEmpty(this.f32628dt.m27987vf()) && f32625ju.contains(this.f32628dt.m27987vf())) {
            this.f32635w = false;
        }
        m33224dt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public void m33224dt() {
        this.f32633mj.set(false);
        this.f32634t.m32116a();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m33232vf(Network network, String str, String str2, String str3, String str4, String str5) {
        byte b;
        String str6;
        String string;
        String strOptString;
        JSONObject jSONObjectM32108vf = ("1".equals(str3) && TextUtils.isEmpty(str2)) ? null : C7507a.m32108vf(network, str, str2);
        String str7 = "";
        if (jSONObjectM32108vf != null) {
            try {
                switch (str3.hashCode()) {
                    case 49:
                        b = !str3.equals("1") ? (byte) -1 : (byte) 0;
                        break;
                    case 50:
                        if (str3.equals("2")) {
                            b = 2;
                            break;
                        }
                        break;
                    case 51:
                        if (str3.equals("3")) {
                            b = 1;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                if (b == 0) {
                    JSONObject jSONObject = jSONObjectM32108vf.getJSONObject(AgooConstants.MESSAGE_BODY);
                    String string2 = jSONObject.getString(com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE);
                    if (!"103000".equals(string2)) {
                        str6 = "";
                        str7 = string2;
                    } else {
                        string = jSONObject.getString("token");
                        str6 = string;
                        str7 = "0";
                    }
                } else if (b == 1) {
                    String strValueOf = String.valueOf(jSONObjectM32108vf.getInt("result"));
                    if (!"0".equals(strValueOf)) {
                        str7 = strValueOf;
                        str6 = "";
                    } else {
                        string = new JSONObject(C7510vf.m32122vf(false, C8832w.m41172vf(jSONObjectM32108vf.getString("data")), str5)).getString("accessCode");
                        str6 = string;
                        str7 = "0";
                    }
                } else if (b != 2) {
                    str6 = "";
                } else {
                    if (!jSONObjectM32108vf.has("code")) {
                        strOptString = "";
                    } else {
                        strOptString = jSONObjectM32108vf.optString("code");
                    }
                    if (jSONObjectM32108vf.has("authurl")) {
                        String string3 = jSONObjectM32108vf.getString("authurl");
                        if (!TextUtils.isEmpty(string3)) {
                            Pair<String, String> pairM33230vf = m33230vf(network, string3 + "/api?appid=1554778161154", str3, str4);
                            Object obj = pairM33230vf.first;
                            if (obj != null) {
                                strOptString = (String) obj;
                            }
                            Object obj2 = pairM33230vf.second;
                            if (obj2 != null) {
                                str7 = (String) obj2;
                            }
                        }
                    }
                    str6 = str7;
                    str7 = strOptString;
                }
                this.f32628dt.m27989vf(str4, str7, str6, str3);
                if (this.f32631i == null || TextUtils.isEmpty(str6)) {
                    return;
                }
                this.f32631i.m31700t("vd", str4);
                this.f32631i.m31700t("cr", str3);
                this.f32631i.m31700t(NotificationCompat.CATEGORY_ERROR, str7);
                this.f32631i.m31700t(Common.tkStr, str6);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        this.f32628dt.m27989vf(str4, "6", "", str3);
    }

    /* JADX INFO: renamed from: vf */
    private Pair<String, String> m33230vf(Network network, String str, String str2, String str3) {
        String string;
        JSONObject jSONObjectM32108vf = C7507a.m32108vf(network, str, null);
        try {
            if (jSONObjectM32108vf == null) {
                this.f32628dt.m27989vf(str3, "6", "", str2);
                return new Pair<>("6", "");
            }
            String string2 = jSONObjectM32108vf.has("err_code") ? jSONObjectM32108vf.getString("err_code") : "6";
            if (this.f32636y == null || System.currentTimeMillis() - this.f32630g > C12930bg.f54279s) {
                this.f32636y = C11143tn.m54633a(C10735vf.m52727i());
                this.f32630g = System.currentTimeMillis();
            }
            String[] strArr = this.f32636y;
            if (strArr.length == 2 && !TextUtils.isEmpty(strArr[1])) {
                this.f32628dt.m27988vf(this.f32636y[1]);
            }
            if (jSONObjectM32108vf.has(DistrictSearchQuery.KEYWORDS_PROVINCE)) {
                this.f32628dt.m27985a(jSONObjectM32108vf.getString(DistrictSearchQuery.KEYWORDS_PROVINCE));
            }
            if (!jSONObjectM32108vf.has("code")) {
                string = "";
            } else {
                string2 = "0";
                string = jSONObjectM32108vf.getString("code");
            }
            return new Pair<>(string2, string);
        } catch (Throwable unused) {
            return new Pair<>("6", "");
        }
    }
}
