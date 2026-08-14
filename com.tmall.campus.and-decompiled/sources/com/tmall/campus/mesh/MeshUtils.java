package com.tmall.campus.mesh;

import com.mxchip.sdk.mesh.MXMesh;
import com.mxchip.sdk.mesh.bean.MeshState;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.mesh.bean.LightStatus;
import com.tmall.campus.mesh.constant.MeshError;
import com.tmall.campus.mesh.constant.MeshLightStatistics;
import com.tmall.campus.mesh.control.DeviceMessageBuilder;
import com.tmall.campus.mesh.control.DeviceMessageSender;
import com.tmall.campus.utils.BaseMapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.CharsKt__CharJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.network.impl.ResponseProtocolType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: compiled from: MeshUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/mesh/MeshUtils;", "", "Lcom/tmall/campus/mesh/ProxyConnectCallback;", "callback", "", "subscribeProxyGroups", "(Lcom/tmall/campus/mesh/ProxyConnectCallback;)V", "", AlipayConstant.SSO_ALIPAY_UUID_KEY, "", "", "groupAdds", "Lcom/tmall/campus/mesh/MessageCallback;", "subscribeGroups", "(Ljava/lang/String;Ljava/util/List;Lcom/tmall/campus/mesh/MessageCallback;)V", "hex", "toLittleEndianHex", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/tmall/campus/mesh/bean/LightStatus;", "extractLightInfo", "(Ljava/lang/String;)Lcom/tmall/campus/mesh/bean/LightStatus;", "Lcom/tmall/campus/mesh/MeshErrorMapper;", "errorMapper$delegate", "Lkotlin/Lazy;", "getErrorMapper", "()Lcom/tmall/campus/mesh/MeshErrorMapper;", "errorMapper", "<init>", "()V", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMeshUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeshUtils.kt\ncom/tmall/campus/mesh/MeshUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,156:1\n1855#2,2:157\n1855#2,2:159\n1603#2,9:161\n1855#2:170\n1856#2:172\n1612#2:173\n1549#2:174\n1620#2,3:175\n1#3:171\n1#3:178\n*S KotlinDebug\n*F\n+ 1 MeshUtils.kt\ncom/tmall/campus/mesh/MeshUtils\n*L\n41#1:157,2\n57#1:159,2\n88#1:161,9\n88#1:170\n88#1:172\n88#1:173\n112#1:174\n112#1:175,3\n88#1:171\n*E\n"})
public final class MeshUtils {

    @NotNull
    public static final MeshUtils INSTANCE = new MeshUtils();

    /* JADX INFO: renamed from: errorMapper$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy errorMapper = LazyKt__LazyJVMKt.lazy(new Function0<MeshErrorMapper>() { // from class: com.tmall.campus.mesh.MeshUtils$errorMapper$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MeshErrorMapper invoke() {
            return new MeshErrorMapper();
        }
    });

    public final MeshErrorMapper getErrorMapper() {
        return (MeshErrorMapper) errorMapper.getValue();
    }

    public final void subscribeProxyGroups(@NotNull final ProxyConnectCallback callback) {
        int[] intArray;
        Intrinsics.checkNotNullParameter(callback, "callback");
        String ack_group_address_list = MeshLightStatistics.INSTANCE.getACK_GROUP_ADDRESS_LIST();
        try {
            JSONArray jSONArray = new JSONArray(ack_group_address_list);
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                String string = jSONArray.getString(((IntIterator) it).nextInt());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.trim((CharSequence) string).toString(), 16);
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "MeshSDK", "解析组播地址列表失败: " + ack_group_address_list + ResponseProtocolType.COMMENT + e.getMessage(), null, 4, null);
            intArray = new int[0];
        }
        MXMesh.INSTANCE.addProxyFilter(intArray, new Function2<MeshState, Map<String, ? extends Object>, Unit>() { // from class: com.tmall.campus.mesh.MeshUtils.subscribeProxyGroups.1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo86887invoke(MeshState meshState, Map<String, ? extends Object> map) {
                invoke2(meshState, map);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MeshState meshState, @Nullable Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(meshState, "meshState");
                if (meshState == MeshState.SUCCESS) {
                    Logger.e$default(Logger.INSTANCE, "MeshSDK", "代理节点订阅 0XD000 和 0XD003 地址成功", null, 4, null);
                    MeshLogger.INSTANCE.report("group", 6050, true, "加群组", "uuid=proxy");
                    callback.onConnected();
                } else {
                    Logger.e$default(Logger.INSTANCE, "MeshSDK", "代理节点订阅组播地址失败", null, 4, null);
                    MeshLogger.INSTANCE.report("group", 6050, false, "加群组", "uuid=proxy");
                    callback.onDisconnected((MeshError) BaseMapper.transform$default(MeshUtils.INSTANCE.getErrorMapper(), meshState, 0, 2, null));
                }
            }
        });
    }

    public final void subscribeGroups(@NotNull String uuid, @Nullable List<Integer> groupAdds, @NotNull MessageCallback callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (groupAdds != null) {
            List<Integer> list = groupAdds;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("%04X", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                arrayList.add(str);
            }
            DeviceMessageSender.INSTANCE.sendSet(uuid, DeviceMessageBuilder.INSTANCE.buildAddToGroupsCommand(arrayList), callback);
        }
    }

    @NotNull
    public final String toLittleEndianHex(@NotNull String hex) {
        Intrinsics.checkNotNullParameter(hex, "hex");
        String strPadStart = StringsKt__StringsKt.padStart(hex, 4, '0');
        String strSubstring = strPadStart.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = strPadStart.substring(2, 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2 + strSubstring;
    }

    @Nullable
    public final LightStatus extractLightInfo(@NotNull String hex) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(hex, "hex");
        String upperCase = hex.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        try {
            Integer numExtractLightInfo$extractByteAfterTag = extractLightInfo$extractByteAfterTag(upperCase, "0001");
            if (numExtractLightInfo$extractByteAfterTag != null) {
                boolValueOf = Boolean.valueOf(numExtractLightInfo$extractByteAfterTag.intValue() != 0);
            } else {
                boolValueOf = null;
            }
            Integer numExtractLightInfo$extractByteAfterTag2 = extractLightInfo$extractByteAfterTag(upperCase, "2101");
            Integer numExtractLightInfo$extractByteAfterTag3 = extractLightInfo$extractByteAfterTag(upperCase, "F101");
            Logger.d$default(Logger.INSTANCE, "MeshSDK", "extractLightInfo: isOn=" + boolValueOf + ", brightness=" + numExtractLightInfo$extractByteAfterTag2 + ", colorTemp=" + numExtractLightInfo$extractByteAfterTag3, null, 4, null);
            return new LightStatus(boolValueOf, numExtractLightInfo$extractByteAfterTag2, numExtractLightInfo$extractByteAfterTag3);
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "MeshSDK", "解析灯具状态数据失败: " + hex + ResponseProtocolType.COMMENT + e.getMessage(), null, 4, null);
            return null;
        }
    }

    public static final Integer extractLightInfo$extractByteAfterTag(String str, String str2) {
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        if (iIndexOf$default < 0 || str2.length() + iIndexOf$default + 2 > str.length()) {
            return null;
        }
        String strSubstring = str.substring(str2.length() + iIndexOf$default, iIndexOf$default + str2.length() + 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return Integer.valueOf(Integer.parseInt(strSubstring, CharsKt__CharJVMKt.checkRadix(16)));
    }
}
