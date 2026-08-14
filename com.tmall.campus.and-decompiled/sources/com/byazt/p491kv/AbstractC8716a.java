package com.byazt.p491kv;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.byazt.p256af.C6970w;
import com.byazt.p271az.AbstractC7087ju;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7097mq;
import com.byazt.p271az.C7108qa;
import com.byazt.p426hy.C8190vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p821zr.C11178a;
import com.byazt.rfk.C9743mj;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kv.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 306, 63})
public abstract class AbstractC8716a {

    /* JADX INFO: renamed from: a */
    public AbstractC8724vf f38639a;

    /* JADX INFO: renamed from: dt */
    public EasyPlayableContainer f38640dt;

    /* JADX INFO: renamed from: t */
    public C8190vf f38641t;

    /* JADX INFO: renamed from: vf */
    public C7088k f38642vf;

    /* JADX INFO: renamed from: a */
    public abstract AbstractC7087ju mo38857a();

    /* JADX INFO: renamed from: vf */
    public abstract InterfaceC8722mj mo38860vf();

    public AbstractC8716a(C7088k c7088k, AbstractC8724vf abstractC8724vf) {
        this.f38642vf = c7088k;
        this.f38639a = abstractC8724vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m40392vf(C11178a c11178a) {
        C8190vf c8190vf = this.f38641t;
        if (c8190vf != null) {
            c8190vf.m37183vf(c11178a);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40391vf(final ViewGroup viewGroup, final View view, final View view2, final float[] fArr) {
        final HashMap map = new HashMap();
        final AbstractC7087ju abstractC7087juMo38857a = mo38857a();
        if (viewGroup == null || view == null) {
            C6970w.m26646t(C9743mj.m46975vf(this.f38642vf), 2);
            C8723t.m40419a(this.f38642vf, abstractC7087juMo38857a, false, 101, null);
        } else if (view2 == null) {
            C6970w.m26646t(C9743mj.m46975vf(this.f38642vf), 2);
            C8723t.m40419a(this.f38642vf, abstractC7087juMo38857a, false, 102, null);
        } else {
            view.post(new Runnable() { // from class: com.byazt.kv.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C7108qa c7108qaM40399vf;
                    AbstractC7087ju abstractC7087ju = abstractC7087juMo38857a;
                    if (abstractC7087ju == null) {
                        return;
                    }
                    if (abstractC7087ju.m28096a()) {
                        boolean[] zArr = {true};
                        c7108qaM40399vf = C8717dt.m40399vf(zArr, fArr, AbstractC8716a.this.f38641t, view.getWidth(), view.getHeight(), 0.8d);
                        if (!zArr[0]) {
                            C6970w.m26646t(C9743mj.m46975vf(AbstractC8716a.this.f38642vf), 2);
                            AbstractC8716a abstractC8716a = AbstractC8716a.this;
                            abstractC8716a.m40385vf(abstractC8716a.f38641t);
                            return;
                        }
                    } else {
                        c7108qaM40399vf = null;
                    }
                    if (view2.getParent() != null) {
                        ((ViewGroup) view2.getParent()).removeView(view2);
                    }
                    AbstractC8716a.this.f38640dt = new EasyPlayableContainer(C9390c.getContext(), AbstractC8716a.this.mo38860vf(), c7108qaM40399vf, AbstractC8716a.this.f38642vf, abstractC7087juMo38857a);
                    AbstractC7087ju abstractC7087ju2 = abstractC7087juMo38857a;
                    if (abstractC7087ju2 instanceof C7097mq) {
                        AbstractC8716a.this.f38640dt.setIfStayTop(((C7097mq) abstractC7087ju2).m28610w());
                    }
                    int iM28100vf = abstractC7087juMo38857a.m28100vf();
                    if (iM28100vf == 1 || iM28100vf == 2) {
                        AbstractC8716a.this.f38640dt.setTag("easy_play_tag");
                    } else if (iM28100vf == 3) {
                        AbstractC8716a.this.f38640dt.setTag("overlay_tag");
                    } else if (iM28100vf == 4) {
                        AbstractC8716a.this.f38640dt.setTag("effects_tag");
                    } else if (iM28100vf == 5) {
                        AbstractC8716a.this.f38640dt.setTag("fullscreen_tag");
                    }
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
                    layoutParams.gravity = 17;
                    AbstractC8716a.this.f38640dt.addView(view2, layoutParams);
                    map.put("container_name", viewGroup.getClass().getName());
                    map.put("enable_layout_restrict", Boolean.valueOf(C9390c.m44357a().m52403v()));
                    AbstractC8716a abstractC8716a2 = AbstractC8716a.this;
                    if (abstractC8716a2.m40389vf(viewGroup, view, abstractC8716a2.f38640dt)) {
                        EasyPlayableContainer.m40355vf(viewGroup);
                        if (abstractC7087juMo38857a.m28100vf() == 1) {
                            AbstractC8716a abstractC8716a3 = AbstractC8716a.this;
                            abstractC8716a3.m40386vf(abstractC8716a3.f38641t, c7108qaM40399vf);
                        }
                        C6970w.m26646t(C9743mj.m46975vf(AbstractC8716a.this.f38642vf), 1);
                        C8723t.m40427vf(AbstractC8716a.this.f38642vf, abstractC7087juMo38857a, true, new JSONObject((Map<?, ?>) map));
                        return;
                    }
                    C6970w.m26646t(C9743mj.m46975vf(AbstractC8716a.this.f38642vf), 2);
                    C8723t.m40419a(AbstractC8716a.this.f38642vf, abstractC7087juMo38857a, false, 202, new JSONObject((Map<?, ?>) map));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m40389vf(ViewGroup viewGroup, View view, View view2) {
        if (!C8717dt.m40404vf(viewGroup) && viewGroup != null && view != null && view2 != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            view.getLocationInWindow(iArr);
            viewGroup.getLocationInWindow(iArr2);
            int i = iArr[0] - iArr2[0];
            int i2 = iArr[1] - iArr2[1];
            int width = view.getWidth();
            int height = view.getHeight();
            if (width > 0 && height > 0) {
                if (viewGroup instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
                    layoutParams.setMargins(i, i2, 0, 0);
                    viewGroup.addView(view2, layoutParams);
                } else if (viewGroup instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(width, height);
                    layoutParams2.setMargins(i, i2, 0, 0);
                    viewGroup.addView(view2, layoutParams2);
                } else {
                    C8717dt.m40402vf(viewGroup, view2, width, height, i, i2);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m40386vf(C8190vf c8190vf, C7108qa c7108qa) {
        if (c8190vf != null) {
            c8190vf.m37184vf(true, C7108qa.m28748vf(c7108qa));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m40385vf(C8190vf c8190vf) {
        if (c8190vf != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_code", 1);
            } catch (JSONException e) {
                C8826qa.m41121a("xeasy", e.getMessage());
            }
            c8190vf.m37184vf(false, jSONObject);
        }
    }
}
