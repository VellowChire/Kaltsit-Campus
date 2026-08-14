package com.taobao.android.dinamicx_v4.loader;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dxv4common.model.command.DXCommandInfo;
import com.taobao.android.dxv4common.model.command.DXExeExprCommandInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXCommandSectionLoader implements ISectionLoader {
    private List<DXCommandInfo> dxCommandInfoList = new ArrayList();
    private DXIndexSectionLoader indexSectionLoader;

    public List<DXCommandInfo> getDxCommandInfoList() {
        return this.dxCommandInfoList;
    }

    public DXCommandSectionLoader(DXIndexSectionLoader dXIndexSectionLoader) {
        this.indexSectionLoader = dXIndexSectionLoader;
    }

    @Override // com.taobao.android.dinamicx_v4.loader.ISectionLoader
    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        dXCodeReader.seek(this.indexSectionLoader.getCommandStart());
        int i = dXCodeReader.readInt();
        if (i > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                DXExeExprCommandInfo dXExeExprCommandInfo = dXCodeReader.readShort() != 1 ? null : new DXExeExprCommandInfo(dXCodeReader.readInt());
                if (dXExeExprCommandInfo != null) {
                    this.dxCommandInfoList.add(dXExeExprCommandInfo);
                }
            }
        }
        return true;
    }
}
