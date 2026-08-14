package com.byazt.p738we;

import android.text.TextUtils;
import com.byazt.p291bw.C7303vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p551nt.C9244td;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p709ux.AbstractC10288t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.dinamicx.DXError;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.we.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 692, 88})
public class C10421fo extends C10419a {

    /* JADX INFO: renamed from: dt */
    public final C10127a f47433dt;

    /* JADX INFO: renamed from: i */
    public final C9709a f47434i;

    /* JADX INFO: renamed from: mj */
    public final HashSet<String> f47435mj = new HashSet<>();

    /* JADX INFO: renamed from: w */
    public final List<C9711fo> f47436w;

    public C10421fo(C10127a c10127a, C9709a c9709a, List<C9711fo> list) {
        this.f47433dt = c10127a;
        this.f47434i = c9709a;
        this.f47436w = list;
    }

    @Override // com.byazt.p738we.C10419a
    /* JADX INFO: renamed from: a */
    public boolean mo50906a(C9711fo c9711fo, int i) {
        C9711fo c9711foM50919w;
        if (i == 1) {
            C9711fo c9711foM50919w2 = m50919w();
            if (c9711foM50919w2 != null && c9711fo != null && TextUtils.equals(c9711foM50919w2.m46698jq(), c9711fo.m46698jq())) {
                m50909t();
                return true;
            }
        } else if (i == 2) {
            if (c9711fo != null) {
                this.f47435mj.add(c9711fo.m46698jq());
                CopyOnWriteArrayList<AbstractC10288t> copyOnWriteArrayListM49371l = this.f47433dt.m49371l();
                AbstractC10288t abstractC10288t = (copyOnWriteArrayListM49371l == null || copyOnWriteArrayListM49371l.size() <= 0) ? null : copyOnWriteArrayListM49371l.get(0);
                if (abstractC10288t != null && (c9711foM50919w = m50919w()) != null && TextUtils.equals(c9711foM50919w.m46698jq(), abstractC10288t.getAdNetworkSlotId())) {
                    m50909t();
                    return true;
                }
            }
            if (this.f47406a.m49436y()) {
                C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47434i) + "全部广告完成响应...");
                if (C9244td.m43603vf(this.f47433dt.m49371l())) {
                    m50912vf(new C7303vf(DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION, C7303vf.m30599vf(DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION)));
                }
                return true;
            }
        } else if (this.f47406a.m49420i()) {
            C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(this.f47434i) + "触发总超时或全部代码位响应结束.....totalTimeout：" + this.f47406a.m49420i() + "  allWtfFinish:" + this.f47406a.m49436y());
            if (!C9244td.m43603vf(this.f47433dt.m49371l())) {
                m50909t();
            } else {
                m50912vf(new C7303vf(10003, C7303vf.m30599vf(10003)));
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    private C9711fo m50919w() {
        List<C9711fo> list = this.f47436w;
        if (list == null) {
            return null;
        }
        for (C9711fo c9711fo : list) {
            if (c9711fo != null) {
                if (!this.f47435mj.contains(c9711fo.m46698jq())) {
                    return c9711fo;
                }
            }
        }
        return null;
    }
}
