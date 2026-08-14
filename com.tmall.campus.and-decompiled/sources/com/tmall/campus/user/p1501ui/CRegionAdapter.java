package com.tmall.campus.user.p1501ui;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.model.RegionInfo;
import com.ali.user.mobile.p025ui.widget.AUPinnedHeaderListView;
import com.anythink.core.common.p157m.C4902f;
import com.kuaishou.weapon.p887p0.C12938bo;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.user.R$id;
import com.tmall.campus.user.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CRegionAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002:\u0001(B\u0017\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001f¢\u0006\u0004\b&\u0010'J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001d\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/user/ui/CRegionAdapter;", "Landroid/widget/BaseAdapter;", "Lcom/ali/user/mobile/ui/widget/AUPinnedHeaderListView$PinnedHeaderAdapter;", "", "getCount", "()I", "position", "", "getItem", "(I)Ljava/lang/Object;", "", "getItemId", "(I)J", "Lcom/ali/user/mobile/model/RegionInfo;", "currentRegion", "", "setSelectedItem", "(Lcom/ali/user/mobile/model/RegionInfo;)V", "Landroid/view/View;", "convertView", "Landroid/view/ViewGroup;", "parent", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", C12938bo.f54299g, "getPinnedHeaderState", "(I)I", "p1", C4902f.f15121X, "configurePinnedHeader", "(Landroid/view/View;II)V", "", "list", "Ljava/util/List;", "getList", "()Ljava/util/List;", "mCurrentRegion", "Lcom/ali/user/mobile/model/RegionInfo;", "<init>", "(Ljava/util/List;)V", "ViewHolder", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CRegionAdapter extends BaseAdapter implements AUPinnedHeaderListView.PinnedHeaderAdapter {

    @Nullable
    public final List<RegionInfo> list;

    @Nullable
    public RegionInfo mCurrentRegion;

    @Override // com.ali.user.mobile.ui.widget.AUPinnedHeaderListView.PinnedHeaderAdapter
    public void configurePinnedHeader(@Nullable View p0, int p1, int p2) {
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // com.ali.user.mobile.ui.widget.AUPinnedHeaderListView.PinnedHeaderAdapter
    public int getPinnedHeaderState(int p0) {
        return 0;
    }

    public CRegionAdapter(@Nullable List<RegionInfo> list) {
        this.list = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<RegionInfo> list = this.list;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    @Nullable
    public Object getItem(int position) {
        List<RegionInfo> list = this.list;
        if (list != null) {
            return list.get(position);
        }
        return null;
    }

    public final void setSelectedItem(@Nullable RegionInfo currentRegion) {
        this.mCurrentRegion = currentRegion;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x010f  */
    @Override // android.widget.Adapter
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int position, @Nullable View convertView, @Nullable ViewGroup parent) {
        ViewHolder viewHolder;
        RegionInfo regionInfo;
        if (convertView == null) {
            convertView = LayoutInflater.from(DataProviderFactory.getApplicationContext()).inflate(R$layout.aliuser_region, (ViewGroup) null);
            viewHolder = new ViewHolder();
            View viewFindViewById = convertView.findViewById(R$id.contact_item_head);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
            viewHolder.setMHeaderLayout((LinearLayout) viewFindViewById);
            View viewFindViewById2 = convertView.findViewById(R$id.contact_item_header_text);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            viewHolder.setMHeaderText((TextView) viewFindViewById2);
            View viewFindViewById3 = convertView.findViewById(R$id.region_name);
            Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            viewHolder.setMRegiontNameText((TextView) viewFindViewById3);
            View viewFindViewById4 = convertView.findViewById(R$id.region_number);
            Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
            viewHolder.setMRegionNubmerText((TextView) viewFindViewById4);
            View viewFindViewById5 = convertView.findViewById(R$id.region_select);
            Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.ImageView");
            viewHolder.setMRegionSelectIcon((ImageView) viewFindViewById5);
            convertView.setTag(viewHolder);
        } else {
            Object tag = convertView.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.tmall.campus.user.ui.CRegionAdapter.ViewHolder");
            viewHolder = (ViewHolder) tag;
        }
        List<RegionInfo> list = this.list;
        if (list == null || (regionInfo = list.get(position)) == null) {
            return null;
        }
        if (regionInfo.isDisplayLetter) {
            if (DataProviderFactory.getDataProvider().showHeadCountry()) {
                LinearLayout mHeaderLayout = viewHolder.getMHeaderLayout();
                if (mHeaderLayout != null) {
                    ViewExtensionsKt.visible(mHeaderLayout);
                }
            } else {
                LinearLayout mHeaderLayout2 = viewHolder.getMHeaderLayout();
                if (mHeaderLayout2 != null) {
                    ViewExtensionsKt.gone(mHeaderLayout2);
                }
            }
            TextView mHeaderText = viewHolder.getMHeaderText();
            if (mHeaderText != null) {
                mHeaderText.setText(regionInfo.character);
            }
        } else {
            LinearLayout mHeaderLayout3 = viewHolder.getMHeaderLayout();
            if (mHeaderLayout3 != null) {
                ViewExtensionsKt.gone(mHeaderLayout3);
            }
        }
        TextView mRegiontNameText = viewHolder.getMRegiontNameText();
        if (mRegiontNameText != null) {
            mRegiontNameText.setText(regionInfo.name);
        }
        TextView mRegionNubmerText = viewHolder.getMRegionNubmerText();
        if (mRegionNubmerText != null) {
            mRegionNubmerText.setText(regionInfo.code);
        }
        RegionInfo regionInfo2 = this.mCurrentRegion;
        if (regionInfo2 == null) {
            TextView mRegionNubmerText2 = viewHolder.getMRegionNubmerText();
            if (mRegionNubmerText2 != null) {
                mRegionNubmerText2.setTextColor(Resource.INSTANCE.getColor(R$color.color_191919));
            }
            TextView mRegiontNameText2 = viewHolder.getMRegiontNameText();
            if (mRegiontNameText2 != null) {
                mRegiontNameText2.setTextColor(Resource.INSTANCE.getColor(R$color.color_191919));
            }
        } else {
            if (!TextUtils.isEmpty(regionInfo2 != null ? regionInfo2.domain : null)) {
                RegionInfo regionInfo3 = this.mCurrentRegion;
                if (Intrinsics.areEqual(regionInfo3 != null ? regionInfo3.domain : null, regionInfo.domain)) {
                    TextView mRegionNubmerText3 = viewHolder.getMRegionNubmerText();
                    if (mRegionNubmerText3 != null) {
                        mRegionNubmerText3.setTextColor(Resource.INSTANCE.getColor(R$color.color_FF2842));
                    }
                    TextView mRegiontNameText3 = viewHolder.getMRegiontNameText();
                    if (mRegiontNameText3 != null) {
                        mRegiontNameText3.setTextColor(Resource.INSTANCE.getColor(R$color.color_FF2842));
                    }
                }
            }
        }
        return convertView;
    }

    /* JADX INFO: compiled from: CRegionAdapter.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/user/ui/CRegionAdapter$ViewHolder;", "", "Landroid/widget/LinearLayout;", "mHeaderLayout", "Landroid/widget/LinearLayout;", "getMHeaderLayout", "()Landroid/widget/LinearLayout;", "setMHeaderLayout", "(Landroid/widget/LinearLayout;)V", "Landroid/widget/TextView;", "mHeaderText", "Landroid/widget/TextView;", "getMHeaderText", "()Landroid/widget/TextView;", "setMHeaderText", "(Landroid/widget/TextView;)V", "mRegiontNameText", "getMRegiontNameText", "setMRegiontNameText", "mRegionNubmerText", "getMRegionNubmerText", "setMRegionNubmerText", "Landroid/widget/ImageView;", "mRegionSelectIcon", "Landroid/widget/ImageView;", "getMRegionSelectIcon", "()Landroid/widget/ImageView;", "setMRegionSelectIcon", "(Landroid/widget/ImageView;)V", "<init>", "(Lcom/tmall/campus/user/ui/CRegionAdapter;)V", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public final class ViewHolder {

        @Nullable
        public LinearLayout mHeaderLayout;

        @Nullable
        public TextView mHeaderText;

        @Nullable
        public TextView mRegionNubmerText;

        @Nullable
        public ImageView mRegionSelectIcon;

        @Nullable
        public TextView mRegiontNameText;

        public ViewHolder() {
        }

        @Nullable
        public final LinearLayout getMHeaderLayout() {
            return this.mHeaderLayout;
        }

        public final void setMHeaderLayout(@Nullable LinearLayout linearLayout) {
            this.mHeaderLayout = linearLayout;
        }

        @Nullable
        public final TextView getMHeaderText() {
            return this.mHeaderText;
        }

        public final void setMHeaderText(@Nullable TextView textView) {
            this.mHeaderText = textView;
        }

        @Nullable
        public final TextView getMRegiontNameText() {
            return this.mRegiontNameText;
        }

        public final void setMRegiontNameText(@Nullable TextView textView) {
            this.mRegiontNameText = textView;
        }

        @Nullable
        public final TextView getMRegionNubmerText() {
            return this.mRegionNubmerText;
        }

        public final void setMRegionNubmerText(@Nullable TextView textView) {
            this.mRegionNubmerText = textView;
        }

        public final void setMRegionSelectIcon(@Nullable ImageView imageView) {
            this.mRegionSelectIcon = imageView;
        }
    }
}
