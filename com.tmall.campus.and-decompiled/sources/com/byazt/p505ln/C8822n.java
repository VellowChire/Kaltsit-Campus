package com.byazt.p505ln;

import android.content.Context;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ln.n */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 48})
public class C8822n {

    /* JADX INFO: renamed from: a */
    public static Map<String, Method> f39131a = new HashMap();

    /* JADX INFO: renamed from: t */
    public static final HashMap<Class<?>, Class<?>> f39132t;

    /* JADX INFO: renamed from: vf */
    public static final Class<?>[] f39133vf;

    static {
        HashMap<Class<?>, Class<?>> map = new HashMap<>();
        f39132t = map;
        map.put(Boolean.TYPE, Boolean.class);
        map.put(Byte.TYPE, Byte.class);
        map.put(Character.TYPE, Character.class);
        map.put(Short.TYPE, Short.class);
        map.put(Integer.TYPE, Integer.class);
        map.put(Long.TYPE, Long.class);
        map.put(Double.TYPE, Double.class);
        map.put(Float.TYPE, Float.class);
        map.put(Void.TYPE, Void.class);
        f39133vf = new Class[0];
    }

    /* JADX INFO: renamed from: vf */
    public static int m41060vf(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
