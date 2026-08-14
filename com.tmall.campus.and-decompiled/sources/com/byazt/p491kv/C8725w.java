package com.byazt.p491kv;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.jbv.C8495dt;
import com.byazt.jbv.C8498vf;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7097mq;
import com.byazt.p271az.C7128yz;
import com.byazt.p364fe.C7762a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.kv.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 306, 80})
public class C8725w {

    /* JADX INFO: renamed from: a */
    public final AbstractC8724vf f38691a;

    /* JADX INFO: renamed from: dt */
    public C7762a f38692dt;

    /* JADX INFO: renamed from: i */
    public Context f38693i;

    /* JADX INFO: renamed from: t */
    public final List<C8498vf> f38694t;

    /* JADX INFO: renamed from: vf */
    public final C7088k f38695vf;

    public C8725w(C7088k c7088k, AbstractC8724vf abstractC8724vf) {
        this.f38695vf = c7088k;
        this.f38691a = abstractC8724vf;
        this.f38694t = new ArrayList();
    }

    public C8725w(C7088k c7088k, AbstractC8724vf abstractC8724vf, C7762a c7762a, Context context) {
        this(c7088k, abstractC8724vf);
        this.f38692dt = c7762a;
        this.f38693i = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m40434vf(ViewGroup viewGroup, View view) {
        List<C7097mq> listM29118dt;
        m40431a(viewGroup, view);
        if (!C7128yz.m29117a(this.f38695vf) || (listM29118dt = C7128yz.m29118dt(this.f38695vf)) == null || listM29118dt.isEmpty()) {
            return;
        }
        for (C7097mq c7097mq : listM29118dt) {
            if (c7097mq != null) {
                C8723t.m40421vf(this.f38695vf, c7097mq);
                C8495dt c8495dt = new C8495dt(this.f38695vf, this.f38691a, c7097mq);
                c8495dt.m38923vf(this.f38692dt);
                c8495dt.m38922vf(this.f38693i);
                c8495dt.m38917a(viewGroup, c7097mq.mo28097dt() == 0 ? viewGroup : view);
                this.f38694t.add(c8495dt);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m40431a(ViewGroup viewGroup, View view) {
        m40432vf(viewGroup);
        if (view instanceof ViewGroup) {
            m40432vf((ViewGroup) view);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m40432vf(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ("effects_tag".equals(childAt.getTag())) {
                viewGroup.removeView(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40433vf() {
        for (C8498vf c8498vf : this.f38694t) {
            if (c8498vf != null) {
                c8498vf.m38923vf((C7762a) null);
                c8498vf.m38922vf((Context) null);
                c8498vf.m38919i();
            }
        }
        this.f38694t.clear();
    }
}
