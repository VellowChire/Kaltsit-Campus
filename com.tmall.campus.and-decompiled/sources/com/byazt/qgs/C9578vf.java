package com.byazt.qgs;

import android.text.TextUtils;
import com.byazt.p610qo.C9619dt;
import com.byazt.p610qo.C9627vf;
import com.byazt.p610qo.C9630z;
import com.byazt.p610qo.InterfaceC9621g;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qgs.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AVPH_DNS_PARSE_TIMEOUT, 16})
public class C9578vf {

    /* JADX INFO: renamed from: a */
    public List<String> f42960a;

    /* JADX INFO: renamed from: t */
    public InterfaceC9621g f42961t;

    /* JADX INFO: renamed from: vf */
    public final C9627vf f42962vf;

    /* JADX INFO: renamed from: vf */
    public void m45920vf(InterfaceC9621g interfaceC9621g) {
        this.f42961t = interfaceC9621g;
    }

    /* JADX INFO: renamed from: vf */
    public void m45922vf(List<String> list) {
        this.f42960a = list;
    }

    public C9578vf(C9627vf c9627vf) {
        this.f42962vf = c9627vf;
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
    public void m45923vf(Function function, boolean z) {
        String name;
        Object objApply = function.apply(null);
        if (objApply instanceof Map) {
            int iM46094vf = C9627vf.m46094vf(function);
            for (Map.Entry entry : new ArrayList(((Map) objApply).entrySet())) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                C9630z c9630zM48345vf = this.f42962vf.m46098mj().m48345vf(str);
                if (c9630zM48345vf != null) {
                    if (!TextUtils.equals(str, c9630zM48345vf.f43264w)) {
                        if (this.f42961t != null) {
                            JSONObject jSONObject = new JSONObject();
                            if (value != null) {
                                try {
                                    name = value.getClass().getName();
                                } catch (JSONException unused) {
                                }
                            } else {
                                name = "null";
                            }
                            C9619dt c9619dt = C9619dt.getInstance();
                            jSONObject.put("model_key", c9630zM48345vf.f43264w);
                            jSONObject.put("origin_key", str);
                            jSONObject.put(LiveConfigKey.ORIGIN, name);
                            jSONObject.put("newRegAts", function);
                            jSONObject.put("old_sdk_version", iM46094vf);
                            jSONObject.put("current_sdk_version", c9619dt.getVersion());
                            jSONObject.put("currentAts", c9619dt);
                            jSONObject.put("msg", "key not equals model_key");
                            this.f42961t.mo46088vf(c9630zM48345vf, value, null, true, jSONObject, null);
                        }
                    } else if (value != null && c9630zM48345vf.m46125vf((InterfaceC9827vf) null) == null) {
                        if (iM46094vf < 7500) {
                            m45918vf(str, c9630zM48345vf, value, function, iM46094vf);
                        } else if (z) {
                            m45921vf(str, c9630zM48345vf, value, function, iM46094vf, false);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m45919vf() {
        return getClass().getName().contains("byaztp");
    }

    @Deprecated
    /* JADX INFO: renamed from: vf */
    private void m45918vf(String str, C9630z c9630z, Object obj, Function function, int i) {
        if (c9630z.f43258i) {
            List<String> list = this.f42960a;
            if ((list == null || !list.contains(c9630z.f43264w)) && c9630z.f43254dt <= 0) {
                m45921vf(str, c9630z, obj, function, i, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.byazt.qo.g] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m45921vf(String str, C9630z c9630z, Object obj, Function function, int i, boolean z) {
        Object obj2;
        boolean z2;
        Object obj3;
        Object obj4;
        JSONObject jSONObject;
        boolean z3;
        ?? r2;
        String name;
        boolean z4;
        boolean z5;
        Object objM48360vf;
        JSONObject jSONObject2 = null;
        int i2 = 0;
        try {
            name = obj.getClass().getName();
            z4 = true;
            z5 = obj.getClass().getClassLoader() == getClass().getClassLoader();
        } catch (Throwable th) {
            th = th;
            obj2 = obj;
            z2 = false;
        }
        if (m45919vf()) {
            if (!z5) {
                boolean z6 = name.contains("byaztp");
                z2 = z6;
            }
            r2 = this.f42961t;
            if (r2 == 0) {
                r2.mo46088vf(c9630z, obj, obj4, z3, jSONObject, jSONObject2);
                return;
            }
            return;
        }
        z2 = false;
        if (z2) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    Field[] declaredFields = obj.getClass().getDeclaredFields();
                    JSONObject jSONObject4 = new JSONObject();
                    int length = declaredFields.length;
                    while (i2 < length) {
                        Field field = declaredFields[i2];
                        field.setAccessible(z4);
                        obj2 = obj;
                        try {
                            Object obj5 = field.get(obj2);
                            jSONObject4.put(field.getName(), field.getType().getName());
                            jSONObject4.put(field.getName() + "_v", obj5);
                            i2++;
                            z4 = true;
                        } catch (Throwable unused) {
                        }
                    }
                    obj2 = obj;
                    jSONObject3.put("fieldInfo", jSONObject4);
                } catch (Throwable unused2) {
                    obj2 = obj;
                }
                try {
                    C9619dt c9619dt = C9619dt.getInstance();
                    jSONObject3.put("model_key", c9630z.f43264w);
                    jSONObject3.put("origin_key", str);
                    jSONObject3.put("sameClassLoader", z5);
                    jSONObject3.put(LiveConfigKey.ORIGIN, name);
                    jSONObject3.put("newRegAts", function);
                    jSONObject3.put("old_sdk_version", i);
                    jSONObject3.put("current_sdk_version", c9619dt.getVersion());
                    jSONObject3.put("currentAts", c9619dt);
                    jSONObject3.put("msg", name + " is not plugin Clazz");
                    jSONObject = jSONObject3;
                    z3 = z2;
                    obj4 = obj2;
                } catch (Throwable th2) {
                    th = th2;
                    jSONObject2 = jSONObject3;
                    obj3 = obj2;
                    obj4 = obj3;
                    jSONObject = jSONObject2;
                    z3 = z2;
                    jSONObject2 = th;
                }
            } catch (Throwable th3) {
                th = th3;
                obj2 = obj;
            }
            r2 = this.f42961t;
            if (r2 == 0) {
            }
        } else {
            obj2 = obj;
            try {
                if (z) {
                    objM48360vf = this.f42962vf.m46096dt().m48359a(c9630z, null, obj, function, true);
                } else {
                    objM48360vf = this.f42962vf.m46096dt().m48360vf(c9630z, null, obj, function, true);
                }
                obj3 = objM48360vf;
                try {
                    String str2 = c9630z.f43264w;
                    Objects.toString(obj3);
                    Objects.toString(function);
                    obj4 = obj3;
                    jSONObject = null;
                    z3 = z2;
                } catch (Throwable th4) {
                    th = th4;
                    obj4 = obj3;
                    jSONObject = jSONObject2;
                    z3 = z2;
                    jSONObject2 = th;
                }
            } catch (Throwable th5) {
                th = th5;
                obj3 = obj2;
            }
            r2 = this.f42961t;
            if (r2 == 0) {
            }
        }
        obj4 = obj3;
        jSONObject = jSONObject2;
        z3 = z2;
        jSONObject2 = th;
        r2 = this.f42961t;
        if (r2 == 0) {
        }
    }
}
