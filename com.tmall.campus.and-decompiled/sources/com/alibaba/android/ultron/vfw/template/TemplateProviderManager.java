package com.alibaba.android.ultron.vfw.template;

import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TemplateProviderManager {
    public HashMap<String, ITemplateProvider> mTSMap = new HashMap<>();

    public TemplateProviderManager(ViewEngine viewEngine) {
        DinamicXTemplateProvider dinamicXTemplateProvider = new DinamicXTemplateProvider(viewEngine);
        register("dinamicx", dinamicXTemplateProvider);
        register("dinamic", dinamicXTemplateProvider);
    }

    public void register(String str, ITemplateProvider iTemplateProvider) {
        this.mTSMap.put(str, iTemplateProvider);
    }

    public ITemplateProvider getTemplateProvider(String str) {
        return this.mTSMap.get(str);
    }

    public void downloadTemplates(String str, List<DynamicTemplate> list, TemplateDownloadListener templateDownloadListener) {
        ITemplateProvider iTemplateProvider = this.mTSMap.get(str);
        if (iTemplateProvider != null) {
            iTemplateProvider.downloadTemplates(list, templateDownloadListener);
        }
    }
}
