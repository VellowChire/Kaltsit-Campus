package com.taobao.android.dinamicx.template.loader.binary;

import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXEnumLoader {
    private DXLongSparseArray<Map<String, Integer>> enumMap;
    private DXStringLoader varStringLoader;

    public DXEnumLoader(DXStringLoader dXStringLoader) {
        this.varStringLoader = dXStringLoader;
    }

    public boolean loadFromBuffer(int i, DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        if (i == 0) {
            return true;
        }
        int pos = dXCodeReader.getPos();
        short s = dXCodeReader.readShort();
        if (s < 0) {
            dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_ENUM_LOADER_COUNT_ERROR, "totalSize < 0"));
            return false;
        }
        this.enumMap = new DXLongSparseArray<>(s);
        for (int i2 = 0; i2 < s; i2++) {
            long j = dXCodeReader.readLong();
            byte b = dXCodeReader.readByte();
            if (b <= 0) {
                dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_ENUM_LOADER_ERROR, "count <= 0"));
                return false;
            }
            HashMap map = new HashMap(b);
            int i3 = 0;
            while (i3 < b) {
                map.put(this.varStringLoader.getString(dXCodeReader.readLong()), Integer.valueOf(dXCodeReader.readInt()));
                i3++;
                pos = pos;
            }
            this.enumMap.put(j, map);
        }
        if (dXCodeReader.getPos() - pos == i) {
            return true;
        }
        dXRuntimeContext.getDxError().dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_PIPELINE, "Pipeline_Stage_Load_Binary", DXError.DXERROR_PIPELINE_BINARY_FILE_ENUM_LOADER_ERROR, "reader.getPos() - startPos != length"));
        return false;
    }

    public DXLongSparseArray<Map<String, Integer>> getEnumMap() {
        return this.enumMap;
    }
}
