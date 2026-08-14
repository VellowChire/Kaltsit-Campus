package com.taobao.android.dinamicx_v4.loader;

import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;

/* JADX INFO: loaded from: classes6.dex */
public class DXHeaderLoader implements ISectionLoader {
    private static final String FILE_START_TAG = "ALIDX";
    public static final int MAJOR_VERSION = 4;
    private static final String TAG = "DXHeaderLoader";
    private int minorVersion;
    private int sectionLen;
    private int sectionStart;
    private String templateName;
    private long templateVersion;

    public void setSectionStart(int i) {
        this.sectionStart = i;
    }

    public void setSectionLen(int i) {
        this.sectionLen = i - this.sectionStart;
    }

    @Override // com.taobao.android.dinamicx_v4.loader.ISectionLoader
    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        dXCodeReader.seek(this.sectionStart);
        if (!FILE_START_TAG.equals(new String(dXCodeReader.getCode(), 0, 5))) {
            throw new DXLoaderException("文件不合法");
        }
        dXCodeReader.seekBy(5);
        if (dXCodeReader.readByte() != 4) {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_MAJOR_VERSION_ERROR));
            return false;
        }
        this.minorVersion = dXCodeReader.readShort();
        short s = dXCodeReader.readShort();
        this.templateName = new String(dXCodeReader.getCode(), dXCodeReader.getPos(), (int) s);
        dXCodeReader.seekBy(s);
        this.templateVersion = dXCodeReader.readLong();
        return true;
    }

    public int getMinorVersion() {
        return this.minorVersion;
    }

    public String getTemplateName() {
        return this.templateName;
    }

    public long getTemplateVersion() {
        return this.templateVersion;
    }
}
