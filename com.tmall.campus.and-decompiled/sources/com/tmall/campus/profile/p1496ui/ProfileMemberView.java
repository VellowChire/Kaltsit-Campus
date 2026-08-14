package com.tmall.campus.profile.p1496ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.profile.R$drawable;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.R$string;
import com.tmall.campus.profile.bean.ProfileFrameworkInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileMemberView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Deprecated(message = "ProfileTopView")
@Metadata(m86442d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010:\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020<H\u0002J\b\u0010=\u001a\u00020\u001bH\u0002J\b\u0010>\u001a\u00020\u001bH\u0002J\u0010\u0010?\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010@\u001a\u00020\u001bH\u0002J\u0010\u0010A\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020<H\u0002J\b\u0010B\u001a\u00020\u001bH\u0002J\u000e\u0010C\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020<J\u000e\u0010D\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-J\u0012\u0010E\u001a\u00020\u001b2\b\u0010F\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u0010G\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020IH\u0002R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0018\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\"\u0010#\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010.\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b0\u00101R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000¨\u0006K"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/ProfileMemberView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "clAuthentication", "clMemberBg", "clSaveMoney", "ivArrowDown", "Landroid/widget/ImageView;", "ivAuthenticationArrow", "ivMemberTitle", "ivSaveMoneyArrow", "ivScanLight", "ivViewMoreArrow", "memberList", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$MemberBenefit;", "onMemberItemClickListener", "Lkotlin/Function1;", "", "", "getOnMemberItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnMemberItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onSaveMoneyClickListener", "getOnSaveMoneyClickListener", "setOnSaveMoneyClickListener", "onStudentAuthClickListener", "Lkotlin/Function0;", "getOnStudentAuthClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnStudentAuthClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onViewMoreClickListener", "getOnViewMoreClickListener", "setOnViewMoreClickListener", "owner", "Landroidx/lifecycle/LifecycleOwner;", "profileMemberAdapter", "Lcom/tmall/campus/profile/ui/ProfileMemberAdapter;", "getProfileMemberAdapter", "()Lcom/tmall/campus/profile/ui/ProfileMemberAdapter;", "profileMemberAdapter$delegate", "Lkotlin/Lazy;", "rvProfileMember", "Landroidx/recyclerview/widget/RecyclerView;", "tvAuthentication", "Landroid/widget/TextView;", "tvSaveMoney", "tvViewMore", WeexContainerFragment.KEY_INIT_DATA, "memberResource", "Lcom/tmall/campus/profile/bean/ProfileFrameworkInfo$MemberResource;", "initListener", "initRecyclerView", "initView", "observeLifecycle", "registerBindExposureTag", "scanLight", "setData", "setLifecycleOwner", "setUserInfo", "authStatus", "showScanViewAnim", "view", "Landroid/view/View;", "bgView", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nProfileMemberView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileMemberView.kt\ncom/tmall/campus/profile/ui/ProfileMemberView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,274:1\n1#2:275\n*E\n"})
public final class ProfileMemberView extends ConstraintLayout {
    public ConstraintLayout clAuthentication;
    public ConstraintLayout clMemberBg;
    public ConstraintLayout clSaveMoney;
    public ImageView ivArrowDown;
    public ImageView ivAuthenticationArrow;
    public ImageView ivMemberTitle;
    public ImageView ivSaveMoneyArrow;
    public ImageView ivScanLight;
    public ImageView ivViewMoreArrow;

    @Nullable
    public List<ProfileFrameworkInfo.MemberBenefit> memberList;

    @Nullable
    public Function1<? super String, Unit> onMemberItemClickListener;

    @Nullable
    public Function1<? super String, Unit> onSaveMoneyClickListener;

    @Nullable
    public Function0<Unit> onStudentAuthClickListener;

    @Nullable
    public Function1<? super String, Unit> onViewMoreClickListener;

    @Nullable
    public LifecycleOwner owner;

    /* JADX INFO: renamed from: profileMemberAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy profileMemberAdapter;
    public RecyclerView rvProfileMember;
    public TextView tvAuthentication;
    public TextView tvSaveMoney;
    public TextView tvViewMore;

    @Nullable
    public final Function1<String, Unit> getOnSaveMoneyClickListener() {
        return this.onSaveMoneyClickListener;
    }

    public final void setOnSaveMoneyClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onSaveMoneyClickListener = function1;
    }

    @Nullable
    public final Function1<String, Unit> getOnViewMoreClickListener() {
        return this.onViewMoreClickListener;
    }

    public final void setOnViewMoreClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onViewMoreClickListener = function1;
    }

    @Nullable
    public final Function1<String, Unit> getOnMemberItemClickListener() {
        return this.onMemberItemClickListener;
    }

    public final void setOnMemberItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onMemberItemClickListener = function1;
    }

    @Nullable
    public final Function0<Unit> getOnStudentAuthClickListener() {
        return this.onStudentAuthClickListener;
    }

    public final void setOnStudentAuthClickListener(@Nullable Function0<Unit> function0) {
        this.onStudentAuthClickListener = function0;
    }

    private final ProfileMemberAdapter getProfileMemberAdapter() {
        return (ProfileMemberAdapter) this.profileMemberAdapter.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileMemberView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileMemberView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileMemberView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.profileMemberAdapter = LazyKt__LazyJVMKt.lazy(new Function0<ProfileMemberAdapter>() { // from class: com.tmall.campus.profile.ui.ProfileMemberView$profileMemberAdapter$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ProfileMemberAdapter invoke() {
                return new ProfileMemberAdapter();
            }
        });
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_profile_member, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.cl_member_bg);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.clMemberBg = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.iv_member_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivMemberTitle = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.cl_save_money);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.clSaveMoney = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_save_money);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvSaveMoney = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.iv_save_money_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.ivSaveMoneyArrow = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.iv_arrow_down);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.ivArrowDown = (ImageView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.tv_view_more);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvViewMore = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R$id.iv_view_more_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivViewMoreArrow = (ImageView) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R$id.cl_authentication);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.clAuthentication = (ConstraintLayout) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R$id.tv_authentication);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.tvAuthentication = (TextView) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R$id.iv_authentication_arrow);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.ivAuthenticationArrow = (ImageView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R$id.rv_profile_member);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.rvProfileMember = (RecyclerView) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R$id.iv_scan_light);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.ivScanLight = (ImageView) viewFindViewById13;
        ConstraintLayout constraintLayout = this.clAuthentication;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAuthentication");
            constraintLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = -((int) Resource.getDimens(R$dimen.dp_22));
        ConstraintLayout constraintLayout3 = this.clAuthentication;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAuthentication");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        constraintLayout2.setLayoutParams(layoutParams2);
        initRecyclerView();
        initListener();
    }

    public final void registerBindExposureTag(ProfileFrameworkInfo.MemberResource memberResource) {
        Logger logger = Logger.INSTANCE;
        TextView textView = this.tvViewMore;
        ConstraintLayout constraintLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvViewMore");
            textView = null;
        }
        String block = BlockEnum.PROFILEBLOCK_RIGHT_MORE.getBlock();
        BeanUtils beanUtils = BeanUtils.INSTANCE;
        logger.bindExposureTag(textView, block, "0", beanUtils.beanListToMap(memberResource));
        ConstraintLayout constraintLayout2 = this.clSaveMoney;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSaveMoney");
            constraintLayout2 = null;
        }
        logger.bindExposureTag(constraintLayout2, BlockEnum.PROFILEBLOCK_RIGHT_SAVEMONEY.getBlock(), "0", beanUtils.beanListToMap(memberResource));
        HashMap map = new HashMap();
        String studentCheckStatus = memberResource.getStudentCheckStatus();
        if (studentCheckStatus != null) {
        }
        ConstraintLayout constraintLayout3 = this.clAuthentication;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAuthentication");
        } else {
            constraintLayout = constraintLayout3;
        }
        logger.bindExposureTag(constraintLayout, BlockEnum.PROFILEBLOCK_RIGHT_STUDENTAUDIT.getBlock(), "0", map);
    }

    public final void setLifecycleOwner(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.owner = owner;
        observeLifecycle();
    }

    public final void observeLifecycle() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.owner;
        if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return;
        }
        lifecycle.addObserver(new LifecycleObserver() { // from class: com.tmall.campus.profile.ui.ProfileMemberView.observeLifecycle.1
            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                ProfileMemberView.this.scanLight();
            }
        });
    }

    public final void scanLight() {
        ImageView imageView = this.ivScanLight;
        ConstraintLayout constraintLayout = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivScanLight");
            imageView = null;
        }
        ConstraintLayout constraintLayout2 = this.clMemberBg;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMemberBg");
        } else {
            constraintLayout = constraintLayout2;
        }
        showScanViewAnim(imageView, constraintLayout);
    }

    public final void showScanViewAnim(View view, View bgView) {
        ImageView imageView = this.ivScanLight;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivScanLight");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        Path path = new Path();
        path.moveTo(bgView.getLeft(), bgView.getTop());
        path.lineTo(bgView.getRight(), bgView.getBottom());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", "translationY", path);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(200L);
        animatorSet.setDuration(1000L);
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.start();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.tmall.campus.profile.ui.ProfileMemberView$showScanViewAnim$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ImageView imageView2 = this.this$0.ivScanLight;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivScanLight");
                    imageView2 = null;
                }
                ViewExtensionsKt.gone(imageView2);
            }
        });
    }

    private final void initListener() {
        ConstraintLayout constraintLayout = this.clMemberBg;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMemberBg");
            constraintLayout = null;
        }
        constraintLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tmall.campus.profile.ui.ProfileMemberView.initListener.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                ConstraintLayout constraintLayout2 = ProfileMemberView.this.clMemberBg;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clMemberBg");
                    constraintLayout2 = null;
                }
                constraintLayout2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView = this.rvProfileMember;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvProfileMember");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(getProfileMemberAdapter());
    }

    public final void setData(@NotNull ProfileFrameworkInfo.MemberResource memberResource) {
        Intrinsics.checkNotNullParameter(memberResource, "memberResource");
        initData(memberResource);
        setUserInfo(memberResource.getStudentCheckStatus());
        registerBindExposureTag(memberResource);
        List<ProfileFrameworkInfo.MemberBenefit> functions = memberResource.getFunctions();
        this.memberList = functions;
        List<ProfileFrameworkInfo.MemberBenefit> list = functions;
        if (list != null && !list.isEmpty()) {
            getProfileMemberAdapter().setOnItemClickListener(this.onMemberItemClickListener);
            List<ProfileFrameworkInfo.MemberBenefit> list2 = this.memberList;
            if (list2 != null) {
                getProfileMemberAdapter().setData(list2, memberResource.getStudentCheckStatus());
            }
        }
        scanLight();
    }

    public final void initData(final ProfileFrameworkInfo.MemberResource memberResource) {
        String saveMoney = memberResource.getSaveMoney();
        ConstraintLayout constraintLayout = null;
        if (saveMoney == null || StringsKt__StringsJVMKt.isBlank(saveMoney)) {
            ConstraintLayout constraintLayout2 = this.clSaveMoney;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clSaveMoney");
                constraintLayout2 = null;
            }
            ViewExtensionsKt.gone(constraintLayout2);
            ImageView imageView = this.ivArrowDown;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivArrowDown");
                imageView = null;
            }
            ViewExtensionsKt.gone(imageView);
        } else {
            ConstraintLayout constraintLayout3 = this.clSaveMoney;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clSaveMoney");
                constraintLayout3 = null;
            }
            ViewExtensionsKt.visible(constraintLayout3);
            ImageView imageView2 = this.ivArrowDown;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivArrowDown");
                imageView2 = null;
            }
            ViewExtensionsKt.visible(imageView2);
            TextView textView = this.tvSaveMoney;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSaveMoney");
                textView = null;
            }
            textView.setText(memberResource.getSaveMoney());
        }
        ConstraintLayout constraintLayout4 = this.clSaveMoney;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSaveMoney");
            constraintLayout4 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout4, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileMemberView.initData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Function1<String, Unit> onSaveMoneyClickListener;
                String saveMoneyJumpUrl = memberResource.getSaveMoneyJumpUrl();
                if (saveMoneyJumpUrl != null && (onSaveMoneyClickListener = this.getOnSaveMoneyClickListener()) != null) {
                    onSaveMoneyClickListener.invoke(saveMoneyJumpUrl);
                }
                HashMap map = new HashMap();
                String saveMoney2 = memberResource.getSaveMoney();
                if (saveMoney2 != null) {
                }
                String saveMoneyJumpUrl2 = memberResource.getSaveMoneyJumpUrl();
                if (saveMoneyJumpUrl2 != null) {
                }
                Logger.INSTANCE.viewClick("Page_Mine", BlockEnum.PROFILEBLOCK_RIGHT_SAVEMONEY.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, map));
            }
        });
        TextView textView2 = this.tvViewMore;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvViewMore");
            textView2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileMemberView.initData.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Function1<String, Unit> onViewMoreClickListener;
                String jumpUrl = memberResource.getJumpUrl();
                if (jumpUrl != null && (onViewMoreClickListener = this.getOnViewMoreClickListener()) != null) {
                    onViewMoreClickListener.invoke(jumpUrl);
                }
                HashMap map = new HashMap();
                String jumpUrl2 = memberResource.getJumpUrl();
                if (jumpUrl2 != null) {
                }
                Logger.INSTANCE.viewClick("Page_Mine", BlockEnum.PROFILEBLOCK_RIGHT_MORE.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, map));
            }
        });
        ConstraintLayout constraintLayout5 = this.clAuthentication;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clAuthentication");
        } else {
            constraintLayout = constraintLayout5;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.ProfileMemberView.initData.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Function0<Unit> onStudentAuthClickListener = ProfileMemberView.this.getOnStudentAuthClickListener();
                if (onStudentAuthClickListener != null) {
                    onStudentAuthClickListener.invoke();
                }
                HashMap map = new HashMap();
                String studentCheckStatus = memberResource.getStudentCheckStatus();
                if (studentCheckStatus != null) {
                }
                Logger.INSTANCE.viewClick("Page_Mine", BlockEnum.PROFILEBLOCK_RIGHT_STUDENTAUDIT.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, map));
            }
        });
    }

    private final void setUserInfo(String authStatus) {
        AuthStatus authStatus2 = AuthStatus.AUTHENTICATED;
        ImageView imageView = null;
        if (Intrinsics.areEqual(authStatus, authStatus2.getValue())) {
            ConstraintLayout constraintLayout = this.clAuthentication;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAuthentication");
                constraintLayout = null;
            }
            ViewExtensionsKt.gone(constraintLayout);
        } else if (Intrinsics.areEqual(authStatus, AuthStatus.AUTHENTICATE_FAILED.getValue())) {
            ConstraintLayout constraintLayout2 = this.clAuthentication;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAuthentication");
                constraintLayout2 = null;
            }
            ViewExtensionsKt.visible(constraintLayout2);
            ImageView imageView2 = this.ivAuthenticationArrow;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAuthenticationArrow");
                imageView2 = null;
            }
            ViewExtensionsKt.visible(imageView2);
            ConstraintLayout constraintLayout3 = this.clAuthentication;
            if (constraintLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAuthentication");
                constraintLayout3 = null;
            }
            constraintLayout3.setEnabled(true);
            TextView textView = this.tvAuthentication;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAuthentication");
                textView = null;
            }
            textView.setText(Resource.getString(R$string.profile_authentication_failed));
        } else if (Intrinsics.areEqual(authStatus, AuthStatus.UNDER_REVIEW.getValue())) {
            ConstraintLayout constraintLayout4 = this.clAuthentication;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAuthentication");
                constraintLayout4 = null;
            }
            ViewExtensionsKt.visible(constraintLayout4);
            ImageView imageView3 = this.ivAuthenticationArrow;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAuthenticationArrow");
                imageView3 = null;
            }
            ViewExtensionsKt.gone(imageView3);
            ConstraintLayout constraintLayout5 = this.clAuthentication;
            if (constraintLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAuthentication");
                constraintLayout5 = null;
            }
            constraintLayout5.setEnabled(false);
            TextView textView2 = this.tvAuthentication;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAuthentication");
                textView2 = null;
            }
            textView2.setText(Resource.getString(R$string.profile_under_review));
        } else if (Intrinsics.areEqual(authStatus, AuthStatus.NOT_AUTHENTICATE.getValue())) {
            ImageView imageView4 = this.ivAuthenticationArrow;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAuthenticationArrow");
                imageView4 = null;
            }
            ViewExtensionsKt.visible(imageView4);
            ConstraintLayout constraintLayout6 = this.clAuthentication;
            if (constraintLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAuthentication");
                constraintLayout6 = null;
            }
            ViewExtensionsKt.visible(constraintLayout6);
            ConstraintLayout constraintLayout7 = this.clAuthentication;
            if (constraintLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAuthentication");
                constraintLayout7 = null;
            }
            constraintLayout7.setEnabled(true);
            TextView textView3 = this.tvAuthentication;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAuthentication");
                textView3 = null;
            }
            textView3.setText(Resource.getString(R$string.profile_authenticate));
        } else if (Intrinsics.areEqual(authStatus, AuthStatus.AUTH_EXPIRE.getValue())) {
            ImageView imageView5 = this.ivAuthenticationArrow;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAuthenticationArrow");
                imageView5 = null;
            }
            ViewExtensionsKt.visible(imageView5);
            ConstraintLayout constraintLayout8 = this.clAuthentication;
            if (constraintLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAuthentication");
                constraintLayout8 = null;
            }
            ViewExtensionsKt.visible(constraintLayout8);
            ConstraintLayout constraintLayout9 = this.clAuthentication;
            if (constraintLayout9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clAuthentication");
                constraintLayout9 = null;
            }
            constraintLayout9.setEnabled(true);
            TextView textView4 = this.tvAuthentication;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAuthentication");
                textView4 = null;
            }
            textView4.setText(Resource.getString(R$string.profile_authentication_expire));
        }
        if (Intrinsics.areEqual(authStatus, authStatus2.getValue())) {
            ConstraintLayout constraintLayout10 = this.clMemberBg;
            if (constraintLayout10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clMemberBg");
                constraintLayout10 = null;
            }
            Resource resource = Resource.INSTANCE;
            constraintLayout10.setBackground(resource.getDrawable(R$drawable.bg_student_member_benefits));
            ImageView imageView6 = this.ivMemberTitle;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivMemberTitle");
                imageView6 = null;
            }
            imageView6.setImageResource(R$drawable.ic_student_member_title);
            ConstraintLayout constraintLayout11 = this.clSaveMoney;
            if (constraintLayout11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clSaveMoney");
                constraintLayout11 = null;
            }
            constraintLayout11.setBackground(resource.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_student_member_save_money));
            TextView textView5 = this.tvSaveMoney;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSaveMoney");
                textView5 = null;
            }
            textView5.setTextColor(resource.getColor(R$color.ct_student_member_save_money));
            ImageView imageView7 = this.ivSaveMoneyArrow;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSaveMoneyArrow");
                imageView7 = null;
            }
            imageView7.setImageResource(R$drawable.ic_student_member_arrow);
            ImageView imageView8 = this.ivArrowDown;
            if (imageView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivArrowDown");
                imageView8 = null;
            }
            imageView8.setImageResource(R$drawable.ic_student_member_arrow_down);
            TextView textView6 = this.tvViewMore;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvViewMore");
                textView6 = null;
            }
            textView6.setTextColor(resource.getColor(R$color.ct_student_view_more));
            ImageView imageView9 = this.ivViewMoreArrow;
            if (imageView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivViewMoreArrow");
            } else {
                imageView = imageView9;
            }
            imageView.setImageResource(R$drawable.ic_student_member_arrow);
            return;
        }
        ConstraintLayout constraintLayout12 = this.clMemberBg;
        if (constraintLayout12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clMemberBg");
            constraintLayout12 = null;
        }
        Resource resource2 = Resource.INSTANCE;
        constraintLayout12.setBackground(resource2.getDrawable(R$drawable.bg_mengxin_member_benefits));
        ImageView imageView10 = this.ivMemberTitle;
        if (imageView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMemberTitle");
            imageView10 = null;
        }
        imageView10.setImageResource(R$drawable.ic_mengxin_member_title);
        ConstraintLayout constraintLayout13 = this.clSaveMoney;
        if (constraintLayout13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSaveMoney");
            constraintLayout13 = null;
        }
        constraintLayout13.setBackground(resource2.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_mengxin_member_save_money));
        TextView textView7 = this.tvSaveMoney;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSaveMoney");
            textView7 = null;
        }
        textView7.setTextColor(resource2.getColor(R$color.ct_mengxin_view_more));
        ImageView imageView11 = this.ivSaveMoneyArrow;
        if (imageView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSaveMoneyArrow");
            imageView11 = null;
        }
        imageView11.setImageResource(R$drawable.ic_mengxin_member_arrow);
        ImageView imageView12 = this.ivArrowDown;
        if (imageView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivArrowDown");
            imageView12 = null;
        }
        imageView12.setImageResource(R$drawable.ic_mengxin_member_arrow_down);
        TextView textView8 = this.tvViewMore;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvViewMore");
            textView8 = null;
        }
        textView8.setTextColor(resource2.getColor(R$color.ct_mengxin_view_more));
        ImageView imageView13 = this.ivViewMoreArrow;
        if (imageView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivViewMoreArrow");
        } else {
            imageView = imageView13;
        }
        imageView.setImageResource(R$drawable.ic_mengxin_member_arrow);
    }
}
