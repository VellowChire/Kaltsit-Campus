package com.kwad.components.p890ad.interstitial.p929h;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.asm.Opcodes;
import com.kwad.components.core.proxy.AbstractDialogFragmentC13920j;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.components.p890ad.interstitial.p926f.C13197c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.mxchip.nordicscanner.ScanResult;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.h.b */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13205b extends AbstractDialogFragmentC13920j implements View.OnClickListener {

    /* JADX INFO: renamed from: oz */
    private static boolean f56106oz;

    /* JADX INFO: renamed from: fM */
    private TextView f56107fM;

    /* JADX INFO: renamed from: kO */
    private TextView f56108kO;
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: mN */
    private C13197c f56109mN;

    /* JADX INFO: renamed from: ov */
    private KSCornerImageView f56110ov;

    /* JADX INFO: renamed from: ow */
    private TextView f56111ow;

    /* JADX INFO: renamed from: ox */
    private TextView f56112ox;

    /* JADX INFO: renamed from: oy */
    private TextView f56113oy;

    /* JADX INFO: renamed from: f */
    public static void m60447f(C13197c c13197c) {
        if (f56106oz) {
            return;
        }
        f56106oz = true;
        ViewOnClickListenerC13205b viewOnClickListenerC13205b = new ViewOnClickListenerC13205b();
        Bundle bundle = new Bundle();
        bundle.putString("KEY_TEMPLATE", c13197c.mAdTemplate.toJson().toString());
        viewOnClickListenerC13205b.setArguments(bundle);
        viewOnClickListenerC13205b.m60448g(c13197c);
        viewOnClickListenerC13205b.show(c13197c.f56005lx.getOwnerActivity().getFragmentManager(), "interstitialCloseDialog");
    }

    @Override // com.kwad.components.core.proxy.AbstractDialogFragmentC13920j
    /* JADX INFO: renamed from: a */
    public final View mo60450a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        String string = getArguments().getString("KEY_TEMPLATE");
        try {
            AdTemplate adTemplate = new AdTemplate();
            this.mAdTemplate = adTemplate;
            adTemplate.parseJson(new JSONObject(string));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        View viewInflate = layoutInflater.inflate(C14385R.layout.ksad_interstitial_exit_intercept_dialog, viewGroup);
        m60449i(viewInflate);
        initData();
        return viewInflate;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Window window = getDialog().getWindow();
        if (window == null) {
            return;
        }
        getDialog().setCanceledOnTouchOutside(false);
        window.setLayout(-1, -1);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setCancelable(false);
        C13197c c13197c = this.f56109mN;
        if (c13197c != null) {
            C14552c.m67171d(c13197c.mAdTemplate, new JSONObject(), new C14554b().m67229ee(Opcodes.FCMPL).m67236ej(9));
        }
    }

    /* JADX INFO: renamed from: i */
    private void m60449i(View view) {
        this.f56110ov = (KSCornerImageView) view.findViewById(C14385R.id.ksad_interstitial_intercept_app_icon);
        this.f56108kO = (TextView) view.findViewById(C14385R.id.ksad_interstitial_intercept_app_title);
        this.f56107fM = (TextView) view.findViewById(C14385R.id.ksad_interstitial_intercept_dialog_desc);
        this.f56111ow = (TextView) view.findViewById(C14385R.id.ksad_interstitial_intercept_dialog_detail);
        this.f56112ox = (TextView) view.findViewById(C14385R.id.ksad_interstitial_intercept_dialog_btn_continue);
        TextView textView = (TextView) view.findViewById(C14385R.id.ksad_interstitial_intercept_dialog_btn_deny);
        this.f56113oy = textView;
        C14445a.m66637a(this, this.f56110ov, this.f56108kO, this.f56107fM, this.f56111ow, this.f56112ox, textView);
    }

    private void initData() {
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        KSImageLoader.loadAppIcon(this.f56110ov, C15132a.m68948cv(adInfoM69168eO), this.mAdTemplate, 12);
        this.f56108kO.setText(C15132a.m68945cs(adInfoM69168eO));
        this.f56107fM.setText(C15132a.m68791aA(adInfoM69168eO));
        if (C15132a.m68914cN(this.mAdTemplate)) {
            this.f56111ow.setText(C15132a.m68801aK(adInfoM69168eO));
        }
    }

    /* JADX INFO: renamed from: g */
    private void m60448g(C13197c c13197c) {
        this.f56109mN = c13197c;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f56109mN != null) {
            if (view.equals(this.f56110ov)) {
                C13197c c13197c = this.f56109mN;
                c13197c.m60334a(c13197c.f56005lx.getContext(), ScanResult.TX_POWER_NOT_PRESENT, 2, 9);
            } else if (view.equals(this.f56108kO)) {
                C13197c c13197c2 = this.f56109mN;
                c13197c2.m60334a(c13197c2.f56005lx.getContext(), 128, 2, 9);
            } else if (view.equals(this.f56107fM)) {
                C13197c c13197c3 = this.f56109mN;
                c13197c3.m60334a(c13197c3.f56005lx.getContext(), 129, 2, 9);
            } else if (view.equals(this.f56111ow)) {
                C13197c c13197c4 = this.f56109mN;
                c13197c4.m60334a(c13197c4.f56005lx.getContext(), 131, 2, 9);
            } else if (view.equals(this.f56112ox)) {
                C14552c.m67150c(this.f56109mN.mAdTemplate, (JSONObject) null, new C14554b().m67236ej(9));
            } else if (view.equals(this.f56113oy)) {
                C13197c c13197c5 = this.f56109mN;
                c13197c5.m60339a(false, -1, c13197c5.f55999cB);
                this.f56109mN.f56005lx.dismiss();
                C14552c.m67173e(this.f56109mN.mAdTemplate, null, new C14554b().m67229ee(151).m67236ej(9));
            }
        }
        dismiss();
        f56106oz = false;
    }
}
