package com.amap.api.col.p094s;

import android.content.Context;

/* JADX INFO: renamed from: com.amap.api.col.s.az */
/* JADX INFO: compiled from: WeatherSearchHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4142az<T, V> extends AbstractC4143b<T, V> {
    public AbstractC4142az(Context context, T t) {
        super(context, t);
    }

    /* JADX INFO: renamed from: c_ */
    public final T m5806c_() {
        return ((AbstractC4116a) this).f8082b;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public String mo5711h() {
        return C4248i.m6604a() + "/weather/weatherInfo?";
    }
}
