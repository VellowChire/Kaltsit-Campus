package com.kwad.components.p890ad.reward.p954n;

import android.app.DialogFragment;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.p890ad.reward.DialogFragmentC13294h;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.m */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13365m extends AbstractC13356d implements View.OnClickListener {

    /* JADX INFO: renamed from: DT */
    private DialogFragment f57072DT;

    /* JADX INFO: renamed from: DW */
    private View f57073DW;

    /* JADX INFO: renamed from: Ej */
    private ViewGroup f57074Ej;

    /* JADX INFO: renamed from: Ek */
    private View f57075Ek;

    /* JADX INFO: renamed from: El */
    private TextView f57076El;

    /* JADX INFO: renamed from: Em */
    private TextView f57077Em;

    /* JADX INFO: renamed from: En */
    private TextView f57078En;

    /* JADX INFO: renamed from: Eo */
    private View f57079Eo;

    /* JADX INFO: renamed from: iF */
    private ImageView f57080iF;

    /* JADX INFO: renamed from: kO */
    private TextView f57081kO;

    /* JADX INFO: renamed from: tI */
    private DialogFragmentC13294h.a f57082tI;

    public ViewOnClickListenerC13365m(DialogFragment dialogFragment, AdTemplate adTemplate, LayoutInflater layoutInflater, ViewGroup viewGroup, DialogFragmentC13294h.a aVar) {
        this.f57072DT = dialogFragment;
        this.f57082tI = aVar;
        if (C15132a.m68925cY(C15136e.m69168eO(adTemplate))) {
            this.f57074Ej = (ViewGroup) layoutInflater.inflate(C14385R.layout.ksad_live_origin_dialog, viewGroup, false);
            m61479t(true);
        } else {
            this.f57074Ej = (ViewGroup) layoutInflater.inflate(C14385R.layout.ksad_live_subscribe_dialog, viewGroup, false);
            m61479t(false);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m61479t(boolean z) {
        this.f57075Ek = this.f57074Ej.findViewById(C14385R.id.ksad_live_subscribe_dialog_btn_close);
        this.f57081kO = (TextView) this.f57074Ej.findViewById(C14385R.id.ksad_live_subscribe_dialog_title);
        this.f57080iF = (ImageView) this.f57074Ej.findViewById(C14385R.id.ksad_live_subscribe_dialog_icon);
        this.f57077Em = (TextView) this.f57074Ej.findViewById(C14385R.id.ksad_live_subscribe_dialog_content_txt);
        this.f57076El = (TextView) this.f57074Ej.findViewById(C14385R.id.ksad_live_subscribe_dialog_content);
        this.f57073DW = this.f57074Ej.findViewById(C14385R.id.ksad_live_subscribe_dialog_btn_continue);
        this.f57079Eo = this.f57074Ej.findViewById(C14385R.id.ksad_live_subscribe_dialog_btn_deny);
        this.f57078En = (TextView) this.f57074Ej.findViewById(C14385R.id.ksad_live_subscribe_dialog_vide_detail);
        if (z) {
            this.f57075Ek.setVisibility(8);
        }
        this.f57075Ek.setOnClickListener(this);
        this.f57073DW.setOnClickListener(this);
        this.f57079Eo.setOnClickListener(this);
        this.f57078En.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m61480a(DialogFragmentC13294h.c cVar) {
        KSImageLoader.loadCircleIcon(this.f57080iF, cVar.m61149hA(), this.f57074Ej.getContext().getResources().getDrawable(C14385R.drawable.ksad_ic_default_user_avatar));
        String title = cVar.getTitle();
        if (this.f57081kO != null && title != null) {
            SpannableString spannableString = new SpannableString(title);
            int color = mo60933ib().getResources().getColor(C14385R.color.ksad_reward_main_color);
            spannableString.setSpan(new ForegroundColorSpan(color), 2, 4, 18);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(color);
            int length = title.length();
            spannableString.setSpan(foregroundColorSpan, length - 2, length, 18);
            this.f57081kO.setText(spannableString);
        }
        this.f57076El.setText(cVar.m61150hB());
        this.f57077Em.setText(cVar.m61151hC());
        this.f57078En.setText(String.format("%s", cVar.f56732tR));
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: ib */
    public final ViewGroup mo60933ib() {
        return this.f57074Ej;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogFragmentC13294h.a aVar;
        if (view.equals(this.f57075Ek)) {
            this.f57072DT.dismiss();
            DialogFragmentC13294h.a aVar2 = this.f57082tI;
            if (aVar2 != null) {
                aVar2.mo61137hv();
                return;
            }
            return;
        }
        if (view.equals(this.f57073DW)) {
            this.f57072DT.dismiss();
            DialogFragmentC13294h.a aVar3 = this.f57082tI;
            if (aVar3 != null) {
                aVar3.mo61137hv();
                return;
            }
            return;
        }
        if (view.equals(this.f57079Eo)) {
            this.f57072DT.dismiss();
            DialogFragmentC13294h.a aVar4 = this.f57082tI;
            if (aVar4 != null) {
                aVar4.mo61135H(false);
                return;
            }
            return;
        }
        if (!view.equals(this.f57078En) || (aVar = this.f57082tI) == null) {
            return;
        }
        aVar.mo61133h(131, 2);
    }
}
