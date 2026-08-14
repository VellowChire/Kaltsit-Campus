package com.byazt.p370fm;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7076fo;
import com.byazt.p271az.C7077g;
import com.byazt.p271az.C7088k;
import com.byazt.p419hr.C8154vf;
import com.byazt.p575oy.C9420y;
import com.byazt.p582pf.C9455vf;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p759wz.C10635y;
import com.byazt.p817zn.C11112ab;
import com.byazt.sto.C10012vf;

/* JADX INFO: renamed from: com.byazt.fm.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, 73})
public class C7828i extends C10012vf {

    /* JADX INFO: renamed from: fo */
    public C7072e f33481fo;

    /* JADX INFO: renamed from: h */
    public int f33482h;

    /* JADX INFO: renamed from: ju */
    public int f33483ju;

    /* JADX INFO: renamed from: l */
    public int f33484l;

    /* JADX INFO: renamed from: z */
    public boolean f33485z;

    public C7828i(Context context, C7088k c7088k, String str, int i) {
        super(context, c7088k, str, i);
        this.f33484l = 0;
        this.f33483ju = -1;
        this.f33482h = -1;
        this.f33485z = true;
        if (c7088k == null) {
            return;
        }
        C9455vf.m45130vf().m45131vf(c7088k.hashCode() + c7088k.mo28151cp()).put("is_express_ad", Boolean.TRUE);
    }

    @Override // com.byazt.sto.AbstractViewOnClickListenerC10009dt
    /* JADX INFO: renamed from: t */
    public void mo34529t() {
        this.f33483ju = 1;
        this.f33485z = false;
    }

    @Override // com.byazt.sto.AbstractViewOnClickListenerC10009dt
    /* JADX INFO: renamed from: dt */
    public void mo34527dt() {
        this.f33482h = 1;
        this.f33485z = false;
    }

    @Override // com.byazt.sto.C10008a, com.byazt.sto.AbstractViewOnClickListenerC10009dt
    /* JADX INFO: renamed from: vf */
    public void mo30494vf(View view, C7076fo c7076fo) {
        C8154vf c8154vf = (C8154vf) m48344vf(C8154vf.class);
        c8154vf.m36850vf(m34530vf(c8154vf.m36848t(), c7076fo == null ? (byte) 0 : c7076fo.m27852a()));
        super.mo30494vf(view, c7076fo);
    }

    @Override // com.byazt.sto.AbstractViewOnClickListenerC10009dt
    /* JADX INFO: renamed from: i */
    public void mo34528i(int i) {
        this.f33484l = i;
    }

    /* JADX INFO: renamed from: vf */
    public C7077g m34530vf(String str, byte b) {
        int i;
        int i2;
        String str2;
        String str3;
        String str4;
        String str5;
        int iM54256t;
        int iM54256t2;
        View viewM27868fo = this.f45086mj.m27868fo();
        int[] iArrM54287vf = C11112ab.m54287vf(viewM27868fo);
        if (iArrM54287vf == null || iArrM54287vf.length != 2) {
            i = 0;
            i2 = 0;
        } else {
            i = iArrM54287vf[0];
            i2 = iArrM54287vf[1];
            if (this.f33484l == 0 && this.f33485z) {
                this.f45086mj.m27889vf((C11112ab.m54256t(this.f45087w, r8.m27862cz()) + i) - 0.5f);
                this.f45086mj.m27854a((C11112ab.m54256t(this.f45087w, r8.m27873jq()) + i2) - 0.5f);
                this.f45086mj.m27883t((C11112ab.m54256t(this.f45087w, r8.m27887tn()) + i) - 0.5f);
                this.f45086mj.m27863dt((C11112ab.m54256t(this.f45087w, r8.m27860c()) + i2) - 0.5f);
            }
        }
        int[] iArrM54287vf2 = {-1, -1};
        int[] iArrM54260t = new int[2];
        C7072e c7072e = this.f33481fo;
        if (c7072e != null && this.f33485z) {
            this.f45086mj.m27891vf(c7072e.f28933i);
            this.f45086mj.m27856a(this.f33481fo.f28943w);
            if (this.f33484l == 0) {
                iArrM54287vf2[0] = C11112ab.m54256t(this.f45087w, this.f33481fo.f28938mj) + i;
                iArrM54287vf2[1] = C11112ab.m54256t(this.f45087w, this.f33481fo.f28944y) + i2;
                iM54256t2 = C11112ab.m54256t(this.f45087w, this.f33481fo.f28931g);
                iM54256t = C11112ab.m54256t(this.f45087w, this.f33481fo.f28930fo);
            } else {
                C7072e c7072e2 = this.f33481fo;
                iArrM54287vf2[0] = c7072e2.f28938mj;
                iArrM54287vf2[1] = c7072e2.f28944y;
                int i3 = c7072e2.f28931g;
                iM54256t = c7072e2.f28930fo;
                iM54256t2 = i3;
            }
            str3 = TextUtils.isEmpty(str) ? this.f33481fo.f28945z : str;
            C7072e c7072e3 = this.f33481fo;
            str2 = c7072e3.f28936l;
            str5 = c7072e3.f28935ju;
            str4 = c7072e3.f28932h;
            iArrM54260t[0] = iM54256t2;
            iArrM54260t[1] = iM54256t;
            View viewM27869g = this.f45086mj.m27869g();
            if (iM54256t2 == 0 && iM54256t == 0 && viewM27869g != null) {
                iArrM54287vf2 = C11112ab.m54287vf(viewM27869g);
                iArrM54260t = C11112ab.m54260t(viewM27869g);
            }
        } else {
            str2 = "";
            str3 = str;
            str4 = "";
            str5 = str4;
        }
        this.f33484l = 0;
        return new C7077g.vf().m27957w(this.f45086mj.m27862cz()).m27940i(this.f45086mj.m27873jq()).m27935dt(this.f45086mj.m27887tn()).m27944t(this.f45086mj.m27860c()).m27932a(this.f45086mj.m27876lg()).m27951vf(this.f45086mj.m27881qa()).m27934a(iArrM54287vf).m27955vf(iArrM54287vf2).m27947t(C11112ab.m54260t(viewM27868fo)).m27938dt(iArrM54260t).m27936dt(this.f45086mj.m27871i()).m27941i(this.f45086mj.m27897w()).m27958w(this.f45086mj.m27877mj()).m27945t(C9420y.m44864qa().m44872a() ? 1 : 2).m27952vf(this.f45086mj.m27874ju()).m27953vf(str3).m27933a(str5).m27946t(str2).m27937dt(str4).m27949vf(C11112ab.m54288w(this.f45087w)).m27931a(((InterfaceC9811ju) C9619dt.getService("device_info_new")).getDisplayDpi()).m27943mj(this.f33483ju).m27959y(this.f33482h).m27930a(C11112ab.m54251mj(this.f45087w)).m27942i(this.f45086mj.m27879ot()).m27939g(this.f45086mj.m27861cp()).m27929a(b).m27948vf(this.f45086mj.m27882t()).m27950vf(C10635y.m51835a(this.f45079vf)).m27956vf();
    }

    @Override // com.byazt.sto.AbstractViewOnClickListenerC10009dt
    /* JADX INFO: renamed from: vf */
    public void mo34531vf(C7072e c7072e) {
        this.f33481fo = c7072e;
    }
}
