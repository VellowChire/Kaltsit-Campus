package com.tmall.common.community;

import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.route.IUserCenter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FindPartnerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.common.community.FindPartnerView$registerUserInfoUpdateEvent$1$1", m86453f = "FindPartnerView.kt", m86454i = {}, m86455l = {473}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nFindPartnerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FindPartnerView.kt\ncom/tmall/common/community/FindPartnerView$registerUserInfoUpdateEvent$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1539:1\n1#2:1540\n*E\n"})
public final class FindPartnerView$registerUserInfoUpdateEvent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FindPartnerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindPartnerView$registerUserInfoUpdateEvent$1$1(FindPartnerView findPartnerView, Continuation<? super FindPartnerView$registerUserInfoUpdateEvent$1$1> continuation) {
        super(2, continuation);
        this.this$0 = findPartnerView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FindPartnerView$registerUserInfoUpdateEvent$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((FindPartnerView$registerUserInfoUpdateEvent$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        PostInfo postInfo;
        FindPartnerView findPartnerView;
        String str;
        FindPartnerView findPartnerView2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (FindPartnerView.loginVerify) {
                FindPartnerView.loginVerify = false;
                postInfo = this.this$0.data;
                if (postInfo != null) {
                    findPartnerView = this.this$0;
                    IUserCenter userCenter = findPartnerView.getUserCenter();
                    if (userCenter != null) {
                        this.L$0 = postInfo;
                        this.L$1 = findPartnerView;
                        this.label = 1;
                        Object uid = userCenter.getUID(this);
                        if (uid == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        findPartnerView2 = findPartnerView;
                        obj = uid;
                    } else {
                        str = null;
                        findPartnerView.handleListener(postInfo, str);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        findPartnerView2 = (FindPartnerView) this.L$1;
        postInfo = (PostInfo) this.L$0;
        ResultKt.throwOnFailure(obj);
        FindPartnerView findPartnerView3 = findPartnerView2;
        str = (String) obj;
        findPartnerView = findPartnerView3;
        findPartnerView.handleListener(postInfo, str);
        return Unit.INSTANCE;
    }
}
