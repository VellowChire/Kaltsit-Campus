package com.kwad.sdk.service;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.p1169a.InterfaceC15527e;
import com.kwad.sdk.wrapper.C15668m;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class ServiceProvider {

    /* JADX INFO: renamed from: PT */
    private static List<Throwable> f59708PT;

    @SuppressLint({"StaticFieldLeak"})
    private static Context bnZ;

    @SuppressLint({"StaticFieldLeak"})
    private static Context boa;
    private static boolean bob;

    @SuppressLint({"StaticFieldLeak"})
    private static Context mContext;

    /* JADX INFO: renamed from: cJ */
    public static void m70653cJ(Context context) {
        bnZ = context;
        mContext = C15668m.m71600eT(context);
    }

    /* JADX INFO: renamed from: Uc */
    public static void m70650Uc() {
        bob = true;
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: Ud */
    public static Context m70651Ud() {
        return mContext;
    }

    @NonNull
    public static Context getContext() {
        if (bob) {
            return m70651Ud();
        }
        if (boa == null) {
            boa = C15668m.wrapContextIfNeed(mContext);
        }
        return boa;
    }

    @NonNull
    public static SdkConfig getSDKConfig() {
        return C15533b.getSDKConfig();
    }

    public static String getAppId() {
        return C15533b.getAppId();
    }

    public static String getAppName() {
        return C15533b.getAppName();
    }

    public static <T> T get(Class<T> cls) {
        return (T) ServiceProviderDelegate.INSTANCE.get(cls);
    }

    public static <T> void put(Class<T> cls, T t) {
        ServiceProviderDelegate.INSTANCE.put(cls, t);
    }

    public static void reportSdkCaughtException(Throwable th) {
        InterfaceC15527e interfaceC15527e = (InterfaceC15527e) get(InterfaceC15527e.class);
        if (interfaceC15527e != null) {
            interfaceC15527e.gatherException(th);
        } else {
            m70652b(th);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m70652b(Throwable th) {
        if (f59708PT == null) {
            f59708PT = new CopyOnWriteArrayList();
        }
        f59708PT.add(th);
    }

    /* JADX INFO: renamed from: h */
    public static void m70654h(InterfaceC15341a<Throwable> interfaceC15341a) {
        List<Throwable> list = f59708PT;
        if (list == null) {
            return;
        }
        Iterator<Throwable> it = list.iterator();
        while (it.hasNext()) {
            interfaceC15341a.accept(it.next());
        }
        f59708PT.clear();
        f59708PT = null;
    }

    public static String getSdkVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public enum ServiceProviderDelegate {
        INSTANCE;

        private final Map<Class<?>, Object> mProviders = new HashMap(32);

        ServiceProviderDelegate() {
        }

        public final <T> T get(Class<T> cls) {
            return (T) this.mProviders.get(cls);
        }

        public final <T> void put(Class<T> cls, T t) {
            this.mProviders.put(cls, t);
        }
    }
}
