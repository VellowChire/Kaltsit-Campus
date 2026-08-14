package com.byazt.p814zk;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4590o;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p814zk.C11080mj;
import com.byazt.p817zn.C11133n;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zk.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1663, 71})
public class C11078dt implements InterfaceC11077a {

    /* JADX INFO: renamed from: vf */
    public static final InterfaceSharedPreferencesC9951i f50787vf = C11133n.m54445vf("open_ad_sdk_union_meta_cache_kv");

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public void mo54032vf(String str, C11080mj.a aVar, C11083w c11083w, C11080mj.vf vfVar, InterfaceC11082vf interfaceC11082vf) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(f50787vf.get(m54037t(str), copyOnWriteArraySet));
        if (vfVar.m54075dt() <= 0) {
            return;
        }
        if (vfVar.m54075dt() > 0 && copyOnWriteArraySet.size() >= vfVar.m54075dt()) {
            vf vfVar2 = null;
            long j = 0;
            String str2 = null;
            for (String str3 : copyOnWriteArraySet) {
                vf vfVarM54039vf = vf.m54039vf(str3);
                if (str2 == null || j < vfVarM54039vf.f50793vf) {
                    j = vfVarM54039vf.f50793vf;
                    str2 = str3;
                    vfVar2 = vfVarM54039vf;
                }
            }
            if (vfVar2 != null) {
                interfaceC11082vf.mo54070vf(new C11080mj.a(vfVar2.f50789dt, vfVar2.f50793vf, vfVar2.f50788a, vfVar2.f50794w));
            }
            copyOnWriteArraySet.remove(str2);
        }
        copyOnWriteArraySet.add(new vf(aVar.f50813t, aVar.f50814vf, aVar.f50810a, c11083w.f50831vf, aVar.f50812i, c11083w.f50829a, c11083w.f50830t).toString());
        f50787vf.put(m54037t(str), copyOnWriteArraySet);
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public C11080mj.a mo54029vf(String str, C11080mj.vf vfVar, long j, List<String> list) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        copyOnWriteArraySet.addAll(f50787vf.get(m54037t(str), copyOnWriteArraySet));
        return m54038vf(copyOnWriteArraySet, vfVar, j, list);
    }

    /* JADX INFO: renamed from: vf */
    private C11080mj.a m54038vf(CopyOnWriteArraySet<String> copyOnWriteArraySet, C11080mj.vf vfVar, long j, List<String> list) {
        int i;
        int i2;
        Iterator<String> it = copyOnWriteArraySet.iterator();
        vf vfVar2 = null;
        while (it.hasNext()) {
            vf vfVarM54039vf = vf.m54039vf(it.next());
            if (vfVarM54039vf.m54041vf(vfVar)) {
                String str = vfVarM54039vf.f50794w;
                if (list == null || str == null || !list.contains(str)) {
                    if (j <= 0 || vfVarM54039vf.f50793vf >= j) {
                        int iM54076i = vfVar.m54076i();
                        if (iM54076i != 1) {
                            if (iM54076i != 2) {
                                if (iM54076i != 3) {
                                    return new C11080mj.a(vfVarM54039vf.f50789dt, vfVarM54039vf.f50793vf, vfVarM54039vf.f50788a, vfVarM54039vf.f50794w);
                                }
                                if (vfVar2 == null || (i = vfVar2.f50795y) > (i2 = vfVarM54039vf.f50795y) || (i == i2 && vfVar2.f50793vf < vfVarM54039vf.f50793vf)) {
                                    vfVar2 = vfVarM54039vf;
                                }
                            } else if (vfVar2 == null || vfVar2.f50791mj < vfVarM54039vf.f50791mj) {
                                vfVar2 = vfVarM54039vf;
                            }
                        } else if (vfVar2 == null || vfVar2.f50793vf < vfVarM54039vf.f50793vf) {
                            vfVar2 = vfVarM54039vf;
                        }
                    }
                }
            }
        }
        if (vfVar2 != null) {
            return new C11080mj.a(vfVar2.f50789dt, vfVar2.f50793vf, vfVar2.f50788a, vfVar2.f50794w);
        }
        return null;
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public void mo54031vf(String str) {
        f50787vf.remove(m54037t(str));
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public void mo54030vf(C11080mj.vf vfVar) {
        f50787vf.clear();
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public void mo54033vf(String str, C11080mj.vf vfVar, InterfaceC11082vf interfaceC11082vf) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(f50787vf.get(m54037t(str), copyOnWriteArraySet));
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            vf vfVarM54039vf = vf.m54039vf((String) it.next());
            if (!vfVarM54039vf.m54040a(vfVar)) {
                copyOnWriteArraySet2.add(vfVarM54039vf.toString());
            } else if (interfaceC11082vf != null) {
                interfaceC11082vf.mo54070vf(new C11080mj.a(vfVarM54039vf.f50789dt, vfVarM54039vf.f50793vf, vfVarM54039vf.f50788a, vfVarM54039vf.f50794w));
            }
        }
        f50787vf.put(m54037t(str), copyOnWriteArraySet2);
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public void mo54034vf(String str, String str2) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(f50787vf.get(m54037t(str), copyOnWriteArraySet));
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        for (String str3 : copyOnWriteArraySet) {
            if (!TextUtils.equals(vf.m54039vf(str3).f50794w, str2)) {
                copyOnWriteArraySet2.add(str3);
            }
        }
        f50787vf.put(m54037t(str), copyOnWriteArraySet2);
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: a */
    public void mo54028a(String str) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(f50787vf.get(m54037t(str), copyOnWriteArraySet));
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            vf vfVarM54039vf = vf.m54039vf((String) it.next());
            vfVarM54039vf.f50792t = false;
            copyOnWriteArraySet2.add(vfVarM54039vf.toString());
        }
        f50787vf.put(m54037t(str), copyOnWriteArraySet2);
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public void mo54035vf(String str, String str2, boolean z) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(f50787vf.get(m54037t(str), copyOnWriteArraySet));
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        for (String str3 : copyOnWriteArraySet) {
            vf vfVarM54039vf = vf.m54039vf(str3);
            if (TextUtils.equals(vfVarM54039vf.f50794w, str2)) {
                vfVarM54039vf.f50792t = z;
                copyOnWriteArraySet2.add(vfVarM54039vf.toString());
            } else {
                copyOnWriteArraySet2.add(str3);
            }
        }
        f50787vf.put(m54037t(str), copyOnWriteArraySet2);
    }

    @Override // com.byazt.p814zk.InterfaceC11077a
    /* JADX INFO: renamed from: vf */
    public boolean mo54036vf(String str, C11080mj.vf vfVar) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(f50787vf.get(m54037t(str), copyOnWriteArraySet));
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            if (vf.m54039vf((String) it.next()).m54041vf(vfVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    private String m54037t(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "0";
        }
        return "sp_reward_video_cache_".concat(String.valueOf(str));
    }

    /* JADX INFO: renamed from: com.byazt.zk.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1663, 111})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public long f50788a;

        /* JADX INFO: renamed from: dt */
        public String f50789dt;

        /* JADX INFO: renamed from: i */
        public int f50790i;

        /* JADX INFO: renamed from: mj */
        public long f50791mj;

        /* JADX INFO: renamed from: t */
        public boolean f50792t;

        /* JADX INFO: renamed from: vf */
        public long f50793vf;

        /* JADX INFO: renamed from: w */
        public String f50794w;

        /* JADX INFO: renamed from: y */
        public int f50795y;

        /* JADX INFO: renamed from: vf */
        public static vf m54039vf(String str) {
            long jOptLong;
            long jOptLong2;
            boolean z;
            int iOptInt;
            String str2;
            long j;
            String str3;
            String str4;
            long j2;
            int iOptInt2;
            boolean z2;
            long j3;
            long j4;
            String strOptString;
            String strOptString2 = "";
            long jOptLong3 = 0;
            boolean zOptBoolean = true;
            try {
                JSONObject jSONObject = new JSONObject(str);
                jOptLong = jSONObject.optLong("create_time", 0L);
                try {
                    jOptLong2 = jSONObject.optLong(C4590o.a.f12154g, 0L);
                    try {
                        zOptBoolean = jSONObject.optBoolean("is_using", false);
                        strOptString = jSONObject.optString("material_data", "");
                        try {
                            iOptInt = jSONObject.optInt("save_version", 0);
                        } catch (JSONException unused) {
                            z = zOptBoolean;
                            iOptInt = 0;
                        }
                    } catch (JSONException unused2) {
                        z = zOptBoolean;
                        iOptInt = 0;
                        j = 0;
                        str2 = "";
                    }
                } catch (JSONException unused3) {
                    jOptLong2 = 0;
                    z = true;
                    iOptInt = 0;
                    str2 = "";
                    j = jOptLong2;
                    str3 = strOptString2;
                    str4 = str2;
                    j2 = j;
                    iOptInt2 = 0;
                    z2 = z;
                    j3 = jOptLong;
                    j4 = jOptLong2;
                    return new vf(str3, j3, j4, z2, str4, j2, iOptInt2, iOptInt);
                }
                try {
                    strOptString2 = jSONObject.optString(AlipayConstant.SSO_ALIPAY_UUID_KEY, "");
                    jOptLong3 = jSONObject.optLong(RemoteMessageConst.Notification.PRIORITY, 0L);
                    str4 = strOptString2;
                    j2 = jOptLong3;
                    z2 = zOptBoolean;
                    iOptInt2 = jSONObject.optInt("index", 0);
                    j3 = jOptLong;
                    j4 = jOptLong2;
                    str3 = strOptString;
                } catch (JSONException unused4) {
                    z = zOptBoolean;
                    j = jOptLong3;
                    str2 = strOptString2;
                    strOptString2 = strOptString;
                    str3 = strOptString2;
                    str4 = str2;
                    j2 = j;
                    iOptInt2 = 0;
                    z2 = z;
                    j3 = jOptLong;
                    j4 = jOptLong2;
                }
            } catch (JSONException unused5) {
                jOptLong = 0;
                jOptLong2 = 0;
            }
            return new vf(str3, j3, j4, z2, str4, j2, iOptInt2, iOptInt);
        }

        public vf(String str, long j, long j2, boolean z, String str2, long j3, int i, int i2) {
            this.f50793vf = j;
            this.f50788a = j2;
            this.f50792t = z;
            this.f50789dt = str;
            this.f50794w = str2;
            this.f50791mj = j3;
            this.f50795y = i;
            this.f50790i = i2;
        }

        public vf(String str, long j, long j2, boolean z, String str2, long j3, int i) {
            this(str, j, j2, z, str2, j3, i, 7611);
        }

        /* JADX INFO: renamed from: vf */
        public boolean m54041vf(C11080mj.vf vfVar) {
            return (m54040a(vfVar) || this.f50792t) ? false : true;
        }

        /* JADX INFO: renamed from: a */
        public boolean m54040a(C11080mj.vf vfVar) {
            if (System.currentTimeMillis() <= this.f50788a && !TextUtils.isEmpty(this.f50789dt)) {
                return vfVar.m54077t() && 7611 != this.f50790i;
            }
            return true;
        }

        public String toString() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("create_time", this.f50793vf);
                jSONObject.put(C4590o.a.f12154g, this.f50788a);
                jSONObject.put("is_using", this.f50792t);
                jSONObject.put("material_data", this.f50789dt);
                jSONObject.put("save_version", this.f50790i);
                jSONObject.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, this.f50794w);
                jSONObject.put(RemoteMessageConst.Notification.PRIORITY, this.f50791mj);
                jSONObject.put("index", this.f50795y);
            } catch (JSONException unused) {
            }
            return jSONObject.toString();
        }
    }
}
