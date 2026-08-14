package com.byazt.p749wp;

import android.content.Context;
import android.view.ViewGroup;
import com.byazt.p271az.C7088k;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p716vd.InterfaceC10317a;

/* JADX INFO: renamed from: com.byazt.wp.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 82, 15})
public class C10496t extends C10493dt {
    public C10496t(Context context, ViewGroup viewGroup, C7088k c7088k, String str, boolean z, boolean z2, boolean z3) {
        super(context, viewGroup, c7088k, str, z, z2, z3);
    }

    @Override // com.byazt.p749wp.C10493dt
    /* JADX INFO: renamed from: vf */
    public void mo51307vf(int i, int i2) {
        super.mo51307vf(i, i2);
        C10498w c10498w = this.f32604i;
        if (c10498w == null || i <= 0 || i2 <= 0) {
            return;
        }
        c10498w.m51388t(i, i2);
        this.f32604i.m51392vf(i, i2);
        m51296a(-1, -1);
    }

    @Override // com.byazt.p749wp.C10493dt
    /* JADX INFO: renamed from: p */
    public InterfaceC10317a mo51305p() {
        C10498w c10498w = this.f32604i;
        if (c10498w != null) {
            return c10498w.m51378cz();
        }
        return null;
    }
}
