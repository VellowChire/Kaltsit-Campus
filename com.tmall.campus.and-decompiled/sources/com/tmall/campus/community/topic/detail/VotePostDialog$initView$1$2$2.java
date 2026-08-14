package com.tmall.campus.community.topic.detail;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: VotePostDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m86443d2 = {"<anonymous>", "", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class VotePostDialog$initView$1$2$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ View $this_run;
    final /* synthetic */ VotePostDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VotePostDialog$initView$1$2$2(View view, VotePostDialog votePostDialog) {
        super(0);
        this.$this_run = view;
        this.this$0 = votePostDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(VotePostDialog this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        View view = this.$this_run;
        final VotePostDialog votePostDialog = this.this$0;
        view.postDelayed(new Runnable() { // from class: com.tmall.campus.community.topic.detail.VotePostDialog$initView$1$2$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                VotePostDialog$initView$1$2$2.invoke$lambda$0(votePostDialog);
            }
        }, 200L);
    }
}
