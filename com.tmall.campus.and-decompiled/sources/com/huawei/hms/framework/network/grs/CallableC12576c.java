package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.p849a.C12566a;
import com.huawei.hms.framework.network.grs.p849a.C12568c;
import com.huawei.hms.framework.network.grs.p850b.C12571b;
import com.huawei.hms.framework.network.grs.p851c.C12594m;
import com.huawei.hms.framework.network.grs.p851c.C12595n;
import com.huawei.hms.framework.network.grs.p851c.p853b.C12582c;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c */
/* JADX INFO: loaded from: classes5.dex */
public class CallableC12576c implements Callable<Boolean> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Context f53154a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ GrsBaseInfo f53155b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Context f53156c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ C12596d f53157d;

    public CallableC12576c(C12596d c12596d, Context context, GrsBaseInfo grsBaseInfo, Context context2) {
        this.f53157d = c12596d;
        this.f53154a = context;
        this.f53155b = grsBaseInfo;
        this.f53156c = context2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Boolean call() {
        this.f53157d.f53243g = new C12594m();
        this.f53157d.f53245i = new C12568c(this.f53154a, "share_pre_grs_conf_");
        this.f53157d.f53246j = new C12568c(this.f53154a, "share_pre_grs_services_");
        C12596d c12596d = this.f53157d;
        c12596d.f53244h = new C12566a(c12596d.f53245i, this.f53157d.f53246j, this.f53157d.f53243g);
        C12596d c12596d2 = this.f53157d;
        c12596d2.f53247k = new C12565a(c12596d2.f53239c, this.f53157d.f53244h, this.f53157d.f53243g, this.f53157d.f53246j);
        new C12571b(this.f53154a, this.f53155b, true).m56525a(this.f53155b);
        String strM56548c = new C12582c(this.f53155b, this.f53154a).m56548c();
        Logger.m56459v(C12596d.f53237a, "scan serviceSet is:" + strM56548c);
        String strM56494a = this.f53157d.f53246j.m56494a("services", "");
        String strM56609a = C12595n.m56609a(strM56494a, strM56548c);
        if (!TextUtils.isEmpty(strM56609a)) {
            this.f53157d.f53246j.m56498b("services", strM56609a);
            Logger.m56459v(C12596d.f53237a, "postList is:" + strM56609a + " currentServices:" + strM56494a);
            if (!strM56609a.equals(strM56494a)) {
                this.f53157d.f53243g.m56608a(this.f53157d.f53239c.getGrsParasKey(false, true, this.f53154a));
                this.f53157d.f53243g.m56607a(new C12582c(this.f53155b, this.f53156c), null, null, this.f53157d.f53246j);
            }
        }
        C12596d c12596d3 = this.f53157d;
        c12596d3.m56619a((Map<String, ?>) c12596d3.f53245i.m56495a());
        this.f53157d.f53244h.m56489b(this.f53155b, this.f53154a);
        return Boolean.valueOf(this.f53157d.f53240d = true);
    }
}
