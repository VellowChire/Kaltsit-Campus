package com.byazt.p576oz;

import android.text.TextUtils;
import com.anythink.core.common.p115b.C4541e;
import com.anythink.core.common.p183r.C5084g;
import com.anythink.core.p215e.C5271j;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p581pe.C9450mj;
import com.byazt.p622rc.C9715t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.xlh.InterfaceC10751t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.kuaishou.weapon.p887p0.C13009t;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 848, 16})
public abstract class AbstractC9427vf {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10751t f42074a;

    /* JADX INFO: renamed from: vf */
    public final Map<String, String> f42075vf = new HashMap();

    /* JADX INFO: renamed from: a */
    public abstract boolean mo44985a(String str, JSONObject jSONObject, Map<String, Object> map);

    /* JADX INFO: renamed from: vf */
    public abstract Map<String, String> mo44987vf();

    /* JADX INFO: renamed from: vf */
    public abstract JSONObject mo44988vf(C9715t c9715t);

    /* JADX INFO: renamed from: vf */
    public abstract void mo44990vf(String str, int i, String str2);

    /* JADX INFO: renamed from: vf */
    public abstract void mo44991vf(String str, String str2);

    public AbstractC9427vf(String str) {
        this.f42074a = C10726dt.m52709vf(C8157vf.m36867l().m36892ju(), str);
        m45031t();
    }

    /* JADX INFO: renamed from: vf */
    public void m45035vf(int i, String str, int i2, double d) {
        if (i2 == 1) {
            m45028vf(i, str, d);
        } else if (i2 == 3) {
            m45021a(i, str, d);
        } else if (i2 == 2) {
            m45023t(i, str, d);
        }
    }

    /* JADX INFO: renamed from: vf */
    public double m45032vf(int i, String str, int i2) {
        if (i2 == 1) {
            return BigDecimal.valueOf(Double.parseDouble(m45025vf(i, str))).setScale(2, RoundingMode.HALF_UP).doubleValue();
        }
        if (i2 == 3) {
            return BigDecimal.valueOf(Double.parseDouble(m45020a(i, str))).setScale(2, RoundingMode.HALF_UP).doubleValue();
        }
        if (i2 == 2) {
            return BigDecimal.valueOf(Double.parseDouble(m45022t(i, str))).setScale(2, RoundingMode.HALF_UP).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: vf */
    public void m45034vf(double d, double d2, String str, String str2) {
        if (this.f42074a == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        m45037vf(str, "_last_post_cpm_", str2, d);
        m45037vf(str, "_last_bidding_cpm_", str2, d2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013e  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double[] m45039vf(int i, double d, double d2, String str, String str2) {
        double dDoubleValue;
        double dDoubleValue2;
        double dDoubleValue3;
        int i2;
        int i3;
        String string = this.f42074a.getString(str2 + "_last_post_cpm_", "");
        String string2 = this.f42074a.getString(str2 + "_last_load_cpm_", "");
        String string3 = this.f42074a.getString(str2 + "_last_bidding_cpm_", "");
        if (!TextUtils.isEmpty(string)) {
            String[] strArrSplit = string.split("_");
            if (strArrSplit.length == 2) {
                String str3 = strArrSplit[0];
                if (TextUtils.isEmpty(str3) || !TextUtils.equals(str3, str)) {
                    dDoubleValue = 0.0d;
                } else {
                    String str4 = strArrSplit[1];
                    if (TextUtils.isEmpty(str4)) {
                        str4 = "0";
                    }
                    dDoubleValue = BigDecimal.valueOf(Double.parseDouble(str4)).setScale(2, RoundingMode.HALF_UP).doubleValue();
                }
            }
        }
        if (!TextUtils.isEmpty(string2)) {
            String[] strArrSplit2 = string2.split("_");
            if (strArrSplit2.length == 2) {
                String str5 = strArrSplit2[0];
                if (TextUtils.isEmpty(str5) || !TextUtils.equals(str5, str)) {
                    dDoubleValue2 = 0.0d;
                } else {
                    String str6 = strArrSplit2[1];
                    if (TextUtils.isEmpty(str6)) {
                        str6 = "0";
                    }
                    dDoubleValue2 = BigDecimal.valueOf(Double.parseDouble(str6)).setScale(2, RoundingMode.HALF_UP).doubleValue();
                }
            }
        }
        if (!TextUtils.isEmpty(string3)) {
            String[] strArrSplit3 = string3.split("_");
            if (strArrSplit3.length == 2) {
                String str7 = strArrSplit3[0];
                if (TextUtils.isEmpty(str7) || !TextUtils.equals(str7, str)) {
                    dDoubleValue3 = 0.0d;
                } else {
                    String str8 = strArrSplit3[1];
                    dDoubleValue3 = BigDecimal.valueOf(Double.parseDouble(TextUtils.isEmpty(str8) ? "0" : str8)).setScale(2, RoundingMode.HALF_UP).doubleValue();
                }
            }
        }
        if (d == 0.0d && dDoubleValue == 0.0d && dDoubleValue2 == 0.0d && d2 == 0.0d && dDoubleValue3 == 0.0d) {
            return new double[]{0.0d, 0.0d};
        }
        if (d != 0.0d) {
            dDoubleValue = d;
            i2 = 2;
        } else {
            i2 = 3;
        }
        if (d2 != 0.0d) {
            dDoubleValue3 = d2;
            i3 = 5;
        } else {
            i3 = 4;
        }
        if (dDoubleValue >= dDoubleValue2) {
            if (dDoubleValue >= dDoubleValue3) {
                dDoubleValue2 = dDoubleValue;
            } else {
                dDoubleValue2 = dDoubleValue3;
                i2 = i3;
            }
        } else if (dDoubleValue2 > dDoubleValue3) {
            i2 = 1;
        }
        if (i == 3 && i2 == 3) {
            i2 = 2;
        }
        return new double[]{dDoubleValue2, (i == 3 && i2 == 4) ? 5 : i2};
    }

    /* JADX INFO: renamed from: vf */
    public void m45037vf(String str, String str2, String str3, double d) {
        String str4 = str + str2;
        this.f42074a.put(str4, str3 + "_" + d);
    }

    /* JADX INFO: renamed from: a */
    public void m45030a() {
        Map all = this.f42074a.getAll();
        if (all != null) {
            for (Map.Entry entry : all.entrySet()) {
                if (entry != null) {
                    mo44991vf(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private synchronized void m45028vf(int i, String str, double d) {
        String str2 = "label_size_" + str;
        int i2 = this.f42074a.getInt(str2, 0) + 1;
        String strM45027vf = m45027vf(str, i2);
        String strM45026vf = m45026vf(str, d);
        mo44990vf(strM45027vf, i, strM45026vf);
        this.f42074a.put(strM45027vf, strM45026vf);
        this.f42074a.put(str2, i2);
    }

    /* JADX INFO: renamed from: vf */
    private String m45025vf(int i, String str) {
        if (!TextUtils.isEmpty(str) && i == 3) {
            double[] dArr = new double[2];
            Iterator<Map.Entry<String, String>> it = mo44987vf().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, String> next = it.next();
                if (next != null) {
                    String value = next.getValue();
                    if (!TextUtils.isEmpty(value) && value.contains(str)) {
                        String[] strArrSplit = value.split("_");
                        String str2 = strArrSplit[0];
                        String str3 = strArrSplit[1];
                        String str4 = strArrSplit[2];
                        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                            if (C8155a.m36855a().m41531vf(System.currentTimeMillis() - Long.parseLong(str4))) {
                                dArr[0] = dArr[0] + 1.0d;
                                dArr[1] = dArr[1] + Double.parseDouble(str3);
                            } else {
                                it.remove();
                                this.f42074a.remove(next.getKey());
                                String str5 = "label_size_" + str;
                                int i2 = this.f42074a.getInt(str5, 0);
                                if (i2 > 0) {
                                    this.f42074a.put(str5, i2 - 1);
                                }
                            }
                        }
                    }
                }
            }
            return m45033vf(dArr);
        }
        return "0";
    }

    /* JADX INFO: renamed from: a */
    private void m45021a(int i, String str, double d) {
        if (TextUtils.isEmpty(str) || i != 3) {
            return;
        }
        this.f42074a.put(str, d + "_" + System.currentTimeMillis());
        m45036vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m45036vf(String str) {
        for (int i = this.f42074a.getInt("label_size_" + str, 0); i > 0; i--) {
            try {
                String strM45027vf = m45027vf(str, i);
                this.f42074a.remove(strM45027vf);
                mo44987vf().remove(strM45027vf);
            } catch (Throwable th) {
                C8651a.m40003dt("CalculateLabelValueImpl", "clearFromSpByRit,ignore:" + th.toString());
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private String m45027vf(String str, int i) {
        return "cpm_key_" + str + "_" + i;
    }

    /* JADX INFO: renamed from: a */
    private String m45020a(int i, String str) {
        if (!TextUtils.isEmpty(str) && i == 3) {
            String string = this.f42074a.getString(str, null);
            if (!TextUtils.isEmpty(string) && !"0".equals(string)) {
                String[] strArrSplit = string.split("_");
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    if (C8155a.m36855a().m41531vf(System.currentTimeMillis() - Long.parseLong(str3))) {
                        return str2;
                    }
                    this.f42074a.remove(str);
                }
            }
        }
        return "0";
    }

    /* JADX INFO: renamed from: vf */
    private String m45026vf(String str, double d) {
        return str + "_" + d + "_" + System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: t */
    private void m45023t(int i, String str, double d) {
        if (TextUtils.isEmpty(str) || i != 3) {
            return;
        }
        this.f42074a.put(str, d + "_" + System.currentTimeMillis());
        m45036vf(str);
    }

    /* JADX INFO: renamed from: t */
    private String m45022t(int i, String str) {
        if (!TextUtils.isEmpty(str) && i == 3) {
            String string = this.f42074a.getString(str, null);
            if (!TextUtils.isEmpty(string) && !"0".equals(string)) {
                String[] strArrSplit = string.split("_");
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    if (str3.matches("[0-9]+")) {
                        try {
                            if (C8155a.m36855a().m41531vf(System.currentTimeMillis() - Long.parseLong(str3))) {
                                return str2;
                            }
                            this.f42074a.remove(str);
                        } catch (NumberFormatException unused) {
                            this.f42074a.remove(str);
                            C9450mj.m45114vf("自定义上报 saveTime format exception valueTimestamp " + string);
                        }
                    } else {
                        this.f42074a.remove(str);
                        C9450mj.m45114vf("自定义上报 saveTime is not number valueTimestamp " + string);
                    }
                }
            }
        }
        return "0";
    }

    /* JADX INFO: renamed from: vf */
    public String m45033vf(double[] dArr) {
        double d = dArr[0];
        if (d != 0.0d) {
            return new BigDecimal(dArr[1] / d).setScale(2, RoundingMode.HALF_UP).toString();
        }
        return "-1.0";
    }

    /* JADX INFO: renamed from: t */
    public void m45031t() {
        this.f42075vf.put("0", "a");
        this.f42075vf.put("1", "b");
        this.f42075vf.put("2", "c");
        this.f42075vf.put("3", "d");
        this.f42075vf.put("4", C4541e.f11120a);
        this.f42075vf.put("5", "f");
        this.f42075vf.put("6", C5084g.f16817a);
        this.f42075vf.put("7", IAdInterListener.AdReqParam.HEIGHT);
        this.f42075vf.put("8", "i");
        this.f42075vf.put("9", C5271j.f18472a);
        this.f42075vf.put(".", C13009t.f54740a);
    }

    /* JADX INFO: renamed from: a */
    public String m45029a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (char c : charArray) {
            sb.append(this.f42075vf.get(String.valueOf(c)));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static String m45024vf(int i) {
        switch (i) {
            case 1:
                return "banner";
            case 2:
                return MediationConstant.RIT_TYPE_INTERSTITIAL;
            case 3:
            case 4:
                return MediationConstant.RIT_TYPE_SPLASH;
            case 5:
                return "native";
            case 6:
            default:
                return null;
            case 7:
                return MediationConstant.RIT_TYPE_REWARD_VIDEO;
            case 8:
                return "fullscreenVideo";
            case 9:
                return MediationConstant.RIT_TYPE_DRAW;
            case 10:
                return MediationConstant.RIT_TYPE_INTERSTITIAL_FULL;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m45038vf(String str, JSONObject jSONObject, Map<String, Object> map) {
        if (!C8155a.m36855a().m41539xp() || TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (mo44985a(str, jSONObject2, map == null ? new HashMap<>() : map)) {
            try {
                jSONObject.putOpt("label", jSONObject2);
                if (map == null || map.get(HiAnalyticsConstant.BI_KEY_COST_TIME) == null) {
                    return;
                }
                jSONObject.put("uvalueExcTime", map.get(HiAnalyticsConstant.BI_KEY_COST_TIME));
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
    }
}
