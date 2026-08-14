package com.kwad.components.p890ad.splashscreen.presenter.endcard;

import android.content.Context;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15558am;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.endcard.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13521g {

    /* JADX INFO: renamed from: Kg */
    private float f57990Kg;
    private Context mContext;

    public C13521g(Context context, float f) {
        this.mContext = context;
        this.f57990Kg = f;
    }

    /* JADX INFO: renamed from: np */
    public final C15558am m62497np() {
        return new C15558am(m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_title_iconw_land), m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_title_iconh_land));
    }

    /* JADX INFO: renamed from: nq */
    public final C15558am m62498nq() {
        return new C15558am(m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_gift_iconw_land), m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_gift_iconh_land));
    }

    /* JADX INFO: renamed from: nr */
    public final C15558am m62499nr() {
        int iM62493g = m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_app_iconw_land);
        int iM62493g2 = m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_app_iconh_land);
        int iM62493g3 = m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_app_margin_top_land);
        C15558am c15558am = new C15558am(iM62493g, iM62493g2);
        c15558am.m70980fY(iM62493g3);
        return c15558am;
    }

    /* JADX INFO: renamed from: ns */
    public final int m62500ns() {
        return C14445a.px2dip(this.mContext, (int) (m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_app_iconw_land) * 0.24f));
    }

    /* JADX INFO: renamed from: nt */
    public final C15558am m62501nt() {
        return new C15558am(m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_actionbar_iconw_land), m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_actionbar_iconh_land));
    }

    /* JADX INFO: renamed from: nu */
    public final C15558am m62502nu() {
        int iM62493g = m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_appname_h_land);
        int iM62493g2 = m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_appname_margin_top_land);
        C15558am c15558am = new C15558am(0, iM62493g);
        c15558am.m70980fY(iM62493g2);
        return c15558am;
    }

    /* JADX INFO: renamed from: nv */
    public final C15558am m62503nv() {
        return new C15558am(0, m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_appver_h_land));
    }

    /* JADX INFO: renamed from: nw */
    public final C15558am m62504nw() {
        int iM62493g = m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_appdesc_h_land);
        int iM62493g2 = m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_appdesc_margin_top_land);
        C15558am c15558am = new C15558am(0, iM62493g);
        c15558am.m70980fY(iM62493g2);
        return c15558am;
    }

    /* JADX INFO: renamed from: nx */
    public final C15558am m62505nx() {
        int iM62493g = m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_close_root_h_land);
        int iM62493g2 = m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_close_root_margin_top_land);
        C15558am c15558am = new C15558am(0, iM62493g);
        c15558am.m70980fY(iM62493g2);
        return c15558am;
    }

    /* JADX INFO: renamed from: ny */
    public final int m62506ny() {
        return m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_appname_text_sp_land);
    }

    /* JADX INFO: renamed from: nz */
    public final int m62507nz() {
        return m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_appver_text_sp_land);
    }

    /* JADX INFO: renamed from: nA */
    public final int m62494nA() {
        return m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_appdesc_text_sp_land);
    }

    /* JADX INFO: renamed from: nB */
    public final int m62495nB() {
        return m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_ab_title_text_sp_land);
    }

    /* JADX INFO: renamed from: nC */
    public final int m62496nC() {
        return m62493g(this.mContext, C14385R.dimen.ksad_splash_endcard_ab_subtitle_text_sp_land);
    }

    /* JADX INFO: renamed from: g */
    private int m62493g(Context context, int i) {
        return (int) (C14445a.m66659h(context, i) * this.f57990Kg);
    }
}
