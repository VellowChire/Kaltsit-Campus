package com.tmall.campus.community.post.p1489ui;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.ActivityResult;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.tmall.campus.community.post.PostFileUtils;
import com.tmall.campus.community.post.adapter.PostFileAdapter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SecondHandTradePostActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.SecondHandTradePostActivity$selectMultipleFilesLauncher$1$1", m86453f = "SecondHandTradePostActivity.kt", m86454i = {0, 0, 0, 1}, m86455l = {401, TTAdConstant.IMAGE_CODE}, m86456m = "invokeSuspend", m86457n = {"clipData", AdvanceSetting.NETWORK_TYPE, "i", ContentProviderManager.PROVIDER_URI}, m86458s = {"L$0", "L$2", "I$0", "L$1"})
public final class SecondHandTradePostActivity$selectMultipleFilesLauncher$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActivityResult $result;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SecondHandTradePostActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecondHandTradePostActivity$selectMultipleFilesLauncher$1$1(ActivityResult activityResult, SecondHandTradePostActivity secondHandTradePostActivity, Continuation<? super SecondHandTradePostActivity$selectMultipleFilesLauncher$1$1> continuation) {
        super(2, continuation);
        this.$result = activityResult;
        this.this$0 = secondHandTradePostActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SecondHandTradePostActivity$selectMultipleFilesLauncher$1$1(this.$result, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((SecondHandTradePostActivity$selectMultipleFilesLauncher$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006a -> B:39:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0070 -> B:39:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0076 -> B:39:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x007e -> B:39:0x00b1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0096 -> B:34:0x0099). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Uri data;
        SecondHandTradePostActivity secondHandTradePostActivity;
        Uri uri;
        ClipData clipData;
        int i;
        int itemCount;
        ClipData.Item itemAt;
        PostFileAdapter postFileAdapter;
        PostFileAdapter postFileAdapter2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Intent data2 = this.$result.getData();
            ClipData clipData2 = data2 != null ? data2.getClipData() : null;
            Intent data3 = this.$result.getData();
            if ((data3 != null ? data3.getClipData() : null) != null) {
                clipData = clipData2;
                i = 0;
                itemCount = clipData2 != null ? clipData2.getItemCount() : 0;
                if (i >= itemCount) {
                }
            } else {
                Intent data4 = this.$result.getData();
                if (data4 != null && (data = data4.getData()) != null) {
                    secondHandTradePostActivity = this.this$0;
                    if (secondHandTradePostActivity.selectedFileSize < 5) {
                        PostFileUtils postFileUtils = PostFileUtils.INSTANCE;
                        String string = data.toString();
                        this.L$0 = secondHandTradePostActivity;
                        this.L$1 = data;
                        this.label = 2;
                        Object objIsPostFileValid = postFileUtils.isPostFileValid(secondHandTradePostActivity, string, this);
                        if (objIsPostFileValid == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        uri = data;
                        obj = objIsPostFileValid;
                    }
                }
                return Unit.INSTANCE;
            }
        } else if (i2 == 1) {
            itemCount = this.I$1;
            i = this.I$0;
            Uri uri2 = (Uri) this.L$2;
            SecondHandTradePostActivity secondHandTradePostActivity2 = (SecondHandTradePostActivity) this.L$1;
            clipData = (ClipData) this.L$0;
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue() && (postFileAdapter = secondHandTradePostActivity2.fileAdapter) != null) {
                String string2 = uri2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                postFileAdapter.addData(string2);
            }
            i++;
            if (i >= itemCount) {
                return Unit.INSTANCE;
            }
            if (clipData != null && (itemAt = clipData.getItemAt(i)) != null && (uri2 = itemAt.getUri()) != null) {
                secondHandTradePostActivity2 = this.this$0;
                if (secondHandTradePostActivity2.selectedFileSize < 5) {
                    PostFileUtils postFileUtils2 = PostFileUtils.INSTANCE;
                    String string3 = uri2.toString();
                    this.L$0 = clipData;
                    this.L$1 = secondHandTradePostActivity2;
                    this.L$2 = uri2;
                    this.I$0 = i;
                    this.I$1 = itemCount;
                    this.label = 1;
                    obj = postFileUtils2.isPostFileValid(secondHandTradePostActivity2, string3, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        String string22 = uri2.toString();
                        Intrinsics.checkNotNullExpressionValue(string22, "toString(...)");
                        postFileAdapter.addData(string22);
                    }
                }
            }
            i++;
            if (i >= itemCount) {
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uri = (Uri) this.L$1;
            secondHandTradePostActivity = (SecondHandTradePostActivity) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue() && (postFileAdapter2 = secondHandTradePostActivity.fileAdapter) != null) {
            String string4 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
            postFileAdapter2.addData(string4);
        }
        return Unit.INSTANCE;
    }
}
