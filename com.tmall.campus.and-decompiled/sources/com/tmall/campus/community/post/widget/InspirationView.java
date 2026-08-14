package com.tmall.campus.community.post.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.signature.ObjectKey;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.portrait.bean.InspirationResource;
import com.tmall.campus.community.post.adapter.AIStyleAdapter;
import com.tmall.campus.community.post.enums.AIType;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InspirationView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u001dH\u0002J\b\u0010#\u001a\u00020\u0017H\u0002J\u0010\u0010$\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010%\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\b\u0010&\u001a\u00020\u0017H\u0002J\u0010\u0010'\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R4\u0010\u0014\u001a\u001c\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/community/post/widget/InspirationView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/tmall/campus/community/post/adapter/AIStyleAdapter;", "data", "Lcom/tmall/campus/community/portrait/bean/InspirationResource$AIPhotoItem;", "enableBusinessTag", "", "ivAiTag", "Landroid/widget/ImageView;", "ivAiTitle", "onGenerateListener", "Lkotlin/Function3;", "", "", "getOnGenerateListener", "()Lkotlin/jvm/functions/Function3;", "setOnGenerateListener", "(Lkotlin/jvm/functions/Function3;)V", "rvAiStyle", "Landroidx/recyclerview/widget/RecyclerView;", "tvAiTitle", "Landroid/widget/TextView;", "tvOpenBusiness", "checkItemsVisibility", "recyclerView", "initRecyclerView", "initView", "setInspirationInfo", "updateBusinessTag", "updateView", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nInspirationView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspirationView.kt\ncom/tmall/campus/community/post/widget/InspirationView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
public final class InspirationView extends LinearLayoutCompat {

    @Nullable
    public AIStyleAdapter adapter;

    @Nullable
    public InspirationResource.AIPhotoItem data;
    public boolean enableBusinessTag;
    public ImageView ivAiTag;
    public ImageView ivAiTitle;

    @Nullable
    public Function3<? super String, ? super String, ? super String, Unit> onGenerateListener;
    public RecyclerView rvAiStyle;
    public TextView tvAiTitle;
    public TextView tvOpenBusiness;

    @Nullable
    public final Function3<String, String, String, Unit> getOnGenerateListener() {
        return this.onGenerateListener;
    }

    public final void setOnGenerateListener(@Nullable Function3<? super String, ? super String, ? super String, Unit> function3) {
        this.onGenerateListener = function3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InspirationView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InspirationView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspirationView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    private final void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_find_inspiration, (ViewGroup) this, true);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        View viewFindViewById = viewGroup.findViewById(R$id.iv_ai_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivAiTitle = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewGroup.findViewById(R$id.tv_ai_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvAiTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewGroup.findViewById(R$id.tv_open_business);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvOpenBusiness = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewGroup.findViewById(R$id.iv_ai_tag);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivAiTag = (ImageView) viewFindViewById4;
        View viewFindViewById5 = viewGroup.findViewById(R$id.rv_ai_style);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.rvAiStyle = (RecyclerView) viewFindViewById5;
        this.enableBusinessTag = ((Boolean) KVPreferences.INSTANCE.get("enable_open_business", Boolean.FALSE)).booleanValue();
        initRecyclerView();
    }

    public final void setInspirationInfo(@Nullable InspirationResource.AIPhotoItem data) {
        this.data = data;
        if (data != null) {
            updateView(data);
            AIStyleAdapter aIStyleAdapter = this.adapter;
            if (aIStyleAdapter != null) {
                aIStyleAdapter.setInspirationType(data.getType());
            }
            AIStyleAdapter aIStyleAdapter2 = this.adapter;
            if (aIStyleAdapter2 != null) {
                List<InspirationResource.AIPhotoStyle> subItems = data.getSubItems();
                if (!(subItems instanceof List)) {
                    subItems = null;
                }
                aIStyleAdapter2.submitList(subItems);
            }
        }
    }

    private final void initRecyclerView() {
        AIStyleAdapter aIStyleAdapter = new AIStyleAdapter();
        aIStyleAdapter.setOnInstantlyGenerateListener(new Function1<String, Unit>() { // from class: com.tmall.campus.community.post.widget.InspirationView$initRecyclerView$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String styleId) {
                String type;
                InspirationView inspirationView;
                Function3<String, String, String, Unit> onGenerateListener;
                String dayCanUseTimes;
                Intrinsics.checkNotNullParameter(styleId, "styleId");
                InspirationResource.AIPhotoItem aIPhotoItem = this.this$0.data;
                if (aIPhotoItem != null && (type = aIPhotoItem.getType()) != null && (onGenerateListener = (inspirationView = this.this$0).getOnGenerateListener()) != null) {
                    InspirationResource.AIPhotoItem aIPhotoItem2 = inspirationView.data;
                    if (aIPhotoItem2 == null || (dayCanUseTimes = aIPhotoItem2.getDayCanUseTimes()) == null) {
                        dayCanUseTimes = "3";
                    }
                    onGenerateListener.invoke(type, styleId, dayCanUseTimes);
                }
                InspirationResource.AIPhotoItem aIPhotoItem3 = this.this$0.data;
                if (!Intrinsics.areEqual(aIPhotoItem3 != null ? aIPhotoItem3.getType() : null, AIType.AI_PHOTO.getType()) || this.this$0.enableBusinessTag) {
                    return;
                }
                this.this$0.updateBusinessTag();
            }
        });
        this.adapter = aIStyleAdapter;
        RecyclerView recyclerView = this.rvAiStyle;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAiStyle");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(this.adapter);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.post.widget.InspirationView$initRecyclerView$2$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                outRect.left = DimensionExtensionsKt.getMargin12();
                if (childAdapterPosition == (parent.getAdapter() != null ? r4.getItemCount() : 0) - 1) {
                    outRect.right = DimensionExtensionsKt.getMargin12();
                }
            }
        });
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.community.post.widget.InspirationView$initRecyclerView$2$2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView2, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, newState);
                if (newState == 0) {
                    this.this$0.checkItemsVisibility(recyclerView2);
                }
            }
        });
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tmall.campus.community.post.widget.InspirationView$initRecyclerView$2$3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                RecyclerView recyclerView2 = this.this$0.rvAiStyle;
                RecyclerView recyclerView3 = null;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvAiStyle");
                    recyclerView2 = null;
                }
                recyclerView2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                InspirationView inspirationView = this.this$0;
                RecyclerView recyclerView4 = inspirationView.rvAiStyle;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvAiStyle");
                } else {
                    recyclerView3 = recyclerView4;
                }
                inspirationView.checkItemsVisibility(recyclerView3);
            }
        });
    }

    public final void checkItemsVisibility(RecyclerView recyclerView) {
        String backgroundGif;
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            try {
                View childAt = recyclerView.getChildAt(i);
                if (childAt != null) {
                    RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(childAt);
                    Intrinsics.checkNotNull(childViewHolder, "null cannot be cast to non-null type com.tmall.campus.community.post.adapter.AIStyleAdapter.AIStyleHolder");
                    AIStyleAdapter.AIStyleHolder aIStyleHolder = (AIStyleAdapter.AIStyleHolder) childViewHolder;
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
                    AIStyleAdapter aIStyleAdapter = this.adapter;
                    InspirationResource.AIPhotoStyle item = aIStyleAdapter != null ? aIStyleAdapter.getItem(childAdapterPosition) : null;
                    String backgroundGif2 = item != null ? item.getBackgroundGif() : null;
                    if (backgroundGif2 != null && !StringsKt__StringsJVMKt.isBlank(backgroundGif2)) {
                        AIStyleAdapter aIStyleAdapter2 = this.adapter;
                        if (aIStyleAdapter2 != null && aIStyleAdapter2.isItemVisible(childAt)) {
                            ImageView ivStyle = aIStyleHolder.getIvStyle();
                            Intrinsics.checkNotNullExpressionValue(ivStyle, "<get-ivStyle>(...)");
                            ViewExtensionsKt.visible(ivStyle);
                            Glide.with(getContext()).clear(aIStyleHolder.getIvStyle());
                            if (item != null && (backgroundGif = item.getBackgroundGif()) != null) {
                                Glide.with(getContext()).load(backgroundGif).signature(new ObjectKey(String.valueOf(SystemClock.uptimeMillis()))).into(aIStyleHolder.getIvStyle());
                            }
                        } else {
                            ImageView ivStyle2 = aIStyleHolder.getIvStyle();
                            Intrinsics.checkNotNullExpressionValue(ivStyle2, "<get-ivStyle>(...)");
                            ViewExtensionsKt.gone(ivStyle2);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateView(InspirationResource.AIPhotoItem data) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        String icon = data.getIcon();
        TextView textView = null;
        if (icon != null && !StringsKt__StringsJVMKt.isBlank(icon)) {
            ImageView imageView6 = this.ivAiTitle;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAiTitle");
                imageView5 = null;
            } else {
                imageView5 = imageView6;
            }
            ImageViewExtensionsKt.load(imageView5, data.getIcon(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        } else {
            String type = data.getType();
            if (Intrinsics.areEqual(type, AIType.AI_PHOTO.getType())) {
                ImageView imageView7 = this.ivAiTitle;
                if (imageView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivAiTitle");
                    imageView2 = null;
                } else {
                    imageView2 = imageView7;
                }
                ImageViewExtensionsKt.load(imageView2, R$drawable.icon_real_room, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } else if (Intrinsics.areEqual(type, AIType.AI_WRITE.getType())) {
                ImageView imageView8 = this.ivAiTitle;
                if (imageView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivAiTitle");
                    imageView = null;
                } else {
                    imageView = imageView8;
                }
                ImageViewExtensionsKt.load(imageView, R$drawable.icon_write_room, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
        }
        TextView textView2 = this.tvAiTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAiTitle");
            textView2 = null;
        }
        String title = data.getTitle();
        if (title == null) {
            title = "";
        } else {
            if (!(!StringsKt__StringsJVMKt.isBlank(title))) {
                title = null;
            }
            if (title == null) {
            }
        }
        textView2.setText(title);
        String type2 = data.getType();
        AIType aIType = AIType.AI_PHOTO;
        if (Intrinsics.areEqual(type2, aIType.getType())) {
            ImageView imageView9 = this.ivAiTag;
            if (imageView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAiTag");
                imageView4 = null;
            } else {
                imageView4 = imageView9;
            }
            ImageViewExtensionsKt.load(imageView4, R$drawable.ic_ai_real_room_tag, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        } else if (Intrinsics.areEqual(type2, AIType.AI_WRITE.getType())) {
            ImageView imageView10 = this.ivAiTag;
            if (imageView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAiTag");
                imageView3 = null;
            } else {
                imageView3 = imageView10;
            }
            ImageViewExtensionsKt.load(imageView3, R$drawable.ic_ai_write_room_tag, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        if (Intrinsics.areEqual(data.getType(), aIType.getType()) && !this.enableBusinessTag) {
            TextView textView3 = this.tvOpenBusiness;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOpenBusiness");
            } else {
                textView = textView3;
            }
            ViewExtensionsKt.visible(textView);
            return;
        }
        TextView textView4 = this.tvOpenBusiness;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOpenBusiness");
        } else {
            textView = textView4;
        }
        ViewExtensionsKt.gone(textView);
    }

    public final void updateBusinessTag() {
        TextView textView = this.tvOpenBusiness;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvOpenBusiness");
            textView = null;
        }
        ViewExtensionsKt.gone(textView);
        KVPreferences.INSTANCE.put("enable_open_business", Boolean.TRUE);
    }
}
