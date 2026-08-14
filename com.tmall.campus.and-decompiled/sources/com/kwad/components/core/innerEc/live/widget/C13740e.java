package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.sdk.C14385R;
import java.util.Locale;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.e */
/* JADX INFO: loaded from: classes5.dex */
public class C13740e extends RecyclerView {

    /* JADX INFO: renamed from: YH */
    private boolean f59256YH;

    /* JADX INFO: renamed from: YI */
    private boolean f59257YI;

    /* JADX INFO: renamed from: YJ */
    private boolean f59258YJ;

    /* JADX INFO: renamed from: YK */
    private boolean f59259YK;

    public C13740e(Context context) {
        this(context, null);
    }

    public C13740e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C13740e(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C14385R.styleable.ksad_CustomFadeEdgeRecyclerView);
        this.f59256YH = typedArrayObtainStyledAttributes.getBoolean(C14385R.styleable.ksad_CustomFadeEdgeRecyclerView_ksad_cerv_enableTopFadingEdge, false);
        this.f59257YI = typedArrayObtainStyledAttributes.getBoolean(C14385R.styleable.ksad_CustomFadeEdgeRecyclerView_ksad_cerv_enableBottomFadingEdge, false);
        this.f59258YJ = typedArrayObtainStyledAttributes.getBoolean(C14385R.styleable.ksad_CustomFadeEdgeRecyclerView_ksad_cerv_enableLeftFadingEdge, false);
        this.f59259YK = typedArrayObtainStyledAttributes.getBoolean(C14385R.styleable.ksad_CustomFadeEdgeRecyclerView_ksad_cerv_enableRightFadingEdge, false);
        typedArrayObtainStyledAttributes.recycle();
        m63823sR();
    }

    /* JADX INFO: renamed from: sR */
    private void m63823sR() {
        if (Build.MANUFACTURER.toLowerCase(Locale.US).contains("meitu")) {
            return;
        }
        boolean z = true;
        setVerticalFadingEdgeEnabled(this.f59256YH || this.f59257YI);
        if (!this.f59258YJ && !this.f59259YK) {
            z = false;
        }
        setHorizontalFadingEdgeEnabled(z);
    }

    public C13740e(Context context, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        super(context, null, 0);
        this.f59256YH = bool == null ? false : bool.booleanValue();
        this.f59257YI = bool2 == null ? false : bool2.booleanValue();
        this.f59258YJ = bool3 == null ? false : bool3.booleanValue();
        this.f59259YK = bool4 != null ? bool4.booleanValue() : false;
        m63823sR();
    }

    public void setEnableRightFadingEdge(boolean z) {
        this.f59259YK = z;
    }

    public void setEnableTopFadingEdge(boolean z) {
        this.f59256YH = z;
    }

    public void setEnableBottomFadingEdge(boolean z) {
        this.f59257YI = z;
    }

    public void setEnableLeftFadingEdge(boolean z) {
        this.f59258YJ = z;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (this.f59256YH) {
            return super.getTopFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (this.f59257YI) {
            return super.getBottomFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        if (this.f59258YJ) {
            return super.getLeftFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        if (this.f59259YK) {
            return super.getRightFadingEdgeStrength();
        }
        return 0.0f;
    }
}
