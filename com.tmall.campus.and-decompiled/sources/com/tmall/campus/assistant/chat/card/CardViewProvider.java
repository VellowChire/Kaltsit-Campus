package com.tmall.campus.assistant.chat.card;

import android.content.Context;
import android.view.View;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.session.bean.AICardDataComponent;
import com.tmall.campus.assistant.settings.AISettingsProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CardViewProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\rJ\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/card/CardViewProvider;", "", "()V", "cardIdCreator", "Ljava/util/concurrent/atomic/AtomicInteger;", "localCardsMap", "", "", "Ljava/lang/Class;", "Landroid/view/View;", "supportCardIds", "", "supportCards", "", "getCardTypeId", "cardType", "getSupportCards", "getTargetCard", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "component", "Lcom/tmall/campus/assistant/session/bean/AICardDataComponent;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCardViewProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardViewProvider.kt\ncom/tmall/campus/assistant/chat/card/CardViewProvider\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n125#2:49\n152#2,3:50\n1549#3:53\n1620#3,3:54\n*S KotlinDebug\n*F\n+ 1 CardViewProvider.kt\ncom/tmall/campus/assistant/chat/card/CardViewProvider\n*L\n21#1:49\n21#1:50,3\n24#1:53\n24#1:54,3\n*E\n"})
public final class CardViewProvider {

    @NotNull
    public static final CardViewProvider INSTANCE = new CardViewProvider();

    @NotNull
    public static final AtomicInteger cardIdCreator;

    @NotNull
    public static final Map<String, Class<? extends View>> localCardsMap;

    @NotNull
    public static final Map<String, Integer> supportCardIds;

    @NotNull
    public static final List<String> supportCards;

    static {
        Map<String, Class<? extends View>> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.m86450to("list_card", ListCardView.class), TuplesKt.m86450to("choose_campus", CampusChooseView.class), TuplesKt.m86450to("simple_card", SimpleCardView.class), TuplesKt.m86450to("online_product", OnlineProductCardView.class));
        localCardsMap = mapMapOf;
        cardIdCreator = new AtomicInteger(1000);
        ArrayList arrayList = new ArrayList(mapMapOf.size());
        Iterator<Map.Entry<String, Class<? extends View>>> it = mapMapOf.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(TuplesKt.m86450to(it.next().getKey(), Integer.valueOf(cardIdCreator.getAndIncrement())));
        }
        supportCardIds = MapsKt__MapsKt.toMap(arrayList);
        List<String> supportCards2 = AISettingsProvider.INSTANCE.getSupportCards();
        if (supportCards2 == null) {
            supportCards2 = CollectionsKt___CollectionsKt.toList(localCardsMap.keySet());
        }
        List<String> list = supportCards2;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Typography.less + ((String) it2.next()) + "/>");
        }
        supportCards = arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final View getTargetCard(@NotNull Context context, @Nullable AICardDataComponent component) {
        String itemType;
        Intrinsics.checkNotNullParameter(context, "context");
        if (component != null) {
            try {
                itemType = component.getItemType();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (itemType != null) {
                Class<? extends View> cls = localCardsMap.get(itemType);
                if (cls == null) {
                    return new VersionUpgradeView(context, null, 0, 6, null);
                }
                View viewNewInstance = cls.getConstructor(Context.class).newInstance(context);
                if (viewNewInstance != 0) {
                    IAICardView iAICardView = viewNewInstance instanceof IAICardView ? (IAICardView) viewNewInstance : null;
                    if (iAICardView != null) {
                        iAICardView.refresh(component.getItemData());
                    }
                    return viewNewInstance;
                }
                return new VersionUpgradeView(context, null, 0, 6, null);
            }
        }
        return new VersionUpgradeView(context, null, 0, 6, null);
    }

    @NotNull
    public final List<String> getSupportCards() {
        return supportCards;
    }

    public final int getCardTypeId(@Nullable String cardType) {
        Integer num = supportCardIds.get(cardType);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
