package com.tmall.campus.messager.chat;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.dingpaas.aim.AIMConvService;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMMsgContent;
import com.alibaba.dingpaas.aim.AIMMsgContentType;
import com.alibaba.dingpaas.aim.AIMMsgCustomContent;
import com.alibaba.dingpaas.aim.AIMMsgImageContent;
import com.alibaba.dingpaas.aim.AIMMsgService;
import com.alibaba.dingpaas.aim.AIMMsgTextContent;
import com.alibaba.dingpaas.aim.AIMMsgVideoContent;
import com.alibaba.fastjson.JSON;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.LazyHeaders;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.chat.bean.ChatMessageInfo;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import com.tmall.campus.messager.service.api.CustomerServiceApiRepository;
import com.tmall.campus.messager.service.api.CustomerServiceInfo;
import com.tmall.campus.messager.service.api.OrderResponses;
import com.tmall.campus.p1494im.DingPaaS;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.bean.PostInfo;
import com.tmall.campus.p1499ui.bean.PostUserInfo;
import com.tmall.campus.p1499ui.enums.CommunitySourceType;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.route.share.PostShareMessage;
import com.tmall.campus.route.share.PostVote;
import com.tmall.campus.route.share.ShareCoverType;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserInfo;
import com.tmall.campus.utils.DateUtil;
import com.tmall.campus.utils.TimeUtils;
import com.tmall.campus.utils.UserCookieKV;
import com.tmall.campus.utils.extensions.RecyclerViewExtensionsKt;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\bS\u0010,J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014¢\u0006\u0004\b\u0014\u0010\u0013J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b \u0010!J%\u0010$\u001a\u00020\u00182\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b$\u0010%J%\u0010)\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u00032\u0006\u0010(\u001a\u00020'2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010,J!\u00100\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010/\u001a\u0004\u0018\u00010-¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u00052\u0006\u00102\u001a\u00020\r¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u00010'¢\u0006\u0004\b6\u00107J\u001d\u0010:\u001a\u00020\u00182\u0006\u00109\u001a\u0002082\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b:\u0010;J$\u0010?\u001a\u00020\u00052\b\u0010<\u001a\u0004\u0018\u00010\n2\b\u0010>\u001a\u0004\u0018\u00010=H\u0082@¢\u0006\u0004\b?\u0010@J\u001f\u0010C\u001a\u00020\r2\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020\nH\u0002¢\u0006\u0004\bC\u0010DR\u0018\u0010E\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010FR\u0016\u00102\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010HR#\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t0I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR'\u0010P\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010O\u0018\u00010N0I8\u0006¢\u0006\f\n\u0004\bP\u0010K\u001a\u0004\b6\u0010MR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u00020\r0I8\u0006¢\u0006\f\n\u0004\bQ\u0010K\u001a\u0004\bR\u0010M¨\u0006T"}, m86443d2 = {"Lcom/tmall/campus/messager/chat/ChatViewModel;", "Lcom/tmall/campus/messager/chat/BaseChatViewModel;", "Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;", "", "draft", "", "updateDraft$biz_messager_release", "(Ljava/lang/String;)V", "updateDraft", "", "Lcom/alibaba/dingpaas/aim/AIMMessage;", LiveConfigKey.ORIGIN, "previous", "", ProtocolConst.KEY_HAS_MORE, "transform", "(Ljava/util/List;Lcom/alibaba/dingpaas/aim/AIMMessage;Z)Ljava/util/List;", "list", "onNewMessage", "(Ljava/util/List;)V", "onFirstPageOrNew", "message", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lkotlinx/coroutines/Job;", "resendMessage", "(Lcom/tmall/campus/messager/chat/bean/ChatMessageInfo;Landroidx/fragment/app/FragmentManager;)Lkotlinx/coroutines/Job;", "text", "sendTextMessage", "(Ljava/lang/String;Landroidx/fragment/app/FragmentManager;)Lkotlinx/coroutines/Job;", "Lcom/tmall/campus/messager/service/api/OrderResponses;", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "sendOrderMessage", "(Lcom/tmall/campus/messager/service/api/OrderResponses;Landroidx/fragment/app/FragmentManager;)Lkotlinx/coroutines/Job;", "Lcom/luck/picture/lib/entity/LocalMedia;", "uriList", "sendImageMessage", "(Ljava/util/List;Landroidx/fragment/app/FragmentManager;)Lkotlinx/coroutines/Job;", "audioPath", "", "duration", "sendAudioMessage", "(Ljava/lang/String;JLandroidx/fragment/app/FragmentManager;)Lkotlinx/coroutines/Job;", "scrollToNewestMessage", "()V", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "self", "other", "updateUserExt", "(Lcom/tmall/campus/route/bean/ExtUserInfo;Lcom/tmall/campus/route/bean/ExtUserInfo;)V", "useLocalUserAvatar", "setUseLocalUserAvatar", "(Z)V", "outShopId", "getCustomerServiceInfo", "(Ljava/lang/Long;)V", "Lcom/tmall/campus/ui/bean/PostInfo;", "postInfo", "sendPostToChat", "(Lcom/tmall/campus/ui/bean/PostInfo;Landroidx/fragment/app/FragmentManager;)Lkotlinx/coroutines/Job;", "targetMessage", "Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;", "errorMessageInfo", "onSend", "(Lcom/alibaba/dingpaas/aim/AIMMessage;Lcom/tmall/campus/messager/chat/bean/ErrorMessageInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m1", "m2", "isSameMessage", "(Lcom/alibaba/dingpaas/aim/AIMMessage;Lcom/alibaba/dingpaas/aim/AIMMessage;)Z", "selfUserExtInfo", "Lcom/tmall/campus/route/bean/ExtUserInfo;", "otherUserExtInfo", "Z", "Landroidx/lifecycle/MutableLiveData;", "newData", "Landroidx/lifecycle/MutableLiveData;", "getNewData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/apicenter/bean/BaseResponse;", "Lcom/tmall/campus/messager/service/api/CustomerServiceInfo;", "customerServiceInfo", "showFlowerAnim", "getShowFlowerAnim", "<init>", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nChatViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatViewModel.kt\ncom/tmall/campus/messager/chat/ChatViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,289:1\n1549#2:290\n1620#2,2:291\n1622#2:294\n1#3:293\n*S KotlinDebug\n*F\n+ 1 ChatViewModel.kt\ncom/tmall/campus/messager/chat/ChatViewModel\n*L\n60#1:290\n60#1:291,2\n60#1:294\n*E\n"})
public class ChatViewModel extends BaseChatViewModel<ChatMessageInfo> {

    @Nullable
    public ExtUserInfo otherUserExtInfo;

    @Nullable
    public ExtUserInfo selfUserExtInfo;
    public boolean useLocalUserAvatar;

    @NotNull
    public final MutableLiveData<List<ChatMessageInfo>> newData = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<BaseResponse<CustomerServiceInfo>> customerServiceInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Boolean> showFlowerAnim = new MutableLiveData<>();

    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AIMMsgContentType.values().length];
            try {
                iArr[AIMMsgContentType.CONTENT_TYPE_IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AIMMsgContentType.CONTENT_TYPE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final MutableLiveData<List<ChatMessageInfo>> getNewData() {
        return this.newData;
    }

    @NotNull
    public final MutableLiveData<BaseResponse<CustomerServiceInfo>> getCustomerServiceInfo() {
        return this.customerServiceInfo;
    }

    @NotNull
    public final MutableLiveData<Boolean> getShowFlowerAnim() {
        return this.showFlowerAnim;
    }

    public final void updateDraft$biz_messager_release(@NotNull String draft) {
        String cid;
        Intrinsics.checkNotNullParameter(draft, "draft");
        AIMConvService sessionConvService = DingPaaS.INSTANCE.getSessionConvService();
        if (sessionConvService == null || (cid = getCid()) == null) {
            return;
        }
        sessionConvService.updateDraftMessage(cid, draft, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    @Override // com.tmall.campus.messager.chat.BaseChatViewModel
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<ChatMessageInfo> transform(@NotNull List<AIMMessage> origin, @Nullable AIMMessage previous, boolean hasMore) {
        String str;
        AIMMsgTextContent aIMMsgTextContent;
        String str2;
        AIMMsgImageContent aIMMsgImageContent;
        String thumbnailUrl;
        AIMMsgImageContent aIMMsgImageContent2;
        String localPath;
        String str3;
        ArrayList arrayList;
        GlideUrl glideUrl;
        int i;
        String str4;
        String timeFormatText$default;
        boolean zContains$default;
        HashMap<String, String> map;
        ErrorMessageInfo errorMessageInfo;
        String avatar;
        String str5;
        Object obj;
        AIMMsgContent aIMMsgContent;
        AIMMsgVideoContent aIMMsgVideoContent;
        AIMMsgContent aIMMsgContent2;
        AIMMsgVideoContent aIMMsgVideoContent2;
        Intrinsics.checkNotNullParameter(origin, "origin");
        UserCenter userCenter = UserCenter.INSTANCE;
        String uIDSync = userCenter.getUIDSync();
        UserCookieKV userCookieKV = UserCookieKV.INSTANCE;
        Intrinsics.checkNotNull(uIDSync);
        String cookie = userCookieKV.getCookie(uIDSync);
        UserInfo value = userCenter.getUserLiveData().getValue();
        String avatarUrl = value != null ? value.getAvatarUrl() : null;
        List<AIMMessage> list = origin;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        AIMMessage aIMMessage = previous;
        for (AIMMessage aIMMessage2 : list) {
            Long lValueOf = aIMMessage != null ? Long.valueOf(aIMMessage.createdAt) : null;
            AIMMsgCustomContent aIMMsgCustomContent = aIMMessage2.content.customContent;
            if (aIMMsgCustomContent == null || (str2 = aIMMsgCustomContent.title) == null) {
                AIMMsgContent aIMMsgContent3 = aIMMessage2.content;
                if (aIMMsgContent3 == null || (aIMMsgTextContent = aIMMsgContent3.textContent) == null) {
                    str = null;
                } else {
                    str2 = aIMMsgTextContent.text;
                    str = str2;
                }
            } else {
                Intrinsics.checkNotNull(str2);
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 != null) {
                    str = str2;
                }
            }
            AIMMsgContentType aIMMsgContentType = aIMMessage2.content.contentType;
            int i2 = aIMMsgContentType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[aIMMsgContentType.ordinal()];
            if (i2 != 1) {
                thumbnailUrl = (i2 != 2 || (aIMMsgContent2 = aIMMessage2.content) == null || (aIMMsgVideoContent2 = aIMMsgContent2.videoContent) == null) ? null : aIMMsgVideoContent2.getCoverUrl();
            } else {
                AIMMsgContent aIMMsgContent4 = aIMMessage2.content;
                if (aIMMsgContent4 != null && (aIMMsgImageContent = aIMMsgContent4.imageContent) != null) {
                    thumbnailUrl = aIMMsgImageContent.getThumbnailUrl();
                }
            }
            GlideUrl glideUrl2 = (thumbnailUrl == null || thumbnailUrl.length() == 0 || cookie.length() <= 0) ? null : new GlideUrl(thumbnailUrl, new LazyHeaders.Builder().addHeader("Cookie", "dd_sid=" + cookie).build());
            AIMMsgContentType aIMMsgContentType2 = aIMMessage2.content.contentType;
            int i3 = aIMMsgContentType2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[aIMMsgContentType2.ordinal()];
            if (i3 != 1) {
                if (i3 == 2 && (aIMMsgContent = aIMMessage2.content) != null && (aIMMsgVideoContent = aIMMsgContent.videoContent) != null) {
                    localPath = aIMMsgVideoContent.getCoverLocalPath();
                    str3 = localPath;
                }
                str3 = null;
            } else {
                AIMMsgContent aIMMsgContent5 = aIMMessage2.content;
                if (aIMMsgContent5 != null && (aIMMsgImageContent2 = aIMMsgContent5.imageContent) != null) {
                    localPath = aIMMsgImageContent2.getLocalPath();
                    str3 = localPath;
                }
                str3 = null;
            }
            if (hasMore || lValueOf != null) {
                if (lValueOf != null) {
                    TimeUtils timeUtils = TimeUtils.INSTANCE;
                    arrayList = arrayList2;
                    long jLongValue = lValueOf.longValue();
                    glideUrl = glideUrl2;
                    i = timeUtils.isThan5Minutes(jLongValue, aIMMessage2.createdAt) ? 2 : 2;
                } else {
                    arrayList = arrayList2;
                    glideUrl = glideUrl2;
                }
                str4 = null;
                timeFormatText$default = null;
                String uid = aIMMessage2.sender.uid;
                Intrinsics.checkNotNullExpressionValue(uid, "uid");
                zContains$default = StringsKt__StringsKt.contains$default((CharSequence) uid, (CharSequence) uIDSync, false, i, (Object) str4);
                map = aIMMessage2.localExtension;
                if (map != null || (str5 = map.get(ErrorMessageInfo.KEY)) == null) {
                    errorMessageInfo = str4;
                } else {
                    Intrinsics.checkNotNull(str5);
                    if (str5.length() <= 0) {
                        str5 = str4;
                    }
                    if (str5 != null) {
                        try {
                            obj = (ErrorMessageInfo) JSON.parseObject(str5, ErrorMessageInfo.class);
                        } catch (Exception unused) {
                            obj = str4;
                        }
                        errorMessageInfo = obj;
                    }
                }
                if (this.useLocalUserAvatar) {
                    ExtUserInfo extUserInfo = this.selfUserExtInfo;
                    avatar = extUserInfo != null ? extUserInfo.getAvatar() : str4;
                } else {
                    avatar = avatarUrl;
                }
                if (!zContains$default) {
                    ExtUserInfo extUserInfo2 = this.otherUserExtInfo;
                    avatar = extUserInfo2 != null ? extUserInfo2.getAvatar() : str4;
                }
                if (avatar == null) {
                    avatar = UserCenter.INSTANCE.getDefaultAvatar();
                } else {
                    if (avatar.length() <= 0) {
                        avatar = str4;
                    }
                    if (avatar == null) {
                    }
                }
                ChatMessageInfo chatMessageInfo = new ChatMessageInfo(avatar, str, glideUrl, str3, timeFormatText$default, zContains$default, errorMessageInfo, aIMMessage2);
                ArrayList arrayList3 = arrayList;
                arrayList3.add(chatMessageInfo);
                arrayList2 = arrayList3;
                aIMMessage = aIMMessage2;
            } else {
                arrayList = arrayList2;
                glideUrl = glideUrl2;
            }
            i = 2;
            str4 = null;
            timeFormatText$default = DateUtil.getTimeFormatText$default(DateUtil.INSTANCE, new Date(aIMMessage2.createdAt), false, 2, null);
            String uid2 = aIMMessage2.sender.uid;
            Intrinsics.checkNotNullExpressionValue(uid2, "uid");
            zContains$default = StringsKt__StringsKt.contains$default((CharSequence) uid2, (CharSequence) uIDSync, false, i, (Object) str4);
            map = aIMMessage2.localExtension;
            if (map != null) {
                errorMessageInfo = str4;
            }
            if (this.useLocalUserAvatar) {
            }
            if (!zContains$default) {
            }
            if (avatar == null) {
            }
            ChatMessageInfo chatMessageInfo2 = new ChatMessageInfo(avatar, str, glideUrl, str3, timeFormatText$default, zContains$default, errorMessageInfo, aIMMessage2);
            ArrayList arrayList32 = arrayList;
            arrayList32.add(chatMessageInfo2);
            arrayList2 = arrayList32;
            aIMMessage = aIMMessage2;
        }
        return arrayList2;
    }

    @Override // com.tmall.campus.messager.chat.BaseChatViewModel
    public void onNewMessage(@NotNull List<ChatMessageInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.newData.setValue(list);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.ChatViewModel$onFirstPageOrNew$1 */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.ChatViewModel$onFirstPageOrNew$1", m86453f = "ChatViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nChatViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatViewModel.kt\ncom/tmall/campus/messager/chat/ChatViewModel$onFirstPageOrNew$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,289:1\n1#2:290\n*E\n"})
    public static final class C225131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<ChatMessageInfo> $list;
        int label;
        final /* synthetic */ ChatViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225131(List<ChatMessageInfo> list, ChatViewModel chatViewModel, Continuation<? super C225131> continuation) {
            super(2, continuation);
            this.$list = list;
            this.this$0 = chatViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C225131(this.$list, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object next;
            String str;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Iterator<T> it = this.$list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ChatMessageInfo chatMessageInfo = (ChatMessageInfo) next;
                if (!chatMessageInfo.isSelf() && !chatMessageInfo.getOrigin().isRead && chatMessageInfo.isFlowerMessage()) {
                    break;
                }
            }
            ChatMessageInfo chatMessageInfo2 = (ChatMessageInfo) next;
            if (chatMessageInfo2 != null) {
                this.this$0.getShowFlowerAnim().postValue(Boxing.boxBoolean(true));
                AIMMsgService messageService = DingPaaS.INSTANCE.getMessageService();
                if (messageService != null && (str = chatMessageInfo2.getOrigin().cid) != null) {
                    String[] strArr = new String[1];
                    String str2 = chatMessageInfo2.getOrigin().mid;
                    if (str2 == null) {
                        return Unit.INSTANCE;
                    }
                    strArr[0] = str2;
                    messageService.updateMessageToRead(str, CollectionsKt__CollectionsKt.arrayListOf(strArr));
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.messager.chat.BaseChatViewModel
    public void onFirstPageOrNew(@NotNull List<ChatMessageInfo> list) {
        ChatAdapter chatAdapter;
        Intrinsics.checkNotNullParameter(list, "list");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225131(list, this, null), 3, null);
        ChatMessageInfo chatMessageInfo = (ChatMessageInfo) CollectionsKt___CollectionsKt.lastOrNull((List) list);
        if (chatMessageInfo != null && chatMessageInfo.needAiThink()) {
            BaseQuickAdapter<ChatMessageInfo, ? extends RecyclerView.ViewHolder> adapter = getAdapter();
            chatAdapter = adapter instanceof ChatAdapter ? (ChatAdapter) adapter : null;
            if (chatAdapter != null) {
                chatAdapter.addAIThinkingMessage();
                return;
            }
            return;
        }
        BaseQuickAdapter<ChatMessageInfo, ? extends RecyclerView.ViewHolder> adapter2 = getAdapter();
        chatAdapter = adapter2 instanceof ChatAdapter ? (ChatAdapter) adapter2 : null;
        if (chatAdapter != null) {
            chatAdapter.removeAIThinkingMessage();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.ChatViewModel$resendMessage$1 */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.ChatViewModel$resendMessage$1", m86453f = "ChatViewModel.kt", m86454i = {0}, m86455l = {122, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME}, m86456m = "invokeSuspend", m86457n = {"targetMessage"}, m86458s = {"L$0"})
    public static final class C225151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentManager $fragmentManager;
        final /* synthetic */ ChatMessageInfo $message;
        Object L$0;
        int label;
        final /* synthetic */ ChatViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225151(ChatMessageInfo chatMessageInfo, FragmentManager fragmentManager, ChatViewModel chatViewModel, Continuation<? super C225151> continuation) {
            super(2, continuation);
            this.$message = chatMessageInfo;
            this.$fragmentManager = fragmentManager;
            this.this$0 = chatViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C225151(this.$message, this.$fragmentManager, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            AIMMessage origin;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                origin = this.$message.getOrigin();
                MessageSender messageSender = MessageSender.INSTANCE;
                FragmentManager fragmentManager = this.$fragmentManager;
                this.L$0 = origin;
                this.label = 1;
                obj = messageSender.resendMessage(origin, fragmentManager, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                origin = (AIMMessage) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ErrorMessageInfo errorMessageInfo = (ErrorMessageInfo) obj;
            List<ChatMessageInfo> items = this.this$0.getAdapter().getItems();
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            int size = items.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                if (this.this$0.isSameMessage(origin, items.get(i2).getOrigin())) {
                    intRef.element = i2;
                    break;
                }
                i2++;
            }
            int i3 = intRef.element;
            if (i3 < 0 || i3 >= items.size()) {
                return Unit.INSTANCE;
            }
            ChatMessageInfo chatMessageInfo = items.get(intRef.element);
            chatMessageInfo.setErrorMessage(errorMessageInfo);
            chatMessageInfo.setOrigin(origin);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, intRef, chatMessageInfo, null);
            this.L$0 = null;
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.messager.chat.ChatViewModel$resendMessage$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: ChatViewModel.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.ChatViewModel$resendMessage$1$1", m86453f = "ChatViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.IntRef $targetIndex;
            final /* synthetic */ ChatMessageInfo $targetItem;
            int label;
            final /* synthetic */ ChatViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ChatViewModel chatViewModel, Ref.IntRef intRef, ChatMessageInfo chatMessageInfo, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = chatViewModel;
                this.$targetIndex = intRef;
                this.$targetItem = chatMessageInfo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$targetIndex, this.$targetItem, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getAdapter().set(this.$targetIndex.element, this.$targetItem);
                return Unit.INSTANCE;
            }
        }
    }

    @NotNull
    public final Job resendMessage(@NotNull ChatMessageInfo message, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225151(message, fragmentManager, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.ChatViewModel$sendTextMessage$1 */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.ChatViewModel$sendTextMessage$1", m86453f = "ChatViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE, MediaPlayer.MEDIA_PLAYER_OPTION_SPADE}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentManager $fragmentManager;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225201(String str, FragmentManager fragmentManager, Continuation<? super C225201> continuation) {
            super(2, continuation);
            this.$text = str;
            this.$fragmentManager = fragmentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ChatViewModel.this.new C225201(this.$text, this.$fragmentManager, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MessageSender messageSender = MessageSender.INSTANCE;
                AIMConversation conv = ChatViewModel.this.getConv();
                if (conv == null) {
                    return Unit.INSTANCE;
                }
                String str = this.$text;
                FragmentManager fragmentManager = this.$fragmentManager;
                this.label = 1;
                obj = MessageSender.sendTextMessage$default(messageSender, conv, str, fragmentManager, false, this, 8, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            MessageSendResult messageSendResult = (MessageSendResult) obj;
            AIMMessage message = messageSendResult.getMessage();
            ErrorMessageInfo errorMessageInfo = messageSendResult.getErrorMessageInfo();
            ChatViewModel chatViewModel = ChatViewModel.this;
            this.label = 2;
            if (chatViewModel.onSend(message, errorMessageInfo, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job sendTextMessage(@NotNull String text, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225201(text, fragmentManager, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.ChatViewModel$sendOrderMessage$1 */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.ChatViewModel$sendOrderMessage$1", m86453f = "ChatViewModel.kt", m86454i = {}, m86455l = {160, 161}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrderResponses $count;
        final /* synthetic */ FragmentManager $fragmentManager;
        int label;
        final /* synthetic */ ChatViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225181(OrderResponses orderResponses, ChatViewModel chatViewModel, FragmentManager fragmentManager, Continuation<? super C225181> continuation) {
            super(2, continuation);
            this.$count = orderResponses;
            this.this$0 = chatViewModel;
            this.$fragmentManager = fragmentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C225181(this.$count, this.this$0, this.$fragmentManager, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String jSONString = JSON.toJSONString(this.$count);
                MessageSender messageSender = MessageSender.INSTANCE;
                AIMConversation conv = this.this$0.getConv();
                if (conv == null) {
                    return Unit.INSTANCE;
                }
                Intrinsics.checkNotNull(jSONString);
                FragmentManager fragmentManager = this.$fragmentManager;
                this.label = 1;
                obj = messageSender.sendCustomTextMessage(302, conv, jSONString, fragmentManager, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            MessageSendResult messageSendResult = (MessageSendResult) obj;
            AIMMessage message = messageSendResult.getMessage();
            ErrorMessageInfo errorMessageInfo = messageSendResult.getErrorMessageInfo();
            ChatViewModel chatViewModel = this.this$0;
            this.label = 2;
            if (chatViewModel.onSend(message, errorMessageInfo, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job sendOrderMessage(@NotNull OrderResponses count, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(count, "count");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225181(count, this, fragmentManager, null), 3, null);
    }

    public final Object onSend(AIMMessage aIMMessage, ErrorMessageInfo errorMessageInfo, Continuation<? super Unit> continuation) {
        if (aIMMessage == null) {
            return Unit.INSTANCE;
        }
        List<ChatMessageInfo> items = getAdapter().getItems();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        int size = items.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (isSameMessage(aIMMessage, items.get(i).getOrigin())) {
                intRef.element = i;
                break;
            }
            i++;
        }
        int i2 = intRef.element;
        if (i2 < 0 || i2 >= items.size()) {
            return Unit.INSTANCE;
        }
        ChatMessageInfo chatMessageInfo = items.get(intRef.element);
        chatMessageInfo.setErrorMessage(errorMessageInfo);
        chatMessageInfo.setOrigin(aIMMessage);
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C225142(intRef, chatMessageInfo, items, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.ChatViewModel$onSend$2 */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.ChatViewModel$onSend$2", m86453f = "ChatViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225142 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<ChatMessageInfo> $adapterItems;
        final /* synthetic */ Ref.IntRef $targetIndex;
        final /* synthetic */ ChatMessageInfo $targetItem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225142(Ref.IntRef intRef, ChatMessageInfo chatMessageInfo, List<ChatMessageInfo> list, Continuation<? super C225142> continuation) {
            super(2, continuation);
            this.$targetIndex = intRef;
            this.$targetItem = chatMessageInfo;
            this.$adapterItems = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ChatViewModel.this.new C225142(this.$targetIndex, this.$targetItem, this.$adapterItems, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225142) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ChatViewModel.this.getAdapter().set(this.$targetIndex.element, this.$targetItem);
            RecyclerViewExtensionsKt.smoothScrollToBottom(ChatViewModel.this.getAdapter().getRecyclerView());
            ChatMessageInfo chatMessageInfo = (ChatMessageInfo) CollectionsKt___CollectionsKt.lastOrNull((List) this.$adapterItems);
            if (chatMessageInfo != null && chatMessageInfo.needAiThink()) {
                BaseQuickAdapter<ChatMessageInfo, ? extends RecyclerView.ViewHolder> adapter = ChatViewModel.this.getAdapter();
                ChatAdapter chatAdapter = adapter instanceof ChatAdapter ? (ChatAdapter) adapter : null;
                if (chatAdapter != null) {
                    chatAdapter.addAIThinkingMessage();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.ChatViewModel$sendImageMessage$1 */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.ChatViewModel$sendImageMessage$1", m86453f = "ChatViewModel.kt", m86454i = {}, m86455l = {193, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nChatViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatViewModel.kt\ncom/tmall/campus/messager/chat/ChatViewModel$sendImageMessage$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,289:1\n1855#2,2:290\n*S KotlinDebug\n*F\n+ 1 ChatViewModel.kt\ncom/tmall/campus/messager/chat/ChatViewModel$sendImageMessage$1\n*L\n191#1:290,2\n*E\n"})
    public static final class C225171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentManager $fragmentManager;
        final /* synthetic */ List<LocalMedia> $uriList;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ ChatViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C225171(List<? extends LocalMedia> list, ChatViewModel chatViewModel, FragmentManager fragmentManager, Continuation<? super C225171> continuation) {
            super(2, continuation);
            this.$uriList = list;
            this.this$0 = chatViewModel;
            this.$fragmentManager = fragmentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C225171(this.$uriList, this.this$0, this.$fragmentManager, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225171) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00c2 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c0 -> B:15:0x005d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            FragmentManager fragmentManager;
            ChatViewModel chatViewModel;
            Iterator it;
            MessageSendResult messageSendResult;
            AIMMessage message;
            ErrorMessageInfo errorMessageInfo;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<LocalMedia> list = this.$uriList;
                if (list != null) {
                    ChatViewModel chatViewModel2 = this.this$0;
                    fragmentManager = this.$fragmentManager;
                    chatViewModel = chatViewModel2;
                    it = list.iterator();
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                it = (Iterator) this.L$2;
                fragmentManager = (FragmentManager) this.L$1;
                chatViewModel = (ChatViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                messageSendResult = (MessageSendResult) obj;
                message = messageSendResult.getMessage();
                errorMessageInfo = messageSendResult.getErrorMessageInfo();
                this.L$0 = chatViewModel;
                this.L$1 = fragmentManager;
                this.L$2 = it;
                this.label = 3;
                if (chatViewModel.onSend(message, errorMessageInfo, this) == coroutine_suspended) {
                }
            } else if (i == 2) {
                it = (Iterator) this.L$2;
                fragmentManager = (FragmentManager) this.L$1;
                chatViewModel = (ChatViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                messageSendResult = (MessageSendResult) obj;
                message = messageSendResult.getMessage();
                errorMessageInfo = messageSendResult.getErrorMessageInfo();
                this.L$0 = chatViewModel;
                this.L$1 = fragmentManager;
                this.L$2 = it;
                this.label = 3;
                if (chatViewModel.onSend(message, errorMessageInfo, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.L$2;
                fragmentManager = (FragmentManager) this.L$1;
                chatViewModel = (ChatViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (it.hasNext()) {
                LocalMedia localMedia = (LocalMedia) it.next();
                if (PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                    MessageSender messageSender = MessageSender.INSTANCE;
                    AIMConversation conv = chatViewModel.getConv();
                    if (conv == null) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = chatViewModel;
                    this.L$1 = fragmentManager;
                    this.L$2 = it;
                    this.label = 1;
                    obj = messageSender.sendVideo(conv, localMedia, fragmentManager, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    messageSendResult = (MessageSendResult) obj;
                    message = messageSendResult.getMessage();
                    errorMessageInfo = messageSendResult.getErrorMessageInfo();
                    this.L$0 = chatViewModel;
                    this.L$1 = fragmentManager;
                    this.L$2 = it;
                    this.label = 3;
                    if (chatViewModel.onSend(message, errorMessageInfo, this) == coroutine_suspended) {
                    }
                    if (it.hasNext()) {
                    }
                } else {
                    MessageSender messageSender2 = MessageSender.INSTANCE;
                    AIMConversation conv2 = chatViewModel.getConv();
                    if (conv2 == null) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = chatViewModel;
                    this.L$1 = fragmentManager;
                    this.L$2 = it;
                    this.label = 2;
                    obj = messageSender2.sendImage(conv2, localMedia, fragmentManager, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    messageSendResult = (MessageSendResult) obj;
                    message = messageSendResult.getMessage();
                    errorMessageInfo = messageSendResult.getErrorMessageInfo();
                    this.L$0 = chatViewModel;
                    this.L$1 = fragmentManager;
                    this.L$2 = it;
                    this.label = 3;
                    if (chatViewModel.onSend(message, errorMessageInfo, this) == coroutine_suspended) {
                    }
                    if (it.hasNext()) {
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job sendImageMessage(@Nullable List<? extends LocalMedia> uriList, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225171(uriList, this, fragmentManager, null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.ChatViewModel$sendAudioMessage$1 */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.ChatViewModel$sendAudioMessage$1", m86453f = "ChatViewModel.kt", m86454i = {}, m86455l = {202, 203}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $audioPath;
        final /* synthetic */ long $duration;
        final /* synthetic */ FragmentManager $fragmentManager;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225161(String str, long j, FragmentManager fragmentManager, Continuation<? super C225161> continuation) {
            super(2, continuation);
            this.$audioPath = str;
            this.$duration = j;
            this.$fragmentManager = fragmentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ChatViewModel.this.new C225161(this.$audioPath, this.$duration, this.$fragmentManager, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MessageSender messageSender = MessageSender.INSTANCE;
                AIMConversation conv = ChatViewModel.this.getConv();
                if (conv == null) {
                    return Unit.INSTANCE;
                }
                String str = this.$audioPath;
                long j = this.$duration;
                FragmentManager fragmentManager = this.$fragmentManager;
                this.label = 1;
                obj = messageSender.sendAudio(conv, str, j, fragmentManager, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            MessageSendResult messageSendResult = (MessageSendResult) obj;
            AIMMessage message = messageSendResult.getMessage();
            ErrorMessageInfo errorMessageInfo = messageSendResult.getErrorMessageInfo();
            ChatViewModel chatViewModel = ChatViewModel.this;
            this.label = 2;
            if (chatViewModel.onSend(message, errorMessageInfo, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job sendAudioMessage(@NotNull String audioPath, long duration, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(audioPath, "audioPath");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225161(audioPath, duration, fragmentManager, null), 3, null);
    }

    public static final void scrollToNewestMessage$lambda$5(ChatViewModel this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerViewExtensionsKt.scrollToBottom(this$0.getAdapter().getRecyclerView());
    }

    @Override // com.tmall.campus.messager.chat.BaseChatViewModel
    public void scrollToNewestMessage() {
        getAdapter().getRecyclerView().postDelayed(new Runnable() { // from class: com.tmall.campus.messager.chat.ChatViewModel$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ChatViewModel.scrollToNewestMessage$lambda$5(this.f$0);
            }
        }, 50L);
    }

    public final void updateUserExt(@Nullable ExtUserInfo self, @Nullable ExtUserInfo other) {
        this.selfUserExtInfo = self;
        this.otherUserExtInfo = other;
    }

    public final boolean isSameMessage(AIMMessage m1, AIMMessage m2) {
        String str;
        String str2;
        return Intrinsics.areEqual(m1, m2) || !(((str = m1.mid) == null || str.length() == 0 || !Intrinsics.areEqual(m1.mid, m2.mid)) && ((str2 = m1.localid) == null || str2.length() == 0 || !Intrinsics.areEqual(m1.localid, m2.localid)));
    }

    public final void setUseLocalUserAvatar(boolean useLocalUserAvatar) {
        this.useLocalUserAvatar = useLocalUserAvatar;
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.ChatViewModel$getCustomerServiceInfo$1 */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.ChatViewModel$getCustomerServiceInfo$1", m86453f = "ChatViewModel.kt", m86454i = {}, m86455l = {225}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Long $outShopId;
        int label;
        final /* synthetic */ ChatViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225121(Long l, ChatViewModel chatViewModel, Continuation<? super C225121> continuation) {
            super(2, continuation);
            this.$outShopId = l;
            this.this$0 = chatViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C225121(this.$outShopId, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CustomerServiceApiRepository customerServiceApiRepository = CustomerServiceApiRepository.INSTANCE;
                Long l = this.$outShopId;
                this.label = 1;
                obj = customerServiceApiRepository.getCustomerServiceInfo(l, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.getCustomerServiceInfo().postValue((BaseResponse) obj);
            return Unit.INSTANCE;
        }
    }

    public final void getCustomerServiceInfo(@Nullable Long outShopId) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C225121(outShopId, this, null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.chat.ChatViewModel$sendPostToChat$1 */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.chat.ChatViewModel$sendPostToChat$1", m86453f = "ChatViewModel.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_READ_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VSYNC_HELPER}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentManager $fragmentManager;
        final /* synthetic */ PostInfo $postInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225191(PostInfo postInfo, FragmentManager fragmentManager, Continuation<? super C225191> continuation) {
            super(2, continuation);
            this.$postInfo = postInfo;
            this.$fragmentManager = fragmentManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ChatViewModel.this.new C225191(this.$postInfo, this.$fragmentManager, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String type;
            PostInfo.MediaInfo mediaInfo;
            String imgUrl;
            PostVote postVote;
            Object objSendCustomTextMessage;
            PostInfo.MediaInfo mediaInfo2;
            PostInfo.MediaInfo mediaInfo3;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception e) {
                Logger.e$default(Logger.INSTANCE, "ChatViewModel", "sendPostToChat error: " + e.getMessage(), null, 4, null);
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AIMConversation conv = ChatViewModel.this.getConv();
                if (conv == null) {
                    return Unit.INSTANCE;
                }
                List<PostInfo.MediaInfo> mediaList = this.$postInfo.getMediaList();
                if (Intrinsics.areEqual((mediaList == null || (mediaInfo3 = (PostInfo.MediaInfo) CollectionsKt___CollectionsKt.getOrNull(mediaList, 0)) == null) ? null : mediaInfo3.getType(), CommunitySourceType.VID.getType())) {
                    type = ShareCoverType.VIDEO.getType();
                } else {
                    List<PostInfo.MediaInfo> mediaList2 = this.$postInfo.getMediaList();
                    if (Intrinsics.areEqual((mediaList2 == null || (mediaInfo = (PostInfo.MediaInfo) CollectionsKt___CollectionsKt.getOrNull(mediaList2, 0)) == null) ? null : mediaInfo.getType(), CommunitySourceType.IMG.getType())) {
                        type = ShareCoverType.IMAGE.getType();
                    } else {
                        type = ShareCoverType.DEFAULT.getType();
                    }
                }
                String str = type;
                List<PostInfo.MediaInfo> mediaList3 = this.$postInfo.getMediaList();
                if (mediaList3 == null || (mediaInfo2 = (PostInfo.MediaInfo) CollectionsKt___CollectionsKt.firstOrNull((List) mediaList3)) == null || (imgUrl = mediaInfo2.getImgUrl()) == null) {
                    imgUrl = "https://gw.alicdn.com/imgextra/i3/O1CN01AGBV851XjjRB1Fft9_!!6000000002960-2-tps-600-300.png";
                }
                String str2 = imgUrl;
                String str3 = "tmallcampus://post/detail?postId=" + this.$postInfo.getId();
                StringBuilder sb = new StringBuilder();
                sb.append("tmallcampus://votetopic/detail?postId=");
                sb.append(this.$postInfo.getId());
                sb.append("&topicId=");
                PostInfo.PostVote postVote2 = this.$postInfo.getPostVote();
                sb.append(postVote2 != null ? postVote2.getActTopicId() : null);
                String string = sb.toString();
                PostInfo.PostVote postVote3 = this.$postInfo.getPostVote();
                String actTopicId = postVote3 != null ? postVote3.getActTopicId() : null;
                if (actTopicId == null || StringsKt__StringsJVMKt.isBlank(actTopicId)) {
                    postVote = null;
                } else {
                    PostInfo.PostVote postVote4 = this.$postInfo.getPostVote();
                    String voteId = postVote4 != null ? postVote4.getVoteId() : null;
                    PostInfo.PostVote postVote5 = this.$postInfo.getPostVote();
                    String voteOptionId = postVote5 != null ? postVote5.getVoteOptionId() : null;
                    PostInfo.PostVote postVote6 = this.$postInfo.getPostVote();
                    String totalVotedTimes = postVote6 != null ? postVote6.getTotalVotedTimes() : null;
                    PostInfo.PostVote postVote7 = this.$postInfo.getPostVote();
                    String voteBeginTime = postVote7 != null ? postVote7.getVoteBeginTime() : null;
                    PostInfo.PostVote postVote8 = this.$postInfo.getPostVote();
                    String voteEndTime = postVote8 != null ? postVote8.getVoteEndTime() : null;
                    PostInfo.PostVote postVote9 = this.$postInfo.getPostVote();
                    String actStageIdx = postVote9 != null ? postVote9.getActStageIdx() : null;
                    PostInfo.PostVote postVote10 = this.$postInfo.getPostVote();
                    String actTopicId2 = postVote10 != null ? postVote10.getActTopicId() : null;
                    PostInfo.PostVote postVote11 = this.$postInfo.getPostVote();
                    postVote = new PostVote(voteId, voteOptionId, totalVotedTimes, voteBeginTime, voteEndTime, actStageIdx, actTopicId2, postVote11 != null ? postVote11.getActType() : null, string);
                }
                String content = this.$postInfo.getContent();
                PostUserInfo user = this.$postInfo.getUser();
                String id = user != null ? user.getId() : null;
                PostUserInfo user2 = this.$postInfo.getUser();
                String campusNickName = user2 != null ? user2.getCampusNickName() : null;
                PostUserInfo user3 = this.$postInfo.getUser();
                String jSONString = JSON.toJSONString(new PostShareMessage(str, str2, str3, content, id, campusNickName, user3 != null ? user3.getAvatarUrl() : null, this.$postInfo.getId(), postVote, Boxing.boxBoolean(Intrinsics.areEqual(this.$postInfo.isVoicePost(), Boxing.boxBoolean(true)) || this.$postInfo.getAudioMediaInfo() != null)));
                MessageSender messageSender = MessageSender.INSTANCE;
                Intrinsics.checkNotNull(jSONString);
                FragmentManager fragmentManager = this.$fragmentManager;
                this.label = 1;
                objSendCustomTextMessage = messageSender.sendCustomTextMessage(404, conv, jSONString, fragmentManager, this);
                if (objSendCustomTextMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                objSendCustomTextMessage = obj;
            }
            MessageSendResult messageSendResult = (MessageSendResult) objSendCustomTextMessage;
            AIMMessage message = messageSendResult.getMessage();
            ErrorMessageInfo errorMessageInfo = messageSendResult.getErrorMessageInfo();
            ChatViewModel chatViewModel = ChatViewModel.this;
            this.label = 2;
            if (chatViewModel.onSend(message, errorMessageInfo, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job sendPostToChat(@NotNull PostInfo postInfo, @NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(postInfo, "postInfo");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C225191(postInfo, fragmentManager, null), 3, null);
    }
}
