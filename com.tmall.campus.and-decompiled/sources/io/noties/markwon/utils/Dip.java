package io.noties.markwon.utils;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public class Dip {
    private final float density;

    @NonNull
    public static Dip create(@NonNull Context context) {
        return new Dip(context.getResources().getDisplayMetrics().density);
    }

    @NonNull
    public static Dip create(float f) {
        return new Dip(f);
    }

    public Dip(float f) {
        this.density = f;
    }

    public int toPx(int i) {
        return (int) ((i * this.density) + 0.5f);
    }
}
