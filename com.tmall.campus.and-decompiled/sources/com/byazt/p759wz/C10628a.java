package com.byazt.p759wz;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.byazt.wz.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 708, 63})
public class C10628a {
    /* JADX INFO: renamed from: vf */
    public static Activity m51739vf(View view) {
        if (view == null) {
            return null;
        }
        Activity activityM51738vf = m51738vf(view.getContext());
        if (activityM51738vf != null) {
            return activityM51738vf;
        }
        Object parent = view.getParent();
        if ((parent instanceof View) && (activityM51738vf = m51739vf((View) parent)) != null) {
            return activityM51738vf;
        }
        View rootView = view.getRootView();
        if (rootView == null) {
            return activityM51738vf;
        }
        Context context = rootView.getContext();
        Activity activityM51738vf2 = m51738vf(context);
        return activityM51738vf2 != null ? activityM51738vf2 : m51737a(context);
    }

    /* JADX INFO: renamed from: vf */
    private static Activity m51738vf(Context context) {
        Context baseContext;
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper) || (baseContext = ((ContextWrapper) context).getBaseContext()) == null || baseContext == context) {
            return null;
        }
        return m51738vf(baseContext);
    }

    /* JADX INFO: renamed from: a */
    private static Activity m51737a(Context context) {
        if (context != null && context.getClass().getName().contains("DecorContext")) {
            try {
                Field declaredField = context.getClass().getDeclaredField("mActivity");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(context);
                if (obj instanceof Activity) {
                    return (Activity) obj;
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return null;
    }
}
