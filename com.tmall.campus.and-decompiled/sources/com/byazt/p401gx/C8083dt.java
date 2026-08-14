package com.byazt.p401gx;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.gx.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1318, 71})
public class C8083dt {
    /* JADX INFO: renamed from: vf */
    private static float m36262vf(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    /* JADX INFO: renamed from: a */
    private static float m36261a(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* JADX INFO: renamed from: vf */
    public static int m36263vf(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float fM36261a = m36261a(((i >> 16) & 255) / 255.0f);
        float fM36261a2 = m36261a(((i >> 8) & 255) / 255.0f);
        float fM36261a3 = m36261a((i & 255) / 255.0f);
        float fM36261a4 = m36261a(((i2 >> 16) & 255) / 255.0f);
        float f3 = f2 + (((((i2 >> 24) & 255) / 255.0f) - f2) * f);
        float fM36261a5 = fM36261a2 + ((m36261a(((i2 >> 8) & 255) / 255.0f) - fM36261a2) * f);
        float fM36261a6 = fM36261a3 + (f * (m36261a((i2 & 255) / 255.0f) - fM36261a3));
        return (Math.round(m36262vf(fM36261a + ((fM36261a4 - fM36261a) * f)) * 255.0f) << 16) | (Math.round(f3 * 255.0f) << 24) | (Math.round(m36262vf(fM36261a5) * 255.0f) << 8) | Math.round(m36262vf(fM36261a6) * 255.0f);
    }
}
