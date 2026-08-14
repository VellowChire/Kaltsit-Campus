package com.tmall.campus.community.topic.detail;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.taobao.accs.common.Constants;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.FindPartnerResourceCode;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AlumnusTopicDetailFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0012\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u000fH\u0002J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/AlumnusTopicDetailFragment;", "Lcom/tmall/campus/community/topic/detail/TopicDetailPostFragment;", "()V", "actionBtn", "Landroid/widget/TextView;", "isStartWork", "", "stateIv", "Landroid/widget/ImageView;", "stateTv", "stateView", "Landroid/view/View;", "getFragmentLayoutId", "", "initView", "", "contentView", "processUserStatus", Constants.KEY_USER_ID, "Lcom/tmall/campus/user/biz/UserInfo;", "showLoginGuide", "showStudentAuthGuide", "startWork", "toStudentAuthPage", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AlumnusTopicDetailFragment extends TopicDetailPostFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public TextView actionBtn;
    public boolean isStartWork;
    public ImageView stateIv;
    public TextView stateTv;
    public View stateView;

    /* JADX INFO: compiled from: AlumnusTopicDetailFragment.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/community/topic/detail/AlumnusTopicDetailFragment$Companion;", "", "()V", "newInstance", "Lcom/tmall/campus/community/topic/detail/AlumnusTopicDetailFragment;", "locationInfo", "Lcom/tmall/campus/ui/bean/FindPartnerResourceCode$LocationInfo;", "topicId", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final AlumnusTopicDetailFragment newInstance(@NotNull FindPartnerResourceCode.LocationInfo locationInfo, @Nullable String topicId) {
            Intrinsics.checkNotNullParameter(locationInfo, "locationInfo");
            AlumnusTopicDetailFragment alumnusTopicDetailFragment = new AlumnusTopicDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("community_location_info", locationInfo);
            bundle.putString("topicId", topicId);
            alumnusTopicDetailFragment.setArguments(bundle);
            return alumnusTopicDetailFragment;
        }
    }

    @Override // com.tmall.campus.community.topic.detail.TopicDetailPostFragment, com.tmall.campus.p1499ui.base.BaseFragment
    public int getFragmentLayoutId() {
        return R$layout.fragment_alumnus_post;
    }

    @Override // com.tmall.campus.community.topic.detail.TopicDetailPostFragment, com.tmall.campus.p1499ui.base.BaseFragment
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
    }

    @Override // com.tmall.campus.community.topic.detail.TopicDetailPostFragment, com.tmall.campus.p1499ui.base.BaseFragment
    public void startWork() {
        UserCenter userCenter = UserCenter.INSTANCE;
        processUserStatus(userCenter.getUserLiveData().getValue());
        LiveData<UserInfo> userLiveData = userCenter.getUserLiveData();
        final Function1<UserInfo, Unit> function1 = new Function1<UserInfo, Unit>() { // from class: com.tmall.campus.community.topic.detail.AlumnusTopicDetailFragment.startWork.1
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
                AlumnusTopicDetailFragment.this.processUserStatus(userInfo);
            }
        };
        userLiveData.observe(this, new Observer() { // from class: com.tmall.campus.community.topic.detail.AlumnusTopicDetailFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlumnusTopicDetailFragment.startWork$lambda$0(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startWork$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processUserStatus(UserInfo userInfo) {
        if (userInfo == null) {
            showLoginGuide();
            return;
        }
        if (!UserCenter.INSTANCE.isStudentAuthSuccess()) {
            showStudentAuthGuide();
            return;
        }
        View view = this.stateView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
            view = null;
        }
        ViewExtensionsKt.gone(view);
        ViewExtensionsKt.visible(getRefreshLayout());
        if (this.isStartWork) {
            return;
        }
        super.startWork();
        this.isStartWork = true;
    }

    private final void showStudentAuthGuide() {
        View view = this.stateView;
        TextView textView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateView");
            view = null;
        }
        ViewExtensionsKt.visible(view);
        ViewExtensionsKt.gone(getRefreshLayout());
        ImageView imageView = this.stateIv;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateIv");
            imageView = null;
        }
        imageView.setImageResource(R$drawable.post_auth_guide);
        TextView textView2 = this.stateTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateTv");
            textView2 = null;
        }
        textView2.setText(getString(R$string.post_auth_guide_tooltip));
        TextView textView3 = this.actionBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionBtn");
            textView3 = null;
        }
        textView3.setText(getString(R$string.post_go_auth_btn));
        TextView textView4 = this.actionBtn;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionBtn");
        } else {
            textView = textView4;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.community.topic.detail.AlumnusTopicDetailFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AlumnusTopicDetailFragment.showStudentAuthGuide$lambda$1(this.f$0, view2);
            }
        });
    }

    public static final void showStudentAuthGuide$lambda$1(AlumnusTopicDetailFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.toStudentAuthPage();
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
        ImageView imageView = this.stateIv;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateIv");
            imageView = null;
        }
        imageView.setImageResource(R$drawable.post_login_guide);
        TextView textView2 = this.stateTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateTv");
            textView2 = null;
        }
        textView2.setText(getString(R$string.post_login_guide_tooltip));
        TextView textView3 = this.actionBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionBtn");
            textView3 = null;
        }
        textView3.setText(getString(R$string.post_login_btn));
        TextView textView4 = this.actionBtn;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionBtn");
        } else {
            textView = textView4;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.community.topic.detail.AlumnusTopicDetailFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AlumnusTopicDetailFragment.showLoginGuide$lambda$2(this.f$0, view2);
            }
        });
    }

    public static final void showLoginGuide$lambda$2(AlumnusTopicDetailFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CoroutineExtensionsKt.launch$default(this$0, (CoroutineContext) null, (CoroutineStart) null, new AlumnusTopicDetailFragment$showLoginGuide$1$1(null), 3, (Object) null);
    }

    private final void toStudentAuthPage() {
        RouterExtensionsKt.openWebViewUrl(this, LocalUrlConfig.INSTANCE.getSTUDENT_AUTHENTICATE_URL());
    }
}
