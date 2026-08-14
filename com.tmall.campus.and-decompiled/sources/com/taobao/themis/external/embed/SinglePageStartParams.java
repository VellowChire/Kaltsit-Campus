package com.taobao.themis.external.embed;

import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSStartParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, m86443d2 = {"Lcom/taobao/themis/external/embed/SinglePageStartParams;", "Lcom/taobao/themis/external/embed/StartParams;", "Ljava/io/Serializable;", "()V", "bgTransparent", "", "getBgTransparent", "()Ljava/lang/Boolean;", "setBgTransparent", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public class SinglePageStartParams extends StartParams implements Serializable {

    @Nullable
    private Boolean bgTransparent;

    @Nullable
    public Boolean getBgTransparent() {
        return this.bgTransparent;
    }

    public void setBgTransparent(@Nullable Boolean bool) {
        this.bgTransparent = bool;
    }
}
