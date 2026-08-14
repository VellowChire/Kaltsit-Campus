package com.tmall.campus.community.post.p1489ui;

import com.luck.picture.lib.entity.LocalMedia;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.tmall.campus.community.post.PostFileUtils;
import com.tmall.campus.community.post.adapter.PostFileAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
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

/* JADX INFO: renamed from: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$openAlbum$selectResultListener$1$onResult$1 */
/* JADX INFO: compiled from: SecondHandTradePostActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.SecondHandTradePostActivity$openAlbum$selectResultListener$1$onResult$1", m86453f = "SecondHandTradePostActivity.kt", m86454i = {0}, m86455l = {466}, m86456m = "invokeSuspend", m86457n = {AdvanceSetting.NETWORK_TYPE}, m86458s = {"L$2"})
@SourceDebugExtension({"SMAP\nSecondHandTradePostActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecondHandTradePostActivity.kt\ncom/tmall/campus/community/post/ui/SecondHandTradePostActivity$openAlbum$selectResultListener$1$onResult$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,824:1\n1549#2:825\n1620#2,3:826\n1855#2,2:829\n*S KotlinDebug\n*F\n+ 1 SecondHandTradePostActivity.kt\ncom/tmall/campus/community/post/ui/SecondHandTradePostActivity$openAlbum$selectResultListener$1$onResult$1\n*L\n465#1:825\n465#1:826,3\n465#1:829,2\n*E\n"})
public final class C21861x85565320 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<LocalMedia> $result;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SecondHandTradePostActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C21861x85565320(List<? extends LocalMedia> list, SecondHandTradePostActivity secondHandTradePostActivity, Continuation<? super C21861x85565320> continuation) {
        super(2, continuation);
        this.$result = list;
        this.this$0 = secondHandTradePostActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new C21861x85565320(this.$result, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((C21861x85565320) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x007b -> B:20:0x007e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        SecondHandTradePostActivity secondHandTradePostActivity;
        Iterator it;
        PostFileAdapter postFileAdapter;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$result.isEmpty()) {
                List<LocalMedia> list = this.$result;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((LocalMedia) it2.next()).getPath());
                }
                secondHandTradePostActivity = this.this$0;
                it = arrayList.iterator();
                if (it.hasNext()) {
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) this.L$2;
        it = (Iterator) this.L$1;
        secondHandTradePostActivity = (SecondHandTradePostActivity) this.L$0;
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue() && (postFileAdapter = secondHandTradePostActivity.fileAdapter) != null) {
            Intrinsics.checkNotNull(str);
            postFileAdapter.addData(str);
        }
        if (it.hasNext()) {
            str = (String) it.next();
            PostFileUtils postFileUtils = PostFileUtils.INSTANCE;
            this.L$0 = secondHandTradePostActivity;
            this.L$1 = it;
            this.L$2 = str;
            this.label = 1;
            obj = postFileUtils.isPostFileValid(secondHandTradePostActivity, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) obj).booleanValue()) {
                Intrinsics.checkNotNull(str);
                postFileAdapter.addData(str);
            }
            if (it.hasNext()) {
            }
        }
        return Unit.INSTANCE;
    }
}
