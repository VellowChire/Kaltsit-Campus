package com.tmall.campus.p1499ui.widget.dialog.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.widget.dialog.adapter.ResourceListAdapter;
import com.tmall.campus.p1499ui.widget.dialog.bean.ResourceInfo;
import com.tmall.campus.utils.FileTypeUtils;
import com.tmall.campus.utils.R$drawable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ResourceListAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0014B'\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\t2\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u001c\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/adapter/ResourceListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/ui/widget/dialog/adapter/ResourceListAdapter$ViewHolder;", "resourceList", "", "Lcom/tmall/campus/ui/widget/dialog/bean/ResourceInfo;", "onItemClickListener", "Lkotlin/Function1;", "", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "ViewHolder", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ResourceListAdapter extends RecyclerView.Adapter<ViewHolder> {

    @NotNull
    public final Function1<String, Unit> onItemClickListener;

    @NotNull
    public final List<ResourceInfo> resourceList;

    /* JADX WARN: Multi-variable type inference failed */
    public ResourceListAdapter(@NotNull List<ResourceInfo> resourceList, @NotNull Function1<? super String, Unit> onItemClickListener) {
        Intrinsics.checkNotNullParameter(resourceList, "resourceList");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.resourceList = resourceList;
        this.onItemClickListener = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_download_resource, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.resourceList.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.resourceList.size();
    }

    /* JADX INFO: compiled from: ResourceListAdapter.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/adapter/ResourceListAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/ui/widget/dialog/adapter/ResourceListAdapter;Landroid/view/View;)V", "ivFileIcon", "Landroid/widget/ImageView;", "tvFileName", "Landroid/widget/TextView;", "tvFileSize", "bind", "", "resource", "Lcom/tmall/campus/ui/widget/dialog/bean/ResourceInfo;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nResourceListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceListAdapter.kt\ncom/tmall/campus/ui/widget/dialog/adapter/ResourceListAdapter$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public final ImageView ivFileIcon;
        public final /* synthetic */ ResourceListAdapter this$0;

        @NotNull
        public final TextView tvFileName;

        @NotNull
        public final TextView tvFileSize;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ResourceListAdapter resourceListAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = resourceListAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_file_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivFileIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_file_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvFileName = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_file_size);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvFileSize = (TextView) viewFindViewById3;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void bind(@NotNull final ResourceInfo resource) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            TextView textView = this.tvFileName;
            String fileName = resource.getFileName();
            String str = "";
            Unit unit = null;
            if (fileName == null) {
                fileName = "";
            } else {
                if (!(!StringsKt__StringsJVMKt.isBlank(fileName))) {
                    fileName = null;
                }
                if (fileName == null) {
                }
            }
            textView.setText(fileName);
            TextView textView2 = this.tvFileSize;
            String fileSize = resource.getFileSize();
            if (fileSize != null) {
                if (!(!StringsKt__StringsJVMKt.isBlank(fileSize))) {
                    fileSize = null;
                }
                if (fileSize != null) {
                    str = fileSize;
                }
            }
            textView2.setText(str);
            View view = this.itemView;
            final ResourceListAdapter resourceListAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.dialog.adapter.ResourceListAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ResourceListAdapter.ViewHolder.bind$lambda$3(resource, resourceListAdapter, view2);
                }
            });
            String fileName2 = resource.getFileName();
            if (fileName2 != null) {
                this.ivFileIcon.setImageResource(FileTypeUtils.INSTANCE.getFileTypeIcon(fileName2));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.ivFileIcon.setImageResource(R$drawable.ic_file_unknown);
            }
        }

        public static final void bind$lambda$3(ResourceInfo resource, ResourceListAdapter this$0, View view) {
            Intrinsics.checkNotNullParameter(resource, "$resource");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            String fileName = resource.getFileName();
            if (fileName != null) {
                this$0.onItemClickListener.invoke(fileName);
            }
        }
    }
}
