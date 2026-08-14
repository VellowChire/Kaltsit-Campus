package com.tmall.campus.messager.chat;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMMsgAudioContent;
import com.alibaba.dingpaas.aim.AIMMsgContent;
import com.alibaba.dingpaas.aim.AIMMsgContentType;
import com.alibaba.dingpaas.aim.AIMMsgCustomContent;
import com.alibaba.dingpaas.aim.AIMMsgImageContent;
import com.alibaba.dingpaas.aim.AIMMsgSendStatus;
import com.alibaba.dingpaas.aim.AIMMsgService;
import com.alibaba.dingpaas.aim.AIMMsgVideoContent;
import com.alibaba.fastjson.JSON;
import com.amap.api.maps.model.MyLocationStyle;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.R$string;
import com.tmall.campus.messager.chat.ChatAdapter;
import com.tmall.campus.messager.chat.bean.Action;
import com.tmall.campus.messager.chat.bean.ChatMessageInfo;
import com.tmall.campus.messager.chat.bean.ChatServerTip;
import com.tmall.campus.messager.chat.bean.ChatTipTouchEvent;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import com.tmall.campus.messager.chat.bean.LabelInfo;
import com.tmall.campus.messager.service.ChoosePhoneNumberDialog;
import com.tmall.campus.messager.service.api.CustomerPhone;
import com.tmall.campus.messager.service.api.CustomerServiceInfo;
import com.tmall.campus.messager.service.api.OrderDetailStatus;
import com.tmall.campus.messager.service.api.OrderResponses;
import com.tmall.campus.messager.service.view.WrapContentDrawable;
import com.tmall.campus.p1494im.DingPaaS;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.expression.ExpressionManager;
import com.tmall.campus.p1499ui.expression.ExpressionManagerKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.FixedPAGView;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.share.AINoteShareMessage;
import com.tmall.campus.route.share.CardShareMessage;
import com.tmall.campus.route.share.LinkShareMessage;
import com.tmall.campus.route.share.PostShareMessage;
import com.tmall.campus.route.share.PostVote;
import com.tmall.campus.route.share.ShareCardAction;
import com.tmall.campus.route.share.ShareCoverType;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.Base64Utils;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import com.tmall.common.community.MediaPlayer;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.random.Random;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;
import org.libpag.PAGView;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: ChatAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u0000 e2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0017abcdefghijklmnopqrstuvwB\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010J\u001a\u000200J\b\u0010K\u001a\u00020LH\u0002J\b\u0010M\u001a\u00020NH\u0002J\u001e\u0010O\u001a\u00020\u00152\u0006\u0010P\u001a\u00020\u00152\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00020RH\u0014J\u001c\u0010S\u001a\u0002002\u0006\u0010T\u001a\u00020\u00062\n\u0010U\u001a\u00060\u0013R\u00020\u0000H\u0002J&\u0010V\u001a\u0002002\n\u0010U\u001a\u00060\u0003R\u00020\u00002\u0006\u0010P\u001a\u00020\u00152\b\u0010W\u001a\u0004\u0018\u00010\u0002H\u0014J$\u0010X\u001a\u00060\u0003R\u00020\u00002\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\u0015H\u0014J\u0006\u0010^\u001a\u000200J\u0006\u0010_\u001a\u000200J\u0006\u0010`\u001a\u000200R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0018\u00010\u0013R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R7\u0010+\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b-\u0012\b\b.\u0012\u0004\b\b(/\u0012\u0004\u0012\u000200\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\u000206X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010;\u001a\u000206X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R\u001c\u0010>\u001a\u0004\u0018\u00010?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010D\u001a\u0004\u0018\u00010EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006x"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter;", "Lcom/tmall/campus/ui/adapter/BaseQuickAdapter;", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "()V", "aiName", "", "aiThinkingMessageId", "alienImageHeight", "", "alienImageWidth", "avatarUrl", "conv", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "getConv", "()Lcom/alibaba/dingpaas/aim/AIMConversation;", "setConv", "(Lcom/alibaba/dingpaas/aim/AIMConversation;)V", "currentPlayingHolder", "Lcom/tmall/campus/messager/chat/ChatAdapter$AudioHolder;", "dp2", "", "dp8f", "flowerThanksListener", "Lcom/tmall/campus/messager/chat/ChatAdapter$OnFlowerThanksListener;", "getFlowerThanksListener", "()Lcom/tmall/campus/messager/chat/ChatAdapter$OnFlowerThanksListener;", "setFlowerThanksListener", "(Lcom/tmall/campus/messager/chat/ChatAdapter$OnFlowerThanksListener;)V", "imageClickListener", "Lcom/tmall/campus/messager/chat/ChatAdapter$OnImageClickListener;", "getImageClickListener", "()Lcom/tmall/campus/messager/chat/ChatAdapter$OnImageClickListener;", "setImageClickListener", "(Lcom/tmall/campus/messager/chat/ChatAdapter$OnImageClickListener;)V", "maxImageSide", "minSquareImageSide", "resendListener", "Lcom/tmall/campus/messager/chat/ChatAdapter$OnMessageResendListener;", "getResendListener", "()Lcom/tmall/campus/messager/chat/ChatAdapter$OnMessageResendListener;", "setResendListener", "(Lcom/tmall/campus/messager/chat/ChatAdapter$OnMessageResendListener;)V", "sendTextMsg", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "text", "", "getSendTextMsg", "()Lkotlin/jvm/functions/Function1;", "setSendTextMsg", "(Lkotlin/jvm/functions/Function1;)V", "showNotRead", "", "getShowNotRead", "()Z", "setShowNotRead", "(Z)V", "showSenderName", "getShowSenderName", "setShowSenderName", "userAvatarClickListener", "Lcom/tmall/campus/messager/chat/ChatAdapter$OnUserAvatarClickListener;", "getUserAvatarClickListener", "()Lcom/tmall/campus/messager/chat/ChatAdapter$OnUserAvatarClickListener;", "setUserAvatarClickListener", "(Lcom/tmall/campus/messager/chat/ChatAdapter$OnUserAvatarClickListener;)V", "videoClickListener", "Lcom/tmall/campus/messager/chat/ChatAdapter$OnVideoClickListener;", "getVideoClickListener", "()Lcom/tmall/campus/messager/chat/ChatAdapter$OnVideoClickListener;", "setVideoClickListener", "(Lcom/tmall/campus/messager/chat/ChatAdapter$OnVideoClickListener;)V", "addAIThinkingMessage", "createFakeAIThinkingMessage", "Lcom/alibaba/dingpaas/aim/AIMMessage;", "getAudioMediaPlayer", "Lcom/tmall/common/community/MediaPlayer;", "getItemViewType", "position", "list", "", "onAudioClick", FileProvider.ATTR_PATH, "holder", "onBindViewHolder", "item", "onCreateViewHolder", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "viewType", "releaseAudioPlayer", "removeAIThinkingMessage", "stopAudioPlayback", "AIAskTextViewHolder", "AIThinkingHolder", "AudioHolder", "BaseChatViewHolder", "Companion", "FlowerHolder", "ImageViewHolder", "LabelHolder", "OnFlowerThanksListener", "OnImageClickListener", "OnMessageResendListener", "OnUserAvatarClickListener", "OnVideoClickListener", "OrderViewHolder", "RecallViewHolder", "ServerTipHolder", "ShareAINoteHolder", "ShareCardHolder", "ShareLinkHolder", "SharePostHolder", "TextViewHolder", "UnknownViewHolder", "VideoHolder", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nChatAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatAdapter.kt\ncom/tmall/campus/messager/chat/ChatAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1393:1\n533#2,6:1394\n*S KotlinDebug\n*F\n+ 1 ChatAdapter.kt\ncom/tmall/campus/messager/chat/ChatAdapter\n*L\n1370#1:1394,6\n*E\n"})
public final class ChatAdapter extends BaseQuickAdapter<ChatMessageInfo, BaseChatViewHolder> {

    @NotNull
    public final String aiName;

    @Nullable
    public String aiThinkingMessageId;
    public final float alienImageHeight;
    public final float alienImageWidth;

    @NotNull
    public final String avatarUrl;

    @Nullable
    public AIMConversation conv;

    @Nullable
    public AudioHolder currentPlayingHolder;
    public final int dp2;
    public final float dp8f;

    @Nullable
    public OnFlowerThanksListener flowerThanksListener;

    @Nullable
    public OnImageClickListener imageClickListener;
    public final float maxImageSide;
    public final float minSquareImageSide;

    @Nullable
    public OnMessageResendListener resendListener;

    @Nullable
    public Function1<? super String, Unit> sendTextMsg;
    public boolean showNotRead;
    public boolean showSenderName;

    @Nullable
    public OnUserAvatarClickListener userAvatarClickListener;

    @Nullable
    public OnVideoClickListener videoClickListener;

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$OnFlowerThanksListener;", "", "onFlowerThanksClick", "", "message", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnFlowerThanksListener {
        void onFlowerThanksClick(@NotNull String message);
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$OnImageClickListener;", "", "onImageClick", "", FileProvider.ATTR_PATH, "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnImageClickListener {
        void onImageClick(@NotNull String path);
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$OnMessageResendListener;", "", "onResend", "", "message", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnMessageResendListener {
        void onResend(@NotNull ChatMessageInfo message, int position);
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$OnUserAvatarClickListener;", "", "onAvatarClick", "", "message", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnUserAvatarClickListener {
        void onAvatarClick(@NotNull ChatMessageInfo message, int position);
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$OnVideoClickListener;", "", "onVideoClick", "", FileProvider.ATTR_PATH, "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnVideoClickListener {
        void onVideoClick(@NotNull String path);
    }

    public ChatAdapter() {
        super(null, 1, null);
        this.avatarUrl = ConfigUtils.readStringConfig("ai_answer_avatar", "");
        this.aiName = ConfigUtils.readStringConfig("ai_answer_name", Resource.getString(R$string.ai_name));
        this.maxImageSide = Resource.getDimens(R$dimen.dp_190);
        this.minSquareImageSide = Resource.getDimens(R$dimen.dp_45);
        this.alienImageWidth = Resource.getDimens(R$dimen.dp_87);
        this.alienImageHeight = Resource.getDimens(R$dimen.dp_75);
        this.dp2 = (int) Resource.getDimens(R$dimen.dp_2);
        this.dp8f = Resource.getDimens(R$dimen.dp_8);
    }

    @Nullable
    public final OnMessageResendListener getResendListener() {
        return this.resendListener;
    }

    public final void setResendListener(@Nullable OnMessageResendListener onMessageResendListener) {
        this.resendListener = onMessageResendListener;
    }

    @Nullable
    public final OnUserAvatarClickListener getUserAvatarClickListener() {
        return this.userAvatarClickListener;
    }

    public final void setUserAvatarClickListener(@Nullable OnUserAvatarClickListener onUserAvatarClickListener) {
        this.userAvatarClickListener = onUserAvatarClickListener;
    }

    @Nullable
    public final OnImageClickListener getImageClickListener() {
        return this.imageClickListener;
    }

    public final void setImageClickListener(@Nullable OnImageClickListener onImageClickListener) {
        this.imageClickListener = onImageClickListener;
    }

    @Nullable
    public final OnVideoClickListener getVideoClickListener() {
        return this.videoClickListener;
    }

    public final void setVideoClickListener(@Nullable OnVideoClickListener onVideoClickListener) {
        this.videoClickListener = onVideoClickListener;
    }

    @Nullable
    public final OnFlowerThanksListener getFlowerThanksListener() {
        return this.flowerThanksListener;
    }

    public final void setFlowerThanksListener(@Nullable OnFlowerThanksListener onFlowerThanksListener) {
        this.flowerThanksListener = onFlowerThanksListener;
    }

    @Nullable
    public final Function1<String, Unit> getSendTextMsg() {
        return this.sendTextMsg;
    }

    public final void setSendTextMsg(@Nullable Function1<? super String, Unit> function1) {
        this.sendTextMsg = function1;
    }

    public final boolean getShowNotRead() {
        return this.showNotRead;
    }

    public final void setShowNotRead(boolean z) {
        this.showNotRead = z;
    }

    public final boolean getShowSenderName() {
        return this.showSenderName;
    }

    public final void setShowSenderName(boolean z) {
        this.showSenderName = z;
    }

    @Nullable
    public final AIMConversation getConv() {
        return this.conv;
    }

    public final void setConv(@Nullable AIMConversation aIMConversation) {
        this.conv = aIMConversation;
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0096\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u00109\u001a\u00020\u001e¢\u0006\u0004\b:\u0010;J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0013\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\"\u001a\u0004\u0018\u00010\u001e8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b \u0010!R\u001d\u0010%\u001a\u0004\u0018\u00010\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0010\u001a\u0004\b$\u0010\u0017R\u001d\u0010(\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0010\u001a\u0004\b'\u0010\u0012R\u001d\u0010-\u001a\u0004\u0018\u00010)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0010\u001a\u0004\b+\u0010,R\u001d\u00100\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u0010\u001a\u0004\b/\u0010\u0012R\u001d\u00103\u001a\u0004\u0018\u00010\t8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u0010\u001a\u0004\b2\u0010\u0012R\u001d\u00106\u001a\u0004\u0018\u00010\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u0010\u001a\u0004\b5\u0010\u0017R\u0014\u00107\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006<"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "itemInfo", "", "position", "", "refresh", "(Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;I)V", "Landroid/widget/TextView;", "textView", "Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;", MyLocationStyle.ERROR_INFO, "updateFailReasonText", "(Landroid/widget/TextView;Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;)V", "chatTimeTv$delegate", "Lkotlin/Lazy;", "getChatTimeTv", "()Landroid/widget/TextView;", "chatTimeTv", "Landroid/widget/ImageView;", "avatarIv$delegate", "getAvatarIv", "()Landroid/widget/ImageView;", "avatarIv", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clRoot$delegate", "getClRoot", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "clRoot", "Landroid/view/View;", "clContent$delegate", "getClContent", "()Landroid/view/View;", "clContent", "sendFailIv$delegate", "getSendFailIv", "sendFailIv", "sendFailTv$delegate", "getSendFailTv", "sendFailTv", "Landroid/widget/ProgressBar;", "sendPb$delegate", "getSendPb", "()Landroid/widget/ProgressBar;", "sendPb", "tvRead$delegate", "getTvRead", "tvRead", "tvName$delegate", "getTvName", "tvName", "ivNameTag$delegate", "getIvNameTag", "ivNameTag", "ivTag", "Landroid/widget/ImageView;", "itemView", "<init>", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;)V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nChatAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatAdapter.kt\ncom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1393:1\n1#2:1394\n*E\n"})
    public class BaseChatViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: avatarIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy avatarIv;

        /* JADX INFO: renamed from: chatTimeTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy chatTimeTv;

        /* JADX INFO: renamed from: clContent$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy clContent;

        /* JADX INFO: renamed from: clRoot$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy clRoot;

        /* JADX INFO: renamed from: ivNameTag$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivNameTag;

        @NotNull
        public final ImageView ivTag;

        /* JADX INFO: renamed from: sendFailIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy sendFailIv;

        /* JADX INFO: renamed from: sendFailTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy sendFailTv;

        /* JADX INFO: renamed from: sendPb$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy sendPb;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX INFO: renamed from: tvName$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvName;

        /* JADX INFO: renamed from: tvRead$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvRead;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseChatViewHolder(@NotNull ChatAdapter chatAdapter, final View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = chatAdapter;
            this.chatTimeTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$BaseChatViewHolder$chatTimeTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.chat_time_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.avatarIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$BaseChatViewHolder$avatarIv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = itemView.findViewById(R$id.avatar_iv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.clRoot = LazyKt__LazyJVMKt.lazy(new Function0<ConstraintLayout>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$BaseChatViewHolder$clRoot$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final ConstraintLayout invoke() {
                    return (ConstraintLayout) itemView.findViewById(R$id.cl_root);
                }
            });
            this.clContent = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$BaseChatViewHolder$clContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final View invoke() {
                    return itemView.findViewById(R$id.cl_content);
                }
            });
            this.sendFailIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$BaseChatViewHolder$sendFailIv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final ImageView invoke() {
                    return (ImageView) itemView.findViewById(R$id.send_fail_iv);
                }
            });
            this.sendFailTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$BaseChatViewHolder$sendFailTv$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) itemView.findViewById(R$id.send_fail_status_tv);
                }
            });
            this.sendPb = LazyKt__LazyJVMKt.lazy(new Function0<ProgressBar>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$BaseChatViewHolder$sendPb$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final ProgressBar invoke() {
                    return (ProgressBar) itemView.findViewById(R$id.sending_pb);
                }
            });
            this.tvRead = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$BaseChatViewHolder$tvRead$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) itemView.findViewById(R$id.tv_read);
                }
            });
            this.tvName = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$BaseChatViewHolder$tvName$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) itemView.findViewById(R$id.tv_name);
                }
            });
            this.ivNameTag = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$BaseChatViewHolder$ivNameTag$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final ImageView invoke() {
                    return (ImageView) itemView.findViewById(R$id.iv_name_tag);
                }
            });
            this.ivTag = new ImageView(chatAdapter.getContext());
        }

        public final TextView getChatTimeTv() {
            return (TextView) this.chatTimeTv.getValue();
        }

        @NotNull
        public final ImageView getAvatarIv() {
            return (ImageView) this.avatarIv.getValue();
        }

        public final ConstraintLayout getClRoot() {
            return (ConstraintLayout) this.clRoot.getValue();
        }

        @Nullable
        public final View getClContent() {
            return (View) this.clContent.getValue();
        }

        public final ImageView getSendFailIv() {
            return (ImageView) this.sendFailIv.getValue();
        }

        public final TextView getSendFailTv() {
            return (TextView) this.sendFailTv.getValue();
        }

        public final ProgressBar getSendPb() {
            return (ProgressBar) this.sendPb.getValue();
        }

        public final TextView getTvRead() {
            return (TextView) this.tvRead.getValue();
        }

        @Nullable
        public final TextView getTvName() {
            return (TextView) this.tvName.getValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:70:0x0130  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void refresh(@NotNull final ChatMessageInfo itemInfo, final int position) {
            String defaultAvatar;
            AIMMsgService messageService;
            String str;
            TextView sendFailTv;
            Integer intOrNull;
            Integer intOrNull2;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            HashMap<String, String> map = itemInfo.getOrigin().extension;
            String str2 = map != null ? map.get("sender") : null;
            if (this.this$0.getShowSenderName() && str2 != null && !StringsKt__StringsJVMKt.isBlank(str2)) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("nickname");
                    String string2 = jSONObject.getString("avatar");
                    if (string2 == null) {
                        string2 = UserCenter.INSTANCE.getDefaultAvatar();
                    }
                    String str3 = string2;
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("labels");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    if (jSONArrayOptJSONArray.length() > 0) {
                        String string3 = jSONArrayOptJSONArray.getString(0);
                        if (string3 != null) {
                            LabelInfo labelInfo = (LabelInfo) JSON.parseObject(string3, LabelInfo.class);
                            String w = labelInfo.getW();
                            int iIntValue = (w == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(w)) == null) ? 0 : intOrNull2.intValue();
                            String h = labelInfo.getH();
                            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(iIntValue, (h == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(h)) == null) ? 0 : intOrNull.intValue());
                            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = (int) Resource.getDimens(R$dimen.dp_2);
                            int i = R$id.tv_name;
                            layoutParams.bottomToBottom = i;
                            layoutParams.startToEnd = i;
                            layoutParams.topToTop = i;
                            this.ivTag.setLayoutParams(layoutParams);
                            ConstraintLayout clRoot = getClRoot();
                            if (clRoot != null) {
                                clRoot.addView(this.ivTag);
                            }
                            String url = labelInfo.getUrl();
                            if (url != null && !StringsKt__StringsJVMKt.isBlank(url)) {
                                ImageViewExtensionsKt.load(this.ivTag, labelInfo.getUrl(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                            }
                        }
                    } else {
                        ConstraintLayout clRoot2 = getClRoot();
                        if (clRoot2 != null) {
                            clRoot2.removeView(this.ivTag);
                        }
                    }
                    TextView tvName = getTvName();
                    if (tvName != null) {
                        tvName.setText(string);
                    }
                    TextView tvName2 = getTvName();
                    if (tvName2 != null) {
                        ViewExtensionsKt.visible(tvName2);
                    }
                    ImageViewExtensionsKt.load(getAvatarIv(), str3, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                TextView tvName3 = getTvName();
                if (tvName3 != null) {
                    ViewExtensionsKt.gone(tvName3);
                }
                String avatar = itemInfo.getAvatar();
                if (avatar == null) {
                    defaultAvatar = UserCenter.INSTANCE.getDefaultAvatar();
                    ImageViewExtensionsKt.load(getAvatarIv(), defaultAvatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                } else {
                    defaultAvatar = avatar.length() > 0 ? avatar : null;
                    if (defaultAvatar == null) {
                    }
                    ImageViewExtensionsKt.load(getAvatarIv(), defaultAvatar, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.avatar_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
            }
            ImageView avatarIv = getAvatarIv();
            final ChatAdapter chatAdapter = this.this$0;
            avatarIv.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.chat.ChatAdapter$BaseChatViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatAdapter.BaseChatViewHolder.refresh$lambda$3(chatAdapter, itemInfo, position, view);
                }
            });
            String timeStr = itemInfo.getTimeStr();
            if (timeStr != null && timeStr.length() != 0) {
                ViewExtensionsKt.visible(getChatTimeTv());
                getChatTimeTv().setText(itemInfo.getTimeStr());
            } else {
                ViewExtensionsKt.gone(getChatTimeTv());
            }
            if (itemInfo.getOrigin().status == AIMMsgSendStatus.SEND_STATUS_SEND_FAIL) {
                ImageView sendFailIv = getSendFailIv();
                if (sendFailIv != null) {
                    ViewExtensionsKt.visible(sendFailIv);
                }
                ImageView sendFailIv2 = getSendFailIv();
                if (sendFailIv2 != null) {
                    final ChatAdapter chatAdapter2 = this.this$0;
                    sendFailIv2.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.chat.ChatAdapter$BaseChatViewHolder$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ChatAdapter.BaseChatViewHolder.refresh$lambda$4(chatAdapter2, itemInfo, position, view);
                        }
                    });
                }
            } else {
                ImageView sendFailIv3 = getSendFailIv();
                if (sendFailIv3 != null) {
                    ViewExtensionsKt.gone(sendFailIv3);
                }
            }
            if (itemInfo.getOrigin().status == AIMMsgSendStatus.SEND_STATUS_SENDING) {
                ProgressBar sendPb = getSendPb();
                if (sendPb != null) {
                    ViewExtensionsKt.visible(sendPb);
                }
            } else {
                ProgressBar sendPb2 = getSendPb();
                if (sendPb2 != null) {
                    ViewExtensionsKt.gone(sendPb2);
                }
            }
            ErrorMessageInfo errorMessage = itemInfo.getErrorMessage();
            TextView sendFailTv2 = getSendFailTv();
            if (sendFailTv2 != null) {
                updateFailReasonText(sendFailTv2, errorMessage);
            }
            if (this.this$0.getShowNotRead() && itemInfo.isSelf() && (sendFailTv = getSendFailTv()) != null && sendFailTv.getVisibility() == 8) {
                TextView tvRead = getTvRead();
                if (tvRead != null) {
                    ViewExtensionsKt.visible(tvRead);
                }
                if (itemInfo.getOrigin().unreadCount == 0) {
                    TextView tvRead2 = getTvRead();
                    if (tvRead2 != null) {
                        tvRead2.setText(this.this$0.getContext().getString(R$string.already_read));
                    }
                } else {
                    TextView tvRead3 = getTvRead();
                    if (tvRead3 != null) {
                        tvRead3.setText(this.this$0.getContext().getString(R$string.not_read));
                    }
                }
            } else {
                TextView tvRead4 = getTvRead();
                if (tvRead4 != null) {
                    ViewExtensionsKt.gone(tvRead4);
                }
            }
            if (itemInfo.isSelf() || itemInfo.getOrigin().isRead || (messageService = DingPaaS.INSTANCE.getMessageService()) == null || (str = itemInfo.getOrigin().cid) == null) {
                return;
            }
            String[] strArr = new String[1];
            String str4 = itemInfo.getOrigin().mid;
            if (str4 == null) {
                return;
            }
            strArr[0] = str4;
            messageService.updateMessageToRead(str, CollectionsKt__CollectionsKt.arrayListOf(strArr));
        }

        public static final void refresh$lambda$3(ChatAdapter this$0, ChatMessageInfo itemInfo, int i, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(itemInfo, "$itemInfo");
            OnUserAvatarClickListener userAvatarClickListener = this$0.getUserAvatarClickListener();
            if (userAvatarClickListener != null) {
                userAvatarClickListener.onAvatarClick(itemInfo, i);
            }
        }

        public static final void refresh$lambda$4(ChatAdapter this$0, ChatMessageInfo itemInfo, int i, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(itemInfo, "$itemInfo");
            OnMessageResendListener resendListener = this$0.getResendListener();
            if (resendListener != null) {
                resendListener.onResend(itemInfo, i);
            }
        }

        public final void updateFailReasonText(TextView textView, final ErrorMessageInfo errorInfo) {
            String text;
            String color;
            if (errorInfo != null && (text = errorInfo.getText()) != null) {
                if (text.length() <= 0) {
                    text = null;
                }
                if (text != null) {
                    ViewExtensionsKt.visible(textView);
                    String key = errorInfo.getKey();
                    if (key == null || key.length() == 0 || (color = errorInfo.getColor()) == null || color.length() == 0) {
                        textView.setText(errorInfo.getText());
                        return;
                    } else {
                        TextViewExtensionsKt.setHighlightClick(textView, (CharSequence) errorInfo.getText(), errorInfo.getKey(), errorInfo.getColor(), false, (Function1<? super View, Unit>) new Function1<View, Unit>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$BaseChatViewHolder$updateFailReasonText$2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                                invoke2(view);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull View it) {
                                INavigator iNavigator;
                                Intrinsics.checkNotNullParameter(it, "it");
                                if (errorInfo.getAction() == null || (iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0])) == null) {
                                    return;
                                }
                                Context context = it.getContext();
                                Uri uri = Uri.parse(errorInfo.getAction());
                                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                iNavigator.openPage(context, uri);
                            }
                        });
                        return;
                    }
                }
            }
            ViewExtensionsKt.gone(textView);
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0092\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$TextViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;)V", "contentTv", "Landroid/widget/TextView;", "getContentTv", "()Landroid/widget/TextView;", "contentTv$delegate", "Lkotlin/Lazy;", "ivExpression", "Landroid/widget/ImageView;", "getIvExpression", "()Landroid/widget/ImageView;", "ivExpression$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public class TextViewHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: contentTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy contentTv;

        /* JADX INFO: renamed from: ivExpression$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivExpression;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextViewHolder(@NotNull ChatAdapter chatAdapter, View view) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.contentTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$TextViewHolder$contentTv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.content_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.ivExpression = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$TextViewHolder$ivExpression$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_expression);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
        }

        private final TextView getContentTv() {
            return (TextView) this.contentTv.getValue();
        }

        public final ImageView getIvExpression() {
            return (ImageView) this.ivExpression.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull ChatMessageInfo itemInfo, int position) {
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo, position);
            ExpressionManager expressionManager = ExpressionManager.INSTANCE;
            if (expressionManager.isSingleExpression(itemInfo.getText())) {
                ViewExtensionsKt.gone(getContentTv());
                ViewExtensionsKt.visible(getIvExpression());
                expressionManager.replaceSingleExpression(getContentTv(), getIvExpression(), itemInfo.getText());
            } else {
                ViewExtensionsKt.visible(getContentTv());
                ViewExtensionsKt.gone(getIvExpression());
                ExpressionManagerKt.setExpressionText(getContentTv(), itemInfo.getText());
            }
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0012\u0010\u000fR\u001b\u0010\u0014\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$AIAskTextViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$TextViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;)V", "rlQuestions", "Landroid/widget/RelativeLayout;", "getRlQuestions", "()Landroid/widget/RelativeLayout;", "rlQuestions$delegate", "Lkotlin/Lazy;", "tvQuestion1", "Landroid/widget/TextView;", "getTvQuestion1", "()Landroid/widget/TextView;", "tvQuestion1$delegate", "tvQuestion2", "getTvQuestion2", "tvQuestion2$delegate", "tvQuestion3", "getTvQuestion3", "tvQuestion3$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class AIAskTextViewHolder extends TextViewHolder {

        /* JADX INFO: renamed from: rlQuestions$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy rlQuestions;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX INFO: renamed from: tvQuestion1$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvQuestion1;

        /* JADX INFO: renamed from: tvQuestion2$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvQuestion2;

        /* JADX INFO: renamed from: tvQuestion3$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvQuestion3;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AIAskTextViewHolder(@NotNull ChatAdapter chatAdapter, View view) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.rlQuestions = LazyKt__LazyJVMKt.lazy(new Function0<RelativeLayout>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$AIAskTextViewHolder$rlQuestions$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final RelativeLayout invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.rl_questions);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (RelativeLayout) viewFindViewById;
                }
            });
            this.tvQuestion1 = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$AIAskTextViewHolder$tvQuestion1$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_question1);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvQuestion2 = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$AIAskTextViewHolder$tvQuestion2$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_question2);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvQuestion3 = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$AIAskTextViewHolder$tvQuestion3$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_question3);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
        }

        public final RelativeLayout getRlQuestions() {
            return (RelativeLayout) this.rlQuestions.getValue();
        }

        public final TextView getTvQuestion1() {
            return (TextView) this.tvQuestion1.getValue();
        }

        public final TextView getTvQuestion2() {
            return (TextView) this.tvQuestion2.getValue();
        }

        public final TextView getTvQuestion3() {
            return (TextView) this.tvQuestion3.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.TextViewHolder, com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull ChatMessageInfo itemInfo, int position) {
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo, position);
            try {
                getRlQuestions().setBackground(new WrapContentDrawable(AppCompatResources.getDrawable(this.this$0.getContext(), com.tmall.campus.messager.R$drawable.bg_questions)));
                HashMap<String, String> map = itemInfo.getOrigin().extension;
                com.alibaba.fastjson.JSONArray array = JSON.parseArray(map != null ? map.get("relatedQuestions") : null);
                if (array == null) {
                    array = new com.alibaba.fastjson.JSONArray();
                }
                if (array.isEmpty()) {
                    ViewExtensionsKt.gone(getRlQuestions());
                    return;
                }
                if (array.size() == 1) {
                    ViewExtensionsKt.visible(getRlQuestions());
                    ViewExtensionsKt.visible(getTvQuestion1());
                    getTvQuestion1().setText(array.getString(0));
                    ViewExtensionsKt.gone(getTvQuestion2());
                    ViewExtensionsKt.gone(getTvQuestion3());
                    return;
                }
                if (array.size() == 2) {
                    ViewExtensionsKt.visible(getRlQuestions());
                    ViewExtensionsKt.visible(getTvQuestion1());
                    getTvQuestion1().setText(array.getString(0));
                    ViewExtensionsKt.visible(getTvQuestion2());
                    getTvQuestion2().setText(array.getString(1));
                    ViewExtensionsKt.gone(getTvQuestion3());
                    return;
                }
                ViewExtensionsKt.visible(getRlQuestions());
                ViewExtensionsKt.visible(getTvQuestion1());
                getTvQuestion1().setText(array.getString(0));
                ViewExtensionsKt.visible(getTvQuestion2());
                getTvQuestion2().setText(array.getString(1));
                ViewExtensionsKt.visible(getTvQuestion3());
                getTvQuestion3().setText(array.getString(2));
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "ChatAdapter", "TextViewHolder parse relatedQuestions " + e.getMessage(), null, 4, null);
                ViewExtensionsKt.gone(getRlQuestions());
            }
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0019\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b \u0010!J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0016\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0018\u0010\u0012R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$FlowerHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "itemInfo", "", "position", "", "refresh", "(Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;I)V", "", "isSelfMessage", "Z", "()Z", "Landroid/widget/TextView;", "tvCount$delegate", "Lkotlin/Lazy;", "getTvCount", "()Landroid/widget/TextView;", "tvCount", "tvContent$delegate", "getTvContent", "tvContent", "tvThanks$delegate", "getTvThanks", "tvThanks", "", "", "messages", "Ljava/util/List;", "Landroid/view/View;", "view", "<init>", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;Z)V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nChatAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatAdapter.kt\ncom/tmall/campus/messager/chat/ChatAdapter$FlowerHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1393:1\n1#2:1394\n*E\n"})
    public final class FlowerHolder extends BaseChatViewHolder {
        public final boolean isSelfMessage;

        @NotNull
        public final List<String> messages;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX INFO: renamed from: tvContent$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvContent;

        /* JADX INFO: renamed from: tvCount$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvCount;

        /* JADX INFO: renamed from: tvThanks$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvThanks;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlowerHolder(@NotNull ChatAdapter chatAdapter, View view, boolean z) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.isSelfMessage = z;
            this.tvCount = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$FlowerHolder$tvCount$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_count);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvContent = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$FlowerHolder$tvContent$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_content);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvThanks = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$FlowerHolder$tvThanks$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_thanks);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.messages = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{chatAdapter.getContext().getString(R$string.thanks_message1), chatAdapter.getContext().getString(R$string.thanks_message2)});
        }

        public /* synthetic */ FlowerHolder(ChatAdapter chatAdapter, View view, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(chatAdapter, view, (i & 2) != 0 ? false : z);
        }

        private final TextView getTvCount() {
            return (TextView) this.tvCount.getValue();
        }

        private final TextView getTvContent() {
            return (TextView) this.tvContent.getValue();
        }

        public final TextView getTvThanks() {
            return (TextView) this.tvThanks.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull ChatMessageInfo itemInfo, int position) {
            byte[] bArr;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo, position);
            Integer numValueOf = null;
            try {
                AIMMsgContent aIMMsgContent = itemInfo.getOrigin().content;
                AIMMsgCustomContent aIMMsgCustomContent = aIMMsgContent != null ? aIMMsgContent.customContent : null;
                numValueOf = Integer.valueOf(new JSONObject((aIMMsgCustomContent == null || (bArr = aIMMsgCustomContent.binaryData) == null) ? "" : new String(bArr, Charsets.UTF_8)).getInt(MUSMonitor.MODULE_MEASURE_KEY_COUNT));
            } catch (Exception unused) {
            }
            if (this.isSelfMessage) {
                TextView tvCount = getTvCount();
                Context context = this.this$0.getContext();
                int i = R$string.send_flower_message_title;
                Object[] objArr = new Object[1];
                objArr[0] = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 1);
                tvCount.setText(context.getString(i, objArr));
                getTvContent().setText(this.this$0.getContext().getString(R$string.send_flower_message_content));
                return;
            }
            TextView tvCount2 = getTvCount();
            Context context2 = this.this$0.getContext();
            int i2 = R$string.receive_flower_message_title;
            Object[] objArr2 = new Object[1];
            objArr2[0] = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 1);
            tvCount2.setText(context2.getString(i2, objArr2));
            getTvContent().setText(this.this$0.getContext().getString(R$string.receive_flower_message_content));
            TextView tvThanks = getTvThanks();
            String string = this.this$0.getContext().getString(R$string.receive_flower_say_thanks);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = this.this$0.getContext().getString(R$string.say_thanks);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            final ChatAdapter chatAdapter = this.this$0;
            TextViewExtensionsKt.setHighlightClick(tvThanks, (CharSequence) string, string2, "#4E67A4", false, (Function1<? super View, Unit>) new Function1<View, Unit>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$FlowerHolder$refresh$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull View it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    int iNextInt = Random.INSTANCE.nextInt(this.this$0.messages.size());
                    ChatAdapter.OnFlowerThanksListener flowerThanksListener = chatAdapter.getFlowerThanksListener();
                    if (flowerThanksListener != null) {
                        Object obj = this.this$0.messages.get(iNextInt);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        flowerThanksListener.onFlowerThanksClick((String) obj);
                    }
                }
            });
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\tR\u001b\u0010\u000f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0010\u0010\tR\u001b\u0010\u0012\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0013\u0010\tR\u001b\u0010\u0015\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0016\u0010\t¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$OrderViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;)V", "tvCreateTime", "Landroid/widget/TextView;", "getTvCreateTime", "()Landroid/widget/TextView;", "tvCreateTime$delegate", "Lkotlin/Lazy;", "tvDeviceType", "getTvDeviceType", "tvDeviceType$delegate", "tvOrderStatus", "getTvOrderStatus", "tvOrderStatus$delegate", "tvPayAmount", "getTvPayAmount", "tvPayAmount$delegate", "tvWorkMode", "getTvWorkMode", "tvWorkMode$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class OrderViewHolder extends BaseChatViewHolder {
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX INFO: renamed from: tvCreateTime$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvCreateTime;

        /* JADX INFO: renamed from: tvDeviceType$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvDeviceType;

        /* JADX INFO: renamed from: tvOrderStatus$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvOrderStatus;

        /* JADX INFO: renamed from: tvPayAmount$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvPayAmount;

        /* JADX INFO: renamed from: tvWorkMode$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvWorkMode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderViewHolder(@NotNull ChatAdapter chatAdapter, View view) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.tvCreateTime = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$OrderViewHolder$tvCreateTime$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_create_time);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvOrderStatus = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$OrderViewHolder$tvOrderStatus$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_order_status);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvDeviceType = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$OrderViewHolder$tvDeviceType$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_device_type);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvWorkMode = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$OrderViewHolder$tvWorkMode$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_work_mode);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvPayAmount = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$OrderViewHolder$tvPayAmount$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_pay_amount);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
        }

        public final TextView getTvCreateTime() {
            return (TextView) this.tvCreateTime.getValue();
        }

        public final TextView getTvOrderStatus() {
            return (TextView) this.tvOrderStatus.getValue();
        }

        private final TextView getTvDeviceType() {
            return (TextView) this.tvDeviceType.getValue();
        }

        private final TextView getTvWorkMode() {
            return (TextView) this.tvWorkMode.getValue();
        }

        private final TextView getTvPayAmount() {
            return (TextView) this.tvPayAmount.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull ChatMessageInfo itemInfo, int position) {
            AIMMsgCustomContent aIMMsgCustomContent;
            byte[] bArr;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo, position);
            try {
                AIMMsgContent aIMMsgContent = itemInfo.getOrigin().content;
                OrderResponses orderResponses = (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || (bArr = aIMMsgCustomContent.binaryData) == null) ? null : (OrderResponses) JSON.parseObject(new String(bArr, Charsets.UTF_8), OrderResponses.class);
                if (orderResponses != null) {
                    getTvCreateTime().setText(orderResponses.getIsvOrderCreateTime());
                    getTvOrderStatus().setText(OrderDetailStatus.INSTANCE.getMsg(orderResponses.getOrderDetailStatus()));
                    TextView tvDeviceType = getTvDeviceType();
                    StringBuilder sb = new StringBuilder();
                    String washDeviceTypeDesc = orderResponses.getWashDeviceTypeDesc();
                    String str = "";
                    if (washDeviceTypeDesc == null) {
                        washDeviceTypeDesc = "";
                    }
                    sb.append(washDeviceTypeDesc);
                    sb.append(' ');
                    String isvResNo = orderResponses.getIsvResNo();
                    if (isvResNo != null) {
                        str = isvResNo;
                    }
                    sb.append(str);
                    tvDeviceType.setText(sb.toString());
                    getTvWorkMode().setText(orderResponses.getWorkModeName());
                    getTvPayAmount().setText(Resource.getString(com.tmall.campus.p1499ui.R$string.yuan_unit) + orderResponses.getActualPaymentAmountYuan());
                }
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "ChatAdapter", "OrderViewHolder parse order info " + e.getMessage(), null, 4, null);
            }
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$RecallViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;)V", "contentTv", "Landroid/widget/TextView;", "getContentTv", "()Landroid/widget/TextView;", "contentTv$delegate", "Lkotlin/Lazy;", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class RecallViewHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: contentTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy contentTv;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecallViewHolder(@NotNull ChatAdapter chatAdapter, View view) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.contentTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$RecallViewHolder$contentTv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.content_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
        }

        private final TextView getContentTv() {
            return (TextView) this.contentTv.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull ChatMessageInfo itemInfo, int position) {
            String string;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            TextView contentTv = getContentTv();
            if (itemInfo.isSelf()) {
                string = this.this$0.getContext().getString(R$string.you_recall_message);
            } else {
                HashMap<String, String> map = itemInfo.getOrigin().extension;
                String string2 = null;
                String str = map != null ? map.get("sender") : null;
                if (str != null) {
                    try {
                        string2 = new JSONObject(str).getString("nickname");
                    } catch (Exception unused) {
                        string2 = "";
                    }
                }
                string = this.this$0.getContext().getString(R$string.one_recall_message, string2 != null ? string2 : "");
            }
            contentTv.setText(string);
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$LabelHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;)V", "contentTv", "Landroid/widget/TextView;", "getContentTv", "()Landroid/widget/TextView;", "contentTv$delegate", "Lkotlin/Lazy;", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class LabelHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: contentTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy contentTv;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LabelHolder(@NotNull ChatAdapter chatAdapter, View view) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.contentTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$LabelHolder$contentTv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.content_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
        }

        public final TextView getContentTv() {
            return (TextView) this.contentTv.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull ChatMessageInfo itemInfo, int position) {
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            getContentTv().setText(itemInfo.getText());
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$ServerTipHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;)V", "contentTv", "Landroid/widget/TextView;", "getContentTv", "()Landroid/widget/TextView;", "contentTv$delegate", "Lkotlin/Lazy;", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nChatAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatAdapter.kt\ncom/tmall/campus/messager/chat/ChatAdapter$ServerTipHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1393:1\n1#2:1394\n1855#3,2:1395\n*S KotlinDebug\n*F\n+ 1 ChatAdapter.kt\ncom/tmall/campus/messager/chat/ChatAdapter$ServerTipHolder\n*L\n454#1:1395,2\n*E\n"})
    public final class ServerTipHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: contentTv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy contentTv;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ServerTipHolder(@NotNull ChatAdapter chatAdapter, View view) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.contentTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ServerTipHolder$contentTv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.content_tv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
        }

        private final TextView getContentTv() {
            return (TextView) this.contentTv.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull final ChatMessageInfo itemInfo, int position) {
            ChatServerTip chatServerTip;
            AIMMsgCustomContent aIMMsgCustomContent;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            try {
                AIMMsgContent aIMMsgContent = itemInfo.getOrigin().content;
                aIMMsgCustomContent = aIMMsgContent != null ? aIMMsgContent.customContent : null;
            } catch (Exception unused) {
            }
            if (aIMMsgCustomContent == null || aIMMsgCustomContent.type != 301) {
                chatServerTip = null;
            } else {
                byte[] bArr = aIMMsgCustomContent.binaryData;
                chatServerTip = (ChatServerTip) JSON.parseObject(bArr != null ? new String(bArr, Charsets.UTF_8) : "", ChatServerTip.class);
            }
            if (chatServerTip != null) {
                final ChatAdapter chatAdapter = this.this$0;
                String msg = chatServerTip.getMsg();
                if (msg == null) {
                    msg = "";
                }
                SpannableString spannableString = new SpannableString(msg);
                List<Action> actions = chatServerTip.getActions();
                if (actions != null) {
                    for (final Action action : actions) {
                        String text = action.getText();
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, text == null ? "" : text, 0, false, 6, (Object) null);
                        if (iIndexOf$default != -1) {
                            ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ServerTipHolder$refresh$1$1$1
                                @Override // android.text.style.ClickableSpan
                                public void onClick(@NotNull View widget) {
                                    FragmentManager supportFragmentManager;
                                    Intrinsics.checkNotNullParameter(widget, "widget");
                                    String url = action.getUrl();
                                    if (url == null || StringsKt__StringsJVMKt.isBlank(url)) {
                                        return;
                                    }
                                    try {
                                        Uri uri = Uri.parse(action.getUrl());
                                        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                                        String str = DXTemplateNamePathUtil.DIR + uri.getHost() + uri.getPath();
                                        String queryParameter = uri.getQueryParameter("numbers");
                                        if (queryParameter != null && !StringsKt__StringsJVMKt.isBlank(queryParameter)) {
                                            List array = JSON.parseArray(queryParameter, CustomerPhone.class);
                                            if (array == null) {
                                                return;
                                            }
                                            CustomerServiceInfo customerServiceInfo = new CustomerServiceInfo(array);
                                            View itemView = this.itemView;
                                            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                                            FragmentActivity fragmentActivity = (FragmentActivity) ViewExtensionsKt.getHostActivity(itemView);
                                            if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                                                ChoosePhoneNumberDialog.INSTANCE.newInstance(customerServiceInfo).show(supportFragmentManager, (String) null);
                                            }
                                        } else if (!Intrinsics.areEqual(str, "/chat/transferToAgent")) {
                                            INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                                            if (iNavigator != null) {
                                                iNavigator.openPage(chatAdapter.getContext(), uri);
                                            }
                                        } else if (System.currentTimeMillis() - itemInfo.getOrigin().createdAt <= 10800000) {
                                            Function1<String, Unit> sendTextMsg = chatAdapter.getSendTextMsg();
                                            if (sendTextMsg != null) {
                                                String text2 = action.getText();
                                                if (text2 == null) {
                                                    return;
                                                } else {
                                                    sendTextMsg.invoke(text2);
                                                }
                                            }
                                        } else {
                                            String string = chatAdapter.getContext().getString(R$string.time_over_to_click);
                                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                            ToastUtils.showToast$default(string, 0, 2, null);
                                            return;
                                        }
                                        String str2 = itemInfo.getOrigin().cid;
                                        String str3 = itemInfo.getOrigin().mid;
                                        Action action2 = action;
                                        AIMConversation conv = chatAdapter.getConv();
                                        String str4 = conv != null ? conv.bizType : null;
                                        String uIDSync = UserCenter.INSTANCE.getUIDSync();
                                        if (uIDSync == null) {
                                            uIDSync = "";
                                        }
                                        Logger.INSTANCE.viewClick("page_customer_service_detail", BlockEnum.CHAT_TIP_MESSAGE_TOUCH.getBlock(), new ChatTipTouchEvent(str2, str3, action2, str4, uIDSync).toEventMap());
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }

                                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                public void updateDrawState(@NotNull TextPaint ds) {
                                    Intrinsics.checkNotNullParameter(ds, "ds");
                                    super.updateDrawState(ds);
                                    ds.setUnderlineText(false);
                                    String color = action.getColor();
                                    if (color == null) {
                                        color = "#000000";
                                    }
                                    ds.setColor(Color.parseColor(color));
                                    ds.setFakeBoldText(false);
                                }
                            };
                            String text2 = action.getText();
                            spannableString.setSpan(clickableSpan, iIndexOf$default, (text2 != null ? text2.length() : 0) + iIndexOf$default, 17);
                        }
                    }
                }
                getContentTv().setMovementMethod(LinkMovementMethod.getInstance());
                getContentTv().setText(spannableString);
                String string = chatAdapter.getContext().getString(R$string.human_service);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (StringsKt__StringsKt.startsWith$default((CharSequence) spannableString, (CharSequence) string, false, 2, (Object) null)) {
                    getContentTv().setPadding((int) Resource.getDimens(R$dimen.dp_12), (int) Resource.getDimens(R$dimen.dp_5), (int) Resource.getDimens(R$dimen.dp_12), (int) Resource.getDimens(R$dimen.dp_5));
                    getContentTv().setBackgroundResource(com.tmall.campus.messager.R$drawable.bg_eaeaea_corner_50);
                } else {
                    getContentTv().setPadding(0, 0, 0, 0);
                    getContentTv().setBackgroundResource(0);
                }
            }
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0019\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$ImageViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "itemInfo", "", "position", "", "refresh", "(Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;I)V", "", "isSelfMessage", "Z", "()Z", "Landroid/widget/ImageView;", "contentIv$delegate", "Lkotlin/Lazy;", "getContentIv", "()Landroid/widget/ImageView;", "contentIv", "Landroid/view/View;", "view", "<init>", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;Z)V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public final class ImageViewHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: contentIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy contentIv;
        public final boolean isSelfMessage;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ImageViewHolder(@NotNull ChatAdapter chatAdapter, View view, boolean z) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.isSelfMessage = z;
            this.contentIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ImageViewHolder$contentIv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.content_iv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
        }

        public /* synthetic */ ImageViewHolder(ChatAdapter chatAdapter, View view, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(chatAdapter, view, (i & 2) != 0 ? false : z);
        }

        public final ImageView getContentIv() {
            return (ImageView) this.contentIv.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull final ChatMessageInfo itemInfo, int position) {
            float fMax;
            float fMax2;
            FitCenter fitCenter;
            float f;
            float f2;
            CenterCrop centerCrop;
            BitmapTransformation bitmapTransformation;
            String imageLocal;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo, position);
            AIMMsgImageContent aIMMsgImageContent = itemInfo.getOrigin().content.imageContent;
            float f3 = aIMMsgImageContent.width;
            float f4 = aIMMsgImageContent.height;
            if (f3 <= f4 || f4 <= 0.0f) {
                if (f3 >= f4 || f3 <= 0.0f) {
                    float fMin = Math.min(this.this$0.maxImageSide, f4);
                    fMax = Math.max(this.this$0.minSquareImageSide, Math.min(this.this$0.maxImageSide, fMin));
                    fMax2 = Math.max(this.this$0.minSquareImageSide, fMin);
                    fitCenter = new FitCenter();
                } else {
                    float f5 = f3 / f4;
                    if (f5 < 0.44f) {
                        f = this.this$0.alienImageWidth;
                        f2 = this.this$0.maxImageSide;
                        centerCrop = new CenterCrop();
                        bitmapTransformation = centerCrop;
                    } else {
                        fMax2 = this.this$0.maxImageSide;
                        fMax = f5 * fMax2;
                        fitCenter = new FitCenter();
                    }
                }
                bitmapTransformation = fitCenter;
                float f6 = fMax;
                f2 = fMax2;
                f = f6;
            } else {
                float f7 = f4 / f3;
                if (f7 < 0.32f) {
                    f = this.this$0.maxImageSide;
                    f2 = this.this$0.alienImageHeight;
                    centerCrop = new CenterCrop();
                    bitmapTransformation = centerCrop;
                } else {
                    fMax = this.this$0.maxImageSide;
                    fMax2 = f7 * fMax;
                    fitCenter = new FitCenter();
                    bitmapTransformation = fitCenter;
                    float f62 = fMax;
                    f2 = fMax2;
                    f = f62;
                }
            }
            ViewGroup.LayoutParams layoutParams = getContentIv().getLayoutParams();
            layoutParams.width = (int) f;
            layoutParams.height = (int) f2;
            getContentIv().setLayoutParams(layoutParams);
            getContentIv().requestLayout();
            if (this.isSelfMessage && (imageLocal = itemInfo.getImageLocal()) != null && imageLocal.length() != 0) {
                ImageViewExtensionsKt.load(getContentIv(), itemInfo.getImageLocal(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : bitmapTransformation, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                ImageView contentIv = getContentIv();
                final ChatAdapter chatAdapter = this.this$0;
                contentIv.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ImageViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ChatAdapter.ImageViewHolder.refresh$lambda$0(chatAdapter, itemInfo, view);
                    }
                });
                return;
            }
            final GlideUrl imageThumb = itemInfo.getImageThumb();
            if (imageThumb != null) {
                final ChatAdapter chatAdapter2 = this.this$0;
                ImageViewExtensionsKt.load(getContentIv(), imageThumb, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 64) != 0 ? null : bitmapTransformation, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 128) == 0 ? null : null));
                getContentIv().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ImageViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ChatAdapter.ImageViewHolder.refresh$lambda$2$lambda$1(chatAdapter2, imageThumb, view);
                    }
                });
            }
        }

        public static final void refresh$lambda$0(ChatAdapter this$0, ChatMessageInfo itemInfo, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(itemInfo, "$itemInfo");
            OnImageClickListener imageClickListener = this$0.getImageClickListener();
            if (imageClickListener != null) {
                imageClickListener.onImageClick(itemInfo.getImageLocal());
            }
        }

        public static final void refresh$lambda$2$lambda$1(ChatAdapter this$0, GlideUrl url, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(url, "$url");
            OnImageClickListener imageClickListener = this$0.getImageClickListener();
            if (imageClickListener != null) {
                String stringUrl = url.toStringUrl();
                Intrinsics.checkNotNullExpressionValue(stringUrl, "toStringUrl(...)");
                imageClickListener.onImageClick(stringUrl);
            }
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0019\u0012\u0006\u0010-\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b.\u0010/J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0017\u001a\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$AudioHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "itemInfo", "", "position", "", "refresh", "(Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;I)V", "showIdleState", "()V", "showPlayingState", "", "duration", "setAudioContainerWidth", "(J)V", "", "isSelfMessage", "Z", "()Z", "Landroid/widget/TextView;", "tvDuration$delegate", "Lkotlin/Lazy;", "getTvDuration", "()Landroid/widget/TextView;", "tvDuration", "Landroid/view/View;", "audioContainer$delegate", "getAudioContainer", "()Landroid/view/View;", "audioContainer", "Lcom/tmall/campus/ui/widget/FixedPAGView;", "pagAudioPlay$delegate", "getPagAudioPlay", "()Lcom/tmall/campus/ui/widget/FixedPAGView;", "pagAudioPlay", "Landroid/widget/ImageView;", "ivAudioWave$delegate", "getIvAudioWave", "()Landroid/widget/ImageView;", "ivAudioWave", "", "currentAudioPath", "Ljava/lang/String;", "view", "<init>", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;Z)V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public final class AudioHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: audioContainer$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy audioContainer;

        @Nullable
        public String currentAudioPath;
        public final boolean isSelfMessage;

        /* JADX INFO: renamed from: ivAudioWave$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivAudioWave;

        /* JADX INFO: renamed from: pagAudioPlay$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy pagAudioPlay;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX INFO: renamed from: tvDuration$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvDuration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AudioHolder(@NotNull ChatAdapter chatAdapter, View view, boolean z) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.isSelfMessage = z;
            this.tvDuration = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$AudioHolder$tvDuration$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_duration);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.audioContainer = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$AudioHolder$audioContainer$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final View invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.comment_audio_view);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return viewFindViewById;
                }
            });
            this.pagAudioPlay = LazyKt__LazyJVMKt.lazy(new Function0<FixedPAGView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$AudioHolder$pagAudioPlay$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final FixedPAGView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.pag_audio_play);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (FixedPAGView) viewFindViewById;
                }
            });
            this.ivAudioWave = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$AudioHolder$ivAudioWave$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_audio_wave);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
        }

        public /* synthetic */ AudioHolder(ChatAdapter chatAdapter, View view, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(chatAdapter, view, (i & 2) != 0 ? false : z);
        }

        public final TextView getTvDuration() {
            return (TextView) this.tvDuration.getValue();
        }

        public final View getAudioContainer() {
            return (View) this.audioContainer.getValue();
        }

        public final FixedPAGView getPagAudioPlay() {
            return (FixedPAGView) this.pagAudioPlay.getValue();
        }

        public final ImageView getIvAudioWave() {
            return (ImageView) this.ivAudioWave.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull ChatMessageInfo itemInfo, int position) {
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo, position);
            AIMMsgAudioContent aIMMsgAudioContent = itemInfo.getOrigin().content.audioContent;
            long j = aIMMsgAudioContent.duration;
            TextView tvDuration = getTvDuration();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            sb.append('s');
            tvDuration.setText(sb.toString());
            setAudioContainerWidth(j);
            if (this.isSelfMessage && (str2 = aIMMsgAudioContent.localPath) != null && str2.length() != 0) {
                str = aIMMsgAudioContent.localPath;
            } else {
                str = aIMMsgAudioContent.url;
            }
            this.currentAudioPath = str;
            getPagAudioPlay().setPath(this.isSelfMessage ? "assets://pag/audio_self_play.pag" : "assets://pag/audio_other_play.pag");
            getPagAudioPlay().setRepeatCount(0);
            getPagAudioPlay().stop();
            View audioContainer = getAudioContainer();
            final ChatAdapter chatAdapter = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(audioContainer, new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$AudioHolder$refresh$1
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
                    String str3 = this.this$0.currentAudioPath;
                    if (str3 != null) {
                        chatAdapter.onAudioClick(str3, this.this$0);
                    }
                }
            });
        }

        public final void setAudioContainerWidth(long duration) {
            float dimens;
            if (0 <= duration && duration < 11) {
                dimens = Resource.getDimens(R$dimen.dp_100);
            } else if (11 <= duration && duration < 31) {
                dimens = Resource.getDimens(R$dimen.dp_125);
            } else {
                dimens = Resource.getDimens(R$dimen.dp_150);
            }
            ViewGroup.LayoutParams layoutParams = getAudioContainer().getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = (int) dimens;
                getAudioContainer().setLayoutParams(layoutParams);
            }
        }

        public final void showIdleState() {
            ViewExtensionsKt.visible(getIvAudioWave());
            PAGViewExtensionsKt.stopAndReset(getPagAudioPlay());
            ViewExtensionsKt.gone(getPagAudioPlay());
        }

        public final void showPlayingState() {
            ViewExtensionsKt.gone(getIvAudioWave());
            ViewExtensionsKt.visible(getPagAudioPlay());
            PAGViewExtensionsKt.safePlay(getPagAudioPlay());
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0019\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$VideoHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "itemInfo", "", "position", "", "refresh", "(Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;I)V", "", "isSelfMessage", "Z", "()Z", "Landroid/widget/ImageView;", "contentIv$delegate", "Lkotlin/Lazy;", "getContentIv", "()Landroid/widget/ImageView;", "contentIv", "Landroid/view/View;", "view", "<init>", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;Z)V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public final class VideoHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: contentIv$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy contentIv;
        public final boolean isSelfMessage;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoHolder(@NotNull ChatAdapter chatAdapter, View view, boolean z) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.isSelfMessage = z;
            this.contentIv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$VideoHolder$contentIv$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.content_iv);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
        }

        public /* synthetic */ VideoHolder(ChatAdapter chatAdapter, View view, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(chatAdapter, view, (i & 2) != 0 ? false : z);
        }

        private final ImageView getContentIv() {
            return (ImageView) this.contentIv.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull final ChatMessageInfo itemInfo, int position) {
            float fMax;
            float fMax2;
            FitCenter fitCenter;
            float f;
            float f2;
            CenterCrop centerCrop;
            BitmapTransformation bitmapTransformation;
            AIMMsgVideoContent aIMMsgVideoContent;
            final String str;
            AIMMsgVideoContent aIMMsgVideoContent2;
            String imageLocal;
            AIMMsgVideoContent aIMMsgVideoContent3;
            String str2;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo, position);
            AIMMsgVideoContent aIMMsgVideoContent4 = itemInfo.getOrigin().content.videoContent;
            float f3 = aIMMsgVideoContent4.width;
            float f4 = aIMMsgVideoContent4.height;
            if (f3 <= f4 || f4 <= 0.0f) {
                if (f3 >= f4 || f3 <= 0.0f) {
                    float fMin = Math.min(this.this$0.maxImageSide, f4);
                    fMax = Math.max(this.this$0.minSquareImageSide, Math.min(this.this$0.maxImageSide, fMin));
                    fMax2 = Math.max(this.this$0.minSquareImageSide, fMin);
                    fitCenter = new FitCenter();
                } else {
                    float f5 = f3 / f4;
                    if (f5 < 0.44f) {
                        f = this.this$0.alienImageWidth;
                        f2 = this.this$0.maxImageSide;
                        centerCrop = new CenterCrop();
                        bitmapTransformation = centerCrop;
                    } else {
                        fMax2 = this.this$0.maxImageSide;
                        fMax = f5 * fMax2;
                        fitCenter = new FitCenter();
                    }
                }
                bitmapTransformation = fitCenter;
                float f6 = fMax;
                f2 = fMax2;
                f = f6;
            } else {
                float f7 = f4 / f3;
                if (f7 < 0.32f) {
                    f = this.this$0.maxImageSide;
                    f2 = this.this$0.alienImageHeight;
                    centerCrop = new CenterCrop();
                    bitmapTransformation = centerCrop;
                } else {
                    fMax = this.this$0.maxImageSide;
                    fMax2 = f7 * fMax;
                    fitCenter = new FitCenter();
                    bitmapTransformation = fitCenter;
                    float f62 = fMax;
                    f2 = fMax2;
                    f = f62;
                }
            }
            ViewGroup.LayoutParams layoutParams = getContentIv().getLayoutParams();
            layoutParams.width = (int) f;
            layoutParams.height = (int) f2;
            getContentIv().setLayoutParams(layoutParams);
            getContentIv().requestLayout();
            getContentIv().setColorFilter(Color.parseColor("#80000000"), PorterDuff.Mode.SRC_ATOP);
            AIMMsgContent aIMMsgContent = itemInfo.getOrigin().content;
            String str3 = null;
            String strSubstringAfter$default = (aIMMsgContent == null || (aIMMsgVideoContent3 = aIMMsgContent.videoContent) == null || (str2 = aIMMsgVideoContent3.coverMediaId) == null) ? null : StringsKt__StringsKt.substringAfter$default(str2, "data:image/jpeg;base64,", (String) null, 2, (Object) null);
            if (this.isSelfMessage && (imageLocal = itemInfo.getImageLocal()) != null && imageLocal.length() != 0) {
                ImageViewExtensionsKt.load(getContentIv(), itemInfo.getImageLocal(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : bitmapTransformation, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } else if (strSubstringAfter$default != null && strSubstringAfter$default.length() != 0) {
                Bitmap bitmapDecodeBase64ToBitmap = Base64Utils.INSTANCE.decodeBase64ToBitmap(strSubstringAfter$default);
                if (bitmapDecodeBase64ToBitmap != null) {
                    getContentIv().setImageBitmap(bitmapDecodeBase64ToBitmap);
                }
            } else {
                GlideUrl imageThumb = itemInfo.getImageThumb();
                if (imageThumb != null) {
                    ImageViewExtensionsKt.load(getContentIv(), imageThumb, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 64) != 0 ? null : bitmapTransformation, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME & 128) == 0 ? new RequestListener<Drawable>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$VideoHolder$refresh$1$1
                        @Override // com.bumptech.glide.request.RequestListener
                        public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @Nullable Target<Drawable> target, boolean isFirstResource) {
                            Logger.d$default(Logger.INSTANCE, "GlideUrl", "onLoadFailed: " + model, null, 4, null);
                            if (e == null) {
                                return false;
                            }
                            e.printStackTrace();
                            return false;
                        }

                        @Override // com.bumptech.glide.request.RequestListener
                        public boolean onResourceReady(@Nullable Drawable resource, @Nullable Object model, @Nullable Target<Drawable> target, @Nullable DataSource dataSource, boolean isFirstResource) {
                            Logger.d$default(Logger.INSTANCE, "GlideUrl", "onResourceReady: " + model, null, 4, null);
                            return false;
                        }
                    } : null));
                }
            }
            AIMMsgContent aIMMsgContent2 = itemInfo.getOrigin().content;
            if (aIMMsgContent2 != null && (aIMMsgVideoContent2 = aIMMsgContent2.videoContent) != null) {
                str3 = aIMMsgVideoContent2.localPath;
            }
            boolean z = false;
            try {
                File file = new File(str3 == null ? "" : str3);
                if (file.exists()) {
                    if (file.canRead()) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "ChatAdapter", "localCanRead: " + e.getMessage(), null, 4, null);
            }
            if (this.isSelfMessage && str3 != null && str3.length() != 0 && z) {
                ImageView contentIv = getContentIv();
                final ChatAdapter chatAdapter = this.this$0;
                contentIv.setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.chat.ChatAdapter$VideoHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ChatAdapter.VideoHolder.refresh$lambda$1(chatAdapter, itemInfo, view);
                    }
                });
                return;
            }
            AIMMsgContent aIMMsgContent3 = itemInfo.getOrigin().content;
            if (aIMMsgContent3 == null || (aIMMsgVideoContent = aIMMsgContent3.videoContent) == null || (str = aIMMsgVideoContent.url) == null) {
                return;
            }
            final ChatAdapter chatAdapter2 = this.this$0;
            getContentIv().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.chat.ChatAdapter$VideoHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatAdapter.VideoHolder.refresh$lambda$3$lambda$2(chatAdapter2, str, view);
                }
            });
        }

        public static final void refresh$lambda$1(ChatAdapter this$0, ChatMessageInfo itemInfo, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(itemInfo, "$itemInfo");
            OnVideoClickListener videoClickListener = this$0.getVideoClickListener();
            if (videoClickListener != null) {
                String localPath = itemInfo.getOrigin().content.videoContent.localPath;
                Intrinsics.checkNotNullExpressionValue(localPath, "localPath");
                videoClickListener.onVideoClick(localPath);
            }
        }

        public static final void refresh$lambda$3$lambda$2(ChatAdapter this$0, String url, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(url, "$url");
            OnVideoClickListener videoClickListener = this$0.getVideoClickListener();
            if (videoClickListener != null) {
                videoClickListener.onVideoClick(url);
            }
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u001b\u0010\u0006\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$UnknownViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;)V", "contentContainer", "getContentContainer", "()Landroid/view/View;", "contentContainer$delegate", "Lkotlin/Lazy;", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class UnknownViewHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: contentContainer$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy contentContainer;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownViewHolder(@NotNull ChatAdapter chatAdapter, View view) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.contentContainer = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$UnknownViewHolder$contentContainer$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final View invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.content_container);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return viewFindViewById;
                }
            });
        }

        public final View getContentContainer() {
            return (View) this.contentContainer.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull ChatMessageInfo itemInfo, int position) {
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo, position);
            getContentContainer().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.chat.ChatAdapter$UnknownViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatAdapter.UnknownViewHolder.refresh$lambda$0(view);
                }
            });
        }

        public static final void refresh$lambda$0(View view) {
            DeviceUtils.goToAppMarket$default(DeviceUtils.INSTANCE, null, null, 3, null);
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$AIThinkingHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;)V", "pagView", "Lorg/libpag/PAGView;", "getPagView", "()Lorg/libpag/PAGView;", "pagView$delegate", "Lkotlin/Lazy;", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class AIThinkingHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: pagView$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy pagView;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AIThinkingHolder(@NotNull ChatAdapter chatAdapter, View view) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.pagView = LazyKt__LazyJVMKt.lazy(new Function0<PAGView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$AIThinkingHolder$pagView$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final PAGView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.pag_view);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (PAGView) viewFindViewById;
                }
            });
        }

        public final PAGView getPagView() {
            return (PAGView) this.pagView.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull ChatMessageInfo itemInfo, int position) {
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo, position);
            TextView tvName = getTvName();
            if (tvName != null) {
                tvName.setText(this.this$0.aiName);
            }
            TextView tvName2 = getTvName();
            if (tvName2 != null) {
                ViewExtensionsKt.visible(tvName2);
            }
            if (this.this$0.avatarUrl.length() > 0) {
                ImageViewExtensionsKt.load(getAvatarIv(), this.this$0.avatarUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            } else {
                getAvatarIv().setImageResource(com.tmall.campus.messager.R$drawable.ic_deepseek);
            }
            getPagView().setRepeatCount(-1);
            getPagView().setPath("assets://pag/ai_thinking.pag");
            PAGViewExtensionsKt.safePlay(getPagView());
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\tR\u001b\u0010\u000f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0010\u0010\tR\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u0018\u0010\u0015R\u001b\u0010\u001a\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001b\u0010\u0015¨\u0006#"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$SharePostHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;)V", "ivPlay", "Landroid/widget/ImageView;", "getIvPlay", "()Landroid/widget/ImageView;", "ivPlay$delegate", "Lkotlin/Lazy;", "ivPostAvatar", "getIvPostAvatar", "ivPostAvatar$delegate", "ivPostImage", "getIvPostImage", "ivPostImage$delegate", "tvPostAvatar", "Landroid/widget/TextView;", "getTvPostAvatar", "()Landroid/widget/TextView;", "tvPostAvatar$delegate", "tvPostContent", "getTvPostContent", "tvPostContent$delegate", "tvToVote", "getTvToVote", "tvToVote$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nChatAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatAdapter.kt\ncom/tmall/campus/messager/chat/ChatAdapter$SharePostHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1393:1\n1#2:1394\n*E\n"})
    public final class SharePostHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: ivPlay$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivPlay;

        /* JADX INFO: renamed from: ivPostAvatar$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivPostAvatar;

        /* JADX INFO: renamed from: ivPostImage$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivPostImage;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX INFO: renamed from: tvPostAvatar$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvPostAvatar;

        /* JADX INFO: renamed from: tvPostContent$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvPostContent;

        /* JADX INFO: renamed from: tvToVote$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvToVote;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SharePostHolder(@NotNull ChatAdapter chatAdapter, View view) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.tvPostContent = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$SharePostHolder$tvPostContent$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_post_content);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.ivPostImage = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$SharePostHolder$ivPostImage$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_post_image);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.ivPostAvatar = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$SharePostHolder$ivPostAvatar$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_post_avatar);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.ivPlay = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$SharePostHolder$ivPlay$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_play);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.tvPostAvatar = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$SharePostHolder$tvPostAvatar$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_post_avatar);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvToVote = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$SharePostHolder$tvToVote$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_to_vote);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
        }

        public final TextView getTvPostContent() {
            return (TextView) this.tvPostContent.getValue();
        }

        private final ImageView getIvPostImage() {
            return (ImageView) this.ivPostImage.getValue();
        }

        public final ImageView getIvPostAvatar() {
            return (ImageView) this.ivPostAvatar.getValue();
        }

        private final ImageView getIvPlay() {
            return (ImageView) this.ivPlay.getValue();
        }

        public final TextView getTvPostAvatar() {
            return (TextView) this.tvPostAvatar.getValue();
        }

        public final TextView getTvToVote() {
            return (TextView) this.tvToVote.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull ChatMessageInfo itemInfo, int position) {
            String content;
            String actTopicId;
            String voteEndTime;
            Long longOrNull;
            String voteBeginTime;
            Long longOrNull2;
            AIMMsgCustomContent aIMMsgCustomContent;
            byte[] bArr;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo, position);
            try {
                AIMMsgContent aIMMsgContent = itemInfo.getOrigin().content;
                final PostShareMessage postShareMessage = (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || (bArr = aIMMsgCustomContent.binaryData) == null) ? null : (PostShareMessage) JSON.parseObject(new String(bArr, Charsets.UTF_8), PostShareMessage.class);
                if (postShareMessage != null) {
                    try {
                        final ChatAdapter chatAdapter = this.this$0;
                        if (Intrinsics.areEqual(postShareMessage.getVoicePost(), Boolean.TRUE)) {
                            StringBuilder sb = new StringBuilder();
                            String content2 = postShareMessage.getContent();
                            if (content2 == null) {
                                content2 = "";
                            }
                            sb.append(content2);
                            sb.append(chatAdapter.getContext().getString(R$string.session_voice_text));
                            content = sb.toString();
                        } else {
                            content = postShareMessage.getContent();
                            if (content == null) {
                                content = "";
                            }
                        }
                        ExpressionManagerKt.setExpressionText(getTvPostContent(), content);
                        String coverType = postShareMessage.getCoverType();
                        if (Intrinsics.areEqual(coverType, ShareCoverType.VIDEO.getType())) {
                            ViewGroup.LayoutParams layoutParams = getIvPostImage().getLayoutParams();
                            layoutParams.height = (int) Resource.getDimens(R$dimen.dp_200);
                            getIvPostImage().setLayoutParams(layoutParams);
                            ViewExtensionsKt.visible(getIvPlay());
                        } else if (Intrinsics.areEqual(coverType, ShareCoverType.IMAGE.getType())) {
                            ViewGroup.LayoutParams layoutParams2 = getIvPostImage().getLayoutParams();
                            layoutParams2.height = (int) Resource.getDimens(R$dimen.dp_200);
                            getIvPostImage().setLayoutParams(layoutParams2);
                            ViewExtensionsKt.gone(getIvPlay());
                        } else {
                            ViewGroup.LayoutParams layoutParams3 = getIvPostImage().getLayoutParams();
                            layoutParams3.height = (int) Resource.getDimens(R$dimen.dp_100);
                            getIvPostImage().setLayoutParams(layoutParams3);
                            ViewExtensionsKt.gone(getIvPlay());
                        }
                        String cover = postShareMessage.getCover();
                        String str = (cover == null || !(StringsKt__StringsJVMKt.isBlank(cover) ^ true)) ? null : cover;
                        if (str != null) {
                            ImageViewExtensionsKt.load(getIvPostImage(), str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                        }
                        String avatar = postShareMessage.getAvatar();
                        String str2 = (avatar == null || !(StringsKt__StringsJVMKt.isBlank(avatar) ^ true)) ? null : avatar;
                        if (str2 != null) {
                            ImageViewExtensionsKt.load(getIvPostAvatar(), str2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                        }
                        PostVote postVote = postShareMessage.getPostVote();
                        if (postVote == null || (actTopicId = postVote.getActTopicId()) == null) {
                            actTopicId = "0";
                        }
                        if (Intrinsics.areEqual(actTopicId, "0")) {
                            ViewExtensionsKt.gone(getTvToVote());
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            PostVote postVote2 = postShareMessage.getPostVote();
                            long jLongValue = 0;
                            if (jCurrentTimeMillis < ((postVote2 == null || (voteBeginTime = postVote2.getVoteBeginTime()) == null || (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(voteBeginTime)) == null) ? 0L : longOrNull2.longValue())) {
                                getTvToVote().setText(chatAdapter.getContext().getString(R$string.vote_not_start));
                                getTvToVote().setEnabled(false);
                            } else {
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                PostVote postVote3 = postShareMessage.getPostVote();
                                if (postVote3 != null && (voteEndTime = postVote3.getVoteEndTime()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(voteEndTime)) != null) {
                                    jLongValue = longOrNull.longValue();
                                }
                                if (jCurrentTimeMillis2 > jLongValue) {
                                    getTvToVote().setText(chatAdapter.getContext().getString(R$string.vote_ended));
                                    getTvToVote().setEnabled(false);
                                } else {
                                    getTvToVote().setText(chatAdapter.getContext().getString(R$string.to_vote));
                                    getTvToVote().setEnabled(true);
                                }
                            }
                            ViewExtensionsKt.visible(getTvToVote());
                        }
                        TextView tvPostAvatar = getTvPostAvatar();
                        String nickname = postShareMessage.getNickname();
                        tvPostAvatar.setText(nickname != null ? nickname : "");
                        View clContent = getClContent();
                        if (clContent != null) {
                            ViewExtensionsKt.setOnThrottleClickListener(clContent, new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$SharePostHolder$refresh$1$5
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
                                    String jumpUrl = postShareMessage.getJumpUrl();
                                    if (jumpUrl != null) {
                                        ChatAdapter chatAdapter2 = chatAdapter;
                                        INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                                        if (iNavigator != null) {
                                            Context context = chatAdapter2.getContext();
                                            Uri uri = Uri.parse(jumpUrl);
                                            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                                            iNavigator.openPage(context, uri);
                                        }
                                    }
                                }
                            });
                        }
                        ViewExtensionsKt.setOnThrottleClickListener(getTvToVote(), new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$SharePostHolder$refresh$1$6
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
                                String jumpUrl;
                                PostVote postVote4 = postShareMessage.getPostVote();
                                if (postVote4 == null || (jumpUrl = postVote4.getJumpUrl()) == null) {
                                    return;
                                }
                                ChatAdapter chatAdapter2 = chatAdapter;
                                INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                                if (iNavigator != null) {
                                    Context context = chatAdapter2.getContext();
                                    Uri uri = Uri.parse(jumpUrl);
                                    Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                                    iNavigator.openPage(context, uri);
                                }
                            }
                        });
                    } catch (Exception e) {
                        e = e;
                        Logger.e$default(Logger.INSTANCE, "ChatAdapter", "SharePostHolder parse share post info " + e.getMessage(), null, 4, null);
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$ShareLinkHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;)V", "ivLinkThumb", "Landroid/widget/ImageView;", "getIvLinkThumb", "()Landroid/widget/ImageView;", "ivLinkThumb$delegate", "Lkotlin/Lazy;", "tvLinkContent", "Landroid/widget/TextView;", "getTvLinkContent", "()Landroid/widget/TextView;", "tvLinkContent$delegate", "tvLinkTitle", "getTvLinkTitle", "tvLinkTitle$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nChatAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatAdapter.kt\ncom/tmall/campus/messager/chat/ChatAdapter$ShareLinkHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1393:1\n1#2:1394\n*E\n"})
    public final class ShareLinkHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: ivLinkThumb$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivLinkThumb;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX INFO: renamed from: tvLinkContent$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvLinkContent;

        /* JADX INFO: renamed from: tvLinkTitle$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvLinkTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShareLinkHolder(@NotNull ChatAdapter chatAdapter, View view) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.tvLinkTitle = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareLinkHolder$tvLinkTitle$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_link_title);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvLinkContent = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareLinkHolder$tvLinkContent$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_link_content);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.ivLinkThumb = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareLinkHolder$ivLinkThumb$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_link_thumb);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
        }

        public final TextView getTvLinkTitle() {
            return (TextView) this.tvLinkTitle.getValue();
        }

        public final TextView getTvLinkContent() {
            return (TextView) this.tvLinkContent.getValue();
        }

        public final ImageView getIvLinkThumb() {
            return (ImageView) this.ivLinkThumb.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull ChatMessageInfo itemInfo, int position) {
            AIMMsgCustomContent aIMMsgCustomContent;
            byte[] bArr;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo, position);
            try {
                AIMMsgContent aIMMsgContent = itemInfo.getOrigin().content;
                final LinkShareMessage linkShareMessage = (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || (bArr = aIMMsgCustomContent.binaryData) == null) ? null : (LinkShareMessage) JSON.parseObject(new String(bArr, Charsets.UTF_8), LinkShareMessage.class);
                if (linkShareMessage != null) {
                    final ChatAdapter chatAdapter = this.this$0;
                    TextView tvLinkTitle = getTvLinkTitle();
                    String title = linkShareMessage.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    tvLinkTitle.setText(title);
                    TextView tvLinkContent = getTvLinkContent();
                    String content = linkShareMessage.getContent();
                    tvLinkContent.setText(content != null ? content : "");
                    String thumbImageUrl = linkShareMessage.getThumbImageUrl();
                    String str = (thumbImageUrl == null || !(StringsKt__StringsJVMKt.isBlank(thumbImageUrl) ^ true)) ? null : thumbImageUrl;
                    if (str != null) {
                        ImageViewExtensionsKt.load(getIvLinkThumb(), str, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    }
                    View clContent = getClContent();
                    if (clContent != null) {
                        ViewExtensionsKt.setOnThrottleClickListener(clContent, new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareLinkHolder$refresh$1$3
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
                                String jumpUrl = linkShareMessage.getJumpUrl();
                                if (jumpUrl != null) {
                                    ChatAdapter chatAdapter2 = chatAdapter;
                                    INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                                    if (iNavigator != null) {
                                        Context context = chatAdapter2.getContext();
                                        Uri uri = Uri.parse(jumpUrl);
                                        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                                        iNavigator.openPage(context, uri);
                                    }
                                }
                            }
                        });
                    }
                }
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "ChatAdapter", "ShareLinkHolder parse share link info " + e.getMessage(), null, 4, null);
            }
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$ShareCardHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;)V", "ivCard", "Landroid/widget/ImageView;", "getIvCard", "()Landroid/widget/ImageView;", "ivCard$delegate", "Lkotlin/Lazy;", "tvCardSubtitle", "Landroid/widget/TextView;", "getTvCardSubtitle", "()Landroid/widget/TextView;", "tvCardSubtitle$delegate", "tvCardTitle", "getTvCardTitle", "tvCardTitle$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nChatAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatAdapter.kt\ncom/tmall/campus/messager/chat/ChatAdapter$ShareCardHolder\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,1393:1\n441#2:1394\n441#2:1395\n441#2:1396\n441#2:1397\n*S KotlinDebug\n*F\n+ 1 ChatAdapter.kt\ncom/tmall/campus/messager/chat/ChatAdapter$ShareCardHolder\n*L\n931#1:1394\n933#1:1395\n939#1:1396\n941#1:1397\n*E\n"})
    public final class ShareCardHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: ivCard$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivCard;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX INFO: renamed from: tvCardSubtitle$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvCardSubtitle;

        /* JADX INFO: renamed from: tvCardTitle$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvCardTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShareCardHolder(@NotNull ChatAdapter chatAdapter, View view) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.tvCardTitle = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareCardHolder$tvCardTitle$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_card_title);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvCardSubtitle = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareCardHolder$tvCardSubtitle$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_card_subtitle);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.ivCard = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareCardHolder$ivCard$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_card);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
        }

        public final TextView getTvCardTitle() {
            return (TextView) this.tvCardTitle.getValue();
        }

        public final TextView getTvCardSubtitle() {
            return (TextView) this.tvCardSubtitle.getValue();
        }

        public final ImageView getIvCard() {
            return (ImageView) this.ivCard.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull ChatMessageInfo itemInfo, int position) {
            AIMMsgCustomContent aIMMsgCustomContent;
            byte[] bArr;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo, position);
            try {
                AIMMsgContent aIMMsgContent = itemInfo.getOrigin().content;
                final CardShareMessage cardShareMessage = (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || (bArr = aIMMsgCustomContent.binaryData) == null) ? null : (CardShareMessage) JSON.parseObject(new String(bArr, Charsets.UTF_8), CardShareMessage.class);
                if (cardShareMessage != null) {
                    final ChatAdapter chatAdapter = this.this$0;
                    String action = cardShareMessage.getAction();
                    if (Intrinsics.areEqual(action, ShareCardAction.GIVE.getAction())) {
                        getTvCardTitle().setText(chatAdapter.getContext().getString(R$string.give_a_card, cardShareMessage.getName()));
                        getTvCardTitle().setTextColor(Color.parseColor("#204F3F"));
                        getTvCardSubtitle().setText(chatAdapter.getContext().getString(R$string.get_now));
                        getTvCardSubtitle().setTextColor(Color.parseColor("#7DA195"));
                        View clContent = getClContent();
                        if (clContent != null) {
                            clContent.setBackgroundResource(com.tmall.campus.messager.R$drawable.bg_give_card);
                        }
                    } else if (Intrinsics.areEqual(action, ShareCardAction.REQUEST.getAction())) {
                        getTvCardTitle().setText(chatAdapter.getContext().getString(R$string.request_a_card, cardShareMessage.getName()));
                        getTvCardTitle().setTextColor(Color.parseColor("#20384F"));
                        getTvCardSubtitle().setText(chatAdapter.getContext().getString(R$string.help_me));
                        getTvCardSubtitle().setTextColor(Color.parseColor("#7D89A1"));
                        View clContent2 = getClContent();
                        if (clContent2 != null) {
                            clContent2.setBackgroundResource(com.tmall.campus.messager.R$drawable.bg_request_card);
                        }
                    }
                    View clContent3 = getClContent();
                    if (clContent3 != null) {
                        ViewExtensionsKt.setOnThrottleClickListener(clContent3, new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareCardHolder$refresh$1$1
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
                                String jumpUrl = cardShareMessage.getJumpUrl();
                                if (jumpUrl != null) {
                                    ChatAdapter chatAdapter2 = chatAdapter;
                                    Logger.viewClick$default(Logger.INSTANCE, "Page_chat", BlockEnum.CARD_MESSAGE.getBlock(), null, 4, null);
                                    INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                                    if (iNavigator != null) {
                                        Context context = chatAdapter2.getContext();
                                        Uri uri = Uri.parse(jumpUrl);
                                        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                                        iNavigator.openPage(context, uri);
                                    }
                                }
                            }
                        });
                    }
                    ImageView ivCard = getIvCard();
                    String icon = cardShareMessage.getIcon();
                    if (icon == null) {
                        return;
                    }
                    ImageViewExtensionsKt.load(ivCard, icon, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : com.tmall.campus.messager.R$drawable.ic_collect_card, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "ChatAdapter", "ShareCardHolder parse share card info " + e.getMessage(), null, 4, null);
            }
        }
    }

    /* JADX INFO: compiled from: ChatAdapter.kt */
    @Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0017\u0010\u0014R\u001b\u0010\u0019\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001a\u0010\u0014R\u001b\u0010\u001c\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000b\u001a\u0004\b\u001d\u0010\u0014R\u001b\u0010\u001f\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u000b\u001a\u0004\b \u0010\u0014¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatAdapter$ShareAINoteHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter$BaseChatViewHolder;", "Lcom/tmall/campus/messager/chat/ChatAdapter;", "view", "Landroid/view/View;", "(Lcom/tmall/campus/messager/chat/ChatAdapter;Landroid/view/View;)V", "flHeader", "Landroid/widget/FrameLayout;", "getFlHeader", "()Landroid/widget/FrameLayout;", "flHeader$delegate", "Lkotlin/Lazy;", "ivSourceAvatar", "Landroid/widget/ImageView;", "getIvSourceAvatar", "()Landroid/widget/ImageView;", "ivSourceAvatar$delegate", "tvCourseName", "Landroid/widget/TextView;", "getTvCourseName", "()Landroid/widget/TextView;", "tvCourseName$delegate", "tvDuration", "getTvDuration", "tvDuration$delegate", "tvNoteTitle", "getTvNoteTitle", "tvNoteTitle$delegate", "tvSourceNickname", "getTvSourceNickname", "tvSourceNickname$delegate", "tvSummary", "getTvSummary", "tvSummary$delegate", "refresh", "", "itemInfo", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "position", "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nChatAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatAdapter.kt\ncom/tmall/campus/messager/chat/ChatAdapter$ShareAINoteHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1393:1\n1#2:1394\n*E\n"})
    public final class ShareAINoteHolder extends BaseChatViewHolder {

        /* JADX INFO: renamed from: flHeader$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy flHeader;

        /* JADX INFO: renamed from: ivSourceAvatar$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy ivSourceAvatar;
        public final /* synthetic */ ChatAdapter this$0;

        /* JADX INFO: renamed from: tvCourseName$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvCourseName;

        /* JADX INFO: renamed from: tvDuration$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvDuration;

        /* JADX INFO: renamed from: tvNoteTitle$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvNoteTitle;

        /* JADX INFO: renamed from: tvSourceNickname$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvSourceNickname;

        /* JADX INFO: renamed from: tvSummary$delegate, reason: from kotlin metadata */
        @NotNull
        public final Lazy tvSummary;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShareAINoteHolder(@NotNull ChatAdapter chatAdapter, View view) {
            super(chatAdapter, view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = chatAdapter;
            this.flHeader = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareAINoteHolder$flHeader$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final FrameLayout invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.fl_header);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (FrameLayout) viewFindViewById;
                }
            });
            this.tvNoteTitle = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareAINoteHolder$tvNoteTitle$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_note_title);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvDuration = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareAINoteHolder$tvDuration$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_duration);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvSummary = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareAINoteHolder$tvSummary$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_summary);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.tvCourseName = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareAINoteHolder$tvCourseName$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_course_name);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
            this.ivSourceAvatar = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareAINoteHolder$ivSourceAvatar$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ImageView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.iv_source_avatar);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (ImageView) viewFindViewById;
                }
            });
            this.tvSourceNickname = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareAINoteHolder$tvSourceNickname$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final TextView invoke() {
                    View viewFindViewById = this.this$0.itemView.findViewById(R$id.tv_source_nickname);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    return (TextView) viewFindViewById;
                }
            });
        }

        public final FrameLayout getFlHeader() {
            return (FrameLayout) this.flHeader.getValue();
        }

        public final TextView getTvNoteTitle() {
            return (TextView) this.tvNoteTitle.getValue();
        }

        private final TextView getTvDuration() {
            return (TextView) this.tvDuration.getValue();
        }

        public final TextView getTvSummary() {
            return (TextView) this.tvSummary.getValue();
        }

        public final TextView getTvCourseName() {
            return (TextView) this.tvCourseName.getValue();
        }

        public final ImageView getIvSourceAvatar() {
            return (ImageView) this.ivSourceAvatar.getValue();
        }

        public final TextView getTvSourceNickname() {
            return (TextView) this.tvSourceNickname.getValue();
        }

        @Override // com.tmall.campus.messager.chat.ChatAdapter.BaseChatViewHolder
        public void refresh(@NotNull ChatMessageInfo itemInfo, int position) {
            String str;
            AIMMsgCustomContent aIMMsgCustomContent;
            byte[] bArr;
            Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
            super.refresh(itemInfo, position);
            try {
                AIMMsgContent aIMMsgContent = itemInfo.getOrigin().content;
                final AINoteShareMessage aINoteShareMessage = (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || (bArr = aIMMsgCustomContent.binaryData) == null) ? null : (AINoteShareMessage) JSON.parseObject(new String(bArr, Charsets.UTF_8), AINoteShareMessage.class);
                if (aINoteShareMessage != null) {
                    final ChatAdapter chatAdapter = this.this$0;
                    TextView tvNoteTitle = getTvNoteTitle();
                    String title = aINoteShareMessage.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    tvNoteTitle.setText(title);
                    TextView tvSummary = getTvSummary();
                    String summary = aINoteShareMessage.getSummary();
                    if (summary == null) {
                        summary = "";
                    }
                    tvSummary.setText(summary);
                    TextView tvCourseName = getTvCourseName();
                    String groupName = aINoteShareMessage.getGroupName();
                    tvCourseName.setText(groupName != null ? groupName : "");
                    String sourceNickname = aINoteShareMessage.getSourceNickname();
                    if (sourceNickname != null) {
                        getTvSourceNickname().setText(Resource.getString(com.tmall.campus.p1499ui.R$string.ai_note_source, sourceNickname));
                    }
                    String color = aINoteShareMessage.getColor();
                    if (!(!(color == null || color.length() == 0))) {
                        color = null;
                    }
                    if (color == null) {
                        color = "#FF485E";
                    }
                    try {
                        Drawable background = getFlHeader().getBackground();
                        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                        if (gradientDrawable == null) {
                            gradientDrawable = new GradientDrawable();
                            getFlHeader().setBackground(gradientDrawable);
                        }
                        gradientDrawable.setColor(Resource.safeParseColor$default(Resource.INSTANCE, color, 0, 2, null));
                        gradientDrawable.setCornerRadii(new float[]{chatAdapter.dp8f, chatAdapter.dp8f, chatAdapter.dp8f, chatAdapter.dp8f, 0.0f, 0.0f, 0.0f, 0.0f});
                    } catch (IllegalArgumentException unused) {
                    }
                    getTvDuration().setCompoundDrawablesWithIntrinsicBounds(com.tmall.campus.messager.R$drawable.message_ai_note_audio, 0, 0, 0);
                    getTvDuration().setCompoundDrawablePadding(chatAdapter.dp2);
                    Long audioDurationMs = aINoteShareMessage.getAudioDurationMs();
                    long jLongValue = audioDurationMs != null ? audioDurationMs.longValue() : 0L;
                    if (jLongValue > 0) {
                        int i = (int) (jLongValue / 1000);
                        int i2 = i / 3600;
                        int i3 = (i % 3600) / 60;
                        int i4 = i % 60;
                        TextView tvDuration = getTvDuration();
                        if (i2 > 0) {
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            str = String.format(Locale.US, "%d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}, 3));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                            str = String.format(Locale.US, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i3), Integer.valueOf(i4)}, 2));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        }
                        tvDuration.setText(str);
                        ViewExtensionsKt.visible(getTvDuration());
                    } else {
                        ViewExtensionsKt.gone(getTvDuration());
                    }
                    String sourceAvatar = aINoteShareMessage.getSourceAvatar();
                    String str2 = (sourceAvatar == null || !(StringsKt__StringsJVMKt.isBlank(sourceAvatar) ^ true)) ? null : sourceAvatar;
                    if (str2 != null) {
                        ImageViewExtensionsKt.load(getIvSourceAvatar(), str2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                    }
                    View clContent = getClContent();
                    if (clContent != null) {
                        ViewExtensionsKt.setOnThrottleClickListener(clContent, new Function0<Unit>() { // from class: com.tmall.campus.messager.chat.ChatAdapter$ShareAINoteHolder$refresh$1$4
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
                                String jumpUrl = aINoteShareMessage.getJumpUrl();
                                if (jumpUrl != null) {
                                    ChatAdapter chatAdapter2 = chatAdapter;
                                    INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                                    if (iNavigator != null) {
                                        Context context = chatAdapter2.getContext();
                                        Uri uri = Uri.parse(jumpUrl);
                                        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                                        iNavigator.openPage(context, uri);
                                    }
                                }
                            }
                        });
                    }
                }
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "ChatAdapter", "ShareAINoteHolder parse ainote info " + e.getMessage(), null, 4, null);
            }
        }
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public int getItemViewType(int position, @NotNull List<? extends ChatMessageInfo> list) {
        AIMMsgCustomContent aIMMsgCustomContent;
        Intrinsics.checkNotNullParameter(list, "list");
        ChatMessageInfo item = getItem(position);
        int i = 0;
        if (item == null) {
            return 0;
        }
        if (item.getOrigin().isRecall) {
            i = 100;
        } else if (item.getOrigin().content.contentType == AIMMsgContentType.CONTENT_TYPE_TEXT) {
            i = 10;
        } else if (item.getOrigin().content.contentType == AIMMsgContentType.CONTENT_TYPE_IMAGE) {
            i = 20;
        } else if (item.getOrigin().content.contentType == AIMMsgContentType.CONTENT_TYPE_VIDEO) {
            i = 30;
        } else if (item.getOrigin().content.contentType == AIMMsgContentType.CONTENT_TYPE_AUDIO) {
            i = 120;
        } else if (item.isServerTipMessage()) {
            i = 40;
        } else if (item.isOrderMessage()) {
            i = 50;
        } else if (item.isFlowerMessage()) {
            i = 60;
        } else if (item.isSharePostMessage()) {
            i = 70;
        } else if (item.isShareLinkMessage()) {
            i = 80;
        } else if (item.isShareCardMessage()) {
            i = 90;
        } else if (item.isShareAINoteMessage()) {
            i = 130;
        } else if (item.isAIThinkingMessage()) {
            i = 110;
        } else if (item.getOrigin().content.contentType == AIMMsgContentType.CONTENT_TYPE_CUSTOM && (aIMMsgCustomContent = item.getOrigin().content.customContent) != null) {
            i = aIMMsgCustomContent.type;
        }
        return item.isSelf() ? i + 1 : i;
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    @NotNull
    public BaseChatViewHolder onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_unkown, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new UnknownViewHolder(this, viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_unkown_self, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new UnknownViewHolder(this, viewInflate2);
        }
        if (viewType == 40) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_server_tip, parent, false);
            Intrinsics.checkNotNull(viewInflate3);
            return new ServerTipHolder(this, viewInflate3);
        }
        if (viewType == 110) {
            View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_ai_think, parent, false);
            Intrinsics.checkNotNull(viewInflate4);
            return new AIThinkingHolder(this, viewInflate4);
        }
        if (viewType == 120) {
            View viewInflate5 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_audio, parent, false);
            Intrinsics.checkNotNull(viewInflate5);
            return new AudioHolder(this, viewInflate5, false, 2, null);
        }
        if (viewType == 121) {
            View viewInflate6 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_audio_self, parent, false);
            Intrinsics.checkNotNull(viewInflate6);
            return new AudioHolder(this, viewInflate6, true);
        }
        if (viewType == 130) {
            View viewInflate7 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_share_ainote, parent, false);
            Intrinsics.checkNotNull(viewInflate7);
            return new ShareAINoteHolder(this, viewInflate7);
        }
        if (viewType == 131) {
            View viewInflate8 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_share_ainote_self, parent, false);
            Intrinsics.checkNotNull(viewInflate8);
            return new ShareAINoteHolder(this, viewInflate8);
        }
        if (viewType == 10000 || viewType == 10001) {
            View viewInflate9 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_label, parent, false);
            Intrinsics.checkNotNull(viewInflate9);
            return new LabelHolder(this, viewInflate9);
        }
        if (viewType == 10) {
            View viewInflate10 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_text, parent, false);
            Intrinsics.checkNotNull(viewInflate10);
            return new AIAskTextViewHolder(this, viewInflate10);
        }
        if (viewType == 11) {
            View viewInflate11 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_text_self, parent, false);
            Intrinsics.checkNotNull(viewInflate11);
            return new TextViewHolder(this, viewInflate11);
        }
        if (viewType == 20) {
            View viewInflate12 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_image, parent, false);
            Intrinsics.checkNotNull(viewInflate12);
            return new ImageViewHolder(this, viewInflate12, false, 2, null);
        }
        if (viewType == 21) {
            View viewInflate13 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_image_self, parent, false);
            Intrinsics.checkNotNull(viewInflate13);
            return new ImageViewHolder(this, viewInflate13, true);
        }
        if (viewType == 30) {
            View viewInflate14 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_video, parent, false);
            Intrinsics.checkNotNull(viewInflate14);
            return new VideoHolder(this, viewInflate14, false, 2, null);
        }
        if (viewType == 31) {
            View viewInflate15 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_video_self, parent, false);
            Intrinsics.checkNotNull(viewInflate15);
            return new VideoHolder(this, viewInflate15, true);
        }
        if (viewType == 50) {
            View viewInflate16 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_order_msg, parent, false);
            Intrinsics.checkNotNull(viewInflate16);
            return new OrderViewHolder(this, viewInflate16);
        }
        if (viewType == 51) {
            View viewInflate17 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_order_msg_self, parent, false);
            Intrinsics.checkNotNull(viewInflate17);
            return new OrderViewHolder(this, viewInflate17);
        }
        if (viewType == 60) {
            View viewInflate18 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_flower_tip, parent, false);
            Intrinsics.checkNotNull(viewInflate18);
            return new FlowerHolder(this, viewInflate18, false, 2, null);
        }
        if (viewType == 61) {
            View viewInflate19 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_flower_tip_self, parent, false);
            Intrinsics.checkNotNull(viewInflate19);
            return new FlowerHolder(this, viewInflate19, true);
        }
        if (viewType == 70) {
            View viewInflate20 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_share_post, parent, false);
            Intrinsics.checkNotNull(viewInflate20);
            return new SharePostHolder(this, viewInflate20);
        }
        if (viewType == 71) {
            View viewInflate21 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_share_post_self, parent, false);
            Intrinsics.checkNotNull(viewInflate21);
            return new SharePostHolder(this, viewInflate21);
        }
        if (viewType == 80) {
            View viewInflate22 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_share_link, parent, false);
            Intrinsics.checkNotNull(viewInflate22);
            return new ShareLinkHolder(this, viewInflate22);
        }
        if (viewType == 81) {
            View viewInflate23 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_share_link_self, parent, false);
            Intrinsics.checkNotNull(viewInflate23);
            return new ShareLinkHolder(this, viewInflate23);
        }
        if (viewType == 90) {
            View viewInflate24 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_share_card, parent, false);
            Intrinsics.checkNotNull(viewInflate24);
            return new ShareCardHolder(this, viewInflate24);
        }
        if (viewType == 91) {
            View viewInflate25 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_share_card_self, parent, false);
            Intrinsics.checkNotNull(viewInflate25);
            return new ShareCardHolder(this, viewInflate25);
        }
        if (viewType == 100 || viewType == 101) {
            View viewInflate26 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_label, parent, false);
            Intrinsics.checkNotNull(viewInflate26);
            return new RecallViewHolder(this, viewInflate26);
        }
        View viewInflate27 = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_chat_unkown, parent, false);
        Intrinsics.checkNotNull(viewInflate27);
        return new UnknownViewHolder(this, viewInflate27);
    }

    @Override // com.tmall.campus.p1499ui.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NotNull BaseChatViewHolder holder, int position, @Nullable ChatMessageInfo item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ChatMessageInfo item2 = getItem(position);
        if (item2 == null) {
            return;
        }
        holder.refresh(item2, position);
    }

    public final void onAudioClick(String path, AudioHolder holder) {
        if (Intrinsics.areEqual(this.currentPlayingHolder, holder) && com.tmall.common.community.MediaPlayer.INSTANCE.getInstance().getIsPlaying()) {
            stopAudioPlayback();
            return;
        }
        stopAudioPlayback();
        this.currentPlayingHolder = holder;
        com.tmall.common.community.MediaPlayer.playAudio$default(getAudioMediaPlayer(), path, false, 2, null);
    }

    public final com.tmall.common.community.MediaPlayer getAudioMediaPlayer() {
        com.tmall.common.community.MediaPlayer companion = com.tmall.common.community.MediaPlayer.INSTANCE.getInstance();
        companion.setPlaybackListener(new MediaPlayer.PlaybackListener() { // from class: com.tmall.campus.messager.chat.ChatAdapter$getAudioMediaPlayer$1$1
            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackStart() {
                ChatAdapter.AudioHolder audioHolder = this.this$0.currentPlayingHolder;
                if (audioHolder != null) {
                    audioHolder.showPlayingState();
                }
            }

            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackError(@NotNull String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                ChatAdapter.AudioHolder audioHolder = this.this$0.currentPlayingHolder;
                if (audioHolder != null) {
                    audioHolder.showIdleState();
                }
                this.this$0.currentPlayingHolder = null;
            }

            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackPause() {
                ChatAdapter.AudioHolder audioHolder = this.this$0.currentPlayingHolder;
                if (audioHolder != null) {
                    audioHolder.showIdleState();
                }
            }

            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackResume() {
                ChatAdapter.AudioHolder audioHolder = this.this$0.currentPlayingHolder;
                if (audioHolder != null) {
                    audioHolder.showPlayingState();
                }
            }

            @Override // com.tmall.common.community.MediaPlayer.PlaybackListener
            public void onPlaybackComplete() {
                ChatAdapter.AudioHolder audioHolder = this.this$0.currentPlayingHolder;
                if (audioHolder != null) {
                    audioHolder.showIdleState();
                }
                this.this$0.currentPlayingHolder = null;
            }
        });
        return companion;
    }

    public final void stopAudioPlayback() {
        com.tmall.common.community.MediaPlayer.INSTANCE.getInstance().stop();
        AudioHolder audioHolder = this.currentPlayingHolder;
        if (audioHolder != null) {
            audioHolder.showIdleState();
        }
        this.currentPlayingHolder = null;
    }

    public final void releaseAudioPlayer() {
        stopAudioPlayback();
    }

    public final void addAIThinkingMessage() {
        if (this.aiThinkingMessageId != null) {
            return;
        }
        AIMMessage aIMMessageCreateFakeAIThinkingMessage = createFakeAIThinkingMessage();
        ChatMessageInfo chatMessageInfo = new ChatMessageInfo(null, "", null, null, null, false, null, aIMMessageCreateFakeAIThinkingMessage);
        this.aiThinkingMessageId = aIMMessageCreateFakeAIThinkingMessage.localid;
        add(chatMessageInfo);
    }

    public final void removeAIThinkingMessage() {
        ChatMessageInfo chatMessageInfoPrevious;
        String str = this.aiThinkingMessageId;
        if (str == null) {
            return;
        }
        List<ChatMessageInfo> items = getItems();
        ListIterator<ChatMessageInfo> listIterator = items.listIterator(items.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                chatMessageInfoPrevious = null;
                break;
            } else {
                chatMessageInfoPrevious = listIterator.previous();
                if (Intrinsics.areEqual(chatMessageInfoPrevious.getOrigin().localid, str)) {
                    break;
                }
            }
        }
        ChatMessageInfo chatMessageInfo = chatMessageInfoPrevious;
        if (chatMessageInfo == null) {
            return;
        }
        this.aiThinkingMessageId = null;
        remove(chatMessageInfo);
    }

    public final AIMMessage createFakeAIThinkingMessage() {
        AIMMessage aIMMessage = new AIMMessage();
        aIMMessage.localid = "ai_thinking_" + System.currentTimeMillis();
        aIMMessage.createdAt = System.currentTimeMillis();
        aIMMessage.isRead = true;
        AIMMsgCustomContent aIMMsgCustomContent = new AIMMsgCustomContent();
        aIMMsgCustomContent.type = 1000;
        AIMMsgContent aIMMsgContent = new AIMMsgContent();
        aIMMsgContent.customContent = aIMMsgCustomContent;
        aIMMsgContent.contentType = AIMMsgContentType.CONTENT_TYPE_CUSTOM;
        aIMMessage.content = aIMMsgContent;
        return aIMMessage;
    }
}
