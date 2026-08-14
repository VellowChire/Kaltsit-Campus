package com.byazt.p271az;

import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 63})
public class C7058a {

    /* JADX INFO: renamed from: a */
    public int f28783a;

    /* JADX INFO: renamed from: dt */
    public String f28784dt;

    /* JADX INFO: renamed from: fo */
    public long f28785fo;

    /* JADX INFO: renamed from: g */
    public long f28786g;

    /* JADX INFO: renamed from: i */
    public ArrayList<Integer> f28787i;

    /* JADX INFO: renamed from: l */
    public JSONObject f28788l;

    /* JADX INFO: renamed from: mj */
    public int f28789mj;

    /* JADX INFO: renamed from: t */
    public int f28790t = 1;

    /* JADX INFO: renamed from: vf */
    public String f28791vf;

    /* JADX INFO: renamed from: w */
    public C7762a f28792w;

    /* JADX INFO: renamed from: y */
    public long f28793y;

    /* JADX INFO: renamed from: z */
    public long f28794z;

    /* JADX INFO: renamed from: vf */
    public String m27566vf() {
        return this.f28791vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m27570vf(String str) {
        this.f28791vf = str;
    }

    /* JADX INFO: renamed from: a */
    public int m27552a() {
        return this.f28783a;
    }

    /* JADX INFO: renamed from: vf */
    public void m27567vf(int i) {
        this.f28783a = i;
    }

    /* JADX INFO: renamed from: t */
    public int m27563t() {
        return this.f28789mj;
    }

    /* JADX INFO: renamed from: a */
    public void m27553a(int i) {
        this.f28789mj = i;
    }

    /* JADX INFO: renamed from: dt */
    public String m27556dt() {
        return this.f28784dt;
    }

    /* JADX INFO: renamed from: a */
    public void m27555a(String str) {
        this.f28784dt = str;
    }

    /* JADX INFO: renamed from: i */
    public JSONObject m27560i() {
        return this.f28788l;
    }

    /* JADX INFO: renamed from: vf */
    public void m27572vf(JSONObject jSONObject) {
        this.f28788l = jSONObject;
    }

    /* JADX INFO: renamed from: w */
    public int m27573w() {
        return this.f28790t;
    }

    /* JADX INFO: renamed from: t */
    public void m27564t(int i) {
        this.f28790t = i;
    }

    /* JADX INFO: renamed from: mj */
    public C7762a m27562mj() {
        return this.f28792w;
    }

    /* JADX INFO: renamed from: vf */
    public void m27569vf(C7762a c7762a) {
        this.f28792w = c7762a;
    }

    /* JADX INFO: renamed from: y */
    public ArrayList<Integer> m27574y() {
        return this.f28787i;
    }

    /* JADX INFO: renamed from: vf */
    public void m27571vf(ArrayList<Integer> arrayList) {
        this.f28787i = arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public static void m27551vf(C7058a c7058a) {
        int iM27552a;
        if (c7058a == null || c7058a.m27562mj() == null || (iM27552a = c7058a.m27552a()) >= 0 || iM27552a == -8) {
            return;
        }
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.az.a.1
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                JSONObject jSONObjectM27560i = C7058a.this.m27560i();
                if (jSONObjectM27560i == null) {
                    jSONObjectM27560i = new JSONObject();
                }
                jSONObjectM27560i.put("from", C7058a.this.m27573w());
                jSONObjectM27560i.put("err_code", C7058a.this.m27552a());
                jSONObjectM27560i.put("err_msg", C7058a.this.m27556dt());
                jSONObjectM27560i.put("server_res_str", C7058a.this.m27566vf());
                if (C7058a.this.m27574y() != null && C7058a.this.m27574y().size() > 0) {
                    jSONObjectM27560i.put("mate_unavailable_code_list", new JSONArray((Collection<?>) C7058a.this.m27574y()).toString());
                }
                C8826qa.m41138vf("AdLogInfoModel", "rd_client_custom_error = ", jSONObjectM27560i);
                return C10935a.m53374a().m53397vf("rd_client_custom_error").m53395vf(C7058a.this.m27562mj().mo28807c()).m53378a(jSONObjectM27560i.toString());
            }
        }, "rd_client_custom_error");
    }

    /* JADX INFO: renamed from: g */
    public long m27559g() {
        return this.f28793y;
    }

    /* JADX INFO: renamed from: vf */
    public void m27568vf(long j) {
        this.f28793y = j;
    }

    /* JADX INFO: renamed from: fo */
    public long m27558fo() {
        return this.f28786g;
    }

    /* JADX INFO: renamed from: a */
    public void m27554a(long j) {
        this.f28786g = j;
    }

    /* JADX INFO: renamed from: z */
    public long m27575z() {
        return this.f28785fo;
    }

    /* JADX INFO: renamed from: t */
    public void m27565t(long j) {
        this.f28785fo = j;
    }

    /* JADX INFO: renamed from: l */
    public long m27561l() {
        return this.f28794z;
    }

    /* JADX INFO: renamed from: dt */
    public void m27557dt(long j) {
        this.f28794z = j;
    }
}
