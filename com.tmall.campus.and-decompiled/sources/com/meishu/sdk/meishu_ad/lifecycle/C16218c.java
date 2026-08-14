package com.meishu.sdk.meishu_ad.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;
import androidx.fragment.app.FragmentActivity;
import com.meishu.sdk.core.utils.LogUtil;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.lifecycle.c */
/* JADX INFO: compiled from: LifecycleHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16218c {

    /* JADX INFO: renamed from: a */
    public String f60594a = C16218c.class.getName();

    /* JADX INFO: renamed from: b */
    public Activity f60595b;

    /* JADX INFO: renamed from: a */
    public void m72075a(InterfaceC16219d interfaceC16219d) {
        try {
            Activity activity = this.f60595b;
            if (activity == null) {
                LogUtil.m71803e(this.f60594a, "setLifecycleListener: ", new Exception("View Context非Activity"));
                return;
            }
            if (!(activity instanceof FragmentActivity)) {
                int i = FragmentC16216a.f60590b;
                FragmentManager fragmentManager = activity.getFragmentManager();
                FragmentC16216a fragmentC16216a = (FragmentC16216a) fragmentManager.findFragmentByTag("LifecycleFragment");
                if (fragmentC16216a == null && !activity.isFinishing()) {
                    fragmentC16216a = new FragmentC16216a();
                    fragmentManager.beginTransaction().add(fragmentC16216a, "LifecycleFragment").commitAllowingStateLoss();
                }
                if (fragmentC16216a != null) {
                    fragmentC16216a.f60591a = interfaceC16219d;
                    return;
                }
                return;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            int i2 = C16217b.f60592b;
            androidx.fragment.app.FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            C16217b c16217b = (C16217b) supportFragmentManager.findFragmentByTag("LifecycleFragment_V4");
            if (c16217b == null && !fragmentActivity.isFinishing()) {
                c16217b = new C16217b();
                supportFragmentManager.beginTransaction().add(c16217b, "LifecycleFragment_V4").commitAllowingStateLoss();
            }
            if (c16217b != null) {
                c16217b.f60593a = interfaceC16219d;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
