package com.tmall.campus.ainote;

import com.tmall.campus.ainote.bean.NoteTransTask;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APIResponse;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AINoteViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/ainote/bean/NoteTransTask;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.ainote.AINoteViewModel$createTransTask$2$task$1", m86453f = "AINoteViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class AINoteViewModel$createTransTask$2$task$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NoteTransTask>, Object> {
    final /* synthetic */ String $groupName;
    int label;
    final /* synthetic */ AINoteViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AINoteViewModel$createTransTask$2$task$1(AINoteViewModel aINoteViewModel, String str, Continuation<? super AINoteViewModel$createTransTask$2$task$1> continuation) {
        super(2, continuation);
        this.this$0 = aINoteViewModel;
        this.$groupName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AINoteViewModel$createTransTask$2$task$1(this.this$0, this.$groupName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super NoteTransTask> continuation) {
        return ((AINoteViewModel$createTransTask$2$task$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        APIResponse<NoteTransTask> aPIResponseExecute;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            APICall<NoteTransTask> aPICallCreateNoteTransTask = this.this$0.getApiService().createNoteTransTask(this.$groupName);
            if (aPICallCreateNoteTransTask == null || (aPIResponseExecute = aPICallCreateNoteTransTask.execute()) == null) {
                return null;
            }
            return aPIResponseExecute.body();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
