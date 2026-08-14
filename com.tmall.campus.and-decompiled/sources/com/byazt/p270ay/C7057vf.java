package com.byazt.p270ay;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.byazt.p283bm.C7247i;
import com.byazt.p283bm.InterfaceC7249vf;
import com.byazt.p369fl.C7790dt;
import com.byazt.p369fl.C7796vf;
import com.byazt.p369fl.C7798y;
import com.byazt.p635rq.C9834a;
import com.byazt.p635rq.UGTextView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: com.byazt.ay.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 449, 16})
public class C7057vf extends C9834a {

    /* JADX INFO: renamed from: cm */
    public boolean f28771cm;

    /* JADX INFO: renamed from: ef */
    public int f28772ef;

    /* JADX INFO: renamed from: fk */
    public String f28773fk;

    /* JADX INFO: renamed from: fy */
    public C7796vf.vf f28774fy;

    /* JADX INFO: renamed from: gm */
    public int f28775gm;

    /* JADX INFO: renamed from: st */
    public String f28776st;

    /* JADX INFO: renamed from: to */
    public boolean f28777to;

    /* JADX INFO: renamed from: ud */
    public String f28778ud;

    /* JADX INFO: renamed from: wm */
    public String f28779wm;

    public C7057vf(Context context) {
        super(context);
        this.f28776st = AtomString.ATOM_EXT_row;
    }

    @Override // com.byazt.p635rq.C9834a, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: a */
    public void mo27545a() {
        super.mo27545a();
        m27544y();
        ((UGTextView) this.f35261i).setGravity(17);
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: f */
    public void mo27547f() {
        super.mo27547f();
        if (this.f28771cm) {
            ((UGTextView) this.f35261i).setTextColor(this.f28772ef);
        }
        if (this.f28777to) {
            if (this.f35305sx) {
                m36715vf(this.f28774fy);
            } else {
                m36705t(this.f28775gm);
            }
        }
    }

    @Override // com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: m */
    public void mo27548m() {
        super.mo27548m();
        if (this.f28771cm) {
            ((UGTextView) this.f35261i).setTextColor(((C9834a) this).f44127lz);
        }
        if (this.f28777to) {
            if (this.f35305sx) {
                m36715vf(this.f35315uh);
            } else {
                m36705t(this.f35293po);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m27546a(Drawable drawable) {
        byte b;
        if (drawable == null) {
            return;
        }
        String str = this.f28776st;
        switch (str.hashCode()) {
            case -1781065991:
                b = !str.equals("column_reverse") ? (byte) -1 : (byte) 2;
                break;
            case -1354837162:
                if (str.equals(AtomString.ATOM_EXT_column)) {
                    b = 1;
                    break;
                }
                break;
            case -207799939:
                if (str.equals("row_reverse")) {
                    b = 0;
                    break;
                }
                break;
            case 113114:
                if (str.equals(AtomString.ATOM_EXT_row)) {
                    b = 3;
                    break;
                }
                break;
        }
        if (b == 0) {
            ((UGTextView) this.f35261i).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
            return;
        }
        if (b == 1) {
            ((UGTextView) this.f35261i).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        } else if (b == 2) {
            ((UGTextView) this.f35261i).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
        } else {
            ((UGTextView) this.f35261i).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* JADX INFO: renamed from: z */
    public void mo26955z(String str) {
        Context context = this.f35222a;
        m27546a(C7798y.m34339vf(context, C7790dt.m34313a(context, str)));
    }

    /* JADX INFO: renamed from: y */
    private void m27544y() {
        if (TextUtils.isEmpty(this.f28773fk)) {
            return;
        }
        ((UGTextView) this.f35261i).setCompoundDrawables(null, null, null, null);
        if (this.f28773fk.startsWith("local://")) {
            try {
                mo26955z(this.f28773fk.replace("local://", ""));
            } catch (Throwable unused) {
            }
        } else {
            C7247i.m29957vf().m29959a().mo29972vf(this.f35252g, this.f28773fk, new InterfaceC7249vf.vf() { // from class: com.byazt.ay.vf.1
                @Override // com.byazt.p283bm.InterfaceC7249vf.vf
                /* JADX INFO: renamed from: vf */
                public void mo27550vf(final Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    C7798y.m34340vf(new Runnable() { // from class: com.byazt.ay.vf.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C7057vf.this.m27546a(new BitmapDrawable(C7057vf.this.f35222a.getResources(), bitmap));
                        }
                    });
                }
            });
        }
    }

    @Override // com.byazt.p635rq.C9834a, com.byazt.p413hl.AbstractViewOnTouchListenerC8137t
    /* JADX INFO: renamed from: vf */
    public void mo27549vf(String str, String str2) {
        super.mo27549vf(str, str2);
        str.hashCode();
        switch (str) {
            case "direction":
                this.f28776st = str2;
                break;
            case "highlightTextColor":
            case "highlightedTextColor":
                this.f28772ef = C7796vf.m34329vf(str2);
                this.f28771cm = true;
                break;
            case "image":
                this.f28773fk = str2;
                break;
            case "highlightImage":
                this.f28778ud = str2;
                break;
            case "highlightBackgroundColor":
                if (C7796vf.m34327t(str2)) {
                    this.f35305sx = true;
                    this.f28774fy = C7796vf.m34325a(str2);
                } else {
                    this.f28775gm = C7796vf.m34329vf(str2);
                    this.f35305sx = false;
                }
                this.f28777to = true;
                break;
            case "highlightBackgroundImage":
                this.f28779wm = str2;
                break;
        }
    }
}
