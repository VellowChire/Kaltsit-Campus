package com.byazt.p418hq;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.byazt.p413hl.C8138vf;
import com.byazt.p675tg.InterfaceC10114vf;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.hq.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1386, 16})
public class C8150vf extends C8138vf<UGFrameLayout> {

    /* JADX INFO: renamed from: lz */
    public UGFrameLayout f35486lz;

    public C8150vf(Context context) {
        super(context);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: au, reason: merged with bridge method [inline-methods] */
    public UGFrameLayout mo29260vf() {
        UGFrameLayout uGFrameLayout = new UGFrameLayout(this.f35222a);
        this.f35486lz = uGFrameLayout;
        uGFrameLayout.m36831vf(this);
        return this.f35486lz;
    }

    @Override // com.byazt.p413hl.C8138vf, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        this.f35486lz.setEventMap(this.f35233ce);
        super.mo27545a();
    }

    @Override // com.byazt.p413hl.C8138vf
    /* JADX INFO: renamed from: y */
    public C8138vf.vf mo36741y() {
        return new vf(this);
    }

    /* JADX INFO: renamed from: com.byazt.hq.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1386, 303})
    public static class vf extends C8138vf.vf {

        /* JADX INFO: renamed from: ww */
        public int f35487ww;

        public vf(C8138vf c8138vf) {
            super(c8138vf);
            this.f35487ww = -1;
        }

        @Override // com.byazt.p413hl.C8138vf.vf
        /* JADX INFO: renamed from: vf */
        public void mo36743vf(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.mo36743vf(context, str, str2);
            if (TextUtils.equals(str, "layoutGravity")) {
                this.f35487ww = m36834vf(str2);
            }
        }

        /* JADX INFO: renamed from: vf */
        private int m36834vf(String str) {
            String[] strArrSplit;
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split(SymbolExpUtil.SYMBOL_VERTICALBAR)) == null || strArrSplit.length <= 0) {
                return -1;
            }
            int iM36833a = 0;
            for (String str2 : strArrSplit) {
                iM36833a |= m36833a(str2);
            }
            return iM36833a;
        }

        /* JADX INFO: renamed from: a */
        private int m36833a(String str) {
            str.hashCode();
            switch (str) {
                case "bottom":
                    return 80;
                case "center":
                    return 17;
                case "center_vertical":
                    return 16;
                case "top":
                    return 48;
                case "left":
                    return 3;
                case "right":
                    return 5;
                case "center_horizontal":
                    return 1;
                default:
                    return -1;
            }
        }

        @Override // com.byazt.p413hl.C8138vf.vf
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FrameLayout.LayoutParams mo36742vf() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.f35369vf, (int) this.f35348a);
            layoutParams.leftMargin = (int) this.f35370w;
            layoutParams.rightMargin = (int) this.f35362mj;
            layoutParams.topMargin = (int) this.f35371y;
            layoutParams.bottomMargin = (int) this.f35355g;
            layoutParams.gravity = this.f35487ww;
            return layoutParams;
        }
    }
}
