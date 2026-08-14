package com.tmall.campus.community.post.p1489ui;

import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.tmall.campus.community.LoadingExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: PostDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m86443d2 = {"<anonymous>", "", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PostDetailActivity$initComments$1$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ PostDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostDetailActivity$initComments$1$2(PostDetailActivity postDetailActivity) {
        super(0);
        this.this$0 = postDetailActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        SmartRefreshLayout refreshLayout = this.this$0.getRefreshLayout();
        final PostDetailActivity postDetailActivity = this.this$0;
        refreshLayout.post(new Runnable() { // from class: com.tmall.campus.community.post.ui.PostDetailActivity$initComments$1$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PostDetailActivity$initComments$1$2.invoke$lambda$0(postDetailActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(PostDetailActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LoadingExtensionsKt.showCommunityLoading$default(this$0, null, 1, null);
    }
}
