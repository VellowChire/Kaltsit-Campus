package com.tmall.campus.profile.p1496ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.user.biz.ProfileKeysInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileConfigView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0003J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u0010\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aR\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/widget/ProfileConfigView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onSwitchChangedListener", "Lkotlin/Function1;", "", "", "profileKey", "", "switchConfig", "Landroid/widget/Switch;", "tvConfigName", "Landroid/widget/TextView;", "initView", "onSwitchChanged", "isChecked", "setProfileItem", "item", "Lcom/tmall/campus/user/biz/ProfileKeysInfo$ProfileItemInfo;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ProfileConfigView extends FrameLayout {

    @Nullable
    public Function1<? super Boolean, Unit> onSwitchChangedListener;

    @Nullable
    public String profileKey;
    public Switch switchConfig;
    public TextView tvConfigName;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileConfigView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileConfigView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileConfigView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    @SuppressLint({"UseSwitchCompatOrMaterialCode"})
    public final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_profile_config, this);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_config_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvConfigName = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.switch_config);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.switchConfig = (Switch) viewFindViewById2;
    }

    public final void setProfileItem(@Nullable ProfileKeysInfo.ProfileItemInfo item) {
        Boolean booleanStrictOrNull;
        if (item != null) {
            this.profileKey = item.getProfileKey();
            TextView textView = this.tvConfigName;
            Switch r1 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvConfigName");
                textView = null;
            }
            String profileName = item.getProfileName();
            if (profileName == null) {
                profileName = "";
            }
            textView.setText(profileName);
            Switch r0 = this.switchConfig;
            if (r0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("switchConfig");
                r0 = null;
            }
            String profileValue = item.getProfileValue();
            r0.setChecked((profileValue == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(profileValue)) == null) ? false : booleanStrictOrNull.booleanValue());
            Switch r4 = this.switchConfig;
            if (r4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("switchConfig");
            } else {
                r1 = r4;
            }
            r1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tmall.campus.profile.ui.widget.ProfileConfigView$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    ProfileConfigView.setProfileItem$lambda$2$lambda$1(this.f$0, compoundButton, z);
                }
            });
        }
    }

    public static final void setProfileItem$lambda$2$lambda$1(ProfileConfigView this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onSwitchChanged(z);
    }

    public final void onSwitchChanged(boolean isChecked) {
        String str = this.profileKey;
        if (str != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new ProfileConfigView$onSwitchChanged$1$1(str, isChecked, this, null), 3, (Object) null);
        }
    }
}
