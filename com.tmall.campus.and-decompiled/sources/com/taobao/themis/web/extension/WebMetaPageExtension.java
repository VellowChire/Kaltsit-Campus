package com.taobao.themis.web.extension;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.extension.page.IMetaPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebMetaPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class WebMetaPageExtension implements IMetaPageExtension {

    @NotNull
    public final AtomicBoolean alreadyGetMeta;

    @NotNull
    public final CopyOnWriteArraySet<IMetaPageExtension.OnMetaGetCallback> callbacks;

    @Nullable
    public JSONObject metaDataObject;

    @NotNull
    public final ITMSPage page;

    public WebMetaPageExtension(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.callbacks = new CopyOnWriteArraySet<>();
        this.alreadyGetMeta = new AtomicBoolean(false);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        IMetaPageExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage iTMSPage) {
        IMetaPageExtension.DefaultImpls.onRegister(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        IMetaPageExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IMetaPageExtension
    public void setMeta(@Nullable String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    if (StringsKt__StringsJVMKt.startsWith$default(str, "\"", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str, "\"", false, 2, null)) {
                        str = str.substring(1, str.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String…ing(startIndex, endIndex)");
                    }
                    this.metaDataObject = JSON.parseObject(StringsKt__StringsJVMKt.replace$default(str, "\\", "", false, 4, (Object) null));
                }
            } catch (Exception unused) {
                this.metaDataObject = null;
            }
        }
        this.alreadyGetMeta.set(true);
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            ((IMetaPageExtension.OnMetaGetCallback) it.next()).onMetaGet(this.metaDataObject);
        }
        this.callbacks.clear();
    }
}
