package com.byazt.p413hl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p369fl.C7798y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamic.property.DAttrConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.hl.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT, 16})
public class C8138vf<E extends ViewGroup> extends AbstractViewOnTouchListenerC8137t {

    /* JADX INFO: renamed from: vf */
    public List<AbstractViewOnTouchListenerC8137t<View>> f35347vf;

    public C8138vf(Context context) {
        this(context, null);
    }

    public C8138vf(Context context, C8138vf c8138vf) {
        super(context, c8138vf);
        this.f35347vf = new ArrayList();
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
    }

    /* JADX INFO: renamed from: vf */
    public void mo29939vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        this.f35347vf.add(abstractViewOnTouchListenerC8137t);
        View viewM36677g = abstractViewOnTouchListenerC8137t.m36677g();
        if (viewM36677g != null) {
            ((ViewGroup) this.f35261i).addView(viewM36677g);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void mo29940vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, ViewGroup.LayoutParams layoutParams) {
        if (abstractViewOnTouchListenerC8137t == null) {
            return;
        }
        this.f35347vf.add(abstractViewOnTouchListenerC8137t);
        View viewM36677g = abstractViewOnTouchListenerC8137t.m36677g();
        if (viewM36677g != null) {
            ((ViewGroup) this.f35261i).addView(viewM36677g, layoutParams);
        }
    }

    /* JADX INFO: renamed from: mj */
    public List<AbstractViewOnTouchListenerC8137t<View>> m36740mj() {
        return this.f35347vf;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public AbstractViewOnTouchListenerC8137t mo36711vf(String str) {
        AbstractViewOnTouchListenerC8137t<T> abstractViewOnTouchListenerC8137tM36670dt;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.f35337z)) {
            return this;
        }
        for (AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t : this.f35347vf) {
            if (abstractViewOnTouchListenerC8137t != null && (abstractViewOnTouchListenerC8137tM36670dt = abstractViewOnTouchListenerC8137t.m36670dt(str)) != 0) {
                return abstractViewOnTouchListenerC8137tM36670dt;
            }
        }
        return null;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public AbstractViewOnTouchListenerC8137t mo36659a(String str) {
        AbstractViewOnTouchListenerC8137t<T> abstractViewOnTouchListenerC8137tM36681i;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.f35272l)) {
            return this;
        }
        for (AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t : this.f35347vf) {
            if (abstractViewOnTouchListenerC8137t != null && (abstractViewOnTouchListenerC8137tM36681i = abstractViewOnTouchListenerC8137t.m36681i(str)) != 0) {
                return abstractViewOnTouchListenerC8137tM36681i;
            }
        }
        return null;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: t */
    public AbstractViewOnTouchListenerC8137t mo36704t(String str) {
        AbstractViewOnTouchListenerC8137t<T> abstractViewOnTouchListenerC8137tM36732w;
        if (!TextUtils.isEmpty(str) && m36675fo(str) != null) {
            return this;
        }
        for (AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t : this.f35347vf) {
            if (abstractViewOnTouchListenerC8137t != null && (abstractViewOnTouchListenerC8137tM36732w = abstractViewOnTouchListenerC8137t.m36732w(str)) != 0) {
                return abstractViewOnTouchListenerC8137tM36732w;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public vf mo36741y() {
        return new vf(this);
    }

    /* JADX INFO: renamed from: com.byazt.hl.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT, 303})
    public static class vf {

        /* JADX INFO: renamed from: c */
        public boolean f35349c;

        /* JADX INFO: renamed from: cp */
        public boolean f35350cp;

        /* JADX INFO: renamed from: cz */
        public boolean f35351cz;

        /* JADX INFO: renamed from: e */
        public ViewGroup.LayoutParams f35353e;

        /* JADX INFO: renamed from: fo */
        public float f35354fo;

        /* JADX INFO: renamed from: g */
        public float f35355g;

        /* JADX INFO: renamed from: h */
        public float f35356h;

        /* JADX INFO: renamed from: i */
        public float f35357i;

        /* JADX INFO: renamed from: jq */
        public boolean f35358jq;

        /* JADX INFO: renamed from: ju */
        public float f35359ju;

        /* JADX INFO: renamed from: l */
        public float f35360l;

        /* JADX INFO: renamed from: lg */
        public boolean f35361lg;

        /* JADX INFO: renamed from: mj */
        public float f35362mj;

        /* JADX INFO: renamed from: ot */
        public boolean f35363ot;

        /* JADX INFO: renamed from: p */
        public boolean f35364p;

        /* JADX INFO: renamed from: pw */
        public C8138vf f35365pw;

        /* JADX INFO: renamed from: qa */
        public boolean f35366qa;

        /* JADX INFO: renamed from: tn */
        public boolean f35368tn;

        /* JADX INFO: renamed from: w */
        public float f35370w;

        /* JADX INFO: renamed from: y */
        public float f35371y;

        /* JADX INFO: renamed from: z */
        public float f35372z;

        /* JADX INFO: renamed from: vf */
        public float f35369vf = -2.0f;

        /* JADX INFO: renamed from: a */
        public float f35348a = -2.0f;

        /* JADX INFO: renamed from: t */
        public float f35367t = 0.0f;

        /* JADX INFO: renamed from: dt */
        public float f35352dt = 0.0f;

        public vf(C8138vf c8138vf) {
            this.f35365pw = c8138vf;
        }

        /* JADX INFO: renamed from: vf */
        public void mo36743vf(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            str.hashCode();
            switch (str) {
                case "paddingLeft":
                    this.f35372z = C7798y.m34336vf(context, str2);
                    this.f35366qa = true;
                    break;
                case "minWidth":
                    this.f35367t = C7798y.m34336vf(context, str2);
                    break;
                case "height":
                    if (TextUtils.equals(str2, DAttrConstant.MATCH_PARENT)) {
                        this.f35348a = -1.0f;
                        break;
                    } else {
                        if (TextUtils.equals(str2, "wrap_content")) {
                            this.f35348a = -2.0f;
                        } else {
                            this.f35348a = C7798y.m34336vf(context, str2);
                        }
                        break;
                    }
                    break;
                case "margin":
                    this.f35357i = C7798y.m34336vf(context, str2);
                    break;
                case "marginTop":
                    this.f35371y = C7798y.m34336vf(context, str2);
                    this.f35350cp = true;
                    break;
                case "padding":
                    this.f35354fo = C7798y.m34336vf(context, str2);
                    this.f35361lg = true;
                    break;
                case "marginBottom":
                    this.f35355g = C7798y.m34336vf(context, str2);
                    this.f35364p = true;
                    break;
                case "minHeight":
                    this.f35352dt = C7798y.m34336vf(context, str2);
                    break;
                case "paddingTop":
                    this.f35360l = C7798y.m34336vf(context, str2);
                    this.f35358jq = true;
                    break;
                case "width":
                    if (TextUtils.equals(str2, DAttrConstant.MATCH_PARENT)) {
                        this.f35369vf = -1.0f;
                        break;
                    } else {
                        if (TextUtils.equals(str2, "wrap_content")) {
                            this.f35369vf = -2.0f;
                        } else {
                            this.f35369vf = C7798y.m34336vf(context, str2);
                        }
                        break;
                    }
                    break;
                case "paddingBottom":
                    this.f35356h = C7798y.m34336vf(context, str2);
                    this.f35368tn = true;
                    break;
                case "paddingRight":
                    this.f35359ju = C7798y.m34336vf(context, str2);
                    this.f35351cz = true;
                    break;
                case "marginRight":
                    this.f35362mj = C7798y.m34336vf(context, str2);
                    this.f35363ot = true;
                    break;
                case "marginLeft":
                    this.f35370w = C7798y.m34336vf(context, str2);
                    this.f35349c = true;
                    break;
            }
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.f35369vf + ", mHeight=" + this.f35348a + ", mMargin=" + this.f35357i + ", mMarginLeft=" + this.f35370w + ", mMarginRight=" + this.f35362mj + ", mMarginTop=" + this.f35371y + ", mMarginBottom=" + this.f35355g + ", mParams=" + this.f35353e + DinamicTokenizer.TokenRBR;
        }

        /* JADX INFO: renamed from: vf */
        public ViewGroup.LayoutParams mo36742vf() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) this.f35369vf, (int) this.f35348a);
            marginLayoutParams.leftMargin = (int) (this.f35349c ? this.f35370w : this.f35357i);
            marginLayoutParams.rightMargin = (int) (this.f35363ot ? this.f35362mj : this.f35357i);
            marginLayoutParams.topMargin = (int) (this.f35350cp ? this.f35371y : this.f35357i);
            marginLayoutParams.bottomMargin = (int) (this.f35364p ? this.f35355g : this.f35357i);
            return marginLayoutParams;
        }
    }
}
