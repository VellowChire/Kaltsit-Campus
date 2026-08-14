package com.kwad.components.p890ad.reward.p954n;

import android.app.DialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.components.p890ad.reward.DialogFragmentC13294h;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.mxchip.nordicscanner.ScanResult;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.j */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13362j extends AbstractC13356d implements View.OnClickListener {

    /* JADX INFO: renamed from: DT */
    private DialogFragment f57035DT;

    /* JADX INFO: renamed from: DU */
    private TextView f57036DU;

    /* JADX INFO: renamed from: DV */
    private View f57037DV;

    /* JADX INFO: renamed from: DW */
    private View f57038DW;
    private AdTemplate adTemplate;

    /* JADX INFO: renamed from: fM */
    private TextView f57039fM;

    /* JADX INFO: renamed from: kO */
    private TextView f57040kO;

    /* JADX INFO: renamed from: ov */
    private KSCornerImageView f57041ov;

    /* JADX INFO: renamed from: ow */
    private TextView f57042ow;

    /* JADX INFO: renamed from: tI */
    private DialogFragmentC13294h.a f57043tI;

    /* JADX INFO: renamed from: wT */
    private ViewGroup f57044wT;

    /* JADX INFO: renamed from: zK */
    private View f57045zK;

    public ViewOnClickListenerC13362j(DialogFragment dialogFragment, AdTemplate adTemplate, LayoutInflater layoutInflater, ViewGroup viewGroup, DialogFragmentC13294h.a aVar) {
        this.f57035DT = dialogFragment;
        this.adTemplate = adTemplate;
        this.f57043tI = aVar;
        this.f57044wT = (ViewGroup) layoutInflater.inflate(C14385R.layout.ksad_reward_jinniu_dialog, viewGroup, false);
        initView();
    }

    private void initView() {
        this.f57041ov = (KSCornerImageView) this.f57044wT.findViewById(C14385R.id.ksad_reward_jinniu_dialog_icon);
        this.f57040kO = (TextView) this.f57044wT.findViewById(C14385R.id.ksad_reward_jinniu_dialog_title);
        this.f57039fM = (TextView) this.f57044wT.findViewById(C14385R.id.ksad_reward_jinniu_dialog_desc);
        this.f57036DU = (TextView) this.f57044wT.findViewById(C14385R.id.ksad_reward_jinniu_dialog_play_time_tips);
        this.f57042ow = (TextView) this.f57044wT.findViewById(C14385R.id.ksad_reward_jinniu_dialog_detail);
        this.f57045zK = this.f57044wT.findViewById(C14385R.id.ksad_reward_jinniu_dialog_btn_close);
        this.f57037DV = this.f57044wT.findViewById(C14385R.id.ksad_reward_jinniu_dialog_btn_deny);
        this.f57038DW = this.f57044wT.findViewById(C14385R.id.ksad_reward_jinniu_dialog_btn_continue);
        this.f57045zK.setOnClickListener(this);
        this.f57037DV.setOnClickListener(this);
        this.f57038DW.setOnClickListener(this);
        this.f57041ov.setOnClickListener(this);
        this.f57040kO.setOnClickListener(this);
        this.f57039fM.setOnClickListener(this);
        this.f57042ow.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m61463a(DialogFragmentC13294h.c cVar) {
        KSImageLoader.loadAppIcon(this.f57041ov, cVar.m61149hA(), this.adTemplate, 4);
        this.f57040kO.setText(cVar.getTitle());
        this.f57039fM.setText(cVar.m61150hB());
        this.f57036DU.setText(cVar.m61152hD());
        if (C15132a.m68914cN(this.adTemplate)) {
            this.f57042ow.setText(String.format("%s >", C15132a.m68801aK(C15136e.m69168eO(this.adTemplate))));
        }
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: ib */
    public final ViewGroup mo60933ib() {
        return this.f57044wT;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogFragmentC13294h.a aVar;
        if (view.equals(this.f57045zK)) {
            this.f57035DT.dismiss();
            DialogFragmentC13294h.a aVar2 = this.f57043tI;
            if (aVar2 != null) {
                aVar2.mo61137hv();
                return;
            }
            return;
        }
        if (view.equals(this.f57037DV)) {
            this.f57035DT.dismiss();
            DialogFragmentC13294h.a aVar3 = this.f57043tI;
            if (aVar3 != null) {
                aVar3.mo61135H(false);
                return;
            }
            return;
        }
        if (view.equals(this.f57038DW)) {
            this.f57035DT.dismiss();
            DialogFragmentC13294h.a aVar4 = this.f57043tI;
            if (aVar4 != null) {
                aVar4.mo61137hv();
                return;
            }
            return;
        }
        if (view.equals(this.f57041ov)) {
            DialogFragmentC13294h.a aVar5 = this.f57043tI;
            if (aVar5 != null) {
                aVar5.mo61133h(ScanResult.TX_POWER_NOT_PRESENT, 2);
                return;
            }
            return;
        }
        if (view.equals(this.f57040kO)) {
            DialogFragmentC13294h.a aVar6 = this.f57043tI;
            if (aVar6 != null) {
                aVar6.mo61133h(128, 2);
                return;
            }
            return;
        }
        if (view.equals(this.f57039fM)) {
            DialogFragmentC13294h.a aVar7 = this.f57043tI;
            if (aVar7 != null) {
                aVar7.mo61133h(129, 2);
                return;
            }
            return;
        }
        if (!view.equals(this.f57042ow) || (aVar = this.f57043tI) == null) {
            return;
        }
        aVar.mo61133h(131, 2);
    }
}
