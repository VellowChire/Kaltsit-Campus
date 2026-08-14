package com.kwad.sdk.api.loader;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.anythink.core.common.p119f.C4581f;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.api.C14395a;
import com.kwad.sdk.api.C14399c;
import com.kwad.sdk.api.KsAdSDK;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.core.KSLifecycleObserver;
import com.kwad.sdk.api.core.KsAdSdkDynamicApi;
import com.kwad.sdk.api.proxy.IComponentProxy;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class Loader {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    @SuppressLint({"StaticFieldLeak"})
    private static Context mContext;
    private IKsAdSDK aIA;
    private C14423m aIB;
    private final AtomicBoolean mHasInit;

    public /* synthetic */ Loader(byte b) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.Loader$a */
    public static class C14406a {
        private static final Loader aIC = new Loader(0);
    }

    public static Loader get() {
        return C14406a.aIC;
    }

    private Loader() {
        this.aIB = null;
        this.mHasInit = new AtomicBoolean(false);
    }

    public IKsAdSDK init(@NonNull Context context, ClassLoader classLoader) {
        if (this.mHasInit.get()) {
            return this.aIA;
        }
        mContext = context.getApplicationContext();
        m66421bu(context);
        if (m66420bt(context)) {
            this.aIB = C14423m.m66512a(context, classLoader, C14419i.m66468bo(context));
        }
        boolean zBooleanValue = C14395a.aHz.booleanValue();
        C14423m c14423m = this.aIB;
        if (c14423m == null && zBooleanValue) {
            ClassLoader classLoaderInitDex = DexLoader.initDex(context, classLoader);
            if (classLoaderInitDex == null) {
                return null;
            }
            classLoaderInitDex.toString();
            this.aIA = m66419a(classLoaderInitDex);
            Objects.toString(this.aIA);
        } else if (c14423m == null) {
            IKsAdSDK iKsAdSDKM66419a = m66419a(getClass().getClassLoader());
            this.aIA = iKsAdSDKM66419a;
            iKsAdSDKM66419a.setIsExternal(false);
        } else {
            IKsAdSDK iKsAdSDKM66516HF = c14423m.m66516HF();
            this.aIA = iKsAdSDKM66516HF;
            iKsAdSDKM66516HF.setIsExternal(true);
        }
        C14399c.m66379a(this.aIA);
        if (this.aIB != null) {
            m66418HI();
        }
        this.mHasInit.set(true);
        return this.aIA;
    }

    public void rest() {
        this.mHasInit.set(false);
        mContext = null;
        this.aIA = null;
        this.aIB = null;
    }

    /* JADX INFO: renamed from: HI */
    private static void m66418HI() {
        try {
            int iM66375Hw = C14399c.m66375Hw();
            if (iM66375Hw > 0) {
                try {
                    C14416f.m66460bn(mContext).setDefaultUncaughtExceptionHandler(Thread.getDefaultUncaughtExceptionHandler());
                    Thread.setDefaultUncaughtExceptionHandler(C14416f.m66460bn(mContext));
                    C14416f.m66460bn(mContext).m66461do(iM66375Hw);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: bt */
    private boolean m66420bt(Context context) {
        try {
            String strM66468bo = C14419i.m66468bo(context);
            String strM66469bp = C14419i.m66469bp(context);
            if (TextUtils.isEmpty(strM66468bo) && TextUtils.isEmpty(strM66469bp)) {
                return false;
            }
            if (!TextUtils.isEmpty(strM66469bp) && C14419i.m66467N(strM66469bp, strM66468bo)) {
                C14419i.m66472s(context, strM66469bp);
                m66417C(context, strM66468bo);
                C14419i.m66473t(context, "");
                strM66468bo = strM66469bp;
            }
            return !TextUtils.isEmpty(strM66468bo);
        } catch (Throwable th) {
            C14399c.m66384t(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: C */
    private static void m66417C(Context context, String str) {
        C14420j.m66476B(context, str);
    }

    /* JADX INFO: renamed from: bu */
    private static void m66421bu(Context context) {
        try {
            String strM66470bq = C14419i.m66470bq(context);
            boolean zM66448b = C14412b.m66448b(context, C14419i.aIf, false);
            if (!TextUtils.isEmpty(strM66470bq) && strM66470bq.equals(BuildConfig.VERSION_NAME) && !zM66448b) {
                return;
            }
            String strM66468bo = C14419i.m66468bo(context);
            C14419i.m66472s(context, "");
            C14419i.m66473t(context, "");
            C14412b.m66445a(context, C14419i.aIf, false);
            C14420j.m66481j(C14420j.m66484x(context, strM66468bo));
            C14419i.m66474u(context, BuildConfig.VERSION_NAME);
        } catch (Throwable th) {
            C14399c.m66384t(th);
        }
    }

    public boolean isExternalLoaded() {
        return this.aIB != null;
    }

    public Context getContext() {
        return mContext;
    }

    public ClassLoader getRealClassLoader() {
        C14423m c14423m = this.aIB;
        if (c14423m != null) {
            return c14423m.getClassLoader();
        }
        return getClass().getClassLoader();
    }

    @MainThread
    public Resources getExternalResource() {
        C14423m c14423m = this.aIB;
        if (c14423m != null) {
            return c14423m.m66515HE();
        }
        return null;
    }

    @MainThread
    public ClassLoader getExternalClassLoader() {
        C14423m c14423m = this.aIB;
        ClassLoader classLoader = c14423m != null ? c14423m.getClassLoader() : null;
        if (C14395a.aHz.booleanValue()) {
            classLoader = this.aIA.getClass().getClassLoader();
            Objects.toString(classLoader);
        }
        Objects.toString(classLoader);
        return classLoader;
    }

    @NonNull
    @MainThread
    /* JADX INFO: renamed from: a */
    public static synchronized IKsAdSDK m66419a(ClassLoader classLoader) {
        Object objInvoke;
        try {
            objInvoke = Class.forName(((KsAdSdkDynamicApi) IKsAdSDK.class.getAnnotation(KsAdSdkDynamicApi.class)).value(), true, classLoader).getDeclaredMethod("get", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke == null) {
                throw new RuntimeException("Can not get sdk form " + classLoader);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return (IKsAdSDK) objInvoke;
    }

    @MainThread
    public <T extends IComponentProxy> T newComponentProxy(Context context, Class<?> cls, Object obj) {
        checkInitSDK(context);
        return (T) this.aIA.newComponentProxy(cls, obj);
    }

    @MainThread
    public <T> T newInstance(Class<T> cls) {
        checkInitSDK(mContext);
        return (T) this.aIA.newInstance(cls);
    }

    public static void checkInitSDK(Context context) {
        if (KsAdSDK.sHasInit.get()) {
            return;
        }
        if (context == null) {
            context = KSLifecycleObserver.getInstance().getApplication();
        }
        if (context == null) {
            context = C14413c.m66452HD();
        }
        KsAdSDK.init(context, SdkConfig.create(C14412b.getString(context, C4581f.a.f12026a)));
    }
}
