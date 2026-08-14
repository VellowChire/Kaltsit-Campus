package com.tmall.campus.community.community.p1487ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.taobao.accs.common.Constants;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.community.adapter.LBSPostAdapter;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FollowPostFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010\u0014\u001a\u00020\rH\u0002J\b\u0010\u0015\u001a\u00020\rH\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0010H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/FollowPostFragment;", "Lcom/tmall/campus/community/community/ui/LBSPostFragment;", "()V", "actionBtn", "Landroid/widget/TextView;", "stateIv", "Landroid/widget/ImageView;", "stateTv", "stateView", "Landroid/view/View;", "getFragmentLayoutId", "", "initView", "", "contentView", "needInsertPost", "", "processUserStatus", Constants.KEY_USER_ID, "Lcom/tmall/campus/user/biz/UserInfo;", "showLoginGuide", "startWork", "updateFollowStatus", "hasFollow", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nFollowPostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FollowPostFragment.kt\ncom/tmall/campus/community/community/ui/FollowPostFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
public final class FollowPostFragment extends LBSPostFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public TextView actionBtn;
    public ImageView stateIv;
    public TextView stateTv;
    public View stateView;

    @Override // com.tmall.campus.community.community.p1487ui.LBSPostFragment
    public boolean needInsertPost() {
        return false;
    }

    /* JADX INFO: compiled from: FollowPostFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/FollowPostFragment$Companion;", "", "()V", "newInstance", "Lcom/tmall/campus/community/community/ui/FollowPostFragment;", "locationInfo", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$LocationInfo;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final FollowPostFragment newInstance(@NotNull FindPartnerResourceCode.LocationInfo locationInfo) {
            Intrinsics.checkNotNullParameter(locationInfo, "locationInfo");
            FollowPostFragment followPostFragment = new FollowPostFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("community_location_info", locationInfo);
            followPostFragment.setArguments(bundle);
            return followPostFragment;
        }
    }

    @Override // com.tmall.campus.community.community.p1487ui.LBSPostFragment, com.tmall.campus.p1499ui.base.BaseFragment
    public void initView(@NotNull View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        super.initView(contentView);
        View viewFindViewById = contentView.findViewById(R$id.user_state_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.stateView = viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(R$id.state_iv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.stateIv = (ImageView) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(R$id.state_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.stateTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(R$id.action_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.actionBtn = (TextView) viewFindViewById4;
        LBSPostAdapter postAdapter = getPostAdapter();
        Context context = contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        postAdapter.setStateViewLayout(context, R$layout.layout_empty_follow_people);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        UserCenter userCenter = UserCenter.INSTANCE;
        processUserStatus(userCenter.getUserLiveData().getValue());
        LiveData<UserInfo> userLiveData = userCenter.getUserLiveData();
        final Function1<UserInfo, Unit> function1 = new Function1<UserInfo, Unit>() { // from class: com.tmall.campus.community.community.ui.FollowPostFragment.startWork.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserInfo userInfo) {
                invoke2(userInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable UserInfo userInfo) {
                FollowPostFragment.this.processUserStatus(userInfo);
            }
        };
        userLiveData.observe(this, new Observer() { // from class: com.tmall.campus.community.community.ui.FollowPostFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FollowPostFragment.startWork$lambda$1(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startWork$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processUserStatus(UserInfo userInfo) {
        if (userInfo == null) {
            showLoginGuide();
            return;
        }
        View view = this.stateView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
            view = null;
        }
        ViewExtensionsKt.gone(view);
        ViewExtensionsKt.visible(getRefreshLayout());
        super.startWork();
    }

    private final void showLoginGuide() {
        View view = this.stateView;
        TextView textView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
            view = null;
        }
        ViewExtensionsKt.visible(view);
        ViewExtensionsKt.gone(getRefreshLayout());
        TextView textView2 = this.actionBtn;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionBtn");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.community.community.ui.FollowPostFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FollowPostFragment.showLoginGuide$lambda$2(this.f$0, view2);
            }
        });
    }

    public static final void showLoginGuide$lambda$2(FollowPostFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default(this$0, (CoroutineContext) null, (CoroutineStart) null, new FollowPostFragment$showLoginGuide$1$1(null), 3, (Object) null);
    }

    @Override // com.tmall.campus.community.community.p1487ui.LBSPostFragment
    public void updateFollowStatus(boolean hasFollow) {
        Context context = getContext();
        if (context != null) {
            getPostAdapter().setStateViewLayout(context, hasFollow ? R$layout.layout_empty_follow_posts : R$layout.layout_empty_follow_people);
        }
        getPostAdapter().notifyItemChanged(0, Integer.valueOf(BaseQuickAdapter.INSTANCE.getEMPTY_VIEW()));
    }

    @Override // com.tmall.campus.community.community.p1487ui.LBSPostFragment, com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_follow_post;
    }
}
