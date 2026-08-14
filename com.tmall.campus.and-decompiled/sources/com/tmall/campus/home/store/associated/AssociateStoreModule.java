package com.tmall.campus.home.store.associated;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.store.StoreUIExtensionsKt;
import com.tmall.campus.home.store.associated.AssociatedStoreList;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AssociateStoreModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u0013\u001a\u00020\fH\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/home/store/associated/AssociateStoreModule;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "data", "Lcom/tmall/campus/home/store/associated/AssociatedStoreList$AssociatedStore;", "addAssociateLabel", "", "addAssociateStores", "addMoreStoreView", "isStoreValid", "", "Lcom/tmall/campus/home/store/associated/AssociatedStoreList$AssociatedStoreInfo;", "setData", "updateView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAssociateStoreModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssociateStoreModule.kt\ncom/tmall/campus/home/store/associated/AssociateStoreModule\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,74:1\n1855#2,2:75\n1864#2,3:77\n*S KotlinDebug\n*F\n+ 1 AssociateStoreModule.kt\ncom/tmall/campus/home/store/associated/AssociateStoreModule\n*L\n39#1:75,2\n44#1:77,3\n*E\n"})
public final class AssociateStoreModule extends LinearLayout {

    @Nullable
    public AssociatedStoreList.AssociatedStore data;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AssociateStoreModule(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AssociateStoreModule(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AssociateStoreModule(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
    }

    public /* synthetic */ AssociateStoreModule(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setData(@NotNull AssociatedStoreList.AssociatedStore data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        Logger.INSTANCE.bindExposureTag(this, BlockEnum.JOINT_STORE.getBlock(), "0", BeanUtils.INSTANCE.beanListToMap(data));
        updateView();
    }

    public final void updateView() {
        removeAllViews();
        addAssociateLabel();
        addAssociateStores();
    }

    public final void addAssociateLabel() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        addView(new AssociateStoreLabel(context, null, 0, 6, null));
    }

    public final void addAssociateStores() {
        List<AssociatedStoreList.AssociatedStoreInfo> storeList;
        List<AssociatedStoreList.AssociatedStoreInfo> listFilterNotNull;
        ArrayList arrayList = new ArrayList();
        AssociatedStoreList.AssociatedStore associatedStore = this.data;
        if (associatedStore != null && (storeList = associatedStore.getStoreList()) != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(storeList)) != null) {
            for (AssociatedStoreList.AssociatedStoreInfo associatedStoreInfo : listFilterNotNull) {
                if (isStoreValid(associatedStoreInfo)) {
                    arrayList.add(associatedStoreInfo);
                }
                arrayList.size();
            }
        }
        int i = 0;
        for (Object obj : arrayList.size() > 4 ? arrayList.subList(0, 4) : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AssociateStoreItemView associateStoreItemView = new AssociateStoreItemView(context, null, 0, 6, null);
            associateStoreItemView.setData((AssociatedStoreList.AssociatedStoreInfo) obj);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            if (i != 0) {
                layoutParams.topMargin = (int) StoreUIExtensionsKt.getMargin12();
            }
            layoutParams.leftMargin = (int) StoreUIExtensionsKt.getMargin12();
            layoutParams.rightMargin = (int) StoreUIExtensionsKt.getMargin12();
            associateStoreItemView.setLayoutParams(layoutParams);
            addView(associateStoreItemView);
            i = i2;
        }
        if (arrayList.size() > 4) {
            addMoreStoreView();
        }
    }

    public final boolean isStoreValid(AssociatedStoreList.AssociatedStoreInfo data) {
        String storeId = data != null ? data.getStoreId() : null;
        if (storeId != null && !StringsKt__StringsJVMKt.isBlank(storeId)) {
            List<AssociatedStoreList.AssociatedStoreItem> itemList = data != null ? data.getItemList() : null;
            if (itemList != null && !itemList.isEmpty()) {
                String storeName = data != null ? data.getStoreName() : null;
                if (storeName != null && !StringsKt__StringsJVMKt.isBlank(storeName)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void addMoreStoreView() {
        String jumpUrl;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MoreAssociateStoreView moreAssociateStoreView = new MoreAssociateStoreView(context, null, 0, 6, null);
        AssociatedStoreList.AssociatedStore associatedStore = this.data;
        if (associatedStore != null && (jumpUrl = associatedStore.getJumpUrl()) != null) {
            Logger.viewClick$default(Logger.INSTANCE, "Page_Home", BlockEnum.JOINT_STORE_MORE.getBlock(), null, 4, null);
            moreAssociateStoreView.setData(jumpUrl);
        }
        addView(moreAssociateStoreView);
    }
}
