package com.byazt.p491kv;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7097mq;
import com.byazt.p271az.C7108qa;
import com.byazt.p426hy.C8190vf;
import com.byazt.p426hy.InterfaceC8188a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11136po;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kv.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 306, 71})
public final class C8717dt {
    /* JADX INFO: renamed from: vf */
    public static boolean m40403vf(int i) {
        return i == 3;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m40405vf(C7088k c7088k, boolean z) {
        int iM54586z = C11136po.m54586z(c7088k);
        if (iM54586z == 5 || iM54586z == 9) {
            return true;
        }
        return (iM54586z == 3 || iM54586z == 4) ? z : iM54586z == 7 || iM54586z == 8;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m40404vf(View view) {
        if (view == null) {
            return true;
        }
        return C9390c.m44357a().m52403v() ? ((view instanceof FrameLayout) || (view instanceof RelativeLayout)) ? false : true : (view instanceof RecyclerView) || (view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof HorizontalScrollView) || m40393a(view);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m40393a(View view) {
        return "androidx.viewpager.widget.ViewPager".equals(view.getClass().getName()) || "androidx.viewpager.widget.ViewPager".equals(view.getClass().getName());
    }

    /* JADX INFO: renamed from: vf */
    public static void m40402vf(final ViewGroup viewGroup, final View view, final int i, final int i2, final int i3, final int i4) {
        if (viewGroup == null || view == null || i <= 0 || i2 <= 0) {
            return;
        }
        viewGroup.addView(view, new ViewGroup.LayoutParams(0, 0));
        final View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.byazt.kv.dt.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view2, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                if (view.getParent() != viewGroup) {
                    return;
                }
                C8717dt.m40400vf(view, i3, i4, i, i2);
            }
        };
        viewGroup.addOnLayoutChangeListener(onLayoutChangeListener);
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.byazt.kv.dt.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
                viewGroup.removeOnLayoutChangeListener(onLayoutChangeListener);
            }
        });
        viewGroup.post(new Runnable() { // from class: com.byazt.kv.dt.3
            @Override // java.lang.Runnable
            public void run() {
                if (view.getParent() != viewGroup) {
                    return;
                }
                C8717dt.m40400vf(view, i3, i4, i, i2);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m40400vf(View view, int i, int i2, int i3, int i4) {
        if (view == null) {
            return;
        }
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
            view.layout(i, i2, i3 + i, i4 + i2);
            view.invalidate();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7108qa m40399vf(boolean[] zArr, float[] fArr, C8190vf c8190vf, float f, float f2, double d) {
        C7108qa c7108qaM28747vf = c8190vf != null ? C7108qa.m28747vf(c8190vf.m37177a()) : null;
        if (fArr == null) {
            if (c7108qaM28747vf == null) {
                return new C7108qa(0.0d, 0.0d, C11112ab.m54235dt(C9390c.getContext(), f), C11112ab.m54235dt(C9390c.getContext(), f2));
            }
            return c7108qaM28747vf;
        }
        final C7108qa c7108qaM40398vf = m40398vf(fArr, f, f2);
        if (c7108qaM28747vf == null) {
            return c7108qaM40398vf;
        }
        double dM28746vf = C7108qa.m28746vf(c7108qaM28747vf, c7108qaM40398vf);
        final double d2 = c7108qaM40398vf.f29497t * c7108qaM40398vf.f29496dt;
        final double d3 = c7108qaM28747vf.f29497t * c7108qaM28747vf.f29496dt;
        final C7108qa c7108qaM28745a = C7108qa.m28745a(c7108qaM28747vf, c7108qaM40398vf);
        final double d4 = c7108qaM28745a != null ? c7108qaM28745a.f29497t * c7108qaM28745a.f29496dt : 0.0d;
        if (c8190vf != null) {
            c8190vf.m37182vf(new InterfaceC8188a() { // from class: com.byazt.kv.dt.4
                @Override // com.byazt.p426hy.InterfaceC8188a
                public JSONObject getMaxRectJson() {
                    return C7108qa.m28748vf(c7108qaM28745a);
                }

                @Override // com.byazt.p426hy.InterfaceC8188a
                public double getExceedAreaRate() {
                    double d5 = d3;
                    if (d5 <= 0.0d) {
                        return 1.0d;
                    }
                    if (d2 <= 0.0d) {
                        return -1.0d;
                    }
                    return (d4 - d5) / d5;
                }

                @Override // com.byazt.p426hy.InterfaceC8188a
                public JSONObject getActualRectJson() {
                    return C7108qa.m28748vf(c7108qaM40398vf);
                }
            });
        }
        if (d3 <= 0.0d) {
            zArr[0] = false;
            return null;
        }
        if (d2 <= 0.0d) {
            zArr[0] = false;
            return null;
        }
        double d5 = dM28746vf / d2;
        boolean z = d5 >= d;
        C8826qa.m41136vf("xeasy", "A:" + d3 + " B:" + d2 + " o:" + dM28746vf + " R:" + d5);
        if (z) {
            return c7108qaM28745a;
        }
        zArr[0] = false;
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static C7108qa m40398vf(float[] fArr, float f, float f2) {
        int iM54235dt = C11112ab.m54235dt(C9390c.getContext(), f);
        int iM54235dt2 = C11112ab.m54235dt(C9390c.getContext(), f2);
        float f3 = fArr[1];
        float f4 = fArr[0];
        float f5 = (iM54235dt - f3) - fArr[3];
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        return new C7108qa(f3, f4, f5, (iM54235dt2 - f4) - fArr[2] >= 0.0f ? r14 : 0.0f);
    }

    /* JADX INFO: renamed from: vf */
    public static C7097mq m40397vf(String str, String str2, String str3, int i, int i2, int i3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ugen_md5", str2);
            jSONObject.put("ugen_id", str);
            jSONObject.put("ugen_url", str3);
            jSONObject.put("displayAreaAndroid", i);
            jSONObject.put("render_sequence", i2);
        } catch (JSONException unused) {
        }
        return new C7097mq(jSONObject, i3);
    }

    /* JADX INFO: renamed from: t */
    public static ViewGroup m40396t(View view) {
        Window window;
        Activity activityM40395i = m40395i(view);
        if (activityM40395i != null && (window = activityM40395i.getWindow()) != null) {
            View decorView = window.getDecorView();
            if (decorView instanceof ViewGroup) {
                return (ViewGroup) decorView;
            }
        }
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        if (rootView instanceof ViewGroup) {
            return (ViewGroup) rootView;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static Activity m40395i(View view) {
        if (view == null) {
            return null;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m40401vf(View view, String str) {
        for (ViewParent parent = view.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (str.equals(viewGroup.getTag())) {
                m40394dt(viewGroup);
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m40394dt(View view) {
        if (view == null) {
            return;
        }
        view.setVisibility(4);
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            try {
                ((ViewGroup) parent).removeView(view);
            } catch (Exception unused) {
            }
        }
    }
}
