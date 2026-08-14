package com.tmall.campus.and.share.user;

import android.text.TextUtils;
import androidx.fragment.app.FragmentManager;
import com.tmall.campus.and.share.ShareMessageSender;
import com.tmall.campus.and.share.user.api.ShareUser;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.IMessageProvider;
import com.tmall.campus.route.share.ShareData;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.ToastUtils;
import java.io.UnsupportedEncodingException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareUserListActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.and.share.user.ShareUserListActivity$setUpConfirmButton$1$1$1", m86453f = "ShareUserListActivity.kt", m86454i = {}, m86455l = {103}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nShareUserListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareUserListActivity.kt\ncom/tmall/campus/and/share/user/ShareUserListActivity$setUpConfirmButton$1$1$1\n+ 2 CharSequence.kt\nandroidx/core/text/CharSequenceKt\n*L\n1#1,161:1\n28#2:162\n*S KotlinDebug\n*F\n+ 1 ShareUserListActivity.kt\ncom/tmall/campus/and/share/user/ShareUserListActivity$setUpConfirmButton$1$1$1\n*L\n93#1:162\n*E\n"})
public final class ShareUserListActivity$setUpConfirmButton$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ShareData $shareData;
    final /* synthetic */ ShareUser $user;
    int label;
    final /* synthetic */ ShareUserListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareUserListActivity$setUpConfirmButton$1$1$1(ShareUser shareUser, ShareData shareData, ShareUserListActivity shareUserListActivity, Continuation<? super ShareUserListActivity$setUpConfirmButton$1$1$1> continuation) {
        super(2, continuation);
        this.$user = shareUser;
        this.$shareData = shareData;
        this.this$0 = shareUserListActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ShareUserListActivity$setUpConfirmButton$1$1$1(this.$user, this.$shareData, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ShareUserListActivity$setUpConfirmButton$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws UnsupportedEncodingException {
        String strDecryptUserId;
        Object objPerformShare;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String uid = this.$user.getUid();
            if (uid != null && TextUtils.isDigitsOnly(uid)) {
                strDecryptUserId = this.$user.getUid();
            } else {
                strDecryptUserId = DecryptUtil.INSTANCE.decryptUserId(this.$user.getUid());
            }
            String str = strDecryptUserId;
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                ToastUtils.showToast$default(Resource.getString(R$string.common_server_error_toast), 0, 2, null);
                return Unit.INSTANCE;
            }
            ShareData shareData = this.$shareData;
            String jumpUrl = shareData.getJumpUrl();
            if (jumpUrl == null) {
                jumpUrl = this.$shareData.getWebpageUrl();
            }
            ShareData shareDataCopy = shareData.copy((503 & 1) != 0 ? shareData.title : null, (503 & 2) != 0 ? shareData.description : null, (503 & 4) != 0 ? shareData.thumbImageUrl : null, (503 & 8) != 0 ? shareData.webpageUrl : jumpUrl, (503 & 16) != 0 ? shareData.token : null, (503 & 32) != 0 ? shareData.type : null, (503 & 64) != 0 ? shareData.extraInfo : null, (503 & 128) != 0 ? shareData.thumbImage : null, (503 & 256) != 0 ? shareData.jumpUrl : null);
            ShareMessageSender shareMessageSender = ShareMessageSender.INSTANCE;
            IMessageProvider messageProvider = this.this$0.getMessageProvider();
            if (messageProvider == null) {
                return Unit.INSTANCE;
            }
            FragmentManager supportFragmentManager = this.this$0.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            this.label = 1;
            objPerformShare = shareMessageSender.performShare(messageProvider, str, supportFragmentManager, shareDataCopy, this);
            if (objPerformShare == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objPerformShare = obj;
        }
        if (((Boolean) objPerformShare).booleanValue()) {
            ToastUtils.showToast$default(Resource.getString(R$string.share_suc), 0, 2, null);
            this.this$0.finish();
        } else {
            ToastUtils.showToast$default(Resource.getString(R$string.share_fail), 0, 2, null);
        }
        return Unit.INSTANCE;
    }
}
