package com.byazt.p688tw;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.tw.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 845, 80})
public class C10172w {

    /* JADX INFO: renamed from: y */
    public Map<String, String> f45982y;

    /* JADX INFO: renamed from: vf */
    public final String f45980vf = MediationConstant.TAG;

    /* JADX INFO: renamed from: a */
    public String f45975a = "";

    /* JADX INFO: renamed from: t */
    public String f45979t = "";

    /* JADX INFO: renamed from: dt */
    public String f45976dt = "";

    /* JADX INFO: renamed from: i */
    public int f45977i = 0;

    /* JADX INFO: renamed from: w */
    public String f45981w = "";

    /* JADX INFO: renamed from: mj */
    public String f45978mj = "";

    /* JADX INFO: renamed from: vf */
    public void m49646vf(Map<String, String> map) {
        this.f45982y = new HashMap();
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                if (!m49633w(entry.getKey())) {
                    C8826qa.m41125dt(MediationConstant.TAG, "流量分组" + entry.getKey() + "字段存在不合法输入");
                } else if (m49633w(entry.getValue())) {
                    this.f45982y.put(entry.getKey(), entry.getValue());
                } else {
                    C8826qa.m41125dt(MediationConstant.TAG, "流量分组" + entry.getKey() + "字段的值" + entry.getValue() + "存在不合法输入");
                }
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    public Map<String, String> m49643vf() {
        return this.f45982y;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m49634a() {
        return this.f45975a;
    }

    /* JADX INFO: renamed from: vf */
    public void m49645vf(String str) {
        if (m49633w(str)) {
            this.f45975a = str;
        } else {
            C8826qa.m41125dt(MediationConstant.TAG, "流量分组user_id字段存在不合法输入");
        }
    }

    @Nullable
    /* JADX INFO: renamed from: t */
    public String m49641t() {
        return this.f45979t;
    }

    /* JADX INFO: renamed from: a */
    public void m49635a(String str) {
        if (m49633w(str)) {
            this.f45979t = str;
        } else {
            C8826qa.m41125dt(MediationConstant.TAG, "流量分组channer字段存在不合法输入");
        }
    }

    @Nullable
    /* JADX INFO: renamed from: dt */
    public String m49636dt() {
        return this.f45976dt;
    }

    /* JADX INFO: renamed from: t */
    public void m49642t(String str) {
        if (m49633w(str)) {
            this.f45976dt = str;
        } else {
            C8826qa.m41125dt(MediationConstant.TAG, "流量分组sub_channer字段存在不合法输入");
        }
    }

    /* JADX INFO: renamed from: i */
    public int m49638i() {
        return this.f45977i;
    }

    /* JADX INFO: renamed from: vf */
    public void m49644vf(int i) {
        this.f45977i = i;
    }

    @Nullable
    /* JADX INFO: renamed from: w */
    public String m49647w() {
        return this.f45981w;
    }

    /* JADX INFO: renamed from: dt */
    public void m49637dt(String str) {
        if (m49633w(str)) {
            this.f45981w = str;
        } else {
            C8826qa.m41125dt(MediationConstant.TAG, "流量分组gender字段存在不合法输入");
        }
    }

    @Nullable
    /* JADX INFO: renamed from: mj */
    public String m49640mj() {
        return this.f45978mj;
    }

    /* JADX INFO: renamed from: i */
    public void m49639i(String str) {
        if (m49633w(str)) {
            this.f45978mj = str;
        } else {
            C8826qa.m41125dt(MediationConstant.TAG, "流量分组user_value_group字段存在不合法输入");
        }
    }

    public boolean equals(Object obj) {
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C10172w c10172w = (C10172w) obj;
            boolean z2 = m49638i() == c10172w.m49638i() && TextUtils.equals(m49640mj(), c10172w.m49640mj()) && TextUtils.equals(m49634a(), c10172w.m49634a()) && TextUtils.equals(m49641t(), c10172w.m49641t()) && TextUtils.equals(m49636dt(), c10172w.m49636dt()) && TextUtils.equals(m49647w(), c10172w.m49647w());
            Map<String, String> mapM49643vf = c10172w.m49643vf();
            Map<String, String> map = this.f45982y;
            if (map != null && mapM49643vf != null) {
                if (map.size() == mapM49643vf.size()) {
                    for (String str : this.f45982y.keySet()) {
                        if (TextUtils.isEmpty(str) || TextUtils.equals(this.f45982y.get(str), mapM49643vf.get(str))) {
                        }
                    }
                    z = true;
                }
                z = false;
                break;
            }
            if (map != null || mapM49643vf != null) {
                z = false;
                break;
            }
            z = true;
            if (z2 && z) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m49633w(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("[A-Za-z0-9-_]{1,100}");
    }
}
