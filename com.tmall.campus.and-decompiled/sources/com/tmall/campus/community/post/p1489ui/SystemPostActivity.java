package com.tmall.campus.community.post.p1489ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.View;
import android.widget.CheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.post.PublishType;
import com.tmall.campus.community.post.adapter.SystemPostAdapter;
import com.tmall.campus.community.post.bean.PostTemplate;
import com.tmall.campus.community.post.bean.SystemPostRequest;
import com.tmall.campus.community.post.config.PublishConfig;
import com.tmall.campus.community.publish.AsyncPublishHelper;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.utils.ActivityStack;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SystemPostActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u0014H\u0002J\b\u0010\u001c\u001a\u00020\u0014H\u0016J\b\u0010\u001d\u001a\u00020\u0014H\u0002J\b\u0010\u001e\u001a\u00020\u0014H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/SystemPostActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "adapter", "Lcom/tmall/campus/community/post/adapter/SystemPostAdapter;", "btnPost", "Landroidx/constraintlayout/widget/ConstraintLayout;", "cbSamSchool", "Landroid/widget/CheckBox;", "curSelectedCategory", "Lcom/tmall/campus/community/post/bean/PostTemplate$SystemCategory;", "groupSameSchool", "Landroidx/constraintlayout/widget/Group;", "publishConfig", "Lcom/tmall/campus/community/post/config/PublishConfig;", "rvSystemPost", "Landroidx/recyclerview/widget/RecyclerView;", "systemTemplate", "Lcom/tmall/campus/community/post/bean/PostTemplate$SystemPublishTemplate;", "buildViewByConfig", "", "enablePostBtn", "getLayoutId", "", "getTrackPageName", "", WeexContainerFragment.KEY_INIT_DATA, "initRecyclerView", "initView", "publishImmediately", "startWork", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nSystemPostActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemPostActivity.kt\ncom/tmall/campus/community/post/ui/SystemPostActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1#2:136\n*E\n"})
public final class SystemPostActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public SystemPostAdapter adapter;
    public ConstraintLayout btnPost;
    public CheckBox cbSamSchool;

    @Nullable
    public PostTemplate.SystemCategory curSelectedCategory;
    public Group groupSameSchool;

    @Nullable
    public PublishConfig publishConfig;
    public RecyclerView rvSystemPost;

    @Nullable
    public PostTemplate.SystemPublishTemplate systemTemplate;

    /* JADX INFO: compiled from: SystemPostActivity.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/SystemPostActivity$Companion;", "", "()V", "SPAN_COUNT", "", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "publishConfig", "Lcom/tmall/campus/community/post/config/PublishConfig;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nSystemPostActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemPostActivity.kt\ncom/tmall/campus/community/post/ui/SystemPostActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1#2:136\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context, @Nullable PublishConfig publishConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) SystemPostActivity.class);
            if (publishConfig != null) {
                intent.putExtra("publish_config", publishConfig);
            }
            context.startActivity(intent);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        if (getIntent().hasExtra("publish_config")) {
            Parcelable parcelableExtra = getIntent().getParcelableExtra("publish_config");
            this.publishConfig = parcelableExtra instanceof PublishConfig ? (PublishConfig) parcelableExtra : null;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        View viewFindViewById = findViewById(R$id.rv_system_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvSystemPost = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.btn_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.btnPost = (ConstraintLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.cb_same_school_visible);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.cbSamSchool = (CheckBox) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.group_same_school);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.groupSameSchool = (Group) viewFindViewById4;
        enablePostBtn();
        initRecyclerView();
        buildViewByConfig();
        ConstraintLayout constraintLayout = this.btnPost;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPost");
            constraintLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.SystemPostActivity.initView.1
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
                ConstraintLayout constraintLayout2 = SystemPostActivity.this.btnPost;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnPost");
                    constraintLayout2 = null;
                }
                if (constraintLayout2.isEnabled()) {
                    Logger.viewClick$default(Logger.INSTANCE, "Page_post_random", BlockEnum.POST_FIND_NOW.getBlock(), null, 4, null);
                    SystemPostActivity.this.publishImmediately();
                }
            }
        });
    }

    private final void initRecyclerView() {
        SystemPostAdapter systemPostAdapter = new SystemPostAdapter(this);
        systemPostAdapter.setOnItemSelected(new Function1<PostTemplate.SystemCategory, Unit>() { // from class: com.tmall.campus.community.post.ui.SystemPostActivity$initRecyclerView$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PostTemplate.SystemCategory systemCategory) {
                invoke2(systemCategory);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable PostTemplate.SystemCategory systemCategory) {
                this.this$0.curSelectedCategory = systemCategory;
                this.this$0.enablePostBtn();
            }
        });
        this.adapter = systemPostAdapter;
        RecyclerView recyclerView = this.rvSystemPost;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSystemPost");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        recyclerView.setAdapter(this.adapter);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.post.ui.SystemPostActivity$initRecyclerView$2$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                int i = childAdapterPosition % 3;
                int i2 = childAdapterPosition / 3;
                outRect.left = (DimensionExtensionsKt.getMargin12() * i) / 3;
                outRect.right = DimensionExtensionsKt.getMargin12() - (((i + 1) * DimensionExtensionsKt.getMargin12()) / 3);
                if (i2 != 0) {
                    outRect.top = DimensionExtensionsKt.getMargin32();
                }
            }
        });
    }

    public final void buildViewByConfig() {
        PublishConfig publishConfig = this.publishConfig;
        if (publishConfig != null) {
            Group group = null;
            if (publishConfig.getOnlySameSchool()) {
                Group group2 = this.groupSameSchool;
                if (group2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupSameSchool");
                } else {
                    group = group2;
                }
                ViewExtensionsKt.visible(group);
                return;
            }
            Group group3 = this.groupSameSchool;
            if (group3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupSameSchool");
            } else {
                group = group3;
            }
            ViewExtensionsKt.gone(group);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        List<PostTemplate.SystemCategory> systemCategoryList;
        List<PostTemplate.SystemCategory> listFilterNotNull;
        SystemPostAdapter systemPostAdapter;
        PostTemplate.SystemPublishTemplate systemTemplate = PostUtils.INSTANCE.getSystemTemplate();
        this.systemTemplate = systemTemplate;
        if (systemTemplate == null || (systemCategoryList = systemTemplate.getSystemCategoryList()) == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(systemCategoryList)) == null || (systemPostAdapter = this.adapter) == null) {
            return;
        }
        systemPostAdapter.setData(listFilterNotNull);
    }

    public final void publishImmediately() {
        PostTemplate.SystemCategory systemCategory = this.curSelectedCategory;
        if ((systemCategory != null ? systemCategory.getId() : null) == null) {
            return;
        }
        PostTemplate.SystemCategory systemCategory2 = this.curSelectedCategory;
        Long id = systemCategory2 != null ? systemCategory2.getId() : null;
        Intrinsics.checkNotNull(id);
        long jLongValue = id.longValue();
        String campusId = SchoolUtils.INSTANCE.getCampusId();
        Long longOrNull = campusId != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(campusId) : null;
        CheckBox checkBox = this.cbSamSchool;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbSamSchool");
            checkBox = null;
        }
        Boolean boolValueOf = Boolean.valueOf(checkBox.isChecked());
        PublishConfig publishConfig = this.publishConfig;
        AsyncPublishHelper.INSTANCE.publishPost(PublishType.SYSTEM_POST, new SystemPostRequest(1, jLongValue, longOrNull, boolValueOf, publishConfig != null ? publishConfig.getServerExtra() : null));
        ActivityStack activityStack = ActivityStack.INSTANCE;
        Activity preActivity = activityStack.getPreActivity();
        if (preActivity instanceof PostActivity) {
            activityStack.finishSpecificActivity(preActivity);
        }
        finish();
    }

    public final void enablePostBtn() {
        ConstraintLayout constraintLayout = this.btnPost;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPost");
            constraintLayout = null;
        }
        constraintLayout.setEnabled(this.curSelectedCategory != null);
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_post_random";
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_system_post;
    }
}
