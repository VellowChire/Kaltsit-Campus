package com.byazt.p654sj;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.byazt.p385gd.AbstractC7964vf;
import com.byazt.p385gd.C7961a;
import com.byazt.p385gd.C7962dt;
import com.byazt.p385gd.C7963t;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p654sj.C9938t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p714vb.AbstractC10309vf;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sj.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 482, 16})
public class C9939vf extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public C9938t f44751a;

    /* JADX INFO: renamed from: dt */
    public Context f44752dt;

    /* JADX INFO: renamed from: g */
    public InterfaceC9934a f44753g;

    /* JADX INFO: renamed from: i */
    public int f44754i;

    /* JADX INFO: renamed from: mj */
    public AbstractC10309vf f44755mj;

    /* JADX INFO: renamed from: t */
    public ValueAnimator f44756t;

    /* JADX INFO: renamed from: vf */
    public AbstractViewOnTouchListenerC8137t f44757vf;

    /* JADX INFO: renamed from: w */
    public int f44758w = 1;

    /* JADX INFO: renamed from: y */
    public String f44759y;

    public C9939vf(Context context, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, C9938t c9938t) {
        this.f44757vf = abstractViewOnTouchListenerC8137t;
        this.f44751a = c9938t;
        this.f44752dt = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m47964vf() {
        ValueAnimator valueAnimator = this.f44756t;
        if (valueAnimator == null || this.f44758w == 0 || this.f44754i == Integer.MIN_VALUE) {
            return;
        }
        valueAnimator.start();
    }

    /* JADX INFO: renamed from: vf */
    public void m47967vf(InterfaceC9934a interfaceC9934a) {
        this.f44753g = interfaceC9934a;
    }

    /* JADX INFO: renamed from: a */
    public void m47959a() {
        ValueAnimator valueAnimator = this.f44756t;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m47963t() {
        ValueAnimator valueAnimator = this.f44756t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: dt */
    public ValueAnimator m47961dt() {
        String key;
        AbstractC7964vf c7963t;
        C9938t c9938t = this.f44751a;
        if (c9938t == null || this.f44757vf == null) {
            return null;
        }
        Map<String, TreeMap<Float, String>> mapM47939a = c9938t.m47939a();
        ArrayList arrayList = new ArrayList();
        if (mapM47939a != null && !mapM47939a.isEmpty()) {
            for (Map.Entry<String, TreeMap<Float, String>> entry : mapM47939a.entrySet()) {
                if (entry != null) {
                    key = entry.getKey();
                    String strM47937t = EnumC9936i.m47935vf(key).m47937t();
                    strM47937t.hashCode();
                    switch (strM47937t) {
                        case "int":
                            c7963t = new C7963t(this.f44752dt, this.f44757vf, key, entry.getValue());
                            break;
                        case "float":
                            c7963t = new C7961a(this.f44752dt, this.f44757vf, key, entry.getValue());
                            break;
                        case "point":
                            c7963t = new C7962dt(this.f44752dt, this.f44757vf, key, entry.getValue());
                            break;
                        default:
                            c7963t = null;
                            break;
                    }
                    if (c7963t != null) {
                        arrayList.addAll(c7963t.mo35503i());
                    }
                }
            }
        }
        JSONObject jSONObjectM47950vf = this.f44751a.m47950vf();
        if (jSONObjectM47950vf != null) {
            AbstractC10309vf abstractC10309vfM50395vf = AbstractC10309vf.vf.m50395vf(this.f44757vf, jSONObjectM47950vf);
            this.f44755mj = abstractC10309vfM50395vf;
            if (abstractC10309vfM50395vf != null) {
                arrayList.addAll(abstractC10309vfM50395vf.mo50387t());
            }
        }
        final View viewM36677g = this.f44757vf.m36677g();
        if (viewM36677g == null) {
            return null;
        }
        final C9938t.vf vfVarM47947mj = this.f44751a.m47947mj();
        if (vfVarM47947mj != null) {
            viewM36677g.post(new Runnable() { // from class: com.byazt.sj.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    int width = viewM36677g.getWidth();
                    int height = viewM36677g.getHeight();
                    viewM36677g.setPivotX(C9935dt.m47930vf(vfVarM47947mj.f44750vf, width));
                    viewM36677g.setPivotY(C9935dt.m47930vf(vfVarM47947mj.f44749a, height));
                }
            });
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(viewM36677g, (PropertyValuesHolder[]) arrayList.toArray(new PropertyValuesHolder[0]));
        this.f44754i = C9935dt.m47928vf(this.f44751a.m47943dt());
        objectAnimatorOfPropertyValuesHolder.setDuration(this.f44751a.m47948t());
        int i = this.f44754i;
        if (i != Integer.MIN_VALUE) {
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(i);
        }
        this.f44758w = this.f44751a.m47944fo();
        this.f44759y = this.f44751a.m47945g();
        objectAnimatorOfPropertyValuesHolder.setStartDelay(this.f44751a.m47957w());
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(C9935dt.m47929vf(this.f44751a.m47946i()));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(C9935dt.m47923a(this.f44751a.m47958y()));
        objectAnimatorOfPropertyValuesHolder.addListener(this);
        this.f44756t = objectAnimatorOfPropertyValuesHolder;
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX INFO: renamed from: vf */
    public void m47966vf(Canvas canvas) {
        AbstractC10309vf abstractC10309vf = this.f44755mj;
        if (abstractC10309vf != null) {
            abstractC10309vf.mo50389vf(canvas);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m47960a(Canvas canvas) {
        AbstractC10309vf abstractC10309vf = this.f44755mj;
        if (abstractC10309vf != null) {
            abstractC10309vf.mo50386a(canvas);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47965vf(int i, int i2) {
        AbstractC10309vf abstractC10309vf = this.f44755mj;
        if (abstractC10309vf != null) {
            abstractC10309vf.mo50388vf(i, i2);
        }
    }

    /* JADX INFO: renamed from: i */
    public String m47962i() {
        return this.f44759y;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        InterfaceC9934a interfaceC9934a = this.f44753g;
        if (interfaceC9934a != null) {
            interfaceC9934a.mo47922vf();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        InterfaceC9934a interfaceC9934a = this.f44753g;
        if (interfaceC9934a != null) {
            interfaceC9934a.mo47921a();
        }
    }
}
