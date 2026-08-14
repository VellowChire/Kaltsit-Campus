package com.taobao.android.dxcommon.func;

import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dinamicx_v4.loader.DXLoaderException;
import com.taobao.android.dxcommon.DXConstantSectionLoader;
import com.taobao.android.dxcommon.expression.DXExprException;
import com.taobao.android.dxcommon.func.model.DXFuncInvokeCodeInfo;
import com.taobao.android.dxcommon.func.model.DXFuncModel;
import com.taobao.android.dxcommon.func.model.DXFuncReturnConstCodeInfo;
import com.taobao.android.dxcommon.func.model.IDXFuncCodeInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXFuncSectionLoader {
    private DXConstantSectionLoader constantSectionLoader;
    private List<DXFuncModel> funcModels;
    private int len;
    private int start;

    public void setStart(int i) {
        this.start = i;
    }

    public void setLen(int i) {
        this.len = i;
    }

    public DXFuncSectionLoader(DXConstantSectionLoader dXConstantSectionLoader) {
        this.constantSectionLoader = dXConstantSectionLoader;
    }

    public boolean loadFromBuffer(DXCodeReader dXCodeReader) {
        IDXFuncCodeInfo dXFuncInvokeCodeInfo;
        dXCodeReader.seek(this.start);
        int i = dXCodeReader.readInt();
        if (i <= 0) {
            return true;
        }
        this.funcModels = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = dXCodeReader.readByte();
            short[] sArr = new short[i3];
            short[] sArr2 = new short[i3];
            for (byte b = 0; b < i3; b = (byte) (b + 1)) {
                sArr[b] = dXCodeReader.readByte();
                sArr2[b] = dXCodeReader.readShort();
            }
            byte b2 = dXCodeReader.readByte();
            int i4 = dXCodeReader.readInt();
            ArrayList arrayList = i4 > 0 ? new ArrayList() : null;
            for (int i5 = 0; i5 < i4; i5++) {
                byte b3 = dXCodeReader.readByte();
                if (b3 == 2) {
                    dXFuncInvokeCodeInfo = new DXFuncInvokeCodeInfo(dXCodeReader.readInt());
                } else if (b3 == 3) {
                    dXFuncInvokeCodeInfo = new DXFuncReturnConstCodeInfo(b2);
                    dXFuncInvokeCodeInfo.init(dXCodeReader, this.constantSectionLoader);
                } else {
                    throw new DXExprException("不认识的code类型 " + ((int) b3));
                }
                arrayList.add(dXFuncInvokeCodeInfo);
            }
            this.funcModels.add(new DXFuncModel("", i3, sArr, sArr2, b2, arrayList));
        }
        if (this.len == dXCodeReader.getPos() - this.start) {
            return true;
        }
        throw new DXLoaderException("读取方法区失败，读取的长度跟写入的长度对不上 ");
    }

    public List<DXFuncModel> getFuncModels() {
        return this.funcModels;
    }
}
