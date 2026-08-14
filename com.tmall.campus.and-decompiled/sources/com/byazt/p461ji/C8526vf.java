package com.byazt.p461ji;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.byazt.p283bm.C7247i;
import com.byazt.p283bm.InterfaceC7249vf;
import com.byazt.p365ff.RoundImageView;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p413hl.C8138vf;
import com.byazt.p461ji.YogaLayout;
import com.byazt.p537nb.InterfaceC9099mj;
import com.byazt.p583pg.AbstractC9458fo;
import com.byazt.p583pg.EnumC9457dt;
import com.byazt.p583pg.EnumC9460h;
import com.byazt.p583pg.EnumC9461i;
import com.byazt.p583pg.EnumC9462ju;
import com.byazt.p583pg.EnumC9466vf;
import com.byazt.p583pg.EnumC9467w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.ji.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 255, 16})
public class C8526vf extends C8138vf<YogaLayout> {

    /* JADX INFO: renamed from: fk */
    public EnumC9460h f37530fk;

    /* JADX INFO: renamed from: gm */
    public AbstractC9458fo f37531gm;

    /* JADX INFO: renamed from: lz */
    public EnumC9461i f37532lz;

    /* JADX INFO: renamed from: st */
    public EnumC9467w f37533st;

    /* JADX INFO: renamed from: ud */
    public EnumC9466vf f37534ud;

    /* JADX INFO: renamed from: wm */
    public EnumC9466vf f37535wm;

    public C8526vf(Context context) {
        super(context);
        this.f37532lz = EnumC9461i.ROW;
        this.f37530fk = EnumC9460h.NO_WRAP;
        this.f37533st = EnumC9467w.FLEX_START;
        EnumC9466vf enumC9466vf = EnumC9466vf.STRETCH;
        this.f37534ud = enumC9466vf;
        this.f37535wm = enumC9466vf;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: au, reason: merged with bridge method [inline-methods] */
    public YogaLayout mo29260vf() {
        YogaLayout yogaLayout = new YogaLayout(this.f35222a);
        yogaLayout.m39057vf(this);
        this.f37531gm = yogaLayout.getYogaNode();
        return yogaLayout;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: ww */
    public void mo36733ww() {
        ImageView.ScaleType scaleType;
        if (this.f35278m) {
            InterfaceC9099mj interfaceC9099mj = this.f35330xz;
            if (interfaceC9099mj != null) {
                interfaceC9099mj.mo42678vf();
            }
            C7247i.m29957vf().m29959a().mo29972vf(this.f35252g, this.f35223ab, new InterfaceC7249vf.vf() { // from class: com.byazt.ji.vf.1
                @Override // com.byazt.p283bm.InterfaceC7249vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo27550vf(Bitmap bitmap) {
                    if (bitmap == null) {
                        if (C8526vf.this.f35330xz != null) {
                            InterfaceC9099mj interfaceC9099mj2 = C8526vf.this.f35330xz;
                            C8526vf c8526vf = C8526vf.this;
                            interfaceC9099mj2.mo42677a(c8526vf, c8526vf.f35223ab);
                            return;
                        }
                        return;
                    }
                    if (C8526vf.this.f35330xz != null) {
                        InterfaceC9099mj interfaceC9099mj3 = C8526vf.this.f35330xz;
                        C8526vf c8526vf2 = C8526vf.this;
                        interfaceC9099mj3.mo42679vf(c8526vf2, c8526vf2.f35223ab);
                    }
                    final Bitmap bitmapM34338vf = C7798y.m34338vf(C8526vf.this.f35222a, bitmap, (int) C8526vf.this.f35246f);
                    if (bitmapM34338vf != null) {
                        C7798y.m34340vf(new Runnable() { // from class: com.byazt.ji.vf.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                C8526vf.this.mo36713vf(new BitmapDrawable(bitmapM34338vf));
                            }
                        });
                    }
                }
            });
            return;
        }
        InterfaceC9099mj interfaceC9099mj2 = this.f35330xz;
        if (interfaceC9099mj2 != null) {
            interfaceC9099mj2.mo42678vf();
        }
        RoundImageView roundImageView = new RoundImageView(this.f35222a);
        C7247i.m29957vf().m29959a().mo29970vf(this.f35252g, this.f35223ab, roundImageView, this.f35261i.getWidth(), this.f35261i.getHeight(), new InterfaceC7249vf.vf() { // from class: com.byazt.ji.vf.2
            @Override // com.byazt.p283bm.InterfaceC7249vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo27550vf(Bitmap bitmap) {
                if (bitmap == null) {
                    if (C8526vf.this.f35330xz != null) {
                        InterfaceC9099mj interfaceC9099mj3 = C8526vf.this.f35330xz;
                        C8526vf c8526vf = C8526vf.this;
                        interfaceC9099mj3.mo42677a(c8526vf, c8526vf.f35223ab);
                        return;
                    }
                    return;
                }
                if (C8526vf.this.f35330xz != null) {
                    InterfaceC9099mj interfaceC9099mj4 = C8526vf.this.f35330xz;
                    C8526vf c8526vf2 = C8526vf.this;
                    interfaceC9099mj4.mo42679vf(c8526vf2, c8526vf2.f35223ab);
                }
            }
        });
        if (!this.f35269k || (scaleType = this.f35281mp) == ImageView.ScaleType.FIT_XY) {
            roundImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            roundImageView.setScaleType(scaleType);
        }
        roundImageView.setCornerRadius(this.f35230bp);
        YogaLayout.C8525vf c8525vf = new YogaLayout.C8525vf(-1, -1);
        c8525vf.m39074w(EnumC9462ju.ABSOLUTE.m45148vf());
        c8525vf.m39070mj(0.0f);
        c8525vf.m39075y(0.0f);
        T t = this.f35261i;
        if (t instanceof YogaLayout) {
            ((YogaLayout) t).addView(roundImageView, 0, c8525vf);
            m39095vf(roundImageView);
        }
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo36713vf(Drawable drawable) {
        ImageView.ScaleType scaleType;
        RoundImageView roundImageView = new RoundImageView(this.f35222a);
        roundImageView.setImageDrawable(drawable);
        if (!this.f35269k || (scaleType = this.f35281mp) == ImageView.ScaleType.FIT_XY) {
            roundImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            roundImageView.setScaleType(scaleType);
        }
        roundImageView.setCornerRadius(this.f35230bp);
        YogaLayout.C8525vf c8525vf = new YogaLayout.C8525vf(-1, -1);
        c8525vf.m39074w(EnumC9462ju.ABSOLUTE.m45148vf());
        c8525vf.m39070mj(0.0f);
        c8525vf.m39075y(0.0f);
        T t = this.f35261i;
        if (t instanceof YogaLayout) {
            ((YogaLayout) t).addView(roundImageView, 0, c8525vf);
            m39095vf(roundImageView);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m39095vf(final RoundImageView roundImageView) {
        this.f35261i.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.ji.vf.3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                AbstractC9458fo abstractC9458foM39055vf;
                if (C8526vf.this.f35261i == null || (abstractC9458foM39055vf = ((YogaLayout) C8526vf.this.f35261i).m39055vf(roundImageView)) == null) {
                    return;
                }
                int width = C8526vf.this.f35261i.getWidth();
                abstractC9458foM39055vf.mo26415dt(width);
                int height = C8526vf.this.f35261i.getHeight();
                abstractC9458foM39055vf.mo26448w(height);
                roundImageView.setCornerRadius(C8526vf.this.f35230bp);
                C8526vf.this.f35261i.requestLayout();
                if (width > 0 || height > 0) {
                    C8526vf.this.f35261i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
        });
    }

    @Override // com.byazt.p413hl.C8138vf, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        this.f37531gm.mo26439vf(this.f37532lz);
        this.f37531gm.mo26438vf(this.f37530fk);
        this.f37531gm.mo26444vf(this.f37533st);
        this.f37531gm.mo26443vf(this.f37534ud);
        this.f37531gm.mo26430t(this.f37535wm);
        this.f37531gm.mo26446vf(true);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: l */
    public void mo36688l() {
        if (this.f35285n) {
            this.f37531gm.mo26411a(EnumC9457dt.ALL, this.f35326ww);
        }
        if (this.f35299r) {
            this.f37531gm.mo26411a(EnumC9457dt.LEFT, this.f35310td);
        }
        if (this.f35302s) {
            this.f37531gm.mo26411a(EnumC9457dt.RIGHT, this.f35336yz);
        }
        if (this.f35328xj) {
            this.f37531gm.mo26411a(EnumC9457dt.TOP, this.f35279mg);
        }
        if (this.f35248fj) {
            this.f37531gm.mo26411a(EnumC9457dt.BOTTOM, this.f35254gn);
        }
    }

    @Override // com.byazt.p413hl.C8138vf
    /* JADX INFO: renamed from: vf */
    public void mo29939vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        super.mo29939vf(abstractViewOnTouchListenerC8137t);
    }

    @Override // com.byazt.p413hl.C8138vf
    /* JADX INFO: renamed from: vf */
    public void mo29940vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, ViewGroup.LayoutParams layoutParams) {
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        ((C8138vf) this).f35347vf.add(abstractViewOnTouchListenerC8137t);
        View viewM36677g = abstractViewOnTouchListenerC8137t.m36677g();
        if (viewM36677g != null) {
            ((YogaLayout) this.f35261i).addView(viewM36677g, layoutParams);
        }
    }

    @Override // com.byazt.p413hl.C8138vf
    /* JADX INFO: renamed from: dd, reason: merged with bridge method [inline-methods] */
    public vf mo36741y() {
        return new vf(this);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "alignItems":
                this.f37534ud = EnumC9466vf.m45154vf(str2);
                break;
            case "flexDirection":
                this.f37532lz = EnumC9461i.m45143vf(str2);
                break;
            case "alignContent":
                this.f37535wm = EnumC9466vf.m45154vf(str2);
                break;
            case "flexWrap":
                this.f37530fk = EnumC9460h.m45139vf(str2);
                break;
            case "justifyContent":
                this.f37533st = EnumC9467w.m45158vf(str2);
                break;
        }
    }

    /* JADX INFO: renamed from: xp */
    public EnumC9461i m39101xp() {
        return this.f37532lz;
    }

    /* JADX INFO: renamed from: com.byazt.ji.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 255, 303})
    public static class vf extends C8138vf.vf {

        /* JADX INFO: renamed from: ab */
        public boolean f37542ab;

        /* JADX INFO: renamed from: bp */
        public boolean f37543bp;

        /* JADX INFO: renamed from: f */
        public boolean f37544f;

        /* JADX INFO: renamed from: fj */
        public int f37545fj;

        /* JADX INFO: renamed from: gn */
        public float f37546gn;

        /* JADX INFO: renamed from: k */
        public boolean f37547k;

        /* JADX INFO: renamed from: m */
        public boolean f37548m;

        /* JADX INFO: renamed from: mg */
        public int f37549mg;

        /* JADX INFO: renamed from: mp */
        public boolean f37550mp;

        /* JADX INFO: renamed from: n */
        public int f37551n;

        /* JADX INFO: renamed from: po */
        public float f37552po;

        /* JADX INFO: renamed from: r */
        public int f37553r;

        /* JADX INFO: renamed from: s */
        public int f37554s;

        /* JADX INFO: renamed from: td */
        public float f37555td;

        /* JADX INFO: renamed from: ww */
        public int f37556ww;

        /* JADX INFO: renamed from: xj */
        public int f37557xj;

        /* JADX INFO: renamed from: yz */
        public float f37558yz;

        public vf(C8138vf c8138vf) {
            super(c8138vf);
            this.f37556ww = 1;
            this.f37555td = 0.0f;
            this.f37558yz = 1.0f;
            this.f37549mg = EnumC9466vf.AUTO.m45155vf();
            this.f37546gn = -1.0f;
            this.f37551n = EnumC9462ju.RELATIVE.m45148vf();
        }

        @Override // com.byazt.p413hl.C8138vf.vf
        /* JADX INFO: renamed from: vf */
        public void mo36743vf(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            super.mo36743vf(context, str, str2);
            str.hashCode();
            switch (str) {
                case "flexBasis":
                    this.f37542ab = true;
                    float fM34321vf = C7795t.m34321vf(str2, -1.0f);
                    this.f37546gn = fM34321vf;
                    this.f37546gn = C7798y.m34335vf(context, fM34321vf);
                    break;
                case "bottom":
                    this.f37544f = true;
                    this.f37554s = (int) C7798y.m34335vf(context, C7795t.m34322vf(str2, 0));
                    break;
                case "top":
                    this.f37550mp = true;
                    this.f37553r = (int) C7798y.m34335vf(context, C7795t.m34322vf(str2, 0));
                    break;
                case "left":
                    this.f37548m = true;
                    this.f37557xj = (int) C7798y.m34335vf(context, C7795t.m34322vf(str2, 0));
                    break;
                case "order":
                    this.f37556ww = C7795t.m34322vf(str2, 1);
                    break;
                case "ratio":
                    this.f37543bp = true;
                    this.f37552po = C7795t.m34321vf(str2, 0.0f);
                    break;
                case "right":
                    this.f37547k = true;
                    this.f37545fj = (int) C7798y.m34335vf(context, C7795t.m34322vf(str2, 0));
                    break;
                case "position":
                    this.f37551n = EnumC9462ju.m45147vf(str2).m45148vf();
                    break;
                case "flexShrink":
                    this.f37558yz = C7795t.m34321vf(str2, 1.0f);
                    break;
                case "flexGrow":
                    this.f37555td = C7795t.m34321vf(str2, 0.0f);
                    break;
                case "alignSelf":
                    this.f37549mg = EnumC9466vf.m45154vf(str2).m45155vf();
                    break;
            }
        }

        @Override // com.byazt.p413hl.C8138vf.vf
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public YogaLayout.C8525vf mo36742vf() {
            m39102dt();
            YogaLayout.C8525vf c8525vf = new YogaLayout.C8525vf((int) this.f35369vf, (int) this.f35348a);
            c8525vf.m39068l((int) (this.f35349c ? this.f35370w : this.f35357i));
            c8525vf.m39065h((int) (this.f35363ot ? this.f35362mj : this.f35357i));
            c8525vf.m39076z((int) (this.f35350cp ? this.f35371y : this.f35357i));
            c8525vf.m39067ju((int) (this.f35364p ? this.f35355g : this.f35357i));
            c8525vf.m39073vf(this.f37556ww);
            c8525vf.m39066i(this.f37549mg);
            c8525vf.m39060a(this.f37555td);
            c8525vf.m39072t(this.f37558yz);
            c8525vf.m39071qa(this.f35367t);
            c8525vf.m39061cz(this.f35352dt);
            if (this.f37542ab) {
                c8525vf.m39062dt(this.f37546gn);
            }
            c8525vf.m39074w(this.f37551n);
            if (this.f37550mp) {
                c8525vf.m39070mj(this.f37553r);
            }
            if (this.f37544f) {
                c8525vf.m39064g(this.f37554s);
            }
            if (this.f37548m) {
                c8525vf.m39075y(this.f37557xj);
            }
            if (this.f37547k) {
                c8525vf.m39063fo(this.f37545fj);
            }
            if (this.f37543bp && m39104t()) {
                float f = this.f37552po;
                if (f > 0.0f) {
                    c8525vf.m39069lg(f);
                    c8525vf.m39072t(0.0f);
                    c8525vf.m39060a(0.0f);
                }
            }
            return c8525vf;
        }

        /* JADX INFO: renamed from: t */
        public boolean m39104t() {
            float f = this.f35369vf;
            if (f == -1.0f && this.f35348a == -1.0f) {
                return false;
            }
            return f == -2.0f || this.f35348a == -2.0f;
        }

        /* JADX INFO: renamed from: dt */
        private void m39102dt() {
            C8138vf c8138vf = this.f35365pw;
            if (c8138vf instanceof C8526vf) {
                if (((C8526vf) c8138vf).m39101xp() == EnumC9461i.ROW && this.f35365pw.m36702s() == -2 && this.f35369vf == -1.0f && !this.f35365pw.m36666bp()) {
                    this.f35369vf = -2.0f;
                    this.f37558yz = 1.0f;
                    this.f37555td = 1.0f;
                    this.f37542ab = true;
                    this.f37546gn = -1.0f;
                }
                if (((C8526vf) this.f35365pw).m39101xp() == EnumC9461i.COLUMN && this.f35365pw.m36734xj() == -2 && this.f35348a == -1.0f && !this.f35365pw.m36666bp()) {
                    this.f35348a = -2.0f;
                    this.f37558yz = 1.0f;
                    this.f37555td = 1.0f;
                    this.f37542ab = true;
                    this.f37546gn = -1.0f;
                }
            }
        }

        @Override // com.byazt.p413hl.C8138vf.vf
        public String toString() {
            return "LayoutParams{mOrder=" + this.f37556ww + ", mFlexGrow=" + this.f37555td + ", mFlexShrink=" + this.f37558yz + ", mAlignSelf=" + this.f37549mg + ", mFlexBasis=" + this.f37546gn + ", mPosition=" + this.f37551n + ", mTop=" + this.f37553r + ", mBottom=" + this.f37554s + ", mLeft=" + this.f37557xj + ", mRight=" + this.f37545fj + DinamicTokenizer.TokenRBR;
        }
    }
}
