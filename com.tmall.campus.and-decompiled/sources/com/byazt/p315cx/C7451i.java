package com.byazt.p315cx;

import android.content.Context;
import androidx.annotation.NonNull;
import com.byazt.p264aq.C7036t;
import com.byazt.p291bw.C7303vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p551nt.C9236mg;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.p738we.C10419a;
import com.byazt.p738we.C10421fo;
import com.byazt.p738we.C10422g;
import com.byazt.p738we.C10426mj;
import com.byazt.p822zs.C11182dt;
import com.byazt.p822zs.InterfaceC11185t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.dinamicx.DXError;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.cx.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 217, 73})
public class C7451i extends AbstractC7447a implements InterfaceC11185t {

    /* JADX INFO: renamed from: a */
    public C11182dt.t f31401a;

    /* JADX INFO: renamed from: qa */
    public List<C9711fo> f31402qa;

    /* JADX INFO: renamed from: vf */
    public final int f31403vf;

    public C7451i(Context context, int i) {
        super(context);
        this.f31403vf = i;
    }

    @Override // com.byazt.p822zs.InterfaceC11185t
    /* JADX INFO: renamed from: vf */
    public void mo31474vf(C10105a c10105a, AbstractC10288t abstractC10288t, C11182dt.t tVar) {
        this.f31401a = tVar;
        m31407vf(c10105a);
        this.f31353t.m49351a(true);
        this.f31353t.m49367i(true);
        this.f31353t.m49378p().mo49227vf(c10105a.mo49223vf());
        C9709a c9709aM31473vf = m31473vf(this.f31352mj, abstractC10288t);
        this.f31352mj = c9709aM31473vf;
        this.f31353t.m49399vf(c9709aM31473vf);
        this.f31355w.mo49193i(1);
        C9709a c9709aM27070vf = C7036t.m27070vf(this.f31355w, this.f31352mj);
        if (c9709aM27070vf != null) {
            this.f31352mj = c9709aM27070vf;
            this.f31353t.m49399vf(c9709aM27070vf);
        }
        C9709a c9709a = this.f31352mj;
        if (c9709a == null) {
            C8651a.m40009vf(MediationConstant.TAG, "--==-- 预缓存补充请求未发起，mRitConfig为null");
            C11182dt.t tVar2 = this.f31401a;
            if (tVar2 != null) {
                tVar2.mo50943vf(this.f31348i, false, 0, null);
                return;
            }
            return;
        }
        List<C9711fo> listM46663yq = c9709a.m46663yq();
        if (listM46663yq == null || listM46663yq.size() <= 0) {
            C8651a.m40009vf(MediationConstant.TAG, "--==-- 预缓存补充请求未发起，过滤后的waterfall为空");
            C11182dt.t tVar3 = this.f31401a;
            if (tVar3 != null) {
                tVar3.mo50943vf(this.f31348i, false, 0, null);
                return;
            }
            return;
        }
        this.f31352mj.m46622mj((long) (r6.m46618m() * this.f31352mj.m46654w()));
        this.f31352mj.m46657w((long) (r6.m46593f() * this.f31352mj.m46602i()));
        this.f31352mj.m46576a(false);
        this.f31352mj.m46653vf(false);
        List<C9711fo> listM46663yq2 = this.f31352mj.m46663yq();
        this.f31402qa = listM46663yq2;
        C9236mg.m43545vf(listM46663yq2, this.f31351lg);
        if (C8651a.m40002a()) {
            C8651a.m40009vf(MediationConstant.TAG, "--==-- 预缓存补充请求，过滤后的waterfall：");
            for (C9711fo c9711fo : this.f31402qa) {
                C8651a.m40009vf(MediationConstant.TAG, C8652dt.m40014vf(this.f31348i) + "waterfall: " + c9711fo.m46702lg() + "adnSlotId: " + c9711fo.m46698jq() + ", loadSort: " + c9711fo.m46732ww() + ", showSort: " + c9711fo.m46719td() + ", eCpm: " + c9711fo.m46684e());
            }
        }
        mo31396g();
    }

    @Override // com.byazt.p315cx.AbstractC7447a
    /* JADX INFO: renamed from: g */
    public C10426mj mo31396g() {
        ArrayList arrayList = new ArrayList();
        int i = this.f31403vf;
        if (i == 3) {
            arrayList.add(new C10422g());
        } else if (i == 4) {
            arrayList.add(new C10421fo(this.f31353t, this.f31352mj, this.f31402qa));
        } else {
            arrayList.add(new C10419a());
        }
        C10426mj c10426mj = new C10426mj(arrayList);
        c10426mj.mo50935vf(this.f31353t);
        return c10426mj;
    }

    /* JADX INFO: renamed from: vf */
    private C9709a m31473vf(C9709a c9709a, AbstractC10288t abstractC10288t) {
        if (c9709a == null || abstractC10288t == null) {
            return null;
        }
        double cpm = abstractC10288t.getCpm();
        C8651a.m40000a("TMe", "筛选预缓存 ecpm ".concat(String.valueOf(cpm)));
        C9709a c9709aClone = c9709a.clone();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (C9711fo c9711fo : c9709aClone.m46663yq()) {
            if (c9711fo != null && c9711fo.m46677ab() && c9711fo.m46684e() > cpm) {
                copyOnWriteArrayList.add(c9711fo);
            }
        }
        if (c9709aClone.m46601h()) {
            c9709aClone.m46575a(copyOnWriteArrayList);
        } else {
            c9709aClone.m46651vf(copyOnWriteArrayList);
        }
        return c9709aClone;
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: mj */
    public void mo31402mj() {
        super.mo31402mj();
        C11182dt.t tVar = this.f31401a;
        if (tVar != null) {
            C9709a c9709a = this.f31352mj;
            tVar.mo50943vf(c9709a != null ? c9709a.m46629po() : "", true, 0, this.f31353t.m49371l());
        }
    }

    @Override // com.byazt.p315cx.AbstractC7447a, com.byazt.p811zh.InterfaceC11068vf
    /* JADX INFO: renamed from: a */
    public void mo31390a(@NonNull C7303vf c7303vf) {
        super.mo31390a(c7303vf);
        C11182dt.t tVar = this.f31401a;
        if (tVar != null) {
            int i = DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION;
            if (c7303vf != null && c7303vf.f30746vf == 10003) {
                i = 10003;
            }
            C9709a c9709a = this.f31352mj;
            tVar.mo50943vf(c9709a != null ? c9709a.m46629po() : "", false, i, null);
        }
    }
}
