package com.anythink.core.common.p116c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.anythink.core.common.p202v.C5198l;

/* JADX INFO: renamed from: com.anythink.core.common.c.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4549f extends AbstractC4547d {

    /* JADX INFO: renamed from: h */
    a f11191h;

    /* JADX INFO: renamed from: com.anythink.core.common.c.f$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo8062a(PackageInfo packageInfo);
    }

    @Override // com.anythink.core.common.p116c.InterfaceC4548e
    /* JADX INFO: renamed from: c */
    public final int mo8061c() {
        return 3;
    }

    public C4549f(Context context, String str, a aVar) {
        super(context, str, "", 0L);
        this.f11191h = aVar;
    }

    private C4549f(Context context, String str, String str2, long j) {
        super(context, str, str2, j);
    }

    @Override // com.anythink.core.common.p116c.InterfaceC4548e
    /* JADX INFO: renamed from: b */
    public final C4546c mo8060b() {
        PackageInfo packageInfoM14513a = !TextUtils.isEmpty(this.f11187d) ? C5198l.m14513a(this.f11188e, this.f11187d) : null;
        a aVar = this.f11191h;
        if (aVar != null) {
            aVar.mo8062a(packageInfoM14513a);
        }
        return null;
    }
}
