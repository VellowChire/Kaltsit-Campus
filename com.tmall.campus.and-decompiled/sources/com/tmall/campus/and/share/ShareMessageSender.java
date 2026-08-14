package com.tmall.campus.and.share;

import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.asm.Opcodes;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.widget.dialog.IMessageProvider;
import com.tmall.campus.route.share.AINoteShareMessage;
import com.tmall.campus.route.share.CardShareMessage;
import com.tmall.campus.route.share.LinkShareMessage;
import com.tmall.campus.route.share.PostShareMessage;
import com.tmall.campus.route.share.ShareData;
import com.tmall.campus.route.share.ShareType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareMessageSender.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\r\u0010\fJ0\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000e\u0010\fJ0\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000f\u0010\fJ0\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u0010\u0010\fJ0\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u0011\u0010\f¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/and/share/ShareMessageSender;", "", "Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;", "messageProvider", "", "targetUserId", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lcom/tmall/campus/route/share/ShareData;", "shareData", "", "performShare", "(Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;Ljava/lang/String;Landroidx/fragment/app/FragmentManager;Lcom/tmall/campus/route/share/ShareData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendPostMessage", "sendLinkMessage", "sendFlowerMessage", "sendCardMessage", "sendAINoteMessage", "<init>", "()V", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ShareMessageSender {

    @NotNull
    public static final ShareMessageSender INSTANCE = new ShareMessageSender();

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareMessageSender$performShare$1 */
    /* JADX INFO: compiled from: ShareMessageSender.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareMessageSender", m86453f = "ShareMessageSender.kt", m86454i = {}, m86455l = {35, 39, 43, 47, 51, 56}, m86456m = "performShare", m86457n = {}, m86458s = {})
    public static final class C212891 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C212891(Continuation<? super C212891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShareMessageSender.this.performShare(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareMessageSender$sendAINoteMessage$1 */
    /* JADX INFO: compiled from: ShareMessageSender.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareMessageSender", m86453f = "ShareMessageSender.kt", m86454i = {}, m86455l = {180}, m86456m = "sendAINoteMessage", m86457n = {}, m86458s = {})
    public static final class C212901 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C212901(Continuation<? super C212901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShareMessageSender.this.sendAINoteMessage(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareMessageSender$sendCardMessage$1 */
    /* JADX INFO: compiled from: ShareMessageSender.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareMessageSender", m86453f = "ShareMessageSender.kt", m86454i = {}, m86455l = {Opcodes.FCMPL}, m86456m = "sendCardMessage", m86457n = {}, m86458s = {})
    public static final class C212911 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C212911(Continuation<? super C212911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShareMessageSender.this.sendCardMessage(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareMessageSender$sendFlowerMessage$1 */
    /* JADX INFO: compiled from: ShareMessageSender.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareMessageSender", m86453f = "ShareMessageSender.kt", m86454i = {}, m86455l = {122}, m86456m = "sendFlowerMessage", m86457n = {}, m86458s = {})
    public static final class C212921 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C212921(Continuation<? super C212921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShareMessageSender.this.sendFlowerMessage(null, null, null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object performShare(@NotNull IMessageProvider iMessageProvider, @NotNull String str, @NotNull FragmentManager fragmentManager, @NotNull ShareData shareData, @NotNull Continuation<? super Boolean> continuation) {
        C212891 c212891;
        boolean zBooleanValue;
        if (continuation instanceof C212891) {
            c212891 = (C212891) continuation;
            int i = c212891.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212891.label = i - Integer.MIN_VALUE;
            } else {
                c212891 = new C212891(continuation);
            }
        }
        C212891 c2128912 = c212891;
        Object objSendLinkMessage = c2128912.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "ShareMessageSender", "分享失败: " + e.getMessage(), null, 4, null);
            zBooleanValue = false;
        }
        switch (c2128912.label) {
            case 0:
                ResultKt.throwOnFailure(objSendLinkMessage);
                String type = shareData.getType();
                if (Intrinsics.areEqual(type, ShareType.POST.getType())) {
                    c2128912.label = 1;
                    objSendLinkMessage = sendPostMessage(iMessageProvider, str, fragmentManager, shareData, c2128912);
                    if (objSendLinkMessage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objSendLinkMessage).booleanValue();
                    return Boxing.boxBoolean(zBooleanValue);
                }
                if (Intrinsics.areEqual(type, ShareType.LINK.getType())) {
                    c2128912.label = 2;
                    objSendLinkMessage = sendLinkMessage(iMessageProvider, str, fragmentManager, shareData, c2128912);
                    if (objSendLinkMessage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objSendLinkMessage).booleanValue();
                    return Boxing.boxBoolean(zBooleanValue);
                }
                if (Intrinsics.areEqual(type, ShareType.FLOWER.getType())) {
                    c2128912.label = 3;
                    objSendLinkMessage = sendFlowerMessage(iMessageProvider, str, fragmentManager, shareData, c2128912);
                    if (objSendLinkMessage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objSendLinkMessage).booleanValue();
                    return Boxing.boxBoolean(zBooleanValue);
                }
                if (Intrinsics.areEqual(type, ShareType.CARD.getType())) {
                    c2128912.label = 4;
                    objSendLinkMessage = sendCardMessage(iMessageProvider, str, fragmentManager, shareData, c2128912);
                    if (objSendLinkMessage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objSendLinkMessage).booleanValue();
                    return Boxing.boxBoolean(zBooleanValue);
                }
                if (Intrinsics.areEqual(type, ShareType.AINOTE.getType())) {
                    c2128912.label = 5;
                    objSendLinkMessage = sendAINoteMessage(iMessageProvider, str, fragmentManager, shareData, c2128912);
                    if (objSendLinkMessage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) objSendLinkMessage).booleanValue();
                    return Boxing.boxBoolean(zBooleanValue);
                }
                c2128912.label = 6;
                objSendLinkMessage = sendLinkMessage(iMessageProvider, str, fragmentManager, shareData, c2128912);
                if (objSendLinkMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zBooleanValue = ((Boolean) objSendLinkMessage).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            case 1:
                ResultKt.throwOnFailure(objSendLinkMessage);
                zBooleanValue = ((Boolean) objSendLinkMessage).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            case 2:
                ResultKt.throwOnFailure(objSendLinkMessage);
                zBooleanValue = ((Boolean) objSendLinkMessage).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            case 3:
                ResultKt.throwOnFailure(objSendLinkMessage);
                zBooleanValue = ((Boolean) objSendLinkMessage).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            case 4:
                ResultKt.throwOnFailure(objSendLinkMessage);
                zBooleanValue = ((Boolean) objSendLinkMessage).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            case 5:
                ResultKt.throwOnFailure(objSendLinkMessage);
                zBooleanValue = ((Boolean) objSendLinkMessage).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            case 6:
                ResultKt.throwOnFailure(objSendLinkMessage);
                zBooleanValue = ((Boolean) objSendLinkMessage).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object sendPostMessage(IMessageProvider iMessageProvider, String str, FragmentManager fragmentManager, ShareData shareData, Continuation<? super Boolean> continuation) {
        String coverType = shareData.getCoverType();
        String thumbImageUrl = shareData.getThumbImageUrl();
        if (thumbImageUrl == null) {
            thumbImageUrl = shareData.getThumbImage();
        }
        String jSONString = JSON.toJSONString(new PostShareMessage(coverType, thumbImageUrl, shareData.getJumpUrl(), shareData.getDescription(), shareData.getUid(), shareData.getNickname(), shareData.getAvatar(), shareData.getPostId(), shareData.getPostVote(), null));
        Intrinsics.checkNotNull(jSONString);
        return iMessageProvider.sendPostShareMessage(str, fragmentManager, jSONString, continuation);
    }

    public final Object sendLinkMessage(IMessageProvider iMessageProvider, String str, FragmentManager fragmentManager, ShareData shareData, Continuation<? super Boolean> continuation) {
        String title = shareData.getTitle();
        String description = shareData.getDescription();
        String webpageUrl = shareData.getWebpageUrl();
        String thumbImageUrl = shareData.getThumbImageUrl();
        if (thumbImageUrl == null) {
            thumbImageUrl = shareData.getThumbImage();
        }
        String jSONString = JSON.toJSONString(new LinkShareMessage(title, description, webpageUrl, thumbImageUrl));
        Intrinsics.checkNotNull(jSONString);
        return iMessageProvider.sendLinkShareMessage(str, fragmentManager, jSONString, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendFlowerMessage(IMessageProvider iMessageProvider, String str, FragmentManager fragmentManager, ShareData shareData, Continuation<? super Boolean> continuation) {
        C212921 c212921;
        if (continuation instanceof C212921) {
            c212921 = (C212921) continuation;
            int i = c212921.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212921.label = i - Integer.MIN_VALUE;
            } else {
                c212921 = new C212921(continuation);
            }
        }
        Object objSendFlowerMessage = c212921.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212921.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objSendFlowerMessage);
                String extraInfo = shareData.getExtraInfo();
                JSONObject object = (extraInfo == null || extraInfo.length() == 0) ? null : JSON.parseObject(extraInfo);
                Integer integer = object != null ? object.getInteger(MUSMonitor.MODULE_MEASURE_KEY_COUNT) : null;
                int iIntValue = integer == null ? 1 : integer.intValue();
                c212921.label = 1;
                objSendFlowerMessage = iMessageProvider.sendFlowerMessage(str, fragmentManager, iIntValue, c212921);
                if (objSendFlowerMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSendFlowerMessage);
            }
            return Boxing.boxBoolean(((Boolean) objSendFlowerMessage).booleanValue());
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "ShareMessageSender", "解析小红花数量失败: " + e.getMessage(), null, 4, null);
            return Boxing.boxBoolean(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendCardMessage(IMessageProvider iMessageProvider, String str, FragmentManager fragmentManager, ShareData shareData, Continuation<? super Boolean> continuation) {
        C212911 c212911;
        if (continuation instanceof C212911) {
            c212911 = (C212911) continuation;
            int i = c212911.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212911.label = i - Integer.MIN_VALUE;
            } else {
                c212911 = new C212911(continuation);
            }
        }
        Object objSendCardShareMessage = c212911.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212911.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objSendCardShareMessage);
                String extraInfo = shareData.getExtraInfo();
                JSONObject object = (extraInfo == null || extraInfo.length() == 0) ? null : JSON.parseObject(extraInfo);
                String jSONString = JSON.toJSONString(new CardShareMessage(object != null ? object.getString("cardName") : null, object != null ? object.getString(MUSMonitor.MODULE_MEASURE_KEY_COUNT) : null, object != null ? object.getString("action") : null, object != null ? object.getString("jumpUrl") : null, object != null ? object.getString(RemoteMessageConst.Notification.ICON) : null));
                Intrinsics.checkNotNull(jSONString);
                c212911.label = 1;
                objSendCardShareMessage = iMessageProvider.sendCardShareMessage(str, fragmentManager, jSONString, c212911);
                if (objSendCardShareMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSendCardShareMessage);
            }
            return Boxing.boxBoolean(((Boolean) objSendCardShareMessage).booleanValue());
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "ShareMessageSender", "解析卡片信息失败: " + e.getMessage(), null, 4, null);
            return Boxing.boxBoolean(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object sendAINoteMessage(IMessageProvider iMessageProvider, String str, FragmentManager fragmentManager, ShareData shareData, Continuation<? super Boolean> continuation) {
        C212901 c212901;
        if (continuation instanceof C212901) {
            c212901 = (C212901) continuation;
            int i = c212901.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212901.label = i - Integer.MIN_VALUE;
            } else {
                c212901 = new C212901(continuation);
            }
        }
        Object objSendAINoteShareMessage = c212901.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212901.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objSendAINoteShareMessage);
                String extraInfo = shareData.getExtraInfo();
                JSONObject object = (extraInfo == null || extraInfo.length() == 0) ? null : JSON.parseObject(extraInfo);
                String jSONString = JSON.toJSONString(new AINoteShareMessage(object != null ? object.getLong("noteId") : null, shareData.getTitle(), shareData.getDescription(), object != null ? object.getString("groupName") : null, object != null ? object.getLong("audioDurationMs") : null, object != null ? object.getString("sourceNickname") : null, object != null ? object.getString("sourceAvatar") : null, object != null ? object.getString("color") : null, shareData.getJumpUrl()));
                Intrinsics.checkNotNull(jSONString);
                c212901.label = 1;
                objSendAINoteShareMessage = iMessageProvider.sendAINoteShareMessage(str, fragmentManager, jSONString, c212901);
                if (objSendAINoteShareMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSendAINoteShareMessage);
            }
            return Boxing.boxBoolean(((Boolean) objSendAINoteShareMessage).booleanValue());
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "ShareMessageSender", "解析智记信息失败: " + e.getMessage(), null, 4, null);
            return Boxing.boxBoolean(false);
        }
    }
}
