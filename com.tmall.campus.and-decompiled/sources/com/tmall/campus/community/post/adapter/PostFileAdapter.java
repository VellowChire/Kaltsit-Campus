package com.tmall.campus.community.post.adapter;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.PostFileUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostFileAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002&'B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0006J\b\u0010\u001e\u001a\u00020\u0015H\u0016J\u001c\u0010\u001f\u001a\u00020\u00182\n\u0010 \u001a\u00060\u0002R\u00020\u00002\u0006\u0010!\u001a\u00020\u0015H\u0016J\u001c\u0010\"\u001a\u00060\u0002R\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0015H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/PostFileAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/community/post/adapter/PostFileAdapter$ViewHolder;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "goodsTitle", "", "(Landroid/content/Context;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "data", "", "getData", "()Ljava/util/List;", "fileNameSet", "", "getFileNameSet", "()Ljava/util/Set;", "getGoodsTitle", "()Ljava/lang/String;", "lastItemCount", "", "onFileSizeChanged", "Lkotlin/Function1;", "", "getOnFileSizeChanged", "()Lkotlin/jvm/functions/Function1;", "setOnFileSizeChanged", "(Lkotlin/jvm/functions/Function1;)V", "addData", "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "Companion", "ViewHolder", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PostFileAdapter extends RecyclerView.Adapter<ViewHolder> {

    @NotNull
    public final Context context;

    @NotNull
    public final List<String> data;

    @NotNull
    public final Set<String> fileNameSet;

    @NotNull
    public final String goodsTitle;
    public int lastItemCount;

    @Nullable
    public Function1<? super Integer, Unit> onFileSizeChanged;

    public PostFileAdapter(@NotNull Context context, @NotNull String goodsTitle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(goodsTitle, "goodsTitle");
        this.context = context;
        this.goodsTitle = goodsTitle;
        this.data = new ArrayList();
        this.fileNameSet = new LinkedHashSet();
    }

    public /* synthetic */ PostFileAdapter(Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? "" : str);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final String getGoodsTitle() {
        return this.goodsTitle;
    }

    @Nullable
    public final Function1<Integer, Unit> getOnFileSizeChanged() {
        return this.onFileSizeChanged;
    }

    public final void setOnFileSizeChanged(@Nullable Function1<? super Integer, Unit> function1) {
        this.onFileSizeChanged = function1;
    }

    @NotNull
    public final List<String> getData() {
        return this.data;
    }

    @NotNull
    public final Set<String> getFileNameSet() {
        return this.fileNameSet;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.adapter.PostFileAdapter$addData$1 */
    /* JADX INFO: compiled from: PostFileAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.adapter.PostFileAdapter$addData$1", m86453f = "PostFileAdapter.kt", m86454i = {}, m86455l = {48}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nPostFileAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostFileAdapter.kt\ncom/tmall/campus/community/post/adapter/PostFileAdapter$addData$1\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,114:1\n29#2:115\n29#2:116\n1#3:117\n*S KotlinDebug\n*F\n+ 1 PostFileAdapter.kt\ncom/tmall/campus/community/post/adapter/PostFileAdapter$addData$1\n*L\n45#1:115\n48#1:116\n*E\n"})
    public static final class C217431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217431(String str, Continuation<? super C217431> continuation) {
            super(2, continuation);
            this.$data = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PostFileAdapter.this.new C217431(this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217431) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            String name;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (PostFileAdapter.this.getData().size() >= 5) {
                    return Unit.INSTANCE;
                }
                if (FileUtils.INSTANCE.isStringAValidUri(this.$data)) {
                    try {
                        ContentResolver contentResolver = AppInfo.getAppContext().getContentResolver();
                        Uri uri = Uri.parse(this.$data);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                        contentResolver.takePersistableUriPermission(uri, 3);
                    } catch (Exception unused) {
                    }
                    FileUtils fileUtils = FileUtils.INSTANCE;
                    Context context = PostFileAdapter.this.getContext();
                    Uri uri2 = Uri.parse(this.$data);
                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(this)");
                    this.label = 1;
                    obj = fileUtils.getFileNameFromUri(context, uri2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    name = new File(this.$data).getName();
                    if (!CollectionsKt___CollectionsKt.contains(PostFileAdapter.this.getFileNameSet(), name)) {
                        ToastUtils.showToast$default(Resource.getString(R$string.second_file_duplicate), 0, 2, null);
                        return Unit.INSTANCE;
                    }
                    if (name != null) {
                        Boxing.boxBoolean(PostFileAdapter.this.getFileNameSet().add(name));
                    }
                    PostFileAdapter.this.getData().add(this.$data);
                    PostFileAdapter postFileAdapter = PostFileAdapter.this;
                    postFileAdapter.notifyItemInserted(postFileAdapter.getData().size() - 1);
                    return Unit.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            name = (String) obj;
            if (!CollectionsKt___CollectionsKt.contains(PostFileAdapter.this.getFileNameSet(), name)) {
            }
        }
    }

    public final void addData(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        CoroutineExtensionsKt.launch$default(this.context, Dispatchers.getMain(), (CoroutineStart) null, new C217431(data, null), 2, (Object) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_post_file, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindView(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    /* JADX INFO: compiled from: PostFileAdapter.kt */
    @Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0013R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/community/post/adapter/PostFileAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/community/post/adapter/PostFileAdapter;Landroid/view/View;)V", "flDelete", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "ivFileIcon", "Landroid/widget/ImageView;", "tvFileName", "Landroid/widget/TextView;", "bindView", "", "position", "", "showFile", "", "str", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nPostFileAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostFileAdapter.kt\ncom/tmall/campus/community/post/adapter/PostFileAdapter$ViewHolder\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,114:1\n29#2:115\n*S KotlinDebug\n*F\n+ 1 PostFileAdapter.kt\ncom/tmall/campus/community/post/adapter/PostFileAdapter$ViewHolder\n*L\n102#1:115\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final FrameLayout flDelete;
        public final ImageView ivFileIcon;
        public final /* synthetic */ PostFileAdapter this$0;
        public final TextView tvFileName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull PostFileAdapter postFileAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = postFileAdapter;
            this.flDelete = (FrameLayout) itemView.findViewById(R$id.fl_delete_file);
            this.tvFileName = (TextView) itemView.findViewById(R$id.tv_file_name);
            this.ivFileIcon = (ImageView) itemView.findViewById(R$id.iv_file_icon);
        }

        public final void bindView(int position) {
            CoroutineExtensionsKt.launch$default(this.this$0.getContext(), Dispatchers.getMain(), (CoroutineStart) null, new PostFileAdapter$ViewHolder$bindView$1(this.this$0, position, this, null), 2, (Object) null);
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x00b2 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00b3  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object showFile(String str, Continuation<? super String> continuation) {
            PostFileAdapter$ViewHolder$showFile$1 postFileAdapter$ViewHolder$showFile$1;
            String goodsTitle;
            ViewHolder viewHolder;
            String str2;
            TextView textView;
            Object fileTypeIcon;
            ViewHolder viewHolder2;
            ImageView imageView;
            if (continuation instanceof PostFileAdapter$ViewHolder$showFile$1) {
                postFileAdapter$ViewHolder$showFile$1 = (PostFileAdapter$ViewHolder$showFile$1) continuation;
                int i = postFileAdapter$ViewHolder$showFile$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    postFileAdapter$ViewHolder$showFile$1.label = i - Integer.MIN_VALUE;
                } else {
                    postFileAdapter$ViewHolder$showFile$1 = new PostFileAdapter$ViewHolder$showFile$1(this, continuation);
                }
            }
            Object fileNameFromUri = postFileAdapter$ViewHolder$showFile$1.result;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = postFileAdapter$ViewHolder$showFile$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(fileNameFromUri);
                FileUtils fileUtils = FileUtils.INSTANCE;
                if (fileUtils.isStringAValidUri(str)) {
                    TextView textView2 = this.tvFileName;
                    Context context = this.this$0.getContext();
                    Uri uri = Uri.parse(str);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                    postFileAdapter$ViewHolder$showFile$1.L$0 = this;
                    postFileAdapter$ViewHolder$showFile$1.L$1 = str;
                    postFileAdapter$ViewHolder$showFile$1.L$2 = textView2;
                    postFileAdapter$ViewHolder$showFile$1.label = 1;
                    fileNameFromUri = fileUtils.getFileNameFromUri(context, uri, postFileAdapter$ViewHolder$showFile$1);
                    if (fileNameFromUri == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    viewHolder = this;
                    str2 = str;
                    textView = textView2;
                } else {
                    TextView textView3 = this.tvFileName;
                    try {
                        goodsTitle = new File(str).getName();
                    } catch (Exception unused) {
                        goodsTitle = this.this$0.getGoodsTitle();
                    }
                    textView3.setText(goodsTitle);
                    viewHolder = this;
                    ImageView imageView2 = viewHolder.ivFileIcon;
                    PostFileUtils postFileUtils = PostFileUtils.INSTANCE;
                    Context context2 = viewHolder.this$0.getContext();
                    postFileAdapter$ViewHolder$showFile$1.L$0 = viewHolder;
                    postFileAdapter$ViewHolder$showFile$1.L$1 = imageView2;
                    postFileAdapter$ViewHolder$showFile$1.L$2 = null;
                    postFileAdapter$ViewHolder$showFile$1.label = 2;
                    fileTypeIcon = postFileUtils.getFileTypeIcon(context2, str, postFileAdapter$ViewHolder$showFile$1);
                    if (fileTypeIcon != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    viewHolder2 = viewHolder;
                    fileNameFromUri = fileTypeIcon;
                    imageView = imageView2;
                    imageView.setImageResource(((Number) fileNameFromUri).intValue());
                    return viewHolder2.tvFileName.getText().toString();
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    imageView = (ImageView) postFileAdapter$ViewHolder$showFile$1.L$1;
                    viewHolder2 = (ViewHolder) postFileAdapter$ViewHolder$showFile$1.L$0;
                    ResultKt.throwOnFailure(fileNameFromUri);
                    imageView.setImageResource(((Number) fileNameFromUri).intValue());
                    return viewHolder2.tvFileName.getText().toString();
                }
                textView = (TextView) postFileAdapter$ViewHolder$showFile$1.L$2;
                str2 = (String) postFileAdapter$ViewHolder$showFile$1.L$1;
                viewHolder = (ViewHolder) postFileAdapter$ViewHolder$showFile$1.L$0;
                ResultKt.throwOnFailure(fileNameFromUri);
            }
            textView.setText((CharSequence) fileNameFromUri);
            str = str2;
            ImageView imageView22 = viewHolder.ivFileIcon;
            PostFileUtils postFileUtils2 = PostFileUtils.INSTANCE;
            Context context22 = viewHolder.this$0.getContext();
            postFileAdapter$ViewHolder$showFile$1.L$0 = viewHolder;
            postFileAdapter$ViewHolder$showFile$1.L$1 = imageView22;
            postFileAdapter$ViewHolder$showFile$1.L$2 = null;
            postFileAdapter$ViewHolder$showFile$1.label = 2;
            fileTypeIcon = postFileUtils2.getFileTypeIcon(context22, str, postFileAdapter$ViewHolder$showFile$1);
            if (fileTypeIcon != coroutine_suspended) {
            }
        }
    }
}
