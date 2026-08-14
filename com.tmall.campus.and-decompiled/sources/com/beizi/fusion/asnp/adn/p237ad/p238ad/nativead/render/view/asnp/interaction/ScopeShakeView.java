package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.Key;
import com.beizi.fusion.AbstractC6494pf;
import com.beizi.fusion.AbstractC6502pn;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.AbstractC6556rm;
import com.beizi.fusion.AbstractC6770xn;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C6496ph;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.InterfaceC6365le;
import com.beizi.fusion.InterfaceC6815zc;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.par.StatusParamModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.ViewModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.status.StatusTitleModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeIndicateArrowView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeShakeView extends ScopeInteractionViewGroup implements InterfaceC6365le {

    /* JADX INFO: renamed from: f */
    private ImageView f22852f;

    /* JADX INFO: renamed from: g */
    private ScopeIndicateArrowView f22853g;

    /* JADX INFO: renamed from: h */
    private RelativeLayout f22854h;

    /* JADX INFO: renamed from: i */
    private AnimatorSet f22855i;

    /* JADX INFO: renamed from: j */
    private boolean f22856j;

    /* JADX INFO: renamed from: k */
    private TextView f22857k;

    /* JADX INFO: renamed from: l */
    private TextView f22858l;

    /* JADX INFO: renamed from: m */
    private String f22859m;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.interaction.ScopeShakeView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC6017a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewModel f22860a;

        public RunnableC6017a(ViewModel viewModel) {
            this.f22860a = viewModel;
        }

        @Override // java.lang.Runnable
        public void run() {
            int iMin = Math.min(ScopeShakeView.this.f22854h.getMeasuredHeight(), ScopeShakeView.this.f22854h.getMeasuredWidth());
            AbstractC6770xn.m25743a(ScopeShakeView.this.getContext(), ScopeShakeView.this.f22854h, this.f22860a.getBgColor(), AbstractC6531qo.m24045i(this.f22860a.getBorderSize()), this.f22860a.getBorderColor(), AbstractC6770xn.m25741a(this.f22860a.getBorderRadius(), iMin));
            ScopeShakeView.this.m19633b(iMin, this.f22860a);
            ScopeShakeView.this.m19626a(iMin, this.f22860a);
            ScopeShakeView.this.m19625a(iMin);
        }
    }

    public ScopeShakeView(Context context) {
        super(context);
        this.f22856j = false;
        this.f22859m = "";
    }

    /* JADX INFO: renamed from: c */
    private void m19635c() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C5985R.layout.asnp_interaction_shake_view, (ViewGroup) null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        addView(viewInflate, layoutParams);
        this.f22854h = (RelativeLayout) viewInflate.findViewById(C5985R.id.adscope_isv_container_rl);
        this.f22852f = (ImageView) viewInflate.findViewById(C5985R.id.adscope_isv_img_iv);
        this.f22853g = (ScopeIndicateArrowView) viewInflate.findViewById(C5985R.id.adscope_isv_indicate_arrow_view);
        this.f22857k = (TextView) viewInflate.findViewById(C5985R.id.adscope_isv_title);
        this.f22858l = (TextView) viewInflate.findViewById(C5985R.id.adscope_isv_sub_title);
    }

    /* JADX INFO: renamed from: d */
    private void m19637d() {
        if (this.f23048b.getViewModel() != null) {
            String textColor = this.f23048b.getViewModel().getTextColor();
            if (!AbstractC6531qo.m24040d(textColor)) {
                textColor = "#FFFFFFFF";
            }
            int fontSize = this.f23048b.getViewModel().getFontSize();
            if (fontSize == 0) {
                fontSize = 20;
            }
            TextView textView = this.f22857k;
            if (textView != null) {
                textView.setTextColor(Color.parseColor(textColor));
                this.f22857k.setTextSize(2, fontSize);
                this.f22857k.setShadowLayer(5.0f, 4.0f, 4.0f, Color.parseColor("#8C000000"));
            }
            TextView textView2 = this.f22858l;
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor(textColor));
                this.f22858l.setTextSize(2, fontSize - 4);
                this.f22858l.setShadowLayer(5.0f, 4.0f, 4.0f, Color.parseColor("#8C000000"));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m19638e() {
        AnimatorSet animatorSet = this.f22855i;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f22855i = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f22855i = animatorSet2;
        animatorSet2.addListener(new C6496ph(animatorSet2));
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void fillContent(InterfaceC6309je.a aVar) {
        setBackgroundColor(0);
        RenderModel renderModel = this.f23048b;
        if (renderModel != null) {
            aVar.mo20500b(renderModel.getId());
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeInteractionViewGroup, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m19635c();
        m19632b();
        m19637d();
        m19624a();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeInteractionViewGroup, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.f22855i;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f22855i = null;
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewPause(boolean z) {
        super.onViewPause(z);
        m19638e();
        InterfaceC6815zc interfaceC6815zc = this.f22848e;
        if (interfaceC6815zc == null || !(interfaceC6815zc instanceof AbstractC6502pn)) {
            return;
        }
        ((AbstractC6502pn) interfaceC6815zc).m23802a(z);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewResume(boolean z) {
        super.onViewResume(z);
        if (!z) {
            m19624a();
        }
        InterfaceC6815zc interfaceC6815zc = this.f22848e;
        if (interfaceC6815zc == null || !(interfaceC6815zc instanceof AbstractC6502pn)) {
            return;
        }
        ((AbstractC6502pn) interfaceC6815zc).m23803k();
    }

    public void setMaxProgress(int i) {
        ScopeIndicateArrowView scopeIndicateArrowView = this.f22853g;
        if (scopeIndicateArrowView != null) {
            scopeIndicateArrowView.setMaxProgress(i);
        }
    }

    public void setProgress(int i) {
        ScopeIndicateArrowView scopeIndicateArrowView = this.f22853g;
        if (scopeIndicateArrowView != null) {
            scopeIndicateArrowView.setCurrentProgress(i);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6365le
    public void setRenderWithDownload(boolean z) {
        this.f22856j = z;
    }

    @Override // com.beizi.fusion.InterfaceC6365le
    public void updateByInteractiveStatus(String str) {
        if (this.f22859m.equals(str)) {
            return;
        }
        this.f22859m = str;
        m19636c(str);
    }

    /* JADX INFO: renamed from: b */
    private void m19632b() {
        ViewModel viewModel;
        RenderModel renderModel = this.f23048b;
        if (renderModel == null || (viewModel = renderModel.getViewModel()) == null) {
            return;
        }
        this.f22854h.post(new RunnableC6017a(viewModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19625a(int i) {
        if (this.f22853g == null || this.f23048b.getInteractionModel() == null) {
            return;
        }
        if (this.f23048b.getInteractionModel().getFeedbackAnimation() != 0) {
            this.f22853g.setVisibility(0);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f22853g.getLayoutParams();
            int i2 = (int) (((double) i) * 0.7d);
            layoutParams.width = i2;
            layoutParams.height = i2;
            this.f22853g.setLayoutParams(layoutParams);
            this.f22853g.setLineWidth(i / 30);
            return;
        }
        this.f22853g.setVisibility(8);
    }

    public ScopeShakeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22856j = false;
        this.f22859m = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m19633b(int i, ViewModel viewModel) {
        RelativeLayout relativeLayout = this.f22854h;
        if (relativeLayout != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i;
            this.f22854h.setLayoutParams(layoutParams);
            if (AbstractC6531qo.m24040d(viewModel.getBgColor())) {
                AbstractC6770xn.m25743a(getContext(), this.f22854h, viewModel.getBgColor(), 0, null, i / 2);
            } else {
                AbstractC6770xn.m25743a(getContext(), this.f22854h, "#66333333", 0, null, i / 2);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m19636c(String str) {
        String strM19623a = m19623a(str);
        String strM19631b = m19631b(str);
        m19627a(this.f22857k, strM19623a);
        m19627a(this.f22858l, strM19631b);
    }

    public ScopeShakeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22856j = false;
        this.f22859m = "";
    }

    public ScopeShakeView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f22856j = false;
        this.f22859m = "";
    }

    /* JADX INFO: renamed from: b */
    private String m19631b(String str) {
        RenderModel renderModel = this.f23048b;
        if (renderModel != null && renderModel.getViewModel() != null) {
            return m19622a(m19621a(this.f23048b.getViewModel().getInteractiveSubTitle()), str);
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19626a(int i, ViewModel viewModel) {
        ImageView imageView = this.f22852f;
        if (imageView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            int i2 = (int) (((double) i) * 0.5d);
            layoutParams.width = i2;
            layoutParams.height = i2;
            this.f22852f.setLayoutParams(layoutParams);
            String imageURL = viewModel.getImageURL();
            if (TextUtils.isEmpty(imageURL)) {
                return;
            }
            AbstractC6494pf.m23768a(getContext()).mo23333b(imageURL).mo23334b(false).mo23332a(this.f22852f);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19624a() {
        try {
            AnimatorSet animatorSet = this.f22855i;
            if (animatorSet == null || !animatorSet.isRunning()) {
                ArrayList arrayList = new ArrayList();
                m19630a(arrayList, 0.0f, 30.0f);
                m19630a(arrayList, 30.0f, 0.0f);
                m19630a(arrayList, 0.0f, -30.0f);
                m19630a(arrayList, -30.0f, 0.0f);
                if (arrayList.isEmpty()) {
                    return;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f22855i = animatorSet2;
                animatorSet2.addListener(new C6496ph(animatorSet2));
                this.f22855i.playSequentially(arrayList);
                this.f22855i.start();
            }
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19630a(List list, float f, float f2) {
        try {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f22852f, Key.ROTATION, f, f2);
            objectAnimatorOfFloat.setDuration(100);
            list.add(objectAnimatorOfFloat);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19627a(TextView textView, String str) {
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    private String m19623a(String str) {
        RenderModel renderModel = this.f23048b;
        if (renderModel != null && renderModel.getViewModel() != null) {
            return m19622a(m19621a(this.f23048b.getViewModel().getInteractiveTitle()), str);
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private String m19622a(StatusParamModel statusParamModel, String str) {
        if (statusParamModel != null) {
            if ("Normal".equals(str)) {
                return statusParamModel.getNormal();
            }
            if ("Passive".equals(str)) {
                return statusParamModel.getPassivation();
            }
            if ("Cooling".equals(str)) {
                return statusParamModel.getCool();
            }
            return "";
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private StatusParamModel m19621a(StatusTitleModel statusTitleModel) {
        if (statusTitleModel == null) {
            return null;
        }
        if (this.f22856j) {
            return statusTitleModel.getDownload();
        }
        return statusTitleModel.getNormal();
    }
}
