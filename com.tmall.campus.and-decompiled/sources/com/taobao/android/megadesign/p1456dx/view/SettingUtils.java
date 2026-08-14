package com.taobao.android.megadesign.p1456dx.view;

import android.content.Context;
import com.ali.alihadeviceevaluator.AliHAHardware;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.global.setting.data.app.AppSettingProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SettingUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, m86443d2 = {"Lcom/taobao/android/megadesign/dx/view/SettingUtils;", "", "()V", "isVideoAutoPlay", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "lowDevice", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class SettingUtils {

    @NotNull
    public static final SettingUtils INSTANCE = new SettingUtils();

    private SettingUtils() {
    }

    public final boolean isVideoAutoPlay(@Nullable Context context) {
        if (lowDevice()) {
            return false;
        }
        return new AppSettingProvider(context).isAutoPlayVideoUnderCurrentNetwork(context);
    }

    public final boolean lowDevice() {
        AliHAHardware aliHAHardware = AliHAHardware.getInstance();
        Intrinsics.checkNotNullExpressionValue(aliHAHardware, "AliHAHardware.getInstance()");
        AliHAHardware.OutlineInfo outlineInfo = aliHAHardware.getOutlineInfo();
        Intrinsics.checkNotNullExpressionValue(outlineInfo, "AliHAHardware.getInstance().outlineInfo");
        return outlineInfo != null && outlineInfo.deviceLevel == 2;
    }
}
