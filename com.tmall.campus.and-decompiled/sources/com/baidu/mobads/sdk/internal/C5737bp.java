package com.baidu.mobads.sdk.internal;

import android.content.Context;
import com.baidu.mobads.sdk.api.IXAdContainerFactory;
import com.baidu.mobads.sdk.api.MobadsPermissionSettings;
import com.baidu.mobads.sdk.internal.C5750cb;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bp */
/* JADX INFO: loaded from: classes2.dex */
public class C5737bp {

    /* JADX INFO: renamed from: a */
    public static final String f21312a = "ContainerFactoryBuilder";

    /* JADX INFO: renamed from: e */
    private static IXAdContainerFactory f21313e;

    /* JADX INFO: renamed from: c */
    private Context f21315c;

    /* JADX INFO: renamed from: d */
    private Class<?> f21316d;

    /* JADX INFO: renamed from: b */
    public double f21314b = 0.1d;

    /* JADX INFO: renamed from: f */
    private C5743bv f21317f = C5743bv.m18291a();

    public C5737bp(Class<?> cls, Context context) {
        this.f21316d = null;
        this.f21316d = cls;
        this.f21315c = context;
    }

    /* JADX INFO: renamed from: a */
    public IXAdContainerFactory m18254a() throws C5750cb.a {
        if (f21313e == null) {
            try {
                f21313e = (IXAdContainerFactory) this.f21316d.getDeclaredConstructor(Context.class).newInstance(this.f21315c);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("p_ver", "9.450");
                f21313e.initConfig(jSONObject);
                this.f21314b = f21313e.getRemoteVersion();
                f21313e.onTaskDistribute(C5725bd.f21249a, MobadsPermissionSettings.getPermissionInfo());
                f21313e.initCommonModuleObj(C5809t.m18606a());
            } catch (Throwable th) {
                this.f21317f.m18304b(f21312a, th.getMessage());
                throw new C5750cb.a("ContainerFactory() failed, possibly API incompatible: " + th.getMessage());
            }
        }
        return f21313e;
    }

    /* JADX INFO: renamed from: b */
    public void m18255b() {
        f21313e = null;
    }
}
