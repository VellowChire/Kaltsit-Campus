package com.kwad.sdk.wrapper;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.library.p1070b.p1072b.C14340b;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15527e;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.utils.C15635w;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.wrapper.f */
/* JADX INFO: loaded from: classes5.dex */
public class C15661f {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Resources aDN;
    private Resources btS;
    private C15664i btT;
    private boolean btU;
    private ClassLoader btV;
    private boolean btW;
    private final AtomicBoolean mHasInit;

    public /* synthetic */ C15661f(byte b) {
        this();
    }

    private C15661f() {
        this.mHasInit = new AtomicBoolean(false);
        this.btW = C14250a.ayQ.booleanValue();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.wrapper.f$a */
    public static class a {
        private static final C15661f btX = new C15661f(0);
    }

    /* JADX INFO: renamed from: XT */
    public static C15661f m71548XT() {
        return a.btX;
    }

    public final void init() {
        if (this.mHasInit.get()) {
            return;
        }
        try {
            if (((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70114Fu()) {
                if (m71546FW() && m71550XW()) {
                    this.btV = getClass().getClassLoader();
                    C15665j.m71559cL(m71547FX());
                    C14994c.m68247d("KSDY/KSPlugin", toString());
                    this.btU = true;
                } else {
                    this.btU = false;
                }
            } else if (this.btW) {
                C15665j.m71559cL(true);
                m71549XV();
                this.btV = getClass().getClassLoader();
                this.btU = true;
            }
        } catch (Throwable th) {
            ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(th);
        }
        this.mHasInit.set(true);
    }

    /* JADX INFO: renamed from: XU */
    public final boolean m71552XU() {
        return this.btW;
    }

    /* JADX INFO: renamed from: FW */
    private boolean m71546FW() {
        boolean zMo70114Fu = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70114Fu();
        if (!this.btW || zMo70114Fu) {
            return ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70144FW();
        }
        return false;
    }

    /* JADX INFO: renamed from: FX */
    private static boolean m71547FX() {
        return ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70145FX();
    }

    /* JADX INFO: renamed from: Wn */
    public final boolean m71551Wn() {
        return this.mHasInit.get();
    }

    public final ClassLoader getClassLoader() {
        return this.btV;
    }

    public final Resources getResources() {
        boolean zMo70114Fu = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70114Fu();
        C14994c.m68247d("KSDY/KSPlugin", "getResources mIsInnerDexMode: " + this.btW + ", mHostResources: " + this.aDN + ", isExternal: " + zMo70114Fu);
        if (this.btW && !zMo70114Fu) {
            return this.aDN;
        }
        return this.btT;
    }

    @NonNull
    public String toString() {
        return "KSPlugin{mHostResources=" + this.aDN + ", mResResources=" + this.btS + ", mPluginResources=" + this.btT + ", mEnable=" + this.btU + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: XV */
    private boolean m71549XV() {
        Context contextM70651Ud = ServiceProvider.m70651Ud();
        if (!C15668m.m71599eS(contextM70651Ud)) {
            ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(new IllegalArgumentException("KSPlugin unwrapContextIfNeed fail"));
            return false;
        }
        this.aDN = contextM70651Ud.getResources();
        return true;
    }

    /* JADX INFO: renamed from: XW */
    private boolean m71550XW() {
        Context contextM70651Ud;
        Object objM70796a;
        try {
            contextM70651Ud = ServiceProvider.m70651Ud();
        } catch (Throwable th) {
            ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(th);
        }
        if (!C15668m.m71599eS(contextM70651Ud)) {
            ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(new IllegalArgumentException("KSPlugin unwrapContextIfNeed fail"));
            return false;
        }
        Class<?> cls = Class.forName("com.kwad.sdk.api.loader.Loader", false, getClass().getClassLoader());
        Resources resourcesM66077a = null;
        Object objInvoke = cls.getDeclaredMethod("get", new Class[0]).invoke(null, new Object[0]);
        for (Field field : cls.getDeclaredFields()) {
            if (field.getType() != IKsAdSDK.class && field.getType() != Context.class && field.getType() != AtomicBoolean.class && (objM70796a = C15547ab.m70796a(field, objInvoke)) != null) {
                for (Field field2 : objM70796a.getClass().getDeclaredFields()) {
                    if (field2.getType() == Resources.class) {
                        field2.setAccessible(true);
                        String strM71545y = C15656a.m71545y(contextM70651Ud, C15635w.m71439bo(contextM70651Ud));
                        if (!TextUtils.isEmpty(strM71545y)) {
                            resourcesM66077a = C14340b.m66077a(contextM70651Ud, contextM70651Ud.getResources(), strM71545y);
                            C14994c.m68247d("KSDY/KSPlugin", "use merge res ");
                        } else {
                            C14994c.m68247d("KSDY/KSPlugin", "find dynamicFile failed");
                        }
                        if (resourcesM66077a == null) {
                            resourcesM66077a = (Resources) field2.get(objM70796a);
                        }
                        Resources resources = contextM70651Ud.getResources();
                        C15664i c15664i = new C15664i(resourcesM66077a, resources);
                        C15547ab.m70799a(field2, objM70796a, c15664i);
                        this.aDN = resources;
                        this.btS = resourcesM66077a;
                        this.btT = c15664i;
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
