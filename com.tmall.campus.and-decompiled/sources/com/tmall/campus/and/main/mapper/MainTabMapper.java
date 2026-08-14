package com.tmall.campus.and.main.mapper;

import com.tmall.campus.home.bean.MainTabInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainTabMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/and/main/mapper/MainTabMapper;", "", "()V", "getTabResourceUrl", "", "", "data", "Lcom/tmall/campus/home/bean/MainTabInfo;", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMainTabMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabMapper.kt\ncom/tmall/campus/and/main/mapper/MainTabMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,34:1\n766#2:35\n857#2,2:36\n*S KotlinDebug\n*F\n+ 1 MainTabMapper.kt\ncom/tmall/campus/and/main/mapper/MainTabMapper\n*L\n27#1:35\n27#1:36,2\n*E\n"})
public final class MainTabMapper {

    @NotNull
    public static final MainTabMapper INSTANCE = new MainTabMapper();

    @NotNull
    public final List<String> getTabResourceUrl(@Nullable MainTabInfo data) {
        try {
            if (data != null) {
                String[] strArr = new String[12];
                MainTabInfo.TabInfo home = data.getHome();
                strArr[0] = home != null ? home.getSelectUrl() : null;
                MainTabInfo.TabInfo home2 = data.getHome();
                strArr[1] = home2 != null ? home2.getUnselectUrl() : null;
                MainTabInfo.TabInfo community = data.getCommunity();
                strArr[2] = community != null ? community.getSelectUrl() : null;
                MainTabInfo.TabInfo community2 = data.getCommunity();
                strArr[3] = community2 != null ? community2.getUnselectUrl() : null;
                MainTabInfo.TabInfo community3 = data.getCommunity();
                strArr[4] = community3 != null ? community3.getHighPrioritySelectUrl() : null;
                MainTabInfo.TabInfo mall = data.getMall();
                strArr[5] = mall != null ? mall.getSelectUrl() : null;
                MainTabInfo.TabInfo mall2 = data.getMall();
                strArr[6] = mall2 != null ? mall2.getUnselectUrl() : null;
                MainTabInfo.TabInfo flower = data.getFlower();
                strArr[7] = flower != null ? flower.getSelectUrl() : null;
                MainTabInfo.TabInfo flower2 = data.getFlower();
                strArr[8] = flower2 != null ? flower2.getUnselectUrl() : null;
                MainTabInfo.TabInfo profile = data.getProfile();
                strArr[9] = profile != null ? profile.getSelectUrl() : null;
                MainTabInfo.TabInfo profile2 = data.getProfile();
                strArr[10] = profile2 != null ? profile2.getUnselectUrl() : null;
                MainTabInfo.NavigationBarInfo background = data.getBackground();
                strArr[11] = background != null ? background.getUrl() : null;
                List listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) strArr);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listListOfNotNull) {
                    if (!StringsKt__StringsJVMKt.isBlank((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        } catch (Exception e) {
            e.printStackTrace();
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
