package com.tmall.campus.profile.p1496ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.profile.bean.ProfileFrameworkV2Info;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileMyServiceScrollView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\b&\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002J\b\u0010\u0019\u001a\u00020\tH&J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0014\u0010\u001b\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016J\u000e\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eR(\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/widget/ProfileMyServiceScrollView;", "Landroid/widget/HorizontalScrollView;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onModuleClickListener", "Lkotlin/Function1;", "", "", "getOnModuleClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnModuleClickListener", "(Lkotlin/jvm/functions/Function1;)V", "profileModuleView", "Lcom/tmall/campus/profile/ui/widget/ProfileModuleView;", "dataFilter", "", "Lcom/tmall/campus/profile/bean/ProfileFrameworkV2Info$ToolInfoV2;", "list", "getItemLayoutId", "initView", "setData", "setSingleLineCount", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nProfileMyServiceScrollView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileMyServiceScrollView.kt\ncom/tmall/campus/profile/ui/widget/ProfileMyServiceScrollView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n766#2:53\n857#2,2:54\n*S KotlinDebug\n*F\n+ 1 ProfileMyServiceScrollView.kt\ncom/tmall/campus/profile/ui/widget/ProfileMyServiceScrollView\n*L\n48#1:53\n48#1:54,2\n*E\n"})
public abstract class ProfileMyServiceScrollView extends HorizontalScrollView {

    @Nullable
    public Function1<? super String, Unit> onModuleClickListener;

    @Nullable
    public ProfileModuleView profileModuleView;

    public abstract int getItemLayoutId();

    @Nullable
    public final Function1<String, Unit> getOnModuleClickListener() {
        return this.onModuleClickListener;
    }

    public final void setOnModuleClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onModuleClickListener = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileMyServiceScrollView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileMyServiceScrollView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileMyServiceScrollView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    public final void initView(Context context) {
        ProfileModuleView profileModuleView = this.profileModuleView;
        if (profileModuleView != null) {
            removeView(profileModuleView);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        ProfileModuleView profileModuleView2 = this.profileModuleView;
        if (profileModuleView2 != null) {
            profileModuleView2.setLayoutParams(layoutParams);
        }
        ProfileModuleView profileModuleView3 = new ProfileModuleView(context);
        this.profileModuleView = profileModuleView3;
        profileModuleView3.setItemLayout(getItemLayoutId());
        ProfileModuleView profileModuleView4 = this.profileModuleView;
        if (profileModuleView4 != null) {
            profileModuleView4.setClipChildren(false);
        }
        addView(this.profileModuleView);
    }

    public final void setData(@NotNull List<ProfileFrameworkV2Info.ToolInfoV2> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ProfileModuleView profileModuleView = this.profileModuleView;
        if (profileModuleView != null) {
            profileModuleView.setFunctionList(dataFilter(list));
        }
        ProfileModuleView profileModuleView2 = this.profileModuleView;
        if (profileModuleView2 == null) {
            return;
        }
        profileModuleView2.setOnItemClickListener(this.onModuleClickListener);
    }

    public final void setSingleLineCount(float count) {
        ProfileModuleView profileModuleView = this.profileModuleView;
        if (profileModuleView == null) {
            return;
        }
        profileModuleView.setSingleLineCount(count);
    }

    public final List<ProfileFrameworkV2Info.ToolInfoV2> dataFilter(List<ProfileFrameworkV2Info.ToolInfoV2> list) {
        String subTitle;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ProfileFrameworkV2Info.ToolInfoV2 toolInfoV2 = (ProfileFrameworkV2Info.ToolInfoV2) obj;
            String icon = toolInfoV2.getIcon();
            if ((icon != null && !StringsKt__StringsJVMKt.isBlank(icon)) || ((subTitle = toolInfoV2.getSubTitle()) != null && !StringsKt__StringsJVMKt.isBlank(subTitle))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
