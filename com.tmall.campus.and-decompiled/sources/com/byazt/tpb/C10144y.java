package com.byazt.tpb;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import com.byazt.ivl.C8460w;
import com.byazt.p271az.C7073em;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p703uo.DialogC10251w;
import com.byazt.p817zn.C11134ot;
import com.byazt.tpb.AbstractC10133a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.tpb.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10144y extends AbstractC10142vf {

    /* JADX INFO: renamed from: cz */
    public DialogC10251w f45872cz;

    /* JADX INFO: renamed from: jq */
    public String f45873jq;

    public C10144y(Activity activity, C7088k c7088k) {
        super(activity, c7088k);
        this.f45872cz = null;
    }

    @Override // com.byazt.tpb.AbstractC10142vf, com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: a */
    public AbstractC10133a.vf mo49466a(final AbstractC10135fo abstractC10135fo) {
        final DialogC10251w dialogC10251w = new DialogC10251w(this.f45824y);
        this.f45872cz = dialogC10251w;
        m49489vf(dialogC10251w, this.f45865dt);
        this.f45872cz.m50122vf(new DialogC10251w.vf() { // from class: com.byazt.tpb.y.1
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
        this.f45872cz.show();
        return new AbstractC10133a.vf(true, 0, "", this.f45872cz);
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public String mo34073vf() {
        return this.f45873jq;
    }

    /* JADX INFO: renamed from: vf */
    private void m49489vf(DialogC10251w dialogC10251w, boolean z) {
        if (C11134ot.m54447a(this.f45822mj)) {
            int iM28326om = this.f45822mj.m28326om();
            int iM27824vf = C7073em.m27824vf(this.f45822mj);
            if (iM28326om == 0) {
                String str = "试玩时长达标才能领取奖励";
                if (iM27824vf != 1 && !z && !this.f45867t) {
                    str = "试玩后才能领取奖励";
                }
                this.f45873jq = str;
                dialogC10251w.m50117i("tt_retain_gift").m50123vf(m49476y()).m50118t("继续试玩").m50116dt("坚持退出");
                dialogC10251w.m50121vf(C8460w.m38700g(this.f45824y));
                return;
            }
            if (iM28326om != 1) {
                if (iM28326om != 3) {
                    return;
                }
                this.f45873jq = "确定退出吗?";
                Activity activity = this.f45824y;
                if (activity != null) {
                    Intent intent = activity.getIntent();
                    this.f45873jq = String.format("再看%s秒可得奖励", Integer.valueOf(intent != null ? intent.getIntExtra("remainTime", 0) : 0));
                }
                m49488vf(dialogC10251w, m49476y(), "继续观看", "坚持退出");
                dialogC10251w.m50119vf(Color.parseColor("#FC1D56"));
                return;
            }
            boolean zM28860t = C7115tn.m28860t(this.f45822mj);
            if (iM27824vf == 0 && !zM28860t) {
                this.f45873jq = "未满足奖励要求，需要继续浏览";
            } else {
                this.f45873jq = String.format("再看%s秒可得奖励", Integer.valueOf(this.f45868vf));
            }
            if (zM28860t) {
                dialogC10251w.m50114a("确定退出吗?");
                m49488vf(dialogC10251w, m49476y(), "继续观看", "坚持退出");
            } else {
                dialogC10251w.m50117i("tt_reward_coin").m50119vf(Color.parseColor("#FC1D56")).m50123vf(m49476y()).m50118t("继续观看").m50116dt("坚持退出");
                dialogC10251w.m50121vf(C8460w.m38700g(this.f45824y));
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m49488vf(DialogC10251w dialogC10251w, String str, String str2, String str3) {
        dialogC10251w.m50117i("tt_reward_browse_multi_icon").m50123vf(str).m50118t(str2).m50116dt(str3);
        dialogC10251w.m50121vf(C8460w.m38724s(this.f45824y));
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: a */
    public boolean mo34068a() {
        DialogC10251w dialogC10251w = this.f45872cz;
        return dialogC10251w != null && dialogC10251w.isShowing();
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: t */
    public void mo34071t() {
        DialogC10251w dialogC10251w = this.f45872cz;
        if (dialogC10251w != null) {
            dialogC10251w.dismiss();
        }
    }
}
