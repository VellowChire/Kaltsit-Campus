package com.tmall.campus.p1499ui.widget.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ali.user.mobile.rpc.ApiConstants;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.p1499ui.expression.ExpressionManagerKt;
import com.tmall.campus.p1499ui.manager.DownloadManager;
import com.tmall.campus.p1499ui.widget.dialog.adapter.ResourceListAdapter;
import com.tmall.campus.p1499ui.widget.dialog.bean.ResourceInfo;
import com.tmall.campus.utils.ToastUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ResourceListDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010\u001a\u001a\u00020\fH\u0002J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\fH\u0002J\b\u0010\u001f\u001a\u00020\fH\u0002J\b\u0010 \u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ResourceListDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "adapter", "Lcom/tmall/campus/ui/widget/dialog/adapter/ResourceListAdapter;", ApiConstants.ApiField.SNS_BIND_TITLE, "", "fileId", "ivClose", "Landroidx/appcompat/widget/AppCompatImageView;", "onFileDeleteListener", "Lkotlin/Function0;", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "resourceList", "", "Lcom/tmall/campus/ui/widget/dialog/bean/ResourceInfo;", "tvDel", "Landroid/widget/TextView;", "tvTitle", "canCancelableInSide", "", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "initListener", "initView", "view", "Landroid/view/View;", "setupRecyclerView", "showDelFileDialog", "sortResourcesByFileSize", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nResourceListDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceListDialog.kt\ncom/tmall/campus/ui/widget/dialog/ResourceListDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,133:1\n1002#2,2:134\n*S KotlinDebug\n*F\n+ 1 ResourceListDialog.kt\ncom/tmall/campus/ui/widget/dialog/ResourceListDialog\n*L\n109#1:134,2\n*E\n"})
public final class ResourceListDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public ResourceListAdapter adapter;

    @Nullable
    public String dialogTitle;

    @Nullable
    public String fileId;
    public AppCompatImageView ivClose;

    @Nullable
    public Function0<Unit> onFileDeleteListener;
    public RecyclerView recyclerView;

    @NotNull
    public List<ResourceInfo> resourceList = new ArrayList();
    public TextView tvDel;
    public TextView tvTitle;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableInSide() {
        return false;
    }

    /* JADX INFO: compiled from: ResourceListDialog.kt */
    @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ResourceListDialog$Companion;", "", "()V", "KEY_POST_ID", "", "KEY_RESOURCES", "KEY_TITLE", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/ResourceListDialog;", "postId", "title", "resources", "", "Lcom/tmall/campus/ui/widget/dialog/bean/ResourceInfo;", "onFileDeleteListener", "Lkotlin/Function0;", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final ResourceListDialog newInstance(@NotNull String postId, @NotNull String title, @NotNull List<ResourceInfo> resources, @Nullable Function0<Unit> onFileDeleteListener) {
            Intrinsics.checkNotNullParameter(postId, "postId");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(resources, "resources");
            ResourceListDialog resourceListDialog = new ResourceListDialog();
            Bundle bundle = new Bundle();
            bundle.putString("postId", postId);
            bundle.putString("title", title);
            bundle.putParcelableArrayList("resources", new ArrayList<>(resources));
            resourceListDialog.setArguments(bundle);
            resourceListDialog.onFileDeleteListener = onFileDeleteListener;
            return resourceListDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_download_resource;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.fileId = arguments.getString("postId");
            this.dialogTitle = arguments.getString("title", "");
            ArrayList parcelableArrayList = arguments.getParcelableArrayList("resources");
            if (parcelableArrayList != null) {
                this.resourceList.clear();
                this.resourceList.addAll(parcelableArrayList);
            }
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.tv_del);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvDel = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivClose = (AppCompatImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById4;
        TextView textView = this.tvTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView = null;
        }
        ExpressionManagerKt.setExpressionText(textView, this.dialogTitle);
        initListener();
        setupRecyclerView();
    }

    private final void initListener() {
        AppCompatImageView appCompatImageView = this.ivClose;
        TextView textView = null;
        if (appCompatImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            appCompatImageView = null;
        }
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.dialog.ResourceListDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ResourceListDialog.initListener$lambda$2(this.f$0, view);
            }
        });
        TextView textView2 = this.tvDel;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDel");
        } else {
            textView = textView2;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.ui.widget.dialog.ResourceListDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ResourceListDialog.initListener$lambda$3(this.f$0, view);
            }
        });
    }

    public static final void initListener$lambda$2(ResourceListDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    public static final void initListener$lambda$3(ResourceListDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showDelFileDialog();
    }

    private final void setupRecyclerView() {
        sortResourcesByFileSize();
        this.adapter = new ResourceListAdapter(this.resourceList, new Function1<String, Unit>() { // from class: com.tmall.campus.ui.widget.dialog.ResourceListDialog.setupRecyclerView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String fileName) {
                String str;
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                FragmentActivity activity = ResourceListDialog.this.getActivity();
                if (activity == null || (str = ResourceListDialog.this.fileId) == null) {
                    return;
                }
                DownloadManager.INSTANCE.shareFile(activity, str, fileName);
            }
        });
        RecyclerView recyclerView = this.recyclerView;
        ResourceListAdapter resourceListAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        ResourceListAdapter resourceListAdapter2 = this.adapter;
        if (resourceListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            resourceListAdapter = resourceListAdapter2;
        }
        recyclerView2.setAdapter(resourceListAdapter);
    }

    public final void sortResourcesByFileSize() {
        List<ResourceInfo> list = this.resourceList;
        if (list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new Comparator() { // from class: com.tmall.campus.ui.widget.dialog.ResourceListDialog$sortResourcesByFileSize$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt__ComparisonsKt.compareValues(((ResourceInfo) t).getFileSize(), ((ResourceInfo) t2).getFileSize());
                }
            });
        }
    }

    public final void showDelFileDialog() {
        ConfirmDialog onDismissListener = ConfirmDialog.INSTANCE.create(getString(R$string.title_delete_file), getString(R$string.delete_file_message), getString(R$string.confirm_delete_file), getString(R$string.cancel_delete_file)).setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ui.widget.dialog.ResourceListDialog.showDelFileDialog.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                String str;
                if (!z || (str = ResourceListDialog.this.fileId) == null) {
                    return;
                }
                ResourceListDialog resourceListDialog = ResourceListDialog.this;
                if (DownloadManager.INSTANCE.deleteAllFiles(str)) {
                    ToastUtils.showToast$default("删除成功", 0, 2, null);
                    Function0 function0 = resourceListDialog.onFileDeleteListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    resourceListDialog.dismiss();
                    return;
                }
                ToastUtils.showToast$default("删除失败", 0, 2, null);
            }
        });
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        onDismissListener.show(childFragmentManager, "delFileDialog");
    }
}
