package p007cj.mobile.p013jt.core.modle;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2343q0;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.modle.AdError;
import p007cj.mobile.p013jt.core.modle.merger.C2481f;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.u */
/* JADX INFO: loaded from: classes.dex */
public final class C2502u {

    /* JADX INFO: renamed from: a */
    public final JuTuiAdSlot f3783a;

    /* JADX INFO: renamed from: b */
    public long f3784b;

    /* JADX INFO: renamed from: c */
    public AdError f3785c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f3786d = new ArrayList();

    public C2502u(JuTuiAdSlot juTuiAdSlot) {
        this.f3783a = juTuiAdSlot;
    }

    /* JADX INFO: renamed from: a */
    public final void m1703a(AdErrorCode adErrorCode) {
        this.f3785c = new AdError.Builder().fromAdErrorCode(adErrorCode).build();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m1704a(String str) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e) {
            e.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject != null) {
            if (jSONObject.optInt("code") == 1) {
                C2499r c2499rFromJson = C2499r.fromJson(jSONObject);
                if (c2499rFromJson != null) {
                    C2496o c2496o = c2499rFromJson.f3749a;
                    if (c2496o != null) {
                        String str2 = c2496o.f3743b;
                        C2343q0.m1543a(str2, 4);
                        List list = c2496o.f3742a;
                        if (list != null && list.size() > 0) {
                            C2475m c2475m = (C2475m) list.get(0);
                            this.f3786d.clear();
                            List list2 = c2475m.f3715a;
                            int iMin = Math.min(list2.size(), this.f3783a.getMaxAdNum());
                            for (int i = 0; i < iMin; i++) {
                                C2469h c2469h = (C2469h) list2.get(0);
                                if (c2469h != null) {
                                    C2468g0 c2468g0 = new C2468g0(str2);
                                    C2481f c2481f = C2467g.f3683f;
                                    C2500s c2500s = c2468g0.f3686c;
                                    c2481f.getClass();
                                    if (c2500s != null) {
                                        c2500s.f3754c = c2475m.f3717c;
                                        c2500s.f3755d = c2475m.f3716b;
                                        c2500s.f3753b = c2475m.f3718d;
                                        c2500s.f3752a = c2475m.f3719e;
                                        c2500s.f3759h = c2475m.f3724j;
                                        c2500s.f3760i = c2475m.f3723i;
                                        c2500s.f3758g = c2475m.f3722h;
                                        c2500s.f3761j = c2475m.f3725k;
                                        c2500s.f3757f = c2475m.f3721g;
                                        c2500s.f3756e = c2475m.f3720f;
                                        c2500s.f3762k = c2475m.f3726l;
                                        c2500s.f3763l = c2475m.f3728n;
                                        c2500s.f3764m = c2475m.f3727m;
                                        c2500s.f3765n = c2475m.f3729o;
                                        c2500s.f3768q = c2475m.f3732r;
                                        c2500s.f3769r = c2475m.f3733s;
                                        c2500s.f3767p = c2475m.f3731q;
                                        c2500s.f3766o = c2475m.f3730p;
                                        c2500s.f3770s = c2475m.f3734t;
                                        c2500s.f3771t = c2475m.f3735u;
                                        c2500s.f3772u = c2475m.f3736v;
                                    }
                                    int i2 = 0;
                                    while (true) {
                                        ArrayList arrayList = C2467g.f3678a;
                                        if (i2 >= arrayList.size()) {
                                            break;
                                        }
                                        ((InterfaceC2465f) arrayList.get(i2)).mo1684a(c2468g0, c2469h);
                                        i2++;
                                    }
                                    if (!TextUtils.isEmpty(c2469h.f3693d)) {
                                        C2504w c2504w = new C2504w();
                                        c2504w.f3790a = c2469h.f3691b;
                                        c2504w.f3792c = c2469h.f3692c;
                                        c2504w.f3791b = c2469h.f3693d;
                                        c2504w.f3793d = c2469h.f3701l;
                                        c2504w.f3794e = c2469h.f3702m;
                                        c2504w.f3795f = c2469h.f3703n;
                                        c2468g0.f3689f = new AppInformation(c2504w);
                                    }
                                    this.f3786d.add(c2468g0);
                                }
                            }
                        } else {
                            this.f3785c = new AdError.Builder().setCode(c2499rFromJson.f3750b).setMessage(c2499rFromJson.f3751c).build();
                            throw new JSONException("response no ad");
                        }
                    } else {
                        this.f3785c = new AdError.Builder().setCode(c2499rFromJson.f3750b).setMessage(c2499rFromJson.f3751c).build();
                        throw new JSONException("response no have body");
                    }
                } else {
                    C2168a.m1335a("parse json exception");
                    m1703a(AdErrorCode.PARSE_ERROR);
                    throw new JSONException("parse json exception");
                }
            } else {
                int iOptInt = jSONObject.optInt("code");
                this.f3785c = new AdError.Builder().setCode(iOptInt).setMessage(jSONObject.optString("message")).build();
                throw new JSONException("response code not 1 , is " + iOptInt);
            }
        } else {
            m1703a(AdErrorCode.AD_CONTENT_ERROR);
            throw new JSONException("parse json exception");
        }
    }

    /* JADX INFO: renamed from: a */
    public final JuTuiAdSlot m1702a() {
        return this.f3783a;
    }
}
