package com.kwad.components.p890ad.p916g;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.kwad.sdk.app.AppPackageInfo;
import com.kwad.sdk.components.AbstractC14514e;
import com.kwad.sdk.components.InterfaceC14525p;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15546aa;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.g.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13162b extends AbstractC14514e implements InterfaceC14525p {
    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final void init(Context context) {
    }

    @Override // com.kwad.sdk.components.InterfaceC14511b
    public final Class getComponentsType() {
        return InterfaceC14525p.class;
    }

    @Override // com.kwad.sdk.components.InterfaceC14525p
    /* JADX INFO: renamed from: a */
    public final void mo60089a(Context context, InterfaceC15341a<JSONArray> interfaceC15341a) {
        C13161a.m60081a(context, interfaceC15341a);
    }

    @Override // com.kwad.sdk.components.InterfaceC14525p
    @NonNull
    /* JADX INFO: renamed from: c */
    public final JSONArray mo60091c(@NonNull Map<String, AppPackageInfo> map) {
        return C13161a.m60086c(map);
    }

    @Override // com.kwad.sdk.components.InterfaceC14525p
    /* JADX INFO: renamed from: P */
    public final Map<String, AppPackageInfo> mo60088P(Context context) {
        return C13161a.m60078P(context);
    }

    @Override // com.kwad.sdk.components.InterfaceC14525p
    /* JADX INFO: renamed from: b */
    public final JSONArray[] mo60090b(Context context, List<String> list) {
        return C13161a.m60084b(context, list);
    }

    @Override // com.kwad.sdk.components.InterfaceC14525p
    /* JADX INFO: renamed from: e */
    public final JSONObject mo60092e(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        try {
            PackageInfo packageInfo = C15546aa.getPackageInfo(context, str, 0);
            if (packageInfo != null) {
                return C13161a.m60080a(C13161a.m60079a(packageInfo, packageManager));
            }
            return null;
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            ServiceProvider.reportSdkCaughtException(th);
            return null;
        }
    }

    @Override // com.kwad.sdk.components.InterfaceC14525p
    /* JADX INFO: renamed from: D */
    public final JSONObject mo60087D(String str) {
        AppPackageInfo appPackageInfo = new AppPackageInfo();
        appPackageInfo.packageName = str;
        return C13161a.m60080a(appPackageInfo);
    }
}
