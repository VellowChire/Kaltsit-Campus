package com.smartdigimkt.p1367m3;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4556f;
import com.anythink.core.common.p157m.C4902f;
import com.anythink.core.p215e.C5273l;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1440y2.C19229g;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.m3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18240c extends AbstractC18242e {

    /* JADX INFO: renamed from: A */
    public String f67743A;

    /* JADX INFO: renamed from: B */
    public String f67744B;

    /* JADX INFO: renamed from: C */
    public String f67745C;

    /* JADX INFO: renamed from: D */
    public String f67746D;

    /* JADX INFO: renamed from: E */
    public String f67747E;

    /* JADX INFO: renamed from: F */
    public String f67748F;

    /* JADX INFO: renamed from: G */
    public String f67749G;

    /* JADX INFO: renamed from: H */
    public final String f67750H;

    /* JADX INFO: renamed from: I */
    public String f67751I;

    /* JADX INFO: renamed from: J */
    public String f67752J;

    /* JADX INFO: renamed from: K */
    public JSONObject f67753K;

    /* JADX INFO: renamed from: L */
    public String f67754L;

    /* JADX INFO: renamed from: M */
    public int f67755M = -1;

    /* JADX INFO: renamed from: N */
    public int f67756N = -1;

    /* JADX INFO: renamed from: O */
    public int f67757O = -1;

    /* JADX INFO: renamed from: P */
    public JSONObject f67758P;

    /* JADX INFO: renamed from: Q */
    public String f67759Q;

    /* JADX INFO: renamed from: R */
    public String f67760R;

    /* JADX INFO: renamed from: S */
    public String f67761S;

    /* JADX INFO: renamed from: T */
    public int f67762T;

    /* JADX INFO: renamed from: a */
    public String f67763a;

    /* JADX INFO: renamed from: b */
    public String f67764b;

    /* JADX INFO: renamed from: c */
    public String f67765c;

    /* JADX INFO: renamed from: d */
    public String f67766d;

    /* JADX INFO: renamed from: e */
    public String f67767e;

    /* JADX INFO: renamed from: f */
    public String f67768f;

    /* JADX INFO: renamed from: g */
    public String f67769g;

    /* JADX INFO: renamed from: h */
    public String f67770h;

    /* JADX INFO: renamed from: i */
    public String f67771i;

    /* JADX INFO: renamed from: j */
    public String f67772j;

    /* JADX INFO: renamed from: k */
    public String f67773k;

    /* JADX INFO: renamed from: l */
    public String f67774l;

    /* JADX INFO: renamed from: m */
    public String f67775m;

    /* JADX INFO: renamed from: n */
    public String f67776n;

    /* JADX INFO: renamed from: o */
    public String f67777o;

    /* JADX INFO: renamed from: p */
    public String f67778p;

    /* JADX INFO: renamed from: q */
    public String f67779q;

    /* JADX INFO: renamed from: r */
    public String f67780r;

    /* JADX INFO: renamed from: s */
    public String f67781s;

    /* JADX INFO: renamed from: t */
    public String f67782t;

    /* JADX INFO: renamed from: u */
    public String f67783u;

    /* JADX INFO: renamed from: v */
    public String f67784v;

    /* JADX INFO: renamed from: w */
    public String f67785w;

    /* JADX INFO: renamed from: x */
    public String f67786x;

    /* JADX INFO: renamed from: y */
    public String f67787y;

    /* JADX INFO: renamed from: z */
    public String f67788z;

    public C18240c() {
        C19229g.m78213f().getClass();
        this.f67762T = -1;
    }

    /* JADX INFO: renamed from: a */
    public final void m77297a(C18016a c18016a) {
        if (c18016a != null) {
            this.f67764b = c18016a.f66593f;
            this.f67765c = c18016a.f66588a;
            this.f67768f = String.valueOf(c18016a.f66591d);
            this.f67773k = String.valueOf(c18016a.f66590c);
            this.f67759Q = c18016a.f66595h;
            this.f67760R = c18016a.f66594g;
            this.f67762T = c18016a.f66599l;
        }
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m77296a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", this.f67763a);
            jSONObject.put("requestid", this.f67764b);
            jSONObject.put("unitid", this.f67765c);
            jSONObject.put(C4556f.f11235c, this.f67766d);
            jSONObject.put("sessionid", this.f67767e);
            jSONObject.put("groupid", this.f67768f);
            jSONObject.put("unitgroupid", this.f67769g);
            jSONObject.put("timestamp", this.f67770h);
            jSONObject.put("asid", this.f67771i);
            jSONObject.put("refresh", this.f67772j);
            int i = this.f67757O;
            if (i != -1) {
                jSONObject.put(C4902f.f15211bh, i);
            }
            jSONObject.put("traffic_group_id", this.f67773k);
            jSONObject.put("msg", this.f67774l);
            jSONObject.put("msg1", this.f67775m);
            jSONObject.put("msg2", this.f67776n);
            jSONObject.put("msg3", this.f67777o);
            jSONObject.put("msg4", this.f67778p);
            jSONObject.put("msg5", this.f67779q);
            jSONObject.put("msg6", this.f67780r);
            jSONObject.put("msg7", this.f67781s);
            jSONObject.put("msg8", this.f67782t);
            jSONObject.put("msg9", this.f67783u);
            jSONObject.put("msg10", this.f67784v);
            jSONObject.put("msg11", this.f67785w);
            jSONObject.put("msg12", this.f67786x);
            jSONObject.put("msg13", this.f67787y);
            jSONObject.put("msg14", this.f67788z);
            jSONObject.put("msg15", this.f67743A);
            jSONObject.put("msg16", this.f67744B);
            jSONObject.put("msg17", this.f67745C);
            jSONObject.put("msg18", this.f67746D);
            jSONObject.put("msg19", this.f67747E);
            jSONObject.put("msg20", this.f67748F);
            jSONObject.put("msg21", (Object) null);
            jSONObject.put("msg22", (Object) null);
            jSONObject.put("msg23", (Object) null);
            jSONObject.put("msg24", (Object) null);
            jSONObject.put("msg25", (Object) null);
            jSONObject.put(C5273l.a.f18651T, this.f67751I);
            jSONObject.put(C4902f.f15160aj, this.f67752J);
            JSONObject jSONObject2 = this.f67753K;
            if (jSONObject2 != null) {
                jSONObject.put(C5273l.a.f18685aa, jSONObject2);
            }
            jSONObject.put("real_p", this.f67754L);
            int i2 = this.f67755M;
            if (i2 != -1) {
                jSONObject.put("real_g", i2);
            }
            int i3 = this.f67756N;
            if (i3 != -1) {
                jSONObject.put("real_t", i3);
            }
            JSONObject jSONObject3 = this.f67758P;
            if (jSONObject3 != null) {
                jSONObject.put("adap_c", jSONObject3);
            }
            if (!TextUtils.isEmpty(this.f67759Q)) {
                jSONObject.put("x_c", new JSONArray(this.f67759Q));
            }
            if (!TextUtils.isEmpty(this.f67760R)) {
                jSONObject.put("o_r", this.f67760R);
            }
            if (!TextUtils.isEmpty(this.f67761S)) {
                jSONObject.put("tp_bid_id_req_id", this.f67761S);
            }
            jSONObject.put(C4902f.f15179bB, this.f67762T);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public C18240c(String str, String str2) {
        C19229g.m78213f().getClass();
        this.f67762T = -1;
        this.f67749G = str;
        this.f67750H = str2;
    }

    /* JADX INFO: renamed from: a */
    public final void m77298a(C18238a c18238a) {
        String str;
        if (c18238a != null) {
            this.f67764b = c18238a.f67707b;
            this.f67765c = c18238a.f67705a;
            this.f67749G = c18238a.f67709c;
            this.f67772j = String.valueOf(c18238a.f67717g);
            this.f67771i = c18238a.f67711d;
            this.f67759Q = c18238a.f67726m;
            if (TextUtils.isEmpty(c18238a.f67730q)) {
                str = c18238a.f67707b;
            } else {
                str = c18238a.f67730q;
            }
            this.f67760R = str;
        }
    }
}
