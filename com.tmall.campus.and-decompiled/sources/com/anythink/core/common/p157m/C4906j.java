package com.anythink.core.common.p157m;

import android.content.Context;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.core.api.AdError;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4661cf;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p202v.C5190d;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p109c.p113d.C4515c;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.m.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4906j extends AbstractC4868b {

    /* JADX INFO: renamed from: c */
    public static final int f15271c = 1;

    /* JADX INFO: renamed from: a */
    String f15272a;

    /* JADX INFO: renamed from: b */
    int f15273b;

    /* JADX INFO: renamed from: l */
    boolean f15274l;

    /* JADX INFO: renamed from: m */
    private C4661cf f15275m;

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final int mo7192a() {
        return 2;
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

    private C4906j(String str) {
        this.f15273b = 0;
        this.f15274l = false;
        this.f15272a = str;
    }

    private C4906j(String str, C4661cf c4661cf) {
        this(str);
        this.f15273b = 1;
        this.f15275m = c4661cf;
    }

    /* JADX INFO: renamed from: b */
    public static C4906j m11785b(String str) {
        return new C4906j(str);
    }

    /* JADX INFO: renamed from: a */
    public static C4906j m11784a(String str, C4661cf c4661cf) {
        return new C4906j(str, c4661cf);
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: b */
    public final String mo7196b() {
        return this.f15272a;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: d */
    public final byte[] mo7198d() {
        return new byte[0];
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: k */
    public final String mo7205k() {
        return "";
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final Object mo7193a(Object obj) {
        C4661cf c4661cf;
        if (1 != this.f15273b || (c4661cf = this.f15275m) == null) {
            return null;
        }
        c4661cf.m9939a(BasicPushStatus.SUCCESS_CODE);
        C5190d.m14431a().m14442a(this.f15275m.m9970y(), this.f15275m.m9971z(), C5190d.f17646c, "0");
        C4515c.m7696a(this.f15275m);
        return null;
    }

    @Override // com.anythink.core.common.p157m.AbstractC4868b
    /* JADX INFO: renamed from: a */
    public final void mo7195a(AdError adError) {
        C4661cf c4661cf;
        if (1 != this.f15273b || (c4661cf = this.f15275m) == null) {
            return;
        }
        int iM9956k = c4661cf.m9956k();
        C4672n c4672nM9970y = this.f15275m.m9970y();
        C4652bx c4652bxM9971z = this.f15275m.m9971z();
        if (iM9956k == 50 && C5190d.m14431a().m14444a(c4672nM9970y, c4652bxM9971z) && !this.f15274l) {
            this.f15274l = true;
            C5185d.m14395a().m14406a(new Runnable() { // from class: com.anythink.core.common.m.j.1
                @Override // java.lang.Runnable
                public final void run() {
                    C4906j c4906j = C4906j.this;
                    c4906j.mo7194a(0, c4906j.f14942i);
                }
            }, C3774b.f5560a);
        } else {
            this.f15275m.m9939a(adError.getPlatformCode());
            this.f15275m.m9945b(adError.getPlatformMSG());
            C5190d.m14431a().m14442a(c4672nM9970y, c4652bxM9971z, C5190d.f17646c, "1");
            C4515c.m7696a(this.f15275m);
        }
    }
}
