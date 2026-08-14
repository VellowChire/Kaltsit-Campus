package com.taobao.phenix.loader.file;

import android.content.res.Resources;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.phenix.request.SchemeInfo;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface FileLoader {
    ResponseData load(SchemeInfo schemeInfo, String str, Map<String, String> map) throws Resources.NotFoundException, IOException, UnSupportedSchemeException;
}
