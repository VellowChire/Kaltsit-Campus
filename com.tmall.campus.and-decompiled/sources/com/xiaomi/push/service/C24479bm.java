package com.xiaomi.push.service;

import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.AbstractC24238cx;
import com.xiaomi.push.C24176am;
import com.xiaomi.push.C24526t;
import com.xiaomi.push.EnumC24417o;
import com.xiaomi.push.InterfaceC24197bg;
import com.xiaomi.push.dt$a;
import com.xiaomi.push.service.C24478bl;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.push.service.bm */
/* JADX INFO: loaded from: classes8.dex */
public class C24479bm extends C24176am.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24478bl f78046a;

    /* JADX INFO: renamed from: a */
    public boolean f78047a = false;

    public C24479bm(C24478bl c24478bl) {
        this.f78046a = c24478bl;
    }

    @Override // com.xiaomi.push.C24176am.b
    /* JADX INFO: renamed from: b */
    public void mo84055b() {
        try {
            String strM85952a = C24441a.m85951a(C24526t.m86351a()).m85952a();
            dt$a dt_aM84460a = dt$a.m84460a(Base64.decode(AbstractC24238cx.m84383a(C24526t.m86351a(), (TextUtils.isEmpty(strM85952a) || EnumC24417o.China.name().equals(strM85952a)) ? "https://resolver.msg.xiaomi.net/psc/?t=a" : "https://resolver.msg.global.xiaomi.net/psc/?t=a", (List<InterfaceC24197bg>) null), 10));
            if (dt_aM84460a != null) {
                this.f78046a.f78044a = dt_aM84460a;
                this.f78047a = true;
                this.f78046a.m86194e();
            }
        } catch (Exception e) {
            AbstractC24090b.m83710a("fetch config failure: " + e.getMessage());
        }
    }

    @Override // com.xiaomi.push.C24176am.b
    /* JADX INFO: renamed from: c */
    public void mo84056c() {
        C24478bl.a[] aVarArr;
        this.f78046a.f78043a = null;
        if (this.f78047a) {
            synchronized (this.f78046a) {
                aVarArr = (C24478bl.a[]) this.f78046a.f78045a.toArray(new C24478bl.a[this.f78046a.f78045a.size()]);
            }
            for (C24478bl.a aVar : aVarArr) {
                aVar.mo86158a(this.f78046a.f78044a);
            }
        }
    }
}
