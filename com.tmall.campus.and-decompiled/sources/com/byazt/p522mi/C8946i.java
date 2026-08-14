package com.byazt.p522mi;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.byazt.p413hl.C8138vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p522mi.FlexboxLayout;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.byazt.mi.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 693, 73})
public class C8946i extends C8138vf<FlexboxLayout> {

    /* JADX INFO: renamed from: fk */
    public int f39701fk;

    /* JADX INFO: renamed from: lz */
    public int f39702lz;

    /* JADX INFO: renamed from: st */
    public int f39703st;

    /* JADX INFO: renamed from: ud */
    public int f39704ud;

    /* JADX INFO: renamed from: wm */
    public int f39705wm;

    public C8946i(Context context) {
        super(context);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: au, reason: merged with bridge method [inline-methods] */
    public FlexboxLayout mo29260vf() {
        FlexboxLayout flexboxLayout = new FlexboxLayout(this.f35222a);
        flexboxLayout.m41849vf(this);
        return flexboxLayout;
    }

    @Override // com.byazt.p413hl.C8138vf, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        ((FlexboxLayout) this.f35261i).setFlexDirection(this.f39702lz);
        ((FlexboxLayout) this.f35261i).setFlexWrap(this.f39701fk);
        ((FlexboxLayout) this.f35261i).setJustifyContent(this.f39703st);
        ((FlexboxLayout) this.f35261i).setAlignItems(this.f39704ud);
        ((FlexboxLayout) this.f35261i).setAlignContent(this.f39705wm);
    }

    @Override // com.byazt.p413hl.C8138vf
    /* JADX INFO: renamed from: y */
    public C8138vf.vf mo36741y() {
        return new vf(this);
    }

    /* JADX INFO: renamed from: com.byazt.mi.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 693, 304})
    public static class vf extends C8138vf.vf {

        /* JADX INFO: renamed from: gn */
        public float f39706gn;

        /* JADX INFO: renamed from: mg */
        public int f39707mg;

        /* JADX INFO: renamed from: n */
        public int f39708n;

        /* JADX INFO: renamed from: r */
        public int f39709r;

        /* JADX INFO: renamed from: s */
        public int f39710s;

        /* JADX INFO: renamed from: td */
        public float f39711td;

        /* JADX INFO: renamed from: ww */
        public int f39712ww;

        /* JADX INFO: renamed from: xj */
        public int f39713xj;

        /* JADX INFO: renamed from: yz */
        public float f39714yz;

        public vf(C8138vf c8138vf) {
            super(c8138vf);
            this.f39712ww = 1;
            this.f39711td = 0.0f;
            this.f39714yz = 0.0f;
            this.f39707mg = -1;
            this.f39706gn = -1.0f;
            this.f39708n = -1;
            this.f39709r = -1;
            this.f39710s = 16777215;
            this.f39713xj = 16777215;
        }

        @Override // com.byazt.p413hl.C8138vf.vf
        /* JADX INFO: renamed from: vf */
        public void mo36743vf(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
            }
            super.mo36743vf(context, str, str2);
            str.hashCode();
            switch (str) {
                case "flexBasisPercent":
                    this.f39706gn = m41930dt(str2);
                    break;
                case "order":
                    this.f39712ww = m41933vf(str2);
                    break;
                case "flexShrink":
                    this.f39714yz = m41932t(str2);
                    break;
                case "flexGrow":
                    this.f39711td = m41929a(str2);
                    break;
                case "alignSelf":
                    this.f39707mg = m41931i(str2);
                    break;
            }
        }

        /* JADX INFO: renamed from: vf */
        private int m41933vf(String str) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                C8826qa.m41139vf(e);
                return 1;
            }
        }

        /* JADX INFO: renamed from: a */
        private float m41929a(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return 0.0f;
            }
        }

        /* JADX INFO: renamed from: t */
        private float m41932t(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return 0.0f;
            }
        }

        /* JADX INFO: renamed from: dt */
        private float m41930dt(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return -1.0f;
            }
        }

        /* JADX INFO: renamed from: i */
        private int m41931i(String str) {
            str.hashCode();
            switch (str) {
                case "stretch":
                    return 4;
                case "baseline":
                    return 3;
                case "center":
                    return 2;
                case "flex_start":
                    return 0;
                case "flex_end":
                    return 1;
                default:
                    return -1;
            }
        }

        @Override // com.byazt.p413hl.C8138vf.vf
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FlexboxLayout.C8943vf mo36742vf() {
            FlexboxLayout.C8943vf c8943vf = new FlexboxLayout.C8943vf((int) this.f35369vf, (int) this.f35348a);
            ((ViewGroup.MarginLayoutParams) c8943vf).leftMargin = (int) this.f35370w;
            ((ViewGroup.MarginLayoutParams) c8943vf).rightMargin = (int) this.f35362mj;
            ((ViewGroup.MarginLayoutParams) c8943vf).topMargin = (int) this.f35371y;
            ((ViewGroup.MarginLayoutParams) c8943vf).bottomMargin = (int) this.f35355g;
            c8943vf.m41868t(this.f39712ww);
            c8943vf.m41856dt(this.f39707mg);
            c8943vf.m41870vf(this.f39711td);
            c8943vf.m41853a(this.f39714yz);
            c8943vf.m41867t(this.f39706gn);
            return c8943vf;
        }

        @Override // com.byazt.p413hl.C8138vf.vf
        public String toString() {
            return "LayoutParams{mWidth=" + this.f35369vf + ", mHeight=" + this.f35348a + ", mMargin=" + this.f35357i + ", mMarginLeft=" + this.f35370w + ", mMarginRight=" + this.f35362mj + ", mMarginTop=" + this.f35371y + ", mMarginBottom=" + this.f35355g + ", mParams=" + this.f35353e + ", mOrder=" + this.f39712ww + ", mFlexGrow=" + this.f39711td + ", mFlexShrink=" + this.f39714yz + ", mAlignSelf=" + this.f39707mg + ", mFlexBasisPercent=" + this.f39706gn + ", mMinWidth=" + this.f39708n + ", mMinHeight=" + this.f39709r + ", mMaxWidth=" + this.f39710s + ", mMaxHeight=" + this.f39713xj + "} " + super.toString();
        }
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "alignItems":
                this.f39704ud = m41923h(str2);
                break;
            case "flexDirection":
                this.f39702lz = m41928z(str2);
                break;
            case "alignContent":
                this.f39705wm = m41926lg(str2);
                break;
            case "flexWrap":
                this.f39701fk = m41925l(str2);
                break;
            case "justifyContent":
                this.f39703st = m41924ju(str2);
                break;
        }
    }

    /* JADX INFO: renamed from: z */
    public int m41928z(String str) {
        str.hashCode();
        switch (str) {
            case "column_reverse":
                return 3;
            case "column":
                return 2;
            case "row_reverse":
                return 1;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: l */
    private int m41925l(String str) {
        str.hashCode();
        return !str.equals(AtomString.ATOM_EXT_wrap) ? 0 : 1;
    }

    /* JADX INFO: renamed from: ju */
    private int m41924ju(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                return 2;
            case "space_around":
                return 4;
            case "space_between":
                return 3;
            case "flex_end":
                return 1;
            default:
                return 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m41923h(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1881872635:
                b = !str.equals(AtomString.ATOM_EXT_stretch) ? (byte) -1 : (byte) 4;
                break;
            case -1720785339:
                if (str.equals(AtomString.ATOM_EXT_baseline)) {
                    b = 3;
                    break;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    b = 2;
                    break;
                }
                break;
            case 1384876188:
                if (str.equals("flex_start")) {
                    b = 0;
                    break;
                }
                break;
            case 1744442261:
                if (str.equals("flex_end")) {
                    b = 1;
                    break;
                }
                break;
        }
        if (b == 0) {
            return 0;
        }
        if (b == 1) {
            return 1;
        }
        if (b != 2) {
            return b != 3 ? 4 : 3;
        }
        return 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX INFO: renamed from: lg */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m41926lg(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1881872635:
                b = !str.equals(AtomString.ATOM_EXT_stretch) ? (byte) -1 : (byte) 5;
                break;
            case -1364013995:
                if (str.equals("center")) {
                    b = 2;
                    break;
                }
                break;
            case -932331738:
                if (str.equals("space_around")) {
                    b = 3;
                    break;
                }
                break;
            case 1384876188:
                if (str.equals("flex_start")) {
                    b = 0;
                    break;
                }
                break;
            case 1682480591:
                if (str.equals("space_between")) {
                    b = 4;
                    break;
                }
                break;
            case 1744442261:
                if (str.equals("flex_end")) {
                    b = 1;
                    break;
                }
                break;
        }
        if (b == 0) {
            return 0;
        }
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        if (b != 3) {
            return b != 4 ? 5 : 3;
        }
        return 4;
    }
}
