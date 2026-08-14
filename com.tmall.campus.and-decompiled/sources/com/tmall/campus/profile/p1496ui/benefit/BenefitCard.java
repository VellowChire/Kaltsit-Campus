package com.tmall.campus.profile.p1496ui.benefit;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.AuthStatus;
import com.tmall.campus.profile.R$drawable;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.R$string;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BenefitCard.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\"\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020%R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/benefit/BenefitCard;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "benefitScrollView", "Lcom/tmall/campus/profile/ui/benefit/BenefitCardScrollView;", "ivAuthIcon", "Landroid/widget/ImageView;", "ivAuthTriple", "ivBgWidget", "Landroid/view/View;", "ivMember", "llAuth", "Landroid/widget/LinearLayout;", "value", "Lkotlin/Function0;", "", "onAuthClickListener", "getOnAuthClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnAuthClickListener", "(Lkotlin/jvm/functions/Function0;)V", "tvAuth", "Landroid/widget/TextView;", "tvCampus", "tvSave", "bindData", "", "campusName", "", "saveAmount", "memberBenefit", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$MemberBenefitV2;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BenefitCard extends ConstraintLayout {

    @NotNull
    public final BenefitCardScrollView benefitScrollView;

    @NotNull
    public final ImageView ivAuthIcon;

    @NotNull
    public final ImageView ivAuthTriple;

    @NotNull
    public final View ivBgWidget;

    @NotNull
    public final ImageView ivMember;

    @NotNull
    public final LinearLayout llAuth;

    @Nullable
    public Function0<Boolean> onAuthClickListener;

    @NotNull
    public final TextView tvAuth;

    @NotNull
    public final TextView tvCampus;

    @NotNull
    public final TextView tvSave;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BenefitCard(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BenefitCard(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BenefitCard(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BenefitCard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.benefit_card, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.iv_member);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivMember = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.tv_campus);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvCampus = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.tv_save);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvSave = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.ll_auth);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById4;
        this.llAuth = linearLayout;
        View viewFindViewById5 = findViewById(R$id.iv_auth_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.ivAuthIcon = (ImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.tv_auth);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvAuth = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.iv_bg_widget);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.ivBgWidget = viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.benefit_scroll_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.benefitScrollView = (BenefitCardScrollView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.iv_auth_triple);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.ivAuthTriple = (ImageView) viewFindViewById9;
        setClipChildren(false);
        setClipToPadding(false);
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.benefit.BenefitCard.1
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
                Function0<Boolean> onAuthClickListener = BenefitCard.this.getOnAuthClickListener();
                if (onAuthClickListener != null) {
                    onAuthClickListener.invoke();
                }
            }
        });
    }

    @Nullable
    public final Function0<Boolean> getOnAuthClickListener() {
        return this.onAuthClickListener;
    }

    public final void setOnAuthClickListener(@Nullable Function0<Boolean> function0) {
        this.onAuthClickListener = function0;
        this.benefitScrollView.setOnAuthCheck(function0);
    }

    public final void bindData(@Nullable String campusName, @Nullable String saveAmount, @NotNull ProfileFrameworkV2Info.MemberBenefitV2 memberBenefit) {
        Double doubleOrNull;
        Intrinsics.checkNotNullParameter(memberBenefit, "memberBenefit");
        this.tvCampus.setText(campusName);
        if (((saveAmount == null || (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(saveAmount)) == null) ? 0.0d : doubleOrNull.doubleValue()) > 0.0d) {
            ViewExtensionsKt.visible(this.tvSave);
            this.tvSave.setCompoundDrawablesRelativeWithIntrinsicBounds(R$drawable.ic_yellow_light, 0, 0, 0);
            this.tvSave.setText(getContext().getString(R$string.save_money, saveAmount));
            TextView textView = this.tvSave;
            if (saveAmount == null) {
                saveAmount = "";
            }
            TextViewExtensionsKt.setBoldKeyword$default(textView, saveAmount, false, 2, null);
        } else {
            this.tvSave.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            ViewExtensionsKt.gone(this.tvSave);
        }
        this.benefitScrollView.setMemberBenefitData(memberBenefit);
        UserCenter userCenter = UserCenter.INSTANCE;
        if (userCenter.isStudentOrSeniorAuthed()) {
            ViewExtensionsKt.visible(this.ivBgWidget);
            setBackgroundResource(R$drawable.bg_rec_ff4669_ff738e);
            if (userCenter.isStudentAuthSuccess()) {
                ViewExtensionsKt.visible(this.tvCampus);
                ViewExtensionsKt.visible(this.tvSave);
                ViewExtensionsKt.gone(this.llAuth);
                ViewExtensionsKt.gone(this.ivAuthTriple);
                this.ivMember.setImageResource(R$drawable.ic_student_member);
                return;
            }
            ViewExtensionsKt.gone(this.tvCampus);
            ViewExtensionsKt.gone(this.tvSave);
            ViewExtensionsKt.visible(this.llAuth);
            ViewExtensionsKt.visible(this.ivAuthTriple);
            this.ivMember.setImageResource(R$drawable.ic_pre_student_member);
            this.llAuth.setBackgroundResource(R$drawable.bg_auth_collage_btn);
            this.ivAuthTriple.setImageResource(R$drawable.ic_auth_collage_triple);
            String studentAuthStatus = userCenter.getStudentAuthStatus();
            if (Intrinsics.areEqual(studentAuthStatus, AuthStatus.NOT_AUTHENTICATE.getValue())) {
                this.tvAuth.setText(getContext().getString(R$string.college_auth));
                this.ivAuthIcon.setImageResource(0);
                return;
            }
            if (Intrinsics.areEqual(studentAuthStatus, AuthStatus.UNDER_REVIEW.getValue())) {
                this.tvAuth.setText(getContext().getString(R$string.authing));
                this.ivAuthIcon.setImageResource(R$drawable.ic_gold_time);
                return;
            } else if (Intrinsics.areEqual(studentAuthStatus, AuthStatus.AUTHENTICATE_FAILED.getValue())) {
                this.tvAuth.setText(getContext().getString(R$string.not_pass));
                this.ivAuthIcon.setImageResource(R$drawable.ic_gold_x);
                return;
            } else if (Intrinsics.areEqual(studentAuthStatus, AuthStatus.AUTH_EXPIRE.getValue())) {
                this.tvAuth.setText(getContext().getString(R$string.over_auth));
                this.ivAuthIcon.setImageResource(R$drawable.ic_gold_info);
                return;
            } else {
                this.tvAuth.setText(getContext().getString(R$string.authing));
                this.ivAuthIcon.setImageResource(R$drawable.ic_gold_time);
                return;
            }
        }
        ViewExtensionsKt.gone(this.ivBgWidget);
        ViewExtensionsKt.gone(this.tvCampus);
        ViewExtensionsKt.gone(this.tvSave);
        ViewExtensionsKt.visible(this.llAuth);
        ViewExtensionsKt.visible(this.ivAuthTriple);
        this.ivMember.setImageResource(R$drawable.ic_not_student_member);
        this.llAuth.setBackgroundResource(R$drawable.bg_auth_btn);
        this.ivAuthTriple.setImageResource(R$drawable.ic_auth_triple);
        setBackgroundResource(R$drawable.bg_rec_ffa3a7b3_to_ff7b859b);
        String studentAuthStatus2 = userCenter.getStudentAuthStatus();
        AuthStatus authStatus = AuthStatus.NOT_AUTHENTICATE;
        if (Intrinsics.areEqual(studentAuthStatus2, authStatus.getValue())) {
            String seniorStudentAuthStatus = userCenter.getSeniorStudentAuthStatus();
            if (Intrinsics.areEqual(seniorStudentAuthStatus, authStatus.getValue())) {
                this.tvAuth.setText(getContext().getString(R$string.auth_now));
                this.ivAuthIcon.setImageResource(0);
                return;
            }
            if (Intrinsics.areEqual(seniorStudentAuthStatus, AuthStatus.UNDER_REVIEW.getValue())) {
                this.tvAuth.setText(getContext().getString(R$string.authing));
                this.ivAuthIcon.setImageResource(R$drawable.ic_gold_time);
                return;
            } else if (Intrinsics.areEqual(seniorStudentAuthStatus, AuthStatus.AUTHENTICATE_FAILED.getValue())) {
                this.tvAuth.setText(getContext().getString(R$string.not_pass));
                this.ivAuthIcon.setImageResource(R$drawable.ic_gold_x);
                return;
            } else if (Intrinsics.areEqual(seniorStudentAuthStatus, AuthStatus.AUTH_EXPIRE.getValue())) {
                this.tvAuth.setText(getContext().getString(R$string.over_auth));
                this.ivAuthIcon.setImageResource(R$drawable.ic_gold_info);
                return;
            } else {
                this.tvAuth.setText(getContext().getString(R$string.authing));
                this.ivAuthIcon.setImageResource(R$drawable.ic_gold_time);
                return;
            }
        }
        AuthStatus authStatus2 = AuthStatus.UNDER_REVIEW;
        if (Intrinsics.areEqual(studentAuthStatus2, authStatus2.getValue())) {
            this.tvAuth.setText(getContext().getString(R$string.authing));
            this.ivAuthIcon.setImageResource(R$drawable.ic_gold_time);
            return;
        }
        if (Intrinsics.areEqual(studentAuthStatus2, AuthStatus.AUTHENTICATE_FAILED.getValue())) {
            if (Intrinsics.areEqual(userCenter.getSeniorStudentAuthStatus(), authStatus2.getValue())) {
                this.tvAuth.setText(getContext().getString(R$string.authing));
                this.ivAuthIcon.setImageResource(R$drawable.ic_gold_time);
                return;
            } else {
                this.tvAuth.setText(getContext().getString(R$string.not_pass));
                this.ivAuthIcon.setImageResource(R$drawable.ic_gold_x);
                return;
            }
        }
        if (Intrinsics.areEqual(studentAuthStatus2, AuthStatus.AUTH_EXPIRE.getValue())) {
            if (Intrinsics.areEqual(userCenter.getSeniorStudentAuthStatus(), authStatus2.getValue())) {
                this.tvAuth.setText(getContext().getString(R$string.authing));
                this.ivAuthIcon.setImageResource(R$drawable.ic_gold_time);
                return;
            } else {
                this.tvAuth.setText(getContext().getString(R$string.over_auth));
                this.ivAuthIcon.setImageResource(R$drawable.ic_gold_info);
                return;
            }
        }
        this.tvAuth.setText(getContext().getString(R$string.authing));
        this.ivAuthIcon.setImageResource(R$drawable.ic_gold_time);
    }
}
