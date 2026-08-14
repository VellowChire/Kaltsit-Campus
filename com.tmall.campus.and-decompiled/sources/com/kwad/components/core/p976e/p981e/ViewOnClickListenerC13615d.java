package com.kwad.components.core.p976e.p981e;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.TextView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.core.e.e.d */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13615d extends C13613b implements View.OnClickListener {

    /* JADX INFO: renamed from: RN */
    private TextView f58753RN;

    /* JADX INFO: renamed from: RO */
    private TextView f58754RO;

    /* JADX INFO: renamed from: uJ */
    private TextView f58755uJ;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f58755uJ = (TextView) findViewById(C14385R.id.ksad_second_confirm_content_view);
        this.f58753RN = (TextView) findViewById(C14385R.id.ksad_second_confirm_ensure);
        this.f58754RO = (TextView) findViewById(C14385R.id.ksad_second_confirm_cancle);
    }

    @Override // com.kwad.components.core.p976e.p981e.C13613b, com.kwad.sdk.mvp.Presenter
    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        if (this.f58750RM.f58752RL.m63239pQ() == 1) {
            this.f58755uJ.setText("即将打开" + C15132a.m68946ct(this.mAdInfo));
        } else if (this.f58750RM.f58752RL.m63239pQ() == 2) {
            this.f58755uJ.setText("即将打开第三方页面");
        }
        C14445a.m66637a(this, this.f58753RN, this.f58754RO);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f58750RM.f58752RL.m63215ao(true);
        this.f58750RM.f58751RJ.dismiss();
        if (view == this.f58753RN) {
            C13606a.m63178a(this.f58750RM.f58752RL);
            C14552c.m67200t(this.f58750RM.f58752RL.getAdTemplate(), MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT);
        } else if (view == this.f58754RO) {
            C14552c.m67200t(this.f58750RM.f58752RL.getAdTemplate(), MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR);
        }
    }
}
