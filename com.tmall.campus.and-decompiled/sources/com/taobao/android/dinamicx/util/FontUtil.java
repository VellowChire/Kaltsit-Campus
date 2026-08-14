package com.taobao.android.dinamicx.util;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Looper;
import android.util.LruCache;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class FontUtil {
    private LruCache<String, Typeface> sTypefaceCache;

    public static class SingletonHolder {
        private static final FontUtil INSTANCE = new FontUtil();

        private SingletonHolder() {
        }
    }

    private FontUtil() {
        this.sTypefaceCache = null;
        this.sTypefaceCache = new LruCache<>(5);
    }

    public static final FontUtil getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public Typeface getCustomTypeface(String str, int i) throws InterruptedException {
        String str2 = str + i;
        Typeface typeface = this.sTypefaceCache.get(str2);
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT > 28) {
            Typeface typefaceCreate = Typeface.create(Typeface.createFromAsset(DinamicXEngine.getApplicationContext().getAssets(), str), i);
            this.sTypefaceCache.put(str2, typefaceCreate);
            return typefaceCreate;
        }
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            Typeface typefaceCreate2 = Typeface.create(Typeface.createFromAsset(DinamicXEngine.getApplicationContext().getAssets(), str), i);
            this.sTypefaceCache.put(str2, typefaceCreate2);
            return typefaceCreate2;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        FontRunnable fontRunnable = new FontRunnable(countDownLatch, str, i, str2);
        DXRunnableManager.runOnUIThreadAtFrontOfQueue(fontRunnable);
        countDownLatch.await(2L, TimeUnit.SECONDS);
        return fontRunnable.f71233tf;
    }

    public class FontRunnable implements Runnable {
        String cacheKey;
        String font;
        int fontStyle;
        CountDownLatch latch;

        /* JADX INFO: renamed from: tf */
        Typeface f71233tf;

        public FontRunnable(CountDownLatch countDownLatch, String str, int i, String str2) {
            this.latch = countDownLatch;
            this.font = str;
            this.fontStyle = i;
            this.cacheKey = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f71233tf = Typeface.create(Typeface.createFromAsset(DinamicXEngine.getApplicationContext().getAssets(), this.font), this.fontStyle);
                FontUtil.this.sTypefaceCache.put(this.cacheKey, this.f71233tf);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public Typeface getWeightTypeface(int i, boolean z) {
        String str = "default" + i + z;
        Typeface typeface = this.sTypefaceCache.get(str);
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(null, i, z);
        this.sTypefaceCache.put(str, typefaceCreate);
        return typefaceCreate;
    }
}
