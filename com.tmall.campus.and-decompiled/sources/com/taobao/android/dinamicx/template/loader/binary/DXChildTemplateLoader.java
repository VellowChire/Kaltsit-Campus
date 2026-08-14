package com.taobao.android.dinamicx.template.loader.binary;

import android.content.Context;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.download.DXTemplatePackageInfo;
import com.taobao.android.dinamicx.template.loader.DXBinaryLoader;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXChildTemplateLoader {
    private int childTemplateLength;
    private int childTemplateStartPos;
    private int START_TAG = 1;
    private int END_TAG = 2;
    private Map<String, DXWidgetNode> childTemplatesMap = new HashMap();

    public Map<String, DXWidgetNode> loadChildTemplates(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext, Context context) {
        int i = this.childTemplateStartPos;
        if (i <= 0 || this.childTemplateLength <= 0) {
            return null;
        }
        if (!dXCodeReader.seek(i)) {
            DXLog.m78477e((String) null, "DXChildTemplateLoader 解析子模版区失败 !codeReader.seek(childTemplateStartPos)");
        }
        int i2 = dXCodeReader.readInt();
        if (i2 <= 0) {
            return null;
        }
        DXTemplateItem dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
        for (int i3 = 0; i3 < i2; i3++) {
            if (dXCodeReader.readByte() != this.START_TAG) {
                DXLog.m78477e((String) null, "DXChildTemplateLoader 解析子模版区失败 startTag != START_TAG)");
                return null;
            }
            short s = dXCodeReader.readShort();
            String str = new String(dXCodeReader.getCode(), dXCodeReader.getPos(), (int) s);
            dXCodeReader.seekBy(s);
            short s2 = dXCodeReader.readShort();
            int i4 = dXCodeReader.readInt();
            byte[] bArr = new byte[i4];
            System.arraycopy(dXCodeReader.getCode(), dXCodeReader.getPos(), bArr, 0, i4);
            dXCodeReader.seekBy(i4);
            if (dXCodeReader.readByte() != this.END_TAG) {
                DXLog.m78477e((String) null, "DXChildTemplateLoader 解析子模版区失败 endTag != END_TAG)");
                return null;
            }
            DXBinaryLoader dXBinaryLoader = new DXBinaryLoader();
            DXTemplateItem dXTemplateItem = new DXTemplateItem();
            dXTemplateItem.name = str;
            dXTemplateItem.version = s2;
            DXTemplatePackageInfo dXTemplatePackageInfo = new DXTemplatePackageInfo();
            DXTemplatePackageInfo dXTemplatePackageInfo2 = dxTemplateItem.packageInfo;
            dXTemplatePackageInfo.mainFilePath = dXTemplatePackageInfo2.mainFilePath;
            dXTemplatePackageInfo.subFilePathDict = dXTemplatePackageInfo2.subFilePathDict;
            dXTemplateItem.packageInfo = dXTemplatePackageInfo;
            DXRuntimeContext dXRuntimeContextCloneWithWidgetNode = dXRuntimeContext.cloneWithWidgetNode(null);
            dXRuntimeContextCloneWithWidgetNode.setDxTemplateItem(dXTemplateItem);
            DXWidgetNode dXWidgetNodeLoadFromBuffer = dXBinaryLoader.loadFromBuffer(bArr, dXRuntimeContextCloneWithWidgetNode, context, false);
            this.childTemplatesMap.put(str + "_" + ((int) s2), dXWidgetNodeLoadFromBuffer);
        }
        return this.childTemplatesMap;
    }

    public void setChildTemplateStartPos(int i) {
        this.childTemplateStartPos = i;
    }

    public void setChildTemplateLength(int i) {
        this.childTemplateLength = i;
    }

    public DXWidgetNode getTemplateWidget(String str) {
        if (str == null) {
            return null;
        }
        return this.childTemplatesMap.get(str);
    }
}
