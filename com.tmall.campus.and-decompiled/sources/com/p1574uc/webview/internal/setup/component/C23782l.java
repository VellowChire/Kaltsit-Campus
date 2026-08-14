package com.p1574uc.webview.internal.setup.component;

import com.p1574uc.webview.internal.setup.component.C23781k;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.l */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23782l implements InvocationHandler {

    /* JADX INFO: renamed from: a */
    private final C23780j f74506a;

    public C23782l(C23780j c23780j) {
        this.f74506a = c23780j;
    }

    /* JADX INFO: renamed from: a */
    private static int m81982a(Object obj) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String str = "";
        try {
            switch (method.getName()) {
                case "equals":
                    return Boolean.valueOf(obj == objArr[0]);
                case "hashCode":
                    return Integer.valueOf(hashCode());
                case "toString":
                    return "U4Pars.ParsPkgCB" + hashCode();
                case "onGetBundleInfo":
                    Object obj2 = objArr[0];
                    this.f74506a.m81944a(obj2 != null ? new C23781k.e(obj2) : null);
                    return Void.TYPE;
                case "onBegin":
                    this.f74506a.mo81942a();
                    break;
                case "onProgress":
                    this.f74506a.mo81943a(m81982a(objArr[1]));
                    break;
                case "onFinish":
                    C23780j c23780j = this.f74506a;
                    Object obj3 = objArr[1];
                    C23778h.m81924a(c23780j.f74458a, "onDownloaderFinish(%s)", obj3 instanceof String ? (String) obj3 : "");
                    break;
                case "onError":
                    this.f74506a.mo81948c(m81982a(objArr[1]));
                    break;
            }
        } catch (Throwable th) {
            Object[] objArr2 = new Object[4];
            objArr2[0] = method.getName();
            objArr2[1] = objArr.length > 0 ? objArr[0] : "";
            if (objArr.length >= 2) {
                str = ", " + objArr[1];
            }
            objArr2[2] = str;
            objArr2[3] = th;
            C23778h.m81924a("U4Pars", "ParsCB: %s(%s%s)", objArr2);
        }
        return Void.TYPE;
    }
}
