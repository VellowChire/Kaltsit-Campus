package com.taobao.pexode.entity;

import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class RewindableFileInputStream extends RewindableInputStream {
    public boolean mCanReposition;
    public FileChannel mChannel;
    public FileDescriptor mFD;
    public long mInitialPosition;

    public RewindableFileInputStream(@NonNull FileInputStream fileInputStream, int i) {
        super(fileInputStream, 0);
        this.mChannel = fileInputStream.getChannel();
        try {
            this.mFD = fileInputStream.getFD();
        } catch (IOException unused) {
        }
        this.mInitialPosition = -1L;
        FileChannel fileChannel = this.mChannel;
        if (fileChannel != null) {
            try {
                this.mInitialPosition = fileChannel.position();
            } catch (IOException unused2) {
            }
        }
        boolean zReposition = reposition(null);
        this.mCanReposition = zReposition;
        if (!zReposition) {
            setBufferSize(i);
        } else if (this.mFD != null) {
            resetInputType(2);
        }
    }

    public final boolean reposition(IOException[] iOExceptionArr) {
        long j = this.mInitialPosition;
        if (j < 0) {
            return false;
        }
        try {
            this.mChannel.position(j);
            return true;
        } catch (IOException e) {
            if (iOExceptionArr == null || iOExceptionArr.length <= 0) {
                return false;
            }
            iOExceptionArr[0] = e;
            return false;
        }
    }

    @Override // com.taobao.pexode.entity.RewindableInputStream, com.taobao.pexode.entity.RewindableStream
    public FileDescriptor getFD() {
        return this.mFD;
    }

    @Override // com.taobao.pexode.entity.RewindableInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.mCanReposition) {
            return this.mHostStream.read(bArr, i, i2);
        }
        return super.read(bArr, i, i2);
    }

    @Override // com.taobao.pexode.entity.RewindableInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.mCanReposition) {
            return this.mHostStream.read();
        }
        return super.read();
    }

    @Override // com.taobao.pexode.entity.RewindableInputStream, com.taobao.pexode.entity.RewindableStream
    public void rewind() throws IOException {
        if (this.mCanReposition) {
            if (this.mClosed) {
                throw new IOException("cannot rewind cause file stream has been closed!");
            }
            IOException[] iOExceptionArr = new IOException[1];
            if (reposition(iOExceptionArr)) {
                return;
            }
            IOException iOException = iOExceptionArr[0];
            StringBuilder sb = new StringBuilder();
            sb.append("cannot rewind cause file stream reposition(");
            sb.append(this.mInitialPosition);
            sb.append(SymbolExpUtil.SYMBOL_COLON);
            sb.append(this.mFD);
            sb.append(") failed, detail=");
            sb.append(iOException != null ? iOException.getMessage() : "null");
            sb.append("!");
            throw new IOException(sb.toString());
        }
        super.rewind();
    }

    @Override // com.taobao.pexode.entity.RewindableInputStream, com.taobao.pexode.entity.RewindableStream
    public int getBufferLength() {
        try {
            if (this.mChannel.size() > 0) {
                return (int) this.mChannel.size();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return super.getBufferLength();
    }
}
