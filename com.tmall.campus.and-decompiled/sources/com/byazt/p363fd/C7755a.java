package com.byazt.p363fd;

import android.app.Activity;
import com.byazt.ivl.C8460w;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7127yq;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.DialogC10251w;
import com.byazt.tpb.AbstractC10133a;
import com.byazt.tpb.AbstractC10135fo;

/* JADX INFO: renamed from: com.byazt.fd.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1723, 63})
public class C7755a extends AbstractC7758vf {

    /* JADX INFO: renamed from: a */
    public DialogC10251w f33140a;

    public C7755a(Activity activity, C7088k c7088k) {
        super(activity, c7088k);
        this.f33140a = null;
    }

    @Override // com.byazt.p363fd.AbstractC7758vf, com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public AbstractC10133a.vf mo34072vf(final AbstractC10135fo abstractC10135fo) {
        AbstractC10133a.vf vfVarMo34072vf = super.mo34072vf(abstractC10135fo);
        if (vfVarMo34072vf.m49480t()) {
            return vfVarMo34072vf;
        }
        final DialogC10251w dialogC10251w = new DialogC10251w(this.f45824y);
        this.f33140a = dialogC10251w;
        dialogC10251w.m50117i("tt_retain_gift").m50123vf(mo34073vf()).m50118t(C7127yq.m29112vf(this.f45822mj, this.f45825z, this.f45820l)).m50116dt("坚持退出");
        dialogC10251w.m50121vf(C8460w.m38700g(this.f45824y));
        this.f33140a.m50122vf(new DialogC10251w.vf() { // from class: com.byazt.fd.a.1
            @Override // com.byazt.p703uo.DialogC10251w.vf
            /* JADX INFO: renamed from: vf */
            public void mo34075vf() {
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30361vf();
                }
            }

            @Override // com.byazt.p703uo.DialogC10251w.vf
            /* JADX INFO: renamed from: a */
            public void mo34074a() {
                dialogC10251w.dismiss();
                AbstractC10135fo abstractC10135fo2 = abstractC10135fo;
                if (abstractC10135fo2 != null) {
                    abstractC10135fo2.mo30359a();
                }
            }
        });
        this.f33140a.show();
        return new AbstractC10133a.vf(true, 0, "", this.f33140a);
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public String mo34073vf() {
        return "恭喜您已经获得奖励，是否要继续观看视频，再得超值奖励";
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: a */
    public boolean mo34068a() {
        DialogC10251w dialogC10251w = this.f33140a;
        return dialogC10251w != null && dialogC10251w.isShowing();
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: t */
    public void mo34071t() {
        DialogC10251w dialogC10251w = this.f33140a;
        if (dialogC10251w != null) {
            dialogC10251w.dismiss();
        }
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: dt */
    public void mo34069dt() {
        DialogC10251w dialogC10251w = this.f33140a;
        if (dialogC10251w != null) {
            dialogC10251w.m50124vf();
        }
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: i */
    public void mo34070i() {
        DialogC10251w dialogC10251w = this.f33140a;
        if (dialogC10251w != null) {
            dialogC10251w.m50115a();
        }
    }
}
