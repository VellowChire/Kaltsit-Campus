package com.tmall.campus.home.main.mapper;

import com.tmall.campus.p1499ui.bean.SchoolToolsLeftInfo;
import com.tmall.campus.p1499ui.bean.SchoolToolsResourceCode;
import com.tmall.campus.p1499ui.bean.SchoolToolsRightInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SchoolToolsMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\r\u0010\u000b¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/home/main/mapper/SchoolToolsMapper;", "", "Lcom/tmall/campus/ui/bean/SchoolToolsResourceCode;", "data", "", "Lcom/tmall/campus/ui/bean/SchoolToolsResourceCode$SchoolToolsInfo;", "dataFilter", "(Lcom/tmall/campus/ui/bean/SchoolToolsResourceCode;)Ljava/util/List;", "list", "Lcom/tmall/campus/ui/bean/SchoolToolsLeftInfo;", "transformLeftData", "(Ljava/util/List;)Ljava/util/List;", "Lcom/tmall/campus/ui/bean/SchoolToolsRightInfo;", "transformRightData", "<init>", "()V", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSchoolToolsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchoolToolsMapper.kt\ncom/tmall/campus/home/main/mapper/SchoolToolsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,50:1\n766#2:51\n857#2,2:52\n1855#2,2:54\n1864#2,2:56\n1855#2,2:58\n1866#2:60\n*S KotlinDebug\n*F\n+ 1 SchoolToolsMapper.kt\ncom/tmall/campus/home/main/mapper/SchoolToolsMapper\n*L\n14#1:51\n14#1:52,2\n19#1:54,2\n29#1:56,2\n38#1:58,2\n29#1:60\n*E\n"})
public final class SchoolToolsMapper {

    @NotNull
    public static final SchoolToolsMapper INSTANCE = new SchoolToolsMapper();

    @Nullable
    public final List<SchoolToolsResourceCode.SchoolToolsInfo> dataFilter(@NotNull SchoolToolsResourceCode data) {
        SchoolToolsResourceCode.SchoolToolsListCode data2;
        SchoolToolsResourceCode.SchoolToolsContent schoolTools;
        SchoolToolsResourceCode.SchoolToolsList data3;
        Intrinsics.checkNotNullParameter(data, "data");
        SchoolToolsResourceCode.SchoolToolsData resultValue = data.getResultValue();
        List<SchoolToolsResourceCode.SchoolToolsInfo> data4 = (resultValue == null || (data2 = resultValue.getData()) == null || (schoolTools = data2.getSchoolTools()) == null || (data3 = schoolTools.getData()) == null) ? null : data3.getData();
        if (data4 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : data4) {
            SchoolToolsResourceCode.SchoolToolsInfo schoolToolsInfo = (SchoolToolsResourceCode.SchoolToolsInfo) obj;
            List<SchoolToolsResourceCode.SchoolToolsItemInfo> list = schoolToolsInfo != null ? schoolToolsInfo.getList() : null;
            if (!(list == null || list.isEmpty())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<SchoolToolsLeftInfo> transformLeftData(@NotNull List<SchoolToolsResourceCode.SchoolToolsInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (SchoolToolsResourceCode.SchoolToolsInfo schoolToolsInfo : list) {
            if (schoolToolsInfo != null) {
                arrayList.add(new SchoolToolsLeftInfo(schoolToolsInfo.getName()));
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<SchoolToolsRightInfo> transformRightData(@NotNull List<SchoolToolsResourceCode.SchoolToolsInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            SchoolToolsResourceCode.SchoolToolsInfo schoolToolsInfo = (SchoolToolsResourceCode.SchoolToolsInfo) obj;
            if (schoolToolsInfo != null) {
                arrayList.add(new SchoolToolsRightInfo(schoolToolsInfo.getName(), null, null, null, 1, String.valueOf(i)));
                List<SchoolToolsResourceCode.SchoolToolsItemInfo> list2 = schoolToolsInfo.getList();
                if (list2 != null) {
                    for (SchoolToolsResourceCode.SchoolToolsItemInfo schoolToolsItemInfo : list2) {
                        if (schoolToolsItemInfo != null) {
                            arrayList.add(new SchoolToolsRightInfo(schoolToolsInfo.getName(), schoolToolsItemInfo.getIconUrl(), schoolToolsItemInfo.getName(), schoolToolsItemInfo.getJumpUrl(), 2, String.valueOf(i)));
                        }
                    }
                }
            }
            i = i2;
        }
        return arrayList;
    }
}
