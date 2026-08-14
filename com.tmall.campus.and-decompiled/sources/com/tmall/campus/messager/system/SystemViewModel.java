package com.tmall.campus.messager.system;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.dingpaas.aim.AIMMessage;
import com.alibaba.dingpaas.aim.AIMMsgContent;
import com.alibaba.dingpaas.aim.AIMMsgCustomContent;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.tmall.campus.messager.chat.BaseChatViewModel;
import com.tmall.campus.utils.DateUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SystemViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0014J\u0016\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0014J\b\u0010\n\u001a\u00020\u0005H\u0016J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0014J.\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/messager/system/SystemViewModel;", "Lcom/tmall/campus/messager/chat/BaseChatViewModel;", "Lcom/tmall/campus/messager/system/SystemMessageInfo;", "()V", "loadMoreAdd", "", "resultList", "", "onNewMessage", "list", "scrollToNewestMessage", "sortList", "transform", LiveConfigKey.ORIGIN, "Lcom/alibaba/dingpaas/aim/AIMMessage;", "previous", ProtocolConst.KEY_HAS_MORE, "", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nSystemViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemViewModel.kt\ncom/tmall/campus/messager/system/SystemViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1549#2:45\n1620#2,2:46\n1622#2:49\n1#3:48\n*S KotlinDebug\n*F\n+ 1 SystemViewModel.kt\ncom/tmall/campus/messager/system/SystemViewModel\n*L\n13#1:45\n13#1:46,2\n13#1:49\n*E\n"})
public final class SystemViewModel extends BaseChatViewModel<SystemMessageInfo> {
    @Override // com.tmall.campus.messager.chat.BaseChatViewModel
    @NotNull
    public List<SystemMessageInfo> transform(@NotNull List<AIMMessage> origin, @Nullable AIMMessage previous, boolean hasMore) {
        SystemMessageInfo systemMessageInfo;
        String str;
        AIMMsgCustomContent aIMMsgCustomContent;
        byte[] bArr;
        Intrinsics.checkNotNullParameter(origin, "origin");
        List<AIMMessage> list = origin;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (AIMMessage aIMMessage : list) {
            String timeFormatText$default = DateUtil.getTimeFormatText$default(DateUtil.INSTANCE, new Date(aIMMessage.createdAt), false, 2, null);
            try {
                AIMMsgContent aIMMsgContent = aIMMessage.content;
                if (aIMMsgContent == null || (aIMMsgCustomContent = aIMMsgContent.customContent) == null || (bArr = aIMMsgCustomContent.binaryData) == null) {
                    str = "";
                } else {
                    Intrinsics.checkNotNull(bArr);
                    str = new String(bArr, Charsets.UTF_8);
                }
                SystemExtInfo systemExtInfo = (SystemExtInfo) JSON.parseObject(str, SystemExtInfo.class);
                systemMessageInfo = new SystemMessageInfo(timeFormatText$default, systemExtInfo.getMsg(), systemExtInfo.getImage(), systemExtInfo.getActionTitle(), systemExtInfo.getAction(), systemExtInfo.getIcon(), systemExtInfo.getTitle(), systemExtInfo.getMsgId(), aIMMessage);
            } catch (Exception unused) {
                systemMessageInfo = new SystemMessageInfo(timeFormatText$default, null, null, null, null, null, null, null, aIMMessage);
            }
            arrayList.add(systemMessageInfo);
        }
        return arrayList;
    }

    @Override // com.tmall.campus.messager.chat.BaseChatViewModel
    public void onNewMessage(@NotNull List<SystemMessageInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        getAdapter().addAll(0, list);
        scrollToNewestMessage();
    }

    @Override // com.tmall.campus.messager.chat.BaseChatViewModel
    public void scrollToNewestMessage() {
        RecyclerView.LayoutManager layoutManager = getAdapter().getRecyclerView().getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() == 0) {
            getAdapter().getRecyclerView().scrollToPosition(0);
        }
    }

    @Override // com.tmall.campus.messager.chat.BaseChatViewModel
    @NotNull
    public List<SystemMessageInfo> sortList(@NotNull List<SystemMessageInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.reversed(list));
    }

    @Override // com.tmall.campus.messager.chat.BaseChatViewModel
    public void loadMoreAdd(@NotNull List<SystemMessageInfo> resultList) {
        Intrinsics.checkNotNullParameter(resultList, "resultList");
        getAdapter().addAll(resultList);
    }
}
