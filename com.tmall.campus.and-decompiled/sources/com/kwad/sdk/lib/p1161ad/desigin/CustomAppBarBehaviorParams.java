package com.kwad.sdk.lib.p1161ad.desigin;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class CustomAppBarBehaviorParams {
    public final boolean mEnableNestedFling;
    public final boolean mEnableRebound;
    public final int mExtraFixedSize;
    public final int mFlingConsumeViewId;
    public final int mReboundMaxOffset;
    public final int mReboundViewId;

    private CustomAppBarBehaviorParams(C15388a c15388a) {
        this.mFlingConsumeViewId = c15388a.mFlingConsumeViewId;
        this.mExtraFixedSize = c15388a.mExtraFixedSize;
        this.mEnableNestedFling = c15388a.mEnableNestedFling;
        this.mReboundMaxOffset = c15388a.mReboundMaxOffset;
        this.mReboundViewId = c15388a.mReboundViewId;
        this.mEnableRebound = c15388a.mEnableRebound;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.lib.ad.desigin.CustomAppBarBehaviorParams$a */
    public static class C15388a {
        private boolean mEnableNestedFling;
        private boolean mEnableRebound;
        private int mExtraFixedSize;
        private int mFlingConsumeViewId;
        private int mReboundMaxOffset;
        private int mReboundViewId;
    }
}
