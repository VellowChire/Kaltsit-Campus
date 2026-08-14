package com.smartdigimkt.p1292a5;

import com.smartdigimkt.sdk.api.format.SDMLossInfo;

/* JADX INFO: renamed from: com.smartdigimkt.a5.a0 */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC17490a0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f65029a;

    static {
        int[] iArr = new int[SDMLossInfo.LOSS_REASON.values().length];
        f65029a = iArr;
        try {
            iArr[SDMLossInfo.LOSS_REASON.LOSS_TO_AUCTION_FLOOR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f65029a[SDMLossInfo.LOSS_REASON.LOSS_TO_EXPIRE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f65029a[SDMLossInfo.LOSS_REASON.LOSS_TO_HIGHER_BID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f65029a[SDMLossInfo.LOSS_REASON.LOSS_TO_NORMAL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
