package com.taobao.android.dinamicx_v4.loader.header_extension;

import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.template.loader.binary.DXCodeReader;
import com.taobao.android.dinamicx_v4.loader.DXHeaderLoader;
import com.taobao.android.dinamicx_v4.loader.ISectionLoader;

/* JADX INFO: loaded from: classes6.dex */
public class DXHeaderExtensionLoader implements ISectionLoader {
    public static final byte DXBinaryLogicProductCategoryFlexa = 2;
    public static final byte DXBinaryLogicProductCategoryHyengine = 1;
    public static final byte DXBinaryLogicProductCategoryInvalid = -1;
    public static final byte DXBinaryLogicProductCategoryJS = 3;
    public static final byte DXBinaryLogicProductCategoryJSV400 = 0;
    private DXHeaderLoader dxHeaderLoader;
    private int extentionTotalLen = 0;
    private String kotlinVersion;
    private byte logicProductCategory;
    private int minorVersion;

    public DXHeaderExtensionLoader(DXHeaderLoader dXHeaderLoader) {
        this.dxHeaderLoader = dXHeaderLoader;
    }

    @Override // com.taobao.android.dinamicx_v4.loader.ISectionLoader
    public boolean loadFromBuffer(DXCodeReader dXCodeReader, DXRuntimeContext dXRuntimeContext) {
        int minorVersion = this.dxHeaderLoader.getMinorVersion();
        this.minorVersion = minorVersion;
        if (minorVersion < 1) {
            return true;
        }
        int i = dXCodeReader.readInt();
        this.extentionTotalLen = i;
        if (i <= 4) {
            return true;
        }
        short s = dXCodeReader.readShort();
        this.kotlinVersion = new String(dXCodeReader.getCode(), dXCodeReader.getPos(), (int) s);
        dXCodeReader.seekBy(s);
        this.logicProductCategory = dXCodeReader.readByte();
        int i2 = this.extentionTotalLen - (s + 7);
        if (i2 > 0) {
            dXCodeReader.seekBy(i2);
        }
        DXLog.m78471d("读取 headerextension结束");
        return true;
    }

    public String getKotlinVersion() {
        return this.kotlinVersion;
    }

    public byte getLogicProductCategory() {
        return this.logicProductCategory;
    }
}
