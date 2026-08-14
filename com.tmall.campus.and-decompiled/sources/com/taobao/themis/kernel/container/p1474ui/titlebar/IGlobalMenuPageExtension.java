package com.taobao.themis.kernel.container.p1474ui.titlebar;

import com.taobao.themis.kernel.extension.page.IPageExtension;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IGlobalMenuPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IGlobalMenuPageExtension extends IPageExtension {

    /* JADX INFO: compiled from: IGlobalMenuPageExtension.kt */
    @JvmInline
    public static final class MenuItemType {
        @NotNull
        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static String m87168constructorimpl(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }
    }

    /* JADX INFO: compiled from: IGlobalMenuPageExtension.kt */
    public static abstract class TMSMenuItem {
    }
}
