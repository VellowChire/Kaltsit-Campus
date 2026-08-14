package com.byazt.p575oy;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.anythink.core.common.res.C5094d;
import com.byazt.p399gv.C8075y;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashSet;

/* JADX INFO: renamed from: com.byazt.oy.xj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 1282})
public class C9419xj {

    /* JADX INFO: renamed from: a */
    public static final HashSet<String> f42011a;

    /* JADX INFO: renamed from: t */
    public static final HashSet<String> f42012t;

    /* JADX INFO: renamed from: vf */
    public static int f42013vf = -1;

    static {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("HUAWEI C8812");
        hashSet.add("HUAWEI C8812E");
        hashSet.add("HUAWEI C8825D");
        hashSet.add("HUAWEI U8825D");
        hashSet.add("HUAWEI C8950D");
        hashSet.add("HUAWEI U8950D");
        f42011a = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        hashSet2.add("ZTE V955");
        hashSet2.add("ZTE N881E");
        hashSet2.add("ZTE N881F");
        hashSet2.add("ZTE N880G");
        hashSet2.add("ZTE N880F");
        hashSet2.add("ZTE V889F");
        f42012t = hashSet2;
    }

    /* JADX INFO: renamed from: vf */
    public static void m44853vf(final Context context, final InterfaceC9139dt interfaceC9139dt) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.oy.xj.1
            @Override // java.lang.Runnable
            public void run() {
                C9419xj.m44850a(context, interfaceC9139dt);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m44850a(Context context, InterfaceC9139dt interfaceC9139dt) {
        if (context == null || interfaceC9139dt == null || !(context instanceof Activity)) {
            return;
        }
        Activity activity = (Activity) context;
        if (activity.isFinishing()) {
            try {
                interfaceC9139dt.loadUrl(C5094d.f16966a);
                if (f42013vf > 0) {
                    View rootView = interfaceC9139dt.getView().getRootView();
                    if (rootView instanceof ViewGroup) {
                        View childAt = ((ViewGroup) rootView).getChildAt(0);
                        childAt.setDrawingCacheEnabled(true);
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(childAt.getDrawingCache());
                        childAt.setDrawingCacheEnabled(false);
                        ImageView imageView = new ImageView(activity);
                        imageView.setImageBitmap(bitmapCreateBitmap);
                        imageView.setVisibility(0);
                        ((ViewGroup) rootView).addView(imageView, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m44854vf(final InterfaceC9139dt interfaceC9139dt) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.oy.xj.2
            @Override // java.lang.Runnable
            public void run() {
                C9419xj.m44852t(interfaceC9139dt);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m44852t(InterfaceC9139dt interfaceC9139dt) {
        if (interfaceC9139dt == null) {
            return;
        }
        interfaceC9139dt.setWebChromeClient(null);
        interfaceC9139dt.setWebViewClient(null);
        View view = interfaceC9139dt.getView();
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(view);
        }
        interfaceC9139dt.removeAllViews();
        try {
            interfaceC9139dt.destroy();
        } catch (Throwable unused) {
        }
    }
}
