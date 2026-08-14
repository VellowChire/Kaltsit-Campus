package com.tmall.campus.profile.p1496ui;

import androidx.fragment.app.FragmentManager;
import com.tmall.campus.p1499ui.widget.SettingsItemView;
import com.tmall.campus.p1499ui.widget.dialog.BaseLoadingDialogFragment;
import com.tmall.campus.profile.R$string;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.ToastUtils;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SettingsActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.profile.ui.SettingsActivity$doCleanCache$1$1$1", m86453f = "SettingsActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class SettingsActivity$doCleanCache$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SettingsItemView $this_run;
    int label;
    final /* synthetic */ SettingsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsActivity$doCleanCache$1$1$1(SettingsItemView settingsItemView, SettingsActivity settingsActivity, Continuation<? super SettingsActivity$doCleanCache$1$1$1> continuation) {
        super(2, continuation);
        this.$this_run = settingsItemView;
        this.this$0 = settingsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SettingsActivity$doCleanCache$1$1$1(this.$this_run, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((SettingsActivity$doCleanCache$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        FileUtils.INSTANCE.clearCacheDir();
        BaseLoadingDialogFragment.Companion companion = BaseLoadingDialogFragment.INSTANCE;
        String string = this.$this_run.getResources().getString(R$string.clean_cache_ing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        BaseLoadingDialogFragment baseLoadingDialogFragmentNewInstance = companion.newInstance(string, true);
        final SettingsActivity settingsActivity = this.this$0;
        final SettingsItemView settingsItemView = this.$this_run;
        BaseLoadingDialogFragment onDialogDismissListener = baseLoadingDialogFragmentNewInstance.setOnDialogDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.profile.ui.SettingsActivity$doCleanCache$1$1$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                settingsActivity.getCleanCacheView().setRightContent(FileUtils.INSTANCE.getCacheDirSizeStr());
                String string2 = settingsItemView.getResources().getString(R$string.already_clean, settingsActivity.cacheSize);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                ToastUtils.showToast$default(string2, 0, 2, null);
            }
        });
        FragmentManager supportFragmentManager = this.this$0.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onDialogDismissListener.show(supportFragmentManager, "cache_loading");
        return Unit.INSTANCE;
    }
}
