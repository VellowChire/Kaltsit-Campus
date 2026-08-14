package com.kwad.components.p890ad.interstitial.aggregate;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.p890ad.interstitial.p929h.C13206c;
import com.kwad.sdk.widget.C15647f;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class TransViewPager extends C15647f {

    /* JADX INFO: renamed from: lY */
    private float f55852lY;

    /* JADX INFO: renamed from: lZ */
    @SlideType
    private int f55853lZ;
    private Map<Integer, C13206c> map;

    public TransViewPager(@NonNull Context context) {
        this(context, null);
    }

    public TransViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.map = new HashMap();
        this.f55853lZ = 0;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void onPageScrolled(int i, float f, int i2) {
        m60157a(m60158U(i), m60158U(i + 1), f);
        super.onPageScrolled(i, f, i2);
    }

    /* JADX INFO: renamed from: a */
    private void m60157a(View view, View view2, float f) {
        if (this.f55853lZ == 0 && f != 0.0f) {
            float f2 = this.f55852lY;
            if (f2 != 0.0f) {
                if (f > f2) {
                    this.f55853lZ = 1;
                } else {
                    this.f55853lZ = 2;
                }
            }
        }
        if (this.f55853lZ == 1 && view2 != null) {
            if (f <= 0.5d && f > 0.0f) {
                view2.setTranslationX(240.0f * f);
            } else {
                view2.setTranslationX((1.0f - f) * 240.0f);
            }
        }
        if (this.f55853lZ == 2 && view != null) {
            if (f <= 0.5d && f >= 0.0f) {
                view.setTranslationX((-240.0f) * f);
            } else {
                view.setTranslationX((1.0f - f) * (-240.0f));
            }
        }
        this.f55852lY = f;
        if (f == 0.0f) {
            this.f55853lZ = 0;
        }
    }

    /* JADX INFO: renamed from: U */
    public final C13206c m60158U(int i) {
        return this.map.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public final void m60159a(int i, C13206c c13206c) {
        this.map.put(Integer.valueOf(i), c13206c);
    }
}
