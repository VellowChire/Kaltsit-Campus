package com.byazt.tpb;

import android.app.Activity;
import com.byazt.ivl.C8460w;
import com.byazt.p271az.C7088k;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.DialogC10251w;
import com.byazt.tpb.AbstractC10133a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.tpb.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 15})
public class C10141t extends AbstractC10142vf {

    /* JADX INFO: renamed from: cz */
    public DialogC10251w f45860cz;

    public C10141t(Activity activity, C7088k c7088k) {
        super(activity, c7088k);
        this.f45860cz = null;
    }

    @Override // com.byazt.tpb.AbstractC10142vf, com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: a */
    public AbstractC10133a.vf mo49466a(final AbstractC10135fo abstractC10135fo) {
        AbstractC10133a.vf vfVarMo49466a = super.mo49466a(abstractC10135fo);
        if (vfVarMo49466a.m49480t()) {
            return vfVarMo49466a;
        }
        final DialogC10251w dialogC10251w = new DialogC10251w(this.f45824y);
        this.f45860cz = dialogC10251w;
        dialogC10251w.m50117i("tt_retain_gift").m50123vf(m49476y()).m50118t("继续观看").m50116dt("坚持退出");
        this.f45860cz.m50121vf(C8460w.m38700g(this.f45824y));
        this.f45860cz.m50122vf(new DialogC10251w.vf() { // from class: com.byazt.tpb.t.1
            @Override // com.byazt.p703uo.DialogC10251w.vf
            /* JADX INFO: renamed from: vf */
            public void mo34075vf() {
                dialogC10251w.dismiss();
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
        this.f45860cz.show();
        return new AbstractC10133a.vf(true, 0, "", this.f45860cz);
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public String mo34073vf() {
        if (this.f45868vf > 0 && this.f45866i) {
            return "再看" + this.f45868vf + "s，并点击一下广告可领取奖励";
        }
        if (this.f45866i) {
            return "忘记点击广告领取奖励啦～";
        }
        return "再看" + this.f45868vf + "s可领取奖励";
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: a */
    public boolean mo34068a() {
        DialogC10251w dialogC10251w = this.f45860cz;
        return dialogC10251w != null && dialogC10251w.isShowing();
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: t */
    public void mo34071t() {
        DialogC10251w dialogC10251w = this.f45860cz;
        if (dialogC10251w != null) {
            dialogC10251w.dismiss();
        }
    }
}
