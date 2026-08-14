package com.kwad.sdk.api.loader;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import com.kwad.sdk.api.C14399c;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.loader.C14417g;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.m */
/* JADX INFO: loaded from: classes5.dex */
final class C14423m {
    private final String aIu;
    private final String aIv;
    private final String aIw;
    private Resources aIx;
    private ClassLoader aIy;
    private IKsAdSDK aIz;

    public final String toString() {
        return "ExternalPackage{mApk='" + this.aIu + DinamicTokenizer.TokenSQ + ", mDexDir='" + this.aIv + DinamicTokenizer.TokenSQ + ", mNativeLibDir='" + this.aIw + DinamicTokenizer.TokenSQ + ", mResource=" + this.aIx + ", mClassLoader=" + this.aIy + ", mKsSdk=" + this.aIz + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: HE */
    public final Resources m66515HE() {
        return this.aIx;
    }

    public final ClassLoader getClassLoader() {
        return this.aIy;
    }

    /* JADX INFO: renamed from: HF */
    public final IKsAdSDK m66516HF() {
        return this.aIz;
    }

    private C14423m(String str, String str2, String str3) {
        this.aIu = str;
        this.aIv = str2;
        this.aIw = str3;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C14423m m66512a(Context context, ClassLoader classLoader, String str) {
        try {
        } catch (Throwable th) {
            C14399c.m66384t(th);
            return null;
        }
        return m66514b(context, classLoader, C14420j.m66485y(context, str), C14420j.m66486z(context, str), C14420j.m66475A(context, str));
    }

    /* JADX INFO: renamed from: b */
    public static C14423m m66514b(Context context, ClassLoader classLoader, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("mApk is null");
        }
        File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            throw new RuntimeException("mApk not a file");
        }
        try {
            if (Build.VERSION.SDK_INT >= 34 && context != null && context.getApplicationInfo().targetSdkVersion >= 34) {
                file.setReadOnly();
            }
        } catch (Throwable unused) {
        }
        C14423m c14423m = new C14423m(str, str2, str3);
        c14423m.m66513a(context, classLoader);
        return c14423m;
    }

    /* JADX INFO: renamed from: a */
    private void m66513a(Context context, ClassLoader classLoader) {
        m66511HG();
        Resources resourcesM66533a = C14433w.m66533a(context, context.getResources(), this.aIu);
        ClassLoader classLoaderM66462a = C14417g.m66462a(context, classLoader, this.aIu, this.aIv, this.aIw);
        IKsAdSDK iKsAdSDKM66419a = Loader.m66419a(classLoaderM66462a);
        this.aIx = resourcesM66533a;
        this.aIy = classLoaderM66462a;
        this.aIz = iKsAdSDKM66419a;
        if (!(iKsAdSDKM66419a.getClass().getClassLoader() instanceof C14417g.a)) {
            throw new RuntimeException("classLoader is not expect dynamic classloader:");
        }
        int sDKType = iKsAdSDKM66419a.getSDKType();
        if (sDKType == 1) {
            return;
        }
        throw new RuntimeException("sdkType error apiType: 1 , sdkType:" + sDKType);
    }

    /* JADX INFO: renamed from: HG */
    private void m66511HG() {
        if (TextUtils.isEmpty(this.aIu)) {
            throw new RuntimeException("mApk is null");
        }
        File file = new File(this.aIu);
        if (!file.isFile() || !file.exists()) {
            throw new RuntimeException("mApk not a file");
        }
    }
}
