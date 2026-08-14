package com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x;

import android.app.Activity;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23334b {
    /* JADX INFO: renamed from: a */
    private static double m80249a(C23333a c23333a, C23333a c23333a2) {
        if (c23333a == null || c23333a2 == null) {
            return -1.0d;
        }
        double dM80247d = c23333a.m80247d();
        double dM80248e = c23333a.m80248e();
        double dM80245b = c23333a.m80245b() + dM80247d;
        double dM80246c = c23333a.m80246c() + dM80248e;
        double dM80247d2 = c23333a2.m80247d();
        double dM80248e2 = c23333a2.m80248e();
        double dM80245b2 = c23333a2.m80245b() + dM80247d2;
        double dM80246c2 = c23333a2.m80246c() + dM80248e2;
        if (dM80247d > dM80245b2 || dM80245b < dM80247d2 || dM80248e > dM80246c2 || dM80246c < dM80248e2) {
            return 0.0d;
        }
        return (Math.min(dM80245b, dM80245b2) - Math.max(dM80247d, dM80247d2)) * (Math.min(dM80246c, dM80246c2) - Math.max(dM80248e, dM80248e2));
    }

    /* JADX INFO: renamed from: a */
    private static int m80250a(View view, ViewGroup viewGroup) {
        int i = 0;
        while (i < viewGroup.getChildCount() && viewGroup.getChildAt(i) != view) {
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m80251a(View view) {
        try {
            IBinder windowToken = view.getWindowToken();
            Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
            Object objInvoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mViews");
            boolean z = true;
            declaredField.setAccessible(true);
            List list = (List) declaredField.get(objInvoke);
            int i = 1;
            while (z) {
                View view2 = (View) list.get(list.size() - i);
                if (view2.getWindowToken() == null) {
                    i++;
                    if (i >= list.size()) {
                        break;
                    }
                } else if (view2.getContext() instanceof Activity) {
                    if (((Activity) view2.getContext()).getWindow().getDecorView().isShown() && (view2.getLayoutParams() == null || ((WindowManager.LayoutParams) view2.getLayoutParams()).type != 2005)) {
                        if (view2.getWindowToken() != windowToken) {
                            break;
                        }
                        z = false;
                    }
                    i++;
                } else if (((WindowManager.LayoutParams) view2.getLayoutParams()).type == 2 || ((WindowManager.LayoutParams) view2.getLayoutParams()).type == 2005) {
                    try {
                        if (((WindowManager.LayoutParams) view2.getLayoutParams()).type == 2 && view2.findViewById(876547) != null) {
                            break;
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    i++;
                } else {
                    if (view2.getWindowToken() != windowToken) {
                        break;
                    }
                    z = false;
                }
            }
            return z;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00e0  */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m80252a(View view, float f, boolean z, List<Integer> list) {
        int i;
        View view2 = view;
        boolean z2 = z;
        Rect rect = new Rect();
        boolean globalVisibleRect = view2.getGlobalVisibleRect(rect);
        int measuredHeight = view.getMeasuredHeight();
        int measuredWidth = view.getMeasuredWidth();
        int i2 = (rect.bottom - rect.top) * (rect.right - rect.left);
        int i3 = measuredHeight * measuredWidth;
        ?? r6 = 1;
        if (!globalVisibleRect || i2 < i3 * f) {
            C23329t.m80216b("isViewCovered: 1，if any part of the view is clipped by any of its parents,return true");
            return true;
        }
        View view3 = view2;
        while (view3.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view3.getParent();
            if (viewGroup.getVisibility() != 0) {
                C23329t.m80216b("isViewCovered: 2,if the parent of view is not visible,return true");
                return r6;
            }
            if (z2) {
                C23329t.m80216b("isViewCovered :3 checkTopView" + z2);
                int iM80250a = m80250a(view3, viewGroup) + r6;
                while (iM80250a < viewGroup.getChildCount()) {
                    C23329t.m80216b("currentParent=" + viewGroup + ";" + viewGroup.getId());
                    C23329t.m80216b("currentView=" + view3 + ";" + view3.getId());
                    C23329t.m80216b("currentChildView=" + view2 + ";" + view.getId());
                    if (list == null || list.isEmpty() || !list.contains(Integer.valueOf(viewGroup.getChildAt(iM80250a).getId()))) {
                        Rect rect2 = new Rect();
                        view2.getGlobalVisibleRect(rect2);
                        View childAt = viewGroup.getChildAt(iM80250a);
                        Rect rect3 = new Rect();
                        boolean globalVisibleRect2 = childAt.getGlobalVisibleRect(rect3);
                        if (childAt.isShown() && globalVisibleRect2 && Rect.intersects(rect2, rect3) && childAt.getVisibility() == 0) {
                            i = iM80250a;
                            if (m80249a(new C23333a(rect.left, rect.top, rect.width(), rect.height()), new C23333a(rect3.left, rect3.top, rect3.width(), rect3.height())) >= ((double) (rect.width() * rect.height())) / 2.0d) {
                                return true;
                            }
                        } else {
                            i = iM80250a;
                        }
                    }
                    iM80250a = i + 1;
                    view2 = view;
                }
            }
            view2 = view;
            z2 = z;
            view3 = viewGroup;
            r6 = 1;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m80253a(View view, boolean z, boolean z2, List<Integer> list) {
        return m80252a(view, 0.5f, z2, list);
    }
}
