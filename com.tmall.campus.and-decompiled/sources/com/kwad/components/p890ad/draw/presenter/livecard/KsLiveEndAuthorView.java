package com.kwad.components.p890ad.draw.presenter.livecard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class KsLiveEndAuthorView extends KsLiveAuthorView {

    /* JADX INFO: renamed from: eS */
    private boolean f55225eS;

    public KsLiveEndAuthorView(@NonNull Context context) {
        super(context);
    }

    public KsLiveEndAuthorView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KsLiveEndAuthorView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public KsLiveEndAuthorView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // com.kwad.components.p890ad.draw.presenter.livecard.KsLiveAuthorView
    /* JADX INFO: renamed from: A */
    public final void mo59396A(@NonNull Context context) {
        C15668m.inflate(context, C14385R.layout.ksad_draw_author_end_icon, this);
        this.f55207eA = (ViewGroup) findViewById(C14385R.id.ksad_author_icon_frame);
        this.f55209eC = (KSCornerImageView) findViewById(C14385R.id.ksad_author_icon);
        this.f55208eB = (KSCornerImageView) findViewById(C14385R.id.ksad_author_icon_outer);
        this.f55210eD = (KSCornerImageView) findViewById(C14385R.id.ksad_author_animator);
        this.f55211eE = (KSCornerImageView) findViewById(C14385R.id.ksad_author_animator2);
        this.f55217eK = findViewById(C14385R.id.ksad_author_icon_layout);
    }

    @Override // com.kwad.components.p890ad.draw.presenter.livecard.KsLiveAuthorView
    /* JADX INFO: renamed from: n */
    public final void mo59399n(AdTemplate adTemplate) {
        String strM68948cv = C15132a.m68948cv(C15136e.m69168eO(adTemplate));
        if (!TextUtils.isEmpty(strM68948cv)) {
            KSImageLoader.loadImage(this.f55209eC, strM68948cv, adTemplate);
        }
        this.f55206ca.sendEmptyMessageAtTime(1, 500L);
    }

    @Override // com.kwad.components.p890ad.draw.presenter.livecard.KsLiveAuthorView, com.kwad.sdk.utils.HandlerC15610cc.a
    /* JADX INFO: renamed from: a */
    public final void mo59165a(Message message) {
        if (message.what != 1) {
            return;
        }
        C14994c.m68247d("KsLiveEndAuthorView", "handleMsg MSG_CHECKING");
        final Animator animatorM59397a = m59397a((View) this.f55210eD, 900L);
        final Animator animatorM59397a2 = m59397a((View) this.f55211eE, 1000L);
        final Animator animatorM59393a = KsLiveAuthorView.m59393a((View) this.f55209eC, false);
        if (this.f55225eS) {
            return;
        }
        if (animatorM59397a != null && animatorM59397a2 != null && animatorM59393a != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(animatorM59393a, animatorM59397a, animatorM59397a2);
            animatorSet.start();
            this.f55225eS = true;
            animatorM59393a.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.draw.presenter.livecard.KsLiveEndAuthorView.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(animatorM59397a, animatorM59397a2, animatorM59393a);
                    animatorSet2.start();
                }
            });
            return;
        }
        this.f55206ca.sendEmptyMessageDelayed(1, 500L);
    }

    @Override // com.kwad.components.p890ad.draw.presenter.livecard.KsLiveAuthorView
    public float getWaveEndSize() {
        return getResources().getDimension(C14385R.dimen.ksad_draw_author_end_icon_width);
    }
}
