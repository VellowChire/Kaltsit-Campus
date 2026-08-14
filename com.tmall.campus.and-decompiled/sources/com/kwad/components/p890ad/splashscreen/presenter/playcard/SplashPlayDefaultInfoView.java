package com.kwad.components.p890ad.splashscreen.presenter.playcard;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15558am;

/* JADX INFO: loaded from: classes5.dex */
public class SplashPlayDefaultInfoView extends FrameLayout {

    /* JADX INFO: renamed from: KA */
    private KSCornerImageView f58147KA;

    /* JADX INFO: renamed from: KB */
    private ImageView f58148KB;

    /* JADX INFO: renamed from: KC */
    private TextView f58149KC;

    /* JADX INFO: renamed from: fM */
    private TextView f58150fM;

    /* JADX INFO: renamed from: kO */
    private TextView f58151kO;

    public SplashPlayDefaultInfoView(@NonNull Context context) {
        super(context);
        m62659nK();
    }

    public SplashPlayDefaultInfoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m62659nK();
    }

    public SplashPlayDefaultInfoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m62659nK();
    }

    @RequiresApi(api = 21)
    public SplashPlayDefaultInfoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m62659nK();
    }

    /* JADX INFO: renamed from: nK */
    private void m62659nK() {
        View.inflate(getContext(), C14385R.layout.ksad_play_card_default_info, this);
        this.f58147KA = (KSCornerImageView) findViewById(C14385R.id.ksad_splash_default_icon);
        this.f58151kO = (TextView) findViewById(C14385R.id.ksad_splash_default_title);
        this.f58148KB = (ImageView) findViewById(C14385R.id.ksad_splash_default_img);
        this.f58150fM = (TextView) findViewById(C14385R.id.ksad_splash_default_desc);
        this.f58149KC = (TextView) findViewById(C14385R.id.ksad_splash_default_tips);
    }

    /* JADX INFO: renamed from: a */
    public final void m62660a(AdTemplate adTemplate, float f) {
        C13536c c13536cM62722nI;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (C15132a.m68982dv(adInfoM69168eO)) {
            c13536cM62722nI = C13536c.m62721c(f);
        } else {
            c13536cM62722nI = C13536c.m62722nI();
        }
        m62658a(c13536cM62722nI);
        this.f58147KA.setRadius(C14445a.m66635a(getContext(), c13536cM62722nI.m62732nJ()));
        KSImageLoader.loadImage(this.f58147KA, C15132a.m68948cv(adInfoM69168eO), adTemplate);
        this.f58151kO.setText(C15132a.m68945cs(adInfoM69168eO));
        if (TextUtils.isEmpty(C15132a.m68791aA(adInfoM69168eO))) {
            this.f58150fM.setVisibility(8);
        } else {
            this.f58150fM.setText(C15132a.m68791aA(adInfoM69168eO));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m62658a(C13536c c13536c) {
        C15558am.m70977a(this, c13536c.m62723W(getContext()));
        C15558am.m70977a(this.f58147KA, c13536c.m62724X(getContext()));
        C15558am.m70977a(this.f58151kO, c13536c.m62725Y(getContext()));
        C15558am.m70977a(this.f58148KB, c13536c.m62726Z(getContext()));
        C15558am.m70977a(this.f58150fM, c13536c.m62727aa(getContext()));
        C15558am.m70977a(this.f58149KC, c13536c.m62728ab(getContext()));
        this.f58151kO.setTextSize(0, c13536c.m62729ac(getContext()));
        this.f58150fM.setTextSize(0, c13536c.m62730ad(getContext()));
        this.f58149KC.setTextSize(0, c13536c.m62731ae(getContext()));
    }
}
