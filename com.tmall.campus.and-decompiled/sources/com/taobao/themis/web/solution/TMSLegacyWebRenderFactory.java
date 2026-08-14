package com.taobao.themis.web.solution;

import androidx.annotation.NonNull;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.render_factory.TMSBaseRenderFactory;
import com.taobao.themis.kernel.runtime.TMSRenderListener;
import com.taobao.themis.kernel.runtime.TMSRenderProtocol;
import com.taobao.themis.web.runtime.TMSWebRender;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class TMSLegacyWebRenderFactory extends TMSBaseRenderFactory implements Serializable {
    public TMSLegacyWebRenderFactory(@NonNull TMSInstance tMSInstance) {
        super(tMSInstance);
    }

    @Override // com.taobao.themis.kernel.render_factory.ITMSRenderFactory
    @NonNull
    public TMSRenderProtocol createRender(@NonNull ITMSPage iTMSPage, @NonNull TMSRenderListener tMSRenderListener) {
        return new TMSWebRender(iTMSPage, tMSRenderListener);
    }
}
