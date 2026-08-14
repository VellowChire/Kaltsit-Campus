package com.tmall.campus.and.main;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.home.bean.MainTabResource;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.and.main.MainActivity$registerMainTabUpdateEvent$1$1", m86453f = "MainActivity.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE, 148}, m86456m = "invokeSuspend", m86457n = {"$this$launch"}, m86458s = {"L$0"})
public final class MainActivity$registerMainTabUpdateEvent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivity$registerMainTabUpdateEvent$1$1(MainActivity mainActivity, Continuation<? super MainActivity$registerMainTabUpdateEvent$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        MainActivity$registerMainTabUpdateEvent$1$1 mainActivity$registerMainTabUpdateEvent$1$1 = new MainActivity$registerMainTabUpdateEvent$1$1(this.this$0, continuation);
        mainActivity$registerMainTabUpdateEvent$1$1.L$0 = obj;
        return mainActivity$registerMainTabUpdateEvent$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((MainActivity$registerMainTabUpdateEvent$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List<MainTabResource.MainTabData> resourceFrameList;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            MainActivityViewModel mainViewModel = this.this$0.getMainViewModel();
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = mainViewModel.getMainTabCache(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        MainTabResource mainTabResource = (MainTabResource) obj;
        if (mainTabResource == null || (resourceFrameList = mainTabResource.getResourceFrameList()) == null || ((MainTabResource.MainTabData) CollectionsKt___CollectionsKt.firstOrNull((List) resourceFrameList)) == null) {
            this.this$0.restoreLocalMainTab();
            return Unit.INSTANCE;
        }
        MainActivity mainActivity = this.this$0;
        this.L$0 = null;
        this.label = 2;
        if (mainActivity.updateMainTabCache(mainTabResource, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
