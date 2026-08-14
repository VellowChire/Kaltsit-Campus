package com.byazt.p677ti;

import android.content.Context;
import com.byazt.p271az.C7088k;
import com.byazt.p364fe.C7762a;
import com.byazt.p386gf.C7966vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p730vw.C10374t;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.ti.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 468, 15})
public class C10121t extends C10120a {
    public C10121t(Context context, C7088k c7088k, C7762a c7762a) {
        super(context, c7088k, c7762a);
    }

    @Override // com.byazt.p677ti.C10120a
    /* JADX INFO: renamed from: vf */
    public void mo49297vf(Context context, C7088k c7088k, C7762a c7762a) {
        if (context == null) {
            return;
        }
        ((C10120a) this).f45639vf = new BannerExpressVideoView(context, c7088k, c7762a);
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void setVideoAdListener(C10374t c10374t) {
        C10122vf c10122vf = ((C10120a) this).f45639vf;
        if (c10122vf != null) {
            c10122vf.setVideoAdListener(c10374t);
        }
    }

    @Override // com.byazt.p370fm.AbstractC7819a
    public C7966vf getVideoModel() {
        WeakReference<BannerExpressBackupView> weakReference = this.f45631mj;
        if (weakReference != null && weakReference.get() != null) {
            return this.f45631mj.get().getVideoModel();
        }
        C10122vf c10122vf = ((C10120a) this).f45639vf;
        if (c10122vf != null) {
            return ((BannerExpressVideoView) c10122vf).getVideoModel();
        }
        return null;
    }
}
