package com.tmall.campus.p1494im;

import com.alibaba.dingpaas.base.DPSError;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IMLoginCallback.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/im/IMLoginCallback;", "", "authFail", "", "error", "Lcom/alibaba/dingpaas/base/DPSError;", "authSuccess", "kickout", "s", "", "campus_im_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface IMLoginCallback {
    void authFail(@Nullable DPSError error);

    void authSuccess();

    void kickout(@NotNull String s);
}
