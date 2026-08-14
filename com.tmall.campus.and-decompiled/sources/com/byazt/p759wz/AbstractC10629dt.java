package com.byazt.p759wz;

import android.app.Activity;
import android.content.Context;
import com.byazt.p271az.C7088k;
import com.byazt.p386gf.C7966vf;
import com.byazt.p521mh.InterfaceC8941t;
import com.byazt.p575oy.C9412s;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11124i;
import com.byazt.p817zn.C11136po;
import com.bytedance.sdk.openadsdk.core.activity.base.TTNativePageActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.wz.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 708, 71})
public abstract class AbstractC10629dt implements InterfaceC8941t {

    /* JADX INFO: renamed from: td */
    public WeakReference<C7966vf.vf> f48341td;

    /* JADX INFO: renamed from: ww */
    public boolean f48342ww = true;

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41816vf(Activity activity, boolean z) {
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41822vf(boolean z) {
        this.f48342ww = z;
    }

    @Override // com.byazt.p521mh.InterfaceC8941t
    /* JADX INFO: renamed from: vf */
    public void mo41818vf(C7966vf.vf vfVar) {
        this.f48341td = new WeakReference<>(vfVar);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m51742vf(Context context, C7088k c7088k, String str) {
        if (!this.f48342ww || !C11124i.m54387vf(c7088k) || !C9412s.m44722vf(context, c7088k, C11136po.m54487dt(str), str, m51740y())) {
            return false;
        }
        TTNativePageActivity.m55522vf(this);
        return true;
    }

    /* JADX INFO: renamed from: y */
    private String m51740y() {
        C7966vf.vf vfVar;
        C7966vf videoModel;
        WeakReference<C7966vf.vf> weakReference = this.f48341td;
        if (weakReference == null || (vfVar = weakReference.get()) == null || (videoModel = vfVar.getVideoModel()) == null) {
            return null;
        }
        return videoModel.m35517vf().toString();
    }

    /* JADX INFO: renamed from: c */
    public int m51741c() {
        return hashCode();
    }
}
