package com.byazt.wwl;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.ali.user.mobile.login.model.LoginConstant;
import com.byazt.p271az.C7085jq;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7109r;
import com.byazt.p271az.C7111sh;
import com.byazt.p271az.C7114td;
import com.byazt.p374fr.C7871vf;
import com.byazt.p399gv.C8075y;
import com.byazt.p427hz.C8195vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p537nb.C9092g;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p726vr.InterfaceC10361vf;
import com.byazt.p726vr.UpieImageView;
import com.byazt.p794yq.C10944h;
import com.p1574uc.crashsdk.export.LogType;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wwl.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 238, 16})
public class C10582vf {
    /* JADX INFO: renamed from: vf */
    public static boolean m51642vf(C7088k c7088k) {
        return m51629a(c7088k) || m51637t(c7088k);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m51629a(C7088k c7088k) {
        return c7088k != null && c7088k.m28383sm() == 15;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m51637t(C7088k c7088k) {
        return c7088k != null && c7088k.m28383sm() == 16;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m51630dt(C7088k c7088k) {
        return m51633i(c7088k) || m51643w(c7088k);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m51633i(C7088k c7088k) {
        return c7088k != null && c7088k.m28383sm() == 17;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m51643w(C7088k c7088k) {
        return c7088k != null && c7088k.m28383sm() == 18;
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m51635mj(C7088k c7088k) {
        int[] iArrM28715i;
        if (c7088k == null || (iArrM28715i = C7104ox.m28715i(c7088k)) == null || iArrM28715i.length < 2) {
            return true;
        }
        int i = iArrM28715i[0];
        int i2 = iArrM28715i[1];
        int iM28711dt = C7104ox.m28711dt(c7088k);
        int iM28722t = C7104ox.m28722t(c7088k);
        return (i >= i2 && iM28711dt >= iM28722t) || (i <= i2 && iM28711dt <= iM28722t);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m51644y(C7088k c7088k) {
        if (c7088k != null && !C7088k.m28108t(c7088k)) {
            if (m51630dt(c7088k)) {
                return true;
            }
            if (!C9390c.m44357a().m52301jg() && (C7114td.m28835a(c7088k) || C7114td.m28839t(c7088k) || C7111sh.m28803a(c7088k))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    private static C7871vf.vf m51645z(C7088k c7088k) {
        int[] iArrM28715i = C7104ox.m28715i(c7088k);
        C7085jq c7085jqM28270k = c7088k.m28270k();
        String strM28074t = c7085jqM28270k != null ? c7085jqM28270k.m28074t() : null;
        C7871vf.vf vfVar = new C7871vf.vf();
        if (TextUtils.isEmpty(strM28074t)) {
            strM28074t = "";
        }
        C7871vf.vf vfVarM34725a = vfVar.m34730vf(strM28074t).m34728vf((iArrM28715i == null || iArrM28715i.length < 2) ? LogType.UNEXP_ANR : iArrM28715i[0]).m34725a((iArrM28715i == null || iArrM28715i.length < 2) ? LoginConstant.RESULT_WINDWANE_CLOSEW : iArrM28715i[1]);
        if (m51629a(c7088k)) {
            C8195vf c8195vfM28710cz = C7104ox.m28710cz(c7088k);
            vfVarM34725a.m34727t(m51634l(c7088k)).m34726a(c8195vfM28710cz != null ? c8195vfM28710cz.m37222i() : "").m34729vf(((long) C7104ox.m28720mj(c7088k)) * 1000);
        }
        if (m51630dt(c7088k)) {
            vfVarM34725a.m34727t(m51634l(c7088k));
        }
        return vfVarM34725a;
    }

    /* JADX INFO: renamed from: g */
    public static C7871vf m51632g(C7088k c7088k) {
        if (!m51630dt(c7088k) && !m51642vf(c7088k)) {
            return new C7871vf.vf().m34727t(m51634l(c7088k)).m34732vf();
        }
        C7871vf.vf vfVarM51645z = m51645z(c7088k);
        JSONObject jSONObjectM28288ll = c7088k.m28288ll();
        if (jSONObjectM28288ll != null) {
            try {
                jSONObjectM28288ll.put("os", "android");
            } catch (JSONException unused) {
            }
        }
        vfVarM51645z.m34731vf(jSONObjectM28288ll);
        return vfVarM51645z.m34732vf();
    }

    /* JADX INFO: renamed from: vf */
    public static C7871vf m51638vf(C7088k c7088k, JSONObject jSONObject) {
        C7871vf.vf vfVarM51645z = m51645z(c7088k);
        if (jSONObject != null) {
            try {
                jSONObject.put("os", "android");
            } catch (JSONException unused) {
            }
        }
        vfVarM51645z.m34731vf(jSONObject);
        return vfVarM51645z.m34732vf();
    }

    /* JADX INFO: renamed from: l */
    private static String m51634l(C7088k c7088k) {
        List<C7109r> listM28346pv;
        if (c7088k == null || (listM28346pv = c7088k.m28346pv()) == null || listM28346pv.size() <= 0) {
            return null;
        }
        return listM28346pv.get(0).m28759vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m51640vf(JSONObject jSONObject, C7088k c7088k) {
        if (jSONObject != null) {
            if (m51642vf(c7088k) || m51630dt(c7088k)) {
                try {
                    jSONObject.put("dynamic_join_type", c7088k.m28383sm());
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m51641vf(boolean z, C9092g.vf vfVar) {
        JSONObject jSONObjectM42633i;
        if (vfVar == null || (jSONObjectM42633i = vfVar.m42633i()) == null || !TextUtils.equals("${image[0].url}", jSONObjectM42633i.optString("src"))) {
            return;
        }
        try {
            if (z) {
                jSONObjectM42633i.put("type", "UpieImage");
            } else {
                jSONObjectM42633i.put("name", "UpieImage");
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        vfVar.m42639vf("UpieImage");
    }

    /* JADX INFO: renamed from: vf */
    public static void m51639vf(final ImageView imageView, final UpieImageView upieImageView) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.wwl.vf.1
            @Override // java.lang.Runnable
            public void run() {
                final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.wwl.vf.1.1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        int width = imageView.getWidth();
                        int height = imageView.getHeight();
                        if (width <= 90 || height <= 90) {
                            return;
                        }
                        imageView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        C10582vf.m51636t(imageView, upieImageView);
                    }
                };
                imageView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
                imageView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.wwl.vf.1.2
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view) {
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view) {
                        ImageView imageView2 = imageView;
                        if (imageView2 == view) {
                            imageView2.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m51636t(ImageView imageView, UpieImageView upieImageView) {
        ViewGroup.LayoutParams layoutParams;
        ViewParent parent = imageView.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            int i = 0;
            while (true) {
                if (i >= viewGroup.getChildCount()) {
                    i = -1;
                    break;
                } else if (imageView == viewGroup.getChildAt(i)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                if (viewGroup instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(imageView.getWidth(), imageView.getHeight());
                    layoutParams2.gravity = 17;
                    layoutParams = layoutParams2;
                } else if (viewGroup instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(imageView.getWidth(), imageView.getHeight());
                    layoutParams3.addRule(13);
                    layoutParams = layoutParams3;
                } else if (viewGroup instanceof LinearLayout) {
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(imageView.getWidth(), imageView.getHeight());
                    layoutParams4.gravity = 17;
                    layoutParams = layoutParams4;
                } else {
                    layoutParams = new ViewGroup.LayoutParams(imageView.getWidth(), imageView.getHeight());
                }
                viewGroup.addView(upieImageView, i, layoutParams);
                viewGroup.removeView(imageView);
            }
        }
    }

    /* JADX INFO: renamed from: fo */
    public static InterfaceC10361vf m51631fo(final C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return new InterfaceC10361vf() { // from class: com.byazt.wwl.vf.2
            @Override // com.byazt.p726vr.InterfaceC10361vf
            /* JADX INFO: renamed from: vf */
            public void mo50601vf(Map<String, Object> map) {
                C10944h.m53426vf().m53472vf(c7088k, map.get("duration"));
            }

            @Override // com.byazt.p726vr.InterfaceC10361vf
            /* JADX INFO: renamed from: vf */
            public void mo50600vf(int i, String str) {
                C10944h.m53426vf().m53438a(c7088k, i, str);
            }
        };
    }
}
