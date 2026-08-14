package com.kwad.components.p890ad.splashscreen.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.kwad.components.p890ad.splashscreen.local.SplashSkipViewModel;
import com.kwad.components.p890ad.splashscreen.p967b.C13488a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class SkipView extends LinearLayout implements InterfaceC13559b {

    /* JADX INFO: renamed from: Lf */
    private InterfaceC13556a f58357Lf;

    /* JADX INFO: renamed from: Lr */
    private Runnable f58358Lr;

    /* JADX INFO: renamed from: MV */
    private final C13557b f58359MV;

    /* JADX INFO: renamed from: MW */
    private View f58360MW;

    /* JADX INFO: renamed from: MX */
    private TextView f58361MX;

    /* JADX INFO: renamed from: MY */
    private TextView f58362MY;

    /* JADX INFO: renamed from: MZ */
    private int f58363MZ;

    /* JADX INFO: renamed from: rp */
    private boolean f58364rp;

    /* JADX INFO: renamed from: wV */
    private boolean f58365wV;

    /* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.widget.SkipView$a */
    public interface InterfaceC13556a {
        /* JADX INFO: renamed from: ay */
        void mo62451ay(int i);

        /* JADX INFO: renamed from: mA */
        void mo62452mA();

        /* JADX INFO: renamed from: mB */
        void mo62453mB();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ax */
    public void m62889ax(int i) {
        InterfaceC13556a interfaceC13556a = this.f58357Lf;
        if (interfaceC13556a != null) {
            interfaceC13556a.mo62451ay(i);
        }
    }

    public SkipView(Context context) {
        this(context, null);
    }

    public SkipView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkipView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(C15668m.wrapContextIfNeed(context), attributeSet, i);
        this.f58359MV = new C13557b((byte) 0);
        this.f58363MZ = -1;
        this.f58364rp = false;
        this.f58365wV = true;
        this.f58358Lr = new Runnable() { // from class: com.kwad.components.ad.splashscreen.widget.SkipView.1
            @Override // java.lang.Runnable
            public final void run() {
                if (SkipView.this.f58364rp) {
                    SkipView.this.postDelayed(this, 300L);
                    return;
                }
                SkipView skipView = SkipView.this;
                skipView.m62885a(skipView.f58359MV);
                SkipView skipView2 = SkipView.this;
                skipView2.m62889ax(skipView2.f58359MV.f58371Nd - SkipView.this.f58359MV.f58368Lm);
                if (SkipView.this.f58359MV.m62912oi()) {
                    if (SkipView.this.f58357Lf != null) {
                        SkipView.this.f58357Lf.mo62453mB();
                    }
                } else {
                    SkipView.this.postDelayed(this, 1000L);
                    C13557b.m62903d(SkipView.this.f58359MV);
                }
            }
        };
        init();
    }

    private void init() {
        setOrientation(0);
        C15668m.inflate(getContext(), C14385R.layout.ksad_skip_view, this);
        this.f58361MX = (TextView) findViewById(C14385R.id.ksad_skip_view_skip);
        this.f58362MY = (TextView) findViewById(C14385R.id.ksad_skip_view_timer);
        this.f58360MW = findViewById(C14385R.id.ksad_skip_view_divider);
        setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.widget.SkipView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (SkipView.this.f58357Lf != null) {
                    SkipView.this.f58357Lf.mo62452mA();
                }
            }
        });
        setSkipBtnVisible(true);
        setTimerBtnVisible(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62885a(C13557b c13557b) {
        if (c13557b == null) {
            return;
        }
        if (this.f58361MX != null) {
            if (c13557b.f58369Nb != null) {
                this.f58361MX.setText(c13557b.f58369Nb);
            }
            this.f58361MX.setVisibility(this.f58359MV.f58372Ne ? 0 : 8);
        }
        String strM62911oh = c13557b.m62911oh();
        TextView textView = this.f58362MY;
        if (textView != null) {
            if (strM62911oh != null) {
                textView.setText(strM62911oh);
            }
            this.f58362MY.setVisibility(this.f58359MV.f58373Nf ? 0 : 8);
        }
        if (this.f58360MW != null) {
            boolean zM62908oj = this.f58359MV.m62908oj();
            this.f58360MW.setVisibility(zM62908oj ? 0 : 8);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                if (!zM62908oj) {
                    layoutParams.width = -2;
                    invalidate();
                    return;
                }
                int i = this.f58363MZ;
                if (i > 0) {
                    layoutParams.width = i;
                    invalidate();
                }
            }
        }
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.InterfaceC13559b
    /* JADX INFO: renamed from: B */
    public final void mo62845B(AdInfo adInfo) {
        if (C15132a.m68879bi(adInfo)) {
            return;
        }
        m62893gb();
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.InterfaceC13559b
    /* JADX INFO: renamed from: C */
    public final void mo62846C(AdInfo adInfo) {
        if (this.f58365wV) {
            m62895og();
        }
        if (C15132a.m68879bi(adInfo)) {
            return;
        }
        m62894gc();
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.InterfaceC13559b
    /* JADX INFO: renamed from: aA */
    public final int mo62848aA(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = C14445a.m66635a(getContext(), 35.0f);
        int width = getWidth();
        setLayoutParams(layoutParams);
        return width;
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.InterfaceC13559b
    public void setOnViewListener(InterfaceC13556a interfaceC13556a) {
        this.f58357Lf = interfaceC13556a;
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.InterfaceC13559b
    /* JADX INFO: renamed from: a */
    public final void mo62847a(SplashSkipViewModel splashSkipViewModel, AdInfo adInfo) {
        this.f58365wV = C15132a.m68908cK(adInfo);
        setTimerPrefixText(C14969e.m68207a(C13488a.f57852Hk));
        setTimerSecond(splashSkipViewModel.skipSecond);
        if (!C15132a.m68879bi(adInfo)) {
            m62890az();
        }
        setSkipText(C15132a.m68952cz(adInfo));
        setVisibility(8);
        m62884D(adInfo);
    }

    @Override // com.kwad.components.p890ad.splashscreen.widget.InterfaceC13559b
    /* JADX INFO: renamed from: cw */
    public final void mo62849cw() {
        if (getHandler() != null) {
            getHandler().removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: D */
    private void m62884D(AdInfo adInfo) {
        setTimerBtnVisible(C15132a.m68909cL(adInfo));
    }

    public void setSkipBtnVisible(boolean z) {
        this.f58359MV.f58372Ne = z;
        m62885a(this.f58359MV);
    }

    public void setTimerBtnVisible(boolean z) {
        this.f58359MV.f58373Nf = z;
        m62885a(this.f58359MV);
    }

    public void setTimerPrefixText(String str) {
        this.f58359MV.f58370Nc = str;
        m62885a(this.f58359MV);
    }

    public void setTimerSecond(int i) {
        this.f58359MV.m62909aD(i);
        m62885a(this.f58359MV);
    }

    public void setSkipText(String str) {
        this.f58359MV.f58369Nb = str;
        m62885a(this.f58359MV);
    }

    /* JADX INFO: renamed from: ag */
    public final void m62896ag(String str) {
        if (str == null) {
            return;
        }
        this.f58359MV.m62910ag(str);
        m62885a(this.f58359MV);
    }

    /* JADX INFO: renamed from: az */
    private void m62890az() {
        m62885a(this.f58359MV);
        post(this.f58358Lr);
    }

    /* JADX INFO: renamed from: og */
    private void m62895og() {
        if (getVisibility() == 0) {
            return;
        }
        setVisibility(0);
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(500L).start();
    }

    /* JADX INFO: renamed from: gb */
    private void m62893gb() {
        this.f58364rp = true;
    }

    /* JADX INFO: renamed from: gc */
    private void m62894gc() {
        this.f58364rp = false;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.f58363MZ = layoutParams.width;
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.widget.SkipView$b */
    public static class C13557b {

        /* JADX INFO: renamed from: Lm */
        private int f58368Lm;

        /* JADX INFO: renamed from: Nb */
        private String f58369Nb;

        /* JADX INFO: renamed from: Nc */
        private String f58370Nc;

        /* JADX INFO: renamed from: Nd */
        private int f58371Nd;

        /* JADX INFO: renamed from: Ne */
        private boolean f58372Ne;

        /* JADX INFO: renamed from: Nf */
        private boolean f58373Nf;

        private C13557b() {
            this.f58369Nb = "跳过";
            this.f58370Nc = "";
            this.f58371Nd = 5;
            this.f58368Lm = 5;
            this.f58372Ne = true;
            this.f58373Nf = true;
        }

        public /* synthetic */ C13557b(byte b) {
            this();
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ int m62903d(C13557b c13557b) {
            int i = c13557b.f58368Lm;
            c13557b.f58368Lm = i - 1;
            return i;
        }

        /* JADX INFO: renamed from: oh */
        public final String m62911oh() {
            int i = this.f58368Lm;
            if (i < 0) {
                return this.f58370Nc;
            }
            if (i == 0) {
                return this.f58370Nc + 1;
            }
            return this.f58370Nc + this.f58368Lm;
        }

        /* JADX INFO: renamed from: oi */
        public final boolean m62912oi() {
            return this.f58368Lm <= 0;
        }

        /* JADX INFO: renamed from: aD */
        public final void m62909aD(int i) {
            this.f58371Nd = i;
            this.f58368Lm = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: oj */
        public boolean m62908oj() {
            return this.f58372Ne && this.f58373Nf;
        }

        /* JADX INFO: renamed from: ag */
        public final void m62910ag(String str) {
            this.f58368Lm = -1;
            this.f58370Nc = str;
        }
    }
}
