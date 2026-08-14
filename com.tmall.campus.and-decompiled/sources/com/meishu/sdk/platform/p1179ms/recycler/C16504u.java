package com.meishu.sdk.platform.p1179ms.recycler;

import android.view.View;
import com.kuaishou.weapon.p887p0.C13009t;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.ReflectUtil;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.u */
/* JADX INFO: compiled from: ViewPagerChecker.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16504u {

    /* JADX INFO: renamed from: a */
    public boolean f61398a;

    /* JADX INFO: renamed from: b */
    public Boolean f61399b;

    public C16504u(View view) {
        Class<?> cls;
        this.f61398a = false;
        this.f61399b = Boolean.FALSE;
        if (view == null) {
            return;
        }
        try {
            if ("androidx.viewpager2.widget.ViewPager2$RecyclerViewImpl".equals(view.getClass().getName()) && (cls = ReflectUtil.getClass("androidx.viewpager2.widget.ViewPager2")) != null && "androidx.viewpager2.widget.ViewPager2".equals(view.getParent().getClass().getName())) {
                this.f61398a = true;
                this.f61399b = (Boolean) ReflectUtil.getValue(cls, "mUserInputEnabled", view.getParent());
                LogUtil.dev(C13009t.f54748i, "orientation:" + ((Integer) ReflectUtil.invokeMethod(ReflectUtil.getMethod(cls, "getOrientation", new Class[0]), view.getParent(), new Object[0])) + " mUserInputEnabled:" + this.f61399b);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m72276a() {
        return Boolean.TRUE.equals(this.f61399b);
    }
}
