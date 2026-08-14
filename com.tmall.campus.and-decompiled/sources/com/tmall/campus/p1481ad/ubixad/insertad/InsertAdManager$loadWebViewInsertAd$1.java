package com.tmall.campus.p1481ad.ubixad.insertad;

import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.tmall.campus.p1481ad.ubixad.insertad.enums.InsertAdStatus;
import com.tmall.campus.p1481ad.util.AdWVDataTransferUtil;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: InsertAdManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m86443d2 = {"<anonymous>", "", "insertAdStatus", "Lcom/tmall/campus/ad/ubixad/insertad/enums/InsertAdStatus;", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
final class InsertAdManager$loadWebViewInsertAd$1 extends Lambda implements Function1<InsertAdStatus, Unit> {
    final /* synthetic */ WVCallBackContext $callback;

    /* JADX INFO: compiled from: InsertAdManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InsertAdStatus.values().length];
            try {
                iArr[InsertAdStatus.DISMISS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InsertAdStatus.EXPOSURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InsertAdStatus.SHOWERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InsertAdStatus.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsertAdManager$loadWebViewInsertAd$1(WVCallBackContext wVCallBackContext) {
        super(1);
        this.$callback = wVCallBackContext;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InsertAdStatus insertAdStatus) {
        invoke2(insertAdStatus);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull InsertAdStatus insertAdStatus) {
        Intrinsics.checkNotNullParameter(insertAdStatus, "insertAdStatus");
        int i = WhenMappings.$EnumSwitchMapping$0[insertAdStatus.ordinal()];
        if (i == 1) {
            if (InsertAdManager.isRewardVerify) {
                WindVaneExtensionsKt.safeSuccess(this.$callback, AdWVDataTransferUtil.INSTANCE.adWVResult(true));
            } else {
                WindVaneExtensionsKt.safeSuccess(this.$callback, (JSONObject) null);
            }
            InsertAdManager.isRewardVerify = false;
            return;
        }
        if (i == 2) {
            InsertAdManager.isRewardVerify = true;
        } else if (i == 3) {
            WindVaneExtensionsKt.safeError(this.$callback, (String) null);
        } else {
            if (i != 4) {
                return;
            }
            WindVaneExtensionsKt.safeError(this.$callback, (String) null);
        }
    }
}
