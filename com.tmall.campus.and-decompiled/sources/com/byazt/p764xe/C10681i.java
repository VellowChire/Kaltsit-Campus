package com.byazt.p764xe;

import com.amap.api.services.core.AMapException;
import com.byazt.p297cd.C7333vf;
import com.byazt.p448iu.C8431dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xe.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, 73})
public class C10681i extends AbstractC10685mj<C8431dt> {

    /* JADX INFO: renamed from: dt */
    public final C8431dt f48947dt;

    public C10681i(List<C7333vf<C8431dt>> list) {
        super(list);
        C8431dt c8431dt = list.get(0).f31002vf;
        int iM38526t = c8431dt != null ? c8431dt.m38526t() : 0;
        this.f48947dt = new C8431dt(new float[iM38526t], new int[iM38526t]);
    }

    @Override // com.byazt.p764xe.AbstractC10688vf
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C8431dt mo52447vf(C7333vf<C8431dt> c7333vf, float f) {
        this.f48947dt.m38528vf(c7333vf.f31002vf, c7333vf.f30990a, f);
        return this.f48947dt;
    }
}
