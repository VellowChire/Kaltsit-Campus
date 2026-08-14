package com.alibaba.android.ultron.vfw.template;

import com.taobao.android.ultron.common.model.DynamicTemplate;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ITemplateProvider {
    void downloadTemplates(List<DynamicTemplate> list, TemplateDownloadListener templateDownloadListener);
}
