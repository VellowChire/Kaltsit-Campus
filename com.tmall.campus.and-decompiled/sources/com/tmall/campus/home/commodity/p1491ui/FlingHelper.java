package com.tmall.campus.home.commodity.p1491ui;

import android.content.Context;
import android.view.ViewConfiguration;
import com.ali.user.mobile.app.constant.UTConstant;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FlingHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017B\u0019\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0019J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/ui/FlingHelper;", "", "", "i", "", "getSplineFlingDistance", "(I)D", "d", "getVelocityByDistance", "(D)I", "getSplineDeceleration", "getSplineDecelerationByDistance", "(D)D", "", "DECELERATION_RATE", UTConstant.Args.UT_SUCCESS_F, "mFlingFriction", "mPhysicalCoeff", "mMaxFlingVelocity", "I", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "<init>", "(Landroid/content/Context;)V", "factor", "(Landroid/content/Context;F)V", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class FlingHelper {
    public final float DECELERATION_RATE;
    public final float mFlingFriction;
    public int mMaxFlingVelocity;
    public float mPhysicalCoeff;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlingHelper(@NotNull Context context) {
        this(context, 0.38f);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public FlingHelper(@NotNull Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
        this.mFlingFriction = ViewConfiguration.getScrollFriction();
        this.mPhysicalCoeff = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.mMaxFlingVelocity = (int) (ViewConfiguration.get(context).getScaledMaximumFlingVelocity() * f);
    }

    public final double getSplineDeceleration(int i) {
        return Math.log((Math.abs(i) * 0.35f) / (this.mFlingFriction * this.mPhysicalCoeff));
    }

    public final double getSplineDecelerationByDistance(double d) {
        return ((((double) this.DECELERATION_RATE) - 1.0d) * Math.log(d / ((double) (this.mFlingFriction * this.mPhysicalCoeff)))) / ((double) this.DECELERATION_RATE);
    }

    public final double getSplineFlingDistance(int i) {
        double splineDeceleration = getSplineDeceleration(i);
        float f = this.DECELERATION_RATE;
        return Math.exp(splineDeceleration * (((double) f) / (((double) f) - 1.0d))) * ((double) (this.mFlingFriction * this.mPhysicalCoeff));
    }

    public final int getVelocityByDistance(double d) {
        return Math.abs((int) (((Math.exp(getSplineDecelerationByDistance(d)) * ((double) this.mFlingFriction)) * ((double) this.mPhysicalCoeff)) / 0.3499999940395355d));
    }
}
