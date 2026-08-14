package com.taobao.android.dxv4common.logic.p1455js;

import android.text.TextUtils;
import android.util.Pair;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.download.DXTemplatePackageInfo;
import com.taobao.android.dinamicx.template.loader.DXFileManager;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes6.dex */
public class DXJSLogicBytesTask implements Runnable {
    private static final String CONST_CONFIG_FILE_LIST = "modules";
    private static final int MAIN_DX_LENGTH = 7;
    private static final String PREFIX_LOGIC_CONFIG = "/config.json";
    private static final String PREFIX_LOGIC_FILE = "logic";
    WeakReference<DXWidgetNode> weakNode;

    public static void asyncLoadData(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode.getDxv4Properties().getLogicData() != null) {
            return;
        }
        DXRunnableManager.runOnWorkThread(new DXJSLogicBytesTask(new WeakReference(dXWidgetNode)));
    }

    public static void syncLoadData(DXWidgetNode dXWidgetNode) {
        new DXJSLogicBytesTask(new WeakReference(dXWidgetNode)).run();
    }

    public DXJSLogicBytesTask(WeakReference<DXWidgetNode> weakReference) {
        this.weakNode = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        DXTemplateItem dxTemplateItem;
        DXTemplatePackageInfo dXTemplatePackageInfo;
        JSONObject jSONFile;
        try {
            DXWidgetNode dXWidgetNode = this.weakNode.get();
            if (dXWidgetNode == null || (dxTemplateItem = dXWidgetNode.getDXRuntimeContext().getDxTemplateItem()) == null || (dXTemplatePackageInfo = dxTemplateItem.packageInfo) == null) {
                return;
            }
            String strSubstring = dXTemplatePackageInfo.mainFilePath.substring(0, r1.length() - 7);
            if (TextUtils.isEmpty(strSubstring)) {
                return;
            }
            String str = strSubstring + PREFIX_LOGIC_FILE;
            String str2 = str + PREFIX_LOGIC_CONFIG;
            if (new File(str2).exists() && (jSONFile = DXFileManager.getInstance().readJSONFile(str2, dXWidgetNode.getDXRuntimeContext())) != null) {
                JSONArray jSONArray = jSONFile.getJSONArray(CONST_CONFIG_FILE_LIST);
                String string = jSONFile.getString("type");
                DXLog.m78471d(str);
                LinkedList linkedList = new LinkedList();
                for (int i = 0; i < jSONArray.size(); i++) {
                    Object obj = jSONArray.get(i);
                    if (obj instanceof String) {
                        linkedList.add(new Pair<>((String) obj, DXFileManager.getInstance().load(str + DXTemplateNamePathUtil.DIR + obj + "." + string, dXWidgetNode.getDXRuntimeContext())));
                    }
                }
                dXWidgetNode.getDxv4Properties().setLogicData(linkedList);
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }
}
