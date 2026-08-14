package com.tmall.campus.mesh.control;

import com.tmall.campus.mesh.MeshUtils;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DeviceMessageBuilder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0015\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\t¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/mesh/control/DeviceMessageBuilder;", "", "", "buildLightOnCommand", "()Ljava/lang/String;", "buildLightOffCommand", "", "brightness", "buildSetBrightnessCommand", "(I)Ljava/lang/String;", "colorTemp", "buildSetColorTempCommand", "", "group", "buildAddToGroupsCommand", "(Ljava/util/List;)Ljava/lang/String;", "buildGetStatusCommand", "percent", "percentToHex", "<init>", "()V", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDeviceMessageBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceMessageBuilder.kt\ncom/tmall/campus/mesh/control/DeviceMessageBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1855#2,2:98\n*S KotlinDebug\n*F\n+ 1 DeviceMessageBuilder.kt\ncom/tmall/campus/mesh/control/DeviceMessageBuilder\n*L\n71#1:98,2\n*E\n"})
public final class DeviceMessageBuilder {

    @NotNull
    public static final DeviceMessageBuilder INSTANCE = new DeviceMessageBuilder();

    @NotNull
    public final String buildLightOnCommand() {
        return "000101";
    }

    @NotNull
    public final String buildLightOffCommand() {
        return "000100";
    }

    @NotNull
    public final String buildSetBrightnessCommand(int brightness) {
        return "2101" + percentToHex(brightness);
    }

    @NotNull
    public final String buildSetColorTempCommand(int colorTemp) {
        return "F101" + percentToHex(colorTemp);
    }

    @NotNull
    public final String buildAddToGroupsCommand(@NotNull List<String> group) {
        Intrinsics.checkNotNullParameter(group, "group");
        StringBuilder sb = new StringBuilder("0D00");
        for (String str : group) {
            sb.append("00");
            sb.append(MeshUtils.INSTANCE.toLittleEndianHex(str));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final String buildGetStatusCommand() {
        return "00012101F101";
    }

    @NotNull
    public final String percentToHex(int percent) {
        if (percent < 0 || percent > 100) {
            percent = 100;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(percent)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
