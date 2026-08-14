package com.baidu.mobads.sdk.internal.concrete;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.internal.p231a.C5691c;
import com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a;
import com.baidu.mobads.sdk.internal.widget.ViewPager2;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class ViewPager2Delegate extends ViewPager2 implements InterfaceC5689a {

    /* JADX INFO: renamed from: m */
    private static final String f21479m = "getScrollState";

    /* JADX INFO: renamed from: n */
    private static final String f21480n = "getCurrentItem";

    /* JADX INFO: renamed from: o */
    private static final String f21481o = "setCurrentItem";

    /* JADX INFO: renamed from: p */
    private static final String f21482p = "setOrientation";

    /* JADX INFO: renamed from: q */
    private static final String f21483q = "setAdapter";

    /* JADX INFO: renamed from: r */
    private static final String f21484r = "setOffscreenPageLimit";

    /* JADX INFO: renamed from: s */
    private static final String f21485s = "setUserInputEnabled";

    /* JADX INFO: renamed from: t */
    private final C5691c f21486t;

    public ViewPager2Delegate(IAdInterListener iAdInterListener, Context context) {
        super(context);
        this.f21486t = C5691c.m17873a(iAdInterListener, this);
        setOnOverScrollListener(new ViewPager2.OnOverScrollListener() { // from class: com.baidu.mobads.sdk.internal.concrete.ViewPager2Delegate.1
            @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.OnOverScrollListener
            public void onOverScrollStart() {
                ViewPager2Delegate.this.f21486t.m17876a("onOverScrollStart");
            }

            @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.OnOverScrollListener
            public void onOverScrollEnd() {
                ViewPager2Delegate.this.f21486t.m17876a("onOverScrollEnd");
            }
        });
        registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.baidu.mobads.sdk.internal.concrete.ViewPager2Delegate.2
            @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrolled(int i, float f, int i2) {
                ViewPager2Delegate.this.f21486t.m17875a("onPageScrolled", Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2));
            }

            @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i) {
                ViewPager2Delegate.this.f21486t.m17875a("onPageSelected", Integer.valueOf(i));
            }

            @Override // com.baidu.mobads.sdk.internal.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int i) {
                ViewPager2Delegate.this.f21486t.m17875a("onPageScrollStateChanged", Integer.valueOf(i));
            }
        });
    }

    @Override // com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a
    @NonNull
    public IAdInterListener getDelegator() {
        return this.f21486t.getDelegator();
    }

    @Override // com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a
    public Object handleEvent(String str, String str2, Object[] objArr) {
        if (f21479m.equals(str2)) {
            return Integer.valueOf(getScrollState());
        }
        if (f21480n.equals(str2)) {
            return Integer.valueOf(getCurrentItem());
        }
        if (f21481o.equals(str2) && C5691c.m17874a(objArr, (Class<?>[]) new Class[]{Integer.class})) {
            setCurrentItem(((Integer) objArr[0]).intValue());
            return null;
        }
        if (f21482p.equals(str2) && C5691c.m17874a(objArr, (Class<?>[]) new Class[]{Integer.class})) {
            setOrientation(((Integer) objArr[0]).intValue());
            return null;
        }
        if (f21483q.equals(str2) && C5691c.m17874a(objArr, (Class<?>[]) new Class[]{RecyclerView.Adapter.class})) {
            setAdapter((RecyclerView.Adapter) objArr[0]);
            return null;
        }
        if (f21484r.equals(str2) && C5691c.m17874a(objArr, (Class<?>[]) new Class[]{Integer.class})) {
            setOffscreenPageLimit(((Integer) objArr[0]).intValue());
            return null;
        }
        if (!f21485s.equals(str2) || !C5691c.m17874a(objArr, (Class<?>[]) new Class[]{Boolean.class})) {
            return null;
        }
        setUserInputEnabled(((Boolean) objArr[0]).booleanValue());
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public void setTarget(Object obj) {
        this.f21486t.setTarget(obj);
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Object getTarget() {
        return this.f21486t.getTarget();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getType() {
        return this.f21486t.getType();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public int getCode() {
        return this.f21486t.getCode();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getMessage() {
        return this.f21486t.getMessage();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Map<String, Object> getData() {
        return this.f21486t.getData();
    }
}
