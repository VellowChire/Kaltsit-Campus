package p007cj.mobile.p013jt.core.modle;

import com.anythink.core.p212d.p214b.C5255e;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.o */
/* JADX INFO: loaded from: classes.dex */
public final class C2496o {

    /* JADX INFO: renamed from: a */
    public List f3742a;

    /* JADX INFO: renamed from: b */
    public String f3743b;

    /* JADX INFO: renamed from: a */
    public static C2496o m1698a(JSONObject jSONObject) {
        ArrayList arrayList;
        C2475m c2475m;
        ArrayList arrayList2;
        JSONArray jSONArray;
        String str;
        C2469h c2469h;
        C2471i c2471i;
        ArrayList arrayList3;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        JSONArray jSONArray4;
        C2472j c2472j;
        JSONArray jSONArray5;
        ArrayList arrayList4;
        String str2;
        C2498q c2498q;
        JSONArray jSONArray6;
        String str3;
        C2497p c2497p;
        C2473k c2473k;
        C2496o c2496o = new C2496o();
        c2496o.f3743b = jSONObject.optString("id");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ext");
        String str4 = "type";
        int i = 0;
        if (jSONObjectOptJSONObject != null) {
            new C2474l();
            jSONObjectOptJSONObject.optString("filltrack");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("endpoints");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList5 = new ArrayList();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject2 == null) {
                        c2473k = null;
                    } else {
                        c2473k = new C2473k();
                        jSONObjectOptJSONObject2.optString("appid");
                        jSONObjectOptJSONObject2.optString("clicktrack");
                        jSONObjectOptJSONObject2.optInt("hasad");
                        jSONObjectOptJSONObject2.optString("imptrack");
                        jSONObjectOptJSONObject2.optString("token");
                        jSONObjectOptJSONObject2.optString("filltrack");
                        jSONObjectOptJSONObject2.optInt("istemplaterender");
                        jSONObjectOptJSONObject2.optInt("isvariation");
                        jSONObjectOptJSONObject2.optString("requesttrack");
                        jSONObjectOptJSONObject2.optString("rewardsuccesstrack");
                        jSONObjectOptJSONObject2.optString("slotid");
                        jSONObjectOptJSONObject2.optInt("type");
                    }
                    if (c2473k != null) {
                        arrayList5.add(c2473k);
                    }
                }
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(AtomString.ATOM_groups);
        if (jSONArrayOptJSONArray2 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList6 = new ArrayList();
            int i3 = 0;
            while (i3 < jSONArrayOptJSONArray2.length()) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(i3);
                if (jSONObjectOptJSONObject3 == null) {
                    jSONArray = jSONArrayOptJSONArray2;
                    str = str4;
                    c2475m = null;
                } else {
                    c2475m = new C2475m();
                    jSONObjectOptJSONObject3.optString("impid");
                    jSONObjectOptJSONObject3.optInt(DinamicConstant.DEFAULT_TEMPLATE_TYPE);
                    c2475m.f3716b = jSONObjectOptJSONObject3.optInt("openway");
                    jSONObjectOptJSONObject3.optInt(Constant.PROTOCOL_WEB_VIEW_ORIENTATION);
                    c2475m.f3717c = jSONObjectOptJSONObject3.optDouble("shake_sensitive_value", 2.147483647E9d);
                    c2475m.f3718d = jSONObjectOptJSONObject3.optInt("skip_num");
                    c2475m.f3719e = jSONObjectOptJSONObject3.optInt("click_scale");
                    c2475m.f3720f = jSONObjectOptJSONObject3.optInt("maxTime");
                    c2475m.f3721g = jSONObjectOptJSONObject3.optBoolean("useSkip");
                    c2475m.f3722h = jSONObjectOptJSONObject3.optInt("closeNum");
                    c2475m.f3723i = jSONObjectOptJSONObject3.optInt("width");
                    c2475m.f3724j = jSONObjectOptJSONObject3.optInt("height");
                    c2475m.f3725k = jSONObjectOptJSONObject3.optInt("templateId");
                    c2475m.f3726l = jSONObjectOptJSONObject3.optInt("enableShake", i);
                    c2475m.f3727m = jSONObjectOptJSONObject3.optInt("enableSkipPenetrate", i);
                    c2475m.f3728n = jSONObjectOptJSONObject3.optInt("enableClosePenetrate", i);
                    c2475m.f3729o = jSONObjectOptJSONObject3.optInt("eCCB", 1);
                    c2475m.f3731q = jSONObjectOptJSONObject3.optInt("fct");
                    c2475m.f3732r = jSONObjectOptJSONObject3.optDouble("fcx");
                    c2475m.f3733s = jSONObjectOptJSONObject3.optDouble("fcy");
                    c2475m.f3730p = jSONObjectOptJSONObject3.optInt("fcty");
                    c2475m.f3735u = jSONObjectOptJSONObject3.optBoolean("autoPlay", true);
                    c2475m.f3734t = jSONObjectOptJSONObject3.optBoolean("mute", true);
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3.optJSONArray("ads");
                    if (jSONArrayOptJSONArray3 == null) {
                        jSONArray = jSONArrayOptJSONArray2;
                        str = str4;
                        arrayList2 = null;
                    } else {
                        arrayList2 = new ArrayList();
                        int i4 = i;
                        while (i4 < jSONArrayOptJSONArray3.length()) {
                            JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray3.optJSONObject(i4);
                            if (jSONObjectOptJSONObject4 == null) {
                                jSONArray2 = jSONArrayOptJSONArray2;
                                str2 = str4;
                                jSONArray3 = jSONArrayOptJSONArray3;
                                c2469h = null;
                            } else {
                                c2469h = new C2469h();
                                c2469h.f3691b = jSONObjectOptJSONObject4.optString("appDesc");
                                c2469h.f3692c = jSONObjectOptJSONObject4.optString("appPackageName");
                                c2469h.f3693d = jSONObjectOptJSONObject4.optString("appVersion");
                                jSONObjectOptJSONObject4.optString("brandName");
                                c2469h.f3695f = jSONObjectOptJSONObject4.optString("crid");
                                jSONObjectOptJSONObject4.optString("deepAppVersion");
                                c2469h.f3696g = jSONObjectOptJSONObject4.optString("deeplinkurl");
                                jSONObjectOptJSONObject4.optInt(AtomString.ATOM_EXT_exp);
                                c2469h.f3697h = jSONObjectOptJSONObject4.optInt("formatstyle");
                                jSONObjectOptJSONObject4.optInt("interactiontype");
                                c2469h.f3698i = jSONObjectOptJSONObject4.optString("link");
                                c2469h.f3699j = jSONObjectOptJSONObject4.optString("downloadurl");
                                jSONObjectOptJSONObject4.optInt("linkopentype");
                                c2469h.f3701l = jSONObjectOptJSONObject4.optString("permissionLink");
                                c2469h.f3702m = jSONObjectOptJSONObject4.optString("privacyagreement");
                                c2469h.f3703n = jSONObjectOptJSONObject4.optString("publisher");
                                c2469h.f3705p = jSONObjectOptJSONObject4.optInt(C5255e.a.f18114h);
                                c2469h.f3700k = jSONObjectOptJSONObject4.optJSONObject("extra");
                                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("app");
                                if (jSONObjectOptJSONObject5 == null) {
                                    c2471i = null;
                                } else {
                                    c2471i = new C2471i();
                                    jSONObjectOptJSONObject5.optString("contenttype");
                                    c2471i.f3710a = jSONObjectOptJSONObject5.optInt("format");
                                    jSONObjectOptJSONObject5.optString("hash");
                                    c2471i.f3711b = jSONObjectOptJSONObject5.optString("properties");
                                    jSONObjectOptJSONObject5.optString("size");
                                    jSONObjectOptJSONObject5.optString("url");
                                }
                                c2469h.f3690a = c2471i;
                                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject4.optJSONArray("attrs");
                                if (jSONArrayOptJSONArray4 == null) {
                                    jSONArray2 = jSONArrayOptJSONArray2;
                                    jSONArray3 = jSONArrayOptJSONArray3;
                                    arrayList3 = null;
                                } else {
                                    arrayList3 = new ArrayList();
                                    jSONArray2 = jSONArrayOptJSONArray2;
                                    int i5 = 0;
                                    while (i5 < jSONArrayOptJSONArray4.length()) {
                                        JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray4.optJSONObject(i5);
                                        if (jSONObjectOptJSONObject6 == null) {
                                            jSONArray4 = jSONArrayOptJSONArray4;
                                            jSONArray5 = jSONArrayOptJSONArray3;
                                            c2472j = null;
                                        } else {
                                            jSONArray4 = jSONArrayOptJSONArray4;
                                            c2472j = new C2472j();
                                            jSONArray5 = jSONArrayOptJSONArray3;
                                            c2472j.f3712a = jSONObjectOptJSONObject6.optString("code");
                                            c2472j.f3713b = jSONObjectOptJSONObject6.optInt("datatype");
                                            jSONObjectOptJSONObject6.optString("name");
                                            c2472j.f3714c = jSONObjectOptJSONObject6.optString("value");
                                        }
                                        if (c2472j != null) {
                                            arrayList3.add(c2472j);
                                        }
                                        i5++;
                                        jSONArrayOptJSONArray4 = jSONArray4;
                                        jSONArrayOptJSONArray3 = jSONArray5;
                                    }
                                    jSONArray3 = jSONArrayOptJSONArray3;
                                }
                                c2469h.f3694e = arrayList3;
                                JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject4.optJSONArray("trackings");
                                if (jSONArrayOptJSONArray5 == null) {
                                    str2 = str4;
                                    arrayList4 = null;
                                } else {
                                    arrayList4 = new ArrayList();
                                    int i6 = 0;
                                    while (i6 < jSONArrayOptJSONArray5.length()) {
                                        JSONObject jSONObjectOptJSONObject7 = jSONArrayOptJSONArray5.optJSONObject(i6);
                                        if (jSONObjectOptJSONObject7 == null) {
                                            jSONArray6 = jSONArrayOptJSONArray5;
                                            str3 = str4;
                                            c2498q = null;
                                        } else {
                                            c2498q = new C2498q();
                                            c2498q.f3747a = jSONObjectOptJSONObject7.optString(str4);
                                            JSONArray jSONArrayOptJSONArray6 = jSONObjectOptJSONObject7.optJSONArray("url");
                                            if (jSONArrayOptJSONArray6 != null) {
                                                ArrayList arrayList7 = new ArrayList();
                                                jSONArray6 = jSONArrayOptJSONArray5;
                                                str3 = str4;
                                                for (int i7 = 0; i7 < jSONArrayOptJSONArray6.length(); i7++) {
                                                    String strOptString = jSONArrayOptJSONArray6.optString(i7);
                                                    if (strOptString != null) {
                                                        arrayList7.add(strOptString);
                                                    }
                                                }
                                                c2498q.f3748b = arrayList7;
                                            } else {
                                                jSONArray6 = jSONArrayOptJSONArray5;
                                                str3 = str4;
                                            }
                                        }
                                        if (c2498q != null) {
                                            arrayList4.add(c2498q);
                                        }
                                        i6++;
                                        jSONArrayOptJSONArray5 = jSONArray6;
                                        str4 = str3;
                                    }
                                    str2 = str4;
                                }
                                c2469h.f3704o = arrayList4;
                            }
                            if (c2469h != null) {
                                arrayList2.add(c2469h);
                            }
                            i4++;
                            jSONArrayOptJSONArray2 = jSONArray2;
                            jSONArrayOptJSONArray3 = jSONArray3;
                            str4 = str2;
                        }
                        jSONArray = jSONArrayOptJSONArray2;
                        str = str4;
                    }
                    c2475m.f3715a = arrayList2;
                    JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject3.optJSONObject("taskInfo");
                    if (jSONObjectOptJSONObject8 == null) {
                        c2497p = null;
                    } else {
                        c2497p = new C2497p();
                        c2497p.f3744a = jSONObjectOptJSONObject8.optInt("taskType");
                        c2497p.f3745b = (float) jSONObjectOptJSONObject8.optDouble("taskDuration");
                        c2497p.f3746c = (float) jSONObjectOptJSONObject8.optDouble("taskAppearDelay");
                    }
                    c2475m.f3736v = c2497p;
                }
                if (c2475m != null) {
                    arrayList6.add(c2475m);
                }
                i3++;
                jSONArrayOptJSONArray2 = jSONArray;
                str4 = str;
                i = 0;
            }
            arrayList = arrayList6;
        }
        c2496o.f3742a = arrayList;
        return c2496o;
    }
}
