package com.taobao.phenix.entity;

import android.content.res.AssetManager;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import com.taobao.phenix.common.StreamUtil;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.loader.StreamResultHandler;
import com.taobao.tcommon.core.BytesPool;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class EncodedData extends ResponseData {
    public final boolean completed;
    public boolean mReleased;

    public EncodedData(int i, boolean z, byte[] bArr, int i2, InputStream inputStream, int i3, TypedValue typedValue) {
        super(i, bArr, i2, inputStream, i3, typedValue);
        if (i == 1) {
            this.completed = z && bArr != null && bArr.length - i2 >= i3;
        } else {
            this.completed = z;
        }
    }

    public EncodedData(EncodedData encodedData) {
        this(encodedData.type, encodedData.completed, encodedData.bytes, encodedData.offset, encodedData.inputStream, encodedData.length, encodedData.resourceValue);
    }

    public EncodedData(InputStream inputStream, int i, TypedValue typedValue) {
        this(3, true, null, 0, inputStream, i, typedValue);
    }

    public EncodedData(boolean z, byte[] bArr, int i, int i2) {
        this(1, z, bArr, i, null, i2, null);
    }

    public EncodedData(byte[] bArr, int i, int i2) {
        this(1, true, bArr, i, null, i2, null);
    }

    public boolean isAvailable() {
        int i;
        int i2;
        if (this.mReleased || (i = this.length) <= 0) {
            return false;
        }
        return this.type == 1 ? this.bytes != null && (i2 = this.offset) >= 0 && i2 < i : this.inputStream != null;
    }

    public synchronized void release(boolean z) {
        InputStream inputStream;
        if (this.mReleased) {
            if (z) {
                UnitedLog.m78579w("EncodedData", "has been released when trying to release it[type: %d]", Integer.valueOf(this.type));
            }
            return;
        }
        if (!z) {
            UnitedLog.m78579w("EncodedData", "final release called from finalize[type: %d]", Integer.valueOf(this.type));
        }
        int i = this.type;
        if (i == 1) {
            BytesPool bytesPoolBuild = Phenix.instance().bytesPoolBuilder().build();
            if (bytesPoolBuild != null) {
                bytesPoolBuild.release(this.bytes);
            }
        } else if (i == 3 && (inputStream = this.inputStream) != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        this.mReleased = true;
    }

    @Override // com.taobao.phenix.entity.ResponseData, com.taobao.rxm.common.Releasable
    public synchronized void release() {
        release(true);
    }

    public static EncodedData transformFrom(@NonNull ResponseData responseData, StreamResultHandler streamResultHandler) throws Exception {
        int i = responseData.type;
        if (i != 3) {
            if (i == 1) {
                return new EncodedData(responseData.bytes, responseData.offset, responseData.length);
            }
            throw new RuntimeException("unrecognized response type: " + responseData.type);
        }
        InputStream inputStream = responseData.inputStream;
        if ((inputStream instanceof FileInputStream) || (inputStream instanceof AssetManager.AssetInputStream)) {
            return new EncodedData(inputStream, responseData.length, responseData.resourceValue);
        }
        BytesPool bytesPoolBuild = Phenix.instance().bytesPoolBuilder().build();
        if (streamResultHandler == null) {
            return StreamUtil.readBytes(inputStream, bytesPoolBuild, new int[]{responseData.length});
        }
        StreamUtil.readBytes(inputStream, bytesPoolBuild, streamResultHandler);
        return streamResultHandler.getEncodeData();
    }
}
