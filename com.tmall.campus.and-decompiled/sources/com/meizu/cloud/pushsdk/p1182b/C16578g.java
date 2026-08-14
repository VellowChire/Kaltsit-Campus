package com.meizu.cloud.pushsdk.p1182b;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.g */
/* JADX INFO: loaded from: classes5.dex */
public class C16578g extends C16579h<InterfaceC16577f> implements InterfaceC16577f {

    /* JADX INFO: renamed from: a */
    public static C16578g f61595a;

    /* JADX INFO: renamed from: b */
    public boolean f61596b;

    public C16578g(InterfaceC16577f interfaceC16577f) {
        super(interfaceC16577f);
        this.f61596b = false;
    }

    /* JADX INFO: renamed from: b */
    public static C16578g m72441b() {
        if (f61595a == null) {
            synchronized (C16578g.class) {
                try {
                    if (f61595a == null) {
                        f61595a = new C16578g(new C16566b());
                    }
                } finally {
                }
            }
        }
        return f61595a;
    }

    /* JADX INFO: renamed from: a */
    public void m72442a(Context context) {
        m72443a(context, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public void m72443a(Context context, String str) {
        if (this.f61596b) {
            return;
        }
        this.f61596b = true;
        mo72405b((context.getApplicationInfo().flags & 2) != 0);
        if (str == null) {
            if (Build.VERSION.SDK_INT >= 29) {
                str = MzSystemUtils.getDocumentsPath(context) + "/pushSdk/" + context.getPackageName();
            } else {
                str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/pushSdk/" + context.getPackageName();
            }
        }
        mo72398a(str);
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: a */
    public void mo72398a(String str) {
        m72444c().mo72398a(str);
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: a */
    public void mo72399a(String str, String str2) {
        m72444c().mo72399a(str, str2);
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: a */
    public void mo72400a(String str, String str2, Throwable th) {
        m72444c().mo72400a(str, str2, th);
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: a */
    public void mo72401a(boolean z) {
        m72444c().mo72401a(z);
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: a */
    public boolean mo72402a() {
        return m72444c().mo72402a();
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: b */
    public void mo72404b(String str, String str2) {
        m72444c().mo72404b(str, str2);
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: b */
    public void mo72405b(boolean z) {
        m72444c().mo72405b(z);
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: c */
    public void mo72407c(String str, String str2) {
        m72444c().mo72407c(str, str2);
    }

    @Override // com.meizu.cloud.pushsdk.p1182b.InterfaceC16577f
    /* JADX INFO: renamed from: d */
    public void mo72408d(String str, String str2) {
        m72444c().mo72408d(str, str2);
    }
}
