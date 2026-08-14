package com.tmall.campus.assistant.base.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.motion.widget.Key;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.amap.api.services.core.AMapException;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.luck.picture.lib.entity.LocalMedia;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.asr.nui.CampusASRResult;
import com.tmall.campus.assistant.R$drawable;
import com.tmall.campus.assistant.R$id;
import com.tmall.campus.assistant.R$layout;
import com.tmall.campus.assistant.chat.bean.ChatMessage;
import com.tmall.campus.fileuploader.FileUploader;
import com.tmall.campus.fileuploader.OssResult;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.VibratorUtil;
import com.tmall.campus.photoselector.PhotoPreviewUtil;
import com.tmall.campus.photoselector.PhotoSelector;
import com.tmall.campus.utils.ToastUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChatSendPanelView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0090\u0001B.\b\u0007\u0012\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001\u0012\f\b\u0002\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001\u0012\t\b\u0002\u0010\u008d\u0001\u001a\u00020 ¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J'\u0010#\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0002H\u0002¢\u0006\u0004\b)\u0010\u0004J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0002H\u0002¢\u0006\u0004\b-\u0010\u0004J\u000f\u0010.\u001a\u00020\u0002H\u0002¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0002H\u0002¢\u0006\u0004\b/\u0010\u0004J\r\u00100\u001a\u00020\u0019¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0002¢\u0006\u0004\b2\u0010\u0004J\r\u00103\u001a\u00020\u0002¢\u0006\u0004\b3\u0010\u0004J\r\u00104\u001a\u00020\u0002¢\u0006\u0004\b4\u0010\u0004J\r\u00105\u001a\u00020\u001b¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0002¢\u0006\u0004\b7\u0010\u0004J\r\u00108\u001a\u00020\u0002¢\u0006\u0004\b8\u0010\u0004J\r\u00109\u001a\u00020\u0002¢\u0006\u0004\b9\u0010\u0004J\u000f\u0010:\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b:\u00101J\r\u0010;\u001a\u00020\u001b¢\u0006\u0004\b;\u00106J\r\u0010<\u001a\u00020\u0002¢\u0006\u0004\b<\u0010\u0004J\r\u0010=\u001a\u00020\u0002¢\u0006\u0004\b=\u0010\u0004J\u0015\u0010@\u001a\u00020\u001b2\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0002¢\u0006\u0004\bB\u0010\u0004J\r\u0010C\u001a\u00020\u0002¢\u0006\u0004\bC\u0010\u0004J\u000f\u0010D\u001a\u00020\u0002H\u0014¢\u0006\u0004\bD\u0010\u0004J\r\u0010E\u001a\u00020\u0002¢\u0006\u0004\bE\u0010\u0004R\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010NR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010RR\u0016\u0010T\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010KR\u0016\u0010U\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010KR\u0016\u0010V\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010NR\u0016\u0010W\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010HR\u0016\u0010X\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bX\u0010NR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\\\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010NR\u0016\u0010_\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010KR\u0016\u0010`\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010KR\u0016\u0010a\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010NR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010KR\u0016\u0010g\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010i\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010NR\u0016\u0010j\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010KR\u0018\u0010l\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u00105\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010nR\u0016\u0010o\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010nR\u0016\u0010p\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010s\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010rR\u0016\u0010t\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010v\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010uR\u0016\u0010x\u001a\u00020w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR2\u0010|\u001a\u0010\u0012\u0004\u0012\u00020{\u0012\u0004\u0012\u00020\u0002\u0018\u00010z8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R2\u0010\u0083\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0082\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u0091\u0001"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/ChatSendPanelView;", "Landroid/widget/LinearLayout;", "", "initView", "()V", "initAttachmentSelector", "setupListeners", "showVoiceRecordView", "hideVoiceRecord", "switchInputMode", "updateModeUI", "toggleAttachmentSelector", "showAttachmentSelector", "hideAttachmentSelector", "switchToExpandedMode", "switchToCompactMode", "handleSendAction", "updateSendButtonVisibility", "openCamera", "openGallery", "Lcom/luck/picture/lib/entity/LocalMedia;", "localMedia", "handleImageSelection", "(Lcom/luck/picture/lib/entity/LocalMedia;)V", "setupImagePreviewListeners", "", "imagePath", "", "showSelectedImage", "(Ljava/lang/String;)Z", "removeSelectedImage", "setupVoiceRecordListeners", "", "imageWidth", "imageHeight", "startImageUpload", "(Ljava/lang/String;II)V", "Lcom/tmall/campus/fileuploader/OssResult;", "result", "handleUploadResult", "(Lcom/tmall/campus/fileuploader/OssResult;)Z", "updateUploadStatusUI", "Landroidx/lifecycle/LifecycleCoroutineScope;", "getOwnerLifecycleScope", "()Landroidx/lifecycle/LifecycleCoroutineScope;", "setupTouchInterception", "ensureInitialState", "setDefaultHints", "getInputText", "()Ljava/lang/String;", "clearInput", "clearAllContent", "switchToVoiceMode", "isTextMode", "()Z", "hideAttachmentSelectorIfVisible", "hideKeyboard", "clearInputFocus", "getSelectedImagePath", "hasSelectedImage", "startVoiceRecord", "stopExternalVoiceRecording", "Landroid/view/MotionEvent;", "moveEvent", "dispatchTouchEventToRecordView", "(Landroid/view/MotionEvent;)Z", "setQuickMode", "showStopLoading", "onDetachedFromWindow", "hideStopLoading", "Landroid/view/View;", "contentView", "Landroid/view/View;", "Landroid/widget/ImageView;", "ivModeSwitch", "Landroid/widget/ImageView;", "Landroid/widget/FrameLayout;", "flTextInputContainer", "Landroid/widget/FrameLayout;", "flVoiceInputContainer", "Landroid/widget/TextView;", "tvMessageInput", "Landroid/widget/TextView;", "tvVoiceInput", "ivAttachment", "ivSend", "flAttachmentContainer", "attachmentSelectorView", "flExpandedInputContainer", "Landroid/widget/EditText;", "etExpandedInput", "Landroid/widget/EditText;", "llMainPanel", "Landroid/widget/LinearLayout;", "flImagePreviewContainer", "ivSelectedImage", "ivDeleteImage", "flUploadStatusOverlay", "Landroid/widget/ProgressBar;", "pbUploadProgress", "Landroid/widget/ProgressBar;", "ivUploadFailed", "Lcom/tmall/campus/assistant/base/view/VoiceRecordView;", "voiceRecordView", "Lcom/tmall/campus/assistant/base/view/VoiceRecordView;", "flStop", "ivStroke", "Landroid/animation/ObjectAnimator;", "strokeRotateAnimator", "Landroid/animation/ObjectAnimator;", "Z", "isAttachmentSelectorVisible", "isKeyboardExpanded", "selectedImagePath", "Ljava/lang/String;", "uploadedImageOssKey", "selectedImageWidth", "I", "selectedImageHeight", "Lcom/tmall/campus/assistant/base/view/ChatSendPanelView$ImageUploadStatus;", "imageUploadStatus", "Lcom/tmall/campus/assistant/base/view/ChatSendPanelView$ImageUploadStatus;", "Lkotlin/Function1;", "Lcom/tmall/campus/assistant/chat/bean/ChatMessage;", "onSendListener", "Lkotlin/jvm/functions/Function1;", "getOnSendListener", "()Lkotlin/jvm/functions/Function1;", "setOnSendListener", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "onStopClickListener", "Lkotlin/jvm/functions/Function0;", "getOnStopClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnStopClickListener", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ImageUploadStatus", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ChatSendPanelView extends LinearLayout {
    public View attachmentSelectorView;
    public View contentView;
    public EditText etExpandedInput;
    public FrameLayout flAttachmentContainer;
    public FrameLayout flExpandedInputContainer;
    public FrameLayout flImagePreviewContainer;
    public FrameLayout flStop;
    public FrameLayout flTextInputContainer;
    public FrameLayout flUploadStatusOverlay;
    public FrameLayout flVoiceInputContainer;

    @NotNull
    public ImageUploadStatus imageUploadStatus;
    public boolean isAttachmentSelectorVisible;
    public boolean isKeyboardExpanded;
    public boolean isTextMode;
    public ImageView ivAttachment;
    public ImageView ivDeleteImage;
    public ImageView ivModeSwitch;
    public ImageView ivSelectedImage;
    public ImageView ivSend;
    public ImageView ivStroke;
    public ImageView ivUploadFailed;
    public LinearLayout llMainPanel;

    @Nullable
    public Function1<? super ChatMessage, Unit> onSendListener;

    @Nullable
    public Function0<Unit> onStopClickListener;
    public ProgressBar pbUploadProgress;
    public int selectedImageHeight;

    @Nullable
    public String selectedImagePath;
    public int selectedImageWidth;

    @Nullable
    public ObjectAnimator strokeRotateAnimator;
    public TextView tvMessageInput;
    public TextView tvVoiceInput;

    @Nullable
    public String uploadedImageOssKey;
    public VoiceRecordView voiceRecordView;

    /* JADX INFO: compiled from: ChatSendPanelView.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageUploadStatus.values().length];
            try {
                iArr[ImageUploadStatus.UPLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageUploadStatus.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageUploadStatus.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageUploadStatus.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChatSendPanelView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChatSendPanelView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupTouchInterception$lambda$18(View view) {
    }

    public /* synthetic */ ChatSendPanelView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChatSendPanelView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isTextMode = true;
        this.imageUploadStatus = ImageUploadStatus.NONE;
        initView();
        setupListeners();
        setupTouchInterception();
        ensureInitialState();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ChatSendPanelView.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/assistant/base/view/ChatSendPanelView$ImageUploadStatus;", "", "(Ljava/lang/String;I)V", "NONE", "UPLOADING", "SUCCESS", "FAILED", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class ImageUploadStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ImageUploadStatus[] $VALUES;
        public static final ImageUploadStatus NONE = new ImageUploadStatus("NONE", 0);
        public static final ImageUploadStatus UPLOADING = new ImageUploadStatus("UPLOADING", 1);
        public static final ImageUploadStatus SUCCESS = new ImageUploadStatus("SUCCESS", 2);
        public static final ImageUploadStatus FAILED = new ImageUploadStatus("FAILED", 3);

        private static final /* synthetic */ ImageUploadStatus[] $values() {
            return new ImageUploadStatus[]{NONE, UPLOADING, SUCCESS, FAILED};
        }

        @NotNull
        public static EnumEntries<ImageUploadStatus> getEntries() {
            return $ENTRIES;
        }

        public static ImageUploadStatus valueOf(String str) {
            return (ImageUploadStatus) Enum.valueOf(ImageUploadStatus.class, str);
        }

        public static ImageUploadStatus[] values() {
            return (ImageUploadStatus[]) $VALUES.clone();
        }

        private ImageUploadStatus(String str, int i) {
        }

        static {
            ImageUploadStatus[] imageUploadStatusArr$values = $values();
            $VALUES = imageUploadStatusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(imageUploadStatusArr$values);
        }
    }

    @Nullable
    public final Function1<ChatMessage, Unit> getOnSendListener() {
        return this.onSendListener;
    }

    public final void setOnSendListener(@Nullable Function1<? super ChatMessage, Unit> function1) {
        this.onSendListener = function1;
    }

    @Nullable
    public final Function0<Unit> getOnStopClickListener() {
        return this.onStopClickListener;
    }

    public final void setOnStopClickListener(@Nullable Function0<Unit> function0) {
        this.onStopClickListener = function0;
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(R$layout.view_chat_send_panel, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.ll_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.contentView = viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.iv_mode_switch);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivModeSwitch = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.fl_text_input_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.flTextInputContainer = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.fl_voice_input_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.flVoiceInputContainer = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_message_input);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvMessageInput = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.tv_voice_input);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvVoiceInput = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.iv_attachment);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.ivAttachment = (ImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.iv_send);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivSend = (ImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.fl_attachment_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.flAttachmentContainer = (FrameLayout) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.fl_expanded_input_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.flExpandedInputContainer = (FrameLayout) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.et_expanded_input);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.etExpandedInput = (EditText) viewFindViewById11;
        View viewFindViewById12 = findViewById(R$id.ll_main_panel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.llMainPanel = (LinearLayout) viewFindViewById12;
        View viewFindViewById13 = findViewById(R$id.fl_image_preview_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.flImagePreviewContainer = (FrameLayout) viewFindViewById13;
        View viewFindViewById14 = findViewById(R$id.iv_selected_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.ivSelectedImage = (ImageView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R$id.iv_delete_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.ivDeleteImage = (ImageView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R$id.fl_upload_status_overlay);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.flUploadStatusOverlay = (FrameLayout) viewFindViewById16;
        View viewFindViewById17 = findViewById(R$id.pb_upload_progress);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.pbUploadProgress = (ProgressBar) viewFindViewById17;
        View viewFindViewById18 = findViewById(R$id.iv_upload_failed);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.ivUploadFailed = (ImageView) viewFindViewById18;
        View viewFindViewById19 = findViewById(R$id.fl_stop);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        this.flStop = (FrameLayout) viewFindViewById19;
        View viewFindViewById20 = findViewById(R$id.iv_stroke);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        this.ivStroke = (ImageView) viewFindViewById20;
        View viewFindViewById21 = findViewById(R$id.voice_record_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        this.voiceRecordView = (VoiceRecordView) viewFindViewById21;
        setupVoiceRecordListeners();
        initAttachmentSelector();
        updateModeUI();
        updateSendButtonVisibility();
        setupImagePreviewListeners();
    }

    public final void initAttachmentSelector() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = R$layout.view_chat_send_panel_attachment;
        FrameLayout frameLayout = this.flAttachmentContainer;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flAttachmentContainer");
            frameLayout = null;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) frameLayout, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.attachmentSelectorView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attachmentSelectorView");
            viewInflate = null;
        }
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R$id.ll_camera_option);
        View view = this.attachmentSelectorView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attachmentSelectorView");
            view = null;
        }
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R$id.ll_photo_option);
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatSendPanelView.initAttachmentSelector$lambda$0(this.f$0, view2);
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatSendPanelView.initAttachmentSelector$lambda$1(this.f$0, view2);
            }
        });
        FrameLayout frameLayout3 = this.flAttachmentContainer;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flAttachmentContainer");
            frameLayout3 = null;
        }
        View view2 = this.attachmentSelectorView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attachmentSelectorView");
            view2 = null;
        }
        frameLayout3.addView(view2);
        FrameLayout frameLayout4 = this.flAttachmentContainer;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flAttachmentContainer");
        } else {
            frameLayout2 = frameLayout4;
        }
        ViewExtensionsKt.gone(frameLayout2);
    }

    public static final void initAttachmentSelector$lambda$0(ChatSendPanelView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hideAttachmentSelector();
        this$0.openCamera();
    }

    public static final void initAttachmentSelector$lambda$1(ChatSendPanelView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.hideAttachmentSelector();
        this$0.openGallery();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void setupListeners() {
        ImageView imageView = this.ivModeSwitch;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivModeSwitch");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSendPanelView.setupListeners$lambda$2(this.f$0, view);
            }
        });
        ImageView imageView2 = this.ivAttachment;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAttachment");
            imageView2 = null;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSendPanelView.setupListeners$lambda$3(this.f$0, view);
            }
        });
        ImageView imageView3 = this.ivSend;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSend");
            imageView3 = null;
        }
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSendPanelView.setupListeners$lambda$4(this.f$0, view);
            }
        });
        TextView textView2 = this.tvMessageInput;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMessageInput");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSendPanelView.setupListeners$lambda$5(this.f$0, view);
            }
        });
        FrameLayout frameLayout = this.flStop;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flStop");
            frameLayout = null;
        }
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSendPanelView.setupListeners$lambda$6(this.f$0, view);
            }
        });
        EditText editText = this.etExpandedInput;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
            editText = null;
        }
        editText.addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView.setupListeners.6
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                String string;
                if (ChatSendPanelView.this.isKeyboardExpanded) {
                    TextView textView3 = ChatSendPanelView.this.tvMessageInput;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvMessageInput");
                        textView3 = null;
                    }
                    if (s == null || (string = s.toString()) == null) {
                        string = "";
                    }
                    textView3.setText(string);
                }
                ChatSendPanelView.this.updateSendButtonVisibility();
            }
        });
        EditText editText2 = this.etExpandedInput;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
            editText2 = null;
        }
        editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda6
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                ChatSendPanelView.setupListeners$lambda$7(this.f$0, view, z);
            }
        });
        TextView textView3 = this.tvVoiceInput;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVoiceInput");
        } else {
            textView = textView3;
        }
        textView.setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ChatSendPanelView.setupListeners$lambda$8(this.f$0, view, motionEvent);
            }
        });
    }

    public static final void setupListeners$lambda$2(ChatSendPanelView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.switchInputMode();
    }

    public static final void setupListeners$lambda$3(ChatSendPanelView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.toggleAttachmentSelector();
    }

    public static final void setupListeners$lambda$4(ChatSendPanelView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.handleSendAction();
    }

    public static final void setupListeners$lambda$5(ChatSendPanelView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isTextMode) {
            this$0.switchToExpandedMode();
        }
    }

    public static final void setupListeners$lambda$6(ChatSendPanelView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.onStopClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void setupListeners$lambda$7(ChatSendPanelView this$0, View view, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z || !this$0.isKeyboardExpanded) {
            return;
        }
        this$0.switchToCompactMode();
    }

    public static final boolean setupListeners$lambda$8(ChatSendPanelView this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int action = motionEvent.getAction();
        View view2 = null;
        if (action == 0) {
            TextView textView = this$0.tvVoiceInput;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVoiceInput");
            } else {
                view2 = textView;
            }
            view2.setPressed(true);
            this$0.showVoiceRecordView();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                VoiceRecordView voiceRecordView = this$0.voiceRecordView;
                if (voiceRecordView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
                    voiceRecordView = null;
                }
                if (!voiceRecordView.getIsRecording()) {
                    return true;
                }
                VoiceRecordView voiceRecordView2 = this$0.voiceRecordView;
                if (voiceRecordView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
                } else {
                    view2 = voiceRecordView2;
                }
                view2.dispatchTouchEvent(motionEvent);
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        TextView textView2 = this$0.tvVoiceInput;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVoiceInput");
            textView2 = null;
        }
        textView2.setPressed(false);
        VoiceRecordView voiceRecordView3 = this$0.voiceRecordView;
        if (voiceRecordView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
            voiceRecordView3 = null;
        }
        if (voiceRecordView3.getIsRecording()) {
            VoiceRecordView voiceRecordView4 = this$0.voiceRecordView;
            if (voiceRecordView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
            } else {
                view2 = voiceRecordView4;
            }
            view2.dispatchTouchEvent(motionEvent);
            return true;
        }
        this$0.hideVoiceRecord();
        return true;
    }

    public final void showVoiceRecordView() {
        switchToVoiceMode();
        TextView textView = this.tvVoiceInput;
        VoiceRecordView voiceRecordView = null;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVoiceInput");
            textView = null;
        }
        textView.setPressed(true);
        VoiceRecordView voiceRecordView2 = this.voiceRecordView;
        if (voiceRecordView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
            voiceRecordView2 = null;
        }
        if (voiceRecordView2.startRecord()) {
            VibratorUtil.performVibration$default(VibratorUtil.INSTANCE, 0L, 1, null);
            View view2 = this.contentView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
            } else {
                view = view2;
            }
            ViewExtensionsKt.gone(view);
            return;
        }
        VoiceRecordView voiceRecordView3 = this.voiceRecordView;
        if (voiceRecordView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
        } else {
            voiceRecordView = voiceRecordView3;
        }
        voiceRecordView.hideRecordView();
    }

    public final void hideVoiceRecord() {
        switchToVoiceMode();
        TextView textView = this.tvVoiceInput;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVoiceInput");
            textView = null;
        }
        textView.setPressed(false);
        VoiceRecordView voiceRecordView = this.voiceRecordView;
        if (voiceRecordView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
            voiceRecordView = null;
        }
        voiceRecordView.hideRecordView();
        View view2 = this.contentView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            view = view2;
        }
        ViewExtensionsKt.visible(view);
    }

    public final void switchInputMode() {
        this.isTextMode = !this.isTextMode;
        updateModeUI();
    }

    public final void updateModeUI() {
        TextView textView = null;
        if (this.isTextMode) {
            ImageView imageView = this.ivModeSwitch;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivModeSwitch");
                imageView = null;
            }
            imageView.setImageResource(R$drawable.ic_voice);
            FrameLayout frameLayout = this.flTextInputContainer;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flTextInputContainer");
                frameLayout = null;
            }
            ViewExtensionsKt.visible(frameLayout);
            FrameLayout frameLayout2 = this.flVoiceInputContainer;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flVoiceInputContainer");
                frameLayout2 = null;
            }
            ViewExtensionsKt.gone(frameLayout2);
            if (this.isKeyboardExpanded) {
                switchToCompactMode();
            }
            FrameLayout frameLayout3 = this.flExpandedInputContainer;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flExpandedInputContainer");
                frameLayout3 = null;
            }
            ViewExtensionsKt.gone(frameLayout3);
            TextView textView2 = this.tvMessageInput;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvMessageInput");
                textView2 = null;
            }
            CharSequence hint = textView2.getHint();
            if (hint == null || hint.length() == 0) {
                TextView textView3 = this.tvMessageInput;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvMessageInput");
                    textView3 = null;
                }
                textView3.setHint("请输入消息");
                EditText editText = this.etExpandedInput;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
                } else {
                    textView = editText;
                }
                textView.setHint("请输入消息");
                return;
            }
            return;
        }
        ImageView imageView2 = this.ivModeSwitch;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivModeSwitch");
            imageView2 = null;
        }
        imageView2.setImageResource(R$drawable.ic_assist_keyboard);
        if (this.isKeyboardExpanded) {
            switchToCompactMode();
        }
        hideKeyboard();
        FrameLayout frameLayout4 = this.flTextInputContainer;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flTextInputContainer");
            frameLayout4 = null;
        }
        ViewExtensionsKt.gone(frameLayout4);
        FrameLayout frameLayout5 = this.flVoiceInputContainer;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flVoiceInputContainer");
            frameLayout5 = null;
        }
        ViewExtensionsKt.visible(frameLayout5);
        FrameLayout frameLayout6 = this.flExpandedInputContainer;
        if (frameLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flExpandedInputContainer");
            frameLayout6 = null;
        }
        ViewExtensionsKt.gone(frameLayout6);
        TextView textView4 = this.tvVoiceInput;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVoiceInput");
            textView4 = null;
        }
        CharSequence text = textView4.getText();
        if (text == null || text.length() == 0) {
            TextView textView5 = this.tvVoiceInput;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVoiceInput");
            } else {
                textView = textView5;
            }
            textView.setText("按住说话");
        }
    }

    public final void toggleAttachmentSelector() {
        if (this.isAttachmentSelectorVisible) {
            hideAttachmentSelector();
        } else {
            showAttachmentSelector();
        }
    }

    public final void showAttachmentSelector() {
        if (this.isAttachmentSelectorVisible) {
            return;
        }
        if (!getIsTextMode()) {
            this.isTextMode = true;
            updateModeUI();
        }
        this.isAttachmentSelectorVisible = true;
        FrameLayout frameLayout = this.flAttachmentContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flAttachmentContainer");
            frameLayout = null;
        }
        ViewExtensionsKt.visible(frameLayout);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda16
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ChatSendPanelView.showAttachmentSelector$lambda$9(this.f$0, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }

    public static final void showAttachmentSelector$lambda$9(ChatSendPanelView this$0, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = this$0.attachmentSelectorView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attachmentSelectorView");
            view = null;
        }
        view.setAlpha(fFloatValue);
        View view3 = this$0.attachmentSelectorView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attachmentSelectorView");
        } else {
            view2 = view3;
        }
        view2.setTranslationY((1 - fFloatValue) * 100);
    }

    public final void hideAttachmentSelector() {
        if (this.isAttachmentSelectorVisible) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda11
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ChatSendPanelView.hideAttachmentSelector$lambda$10(this.f$0, valueAnimator);
                }
            });
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView.hideAttachmentSelector.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(@NotNull Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    FrameLayout frameLayout = ChatSendPanelView.this.flAttachmentContainer;
                    if (frameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flAttachmentContainer");
                        frameLayout = null;
                    }
                    ViewExtensionsKt.gone(frameLayout);
                    ChatSendPanelView.this.isAttachmentSelectorVisible = false;
                }
            });
            valueAnimatorOfFloat.start();
        }
    }

    public static final void hideAttachmentSelector$lambda$10(ChatSendPanelView this$0, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = this$0.attachmentSelectorView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attachmentSelectorView");
            view = null;
        }
        view.setAlpha(fFloatValue);
        View view3 = this$0.attachmentSelectorView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("attachmentSelectorView");
        } else {
            view2 = view3;
        }
        view2.setTranslationY((1 - fFloatValue) * 100);
    }

    public final void switchToExpandedMode() {
        if (this.isKeyboardExpanded) {
            return;
        }
        this.isKeyboardExpanded = true;
        EditText editText = this.etExpandedInput;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
            editText = null;
        }
        TextView textView = this.tvMessageInput;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMessageInput");
            textView = null;
        }
        editText.setText(textView.getText());
        FrameLayout frameLayout = this.flExpandedInputContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flExpandedInputContainer");
            frameLayout = null;
        }
        ViewExtensionsKt.visible(frameLayout);
        FrameLayout frameLayout2 = this.flTextInputContainer;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flTextInputContainer");
            frameLayout2 = null;
        }
        ViewExtensionsKt.gone(frameLayout2);
        EditText editText3 = this.etExpandedInput;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
            editText3 = null;
        }
        editText3.requestFocus();
        EditText editText4 = this.etExpandedInput;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
            editText4 = null;
        }
        EditText editText5 = this.etExpandedInput;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
        } else {
            editText2 = editText5;
        }
        editText4.setSelection(editText2.getText().length());
        post(new Runnable() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                ChatSendPanelView.switchToExpandedMode$lambda$11(this.f$0);
            }
        });
    }

    public static final void switchToExpandedMode$lambda$11(ChatSendPanelView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Object systemService = this$0.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        EditText editText = this$0.etExpandedInput;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
            editText = null;
        }
        inputMethodManager.showSoftInput(editText, 1);
    }

    public final void switchToCompactMode() {
        if (this.isKeyboardExpanded) {
            this.isKeyboardExpanded = false;
            TextView textView = this.tvMessageInput;
            EditText editText = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvMessageInput");
                textView = null;
            }
            EditText editText2 = this.etExpandedInput;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
                editText2 = null;
            }
            textView.setText(editText2.getText().toString());
            FrameLayout frameLayout = this.flExpandedInputContainer;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flExpandedInputContainer");
                frameLayout = null;
            }
            ViewExtensionsKt.gone(frameLayout);
            FrameLayout frameLayout2 = this.flTextInputContainer;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flTextInputContainer");
                frameLayout2 = null;
            }
            ViewExtensionsKt.visible(frameLayout2);
            setTranslationY(0.0f);
            EditText editText3 = this.etExpandedInput;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
            } else {
                editText = editText3;
            }
            editText.clearFocus();
        }
    }

    @NotNull
    public final String getInputText() {
        TextView textView = null;
        EditText editText = null;
        if (this.isKeyboardExpanded) {
            EditText editText2 = this.etExpandedInput;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
            } else {
                editText = editText2;
            }
            return StringsKt__StringsKt.trim((CharSequence) editText.getText().toString()).toString();
        }
        TextView textView2 = this.tvMessageInput;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMessageInput");
        } else {
            textView = textView2;
        }
        return StringsKt__StringsKt.trim((CharSequence) textView.getText().toString()).toString();
    }

    public final void clearInput() {
        TextView textView = this.tvMessageInput;
        EditText editText = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMessageInput");
            textView = null;
        }
        textView.setText("");
        EditText editText2 = this.etExpandedInput;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
        } else {
            editText = editText2;
        }
        editText.setText("");
        updateSendButtonVisibility();
    }

    public final void clearAllContent() {
        clearInput();
        removeSelectedImage();
    }

    public final void switchToVoiceMode() {
        if (getIsTextMode()) {
            switchInputMode();
        }
    }

    /* JADX INFO: renamed from: isTextMode, reason: from getter */
    public final boolean getIsTextMode() {
        return this.isTextMode;
    }

    public final void hideAttachmentSelectorIfVisible() {
        if (this.isAttachmentSelectorVisible) {
            hideAttachmentSelector();
        }
    }

    public final void hideKeyboard() {
        EditText editText = this.etExpandedInput;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
            editText = null;
        }
        editText.clearFocus();
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        EditText editText3 = this.etExpandedInput;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
        } else {
            editText2 = editText3;
        }
        inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
    }

    public final void clearInputFocus() {
        EditText editText = this.etExpandedInput;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
            editText = null;
        }
        editText.clearFocus();
    }

    public final void handleSendAction() {
        ChatMessage chatMessageCreateTextMessage;
        String inputText = getInputText();
        boolean zHasSelectedImage = hasSelectedImage();
        ImageUploadStatus imageUploadStatus = this.imageUploadStatus;
        if (imageUploadStatus == ImageUploadStatus.UPLOADING) {
            ToastUtils.showToast$default("图片上传中，请稍候...", 0, 2, null);
            return;
        }
        if (imageUploadStatus == ImageUploadStatus.FAILED) {
            ToastUtils.showToast$default("图片上传失败，请重新选择图片", 0, 2, null);
            return;
        }
        if (zHasSelectedImage && inputText.length() > 0) {
            chatMessageCreateTextMessage = ChatMessage.INSTANCE.createTextWithImageMessage(inputText, this.selectedImagePath, this.uploadedImageOssKey, this.selectedImageWidth, this.selectedImageHeight);
        } else if (zHasSelectedImage) {
            chatMessageCreateTextMessage = ChatMessage.INSTANCE.createTextWithImageMessage("帮我分析一下这张图片", this.selectedImagePath, this.uploadedImageOssKey, this.selectedImageWidth, this.selectedImageHeight);
        } else if (inputText.length() <= 0) {
            return;
        } else {
            chatMessageCreateTextMessage = ChatMessage.INSTANCE.createTextMessage(inputText);
        }
        Function1<? super ChatMessage, Unit> function1 = this.onSendListener;
        if (function1 != null) {
            function1.invoke(chatMessageCreateTextMessage);
        }
        clearAllContent();
        hideKeyboard();
        if (this.isKeyboardExpanded) {
            switchToCompactMode();
        }
    }

    public final void updateSendButtonVisibility() {
        ImageUploadStatus imageUploadStatus;
        boolean z = getInputText().length() > 0;
        boolean zHasSelectedImage = hasSelectedImage();
        ImageView imageView = null;
        if ((z || zHasSelectedImage) && (imageUploadStatus = this.imageUploadStatus) != ImageUploadStatus.UPLOADING && imageUploadStatus != ImageUploadStatus.FAILED) {
            ImageView imageView2 = this.ivSend;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSend");
                imageView2 = null;
            }
            ViewExtensionsKt.visible(imageView2);
            ImageView imageView3 = this.ivAttachment;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAttachment");
            } else {
                imageView = imageView3;
            }
            ViewExtensionsKt.visible(imageView);
            return;
        }
        ImageView imageView4 = this.ivSend;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSend");
            imageView4 = null;
        }
        ViewExtensionsKt.gone(imageView4);
        ImageView imageView5 = this.ivAttachment;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAttachment");
        } else {
            imageView = imageView5;
        }
        ViewExtensionsKt.visible(imageView);
    }

    public final void openCamera() {
        PhotoSelector photoSelector = PhotoSelector.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        photoSelector.openCamera(context, (32 & 2) != 0 ? 3 : 1, (32 & 4) != 0 ? false : false, (32 & 8) != 0 ? 0 : 0, (32 & 16) != 0 ? 30 : 0, (32 & 32) != 0 ? 314572800L : 0L, new PhotoSelector.OnSelectResultListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView.openCamera.1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onCancel() {
            }

            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onResult(@NotNull List<? extends LocalMedia> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.isEmpty()) {
                    ChatSendPanelView.this.handleImageSelection((LocalMedia) CollectionsKt___CollectionsKt.first((List) result));
                }
            }
        }, (32 & 128) != 0 ? null : null);
    }

    public final void openGallery() {
        PhotoSelector photoSelector = PhotoSelector.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        photoSelector.openGallery(context, (32 & 2) != 0 ? 3 : 1, false, (32 & 8) != 0 ? 0 : 0, (32 & 16) != 0 ? 30 : 0, (32 & 32) != 0 ? 314572800L : 0L, new PhotoSelector.OnSelectResultListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView.openGallery.1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onCancel() {
            }

            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onResult(@NotNull List<? extends LocalMedia> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.isEmpty()) {
                    ChatSendPanelView.this.handleImageSelection((LocalMedia) CollectionsKt___CollectionsKt.first((List) result));
                }
            }
        }, (32 & 128) != 0 ? null : null);
    }

    public final void handleImageSelection(LocalMedia localMedia) {
        PhotoSelector photoSelector = PhotoSelector.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) photoSelector.getRealAbsolutePath(context, CollectionsKt__CollectionsJVMKt.listOf(localMedia)));
        if (str != null) {
            this.selectedImagePath = str;
            this.selectedImageWidth = localMedia.getWidth();
            this.selectedImageHeight = localMedia.getHeight();
            showSelectedImage(str);
            startImageUpload(str, localMedia.getWidth(), localMedia.getHeight());
            TextView textView = this.tvMessageInput;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvMessageInput");
                textView = null;
            }
            textView.post(new Runnable() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda15
                @Override // java.lang.Runnable
                public final void run() {
                    ChatSendPanelView.handleImageSelection$lambda$12(this.f$0);
                }
            });
        }
    }

    public static final void handleImageSelection$lambda$12(ChatSendPanelView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TextView textView = this$0.tvMessageInput;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvMessageInput");
            textView = null;
        }
        textView.performClick();
    }

    public final void setupImagePreviewListeners() {
        ImageView imageView = this.ivDeleteImage;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDeleteImage");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSendPanelView.setupImagePreviewListeners$lambda$13(this.f$0, view);
            }
        });
        ImageView imageView3 = this.ivSelectedImage;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSelectedImage");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSendPanelView.setupImagePreviewListeners$lambda$15(this.f$0, view);
            }
        });
    }

    public static final void setupImagePreviewListeners$lambda$13(ChatSendPanelView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.removeSelectedImage();
    }

    public static final void setupImagePreviewListeners$lambda$15(ChatSendPanelView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = this$0.selectedImagePath;
        if (str != null) {
            PhotoPreviewUtil.previewPicture$default(PhotoPreviewUtil.INSTANCE, this$0.getContext(), 0, CollectionsKt__CollectionsJVMKt.listOf(str), false, null, 24, null);
        }
    }

    public final boolean showSelectedImage(final String imagePath) {
        return post(new Runnable() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                ChatSendPanelView.showSelectedImage$lambda$16(this.f$0, imagePath);
            }
        });
    }

    public static final void showSelectedImage$lambda$16(ChatSendPanelView this$0, String imagePath) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(imagePath, "$imagePath");
        FrameLayout frameLayout = this$0.flImagePreviewContainer;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flImagePreviewContainer");
            frameLayout = null;
        }
        ViewExtensionsKt.visible(frameLayout);
        ImageView imageView2 = this$0.ivSelectedImage;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSelectedImage");
            imageView = null;
        } else {
            imageView = imageView2;
        }
        ImageViewExtensionsKt.load(imageView, imagePath, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        this$0.updateSendButtonVisibility();
    }

    public final void removeSelectedImage() {
        FrameLayout frameLayout = null;
        this.selectedImagePath = null;
        this.uploadedImageOssKey = null;
        this.imageUploadStatus = ImageUploadStatus.NONE;
        FrameLayout frameLayout2 = this.flImagePreviewContainer;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flImagePreviewContainer");
        } else {
            frameLayout = frameLayout2;
        }
        ViewExtensionsKt.gone(frameLayout);
        updateSendButtonVisibility();
    }

    @Nullable
    public final String getSelectedImagePath() {
        return this.selectedImagePath;
    }

    public final boolean hasSelectedImage() {
        return this.selectedImagePath != null;
    }

    public final void setupVoiceRecordListeners() {
        VoiceRecordView voiceRecordView = this.voiceRecordView;
        VoiceRecordView voiceRecordView2 = null;
        if (voiceRecordView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
            voiceRecordView = null;
        }
        voiceRecordView.setOnRecordSendListener(new Function1<CampusASRResult, Unit>() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView.setupVoiceRecordListeners.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CampusASRResult campusASRResult) {
                invoke2(campusASRResult);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CampusASRResult it) {
                Function1<ChatMessage, Unit> onSendListener;
                Intrinsics.checkNotNullParameter(it, "it");
                ChatSendPanelView.this.hideVoiceRecord();
                if (it.isSuccess()) {
                    String text = it.getText();
                    if (text == null || (onSendListener = ChatSendPanelView.this.getOnSendListener()) == null) {
                        return;
                    }
                    onSendListener.invoke(ChatMessage.INSTANCE.createTextMessage(text));
                    return;
                }
                ToastUtils.showToast$default("暂时没能听清您说的内容，请再讲一次或打字输入", 0, 2, null);
            }
        });
        VoiceRecordView voiceRecordView3 = this.voiceRecordView;
        if (voiceRecordView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
        } else {
            voiceRecordView2 = voiceRecordView3;
        }
        voiceRecordView2.setOnRecordCancelListener(new Function0<Unit>() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView.setupVoiceRecordListeners.2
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
                ChatSendPanelView.this.hideVoiceRecord();
            }
        });
    }

    public final void startImageUpload(String imagePath, int imageWidth, int imageHeight) {
        this.imageUploadStatus = ImageUploadStatus.UPLOADING;
        updateUploadStatusUI();
        updateSendButtonVisibility();
        LifecycleCoroutineScope ownerLifecycleScope = getOwnerLifecycleScope();
        if (ownerLifecycleScope != null) {
            BuildersKt__Builders_commonKt.launch$default(ownerLifecycleScope, null, null, new C213531(imagePath, this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.assistant.base.view.ChatSendPanelView$startImageUpload$1 */
    /* JADX INFO: compiled from: ChatSendPanelView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.assistant.base.view.ChatSendPanelView$startImageUpload$1", m86453f = "ChatSendPanelView.kt", m86454i = {}, m86455l = {756}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nChatSendPanelView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatSendPanelView.kt\ncom/tmall/campus/assistant/base/view/ChatSendPanelView$startImageUpload$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,947:1\n1#2:948\n*E\n"})
    public static final class C213531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $imagePath;
        int label;
        final /* synthetic */ ChatSendPanelView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C213531(String str, ChatSendPanelView chatSendPanelView, Continuation<? super C213531> continuation) {
            super(2, continuation);
            this.$imagePath = str;
            this.this$0 = chatSendPanelView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C213531(this.$imagePath, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C213531) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            OssResult ossResult;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FileUploader fileUploader = FileUploader.INSTANCE;
                    String str = this.$imagePath;
                    this.label = 1;
                    obj = FileUploader.upload$default(fileUploader, str, false, false, null, this, 14, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ossResult = (OssResult) obj;
            } catch (Exception unused) {
                this.this$0.imageUploadStatus = ImageUploadStatus.FAILED;
                this.this$0.updateUploadStatusUI();
                this.this$0.updateSendButtonVisibility();
                ToastUtils.showToast$default("图片上传失败", 0, 2, null);
            }
            if (ossResult == null) {
                throw new Exception("图片上传失败");
            }
            this.this$0.handleUploadResult(ossResult);
            return Unit.INSTANCE;
        }
    }

    public final boolean handleUploadResult(final OssResult result) {
        return post(new Runnable() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ChatSendPanelView.handleUploadResult$lambda$17(result, this);
            }
        });
    }

    public static final void handleUploadResult$lambda$17(OssResult result, ChatSendPanelView this$0) {
        Intrinsics.checkNotNullParameter(result, "$result");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String objectKey = result.getObjectKey();
        if (objectKey != null && !StringsKt__StringsJVMKt.isBlank(objectKey)) {
            this$0.uploadedImageOssKey = result.getObjectKey();
            this$0.imageUploadStatus = ImageUploadStatus.SUCCESS;
            ToastUtils.showToast$default("图片上传成功", 0, 2, null);
        } else {
            this$0.imageUploadStatus = ImageUploadStatus.FAILED;
            StringBuilder sb = new StringBuilder();
            sb.append("图片上传失败：");
            String message = result.getMessage();
            if (message == null) {
                message = AMapException.AMAP_CLIENT_UNKNOWN_ERROR;
            }
            sb.append(message);
            ToastUtils.showToast$default(sb.toString(), 0, 2, null);
        }
        this$0.updateUploadStatusUI();
        this$0.updateSendButtonVisibility();
    }

    public final void updateUploadStatusUI() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.imageUploadStatus.ordinal()];
        ImageView imageView = null;
        if (i == 1) {
            FrameLayout frameLayout = this.flUploadStatusOverlay;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flUploadStatusOverlay");
                frameLayout = null;
            }
            ViewExtensionsKt.visible(frameLayout);
            ProgressBar progressBar = this.pbUploadProgress;
            if (progressBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pbUploadProgress");
                progressBar = null;
            }
            ViewExtensionsKt.visible(progressBar);
            ImageView imageView2 = this.ivUploadFailed;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivUploadFailed");
            } else {
                imageView = imageView2;
            }
            ViewExtensionsKt.gone(imageView);
            return;
        }
        if (i == 2) {
            FrameLayout frameLayout2 = this.flUploadStatusOverlay;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flUploadStatusOverlay");
                frameLayout2 = null;
            }
            ViewExtensionsKt.visible(frameLayout2);
            ProgressBar progressBar2 = this.pbUploadProgress;
            if (progressBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pbUploadProgress");
                progressBar2 = null;
            }
            ViewExtensionsKt.gone(progressBar2);
            ImageView imageView3 = this.ivUploadFailed;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivUploadFailed");
            } else {
                imageView = imageView3;
            }
            ViewExtensionsKt.visible(imageView);
            return;
        }
        if (i == 3 || i == 4) {
            FrameLayout frameLayout3 = this.flUploadStatusOverlay;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flUploadStatusOverlay");
                frameLayout3 = null;
            }
            ViewExtensionsKt.gone(frameLayout3);
            ProgressBar progressBar3 = this.pbUploadProgress;
            if (progressBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pbUploadProgress");
                progressBar3 = null;
            }
            ViewExtensionsKt.gone(progressBar3);
            ImageView imageView4 = this.ivUploadFailed;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivUploadFailed");
            } else {
                imageView = imageView4;
            }
            ViewExtensionsKt.gone(imageView);
        }
    }

    private final LifecycleCoroutineScope getOwnerLifecycleScope() {
        Context context = getContext();
        ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
        if (componentActivity != null) {
            return LifecycleOwnerKt.getLifecycleScope(componentActivity);
        }
        return null;
    }

    public final void setupTouchInterception() {
        setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.assistant.base.view.ChatSendPanelView$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSendPanelView.setupTouchInterception$lambda$18(view);
            }
        });
        if (getBackground() == null) {
            setBackgroundColor(0);
        }
        setClickable(true);
        setFocusable(true);
    }

    public final void ensureInitialState() {
        if (!this.isTextMode) {
            this.isTextMode = true;
        }
        setDefaultHints();
        updateModeUI();
    }

    public final void setDefaultHints() {
        TextView textView = null;
        if (this.isTextMode) {
            TextView textView2 = this.tvMessageInput;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvMessageInput");
                textView2 = null;
            }
            CharSequence hint = textView2.getHint();
            if (hint == null || hint.length() == 0) {
                TextView textView3 = this.tvMessageInput;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvMessageInput");
                    textView3 = null;
                }
                textView3.setHint("请输入消息");
            }
            EditText editText = this.etExpandedInput;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
                editText = null;
            }
            CharSequence hint2 = editText.getHint();
            if (hint2 == null || hint2.length() == 0) {
                EditText editText2 = this.etExpandedInput;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etExpandedInput");
                } else {
                    textView = editText2;
                }
                textView.setHint("请输入消息");
                return;
            }
            return;
        }
        TextView textView4 = this.tvVoiceInput;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVoiceInput");
            textView4 = null;
        }
        CharSequence text = textView4.getText();
        if (text == null || text.length() == 0) {
            TextView textView5 = this.tvVoiceInput;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVoiceInput");
            } else {
                textView = textView5;
            }
            textView.setText("按住说话");
        }
    }

    public final void startVoiceRecord() {
        showVoiceRecordView();
    }

    public final void stopExternalVoiceRecording() {
        VoiceRecordView voiceRecordView = this.voiceRecordView;
        TextView textView = null;
        if (voiceRecordView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
            voiceRecordView = null;
        }
        if (voiceRecordView.getIsRecording()) {
            MotionEvent motionEventObtain = MotionEvent.obtain(System.currentTimeMillis(), System.currentTimeMillis(), 1, 0.0f, 0.0f, 0);
            VoiceRecordView voiceRecordView2 = this.voiceRecordView;
            if (voiceRecordView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
                voiceRecordView2 = null;
            }
            voiceRecordView2.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            TextView textView2 = this.tvVoiceInput;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVoiceInput");
            } else {
                textView = textView2;
            }
            textView.setPressed(false);
        }
    }

    public final boolean dispatchTouchEventToRecordView(@NotNull MotionEvent moveEvent) {
        Intrinsics.checkNotNullParameter(moveEvent, "moveEvent");
        VoiceRecordView voiceRecordView = this.voiceRecordView;
        VoiceRecordView voiceRecordView2 = null;
        if (voiceRecordView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
            voiceRecordView = null;
        }
        if (!voiceRecordView.getIsRecording()) {
            return true;
        }
        VoiceRecordView voiceRecordView3 = this.voiceRecordView;
        if (voiceRecordView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
        } else {
            voiceRecordView2 = voiceRecordView3;
        }
        voiceRecordView2.dispatchTouchEvent(moveEvent);
        return true;
    }

    public final void setQuickMode() {
        VoiceRecordView voiceRecordView = this.voiceRecordView;
        View view = null;
        if (voiceRecordView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceRecordView");
            voiceRecordView = null;
        }
        voiceRecordView.getContentView().setBackgroundResource(R$drawable.bg_voice_record_main);
        getChildAt(0).setBackgroundResource(R$drawable.bg_chat_send_panel_quick);
        View view2 = this.contentView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            view = view2;
        }
        view.setBackgroundResource(R$drawable.bg_chat_edit_quick);
    }

    public final void showStopLoading() {
        ObjectAnimator objectAnimator;
        FrameLayout frameLayout = this.flStop;
        ImageView imageView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flStop");
            frameLayout = null;
        }
        ViewExtensionsKt.visible(frameLayout);
        if (this.strokeRotateAnimator == null) {
            ImageView imageView2 = this.ivStroke;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivStroke");
            } else {
                imageView = imageView2;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, Key.ROTATION, 0.0f, 360.0f);
            objectAnimatorOfFloat.setDuration(800L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            this.strokeRotateAnimator = objectAnimatorOfFloat;
        }
        ObjectAnimator objectAnimator2 = this.strokeRotateAnimator;
        if (objectAnimator2 == null || objectAnimator2.isRunning() || (objectAnimator = this.strokeRotateAnimator) == null) {
            return;
        }
        objectAnimator.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ObjectAnimator objectAnimator = this.strokeRotateAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.strokeRotateAnimator = null;
    }

    public final void hideStopLoading() {
        ObjectAnimator objectAnimator = this.strokeRotateAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ImageView imageView = this.ivStroke;
        FrameLayout frameLayout = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivStroke");
            imageView = null;
        }
        imageView.setRotation(0.0f);
        FrameLayout frameLayout2 = this.flStop;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flStop");
        } else {
            frameLayout = frameLayout2;
        }
        ViewExtensionsKt.gone(frameLayout);
    }
}
