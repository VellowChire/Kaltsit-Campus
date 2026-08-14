package com.coremedia.iso.boxes.sampleentry;

import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.coremedia.iso.boxes.Container;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes4.dex */
public final class VisualSampleEntry extends AbstractSampleEntry implements Container {
    public String compressorname;
    public int depth;
    public int frameCount;
    public int height;
    public double horizresolution;
    public long[] predefined;
    public double vertresolution;
    public int width;

    public VisualSampleEntry(String str) {
        super(str);
        this.horizresolution = 72.0d;
        this.vertresolution = 72.0d;
        this.frameCount = 1;
        this.compressorname = "";
        this.depth = 24;
        this.predefined = new long[3];
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public double getHorizresolution() {
        return this.horizresolution;
    }

    public void setHorizresolution(double d) {
        this.horizresolution = d;
    }

    public double getVertresolution() {
        return this.vertresolution;
    }

    public void setVertresolution(double d) {
        this.vertresolution = d;
    }

    public int getFrameCount() {
        return this.frameCount;
    }

    public void setFrameCount(int i) {
        this.frameCount = i;
    }

    public String getCompressorname() {
        return this.compressorname;
    }

    public int getDepth() {
        return this.depth;
    }

    public void setDepth(int i) {
        this.depth = i;
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public void getBox(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(getHeader());
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(78);
        byteBufferAllocate.position(6);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, this.dataReferenceIndex);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, 0);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, 0);
        IsoTypeWriter.writeUInt32(byteBufferAllocate, this.predefined[0]);
        IsoTypeWriter.writeUInt32(byteBufferAllocate, this.predefined[1]);
        IsoTypeWriter.writeUInt32(byteBufferAllocate, this.predefined[2]);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, getWidth());
        IsoTypeWriter.writeUInt16(byteBufferAllocate, getHeight());
        IsoTypeWriter.writeFixedPoint1616(byteBufferAllocate, getHorizresolution());
        IsoTypeWriter.writeFixedPoint1616(byteBufferAllocate, getVertresolution());
        IsoTypeWriter.writeUInt32(byteBufferAllocate, 0L);
        IsoTypeWriter.writeUInt16(byteBufferAllocate, getFrameCount());
        IsoTypeWriter.writeUInt8(byteBufferAllocate, Utf8.utf8StringLengthInBytes(getCompressorname()));
        byteBufferAllocate.put(Utf8.convert(getCompressorname()));
        int iUtf8StringLengthInBytes = Utf8.utf8StringLengthInBytes(getCompressorname());
        while (iUtf8StringLengthInBytes < 31) {
            iUtf8StringLengthInBytes++;
            byteBufferAllocate.put((byte) 0);
        }
        IsoTypeWriter.writeUInt16(byteBufferAllocate, getDepth());
        IsoTypeWriter.writeUInt16(byteBufferAllocate, 65535);
        writableByteChannel.write((ByteBuffer) byteBufferAllocate.rewind());
        writeContainer(writableByteChannel);
    }

    @Override // com.googlecode.mp4parser.AbstractContainerBox, com.coremedia.iso.boxes.Box
    public long getSize() {
        long containerSize = getContainerSize();
        return 78 + containerSize + ((long) ((this.largeBox || containerSize + 86 >= 4294967296L) ? 16 : 8));
    }
}
