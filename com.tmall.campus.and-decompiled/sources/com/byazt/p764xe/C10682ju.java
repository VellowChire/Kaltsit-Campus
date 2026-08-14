package com.byazt.p764xe;

import android.graphics.Path;
import com.amap.api.services.core.AMapException;
import com.byazt.p297cd.C7333vf;
import com.byazt.p401gx.C8085g;
import com.byazt.p448iu.C8434h;
import com.byazt.p527mr.InterfaceC8979tn;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xe.ju */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 3})
public class C10682ju extends AbstractC10688vf<C8434h, Path> {

    /* JADX INFO: renamed from: dt */
    public final C8434h f48948dt;

    /* JADX INFO: renamed from: i */
    public final Path f48949i;

    /* JADX INFO: renamed from: w */
    public List<InterfaceC8979tn> f48950w;

    public C10682ju(List<C7333vf<C8434h>> list) {
        super(list);
        this.f48948dt = new C8434h();
        this.f48949i = new Path();
    }

    @Override // com.byazt.p764xe.AbstractC10688vf
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Path mo52447vf(C7333vf<C8434h> c7333vf, float f) {
        this.f48948dt.m38549vf(c7333vf.f31002vf, c7333vf.f30990a, f);
        C8434h c8434hMo41992vf = this.f48948dt;
        List<InterfaceC8979tn> list = this.f48950w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c8434hMo41992vf = this.f48950w.get(size).mo41992vf(c8434hMo41992vf);
            }
        }
        C8085g.m36292vf(c8434hMo41992vf, this.f48949i);
        return this.f48949i;
    }

    /* JADX INFO: renamed from: vf */
    public void m52462vf(List<InterfaceC8979tn> list) {
        this.f48950w = list;
    }
}
