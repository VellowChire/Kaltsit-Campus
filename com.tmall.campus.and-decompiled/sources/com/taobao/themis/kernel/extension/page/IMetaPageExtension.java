package com.taobao.themis.kernel.extension.page;

import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IMetaPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IMetaPageExtension extends IPageExtension {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: IMetaPageExtension.kt */
    public interface OnMetaGetCallback {
        void onMetaGet(@Nullable JSONObject jSONObject);
    }

    void setMeta(@Nullable String str);

    /* JADX INFO: compiled from: IMetaPageExtension.kt */
    public static final class DefaultImpls {
        public static void onBindContext(@NotNull IMetaPageExtension iMetaPageExtension) {
            Intrinsics.checkNotNullParameter(iMetaPageExtension, "this");
            IPageExtension.DefaultImpls.onBindContext(iMetaPageExtension);
        }

        public static void onRegister(@NotNull IMetaPageExtension iMetaPageExtension, @NotNull ITMSPage page) {
            Intrinsics.checkNotNullParameter(iMetaPageExtension, "this");
            Intrinsics.checkNotNullParameter(page, "page");
            IPageExtension.DefaultImpls.onRegister(iMetaPageExtension, page);
        }

        public static void onUnRegister(@NotNull IMetaPageExtension iMetaPageExtension) {
            Intrinsics.checkNotNullParameter(iMetaPageExtension, "this");
            IPageExtension.DefaultImpls.onUnRegister(iMetaPageExtension);
        }
    }

    /* JADX INFO: compiled from: IMetaPageExtension.kt */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String[] metaKeys = {"WV.Meta.Share.Title", "WV.Meta.Share.Url", "WV.Meta.Share.Image", "WV.Meta.Share.Text", "WV.Meta.Share.Disabled", "WV.Meta.Share.Targets", "WV.Meta.Share.BizId"};

        @NotNull
        public final String getMetaDataScript() {
            int length = metaKeys.length;
            String strStringPlus = "(function(){var d=document,r={}";
            String strStringPlus2 = "";
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.getDefault(), ",n%d='%s',e%d=d.getElementById(n%d)", Arrays.copyOf(new Object[]{Integer.valueOf(i), metaKeys[i], Integer.valueOf(i), Integer.valueOf(i)}, 4));
                Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
                strStringPlus = Intrinsics.stringPlus(strStringPlus, str);
                String str2 = String.format(Locale.getDefault(), "if(e%d){r[n%d]=e%d.getAttribute('value')}", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i), Integer.valueOf(i)}, 3));
                Intrinsics.checkNotNullExpressionValue(str2, "format(locale, format, *args)");
                strStringPlus2 = Intrinsics.stringPlus(strStringPlus2, str2);
                i = i2;
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str3 = String.format(";%sreturn JSON.stringify(r);})()", Arrays.copyOf(new Object[]{strStringPlus2}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(format, *args)");
            return Intrinsics.stringPlus(strStringPlus, str3);
        }
    }
}
