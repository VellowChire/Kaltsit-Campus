package com.tmall.campus.profile.p1496ui.profilepost;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.profile.bean.LoginVerifyType;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.DecryptUtil;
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
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfilePostActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.profile.ui.profilepost.ProfilePostActivity$registerDataListener$3$callback$1", m86453f = "ProfilePostActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_BITRATE_4UP_CEILING}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nProfilePostActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfilePostActivity.kt\ncom/tmall/campus/profile/ui/profilepost/ProfilePostActivity$registerDataListener$3$callback$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1035:1\n1#2:1036\n*E\n"})
public final class ProfilePostActivity$registerDataListener$3$callback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $result;
    int label;
    final /* synthetic */ ProfilePostActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilePostActivity$registerDataListener$3$callback$1(boolean z, ProfilePostActivity profilePostActivity, Continuation<? super ProfilePostActivity$registerDataListener$3$callback$1> continuation) {
        super(2, continuation);
        this.$result = z;
        this.this$0 = profilePostActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ProfilePostActivity$registerDataListener$3$callback$1(this.$result, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((ProfilePostActivity$registerDataListener$3$callback$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws UnsupportedEncodingException {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$result) {
                UserCenter userCenter = UserCenter.INSTANCE;
                this.label = 1;
                obj = userCenter.getUID(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (Intrinsics.areEqual(DecryptUtil.INSTANCE.encryptUserId((String) obj), this.this$0.homepageHavanaId)) {
            this.this$0.autoRefresh();
        } else {
            LoginVerifyType loginVerifyType = this.this$0.type;
            if (loginVerifyType != null) {
                this.this$0.handleBiz(loginVerifyType);
            }
        }
        if (this.this$0.isAttentionLogin) {
            this.this$0.isAttentionLogin = false;
            this.this$0.autoRefresh();
        }
        return Unit.INSTANCE;
    }
}
