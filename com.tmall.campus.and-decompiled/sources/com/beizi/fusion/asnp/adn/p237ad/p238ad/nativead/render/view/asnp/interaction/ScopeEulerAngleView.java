package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.InteractionModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.par.StatusParamModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.ViewModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.status.StatusTitleModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeIndicateArrowView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeEulerAngleView extends ScopeInteractionViewGroup implements InterfaceC6365le {
    public static final String EULER_ANGLE_DIRECTION_ANTICLOCKWISE = "2";
    public static final String EULER_ANGLE_DIRECTION_BIDIRECTIONAL = "0";
    public static final String EULER_ANGLE_DIRECTION_CLOCKWISE = "1";
    public static final String EULER_ANGLE_DIRECTION_REGULATORY = "3";

    /* JADX INFO: renamed from: f */
    private final String f22828f;

    /* JADX INFO: renamed from: g */
    private final String f22829g;

    /* JADX INFO: renamed from: h */
    private final String f22830h;

    /* JADX INFO: renamed from: i */
    private RelativeLayout f22831i;

    /* JADX INFO: renamed from: j */
    private ImageView f22832j;

    /* JADX INFO: renamed from: k */
    private ScopeIndicateArrowView f22833k;

    /* JADX INFO: renamed from: l */
    private LinearLayout f22834l;

    /* JADX INFO: renamed from: m */
    private TextView f22835m;

    /* JADX INFO: renamed from: n */
    private TextView f22836n;

    /* JADX INFO: renamed from: o */
    private AnimatorSet f22837o;

    /* JADX INFO: renamed from: p */
    private boolean f22838p;

    /* JADX INFO: renamed from: q */
    private Object f22839q;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.interaction.ScopeEulerAngleView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC6016a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewModel f22840a;

        public RunnableC6016a(ViewModel viewModel) {
            this.f22840a = viewModel;
        }

        @Override // java.lang.Runnable
        public void run() {
            int iMin = Math.min(ScopeEulerAngleView.this.f22831i.getMeasuredHeight(), ScopeEulerAngleView.this.f22831i.getMeasuredWidth());
            AbstractC6770xn.m25743a(ScopeEulerAngleView.this.getContext(), ScopeEulerAngleView.this.f22831i, this.f22840a.getBgColor(), AbstractC6531qo.m24045i(this.f22840a.getBorderSize()), this.f22840a.getBorderColor(), AbstractC6770xn.m25741a(this.f22840a.getBorderRadius(), iMin));
            ScopeEulerAngleView.this.m19609c(iMin);
            ScopeEulerAngleView.this.m19600a(iMin);
            ScopeEulerAngleView.this.m19606b(iMin);
        }
    }

    public ScopeEulerAngleView(Context context) {
        super(context);
        this.f22828f = "rotationX";
        this.f22829g = "rotationY";
        this.f22830h = Key.ROTATION;
        this.f22839q = "";
    }

    /* JADX INFO: renamed from: d */
    private void m19612d() {
        AnimatorSet animatorSet = this.f22837o;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f22837o = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f22837o = animatorSet2;
        animatorSet2.addListener(new C6496ph(animatorSet2));
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void fillContent(InterfaceC6309je.a aVar) {
        if (this.f23048b != null) {
            setBackgroundColor(0);
            aVar.mo20500b(this.f23048b.getId());
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeInteractionViewGroup, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m19605b();
        m19608c();
        m19599a();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeInteractionViewGroup, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.f22837o;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f22837o = null;
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewDestroy() {
        AnimatorSet animatorSet = this.f22837o;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f22837o.removeAllListeners();
        }
        this.f22837o = null;
        super.onViewDestroy();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewPause(boolean z) {
        super.onViewPause(z);
        InterfaceC6815zc interfaceC6815zc = this.f22848e;
        if (interfaceC6815zc != null && (interfaceC6815zc instanceof AbstractC6502pn)) {
            ((AbstractC6502pn) interfaceC6815zc).m23802a(z);
        }
        m19612d();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewResume(boolean z) {
        super.onViewResume(z);
        InterfaceC6815zc interfaceC6815zc = this.f22848e;
        if (interfaceC6815zc == null || !(interfaceC6815zc instanceof AbstractC6502pn)) {
            return;
        }
        ((AbstractC6502pn) interfaceC6815zc).m23803k();
    }

    public void setCurrentProgress(double d) {
        try {
            ScopeIndicateArrowView scopeIndicateArrowView = this.f22833k;
            if (scopeIndicateArrowView != null) {
                scopeIndicateArrowView.setCurrentProgress(d);
            }
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6365le
    public void setRenderWithDownload(boolean z) {
        this.f22838p = z;
    }

    public void startInteractionAnimation(String str, String str2, String str3) {
        try {
            AnimatorSet animatorSet = this.f22837o;
            if (animatorSet == null || !animatorSet.isRunning()) {
                m19602a(str, str2, str3);
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(m19598a(str, "rotationX"));
                arrayList.addAll(m19598a(str2, "rotationY"));
                arrayList.addAll(m19598a(str3, Key.ROTATION));
                if (arrayList.isEmpty()) {
                    return;
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f22837o = animatorSet2;
                animatorSet2.addListener(new C6496ph(animatorSet2));
                this.f22837o.playSequentially(arrayList);
                this.f22837o.start();
            }
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6365le
    public void updateByInteractiveStatus(String str) {
        if (this.f22839q.equals(str)) {
            return;
        }
        this.f22839q = str;
        m19611c(str);
    }

    /* JADX INFO: renamed from: b */
    private void m19605b() {
        View viewInflate = View.inflate(getContext(), C5985R.layout.asnp_interaction_euler_angle_view, null);
        this.f22831i = (RelativeLayout) viewInflate.findViewById(C5985R.id.adscope_ieav_container_rl);
        this.f22832j = (ImageView) viewInflate.findViewById(C5985R.id.adscope_ieav_img_iv);
        ScopeIndicateArrowView scopeIndicateArrowView = (ScopeIndicateArrowView) viewInflate.findViewById(C5985R.id.adscope_ieav_indicate_arrow_view);
        this.f22833k = scopeIndicateArrowView;
        scopeIndicateArrowView.setMaxProgress(100.0d);
        this.f22834l = (LinearLayout) viewInflate.findViewById(C5985R.id.adscope_ieav_title_container_ll);
        this.f22835m = (TextView) viewInflate.findViewById(C5985R.id.adscope_ieav_title_tv);
        this.f22836n = (TextView) viewInflate.findViewById(C5985R.id.adscope_ieav_subtitle_tv);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(viewInflate, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m19609c(int i) {
        RelativeLayout relativeLayout = this.f22831i;
        if (relativeLayout != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i;
            this.f22831i.setLayoutParams(layoutParams);
            String bgColor = this.f23048b.getViewModel().getBgColor();
            int i2 = i / 2;
            if (AbstractC6531qo.m24040d(bgColor)) {
                AbstractC6770xn.m25743a(getContext(), this.f22831i, bgColor, 0, null, i2);
            } else {
                AbstractC6770xn.m25743a(getContext(), this.f22831i, "#66333333", 0, null, i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19600a(int i) {
        ImageView imageView = this.f22832j;
        if (imageView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            double d = i;
            layoutParams.width = (int) (0.35d * d);
            layoutParams.height = (int) (d * 0.5d);
            this.f22832j.setLayoutParams(layoutParams);
        }
        String imageURL = this.f23048b.getViewModel().getImageURL();
        if (TextUtils.isEmpty(imageURL)) {
            return;
        }
        AbstractC6494pf.m23768a(getContext()).mo23333b(imageURL).mo23334b(false).mo23332a(this.f22832j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m19606b(int i) {
        try {
            if (this.f22833k == null) {
                return;
            }
            InteractionModel interactionModel = this.f23048b.getInteractionModel();
            if (interactionModel != null && interactionModel.getFeedbackAnimation() != 0) {
                this.f22833k.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f22833k.getLayoutParams();
                int i2 = (int) (((double) i) * 0.7d);
                layoutParams.width = i2;
                layoutParams.height = i2;
                this.f22833k.setLayoutParams(layoutParams);
                this.f22833k.setLineWidth(i / 30);
                return;
            }
            this.f22833k.setVisibility(8);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m19608c() {
        if (this.f23048b.getViewModel() != null) {
            String textColor = this.f23048b.getViewModel().getTextColor();
            if (!AbstractC6531qo.m24040d(textColor)) {
                textColor = "#FFFFFFFF";
            }
            int fontSize = this.f23048b.getViewModel().getFontSize();
            if (fontSize == 0) {
                fontSize = 20;
            }
            TextView textView = this.f22835m;
            if (textView != null) {
                textView.setTextColor(Color.parseColor(textColor));
                this.f22835m.setTextSize(2, fontSize);
                this.f22835m.setShadowLayer(5.0f, 4.0f, 4.0f, Color.parseColor("#8C000000"));
            }
            TextView textView2 = this.f22836n;
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor(textColor));
                this.f22836n.setTextSize(2, fontSize - 4);
                this.f22836n.setShadowLayer(5.0f, 4.0f, 4.0f, Color.parseColor("#8C000000"));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private List m19598a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            float f = ("rotationX".equalsIgnoreCase(str2) || "rotationY".equalsIgnoreCase(str2)) ? 60.0f : 30.0f;
            ArrayList arrayList = new ArrayList();
            if ("2".equalsIgnoreCase(str)) {
                float f2 = -f;
                m19603a(arrayList, str2, 0.0f, f2);
                m19603a(arrayList, str2, f2, 0.0f);
                return arrayList;
            }
            if ("1".equalsIgnoreCase(str)) {
                m19603a(arrayList, str2, 0.0f, f);
                m19603a(arrayList, str2, f, 0.0f);
                return arrayList;
            }
            m19603a(arrayList, str2, 0.0f, f);
            m19603a(arrayList, str2, f, 0.0f);
            float f3 = -f;
            m19603a(arrayList, str2, 0.0f, f3);
            m19603a(arrayList, str2, f3, 0.0f);
            return arrayList;
        }
        return new ArrayList();
    }

    public ScopeEulerAngleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22828f = "rotationX";
        this.f22829g = "rotationY";
        this.f22830h = Key.ROTATION;
        this.f22839q = "";
    }

    public ScopeEulerAngleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22828f = "rotationX";
        this.f22829g = "rotationY";
        this.f22830h = Key.ROTATION;
        this.f22839q = "";
    }

    /* JADX INFO: renamed from: b */
    private String m19604b(String str) {
        RenderModel renderModel = this.f23048b;
        if (renderModel != null && renderModel.getViewModel() != null) {
            return m19596a(m19595a(this.f23048b.getViewModel().getInteractiveSubTitle()), str);
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m19611c(String str) {
        boolean z;
        String strM19597a = m19597a(str);
        String strM19604b = m19604b(str);
        try {
            LinearLayout linearLayout = this.f22834l;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            if (this.f22835m == null || TextUtils.isEmpty(strM19597a)) {
                z = false;
            } else if (!TextUtils.isEmpty(strM19597a)) {
                this.f22835m.setVisibility(0);
                this.f22835m.setText(strM19597a);
                z = false;
            } else {
                this.f22835m.setVisibility(8);
                z = true;
            }
            if (this.f22836n == null) {
                if (!z) {
                    return;
                }
            } else if (!TextUtils.isEmpty(strM19604b)) {
                this.f22836n.setVisibility(0);
                this.f22836n.setText(strM19604b);
                if (!z) {
                }
            } else {
                this.f22836n.setVisibility(8);
            }
            m19599a();
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19603a(List list, String str, float f, float f2) {
        try {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f22832j, str, f, f2);
            objectAnimatorOfFloat.setDuration(350);
            list.add(objectAnimatorOfFloat);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m19599a() {
        ViewModel viewModel;
        RenderModel renderModel = this.f23048b;
        if (renderModel == null || (viewModel = renderModel.getViewModel()) == null) {
            return;
        }
        this.f22831i.post(new RunnableC6016a(viewModel));
    }

    public ScopeEulerAngleView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f22828f = "rotationX";
        this.f22829g = "rotationY";
        this.f22830h = Key.ROTATION;
        this.f22839q = "";
    }

    /* JADX INFO: renamed from: a */
    private void m19602a(String str, String str2, String str3) {
        try {
            if (this.f22833k == null) {
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                this.f22833k.setArrowDirection(0);
                return;
            }
            if (("1".equals(str2) && "1".equals(str3)) || ((TextUtils.isEmpty(str2) && "1".equals(str3)) || (TextUtils.isEmpty(str3) && "1".equals(str2)))) {
                this.f22833k.setArrowDirection(1);
                return;
            }
            if (("2".equals(str2) && "2".equals(str3)) || ((TextUtils.isEmpty(str2) && "2".equals(str3)) || (TextUtils.isEmpty(str3) && "2".equals(str2)))) {
                this.f22833k.setArrowDirection(2);
            } else {
                this.f22833k.setArrowDirection(0);
            }
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private String m19597a(String str) {
        RenderModel renderModel = this.f23048b;
        if (renderModel != null && renderModel.getViewModel() != null) {
            return m19596a(m19595a(this.f23048b.getViewModel().getInteractiveTitle()), str);
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private StatusParamModel m19595a(StatusTitleModel statusTitleModel) {
        if (statusTitleModel == null) {
            return null;
        }
        if (this.f22838p) {
            return statusTitleModel.getDownload();
        }
        return statusTitleModel.getNormal();
    }

    /* JADX INFO: renamed from: a */
    private String m19596a(StatusParamModel statusParamModel, String str) {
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
}
