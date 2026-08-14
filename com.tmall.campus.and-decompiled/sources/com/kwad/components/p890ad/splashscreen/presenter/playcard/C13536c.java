package com.kwad.components.p890ad.splashscreen.presenter.playcard;

import android.content.Context;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15558am;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.playcard.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13536c {

    /* JADX INFO: renamed from: Kq */
    private C15558am f58175Kq;

    /* JADX INFO: renamed from: Kr */
    private C15558am f58176Kr;

    /* JADX INFO: renamed from: Ks */
    private C15558am f58177Ks;

    /* JADX INFO: renamed from: Kt */
    private C15558am f58178Kt;

    /* JADX INFO: renamed from: Ku */
    private C15558am f58179Ku;

    /* JADX INFO: renamed from: Kv */
    private C15558am f58180Kv;

    /* JADX INFO: renamed from: Kg */
    private float f58174Kg = 1.0f;

    /* JADX INFO: renamed from: Kw */
    private int f58181Kw = 34;

    /* JADX INFO: renamed from: Kx */
    private int f58182Kx = 19;

    /* JADX INFO: renamed from: Ky */
    private int f58183Ky = 8;

    /* JADX INFO: renamed from: Kz */
    private int f58184Kz = 12;

    /* JADX INFO: renamed from: nI */
    public static C13536c m62722nI() {
        C13536c c13536c = new C13536c();
        c13536c.f58175Kq = C15558am.m70976a(MediaPlayer.MEDIA_PLAYER_OPTION_STOP_SOURCE_ASYNC, 0, 0, 0, 0, 0);
        c13536c.f58176Kr = C15558am.m70976a(53, 53, 0, 0, 0, 0);
        c13536c.f58177Ks = C15558am.m70976a(0, 43, 0, 11, 0, 0);
        c13536c.f58178Kt = C15558am.m70976a(MediaPlayer.MEDIA_PLAYER_OPTION_STOP_SOURCE_ASYNC, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME, 0, 8, 0, 0);
        c13536c.f58179Ku = C15558am.m70976a(0, 0, 0, 8, 0, 0);
        c13536c.f58180Kv = C15558am.m70976a(0, 0, 0, 10, 0, 0);
        return c13536c;
    }

    /* JADX INFO: renamed from: c */
    public static C13536c m62721c(float f) {
        C13536c c13536c = new C13536c();
        c13536c.f58175Kq = C15558am.m70976a(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE, 0, 0, 0, 0, 0);
        c13536c.f58176Kr = C15558am.m70976a(33, 33, 0, 0, 0, 0);
        c13536c.f58177Ks = C15558am.m70976a(0, 26, 0, 11, 0, 0);
        c13536c.f58178Kt = C15558am.m70976a(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE, MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE, 0, 6, 0, 0);
        c13536c.f58179Ku = C15558am.m70976a(0, 0, 0, 6, 0, 0);
        c13536c.f58180Kv = C15558am.m70976a(0, 0, 0, 7, 0, 0);
        c13536c.f58181Kw = 21;
        c13536c.f58182Kx = 12;
        c13536c.f58183Ky = 6;
        c13536c.f58174Kg = f;
        c13536c.f58184Kz = 8;
        return c13536c;
    }

    /* JADX INFO: renamed from: W */
    public final C15558am m62723W(Context context) {
        return this.f58175Kq.m70979c(context, this.f58174Kg);
    }

    /* JADX INFO: renamed from: X */
    public final C15558am m62724X(Context context) {
        return this.f58176Kr.m70979c(context, this.f58174Kg);
    }

    /* JADX INFO: renamed from: Y */
    public final C15558am m62725Y(Context context) {
        return this.f58177Ks.m70979c(context, this.f58174Kg);
    }

    /* JADX INFO: renamed from: Z */
    public final C15558am m62726Z(Context context) {
        return this.f58178Kt.m70979c(context, this.f58174Kg);
    }

    /* JADX INFO: renamed from: aa */
    public final C15558am m62727aa(Context context) {
        return this.f58179Ku.m70979c(context, this.f58174Kg);
    }

    /* JADX INFO: renamed from: ab */
    public final C15558am m62728ab(Context context) {
        return this.f58180Kv.m70979c(context, this.f58174Kg);
    }

    /* JADX INFO: renamed from: ac */
    public final int m62729ac(Context context) {
        return (int) (C14445a.m66640b(context, this.f58181Kw) * this.f58174Kg);
    }

    /* JADX INFO: renamed from: ad */
    public final int m62730ad(Context context) {
        return (int) (C14445a.m66640b(context, this.f58182Kx) * this.f58174Kg);
    }

    /* JADX INFO: renamed from: ae */
    public final int m62731ae(Context context) {
        return (int) (C14445a.m66640b(context, this.f58183Ky) * this.f58174Kg);
    }

    /* JADX INFO: renamed from: nJ */
    public final int m62732nJ() {
        return this.f58184Kz;
    }
}
