package com.tmall.campus.profile.p1496ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.community.TextTabLayout;
import com.tmall.campus.profile.bean.ProfilePostInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileTabLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH\u0007J\u001a\u0010\u0018\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0016¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/widget/ProfileTabLayout;", "Lcom/tmall/campus/ui/widget/community/TextTabLayout;", "Lcom/tmall/campus/profile/bean/ProfilePostInfo$ProfileLocationInfo;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getProfileTabList", "", "getTabText", "", "tabContent", "initTabContent", "", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "position", "updateTabCount", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "updateTabSelectStatus", "isSelected", "", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nProfileTabLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileTabLayout.kt\ncom/tmall/campus/profile/ui/widget/ProfileTabLayout\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
public final class ProfileTabLayout extends TextTabLayout<ProfilePostInfo.ProfileLocationInfo> {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileTabLayout(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileTabLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.tmall.campus.p1499ui.widget.community.TextTabLayout
    @Nullable
    public String getTabText(@NotNull ProfilePostInfo.ProfileLocationInfo tabContent) {
        Intrinsics.checkNotNullParameter(tabContent, "tabContent");
        return tabContent.getLocationName();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    @Override // com.tmall.campus.p1499ui.widget.community.TextTabLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initTabContent(@NotNull TabLayout.Tab tab, int position) {
        String postCount;
        Intrinsics.checkNotNullParameter(tab, "tab");
        super.initTabContent(tab, position);
        View customView = tab.getCustomView();
        TextView textView = customView != null ? (TextView) customView.findViewById(R$id.tv_post_count) : null;
        View customView2 = tab.getCustomView();
        ImageView imageView = customView2 != null ? (ImageView) customView2.findViewById(R$id.iv_post_tab) : null;
        if (textView != null) {
            ProfilePostInfo.ProfileLocationInfo profileLocationInfo = (ProfilePostInfo.ProfileLocationInfo) CollectionsKt___CollectionsKt.getOrNull(getTabContentList(), position);
            if (profileLocationInfo == null || (postCount = profileLocationInfo.getPostCount()) == null) {
                postCount = "0";
                textView.setText(postCount);
            } else {
                if (!(!StringsKt__StringsJVMKt.isBlank(postCount))) {
                    postCount = null;
                }
                if (postCount == null) {
                }
                textView.setText(postCount);
            }
        }
        ProfilePostInfo.ProfileLocationInfo profileLocationInfo2 = (ProfilePostInfo.ProfileLocationInfo) CollectionsKt___CollectionsKt.getOrNull(getTabContentList(), position);
        if (Intrinsics.areEqual(profileLocationInfo2 != null ? profileLocationInfo2.getTabType() : null, "1")) {
            if (textView != null) {
                ViewExtensionsKt.visible(textView);
            }
            if (imageView != null) {
                ViewExtensionsKt.gone(imageView);
            }
        }
        ProfilePostInfo.ProfileLocationInfo profileLocationInfo3 = (ProfilePostInfo.ProfileLocationInfo) CollectionsKt___CollectionsKt.getOrNull(getTabContentList(), position);
        if (Intrinsics.areEqual(profileLocationInfo3 != null ? profileLocationInfo3.getTabType() : null, "2")) {
            if (textView != null) {
                ViewExtensionsKt.visible(textView);
            }
            if (imageView != null) {
                ViewExtensionsKt.visible(imageView);
            }
            if (imageView != null) {
                imageView.setImageResource(R$drawable.ic_post_tab_lock);
            }
        }
        ProfilePostInfo.ProfileLocationInfo profileLocationInfo4 = (ProfilePostInfo.ProfileLocationInfo) CollectionsKt___CollectionsKt.getOrNull(getTabContentList(), position);
        if (Intrinsics.areEqual(profileLocationInfo4 != null ? profileLocationInfo4.getTabType() : null, "3")) {
            if (textView != null) {
                ViewExtensionsKt.visible(textView);
            }
            if (imageView != null) {
                ViewExtensionsKt.gone(imageView);
            }
        }
    }

    @Override // com.tmall.campus.p1499ui.widget.community.TextTabLayout
    public void updateTabSelectStatus(@Nullable TabLayout.Tab tab, boolean isSelected) {
        View customView;
        super.updateTabSelectStatus(tab, isSelected);
        if (tab == null || (customView = tab.getCustomView()) == null) {
            return;
        }
        TextView textView = (TextView) customView.findViewById(R$id.tv_post_count);
        if (isSelected) {
            textView.setTypeface(textView.getTypeface(), 1);
            textView.setTextColor(Resource.INSTANCE.getColor(R$color.color_191919));
        } else {
            textView.setTypeface(Typeface.create(textView.getTypeface(), 0));
            textView.setTextColor(Resource.INSTANCE.getColor(R$color.color_999999));
        }
    }

    @SuppressLint({"SetTextI18n"})
    public final void updateTabCount(int position, int count) {
        View customView;
        if (position < 0 || position >= getTabCount()) {
            return;
        }
        TabLayout.Tab tabAt = getTabAt(position);
        TextView textView = (tabAt == null || (customView = tabAt.getCustomView()) == null) ? null : (TextView) customView.findViewById(R$id.tv_post_count);
        if (textView != null) {
            textView.setText(String.valueOf(count));
        }
        if (position < getTabContentList().size()) {
            getTabContentList().get(position).setPostCount(String.valueOf(count));
        }
    }

    @NotNull
    public final List<ProfilePostInfo.ProfileLocationInfo> getProfileTabList() {
        return getTabContentList();
    }
}
