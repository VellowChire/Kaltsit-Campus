package com.baidu.mobads.sdk.internal.concrete;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.internal.C5715av;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.baidu.mobads.sdk.internal.p231a.C5691c;
import com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class ViewCompatDelegate implements InterfaceC5689a {

    /* JADX INFO: renamed from: c */
    private final C5691c f21478c;

    /* JADX INFO: renamed from: b */
    private static final AtomicInteger f21476b = new AtomicInteger(100000);

    /* JADX INFO: renamed from: a */
    private static final String f21475a = "generateViewId";

    /* JADX INFO: renamed from: d */
    private static final boolean f21477d = C5715av.m18060a((Class<?>) ViewCompat.class, f21475a, (Class<?>[]) new Class[0]);

    public ViewCompatDelegate(@NonNull IAdInterListener iAdInterListener) {
        this.f21478c = C5691c.m17873a(iAdInterListener, this);
    }

    @Override // com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a
    @NonNull
    public IAdInterListener getDelegator() {
        return this.f21478c.getDelegator();
    }

    @Override // com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a
    public Object handleEvent(String str, String str2, Object[] objArr) {
        if (f21475a.equals(str2)) {
            return Integer.valueOf(generateViewId());
        }
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public void setTarget(Object obj) {
        this.f21478c.setTarget(obj);
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Object getTarget() {
        return this.f21478c.getTarget();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getType() {
        return this.f21478c.getType();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public int getCode() {
        return this.f21478c.getCode();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getMessage() {
        return this.f21478c.getMessage();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Map<String, Object> getData() {
        return this.f21478c.getData();
    }

    @SuppressLint({"NewApi"})
    public static int generateViewId() {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        if (f21477d) {
            return ViewCompat.generateViewId();
        }
        if (C5735bn.m18234a((Context) null).m18245a() >= 17) {
            return View.generateViewId();
        }
        do {
            atomicInteger = f21476b;
            i = atomicInteger.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!atomicInteger.compareAndSet(i, i2));
        return i;
    }
}
