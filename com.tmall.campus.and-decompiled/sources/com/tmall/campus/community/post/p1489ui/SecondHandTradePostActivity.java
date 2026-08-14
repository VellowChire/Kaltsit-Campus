package com.tmall.campus.community.post.p1489ui;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Selection;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ali.user.mobile.login.model.LoginConstant;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.luck.picture.lib.entity.LocalMedia;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.DraftManager;
import com.tmall.campus.community.post.LocalStudentAuthInterceptor;
import com.tmall.campus.community.post.PublishType;
import com.tmall.campus.community.post.adapter.PostFileAdapter;
import com.tmall.campus.community.post.adapter.SelectPicAdapter;
import com.tmall.campus.community.post.bean.CustomPostLocalRequest;
import com.tmall.campus.community.post.bean.CustomPostRequest;
import com.tmall.campus.community.post.bean.PostPaidContent;
import com.tmall.campus.community.post.bean.SelectedTopic;
import com.tmall.campus.community.post.bean.TradePostDraft;
import com.tmall.campus.community.post.config.ConfigInfo;
import com.tmall.campus.community.publish.AsyncPublishHelper;
import com.tmall.campus.community.topic.SearchTopicBottomDialog;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.expression.ExpressionBoard;
import com.tmall.campus.p1499ui.inputfilter.NumberRangeInputFilter;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.photoselector.MediaFile;
import com.tmall.campus.photoselector.PhotoSelector;
import com.tmall.campus.user.intercepter.LocalLoginInterceptor;
import com.tmall.campus.user.intercepter.LocalTBBindInterceptor;
import com.tmall.campus.utils.CompressFileUtils;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.StringExtensionsKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SecondHandTradePostActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(interceptor = {LocalLoginInterceptor.class, LocalTBBindInterceptor.class, LocalStudentAuthInterceptor.class}, path = "/publish/tradePost")
@Metadata(m86442d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 d2\u00020\u00012\u00020\u0002:\u0001dB\u0005¢\u0006\u0002\u0010\u0003J\b\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020:H\u0002J\b\u0010<\u001a\u00020:H\u0002J\n\u0010=\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010>\u001a\u000201H\u0016J\b\u0010?\u001a\u00020@H\u0016J\b\u0010A\u001a\u00020:H\u0002J\b\u0010B\u001a\u00020:H\u0016J\b\u0010C\u001a\u00020:H\u0002J\b\u0010D\u001a\u00020:H\u0002J\b\u0010E\u001a\u00020:H\u0002J\b\u0010F\u001a\u00020:H\u0016J\u0010\u0010G\u001a\u00020:2\u0006\u0010H\u001a\u000201H\u0016J\u0010\u0010I\u001a\u00020:2\u0006\u0010H\u001a\u000201H\u0016J\b\u0010J\u001a\u00020:H\u0002J\b\u0010K\u001a\u00020:H\u0002J\b\u0010L\u001a\u00020:H\u0016J\u0018\u0010M\u001a\u00020:2\u0006\u0010N\u001a\u0002012\u0006\u0010O\u001a\u000201H\u0002J\u0018\u0010P\u001a\u00020:2\u0006\u0010N\u001a\u0002012\u0006\u0010O\u001a\u000201H\u0002J\b\u0010Q\u001a\u00020:H\u0002J\b\u0010R\u001a\u00020:H\u0002J\u0012\u0010S\u001a\u00020:2\b\u0010T\u001a\u0004\u0018\u00010UH\u0002J\u0010\u0010V\u001a\u00020:2\u0006\u0010W\u001a\u00020XH\u0002J\u0010\u0010Y\u001a\u00020:2\u0006\u0010W\u001a\u00020XH\u0002J\b\u0010Z\u001a\u00020:H\u0002J\b\u0010[\u001a\u00020:H\u0002J\u0012\u0010\\\u001a\u00020:2\b\b\u0002\u0010]\u001a\u00020 H\u0002J\b\u0010^\u001a\u00020:H\u0002J\u0018\u0010_\u001a\u00020:2\u0006\u0010`\u001a\u0002012\u0006\u0010W\u001a\u00020XH\u0002J\b\u0010a\u001a\u00020:H\u0002J\u0010\u0010b\u001a\u00020:2\u0006\u0010c\u001a\u000201H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010,\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010.0.0-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020504X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000¨\u0006e"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/SecondHandTradePostActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "()V", "btnPublish", "Lcom/tmall/campus/community/post/ui/PublishPostButton;", "cbSameSchool", "Landroid/widget/CheckBox;", "choosePostFilePopup", "Landroid/widget/PopupWindow;", "draft", "Lcom/tmall/campus/community/post/bean/TradePostDraft;", "etFlowerNum", "Landroid/widget/EditText;", "etGoodsContent", "etGoodsTitle", "expressionBoard", "Lcom/tmall/campus/ui/expression/ExpressionBoard;", "fileAdapter", "Lcom/tmall/campus/community/post/adapter/PostFileAdapter;", "flAddFile", "Landroid/widget/FrameLayout;", "flEmoji", "flTopic", "ivEmoji", "Landroid/widget/ImageView;", "ivTopic", "keyboardHelper", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "llSameSchool", "Landroid/widget/LinearLayout;", "needToFillTopic", "", "numberRangeInputFilter", "Lcom/tmall/campus/ui/inputfilter/NumberRangeInputFilter;", "picAdapter", "Lcom/tmall/campus/community/post/adapter/SelectPicAdapter;", "rvMediaFiles", "Landroidx/recyclerview/widget/RecyclerView;", "rvPayFiles", "scrollView", "Landroidx/core/widget/NestedScrollView;", "searchTopicDialog", "Lcom/tmall/campus/community/topic/SearchTopicBottomDialog;", "selectMultipleFilesLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "selectedFileSize", "", "selectedPicSize", "selectedTopicList", "", "Lcom/tmall/campus/community/post/bean/SelectedTopic;", "tvAddFile", "Landroid/widget/TextView;", "tvTradeWarning", "applyDraft", "", "chooseLocalFile", "enablePublishButton", "findFocusedEditText", "getLayoutId", "getTrackPageName", "", "hideExpressionBoard", WeexContainerFragment.KEY_INIT_DATA, "initEditText", "initFileRV", "initPicsRV", "initView", "keyBoardHide", "height", "keyBoardShow", "lockView", "onAddFileClick", "onBackPressed", "onCharAdded", "start", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "onCharDeleted", "onParticipateTopicClick", "onPublishClick", "onTopicSelected", "topic", "Lcom/tmall/campus/community/post/config/ConfigInfo$TopicInfo;", "openAlbum", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "openCamera", "openSystemFileChooser", "registerListeners", "showExpressionBoard", "anim", "switchExpressionBoard", "toSelectPics", "max", "unlockView", "updateLayoutManager", "size", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nSecondHandTradePostActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecondHandTradePostActivity.kt\ncom/tmall/campus/community/post/ui/SecondHandTradePostActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,824:1\n1#2:825\n1855#3,2:826\n1855#3,2:829\n1549#3:831\n1620#3,3:832\n1855#3,2:835\n1864#3,3:837\n1864#3,3:840\n27#4:828\n*S KotlinDebug\n*F\n+ 1 SecondHandTradePostActivity.kt\ncom/tmall/campus/community/post/ui/SecondHandTradePostActivity\n*L\n184#1:826,2\n502#1:829,2\n527#1:831\n527#1:832,3\n529#1:835,2\n537#1:837,3\n546#1:840,3\n363#1:828\n*E\n"})
public final class SecondHandTradePostActivity extends BaseActivity implements SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {
    public PublishPostButton btnPublish;
    public CheckBox cbSameSchool;

    @Nullable
    public PopupWindow choosePostFilePopup;

    @Nullable
    public TradePostDraft draft;
    public EditText etFlowerNum;
    public EditText etGoodsContent;
    public EditText etGoodsTitle;
    public ExpressionBoard expressionBoard;

    @Nullable
    public PostFileAdapter fileAdapter;
    public FrameLayout flAddFile;
    public FrameLayout flEmoji;
    public FrameLayout flTopic;
    public ImageView ivEmoji;
    public ImageView ivTopic;

    @Nullable
    public SoftKeyBoardHelper keyboardHelper;
    public LinearLayout llSameSchool;
    public boolean needToFillTopic;

    @Nullable
    public SelectPicAdapter picAdapter;
    public RecyclerView rvMediaFiles;
    public RecyclerView rvPayFiles;
    public NestedScrollView scrollView;

    @Nullable
    public SearchTopicBottomDialog searchTopicDialog;

    @NotNull
    public final ActivityResultLauncher<Intent> selectMultipleFilesLauncher;
    public int selectedFileSize;
    public int selectedPicSize;
    public TextView tvAddFile;
    public TextView tvTradeWarning;

    @NotNull
    public final NumberRangeInputFilter numberRangeInputFilter = new NumberRangeInputFilter(1, 100, 0, false, 12, null);

    @NotNull
    public final List<SelectedTopic> selectedTopicList = new ArrayList();

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
    }

    public SecondHandTradePostActivity() {
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                SecondHandTradePostActivity.selectMultipleFilesLauncher$lambda$11(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.selectMultipleFilesLauncher = activityResultLauncherRegisterForActivityResult;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        try {
            this.draft = DraftManager.INSTANCE.applyDraft(this);
        } catch (Exception unused) {
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        View viewFindViewById = findViewById(R$id.rv_pics);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvMediaFiles = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.rv_files);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.rvPayFiles = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.et_goods_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.etGoodsTitle = (EditText) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.et_goods_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.etGoodsContent = (EditText) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_warning);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvTradeWarning = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.et_flower_num);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.etFlowerNum = (EditText) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.tv_add_file);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.tvAddFile = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.fl_add_file);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.flAddFile = (FrameLayout) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.btn_post);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.btnPublish = (PublishPostButton) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.ll_same_school);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.llSameSchool = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.cb_same_school_visible);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.cbSameSchool = (CheckBox) viewFindViewById11;
        View viewFindViewById12 = findViewById(R$id.fl_emoji);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.flEmoji = (FrameLayout) viewFindViewById12;
        View viewFindViewById13 = findViewById(R$id.fl_topic);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.flTopic = (FrameLayout) viewFindViewById13;
        View viewFindViewById14 = findViewById(R$id.expression_board);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.expressionBoard = (ExpressionBoard) viewFindViewById14;
        View viewFindViewById15 = findViewById(R$id.iv_emoji);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.ivEmoji = (ImageView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R$id.iv_topic_symbol);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.ivTopic = (ImageView) viewFindViewById16;
        View viewFindViewById17 = findViewById(R$id.scroll_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.scrollView = (NestedScrollView) viewFindViewById17;
        TextView textView = this.tvTradeWarning;
        EditText editText = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTradeWarning");
            textView = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ic_trade_warning, 0, 0, 0);
        TextView textView2 = this.tvTradeWarning;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTradeWarning");
            textView2 = null;
        }
        textView2.setCompoundDrawablePadding(DimensionExtensionsKt.getMargin4());
        TextView textView3 = this.tvAddFile;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAddFile");
            textView3 = null;
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ic_post_file_label, 0, 0, 0);
        TextView textView4 = this.tvAddFile;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAddFile");
            textView4 = null;
        }
        textView4.setCompoundDrawablePadding(DimensionExtensionsKt.getMargin4());
        EditText editText2 = this.etFlowerNum;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etFlowerNum");
            editText2 = null;
        }
        editText2.setFilters(new NumberRangeInputFilter[]{this.numberRangeInputFilter});
        initPicsRV();
        initEditText();
        initFileRV();
        registerListeners();
        enablePublishButton();
        SoftKeyBoardHelper softKeyBoardHelper = new SoftKeyBoardHelper(this);
        this.keyboardHelper = softKeyBoardHelper;
        softKeyBoardHelper.setListener(this);
        ExpressionBoard expressionBoard = this.expressionBoard;
        if (expressionBoard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
            expressionBoard = null;
        }
        EditText editText3 = this.etGoodsContent;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
            editText3 = null;
        }
        expressionBoard.bindEditText(editText3);
        ExpressionBoard expressionBoard2 = this.expressionBoard;
        if (expressionBoard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
            expressionBoard2 = null;
        }
        EditText editText4 = this.etGoodsTitle;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsTitle");
        } else {
            editText = editText4;
        }
        expressionBoard2.bindEditText(editText);
        applyDraft();
    }

    public final void applyDraft() {
        String flowerNum;
        TradePostDraft tradePostDraft = this.draft;
        if (tradePostDraft != null) {
            String goodsTitle = tradePostDraft.getGoodsTitle();
            EditText editText = null;
            if (goodsTitle != null) {
                EditText editText2 = this.etGoodsTitle;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etGoodsTitle");
                    editText2 = null;
                }
                editText2.setText(goodsTitle);
            }
            SelectPicAdapter selectPicAdapter = this.picAdapter;
            if (selectPicAdapter != null) {
                selectPicAdapter.setData(tradePostDraft.getMediaFiles());
            }
            List<String> paidFiles = tradePostDraft.getPaidFiles();
            if (paidFiles != null) {
                for (String str : paidFiles) {
                    PostFileAdapter postFileAdapter = this.fileAdapter;
                    if (postFileAdapter != null) {
                        postFileAdapter.addData(str);
                    }
                }
            }
            CheckBox checkBox = this.cbSameSchool;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cbSameSchool");
                checkBox = null;
            }
            checkBox.setChecked(Intrinsics.areEqual(tradePostDraft.getSameSchool(), Boolean.TRUE));
            if (tradePostDraft.getPaidFiles() != null && (!r1.isEmpty()) && (flowerNum = tradePostDraft.getFlowerNum()) != null) {
                EditText editText3 = this.etFlowerNum;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etFlowerNum");
                    editText3 = null;
                }
                editText3.setText(flowerNum);
            }
            List<SelectedTopic> topicList = tradePostDraft.getTopicList();
            if (topicList != null && !topicList.isEmpty()) {
                this.needToFillTopic = true;
            }
            String goodsContent = tradePostDraft.getGoodsContent();
            if (goodsContent != null) {
                DraftManager draftManager = DraftManager.INSTANCE;
                List<SelectedTopic> topicList2 = tradePostDraft.getTopicList();
                EditText editText4 = this.etGoodsContent;
                if (editText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
                } else {
                    editText = editText4;
                }
                draftManager.applyEditText(goodsContent, topicList2, editText);
            }
        }
    }

    public final void initPicsRV() {
        RecyclerView recyclerView = this.rvMediaFiles;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMediaFiles");
            recyclerView = null;
        }
        recyclerView.setNestedScrollingEnabled(false);
        final SelectPicAdapter selectPicAdapter = new SelectPicAdapter(this, true, PublishType.SECOND_HAND_TRADE);
        selectPicAdapter.setOnAddItemClicked(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$initPicsRV$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                SecondHandTradePostActivity secondHandTradePostActivity = this.this$0;
                secondHandTradePostActivity.toSelectPics(9 - secondHandTradePostActivity.selectedPicSize, selectPicAdapter.getContext());
            }
        });
        selectPicAdapter.setOnItemSizeChanged(new SecondHandTradePostActivity$initPicsRV$1$1$2(this));
        this.picAdapter = selectPicAdapter;
        recyclerView.setAdapter(selectPicAdapter);
        updateLayoutManager(0);
        SelectPicAdapter selectPicAdapter2 = this.picAdapter;
        if (selectPicAdapter2 != null) {
            selectPicAdapter2.setData(CollectionsKt__CollectionsKt.emptyList());
        }
    }

    public final void initEditText() {
        EditText editText = this.etGoodsTitle;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsTitle");
            editText = null;
        }
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(12)});
        String string = Resource.getString(R$string.second_hand_input_flower_hint);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new AbsoluteSizeSpan((int) TypedValue.applyDimension(2, 14.0f, getResources().getDisplayMetrics()), false), 0, string.length(), 33);
        spannableString.setSpan(new StyleSpan(0), 0, string.length(), 33);
        EditText editText3 = this.etFlowerNum;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etFlowerNum");
        } else {
            editText2 = editText3;
        }
        editText2.setHint(spannableString);
    }

    public final void initFileRV() {
        FrameLayout frameLayout = this.flAddFile;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flAddFile");
            frameLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity.initFileRV.1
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
                SoftKeyBoardHelper softKeyBoardHelper;
                if (SecondHandTradePostActivity.this.selectedFileSize >= 5) {
                    return;
                }
                EditText editTextFindFocusedEditText = SecondHandTradePostActivity.this.findFocusedEditText();
                if (editTextFindFocusedEditText != null && (softKeyBoardHelper = SecondHandTradePostActivity.this.keyboardHelper) != null) {
                    softKeyBoardHelper.hideKeyboard(editTextFindFocusedEditText.getWindowToken());
                }
                SecondHandTradePostActivity.this.onAddFileClick();
            }
        });
        RecyclerView recyclerView = this.rvPayFiles;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPayFiles");
            recyclerView = null;
        }
        PostFileAdapter postFileAdapter = new PostFileAdapter(this, null, 2, null);
        postFileAdapter.setOnFileSizeChanged(new Function1<Integer, Unit>() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$initFileRV$2$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                this.this$0.selectedFileSize = i;
                this.this$0.enablePublishButton();
                FrameLayout frameLayout2 = null;
                if (this.this$0.selectedFileSize >= 5) {
                    FrameLayout frameLayout3 = this.this$0.flAddFile;
                    if (frameLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flAddFile");
                    } else {
                        frameLayout2 = frameLayout3;
                    }
                    ViewExtensionsKt.gone(frameLayout2);
                    return;
                }
                FrameLayout frameLayout4 = this.this$0.flAddFile;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flAddFile");
                } else {
                    frameLayout2 = frameLayout4;
                }
                ViewExtensionsKt.visible(frameLayout2);
            }
        });
        this.fileAdapter = postFileAdapter;
        recyclerView.setAdapter(postFileAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    public final EditText findFocusedEditText() {
        EditText editText = this.etGoodsTitle;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsTitle");
            editText = null;
        }
        if (editText.hasFocus()) {
            EditText editText2 = this.etGoodsTitle;
            if (editText2 != null) {
                return editText2;
            }
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsTitle");
            return null;
        }
        EditText editText3 = this.etGoodsContent;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
            editText3 = null;
        }
        if (editText3.hasFocus()) {
            EditText editText4 = this.etGoodsContent;
            if (editText4 != null) {
                return editText4;
            }
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
            return null;
        }
        EditText editText5 = this.etFlowerNum;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etFlowerNum");
            editText5 = null;
        }
        if (!editText5.hasFocus()) {
            return null;
        }
        EditText editText6 = this.etFlowerNum;
        if (editText6 != null) {
            return editText6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("etFlowerNum");
        return null;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$toSelectPics$1 */
    /* JADX INFO: compiled from: SecondHandTradePostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.SecondHandTradePostActivity$toSelectPics$1", m86453f = "SecondHandTradePostActivity.kt", m86454i = {1}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_RES_FINSIH_TIME}, m86456m = "invokeSuspend", m86457n = {"filterResultList"}, m86458s = {"L$0"})
    @SourceDebugExtension({"SMAP\nSecondHandTradePostActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecondHandTradePostActivity.kt\ncom/tmall/campus/community/post/ui/SecondHandTradePostActivity$toSelectPics$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,824:1\n1855#2,2:825\n*S KotlinDebug\n*F\n+ 1 SecondHandTradePostActivity.kt\ncom/tmall/campus/community/post/ui/SecondHandTradePostActivity$toSelectPics$1\n*L\n274#1:825,2\n*E\n"})
    public static final class C218731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $max;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ SecondHandTradePostActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218731(int i, Context context, SecondHandTradePostActivity secondHandTradePostActivity, Continuation<? super C218731> continuation) {
            super(2, continuation);
            this.$max = i;
            this.$context = context;
            this.this$0 = secondHandTradePostActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C218731(this.$max, this.$context, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218731) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x008b -> B:21:0x008e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objOpenCameraAndGallery$default;
            Iterator it;
            List<MediaFile> list;
            Context context;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PostUtils postUtils = PostUtils.INSTANCE;
                int i2 = this.$max;
                Context context2 = this.$context;
                this.label = 1;
                objOpenCameraAndGallery$default = PostUtils.openCameraAndGallery$default(postUtils, i2, context2, false, this, 4, null);
                if (objOpenCameraAndGallery$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objOpenCameraAndGallery$default = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Iterator it2 = (Iterator) this.L$2;
                Context context3 = (Context) this.L$1;
                List<MediaFile> list2 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                it = it2;
                context = context3;
                list = list2;
                Object objVerifyAndCompressFile = obj;
                MediaFile mediaFile = (MediaFile) objVerifyAndCompressFile;
                if (mediaFile != null) {
                    list.add(mediaFile);
                }
                if (it.hasNext()) {
                    String str = (String) it.next();
                    PhotoSelector photoSelector = PhotoSelector.INSTANCE;
                    this.L$0 = list;
                    this.L$1 = context;
                    this.L$2 = it;
                    this.label = 2;
                    objVerifyAndCompressFile = photoSelector.verifyAndCompressFile(context, str, (24 & 4) != 0 ? false : true, (24 & 8) != 0 ? false : false, (24 & 16) != 0 ? 52420000L : 0L, this);
                    if (objVerifyAndCompressFile == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    MediaFile mediaFile2 = (MediaFile) objVerifyAndCompressFile;
                    if (mediaFile2 != null) {
                    }
                    if (it.hasNext()) {
                        if (this.this$0.selectedPicSize == 0) {
                            SelectPicAdapter selectPicAdapter = this.this$0.picAdapter;
                            if (selectPicAdapter != null) {
                                selectPicAdapter.setData(list);
                            }
                        } else {
                            SelectPicAdapter selectPicAdapter2 = this.this$0.picAdapter;
                            if (selectPicAdapter2 != null) {
                                selectPicAdapter2.addData(list);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
            }
            List list3 = (List) objOpenCameraAndGallery$default;
            if (!list3.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Context context4 = this.$context;
                it = list3.iterator();
                list = arrayList;
                context = context4;
                if (it.hasNext()) {
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void toSelectPics(int max, Context context) {
        CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C218731(max, context, this, null), 2, (Object) null);
    }

    public final void updateLayoutManager(int size) {
        RecyclerView recyclerView = this.rvMediaFiles;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMediaFiles");
            recyclerView = null;
        }
        int i = size >= 3 ? 5 : 3;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, i);
        RecyclerView recyclerView3 = this.rvMediaFiles;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMediaFiles");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setLayoutManager(gridLayoutManager);
        if (recyclerView.getItemDecorationCount() > 0) {
            recyclerView.removeItemDecorationAt(0);
        }
        if (i == 3) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$updateLayoutManager$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view) % 3 == 0) {
                        outRect.left = 0;
                    } else {
                        outRect.left = DimensionExtensionsKt.getMargin4();
                    }
                    outRect.bottom = DimensionExtensionsKt.getMargin4();
                }
            });
        } else {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$updateLayoutManager$1$2
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view) % 5 == 0) {
                        outRect.left = 0;
                    } else {
                        outRect.left = DimensionExtensionsKt.getMargin4();
                    }
                    outRect.bottom = DimensionExtensionsKt.getMargin4();
                }
            });
        }
    }

    public final void onParticipateTopicClick() {
        int size = this.selectedTopicList.size();
        PostUtils postUtils = PostUtils.INSTANCE;
        if (size >= postUtils.getMaxTopicSize()) {
            ToastUtils.showToast$default(Resource.getString(R$string.max_topic_tip, String.valueOf(postUtils.getMaxTopicSize())), 0, 2, null);
            return;
        }
        if (this.searchTopicDialog != null) {
            return;
        }
        SearchTopicBottomDialog searchTopicBottomDialog = new SearchTopicBottomDialog();
        searchTopicBottomDialog.setOnItemSelected(new Function1<ConfigInfo.TopicInfo, Unit>() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$onParticipateTopicClick$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ConfigInfo.TopicInfo topicInfo) {
                invoke2(topicInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable ConfigInfo.TopicInfo topicInfo) {
                this.this$0.onTopicSelected(topicInfo);
            }
        });
        searchTopicBottomDialog.setOnDismissListener(new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$onParticipateTopicClick$1$2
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
                this.this$0.searchTopicDialog = null;
            }
        });
        this.searchTopicDialog = searchTopicBottomDialog;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        searchTopicBottomDialog.show(supportFragmentManager, (String) null);
    }

    public final void onTopicSelected(ConfigInfo.TopicInfo topic) {
        String topicId;
        if (topic == null || (topicId = topic.getTopicId()) == null || StringsKt__StringsJVMKt.isBlank(topicId)) {
            return;
        }
        EditText editText = this.etGoodsContent;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
            editText = null;
        }
        Editable text = editText.getText();
        String string = text.toString();
        if (text.length() != 0 && PostUtils.INSTANCE.isHashTag(string.charAt(string.length() - 1))) {
            text.delete(text.length() - 1, text.length());
        }
        EditText editText3 = this.etGoodsContent;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
            editText3 = null;
        }
        int length = editText3.getText().toString().length();
        String str = '#' + topic.getTopicName() + ' ';
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(Resource.INSTANCE.getColor(R$color.ct_ai_warning)), 0, str.length(), 33);
        EditText editText4 = this.etGoodsContent;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
        } else {
            editText2 = editText4;
        }
        editText2.append(spannableString);
        this.selectedTopicList.add(new SelectedTopic(topic, new Triple(Integer.valueOf(length), Integer.valueOf((length + str.length()) - 1), Integer.valueOf(str.length()))));
    }

    public final void onAddFileClick() {
        View viewFindViewById = findViewById(R.id.content);
        FrameLayout frameLayout = null;
        if ((viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null) == null) {
            return;
        }
        PopupWindow popupWindow = this.choosePostFilePopup;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.popup_add_post_file, (ViewGroup) viewFindViewById, false);
        PopupWindow popupWindow2 = new PopupWindow(viewInflate, -2, -2, true);
        this.choosePostFilePopup = popupWindow2;
        popupWindow2.setBackgroundDrawable(new ColorDrawable(0));
        PopupWindow popupWindow3 = this.choosePostFilePopup;
        if (popupWindow3 != null) {
            popupWindow3.setOutsideTouchable(true);
        }
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_album);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_camera);
        TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_local_file);
        textView.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ic_file_album_label, 0, 0, 0);
        textView2.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ic_file_camera_label, 0, 0, 0);
        textView3.setCompoundDrawablesWithIntrinsicBounds(R$drawable.ic_local_file_label, 0, 0, 0);
        textView.setCompoundDrawablePadding(DimensionExtensionsKt.getMargin4());
        textView2.setCompoundDrawablePadding(DimensionExtensionsKt.getMargin4());
        textView3.setCompoundDrawablePadding(DimensionExtensionsKt.getMargin4());
        Intrinsics.checkNotNull(textView);
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity.onAddFileClick.1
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
                SecondHandTradePostActivity secondHandTradePostActivity = SecondHandTradePostActivity.this;
                secondHandTradePostActivity.openAlbum(secondHandTradePostActivity);
                PopupWindow popupWindow4 = SecondHandTradePostActivity.this.choosePostFilePopup;
                if (popupWindow4 != null) {
                    popupWindow4.dismiss();
                }
            }
        });
        Intrinsics.checkNotNull(textView2);
        ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity.onAddFileClick.2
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
                SecondHandTradePostActivity secondHandTradePostActivity = SecondHandTradePostActivity.this;
                secondHandTradePostActivity.openCamera(secondHandTradePostActivity);
                PopupWindow popupWindow4 = SecondHandTradePostActivity.this.choosePostFilePopup;
                if (popupWindow4 != null) {
                    popupWindow4.dismiss();
                }
            }
        });
        Intrinsics.checkNotNull(textView3);
        ViewExtensionsKt.setOnThrottleClickListener(textView3, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity.onAddFileClick.3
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
                SecondHandTradePostActivity.this.chooseLocalFile();
                PopupWindow popupWindow4 = SecondHandTradePostActivity.this.choosePostFilePopup;
                if (popupWindow4 != null) {
                    popupWindow4.dismiss();
                }
            }
        });
        PopupWindow popupWindow4 = this.choosePostFilePopup;
        if (popupWindow4 != null) {
            FrameLayout frameLayout2 = this.flAddFile;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flAddFile");
            } else {
                frameLayout = frameLayout2;
            }
            popupWindow4.showAsDropDown(frameLayout, -DimensionExtensionsKt.getMargin125(), DimensionExtensionsKt.getMargin7(), GravityCompat.END);
        }
    }

    public static final void selectMultipleFilesLauncher$lambda$11(SecondHandTradePostActivity this$0, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (activityResult.getResultCode() == -1) {
            CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new SecondHandTradePostActivity$selectMultipleFilesLauncher$1$1(activityResult, this$0, null), 2, (Object) null);
        }
    }

    public final void chooseLocalFile() {
        openSystemFileChooser();
    }

    public final void openSystemFileChooser() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        this.selectMultipleFilesLauncher.launch(intent);
    }

    public final void openCamera(Context context) {
        PhotoSelector.INSTANCE.openCamera(context, (32 & 2) != 0 ? 3 : 1, (32 & 4) != 0 ? false : false, (32 & 8) != 0 ? 0 : 0, (32 & 16) != 0 ? 30 : 0, (32 & 32) != 0 ? 314572800L : 0L, new PhotoSelector.OnSelectResultListener() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$openCamera$selectResultListener$1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onCancel() {
            }

            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onResult(@NotNull List<? extends LocalMedia> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                SecondHandTradePostActivity secondHandTradePostActivity = this.this$0;
                CoroutineExtensionsKt.launch$default((AppCompatActivity) secondHandTradePostActivity, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C21862x2495a52(result, secondHandTradePostActivity, null), 3, (Object) null);
            }
        }, (32 & 128) != 0 ? null : new PhotoSelector.OnPermissionResultListener() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$openCamera$permissionListener$1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnPermissionResultListener
            public void onDenied() {
                ToastUtils.showToast$default(Resource.getString(com.tmall.campus.permission.R$string.camera_permission_tip), 0, 2, null);
            }
        });
    }

    public final void openAlbum(Context context) {
        PhotoSelector.INSTANCE.openGallery(context, (32 & 2) != 0 ? 3 : 5 - this.selectedFileSize, false, (32 & 8) != 0 ? 0 : 0, (32 & 16) != 0 ? 30 : 0, (32 & 32) != 0 ? 314572800L : 0L, new PhotoSelector.OnSelectResultListener() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$openAlbum$selectResultListener$1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onCancel() {
            }

            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onResult(@NotNull List<? extends LocalMedia> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                SecondHandTradePostActivity secondHandTradePostActivity = this.this$0;
                CoroutineExtensionsKt.launch$default((AppCompatActivity) secondHandTradePostActivity, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C21861x85565320(result, secondHandTradePostActivity, null), 3, (Object) null);
            }
        }, (32 & 128) != 0 ? null : new PhotoSelector.OnPermissionResultListener() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$openAlbum$permissionListener$1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnPermissionResultListener
            public void onDenied() {
                ToastUtils.showToast$default(Resource.getString(com.tmall.campus.permission.R$string.camera_permission_tip), 0, 2, null);
            }
        });
    }

    public final void onCharDeleted(int start, int count) {
        try {
            Iterator<SelectedTopic> it = this.selectedTopicList.iterator();
            while (it.hasNext()) {
                SelectedTopic next = it.next();
                Triple<Integer, Integer, Integer> indexTriple = next.getIndexTriple();
                int iIntValue = indexTriple.getFirst().intValue();
                if (start <= indexTriple.getSecond().intValue() && iIntValue <= start) {
                    EditText editText = this.etGoodsContent;
                    if (editText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
                        editText = null;
                    }
                    Editable text = editText.getText();
                    if ((indexTriple.getSecond().intValue() - indexTriple.getFirst().intValue()) + 1 != indexTriple.getThird().intValue()) {
                        next.setIndexTriple(new Triple<>(indexTriple.getFirst(), Integer.valueOf(indexTriple.getSecond().intValue() - count), indexTriple.getThird()));
                    } else {
                        it.remove();
                        for (SelectedTopic selectedTopic : this.selectedTopicList) {
                            Triple<Integer, Integer, Integer> indexTriple2 = selectedTopic.getIndexTriple();
                            if (start < indexTriple2.getFirst().intValue()) {
                                selectedTopic.setIndexTriple(new Triple<>(Integer.valueOf(indexTriple2.getFirst().intValue() - count), Integer.valueOf(indexTriple2.getSecond().intValue() - count), indexTriple2.getThird()));
                            }
                        }
                        text.delete(indexTriple.getFirst().intValue(), Math.min(indexTriple.getSecond().intValue(), text.length()));
                        return;
                    }
                } else if (start < indexTriple.getFirst().intValue()) {
                    next.setIndexTriple(new Triple<>(Integer.valueOf(indexTriple.getFirst().intValue() - count), Integer.valueOf(indexTriple.getSecond().intValue() - count), indexTriple.getThird()));
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void onCharAdded(int start, int count) {
        List<SelectedTopic> topicList;
        try {
            List<SelectedTopic> list = this.selectedTopicList;
            ArrayList<Triple> arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((SelectedTopic) it.next()).getIndexTriple());
            }
            boolean z = false;
            for (Triple triple : arrayList) {
                int iIntValue = ((Number) triple.getFirst()).intValue() + 1;
                if (start <= ((Number) triple.getSecond()).intValue() && iIntValue <= start) {
                    z = true;
                }
            }
            if (z) {
                EditText editText = this.etGoodsContent;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
                    editText = null;
                }
                Editable text = editText.getText();
                int i = 0;
                for (Object obj : this.selectedTopicList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Triple<Integer, Integer, Integer> indexTriple = ((SelectedTopic) obj).getIndexTriple();
                    if (start > indexTriple.getFirst().intValue() && start <= indexTriple.getSecond().intValue()) {
                        this.selectedTopicList.get(i).setIndexTriple(new Triple<>(indexTriple.getFirst(), Integer.valueOf(indexTriple.getSecond().intValue() + count), indexTriple.getThird()));
                        text.delete(start, start + count);
                    }
                    i = i2;
                }
            } else {
                int i3 = 0;
                for (Object obj2 : this.selectedTopicList) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Triple<Integer, Integer, Integer> indexTriple2 = ((SelectedTopic) obj2).getIndexTriple();
                    if (start <= indexTriple2.getFirst().intValue()) {
                        this.selectedTopicList.get(i3).setIndexTriple(new Triple<>(Integer.valueOf(indexTriple2.getFirst().intValue() + count), Integer.valueOf(indexTriple2.getSecond().intValue() + count), indexTriple2.getThird()));
                    }
                    i3 = i4;
                }
            }
            if (this.needToFillTopic) {
                TradePostDraft tradePostDraft = this.draft;
                if (tradePostDraft != null && (topicList = tradePostDraft.getTopicList()) != null) {
                    this.selectedTopicList.addAll(topicList);
                }
                this.needToFillTopic = false;
            }
        } catch (Exception unused) {
        }
    }

    private final void registerListeners() {
        LinearLayout linearLayout = this.llSameSchool;
        EditText editText = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llSameSchool");
            linearLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(linearLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity.registerListeners.1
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
                CheckBox checkBox = SecondHandTradePostActivity.this.cbSameSchool;
                CheckBox checkBox2 = null;
                if (checkBox == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cbSameSchool");
                    checkBox = null;
                }
                CheckBox checkBox3 = SecondHandTradePostActivity.this.cbSameSchool;
                if (checkBox3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cbSameSchool");
                } else {
                    checkBox2 = checkBox3;
                }
                checkBox.setChecked(!checkBox2.isChecked());
            }
        });
        FrameLayout frameLayout = this.flTopic;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flTopic");
            frameLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity.registerListeners.2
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
                SecondHandTradePostActivity.this.onParticipateTopicClick();
            }
        });
        PublishPostButton publishPostButton = this.btnPublish;
        if (publishPostButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPublish");
            publishPostButton = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(publishPostButton, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity.registerListeners.3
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
                EditText editText2 = SecondHandTradePostActivity.this.etGoodsTitle;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etGoodsTitle");
                    editText2 = null;
                }
                Editable text = editText2.getText();
                if (text != null && !StringsKt__StringsJVMKt.isBlank(text)) {
                    EditText editText3 = SecondHandTradePostActivity.this.etGoodsContent;
                    if (editText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
                        editText3 = null;
                    }
                    Editable text2 = editText3.getText();
                    if (text2 != null && !StringsKt__StringsJVMKt.isBlank(text2)) {
                        if (SecondHandTradePostActivity.this.selectedFileSize != 0) {
                            if (SecondHandTradePostActivity.this.selectedFileSize > 0) {
                                EditText editText4 = SecondHandTradePostActivity.this.etFlowerNum;
                                if (editText4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("etFlowerNum");
                                    editText4 = null;
                                }
                                Editable text3 = editText4.getText();
                                if (text3 == null || StringsKt__StringsJVMKt.isBlank(text3)) {
                                    ToastUtils.showToast$default(Resource.getString(R$string.second_hand_input_flower_tip), 0, 2, null);
                                    return;
                                }
                            }
                            SecondHandTradePostActivity.this.onPublishClick();
                            return;
                        }
                        ToastUtils.showToast$default(Resource.getString(R$string.second_hand_upload_file_tip), 0, 2, null);
                        return;
                    }
                    ToastUtils.showToast$default(Resource.getString(R$string.second_hand_input_content_tip), 0, 2, null);
                    return;
                }
                ToastUtils.showToast$default(Resource.getString(R$string.second_hand_input_goods_tip), 0, 2, null);
            }
        });
        EditText editText2 = this.etGoodsTitle;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsTitle");
            editText2 = null;
        }
        editText2.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity.registerListeners.4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                SecondHandTradePostActivity.this.enablePublishButton();
            }
        });
        EditText editText3 = this.etGoodsContent;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
            editText3 = null;
        }
        editText3.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity.registerListeners.5
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
                EditText editText4 = SecondHandTradePostActivity.this.etGoodsContent;
                EditText editText5 = null;
                if (editText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
                    editText4 = null;
                }
                Editable text = editText4.getText();
                String string = text.toString();
                if (string.length() > 0 && PostUtils.INSTANCE.isHashTag(string.charAt(string.length() - 1))) {
                    SecondHandTradePostActivity.this.onParticipateTopicClick();
                }
                if (before > 0 && count == 0) {
                    SecondHandTradePostActivity.this.onCharDeleted(start, before);
                }
                if (before == 0 && count > 0) {
                    SecondHandTradePostActivity.this.onCharAdded(start, count);
                }
                if (text.length() > 500) {
                    int selectionEnd = Selection.getSelectionEnd(text);
                    String strSubstring = string.substring(0, 500);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    EditText editText6 = SecondHandTradePostActivity.this.etGoodsContent;
                    if (editText6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
                        editText6 = null;
                    }
                    editText6.setText(strSubstring);
                    EditText editText7 = SecondHandTradePostActivity.this.etGoodsContent;
                    if (editText7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
                    } else {
                        editText5 = editText7;
                    }
                    Editable text2 = editText5.getText();
                    if (selectionEnd > text2.length()) {
                        selectionEnd = text2.length();
                    }
                    Selection.setSelection(text2, selectionEnd);
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                SecondHandTradePostActivity.this.enablePublishButton();
            }
        });
        EditText editText4 = this.etFlowerNum;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etFlowerNum");
            editText4 = null;
        }
        editText4.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity.registerListeners.6
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(String.valueOf(s));
                if (intOrNull != null && intOrNull.intValue() > 100) {
                    EditText editText5 = null;
                    ToastUtils.showToast$default(Resource.getString(R$string.second_hand_exceed_flower), 0, 2, null);
                    EditText editText6 = SecondHandTradePostActivity.this.etFlowerNum;
                    if (editText6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etFlowerNum");
                    } else {
                        editText5 = editText6;
                    }
                    editText5.setText(SecondHandTradePostActivity.this.numberRangeInputFilter.correctValue(String.valueOf(s)));
                }
                SecondHandTradePostActivity.this.enablePublishButton();
            }
        });
        FrameLayout frameLayout2 = this.flEmoji;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flEmoji");
            frameLayout2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(frameLayout2, new Function0<Unit>() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity.registerListeners.7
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
                SecondHandTradePostActivity.this.switchExpressionBoard();
            }
        });
        EditText editText5 = this.etGoodsTitle;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsTitle");
            editText5 = null;
        }
        editText5.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity.registerListeners.8
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(@Nullable View v, boolean hasFocus) {
                ExpressionBoard expressionBoard = SecondHandTradePostActivity.this.expressionBoard;
                FrameLayout frameLayout3 = null;
                if (expressionBoard == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
                    expressionBoard = null;
                }
                if (expressionBoard.isShowingBoard()) {
                    SecondHandTradePostActivity.this.hideExpressionBoard();
                }
                ImageView imageView = SecondHandTradePostActivity.this.ivTopic;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivTopic");
                    imageView = null;
                }
                imageView.setEnabled(!hasFocus);
                FrameLayout frameLayout4 = SecondHandTradePostActivity.this.flTopic;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flTopic");
                } else {
                    frameLayout3 = frameLayout4;
                }
                frameLayout3.setEnabled(!hasFocus);
            }
        });
        EditText editText6 = this.etFlowerNum;
        if (editText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etFlowerNum");
        } else {
            editText = editText6;
        }
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity.registerListeners.9
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(@Nullable View v, boolean hasFocus) {
                ImageView imageView = SecondHandTradePostActivity.this.ivEmoji;
                ImageView imageView2 = null;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
                    imageView = null;
                }
                imageView.setEnabled(!hasFocus);
                FrameLayout frameLayout3 = SecondHandTradePostActivity.this.flEmoji;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flEmoji");
                    frameLayout3 = null;
                }
                frameLayout3.setEnabled(!hasFocus);
                ImageView imageView3 = SecondHandTradePostActivity.this.ivTopic;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivTopic");
                    imageView3 = null;
                }
                imageView3.setEnabled(!hasFocus);
                FrameLayout frameLayout4 = SecondHandTradePostActivity.this.flTopic;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flTopic");
                    frameLayout4 = null;
                }
                frameLayout4.setEnabled(!hasFocus);
                ImageView imageView4 = SecondHandTradePostActivity.this.ivEmoji;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
                    imageView4 = null;
                }
                ImageView imageView5 = SecondHandTradePostActivity.this.ivEmoji;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
                } else {
                    imageView2 = imageView5;
                }
                imageView4.setImageResource(imageView2.isEnabled() ? R$drawable.ic_emoji_small : R$drawable.ic_emoji_small_disabled);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void switchExpressionBoard() {
        SoftKeyBoardHelper softKeyBoardHelper;
        ExpressionBoard expressionBoard = this.expressionBoard;
        if (expressionBoard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
            expressionBoard = null;
        }
        if (expressionBoard.isShowingBoard()) {
            lockView();
            hideExpressionBoard();
            EditText editTextFindFocusedEditText = findFocusedEditText();
            if (editTextFindFocusedEditText != null && (softKeyBoardHelper = this.keyboardHelper) != null) {
                softKeyBoardHelper.showKeyboard(editTextFindFocusedEditText);
            }
            unlockView();
            return;
        }
        SoftKeyBoardHelper softKeyBoardHelper2 = this.keyboardHelper;
        if (softKeyBoardHelper2 != null && softKeyBoardHelper2.getIsKeyBoardShow()) {
            lockView();
            showExpressionBoard$default(this, false, 1, null);
            unlockView();
            return;
        }
        showExpressionBoard(true);
    }

    public final void lockView() {
        NestedScrollView nestedScrollView = this.scrollView;
        NestedScrollView nestedScrollView2 = null;
        if (nestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            nestedScrollView = null;
        }
        ViewGroup.LayoutParams layoutParams = nestedScrollView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        NestedScrollView nestedScrollView3 = this.scrollView;
        if (nestedScrollView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            nestedScrollView3 = null;
        }
        layoutParams2.height = nestedScrollView3.getHeight();
        layoutParams2.weight = 0.0f;
        NestedScrollView nestedScrollView4 = this.scrollView;
        if (nestedScrollView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
        } else {
            nestedScrollView2 = nestedScrollView4;
        }
        nestedScrollView2.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$unlockView$1 */
    /* JADX INFO: compiled from: SecondHandTradePostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.SecondHandTradePostActivity$unlockView$1", m86453f = "SecondHandTradePostActivity.kt", m86454i = {0}, m86455l = {709}, m86456m = "invokeSuspend", m86457n = {RemoteMessageConst.MessageBody.PARAM}, m86458s = {"L$0"})
    public static final class C218741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C218741(Continuation<? super C218741> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SecondHandTradePostActivity.this.new C218741(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            LinearLayout.LayoutParams layoutParams;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            NestedScrollView nestedScrollView = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NestedScrollView nestedScrollView2 = SecondHandTradePostActivity.this.scrollView;
                if (nestedScrollView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                    nestedScrollView2 = null;
                }
                ViewGroup.LayoutParams layoutParams2 = nestedScrollView2.getLayoutParams();
                LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
                if (layoutParams3 == null) {
                    return Unit.INSTANCE;
                }
                this.L$0 = layoutParams3;
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                layoutParams = layoutParams3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                layoutParams = (LinearLayout.LayoutParams) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            layoutParams.weight = 1.0f;
            NestedScrollView nestedScrollView3 = SecondHandTradePostActivity.this.scrollView;
            if (nestedScrollView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            } else {
                nestedScrollView = nestedScrollView3;
            }
            nestedScrollView.setLayoutParams(layoutParams);
            return Unit.INSTANCE;
        }
    }

    public final void unlockView() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C218741(null), 2, (Object) null);
    }

    public static /* synthetic */ void showExpressionBoard$default(SecondHandTradePostActivity secondHandTradePostActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        secondHandTradePostActivity.showExpressionBoard(z);
    }

    private final void showExpressionBoard(boolean anim) {
        Logger.viewClick$default(Logger.INSTANCE, "Page_post_exact", BlockEnum.POST_EMOJI_BUTTON.getBlock(), null, 4, null);
        SoftKeyBoardHelper softKeyBoardHelper = this.keyboardHelper;
        if (softKeyBoardHelper != null) {
            EditText editText = this.etGoodsContent;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
                editText = null;
            }
            softKeyBoardHelper.hideKeyboard(editText.getWindowToken());
        }
        ImageView imageView = this.ivEmoji;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
            imageView = null;
        }
        imageView.setImageResource(R$drawable.ic_keyboard_small);
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C218721(anim, this, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$showExpressionBoard$1 */
    /* JADX INFO: compiled from: SecondHandTradePostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.SecondHandTradePostActivity$showExpressionBoard$1", m86453f = "SecondHandTradePostActivity.kt", m86454i = {}, m86455l = {LoginConstant.RESULT_WINDWANE_CLOSEW}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C218721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $anim;
        int label;
        final /* synthetic */ SecondHandTradePostActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218721(boolean z, SecondHandTradePostActivity secondHandTradePostActivity, Continuation<? super C218721> continuation) {
            super(2, continuation);
            this.$anim = z;
            this.this$0 = secondHandTradePostActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C218721(this.$anim, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218721) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ExpressionBoard expressionBoard = null;
            if (this.$anim) {
                ExpressionBoard expressionBoard2 = this.this$0.expressionBoard;
                if (expressionBoard2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
                } else {
                    expressionBoard = expressionBoard2;
                }
                expressionBoard.animateShow();
            } else {
                ExpressionBoard expressionBoard3 = this.this$0.expressionBoard;
                if (expressionBoard3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
                } else {
                    expressionBoard = expressionBoard3;
                }
                expressionBoard.show();
            }
            return Unit.INSTANCE;
        }
    }

    public final void hideExpressionBoard() {
        ImageView imageView = this.ivEmoji;
        ExpressionBoard expressionBoard = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
            imageView = null;
        }
        ImageView imageView2 = this.ivEmoji;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivEmoji");
            imageView2 = null;
        }
        imageView.setImageResource(!imageView2.isEnabled() ? R$drawable.ic_emoji_small_disabled : R$drawable.ic_emoji_small);
        ExpressionBoard expressionBoard2 = this.expressionBoard;
        if (expressionBoard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expressionBoard");
        } else {
            expressionBoard = expressionBoard2;
        }
        expressionBoard.hide();
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$onPublishClick$1 */
    /* JADX INFO: compiled from: SecondHandTradePostActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.ui.SecondHandTradePostActivity$onPublishClick$1", m86453f = "SecondHandTradePostActivity.kt", m86454i = {0, 0}, m86455l = {758}, m86456m = "invokeSuspend", m86457n = {"customPostRequest", "goodsTitle"}, m86458s = {"L$0", "L$1"})
    public static final class C218601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        public C218601(Continuation<? super C218601> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return SecondHandTradePostActivity.this.new C218601(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C218601) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objCompressFile;
            String str;
            CustomPostRequest customPostRequest;
            String absolutePath;
            PostPaidContent postPaidContent;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EditText editText = SecondHandTradePostActivity.this.etGoodsContent;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
                    editText = null;
                }
                String string = editText.getText().toString();
                PostUtils postUtils = PostUtils.INSTANCE;
                List<SelectedTopic> listHandleLineBreakAndSpace = postUtils.handleLineBreakAndSpace(string, SecondHandTradePostActivity.this.selectedTopicList);
                String strRemoveLineBreakAndSpace = StringExtensionsKt.removeLineBreakAndSpace(string);
                String campusId = SchoolUtils.INSTANCE.getCampusId();
                Long longOrNull = campusId != null ? StringsKt__StringNumberConversionsKt.toLongOrNull(campusId) : null;
                CheckBox checkBox = SecondHandTradePostActivity.this.cbSameSchool;
                if (checkBox == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cbSameSchool");
                    checkBox = null;
                }
                CustomPostRequest customPostRequest2 = new CustomPostRequest(0, 9L, null, null, null, strRemoveLineBreakAndSpace, null, longOrNull, JSON.toJSONString(postUtils.transformTopicRequest(listHandleLineBreakAndSpace)), Boxing.boxBoolean(checkBox.isChecked()), null, null, null, null, null, Boxing.boxBoolean(false), null, 65537, null);
                EditText editText2 = SecondHandTradePostActivity.this.etGoodsTitle;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etGoodsTitle");
                    editText2 = null;
                }
                String string2 = editText2.getText().toString();
                CompressFileUtils compressFileUtils = CompressFileUtils.INSTANCE;
                SecondHandTradePostActivity secondHandTradePostActivity = SecondHandTradePostActivity.this;
                PostFileAdapter postFileAdapter = secondHandTradePostActivity.fileAdapter;
                List<String> data = postFileAdapter != null ? postFileAdapter.getData() : null;
                this.L$0 = customPostRequest2;
                this.L$1 = string2;
                this.label = 1;
                objCompressFile = compressFileUtils.compressFile(secondHandTradePostActivity, data, string2 + ".zip", this);
                if (objCompressFile == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = string2;
                customPostRequest = customPostRequest2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$1;
                customPostRequest = (CustomPostRequest) this.L$0;
                ResultKt.throwOnFailure(obj);
                objCompressFile = obj;
            }
            if (((Boolean) objCompressFile).booleanValue()) {
                absolutePath = new File(SecondHandTradePostActivity.this.getExternalCacheDir(), str + ".zip").getAbsolutePath();
            } else {
                absolutePath = null;
            }
            if (absolutePath == null || StringsKt__StringsJVMKt.isBlank(absolutePath)) {
                postPaidContent = null;
            } else {
                EditText editText3 = SecondHandTradePostActivity.this.etFlowerNum;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etFlowerNum");
                    editText3 = null;
                }
                postPaidContent = new PostPaidContent(str, editText3.getText().toString(), new ArrayList());
            }
            CustomPostLocalRequest customPostLocalRequest = new CustomPostLocalRequest(customPostRequest, postPaidContent, absolutePath);
            SelectPicAdapter selectPicAdapter = SecondHandTradePostActivity.this.picAdapter;
            customPostLocalRequest.setMediaFiles(selectPicAdapter != null ? selectPicAdapter.getData() : null);
            AsyncPublishHelper.INSTANCE.publishPost(PublishType.SECOND_HAND_TRADE, customPostLocalRequest);
            DraftManager.INSTANCE.cleanDraft();
            SecondHandTradePostActivity.this.finish();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPublishClick() {
        Logger.viewClick$default(Logger.INSTANCE, "page_post_make_money", BlockEnum.COMMUNITY_POST_BUTTON.getBlock(), null, 4, null);
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C218601(null), 3, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void enablePublishButton() {
        PublishPostButton publishPostButton = this.btnPublish;
        EditText editText = null;
        if (publishPostButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPublish");
            publishPostButton = null;
        }
        EditText editText2 = this.etGoodsTitle;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsTitle");
            editText2 = null;
        }
        Intrinsics.checkNotNullExpressionValue(editText2.getText(), "getText(...)");
        boolean z = true;
        if (!StringsKt__StringsJVMKt.isBlank(r2)) {
            EditText editText3 = this.etGoodsContent;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
                editText3 = null;
            }
            if (editText3.getText().length() >= 5 && this.selectedFileSize > 0) {
                EditText editText4 = this.etFlowerNum;
                if (editText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etFlowerNum");
                } else {
                    editText = editText4;
                }
                Intrinsics.checkNotNullExpressionValue(editText.getText(), "getText(...)");
                if (!(!StringsKt__StringsJVMKt.isBlank(r1))) {
                }
            }
        } else {
            z = false;
        }
        publishPostButton.setEnable(z);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_second_hand_trade;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_post_make_money";
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
        hideExpressionBoard();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        SelectPicAdapter selectPicAdapter;
        PostFileAdapter postFileAdapter;
        List<String> data;
        List<MediaFile> data2;
        EditText editText = this.etGoodsTitle;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etGoodsTitle");
            editText = null;
        }
        Intrinsics.checkNotNullExpressionValue(editText.getText(), "getText(...)");
        if (!(!StringsKt__StringsJVMKt.isBlank(r0))) {
            EditText editText3 = this.etGoodsContent;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
            } else {
                editText2 = editText3;
            }
            Intrinsics.checkNotNullExpressionValue(editText2.getText(), "getText(...)");
            if (!(!StringsKt__StringsJVMKt.isBlank(r0)) && (((selectPicAdapter = this.picAdapter) == null || (data2 = selectPicAdapter.getData()) == null || !(!data2.isEmpty())) && ((postFileAdapter = this.fileAdapter) == null || (data = postFileAdapter.getData()) == null || !(!data.isEmpty())))) {
                DraftManager.INSTANCE.cleanDraft();
                super.onBackPressed();
                return;
            }
        }
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.second_hand_draft_title), Resource.getString(R$string.second_hand_draft_content), Resource.getString(R$string.second_hand_keep), Resource.getString(R$string.second_hand_not_keep));
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$onBackPressed$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    DraftManager draftManager = DraftManager.INSTANCE;
                    EditText editText4 = this.this$0.etGoodsTitle;
                    CheckBox checkBox = null;
                    if (editText4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etGoodsTitle");
                        editText4 = null;
                    }
                    String string = editText4.getText().toString();
                    EditText editText5 = this.this$0.etGoodsContent;
                    if (editText5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etGoodsContent");
                        editText5 = null;
                    }
                    String string2 = editText5.getText().toString();
                    List list = this.this$0.selectedTopicList;
                    SelectPicAdapter selectPicAdapter2 = this.this$0.picAdapter;
                    List<MediaFile> data3 = selectPicAdapter2 != null ? selectPicAdapter2.getData() : null;
                    PostFileAdapter postFileAdapter2 = this.this$0.fileAdapter;
                    List<String> data4 = postFileAdapter2 != null ? postFileAdapter2.getData() : null;
                    EditText editText6 = this.this$0.etFlowerNum;
                    if (editText6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etFlowerNum");
                        editText6 = null;
                    }
                    String string3 = editText6.getText().toString();
                    CheckBox checkBox2 = this.this$0.cbSameSchool;
                    if (checkBox2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cbSameSchool");
                    } else {
                        checkBox = checkBox2;
                    }
                    draftManager.keepDraft(new TradePostDraft(string, string2, list, data3, data4, string3, Boolean.valueOf(checkBox.isChecked())));
                } else {
                    DraftManager.INSTANCE.cleanDraft();
                }
                super/*androidx.activity.ComponentActivity*/.onBackPressed();
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, "draft_dialog");
    }
}
