package com.anythink.core.common.p157m;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p202v.C5200n;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.m.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C4914r extends AbstractC4868b {

    /* JADX INFO: renamed from: a */
    private String f15310a;

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final int mo7192a() {
        return 2;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final Object mo7193a(Object obj) {
        return obj;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: c */
    public final Map<String, String> mo7197c() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: e */
    public final String mo7199e() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: f */
    public final Context mo7200f() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: g */
    public final String mo7201g() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: h */
    public final Map<String, Object> mo7202h() {
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: l */
    public final void mo7206l() {
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: m */
    public final boolean mo7207m() {
        return true;
    }

    public C4914r() {
    }

    public C4914r(String str) {
        this.f15310a = str;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM14601c = C5200n.m14601c(String.valueOf(jCurrentTimeMillis));
        if (!TextUtils.isEmpty(this.f15310a)) {
            String strM14601c2 = C5200n.m14601c(jCurrentTimeMillis + "_" + this.f15310a);
            StringBuilder sb = new StringBuilder();
            C4685i.m10824a();
            sb.append(C4685i.m10830b());
            sb.append("?t=");
            sb.append(jCurrentTimeMillis);
            sb.append("&sign=");
            sb.append(strM14601c2);
            sb.append("&app_id=");
            sb.append(this.f15310a);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        C4685i.m10824a();
        sb2.append(C4685i.m10830b());
        sb2.append("?t=");
        sb2.append(jCurrentTimeMillis);
        sb2.append("&sign=");
        sb2.append(strM14601c);
        return sb2.toString();
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: d */
    public final byte[] mo7198d() {
        return new byte[0];
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: o */
    public final C4872d mo7209o() {
        return C4872d.m11682a(C4875g.f14988c);
    }
}
