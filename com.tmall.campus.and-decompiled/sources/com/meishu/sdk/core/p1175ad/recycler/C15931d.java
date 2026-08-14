package com.meishu.sdk.core.p1175ad.recycler;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.heytap.msp.mobad.api.params.NativeAdvanceContainer;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.utils.ReflectUtil;
import com.meishu.sdk.core.view.TouchAdContainer;
import com.p1274qq.p1275e.ads.nativ.widget.NativeAdContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.meishu.sdk.core.ad.recycler.d */
/* JADX INFO: compiled from: RecyclerAdUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15931d {

    /* JADX INFO: renamed from: a */
    public static ArrayList<Class<? extends ViewGroup>> f59793a;

    static {
        ArrayList<Class<? extends ViewGroup>> arrayList = new ArrayList<>();
        f59793a = arrayList;
        arrayList.add(TouchAdContainer.class);
        if (AdSdk.getGDTVersionName() != null) {
            f59793a.add(NativeAdContainer.class);
        }
        if (AdSdk.getOPPOVersionName() != null) {
            f59793a.add(NativeAdvanceContainer.class);
        }
        try {
            Class<?> cls = ReflectUtil.getClass("com.zj.zjsdk.api.v2.nativead.ZJNativeAdContainer");
            if (cls != null) {
                f59793a.add((Class<? extends ViewGroup>) cls);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static ViewGroup m71657a(ViewGroup viewGroup) {
        ViewGroup viewGroupM71657a;
        Object tag = viewGroup.getTag(C15841R.id.ms_ad_container_tag_recycler);
        if (tag != null && tag.equals("meishu_ad_container_tag_recycler")) {
            return viewGroup;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof ViewGroup) && (viewGroupM71657a = m71657a((ViewGroup) childAt)) != null) {
                return viewGroupM71657a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m71659b(ViewGroup viewGroup) {
        ViewGroup viewGroup2 = null;
        ViewGroup viewGroup3 = viewGroup;
        while (viewGroup3 != null) {
            ViewParent parent = viewGroup3.getParent();
            if (!(parent instanceof ViewGroup)) {
                break;
            }
            viewGroup3 = (ViewGroup) parent;
            Iterator<Class<? extends ViewGroup>> it = f59793a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().isInstance(viewGroup3)) {
                    viewGroup2 = viewGroup3;
                    break;
                }
            }
        }
        if (viewGroup2 != null) {
            ViewParent parent2 = viewGroup2.getParent();
            if (parent2 instanceof ViewGroup) {
                ViewGroup viewGroup4 = (ViewGroup) parent2;
                int iIndexOfChild = viewGroup4.indexOfChild(viewGroup2);
                if (viewGroup.getParent() instanceof ViewGroup) {
                    ((ViewGroup) viewGroup.getParent()).removeView(viewGroup);
                }
                viewGroup4.removeView(viewGroup2);
                viewGroup4.addView(viewGroup, iIndexOfChild, viewGroup2.getLayoutParams());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static ViewGroup[] m71658a(ViewGroup viewGroup, Class cls, Class cls2) {
        ViewGroup[] viewGroupArr = {null, null};
        ViewGroup viewGroupM71657a = m71657a(viewGroup);
        if (viewGroupM71657a == null) {
            viewGroupArr[0] = viewGroup;
            viewGroup.setTag(C15841R.id.ms_ad_container_tag_recycler, "meishu_ad_container_tag_recycler");
        } else {
            viewGroupArr[0] = viewGroupM71657a;
            Object tag = viewGroupM71657a.getTag(C15841R.id.ms_ad_container_class_recycler);
            if (tag != null && tag.equals(cls)) {
                ViewGroup viewGroup2 = viewGroupM71657a;
                int i = 1;
                while (true) {
                    if (!(viewGroup2 instanceof ViewGroup) || i >= 20) {
                        break;
                    }
                    i++;
                    if (cls2.isInstance(viewGroup2)) {
                        viewGroupArr[1] = viewGroup2;
                        break;
                    }
                    if (viewGroup2.getParent() instanceof ViewGroup) {
                        viewGroup2 = (ViewGroup) viewGroup2.getParent();
                    }
                }
            }
            if (viewGroupArr[1] == null) {
                m71659b(viewGroupM71657a);
            }
        }
        viewGroupArr[0].setTag(C15841R.id.ms_ad_container_class_recycler, cls);
        return viewGroupArr;
    }
}
