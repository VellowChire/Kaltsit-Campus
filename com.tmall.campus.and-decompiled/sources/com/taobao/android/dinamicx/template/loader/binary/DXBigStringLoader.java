package com.taobao.android.dinamicx.template.loader.binary;

import android.util.Log;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;

/* JADX INFO: loaded from: classes6.dex */
public class DXBigStringLoader implements IDXStringSupport {
    private static final String TAG = "DXBigStringLoader";
    private int bigStringLength;
    private int bigStringStartPos;
    private DXLongSparseArray<String> mIndex2String;

    public void setBigStringStartPos(int i) {
        this.bigStringStartPos = i;
    }

    public void setBigStringLength(int i) {
        this.bigStringLength = i;
    }

    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        if (this.bigStringLength == 0) {
            return true;
        }
        int i = this.bigStringStartPos;
        if (i <= 0) {
            return false;
        }
        dXCodeReader.seek(i);
        int maxSize = dXCodeReader.getMaxSize();
        short s = dXCodeReader.readShort();
        if (s < 0) {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_VARSTRING_LOADER_COUNT_ERROR));
            return false;
        }
        this.mIndex2String = new DXLongSparseArray<>(s);
        for (int i2 = 0; i2 < s; i2++) {
            long j = dXCodeReader.readLong();
            int i3 = dXCodeReader.readInt();
            if (dXCodeReader.getPos() + i3 > maxSize) {
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_BIGSTRING_LOADER_ERROR));
                Log.e(TAG, "read bigstring over");
                return false;
            }
            this.mIndex2String.put(j, new String(dXCodeReader.getCode(), dXCodeReader.getPos(), i3));
            dXCodeReader.seekBy(i3);
        }
        return true;
    }

    @Override // com.taobao.android.dinamicx.template.loader.binary.IDXStringSupport
    public String getString(long j) {
        DXLongSparseArray<String> dXLongSparseArray = this.mIndex2String;
        if (dXLongSparseArray != null && dXLongSparseArray.get(j) != null) {
            return this.mIndex2String.get(j);
        }
        if (!DinamicXEngine.isDebug()) {
            return null;
        }
        Log.e(TAG, "getString null:" + j);
        return null;
    }
}
