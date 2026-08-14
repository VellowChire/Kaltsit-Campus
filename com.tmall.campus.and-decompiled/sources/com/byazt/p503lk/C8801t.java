package com.byazt.p503lk;

import android.text.TextUtils;
import com.byazt.p409hg.C8124vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.whp.C10446a;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.lk.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 432, 15})
public class C8801t {

    /* JADX INFO: renamed from: a */
    public String f39048a;

    /* JADX INFO: renamed from: dt */
    public C8800i f39049dt;

    /* JADX INFO: renamed from: i */
    public float f39050i;

    /* JADX INFO: renamed from: mj */
    public List<C8798a> f39051mj;

    /* JADX INFO: renamed from: t */
    public String f39052t;

    /* JADX INFO: renamed from: vf */
    public String f39053vf;

    /* JADX INFO: renamed from: w */
    public List<C8802vf> f39054w;

    /* JADX INFO: renamed from: y */
    public boolean f39055y;

    /* JADX INFO: renamed from: vf */
    public String m40953vf() {
        return this.f39053vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m40956vf(String str) {
        this.f39053vf = str;
    }

    /* JADX INFO: renamed from: a */
    public String m40945a() {
        return this.f39048a;
    }

    /* JADX INFO: renamed from: a */
    public void m40946a(String str) {
        this.f39048a = str;
    }

    /* JADX INFO: renamed from: t */
    public String m40951t() {
        return this.f39052t;
    }

    /* JADX INFO: renamed from: t */
    public void m40952t(String str) {
        this.f39052t = str;
    }

    /* JADX INFO: renamed from: dt */
    public C8800i m40948dt() {
        return this.f39049dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m40955vf(C8800i c8800i) {
        this.f39049dt = c8800i;
    }

    /* JADX INFO: renamed from: vf */
    public void m40954vf(float f) {
        this.f39050i = f;
    }

    /* JADX INFO: renamed from: i */
    public List<C8802vf> m40949i() {
        return this.f39054w;
    }

    /* JADX INFO: renamed from: vf */
    public void m40957vf(List<C8802vf> list) {
        this.f39054w = list;
    }

    /* JADX INFO: renamed from: w */
    public List<C8798a> m40960w() {
        return this.f39051mj;
    }

    /* JADX INFO: renamed from: a */
    public void m40947a(List<C8798a> list) {
        this.f39051mj = list;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m40950mj() {
        return this.f39055y;
    }

    /* JADX INFO: renamed from: vf */
    public void m40958vf(boolean z) {
        this.f39055y = z;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m40959vf(JSONObject jSONObject) {
        String strM40945a = m40945a();
        if (TextUtils.isEmpty(strM40945a)) {
            return true;
        }
        try {
            Object objM36532vf = C8124vf.m36529vf(C10446a.m50993vf(strM40945a)).m36532vf(jSONObject);
            if (objM36532vf != null) {
                if (Boolean.TRUE.equals(objM36532vf)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            C8826qa.m41128t("TTFeatureRule", "匹配过滤器失败: ".concat(String.valueOf(strM40945a)), e);
            return false;
        }
    }
}
