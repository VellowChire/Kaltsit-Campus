package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction;

import android.animation.ValueAnimator;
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
import com.beizi.fusion.AbstractC6263hn;
import com.beizi.fusion.AbstractC6531qo;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C6094bm;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.InterfaceC6365le;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.interaction.form.par.StatusParamModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.status.StatusTitleModel;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeSlideView extends ScopeInteractionViewGroup implements InterfaceC6365le {

    /* JADX INFO: renamed from: f */
    private ImageView f22862f;

    /* JADX INFO: renamed from: g */
    private ImageView f22863g;

    /* JADX INFO: renamed from: h */
    private AbstractC6263hn f22864h;

    /* JADX INFO: renamed from: i */
    private TextView f22865i;

    /* JADX INFO: renamed from: j */
    private TextView f22866j;

    /* JADX INFO: renamed from: k */
    private String f22867k;

    /* JADX INFO: renamed from: l */
    private boolean f22868l;

    /* JADX INFO: renamed from: m */
    private RelativeLayout f22869m;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.interaction.ScopeSlideView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC6018a implements Runnable {
        public RunnableC6018a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScopeSlideView.this.m19643a(ScopeSlideView.this.getLayoutParams());
            ScopeSlideView.this.m19642a();
            ScopeSlideView.this.m19656e();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.interaction.ScopeSlideView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6019b extends AbstractC6263hn {

        /* JADX INFO: renamed from: b */
        private final String f22871b;

        public C6019b(int i, int i2, String str) {
            super(i, i2, 1000L);
            this.f22871b = str;
            m21950a(-1, 1);
        }

        @Override // com.beizi.fusion.AbstractC6263hn
        /* JADX INFO: renamed from: a */
        public void mo19658a(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (ScopeSlideView.this.f22863g == null || ScopeSlideView.this.f22862f == null) {
                return;
            }
            ScopeSlideView.this.f22863g.layout(iIntValue, ScopeSlideView.this.f22863g.getTop(), ScopeSlideView.this.f22863g.getWidth() + iIntValue, ScopeSlideView.this.f22863g.getBottom());
            if ("slideleft".equalsIgnoreCase(this.f22871b)) {
                ScopeSlideView.this.f22862f.layout(iIntValue, ScopeSlideView.this.f22862f.getTop(), ScopeSlideView.this.f22862f.getRight(), ScopeSlideView.this.f22862f.getBottom());
            } else {
                ScopeSlideView.this.f22862f.layout(ScopeSlideView.this.f22862f.getLeft(), ScopeSlideView.this.f22862f.getTop(), iIntValue, ScopeSlideView.this.f22862f.getBottom());
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.interaction.ScopeSlideView$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6020c extends AbstractC6263hn {

        /* JADX INFO: renamed from: b */
        private final String f22873b;

        public /* synthetic */ C6020c(ScopeSlideView scopeSlideView, int i, int i2, String str, RunnableC6018a runnableC6018a) {
            this(i, i2, str);
        }

        @Override // com.beizi.fusion.AbstractC6263hn
        /* JADX INFO: renamed from: a */
        public void mo19658a(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (ScopeSlideView.this.f22863g == null || ScopeSlideView.this.f22862f == null) {
                return;
            }
            ScopeSlideView.this.f22863g.layout(ScopeSlideView.this.f22863g.getLeft(), iIntValue, ScopeSlideView.this.f22863g.getRight(), ScopeSlideView.this.f22863g.getHeight() + iIntValue);
            if ("slideup".equalsIgnoreCase(this.f22873b)) {
                ScopeSlideView.this.f22862f.layout(ScopeSlideView.this.f22862f.getLeft(), iIntValue, ScopeSlideView.this.f22862f.getRight(), ScopeSlideView.this.f22862f.getBottom());
            } else {
                ScopeSlideView.this.f22862f.layout(ScopeSlideView.this.f22862f.getLeft(), ScopeSlideView.this.f22862f.getTop(), ScopeSlideView.this.f22862f.getRight(), iIntValue);
            }
        }

        private C6020c(int i, int i2, String str) {
            super(i, i2, 1000L);
            this.f22873b = str;
            m21950a(-1, 1);
        }
    }

    public ScopeSlideView(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m19656e() {
        AbstractC6263hn abstractC6263hn = this.f22864h;
        if (abstractC6263hn != null) {
            abstractC6263hn.m21953c();
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void fillContent(InterfaceC6309je.a aVar) {
        super.fillContent(aVar);
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.interaction.ScopeInteractionViewGroup, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m19647b();
        m19655d();
        m19657f();
        post(new RunnableC6018a());
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewPause(boolean z) {
        super.onViewPause(z);
        m19652c();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewResume(boolean z) {
        super.onViewResume(z);
        m19656e();
    }

    @Override // com.beizi.fusion.InterfaceC6365le
    public void setRenderWithDownload(boolean z) {
        this.f22868l = z;
    }

    @Override // com.beizi.fusion.InterfaceC6365le
    public void updateByInteractiveStatus(String str) {
        m19657f();
    }

    public ScopeSlideView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: renamed from: b */
    private void m19647b() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C5985R.layout.asnp_interaction_slide_view, (ViewGroup) null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        addView(viewInflate, layoutParams);
        this.f22869m = (RelativeLayout) viewInflate.findViewById(C5985R.id.guild_layout);
        this.f22862f = (ImageView) viewInflate.findViewById(C5985R.id.slide_basic_line);
        this.f22863g = (ImageView) viewInflate.findViewById(C5985R.id.slide_guide_icon);
        this.f22865i = (TextView) viewInflate.findViewById(C5985R.id.main_title);
        this.f22866j = (TextView) viewInflate.findViewById(C5985R.id.sub_title);
    }

    /* JADX INFO: renamed from: c */
    private void m19652c() {
        AbstractC6263hn abstractC6263hn = this.f22864h;
        if (abstractC6263hn != null) {
            abstractC6263hn.m21952b();
        }
    }

    /* JADX INFO: renamed from: d */
    private String m19654d(String str) {
        RenderModel renderModel = this.f23048b;
        return (renderModel == null || renderModel.getViewModel() == null) ? "" : m19641a(m19640a(this.f23048b.getViewModel().getInteractiveSubTitle()), str);
    }

    /* JADX INFO: renamed from: f */
    private void m19657f() {
        String strM19651c = m19651c("Normal");
        if (this.f22865i != null) {
            if (TextUtils.isEmpty(strM19651c)) {
                this.f22865i.setVisibility(8);
            } else {
                this.f22865i.setText(strM19651c);
            }
        }
        String strM19654d = m19654d("Normal");
        if (this.f22866j != null) {
            if (TextUtils.isEmpty(strM19654d)) {
                this.f22866j.setVisibility(8);
            } else {
                this.f22866j.setText(strM19654d);
            }
        }
    }

    public ScopeSlideView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: renamed from: a */
    private int m19639a(TextView textView) {
        if (textView == null || textView.getVisibility() == 8) {
            return 0;
        }
        return C6094bm.a.m20267a(getContext(), textView);
    }

    public ScopeSlideView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    /* JADX INFO: renamed from: c */
    private String m19651c(String str) {
        RenderModel renderModel = this.f23048b;
        if (renderModel != null && renderModel.getViewModel() != null) {
            return m19641a(m19640a(this.f23048b.getViewModel().getInteractiveTitle()), str);
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19643a(ViewGroup.LayoutParams layoutParams) {
        RenderModel renderModel;
        if (layoutParams == null || (renderModel = this.f23048b) == null || renderModel.getInteractionModel() == null) {
            return;
        }
        int iM19639a = (layoutParams.height - m19639a(this.f22865i)) - m19639a(this.f22866j);
        String animationType = this.f23048b.getViewModel().getAnimationType();
        this.f22867k = animationType;
        if (TextUtils.isEmpty(animationType)) {
            this.f22867k = "slideup";
        }
        ViewGroup.LayoutParams layoutParams2 = this.f22869m.getLayoutParams();
        layoutParams2.width = layoutParams.width;
        layoutParams2.height = iM19639a;
        if (!TextUtils.isEmpty(this.f22867k)) {
            if (m19649b(this.f22867k) && "slidedown".equalsIgnoreCase(this.f22867k)) {
                this.f22862f.setRotation(180.0f);
            }
            if (m19646a(this.f22867k)) {
                if ("slideright".equalsIgnoreCase(this.f22867k)) {
                    this.f22862f.setRotation(90.0f);
                }
                if ("slideleft".equalsIgnoreCase(this.f22867k)) {
                    this.f22862f.setRotation(270.0f);
                }
            }
        }
        this.f22869m.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: renamed from: d */
    private void m19655d() {
        if (this.f23048b.getViewModel() != null) {
            String textColor = this.f23048b.getViewModel().getTextColor();
            if (!AbstractC6531qo.m24040d(textColor)) {
                textColor = "#FFFFFFFF";
            }
            int fontSize = this.f23048b.getViewModel().getFontSize();
            if (fontSize == 0) {
                fontSize = 20;
            }
            TextView textView = this.f22865i;
            if (textView != null) {
                textView.setTextColor(Color.parseColor(textColor));
                this.f22865i.setTextSize(2, fontSize);
                this.f22865i.setShadowLayer(5.0f, 4.0f, 4.0f, Color.parseColor("#8C000000"));
            }
            TextView textView2 = this.f22866j;
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor(textColor));
                this.f22866j.setTextSize(2, fontSize - 4);
                this.f22866j.setShadowLayer(5.0f, 4.0f, 4.0f, Color.parseColor("#8C000000"));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m19649b(String str) {
        return "slidedown".equalsIgnoreCase(str) || "slideup".equalsIgnoreCase(str);
    }

    /* JADX INFO: renamed from: a */
    private boolean m19646a(String str) {
        return "slideleft".equalsIgnoreCase(str) || "slideright".equalsIgnoreCase(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m19642a() {
        int bottom;
        int top2;
        int bottom2;
        int height;
        int i;
        int i2;
        String str = this.f22867k;
        int iHashCode = str.hashCode();
        if (iHashCode != -2119261172) {
            if (iHashCode == -795991597) {
                str.equals("slidedown");
            } else if (iHashCode != -795763400) {
                if (iHashCode == 1106799371 && str.equals("slideright")) {
                    bottom = this.f22862f.getLeft();
                    bottom2 = this.f22862f.getRight();
                    height = this.f22863g.getWidth();
                }
            } else if (str.equals("slideleft")) {
                bottom = this.f22862f.getRight() - this.f22863g.getWidth();
                top2 = this.f22862f.getLeft();
                i = bottom;
                i2 = top2;
                if ("slideleft".equalsIgnoreCase(this.f22867k) || "slideright".equalsIgnoreCase(this.f22867k)) {
                    this.f22864h = new C6019b(i, i2, this.f22867k);
                }
                if (!"slideup".equalsIgnoreCase(this.f22867k) || "slidedown".equalsIgnoreCase(this.f22867k)) {
                    this.f22864h = new C6020c(this, i, i2, this.f22867k, null);
                }
                return;
            }
            bottom = this.f22862f.getTop();
            bottom2 = this.f22862f.getBottom();
            height = this.f22863g.getHeight();
        } else {
            if (str.equals("slideup")) {
                bottom = this.f22862f.getBottom() - this.f22863g.getHeight();
                top2 = this.f22862f.getTop();
                i = bottom;
                i2 = top2;
                if ("slideleft".equalsIgnoreCase(this.f22867k)) {
                    this.f22864h = new C6019b(i, i2, this.f22867k);
                }
                if ("slideup".equalsIgnoreCase(this.f22867k)) {
                }
                this.f22864h = new C6020c(this, i, i2, this.f22867k, null);
            }
            bottom = this.f22862f.getTop();
            bottom2 = this.f22862f.getBottom();
            height = this.f22863g.getHeight();
        }
        top2 = bottom2 - height;
        i = bottom;
        i2 = top2;
        if ("slideleft".equalsIgnoreCase(this.f22867k)) {
        }
        if ("slideup".equalsIgnoreCase(this.f22867k)) {
        }
        this.f22864h = new C6020c(this, i, i2, this.f22867k, null);
    }

    /* JADX INFO: renamed from: a */
    private String m19641a(StatusParamModel statusParamModel, String str) {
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
    private StatusParamModel m19640a(StatusTitleModel statusTitleModel) {
        if (statusTitleModel == null) {
            return null;
        }
        if (this.f22868l) {
            return statusTitleModel.getDownload();
        }
        return statusTitleModel.getNormal();
    }
}
