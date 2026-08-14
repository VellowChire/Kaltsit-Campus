package com.taobao.android.dinamicx_v4.loader;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dxv4common.model.animation.DXAnimationModel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXAnimationSectionLoader implements ISectionLoader {
    private final DXConstantSectionLoader constantSectionLoader;
    private List<DXAnimationModel> dxAnimationModelList;

    public DXAnimationSectionLoader(DXConstantSectionLoader dXConstantSectionLoader) {
        this.constantSectionLoader = dXConstantSectionLoader;
    }

    @Override // com.taobao.android.dinamicx_v4.loader.ISectionLoader
    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        this.dxAnimationModelList = new ArrayList();
        short s = dXCodeReader.readShort();
        for (int i = 0; i < s; i++) {
            byte b = dXCodeReader.readByte();
            int i2 = dXCodeReader.readInt();
            this.dxAnimationModelList.add(new DXAnimationModel(b, this.constantSectionLoader.getStringByIndex(i2), dXCodeReader.readInt(), dXCodeReader.readInt(), dXCodeReader.readInt()));
        }
        return true;
    }

    public List<DXAnimationModel> getDxAnimationModelList() {
        return this.dxAnimationModelList;
    }
}
