package com.kwad.components.p890ad.widget.tailframe.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.components.p890ad.p930j.C13214a;
import com.kwad.components.p890ad.widget.AppScoreView;
import com.kwad.components.p890ad.widget.KsAppTagsView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15135d;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.wrapper.C15668m;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.widget.tailframe.appbar.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13566a extends LinearLayout {

    /* JADX INFO: renamed from: CR */
    protected View f58440CR;

    /* JADX INFO: renamed from: CS */
    protected Button f58441CS;

    /* JADX INFO: renamed from: CU */
    protected Button f58442CU;

    /* JADX INFO: renamed from: Da */
    protected KsAppTagsView f58443Da;

    /* JADX INFO: renamed from: Dd */
    protected C13214a f58444Dd;

    /* JADX INFO: renamed from: De */
    private Runnable f58445De;

    /* JADX INFO: renamed from: FL */
    protected AppScoreView f58446FL;

    /* JADX INFO: renamed from: Gb */
    protected TextProgressBar f58447Gb;

    /* JADX INFO: renamed from: Ia */
    protected View f58448Ia;

    /* JADX INFO: renamed from: Ox */
    protected TextView f58449Ox;

    /* JADX INFO: renamed from: gS */
    protected TextView f58450gS;

    /* JADX INFO: renamed from: mn */
    protected ValueAnimator f58451mn;

    /* JADX INFO: renamed from: nU */
    protected ImageView f58452nU;

    /* JADX INFO: renamed from: nV */
    protected TextView f58453nV;

    @LayoutRes
    public abstract int getLayoutId();

    public AbstractC13566a(Context context) {
        this(context, null);
    }

    public AbstractC13566a(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AbstractC13566a(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(C15668m.wrapContextIfNeed(context), attributeSet, i);
        initView();
    }

    private void initView() {
        this.f58448Ia = C15668m.inflate(getContext(), getLayoutId(), this);
        this.f58452nU = (ImageView) findViewById(C14385R.id.ksad_app_icon);
        this.f58453nV = (TextView) findViewById(C14385R.id.ksad_app_name);
        this.f58446FL = (AppScoreView) findViewById(C14385R.id.ksad_app_score);
        this.f58450gS = (TextView) findViewById(C14385R.id.ksad_app_download_count);
        this.f58449Ox = (TextView) findViewById(C14385R.id.ksad_app_introduce);
        TextProgressBar textProgressBar = (TextProgressBar) findViewById(C14385R.id.ksad_download_bar);
        this.f58447Gb = textProgressBar;
        textProgressBar.setTextDimen(C14445a.m66635a(getContext(), 16.0f));
        this.f58447Gb.setTextColor(-1);
        this.f58443Da = (KsAppTagsView) findViewById(C14385R.id.ksad_reward_apk_info_tags);
        this.f58441CS = (Button) findViewById(C14385R.id.ksad_reward_apk_info_install_action);
        this.f58442CU = (Button) findViewById(C14385R.id.ksad_reward_apk_info_install_start);
        this.f58440CR = findViewById(C14385R.id.ksad_reward_apk_info_install_container);
        this.f58444Dd = new C13214a(this.f58448Ia);
    }

    /* JADX INFO: renamed from: n */
    public void mo62957n(@NonNull AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        if (C15136e.m69156S(adTemplate)) {
            KSImageLoader.loadAppIcon(this.f58452nU, C15132a.m68922cV(adInfoM69168eO), adTemplate, 12);
        } else {
            KSImageLoader.loadAppIcon(this.f58452nU, C15132a.m68948cv(adInfoM69168eO), adTemplate, 12);
        }
        this.f58453nV.setText(C15132a.m68945cs(adInfoM69168eO));
        if (!C15136e.m69156S(adTemplate)) {
            float fM68797aG = C15132a.m68797aG(adInfoM69168eO);
            if (fM68797aG >= 3.0f) {
                this.f58446FL.setScore(fM68797aG);
                this.f58446FL.setVisibility(0);
            } else {
                this.f58446FL.setVisibility(8);
            }
            String strM68796aF = C15132a.m68796aF(adInfoM69168eO);
            if (!TextUtils.isEmpty(strM68796aF)) {
                this.f58450gS.setText(strM68796aF);
                this.f58450gS.setVisibility(0);
            } else {
                this.f58450gS.setVisibility(8);
            }
        }
        this.f58449Ox.setText(C15132a.m68791aA(adInfoM69168eO));
        if (C15136e.m69156S(adTemplate)) {
            this.f58447Gb.setVisibility(8);
            this.f58440CR.setVisibility(0);
            this.f58442CU.setText("查看详情");
            Button button = this.f58441CS;
            StringBuilder sb = new StringBuilder();
            sb.append(C14969e.m68130JY());
            button.setText(String.format("浏览详情页%s秒，领取奖励", sb.toString()));
            if (!adTemplate.mRewardVerifyCalled) {
                if (this.f58445De == null) {
                    this.f58445De = new Runnable() { // from class: com.kwad.components.ad.widget.tailframe.appbar.a.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC13566a.this.f58444Dd.m60538jq();
                        }
                    };
                }
                this.f58440CR.postDelayed(this.f58445De, 1600L);
            }
        } else {
            this.f58447Gb.setVisibility(0);
            this.f58440CR.setVisibility(8);
            Runnable runnable = this.f58445De;
            if (runnable != null) {
                this.f58440CR.removeCallbacks(runnable);
                this.f58445De = null;
            }
            m62959E(C15136e.m69168eO(adTemplate));
        }
        if (C15136e.m69156S(adTemplate)) {
            List<String> listM69154eF = C15135d.m69154eF(adTemplate);
            if (listM69154eF.size() > 0) {
                this.f58443Da.setVisibility(0);
            } else {
                this.f58443Da.setVisibility(8);
            }
            this.f58443Da.setAppTags(listM69154eF);
        }
    }

    public TextProgressBar getTextProgressBar() {
        return this.f58447Gb;
    }

    public View getBtnInstallContainer() {
        return this.f58440CR;
    }

    /* JADX INFO: renamed from: E */
    public final void m62959E(@NonNull AdInfo adInfo) {
        int i = adInfo.status;
        if (i == 1 || i == 2 || i == 3) {
            m62960lR();
        } else {
            m62958oC();
        }
    }

    /* JADX INFO: renamed from: lR */
    public final void m62960lR() {
        ValueAnimator valueAnimator = this.f58451mn;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f58451mn.cancel();
            this.f58451mn.end();
        }
        Runnable runnable = this.f58445De;
        if (runnable != null) {
            this.f58440CR.removeCallbacks(runnable);
            this.f58445De = null;
        }
        this.f58444Dd.m60540ok();
    }

    /* JADX INFO: renamed from: oC */
    private void m62958oC() {
        ValueAnimator valueAnimator = this.f58451mn;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.2f, 1.0f);
            this.f58451mn = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(1200L);
            this.f58451mn.setRepeatCount(-1);
            this.f58451mn.setRepeatMode(1);
            this.f58451mn.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.widget.tailframe.appbar.a.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    AbstractC13566a.this.f58447Gb.setScaleY(fFloatValue);
                    AbstractC13566a.this.f58447Gb.setScaleX(fFloatValue);
                }
            });
            this.f58451mn.start();
        }
    }
}
