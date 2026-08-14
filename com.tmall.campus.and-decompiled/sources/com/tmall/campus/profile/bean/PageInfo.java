package com.tmall.campus.profile.bean;

import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PageInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/PageInfo;", "", "", "nextPage", "()V", DXBindingXConstant.RESET, "", UTDataCollectorNodeColumn.PAGE, "I", "getPage", "()I", "setPage", "(I)V", "", "curPageCursor", "Ljava/lang/String;", "getCurPageCursor", "()Ljava/lang/String;", "setCurPageCursor", "(Ljava/lang/String;)V", "", "isFirstPage", "()Z", "<init>", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PageInfo {

    @Nullable
    public String curPageCursor;
    public int page = 1;

    public final int getPage() {
        return this.page;
    }

    public final void nextPage() {
        this.page++;
    }

    public final void reset() {
        this.page = 1;
    }

    public final boolean isFirstPage() {
        return this.page == 1;
    }

    @Nullable
    public final String getCurPageCursor() {
        if (this.page == 1) {
            return null;
        }
        return this.curPageCursor;
    }
}
