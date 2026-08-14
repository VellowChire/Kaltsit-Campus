package com.tmall.campus.mesh.bean;

import com.tmall.campus.mesh.bean.LocalMeshConfig;
import com.tmall.campus.mesh.bean.MeshConfig;
import com.tmall.campus.utils.BaseMapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LocalMeshConfigMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J \u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nH\u0002J \u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\nH\u0002¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/mesh/bean/LocalMeshConfigMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "Lcom/tmall/campus/mesh/bean/LocalMeshConfig;", "Lcom/tmall/campus/mesh/bean/MeshConfig;", "()V", "transform", "data", "index", "", "transformLocalNetKeys", "", "Lcom/tmall/campus/mesh/bean/LocalMeshConfig$LocalNetKey;", "netKeys", "Lcom/tmall/campus/mesh/bean/MeshConfig$NetKey;", "transformNodes", "Lcom/tmall/campus/mesh/bean/LocalMeshConfig$Nodes;", "nodes", "Lcom/tmall/campus/mesh/bean/MeshConfig$Nodes;", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nLocalMeshConfigMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalMeshConfigMapper.kt\ncom/tmall/campus/mesh/bean/LocalMeshConfigMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1549#2:37\n1620#2,3:38\n1549#2:41\n1620#2,2:42\n1549#2:44\n1620#2,3:45\n1622#2:48\n*S KotlinDebug\n*F\n+ 1 LocalMeshConfigMapper.kt\ncom/tmall/campus/mesh/bean/LocalMeshConfigMapper\n*L\n16#1:37\n16#1:38,3\n28#1:41\n28#1:42,2\n31#1:44\n31#1:45,3\n28#1:48\n*E\n"})
public final class LocalMeshConfigMapper extends BaseMapper<LocalMeshConfig, MeshConfig> {
    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    public LocalMeshConfig transform(@NotNull MeshConfig data, int index) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<MeshConfig.NetKey> netKeys = data.getNetKeys();
        List<LocalMeshConfig.LocalNetKey> listTransformLocalNetKeys = transformLocalNetKeys(netKeys != null ? CollectionsKt___CollectionsKt.filterNotNull(netKeys) : null);
        List<MeshConfig.Nodes> nodes = data.getNodes();
        return new LocalMeshConfig(listTransformLocalNetKeys, transformNodes(nodes != null ? CollectionsKt___CollectionsKt.filterNotNull(nodes) : null));
    }

    public final List<LocalMeshConfig.Nodes> transformNodes(List<MeshConfig.Nodes> nodes) {
        if (nodes == null) {
            return null;
        }
        List<MeshConfig.Nodes> list = nodes;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (MeshConfig.Nodes nodes2 : list) {
            arrayList.add(new LocalMeshConfig.Nodes(nodes2.getAppKeys(), nodes2.getUnicastAddress(), nodes2.getUuid(), nodes2.getDeviceKey(), nodes2.getGroupAdds()));
        }
        return arrayList;
    }

    public final List<LocalMeshConfig.LocalNetKey> transformLocalNetKeys(List<MeshConfig.NetKey> netKeys) {
        ArrayList arrayList;
        if (netKeys == null) {
            return null;
        }
        List<MeshConfig.NetKey> list = netKeys;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (MeshConfig.NetKey netKey : list) {
            String key = netKey.getKey();
            List<MeshConfig.AppKey> appKeys = netKey.getAppKeys();
            if (appKeys != null) {
                List<MeshConfig.AppKey> list2 = appKeys;
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (MeshConfig.AppKey appKey : list2) {
                    arrayList.add(appKey != null ? appKey.getKey() : null);
                }
            } else {
                arrayList = null;
            }
            arrayList2.add(new LocalMeshConfig.LocalNetKey(key, arrayList, netKey.getIVIndex()));
        }
        return arrayList2;
    }
}
