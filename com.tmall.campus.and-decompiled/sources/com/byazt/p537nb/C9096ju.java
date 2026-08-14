package com.byazt.p537nb;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.byazt.p369fl.C7796vf;
import com.byazt.p537nb.C9104vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.nb.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 166, 3})
public class C9096ju {

    /* JADX INFO: renamed from: a */
    public C9104vf f40317a;

    /* JADX INFO: renamed from: dt */
    public View f40318dt;

    /* JADX INFO: renamed from: i */
    public int f40319i;

    /* JADX INFO: renamed from: mj */
    public String f40320mj;

    /* JADX INFO: renamed from: t */
    public AnimatorSet f40321t = new AnimatorSet();

    /* JADX INFO: renamed from: vf */
    public Paint f40322vf;

    /* JADX INFO: renamed from: w */
    public int f40323w;

    public C9096ju(View view, C9104vf c9104vf) {
        this.f40318dt = view;
        this.f40317a = c9104vf;
        Paint paint = new Paint();
        this.f40322vf = paint;
        paint.setAntiAlias(true);
    }

    /* JADX INFO: renamed from: vf */
    public void m42650vf() {
        ObjectAnimator objectAnimator;
        ArrayList arrayList = new ArrayList();
        List<C9104vf.vf> listM42703t = this.f40317a.m42703t();
        if (listM42703t == null || listM42703t.size() <= 0) {
            return;
        }
        for (C9104vf.vf vfVar : listM42703t) {
            if (vfVar != null) {
                objectAnimator = new ObjectAnimator();
                objectAnimator.setDuration(vfVar.m42723vf());
                if (TextUtils.equals(vfVar.getType(), MUSConstants.TRANSLATE_X)) {
                    objectAnimator.setPropertyName("translationX");
                } else if (TextUtils.equals(vfVar.getType(), MUSConstants.TRANSLATE_Y)) {
                    objectAnimator.setPropertyName("translationY");
                } else {
                    objectAnimator.setPropertyName(vfVar.getType());
                }
                objectAnimator.setStartDelay(vfVar.m42715dt());
                objectAnimator.setTarget(this.f40318dt);
                if (TextUtils.equals(vfVar.getType(), "backgroundColor")) {
                    objectAnimator.setIntValues((int) vfVar.m42718i(), (int) vfVar.m42728w());
                } else {
                    objectAnimator.setFloatValues(vfVar.m42718i(), vfVar.m42728w());
                }
                int iM42698a = (int) this.f40317a.m42698a();
                if (iM42698a != 0) {
                    objectAnimator.setRepeatCount(iM42698a);
                } else {
                    objectAnimator.setRepeatCount((int) vfVar.m42711a());
                }
                if (TextUtils.equals(vfVar.getType(), "backgroundColor")) {
                    objectAnimator.setEvaluator(new ArgbEvaluator());
                }
                String strM42709w = this.f40317a.m42709w();
                if (TextUtils.isEmpty(strM42709w)) {
                    strM42709w = vfVar.m42720t();
                }
                if (TextUtils.equals(strM42709w, AtomString.ATOM_EXT_reverse)) {
                    objectAnimator.setRepeatMode(2);
                } else {
                    objectAnimator.setRepeatMode(1);
                }
                if (vfVar.m42719mj() != null && vfVar.m42719mj().length > 0) {
                    objectAnimator.setFloatValues(vfVar.m42719mj());
                }
                if (TextUtils.equals(vfVar.getType(), "rotationX")) {
                    this.f40318dt.post(new Runnable() { // from class: com.byazt.nb.ju.1
                        @Override // java.lang.Runnable
                        public void run() {
                            C9096ju.this.f40318dt.setPivotX(C9096ju.this.f40318dt.getWidth() / 2.0f);
                            C9096ju.this.f40318dt.setPivotY(C9096ju.this.f40318dt.getHeight());
                        }
                    });
                }
                if (TextUtils.equals(vfVar.getType(), "ripple")) {
                    this.f40320mj = vfVar.m42717g();
                }
                String strM42729y = vfVar.m42729y();
                strM42729y.hashCode();
                switch (strM42729y) {
                    case "accelerate":
                        objectAnimator.setInterpolator(new AccelerateInterpolator());
                        break;
                    case "decelerate":
                        objectAnimator.setInterpolator(new DecelerateInterpolator());
                        break;
                    case "linear":
                    case "standard":
                        objectAnimator.setInterpolator(new LinearInterpolator());
                        break;
                    case "accelerateDecelerate":
                        objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                        break;
                }
                arrayList.add(objectAnimator);
            }
        }
        if (this.f40317a.m42701dt() != 0) {
            this.f40321t.setDuration(this.f40317a.m42701dt());
        }
        this.f40321t.setStartDelay(this.f40317a.m42702i());
        if (TextUtils.equals(this.f40317a.m42704vf(), "sequentially")) {
            this.f40321t.playSequentially(arrayList);
        } else {
            this.f40321t.playTogether(arrayList);
        }
        this.f40321t.start();
    }

    /* JADX INFO: renamed from: a */
    public void m42649a() {
        AnimatorSet animatorSet = this.f40321t;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42652vf(Canvas canvas, InterfaceC9094i interfaceC9094i) {
        try {
            if (interfaceC9094i.getRipple() == 0.0f || TextUtils.isEmpty(this.f40320mj)) {
                return;
            }
            this.f40322vf.setColor(C7796vf.m34329vf(this.f40320mj));
            this.f40322vf.setAlpha(90);
            ((ViewGroup) this.f40318dt.getParent()).setClipChildren(true);
            canvas.drawCircle(this.f40319i, this.f40323w, Math.min(r0, r2) * 2 * interfaceC9094i.getRipple(), this.f40322vf);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42651vf(int i, int i2) {
        this.f40319i = i / 2;
        this.f40323w = i2 / 2;
    }
}
