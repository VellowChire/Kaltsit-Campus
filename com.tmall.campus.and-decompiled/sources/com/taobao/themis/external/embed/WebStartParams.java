package com.taobao.themis.external.embed;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebStartParms.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m86443d2 = {"Lcom/taobao/themis/external/embed/WebStartParams;", "Lcom/taobao/themis/external/embed/SinglePageStartParams;", "Ljava/io/Serializable;", "()V", WeexContainerFragment.KEY_INIT_DATA, "Lcom/alibaba/fastjson/JSONObject;", "getInitData", "()Lcom/alibaba/fastjson/JSONObject;", "setInitData", "(Lcom/alibaba/fastjson/JSONObject;)V", "themis_web_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class WebStartParams extends SinglePageStartParams implements Serializable {

    @Nullable
    private JSONObject initData;

    @Nullable
    public final JSONObject getInitData() {
        return this.initData;
    }

    public final void setInitData(@Nullable JSONObject jSONObject) {
        this.initData = jSONObject;
    }
}
