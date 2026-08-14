package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.widget.ImageView;
import com.anythink.core.common.inner.p127e.InterfaceC4701a;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p201ui.component.RoundImageView;
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseSdkSplashATView extends BaseSplashATView {

    /* JADX INFO: renamed from: l */
    protected RoundImageView f14149l;

    /* JADX INFO: renamed from: m */
    protected MuteImageView f14150m;

    /* JADX INFO: renamed from: n */
    ImageView f14151n;

    /* JADX INFO: renamed from: o */
    ImageView f14152o;

    /* JADX INFO: renamed from: p */
    protected boolean f14153p;

    /* JADX INFO: renamed from: b */
    public abstract void mo11028b();

    public BaseSdkSplashATView(Context context) {
        super(context);
        this.f14153p = false;
    }

    public BaseSdkSplashATView(Context context, C4682x c4682x, AbstractC4681w abstractC4681w, InterfaceC4701a interfaceC4701a) {
        super(context, c4682x, abstractC4681w, interfaceC4701a);
        this.f14153p = false;
    }

    /* JADX INFO: renamed from: f */
    public void mo11097f() {
        mo11028b();
        this.f14149l = (RoundImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_ad_logo", "id"));
        this.f14151n = (ImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_player_view_cover_img_id", "id"));
        this.f14152o = (ImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_player_view_cover_icon_id", "id"));
        mo11029c();
    }

    /* JADX INFO: renamed from: c */
    public void mo11029c() {
        this.f14153p = true;
    }
}
