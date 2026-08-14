package com.byazt.svf;

import android.app.Activity;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.svf.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.IMAGE_LIST_CODE, 16})
public class ViewOnClickListenerC10062vf implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final String f45476a;

    /* JADX INFO: renamed from: dt */
    public Method f45477dt;

    /* JADX INFO: renamed from: t */
    public final int f45478t;

    /* JADX INFO: renamed from: vf */
    public final Activity f45479vf;

    public ViewOnClickListenerC10062vf(@NonNull Activity activity, int i, @NonNull String str) {
        this.f45479vf = activity;
        this.f45476a = str;
        this.f45478t = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NonNull View view) {
        if (this.f45477dt == null) {
            m49026vf(this.f45479vf, this.f45476a);
        }
        try {
            this.f45477dt.invoke(this.f45479vf, view);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
        } catch (InvocationTargetException e2) {
            throw new IllegalStateException("Could not execute method for android:onClick", e2);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    private void m49026vf(@Nullable Activity activity, @NonNull String str) {
        try {
            Method method = activity.getClass().getMethod(this.f45476a, View.class);
            if (method != null) {
                this.f45477dt = method;
                return;
            }
        } catch (NoSuchMethodException unused) {
        }
        throw new IllegalStateException("Could not find method " + this.f45476a + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f45478t);
    }
}
