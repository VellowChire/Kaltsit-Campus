package com.amap.api.col.p0933l;

import android.content.Context;
import com.amap.api.col.p0933l.C3946fh;
import com.amap.api.maps.AMapException;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.bw */
/* JADX INFO: compiled from: AbstractProtocalHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3855bw<T, V> {

    /* JADX INFO: renamed from: a */
    public T f6104a;

    /* JADX INFO: renamed from: b */
    public int f6105b = 3;

    /* JADX INFO: renamed from: c */
    public Context f6106c;

    /* JADX INFO: renamed from: a */
    public abstract V mo3483a(JSONObject jSONObject) throws AMapException;

    /* JADX INFO: renamed from: a */
    public abstract String mo3484a();

    /* JADX INFO: renamed from: a */
    public abstract JSONObject mo3485a(C3946fh.b bVar);

    /* JADX INFO: renamed from: b */
    public abstract Map<String, String> mo3486b();

    public AbstractC3855bw(Context context, T t) {
        m3628a(context, t);
    }

    /* JADX INFO: renamed from: a */
    public final void m3628a(Context context, T t) {
        this.f6106c = context;
        this.f6104a = t;
    }

    /* JADX INFO: renamed from: c */
    public final V m3629c() throws AMapException {
        if (this.f6104a != null) {
            return m3630d();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final V m3630d() throws AMapException {
        int i;
        String str;
        AMapException aMapException;
        int i2 = 0;
        V vMo3483a = null;
        C3946fh.b bVarM4298a = null;
        while (i2 < this.f6105b) {
            try {
                bVarM4298a = C3946fh.m4298a(this.f6106c, C3908dx.m3941a(), mo3484a(), mo3486b());
                vMo3483a = mo3483a(mo3485a(bVarM4298a));
                i2 = this.f6105b;
            } finally {
                if (i2 < i) {
                    continue;
                }
            }
        }
        return vMo3483a;
    }
}
