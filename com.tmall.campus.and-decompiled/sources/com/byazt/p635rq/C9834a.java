package com.byazt.p635rq;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.GravityCompat;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7796vf;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.rq.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 74, 63})
public class C9834a extends AbstractViewOnTouchListenerC8137t<UGTextView> {

    /* JADX INFO: renamed from: ac */
    public float f44117ac;

    /* JADX INFO: renamed from: bm */
    public float f44118bm;

    /* JADX INFO: renamed from: bt */
    public float f44119bt;

    /* JADX INFO: renamed from: cm */
    @Deprecated
    public TextUtils.TruncateAt f44120cm;

    /* JADX INFO: renamed from: ef */
    public int f44121ef;

    /* JADX INFO: renamed from: fk */
    public float f44122fk;

    /* JADX INFO: renamed from: fy */
    public int f44123fy;

    /* JADX INFO: renamed from: gm */
    public int f44124gm;

    /* JADX INFO: renamed from: jl */
    public float f44125jl;

    /* JADX INFO: renamed from: kd */
    public int f44126kd;

    /* JADX INFO: renamed from: lz */
    public int f44127lz;

    /* JADX INFO: renamed from: rx */
    @Deprecated
    public float f44128rx;

    /* JADX INFO: renamed from: st */
    public float f44129st;

    /* JADX INFO: renamed from: tb */
    @Deprecated
    public float f44130tb;

    /* JADX INFO: renamed from: to */
    public TextUtils.TruncateAt f44131to;

    /* JADX INFO: renamed from: ud */
    public int f44132ud;

    /* JADX INFO: renamed from: uj */
    public boolean f44133uj;

    /* JADX INFO: renamed from: ut */
    public float f44134ut;

    /* JADX INFO: renamed from: vf */
    public String f44135vf;

    /* JADX INFO: renamed from: vi */
    public float f44136vi;

    /* JADX INFO: renamed from: wm */
    public int f44137wm;

    public C9834a(Context context) {
        super(context);
        this.f44127lz = -16777216;
        this.f44122fk = 12.0f;
        this.f44129st = -1.0f;
        this.f44137wm = Integer.MAX_VALUE;
        this.f44123fy = GravityCompat.START;
        this.f44131to = TextUtils.TruncateAt.END;
        this.f44136vi = -1.0f;
        this.f44125jl = 400.0f;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: mj, reason: merged with bridge method [inline-methods] */
    public UGTextView mo29260vf() {
        UGTextView uGTextView = new UGTextView(this.f35222a);
        uGTextView.m47239vf(this);
        return uGTextView;
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        if (TextUtils.equals("null", this.f44135vf)) {
            this.f44135vf = "";
        }
        m47247l(this.f44135vf);
        ((UGTextView) this.f35261i).setTextSize(1, this.f44122fk);
        ((UGTextView) this.f35261i).setTextColor(this.f44127lz);
        ((UGTextView) this.f35261i).setLines(this.f44124gm);
        ((UGTextView) this.f35261i).setMaxLines(this.f44137wm);
        ((UGTextView) this.f35261i).setGravity(this.f44123fy);
        ((UGTextView) this.f35261i).setIncludeFontPadding(false);
        ((UGTextView) this.f35261i).setMinTextSize(C7798y.m34335vf(this.f35222a, this.f44129st));
        m47250w(this.f44121ef);
        if (m36690mg()) {
            m47249vf(this.f44131to);
        } else {
            m47249vf(this.f44120cm);
        }
        if (this.f44136vi > 0.0f) {
            if (m36690mg()) {
                m47240au();
            } else {
                m47245y();
            }
        }
        int i = Build.VERSION.SDK_INT;
        ((UGTextView) this.f35261i).setBreakStrategy(0);
        if (m36690mg()) {
            if (this.f44133uj) {
                if (this.f44134ut <= 0.0f) {
                    this.f44134ut = 1.0E-5f;
                }
                ((UGTextView) this.f35261i).setShadowLayer(this.f44134ut, this.f44119bt, this.f44117ac, this.f44126kd);
            }
        } else {
            ((UGTextView) this.f35261i).setShadowLayer(this.f44134ut, this.f44130tb, this.f44128rx, this.f44126kd);
        }
        int i2 = this.f44132ud;
        if (i2 == 1) {
            ((UGTextView) this.f35261i).setTypeface(Typeface.DEFAULT, i2);
        } else if (i >= 28) {
            ((UGTextView) this.f35261i).setTypeface(Typeface.create(Typeface.DEFAULT, (int) this.f44125jl, i2 == 2));
        } else if (this.f44125jl >= 500.0f) {
            ((UGTextView) this.f35261i).setTypeface(Typeface.DEFAULT, 1);
        }
        if (C7798y.m34335vf(this.f35222a, this.f44122fk) > 0.0f) {
            ((UGTextView) this.f35261i).setLetterSpacing(this.f44118bm / C7798y.m34335vf(this.f35222a, this.f44122fk));
        }
    }

    /* JADX INFO: renamed from: y */
    private void m47245y() {
        ((UGTextView) this.f35261i).setLineSpacing(0.0f, this.f44136vi);
    }

    /* JADX INFO: renamed from: au */
    private void m47240au() {
        float f = this.f44136vi;
        if (f <= 3.0f) {
            ((UGTextView) this.f35261i).setLineSpacing(0.0f, f);
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            int iRound = Math.round(C7798y.m34335vf(this.f35222a, (f - (this.f44122fk * 1.2f)) / 2.0f));
            int paddingTop = ((UGTextView) this.f35261i).getPaddingTop() + iRound;
            int paddingBottom = ((UGTextView) this.f35261i).getPaddingBottom() + iRound;
            T t = this.f35261i;
            ((UGTextView) t).setPadding(((UGTextView) t).getPaddingLeft(), paddingTop, ((UGTextView) this.f35261i).getPaddingRight(), paddingBottom);
            ((UGTextView) this.f35261i).setLineHeight(Math.round(C7798y.m34335vf(this.f35222a, this.f44136vi)));
        }
    }

    /* JADX INFO: renamed from: l */
    public void m47247l(String str) {
        this.f44135vf = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals("null", str)) {
            this.f44135vf = "";
        }
        ((UGTextView) this.f35261i).setText(this.f44135vf);
    }

    /* JADX INFO: renamed from: w */
    public void m47250w(int i) {
        this.f44121ef = i;
        if (i == Integer.MAX_VALUE) {
            return;
        }
        ((UGTextView) this.f35261i).setPaintFlags(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m47249vf(TextUtils.TruncateAt truncateAt) {
        if (truncateAt == null) {
            return;
        }
        ((UGTextView) this.f35261i).setEllipsize(truncateAt);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "shadowRadius":
            case "shadowBlur":
                this.f44134ut = C7795t.m34321vf(str2, 0.0f);
                break;
            case "shadowColor":
                this.f44126kd = C7796vf.m34329vf(str2);
                this.f44133uj = true;
                break;
            case "shadowOffsetX":
                this.f44119bt = C7798y.m34335vf(this.f35222a, C7795t.m34321vf(str2, 0.0f));
                break;
            case "shadowOffsetY":
                this.f44117ac = C7798y.m34335vf(this.f35222a, C7795t.m34321vf(str2, 0.0f));
                break;
            case "textAlign":
                this.f44123fy = m47243lg(str2);
                break;
            case "textColor":
                this.f44127lz = C7796vf.m34329vf(str2);
                break;
            case "textStyle":
                this.f44132ud = m47241h(str2);
                break;
            case "textSize":
                this.f44122fk = C7795t.m34321vf(str2, 0.0f);
                break;
            case "textDecoration":
                this.f44121ef = m47244qa(str2);
                break;
            case "shadowDx":
                this.f44130tb = C7795t.m34321vf(str2, 0.0f);
                break;
            case "shadowDy":
                this.f44128rx = C7795t.m34321vf(str2, 0.0f);
                break;
            case "fontWeight":
                float fM34321vf = C7795t.m34321vf(str2, -1.0f);
                this.f44125jl = fM34321vf;
                if (fM34321vf < 1.0f || fM34321vf > 1000.0f) {
                    this.f44125jl = 400.0f;
                    break;
                }
                break;
            case "lineHeight":
                this.f44136vi = C7795t.m34321vf(str2, 1.0f);
                break;
            case "text":
                this.f44135vf = str2;
                break;
            case "lines":
                this.f44124gm = C7795t.m34322vf(str2, 0);
                break;
            case "ellipsis":
                this.f44131to = m47242ju(str2);
                break;
            case "minTextSize":
                this.f44129st = C7795t.m34321vf(str2, -1.0f);
                break;
            case "maxLines":
                int iM34322vf = C7795t.m34322vf(str2, Integer.MAX_VALUE);
                this.f44137wm = iM34322vf > 0 ? iM34322vf : Integer.MAX_VALUE;
                break;
            case "ellipsize":
                this.f44120cm = m47246z(str2);
                break;
            case "letterSpacing":
                this.f44118bm = C7798y.m34335vf(this.f35222a, C7795t.m34321vf(str2, 0.0f));
                break;
        }
    }

    /* JADX INFO: renamed from: z */
    private TextUtils.TruncateAt m47246z(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                this.f44120cm = TextUtils.TruncateAt.MIDDLE;
                break;
            case "end":
                this.f44120cm = TextUtils.TruncateAt.END;
                break;
            case "start":
                this.f44120cm = TextUtils.TruncateAt.START;
                break;
            default:
                this.f44120cm = null;
                break;
        }
        return this.f44120cm;
    }

    /* JADX INFO: renamed from: ju */
    private TextUtils.TruncateAt m47242ju(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m47241h(String str) {
        byte b;
        int iHashCode = str.hashCode();
        if (iHashCode != -1178781136) {
            if (iHashCode != -1039745817) {
                b = (iHashCode == 3029637 && str.equals("bold")) ? (byte) 0 : (byte) -1;
            } else if (str.equals("normal")) {
                b = 2;
            }
        } else if (str.equals("italic")) {
            b = 1;
        }
        if (b != 0) {
            return b != 1 ? 0 : 2;
        }
        return 1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: lg */
    private int m47243lg(String str) {
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    b = 0;
                }
                break;
            case -348726240:
                if (str.equals("center_vertical")) {
                    b = 1;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    b = 2;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    b = 3;
                }
                break;
            case 1063616078:
                if (str.equals("center_horizontal")) {
                    b = 4;
                }
                break;
        }
        switch (b) {
            case 0:
                return 17;
            case 1:
                return 16;
            case 2:
            default:
                return 3;
            case 3:
                return 5;
            case 4:
                return 1;
        }
    }

    /* JADX INFO: renamed from: qa */
    private int m47244qa(String str) {
        str.hashCode();
        switch (str) {
            case "underline":
                return 8;
            case "strikethrough":
                return 16;
            case "none":
            default:
                return Integer.MAX_VALUE;
        }
    }
}
