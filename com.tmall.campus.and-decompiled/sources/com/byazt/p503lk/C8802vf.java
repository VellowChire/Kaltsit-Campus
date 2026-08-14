package com.byazt.p503lk;

import android.text.TextUtils;
import com.byazt.p409hg.C8124vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.whp.C10446a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.lk.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 432, 16})
public class C8802vf {

    /* JADX INFO: renamed from: a */
    public String f39056a;

    /* JADX INFO: renamed from: dt */
    public String f39057dt;

    /* JADX INFO: renamed from: t */
    public C8799dt f39058t;

    /* JADX INFO: renamed from: vf */
    public String f39059vf;

    /* JADX INFO: renamed from: vf */
    public String m40966vf() {
        return this.f39059vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m40968vf(String str) {
        this.f39059vf = str;
    }

    /* JADX INFO: renamed from: a */
    public String m40961a() {
        return this.f39056a;
    }

    /* JADX INFO: renamed from: a */
    public void m40962a(String str) {
        this.f39056a = str;
    }

    /* JADX INFO: renamed from: t */
    public C8799dt m40964t() {
        return this.f39058t;
    }

    /* JADX INFO: renamed from: vf */
    public void m40967vf(C8799dt c8799dt) {
        this.f39058t = c8799dt;
    }

    /* JADX INFO: renamed from: dt */
    public String m40963dt() {
        return this.f39057dt;
    }

    /* JADX INFO: renamed from: t */
    public void m40965t(String str) {
        this.f39057dt = str;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m40969vf(JSONObject jSONObject) {
        String strM40963dt = m40963dt();
        if (TextUtils.isEmpty(strM40963dt)) {
            return true;
        }
        try {
            Object objM36532vf = C8124vf.m36529vf(C10446a.m50993vf(strM40963dt)).m36532vf(jSONObject);
            if (objM36532vf != null) {
                if (Boolean.TRUE.equals(objM36532vf)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            C8826qa.m41128t("TTFeatureAggregate", "匹配filter失败: ".concat(String.valueOf(strM40963dt)), e);
            return false;
        }
    }
}
