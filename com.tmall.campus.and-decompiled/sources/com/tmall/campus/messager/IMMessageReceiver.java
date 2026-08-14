package com.tmall.campus.messager;

import android.graphics.drawable.Drawable;
import com.alibaba.dingpaas.aim.AIMConversation;
import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMMsgContent;
import com.alibaba.dingpaas.aim.AIMMsgCustomContent;
import com.alibaba.dingpaas.aim.AIMMsgTextContent;
import com.bytedance.sdk.openadsdk.mediation.init.MediationConfigUserInfoForSegment;
import com.tmall.campus.messager.session.SessionUtils;
import com.tmall.campus.messager.session.SimpleConvChangeListener;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.notification.PopupNotificationUtils;
import com.tmall.campus.route.bean.ExtUserInfo;
import com.tmall.campus.user.UserCenter;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IMMessageReceiver.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u0006\u0010\n\u001a\u00020\u0004¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/messager/IMMessageReceiver;", "Lcom/tmall/campus/messager/session/SimpleConvChangeListener;", "()V", "onConvLastMessageChanged", "", "list", "Ljava/util/ArrayList;", "Lcom/alibaba/dingpaas/aim/AIMConversation;", "onNewMessage", "conv", "setup", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nIMMessageReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IMMessageReceiver.kt\ncom/tmall/campus/messager/IMMessageReceiver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1855#2,2:44\n1#3:46\n*S KotlinDebug\n*F\n+ 1 IMMessageReceiver.kt\ncom/tmall/campus/messager/IMMessageReceiver\n*L\n23#1:44,2\n*E\n"})
public final class IMMessageReceiver extends SimpleConvChangeListener {

    @NotNull
    public static final IMMessageReceiver INSTANCE = new IMMessageReceiver();

    public final void setup() {
    }

    @Override // com.tmall.campus.messager.session.SimpleConvChangeListener, com.alibaba.dingpaas.aim.AIMConvChangeListener
    public void onConvLastMessageChanged(@Nullable ArrayList<AIMConversation> list) {
        super.onConvLastMessageChanged(list);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                INSTANCE.onNewMessage((AIMConversation) it.next());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onNewMessage(AIMConversation conv) {
        Drawable drawable;
        AIMMsgTextContent aIMMsgTextContent;
        String str;
        ExtUserInfo otherInfo = SessionUtils.INSTANCE.getOtherInfo(conv);
        AIMMessage aIMMessage = conv.lastMsg;
        String uIDSync = UserCenter.INSTANCE.getUIDSync();
        String uid = aIMMessage.sender.uid;
        Intrinsics.checkNotNullExpressionValue(uid, "uid");
        Intrinsics.checkNotNull(uIDSync);
        String str2 = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) uid, (CharSequence) uIDSync, false, 2, (Object) null)) {
            return;
        }
        String avatar = otherInfo != null ? otherInfo.getAvatar() : null;
        String sex = otherInfo != null ? otherInfo.getSex() : null;
        if (Intrinsics.areEqual(sex, MediationConfigUserInfoForSegment.GENDER_MALE)) {
            drawable = Resource.INSTANCE.getDrawable(com.tmall.campus.p1499ui.R$drawable.ic_gender_man);
        } else {
            drawable = Intrinsics.areEqual(sex, MediationConfigUserInfoForSegment.GENDER_FEMALE) ? Resource.INSTANCE.getDrawable(com.tmall.campus.p1499ui.R$drawable.ic_gender_woman) : null;
        }
        String nickname = otherInfo != null ? otherInfo.getNickname() : null;
        AIMMsgCustomContent aIMMsgCustomContent = aIMMessage.content.customContent;
        if (aIMMsgCustomContent == null || (str = aIMMsgCustomContent.title) == null) {
            AIMMsgContent aIMMsgContent = aIMMessage.content;
            if (aIMMsgContent != null && (aIMMsgTextContent = aIMMsgContent.textContent) != null) {
                str2 = aIMMsgTextContent.text;
            }
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                str2 = str;
            }
        }
        PopupNotificationUtils.INSTANCE.show(avatar, drawable, nickname, str2);
    }
}
