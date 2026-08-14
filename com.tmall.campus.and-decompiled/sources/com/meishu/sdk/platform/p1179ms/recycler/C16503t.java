package com.meishu.sdk.platform.p1179ms.recycler;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.meishu.sdk.core.view.TouchPoint;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.t */
/* JADX INFO: compiled from: SlideEventRecord.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16503t {

    /* JADX INFO: renamed from: a */
    public static String f61390a;

    /* JADX INFO: renamed from: b */
    public static float f61391b;

    /* JADX INFO: renamed from: c */
    public static float f61392c;

    /* JADX INFO: renamed from: d */
    public static float f61393d;

    /* JADX INFO: renamed from: e */
    public static float f61394e;

    /* JADX INFO: renamed from: f */
    public static int f61395f;

    /* JADX INFO: renamed from: g */
    public static long f61396g;

    /* JADX INFO: renamed from: h */
    public static SoftReference<a> f61397h;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.recycler.t$a */
    /* JADX INFO: compiled from: SlideEventRecord.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo72256a(float f, float f2, long j, float f3, float f4, float f5, int i);
    }

    /* JADX INFO: renamed from: a */
    public static void m72275a(String str, MotionEvent motionEvent, a aVar) {
        if (TextUtils.isEmpty(str) || motionEvent.getAction() != 0) {
            return;
        }
        f61390a = str;
        f61397h = new SoftReference<>(aVar);
        f61391b = motionEvent.getX();
        f61392c = motionEvent.getY();
        f61393d = motionEvent.getRawX();
        f61394e = motionEvent.getRawY();
        f61395f = 0;
        f61396g = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public static TouchPoint m72272a(String str, MotionEvent motionEvent, float f, int i) {
        if (f61391b <= 0.0f || f61392c <= 0.0f) {
            return null;
        }
        try {
            if (TextUtils.isEmpty(str) || !str.equals(f61390a)) {
                try {
                    SoftReference<a> softReference = f61397h;
                    if (softReference != null && softReference.get() != null) {
                        f61397h.get().mo72256a(f61391b, f61392c, f61396g, motionEvent.getX(), motionEvent.getY(), f, i);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return null;
            }
            return new TouchPoint(f61391b, f61392c, f61396g, motionEvent.getX(), motionEvent.getY(), System.currentTimeMillis());
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                return new TouchPoint(f61391b, f61392c, f61396g, motionEvent.getX(), motionEvent.getY(), System.currentTimeMillis());
            } finally {
                m72273a();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m72273a() {
        f61390a = null;
        f61391b = 0.0f;
        f61392c = 0.0f;
        f61393d = 0.0f;
        f61394e = 0.0f;
        f61395f = 0;
        f61396g = 0L;
    }

    /* JADX INFO: renamed from: a */
    public static void m72274a(String str, int i) {
        if (TextUtils.isEmpty(str) || !str.equals(f61390a)) {
            return;
        }
        f61395f = i;
    }
}
