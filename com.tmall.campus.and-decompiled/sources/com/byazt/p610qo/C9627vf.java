package com.byazt.p610qo;

import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.anythink.core.api.ATAdConst;
import com.byazt.lag.C8764vf;
import com.byazt.p614qs.C9662vf;
import com.byazt.p634rp.InterfaceC9818p;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p663su.C10013a;
import com.byazt.p663su.C10014dt;
import com.byazt.p663su.C10015t;
import com.byazt.p663su.C10016vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.qgs.C9578vf;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qo.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1422, 16})
public final class C9627vf {

    /* JADX INFO: renamed from: dt */
    public final C10016vf f43238dt;

    /* JADX INFO: renamed from: i */
    public final C10015t f43241i;

    /* JADX INFO: renamed from: mj */
    public final C9578vf f43243mj;

    /* JADX INFO: renamed from: t */
    public final C10013a f43244t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9621g f43245vf;

    /* JADX INFO: renamed from: w */
    public final C10014dt f43246w;

    /* JADX INFO: renamed from: y */
    public final C8764vf f43247y;

    /* JADX INFO: renamed from: a */
    public String f43237a = "";

    /* JADX INFO: renamed from: g */
    public final Map<String, Object> f43240g = new HashMap();

    /* JADX INFO: renamed from: fo */
    public final Set<Function> f43239fo = new HashSet();

    /* JADX INFO: renamed from: z */
    public boolean f43248z = false;

    /* JADX INFO: renamed from: l */
    public Map<String, InterfaceC9827vf> f43242l = new HashMap();

    public C9627vf() {
        C10013a c10013a = new C10013a();
        this.f43244t = c10013a;
        this.f43241i = new C10015t(this);
        this.f43238dt = new C10016vf();
        this.f43243mj = new C9578vf(this);
        this.f43246w = new C10014dt();
        this.f43247y = new C8764vf(c10013a, this);
    }

    /* JADX INFO: renamed from: vf */
    public void m46107vf(InterfaceC9621g interfaceC9621g) {
        this.f43245vf = interfaceC9621g;
        this.f43238dt.m48366vf(interfaceC9621g);
        this.f43241i.m48361vf(interfaceC9621g);
        this.f43243mj.m45920vf(interfaceC9621g);
        this.f43246w.m48354vf(interfaceC9621g);
    }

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
    /* JADX INFO: renamed from: vf */
    public <T> T m46104vf(String str, InterfaceC9827vf interfaceC9827vf, boolean z) {
        Pair<Function, Object> pairM48352vf;
        Object obj;
        Object obj2;
        if (TextUtils.isEmpty(str)) {
            InterfaceC9621g interfaceC9621g = this.f43245vf;
            if (interfaceC9621g != null) {
                interfaceC9621g.mo46092vf(str, new RuntimeException("null key"));
            }
            return null;
        }
        C9630z c9630zM48345vf = this.f43244t.m48345vf(str);
        if (c9630zM48345vf == null) {
            return null;
        }
        T t = (T) c9630zM48345vf.m46125vf(interfaceC9827vf);
        if (t != null) {
            return t;
        }
        if (c9630zM48345vf.f43262t < 0) {
            return null;
        }
        boolean z2 = "m_d_s".equals(str) || ATAdConst.KEY.M_S.equals(str);
        if (z2 && (t = (T) this.f43240g.get(str)) != null) {
            return t;
        }
        synchronized (c9630zM48345vf) {
            if (!z2) {
                try {
                    if (c9630zM48345vf.f43258i && (pairM48352vf = this.f43246w.m48352vf(c9630zM48345vf, interfaceC9827vf)) != null && (obj = pairM48352vf.second) != null && (t = (T) this.f43241i.m48360vf(c9630zM48345vf, interfaceC9827vf, obj, (Function) pairM48352vf.first, true)) != null) {
                        return t;
                    }
                } finally {
                }
            }
            Pair<Function, Object> pairM48364vf = this.f43238dt.m48364vf(c9630zM48345vf, interfaceC9827vf, z);
            T t2 = (pairM48364vf == null || (obj2 = pairM48364vf.second) == null) ? t : (T) obj2;
            if (t2 != null) {
                if (z2) {
                    this.f43240g.put(str, t2);
                } else if (c9630zM48345vf.f43258i) {
                    this.f43246w.m48356vf(c9630zM48345vf, interfaceC9827vf, t2, (Function) pairM48364vf.first);
                }
                Object objM48360vf = this.f43241i.m48360vf(c9630zM48345vf, interfaceC9827vf, t2, null, true);
                if (z && objM48360vf != null) {
                    t2 = (T) objM48360vf;
                }
            }
            return t2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public Object m46103vf(String str, InterfaceC9827vf interfaceC9827vf, Object obj, Function function) {
        return this.f43241i.m48360vf(this.f43244t.m48345vf(str), interfaceC9827vf, obj, function, true);
    }

    @Deprecated
    /* JADX INFO: renamed from: vf */
    public void m46108vf(List<String> list) {
        this.f43243mj.m45922vf(list);
    }

    /* JADX INFO: renamed from: vf */
    public void m46106vf(C9619dt c9619dt, Function function) {
        if (function == c9619dt) {
            InterfaceC9621g interfaceC9621g = this.f43245vf;
            if (interfaceC9621g != null) {
                interfaceC9621g.mo46086vf(4, "regSelf", new RuntimeException());
                return;
            }
            return;
        }
        if (c9619dt.getClass().getClassLoader() == function.getClass().getClassLoader()) {
            InterfaceC9621g interfaceC9621g2 = this.f43245vf;
            if (interfaceC9621g2 != null) {
                interfaceC9621g2.mo46086vf(3, "two main service bridge registered", new RuntimeException());
                return;
            }
            return;
        }
        if (this.f43239fo.contains(function)) {
            return;
        }
        boolean zBooleanValue = C8764vf.m40750vf(function).booleanValue();
        if (zBooleanValue && this.f43248z) {
            InterfaceC9621g interfaceC9621g3 = this.f43245vf;
            if (interfaceC9621g3 != null) {
                interfaceC9621g3.mo46086vf(1, "two main service bridge registered", (Throwable) null);
                return;
            }
            return;
        }
        this.f43243mj.m45923vf(function, zBooleanValue);
        C9630z[] c9630zArrM48346vf = this.f43244t.m48346vf();
        if (c9630zArrM48346vf == null || c9630zArrM48346vf.length == 0) {
            return;
        }
        C9662vf c9662vf = new C9662vf(this.f43245vf);
        for (C9630z c9630z : c9630zArrM48346vf) {
            if (c9630z.f43258i) {
                if (c9662vf.m46181vf(c9630z, function) && !zBooleanValue) {
                    c9662vf.m46180vf(c9630z, this, function);
                }
                if (zBooleanValue) {
                    synchronized (c9630z) {
                        this.f43246w.m48355vf(c9630z, this);
                    }
                } else {
                    continue;
                }
            }
        }
        if (this.f43248z) {
            for (Function function2 : this.f43239fo) {
                function2.apply(function);
                function.apply(function2);
            }
            this.f43239fo.size();
        } else if (zBooleanValue) {
            function.apply(c9619dt);
        }
        synchronized (this.f43239fo) {
            this.f43239fo.add(function);
        }
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, Object> m46105vf() {
        if (this.f43248z) {
            return this.f43240g;
        }
        return Collections.emptyMap();
    }

    /* JADX INFO: renamed from: vf */
    public Object m46101vf(Object obj) {
        if (obj instanceof SparseArray) {
            return this.f43247y.m40752vf((SparseArray) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public Object m46102vf(String str, InterfaceC9827vf interfaceC9827vf) {
        Function functionM40746a;
        synchronized (this.f43239fo) {
            try {
                Object obj = null;
                for (Function function : this.f43239fo) {
                    Object objM40751vf = C8764vf.m40751vf(function, str, interfaceC9827vf);
                    if (objM40751vf != null) {
                        if ((objM40751vf instanceof Function) && (functionM40746a = C8764vf.m40746a((Function) objM40751vf)) != null) {
                            objM40751vf = functionM40746a;
                        }
                        return m46103vf(str, interfaceC9827vf, objM40751vf, function);
                    }
                    obj = objM40751vf;
                }
                return obj;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static int m46094vf(Function function) {
        Object objApply = function.apply(0);
        if (objApply instanceof Integer) {
            return ((Integer) objApply).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public boolean m46095a() {
        return this.f43248z;
    }

    /* JADX INFO: renamed from: vf */
    public void m46109vf(boolean z) {
        this.f43248z = z;
        if (z) {
            C9619dt.getService("m_d_s");
            C9619dt.getService(ATAdConst.KEY.M_S);
        }
    }

    /* JADX INFO: renamed from: t */
    public C10016vf m46099t() {
        return this.f43238dt;
    }

    /* JADX INFO: renamed from: dt */
    public C10015t m46096dt() {
        return this.f43241i;
    }

    /* JADX INFO: renamed from: i */
    public C10014dt m46097i() {
        return this.f43246w;
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC9827vf m46100vf(String str) {
        SparseArray sparseArray;
        InterfaceC9827vf interfaceC9827vfM48365vf;
        if (TextUtils.isEmpty(str)) {
            str = this.f43237a;
        } else if (TextUtils.isEmpty(this.f43237a)) {
            this.f43237a = str;
        }
        InterfaceC9827vf interfaceC9827vf = this.f43242l.get(str);
        if (interfaceC9827vf != null) {
            return interfaceC9827vf;
        }
        this.f43244t.m48345vf(AtomString.ATOM_EXT_context);
        InterfaceC9818p interfaceC9818p = (InterfaceC9818p) C9619dt.getService("m_d_s");
        Object data = interfaceC9818p.getData(-2);
        if (data instanceof SparseArray) {
            sparseArray = (SparseArray) data;
        } else {
            sparseArray = new SparseArray();
            interfaceC9818p.setData(-2, sparseArray);
        }
        Object obj = sparseArray.get(str.hashCode());
        if (obj instanceof InterfaceC9827vf) {
            interfaceC9827vfM48365vf = (InterfaceC9827vf) obj;
        } else {
            interfaceC9827vfM48365vf = this.f43238dt.m48365vf(str);
        }
        this.f43242l.put(str, interfaceC9827vfM48365vf);
        return interfaceC9827vfM48365vf;
    }

    /* JADX INFO: renamed from: w */
    public InterfaceC9621g m46110w() {
        return this.f43245vf;
    }

    /* JADX INFO: renamed from: mj */
    public C10013a m46098mj() {
        return this.f43244t;
    }
}
