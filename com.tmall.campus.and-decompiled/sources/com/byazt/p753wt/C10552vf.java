package com.byazt.p753wt;

import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p409hg.C8124vf;
import com.byazt.p469jt.C8576a;
import com.byazt.p516mc.InterfaceC8897a;
import com.byazt.p516mc.InterfaceC8898dt;
import com.byazt.p516mc.InterfaceC8899i;
import com.byazt.p516mc.InterfaceC8901vf;
import com.byazt.p516mc.InterfaceC8902w;
import com.byazt.p552nu.C9252vf;
import com.byazt.p632rn.C9785vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p678tk.C10125vf;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wt.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 835, 16})
public class C10552vf {

    /* JADX INFO: renamed from: a */
    public Map<String, Object> f48090a;

    /* JADX INFO: renamed from: dt */
    public String f48091dt;

    /* JADX INFO: renamed from: fo */
    public boolean f48092fo;

    /* JADX INFO: renamed from: g */
    public Map<String, Object> f48093g;

    /* JADX INFO: renamed from: i */
    public String f48094i;

    /* JADX INFO: renamed from: l */
    public InterfaceC8897a f48095l;

    /* JADX INFO: renamed from: mj */
    public InterfaceC8898dt f48096mj;

    /* JADX INFO: renamed from: t */
    public C10125vf f48097t;

    /* JADX INFO: renamed from: vf */
    public JSONObject f48098vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC8898dt f48099w;

    /* JADX INFO: renamed from: y */
    public String f48100y;

    /* JADX INFO: renamed from: z */
    public int f48101z;

    public C10552vf(C10125vf c10125vf, JSONObject jSONObject, Map<String, Object> map) {
        this.f48101z = 1;
        this.f48097t = c10125vf;
        this.f48098vf = jSONObject;
        this.f48090a = map;
    }

    public C10552vf(String str, int i, JSONObject jSONObject, Map<String, Object> map) {
        this.f48101z = 1;
        if (i == 2) {
            this.f48100y = str;
        } else if (i == 3) {
            this.f48091dt = str;
        }
        this.f48101z = i;
        this.f48098vf = jSONObject;
        this.f48090a = map;
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, Object> m51532vf() {
        return this.f48090a;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m51525a() {
        return this.f48093g;
    }

    /* JADX INFO: renamed from: t */
    public JSONObject m51531t() {
        return this.f48098vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m51535vf(String str) {
        this.f48094i = str;
    }

    /* JADX INFO: renamed from: dt */
    public String m51528dt() {
        return this.f48094i;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC8898dt m51529i() {
        return this.f48099w;
    }

    /* JADX INFO: renamed from: vf */
    public void m51534vf(InterfaceC8898dt interfaceC8898dt) {
        if (interfaceC8898dt instanceof C10551a) {
            this.f48099w = interfaceC8898dt;
        } else {
            this.f48096mj = interfaceC8898dt;
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m51539w() {
        return this.f48092fo;
    }

    /* JADX INFO: renamed from: vf */
    public void m51538vf(boolean z) {
        this.f48092fo = z;
    }

    /* JADX INFO: renamed from: g */
    private void m51521g() {
        if (this.f48101z != 2) {
            C10125vf c10125vf = this.f48097t;
            if (c10125vf == null) {
                return;
            } else {
                this.f48100y = c10125vf.m49315a();
            }
        }
        if (!TextUtils.isEmpty(this.f48100y)) {
            this.f48091dt = Uri.parse(this.f48100y).getHost();
        }
        if (!TextUtils.isEmpty(this.f48091dt)) {
            String str = this.f48091dt.split("/")[0];
            this.f48091dt = str;
            int iIndexOf = str.indexOf(SymbolExpUtil.SYMBOL_COLON);
            if (iIndexOf == -1) {
                iIndexOf = this.f48091dt.length();
            }
            this.f48091dt = this.f48091dt.substring(0, iIndexOf);
        }
        m51519a(this.f48100y);
    }

    /* JADX INFO: renamed from: a */
    private void m51519a(String str) {
        m51522t(str);
        JSONObject jSONObjectM39665vf = C8576a.m39665vf(str);
        if (jSONObjectM39665vf == null) {
            return;
        }
        m51520fo();
        Iterator<String> itKeys = jSONObjectM39665vf.keys();
        this.f48093g = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                Object objOpt = jSONObjectM39665vf.opt(next);
                if (objOpt instanceof String) {
                    objOpt = m51523vf((String) objOpt, this.f48098vf);
                }
                this.f48093g.put(next, objOpt);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Object m51523vf(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return str;
        }
        try {
            return (str.startsWith("${") && str.endsWith(C3781i.f5608d)) ? C8124vf.m36529vf(str.substring(2, str.length() - 1)).m36532vf(jSONObject) : str;
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51533vf(InterfaceC8897a interfaceC8897a) {
        this.f48095l = interfaceC8897a;
    }

    /* JADX INFO: renamed from: mj */
    public void m51530mj() {
        m51521g();
        m51524z();
        InterfaceC8897a interfaceC8897a = this.f48095l;
        if (interfaceC8897a != null) {
            interfaceC8897a.mo41546vf();
        } else {
            C9252vf.m43644vf().m43647vf(this.f48091dt, this, new InterfaceC8901vf() { // from class: com.byazt.wt.vf.1
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51536vf(Map<String, Object> map) {
        InterfaceC8899i interfaceC8899iMo41548t;
        InterfaceC8899i interfaceC8899iMo41548t2;
        m51520fo();
        InterfaceC8898dt interfaceC8898dt = this.f48099w;
        if (interfaceC8898dt != null && (interfaceC8899iMo41548t2 = interfaceC8898dt.mo41548t()) != null) {
            interfaceC8899iMo41548t2.mo41549vf(this, map);
        }
        InterfaceC8898dt interfaceC8898dt2 = this.f48096mj;
        if (interfaceC8898dt2 == null || (interfaceC8899iMo41548t = interfaceC8898dt2.mo41548t()) == null) {
            return;
        }
        interfaceC8899iMo41548t.mo41549vf(this, map);
    }

    /* JADX INFO: renamed from: vf */
    public void m51537vf(Map<String, Object> map, C9785vf c9785vf) {
        InterfaceC8899i interfaceC8899iMo41548t;
        InterfaceC8899i interfaceC8899iMo41548t2;
        m51520fo();
        InterfaceC8898dt interfaceC8898dt = this.f48099w;
        if (interfaceC8898dt != null && (interfaceC8899iMo41548t2 = interfaceC8898dt.mo41548t()) != null) {
            interfaceC8899iMo41548t2.mo41550vf(this, this.f48090a, c9785vf);
        }
        InterfaceC8898dt interfaceC8898dt2 = this.f48096mj;
        if (interfaceC8898dt2 == null || (interfaceC8899iMo41548t = interfaceC8898dt2.mo41548t()) == null) {
            return;
        }
        interfaceC8899iMo41548t.mo41550vf(this, map, c9785vf);
    }

    /* JADX INFO: renamed from: a */
    public void m51526a(Map<String, Object> map) {
        InterfaceC8899i interfaceC8899iMo41548t;
        InterfaceC8899i interfaceC8899iMo41548t2;
        m51520fo();
        InterfaceC8898dt interfaceC8898dt = this.f48096mj;
        if (interfaceC8898dt != null && (interfaceC8899iMo41548t2 = interfaceC8898dt.mo41548t()) != null) {
            interfaceC8899iMo41548t2.mo41549vf(this, map);
        }
        InterfaceC8898dt interfaceC8898dt2 = this.f48099w;
        if (interfaceC8898dt2 == null || (interfaceC8899iMo41548t = interfaceC8898dt2.mo41548t()) == null) {
            return;
        }
        interfaceC8899iMo41548t.mo41549vf(this, map);
    }

    /* JADX INFO: renamed from: a */
    public void m51527a(Map<String, Object> map, C9785vf c9785vf) {
        InterfaceC8899i interfaceC8899iMo41548t;
        InterfaceC8899i interfaceC8899iMo41548t2;
        m51520fo();
        InterfaceC8898dt interfaceC8898dt = this.f48096mj;
        if (interfaceC8898dt != null && (interfaceC8899iMo41548t2 = interfaceC8898dt.mo41548t()) != null) {
            interfaceC8899iMo41548t2.mo41550vf(this, map, c9785vf);
        }
        InterfaceC8898dt interfaceC8898dt2 = this.f48099w;
        if (interfaceC8898dt2 == null || (interfaceC8899iMo41548t = interfaceC8898dt2.mo41548t()) == null) {
            return;
        }
        interfaceC8899iMo41548t.mo41550vf(this, map, c9785vf);
    }

    /* JADX INFO: renamed from: t */
    private void m51522t(String str) {
        InterfaceC8902w interfaceC8902wMo41547a;
        InterfaceC8902w interfaceC8902wMo41547a2;
        InterfaceC8898dt interfaceC8898dt = this.f48099w;
        if (interfaceC8898dt != null && (interfaceC8902wMo41547a2 = interfaceC8898dt.mo41547a()) != null) {
            interfaceC8902wMo41547a2.mo41553vf(str, this);
        }
        InterfaceC8898dt interfaceC8898dt2 = this.f48096mj;
        if (interfaceC8898dt2 == null || (interfaceC8902wMo41547a = interfaceC8898dt2.mo41547a()) == null) {
            return;
        }
        interfaceC8902wMo41547a.mo41553vf(str, this);
    }

    /* JADX INFO: renamed from: fo */
    private void m51520fo() {
        InterfaceC8902w interfaceC8902wMo41547a;
        InterfaceC8902w interfaceC8902wMo41547a2;
        InterfaceC8898dt interfaceC8898dt = this.f48099w;
        if (interfaceC8898dt != null && (interfaceC8902wMo41547a2 = interfaceC8898dt.mo41547a()) != null) {
            interfaceC8902wMo41547a2.mo41555vf(this.f48098vf, this);
        }
        InterfaceC8898dt interfaceC8898dt2 = this.f48096mj;
        if (interfaceC8898dt2 == null || (interfaceC8902wMo41547a = interfaceC8898dt2.mo41547a()) == null) {
            return;
        }
        interfaceC8902wMo41547a.mo41555vf(this.f48098vf, this);
    }

    /* JADX INFO: renamed from: z */
    private void m51524z() {
        InterfaceC8902w interfaceC8902wMo41547a;
        InterfaceC8902w interfaceC8902wMo41547a2;
        InterfaceC8898dt interfaceC8898dt = this.f48099w;
        if (interfaceC8898dt != null && (interfaceC8902wMo41547a2 = interfaceC8898dt.mo41547a()) != null) {
            interfaceC8902wMo41547a2.mo41554vf(this.f48090a, this);
        }
        InterfaceC8898dt interfaceC8898dt2 = this.f48096mj;
        if (interfaceC8898dt2 == null || (interfaceC8902wMo41547a = interfaceC8898dt2.mo41547a()) == null) {
            return;
        }
        interfaceC8902wMo41547a.mo41554vf(this.f48090a, this);
    }

    /* JADX INFO: renamed from: y */
    public C10125vf m51540y() {
        return this.f48097t;
    }
}
