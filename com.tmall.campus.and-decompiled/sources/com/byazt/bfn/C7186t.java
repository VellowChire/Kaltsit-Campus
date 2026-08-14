package com.byazt.bfn;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10891i;
import com.byazt.ydj.C10894mj;
import com.byazt.ydj.C10898y;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.HashSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bfn.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1112, 15})
public class C7186t {
    /* JADX INFO: renamed from: vf */
    public int m29455vf(File file, boolean z, StringBuilder sb) {
        String string;
        ZipFile zipFile = null;
        try {
            ZipFile zipFile2 = new ZipFile(file);
            try {
                ZipEntry entry = zipFile2.getEntry("assets/ZeusResMapping");
                if (entry == null) {
                    C10894mj.m53188vf(zipFile2);
                    return 200;
                }
                if (z) {
                    File file2 = new File(file.getParentFile(), "resMappingBak");
                    if (!file2.exists()) {
                        ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "resMappingBakFile is not exists. " + file2.getAbsolutePath());
                        sb.append("resMappingBakFile is not exists. ");
                        sb.append(file2.getAbsolutePath());
                        C10894mj.m53188vf(zipFile2);
                        return 300;
                    }
                    string = C10898y.m53197vf(file2);
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    C10898y.m53198vf(zipFile2.getInputStream(entry), byteArrayOutputStream);
                    string = byteArrayOutputStream.toString();
                }
                if (TextUtils.isEmpty(string)) {
                    ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "zeusResMappingContent empty, useBakFile:".concat(String.valueOf(z)));
                    sb.append("zeusResMappingContent isEmpty. useBakFile:");
                    sb.append(z);
                    C10894mj.m53188vf(zipFile2);
                    return 300;
                }
                JSONObject jSONObject = new JSONObject(string);
                JSONObject jSONObject2 = new JSONObject(string);
                JSONArray jSONArray = (JSONArray) jSONObject.get("fileNames");
                final HashSet<String> hashSet = new HashSet<>();
                for (int i = 0; i < jSONArray.length(); i++) {
                    hashSet.add((String) jSONArray.get(i));
                }
                final JSONObject jSONObject3 = (JSONObject) jSONObject.get("resMapping");
                final JSONObject jSONObject4 = (JSONObject) jSONObject2.get("resMapping");
                final int[] iArr = {0};
                try {
                    m29454vf(file, hashSet, new InterfaceC7189y() { // from class: com.byazt.bfn.t.1
                        @Override // com.byazt.bfn.InterfaceC7189y
                        /* JADX INFO: renamed from: vf */
                        public int mo29457vf(int i2) {
                            String str = "0x" + Integer.toHexString(i2);
                            String str2 = (String) jSONObject3.opt(str);
                            if (str2 == null) {
                                return i2;
                            }
                            int identifier = Zeus.getAppApplication().getResources().getIdentifier(str2.split(TextNode.PADDING_TEXT)[1], str2.split(TextNode.PADDING_TEXT)[0], Zeus.getAppApplication().getPackageName());
                            if (identifier == 0) {
                                identifier = Zeus.getAppApplication().getResources().getIdentifier(str2.split(TextNode.PADDING_TEXT)[1].replaceAll("_", "."), str2.split(TextNode.PADDING_TEXT)[0], Zeus.getAppApplication().getPackageName());
                            }
                            if (identifier == 0) {
                                ZeusLogger.m55334w(ZeusLogger.TAG_INSTALL, "getIdentifier failed. resName is ".concat(str2));
                                return i2;
                            }
                            String str3 = "0x" + Integer.toHexString(identifier);
                            if (TextUtils.equals(jSONObject4.optString(str), str2)) {
                                jSONObject4.remove(str);
                            }
                            try {
                                jSONObject4.put(str3, str2);
                            } catch (Throwable th) {
                                ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "update resMappingBak failed.", th);
                            }
                            if (identifier != i2) {
                                int[] iArr2 = iArr;
                                iArr2[0] = iArr2[0] + 1;
                            }
                            return identifier;
                        }

                        @Override // com.byazt.bfn.InterfaceC7189y
                        /* JADX INFO: renamed from: vf */
                        public boolean mo29458vf(String str) {
                            return hashSet.contains(str);
                        }
                    });
                    ZeusLogger.m55328d(ZeusLogger.TAG_INSTALL, "modifyRes count = " + iArr[0]);
                    if (C10898y.m53202vf(jSONObject2.toString(), new File(file.getParentFile(), "resMappingBak"), sb)) {
                        C10894mj.m53188vf(zipFile2);
                        return 100;
                    }
                    ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "writeText failed." + sb.toString());
                    sb.append("writeText failed.");
                    C10894mj.m53188vf(zipFile2);
                    return 300;
                } catch (Throwable th) {
                    th = th;
                    zipFile = zipFile2;
                    try {
                        ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "modifyRes failed. catch: " + th.getMessage(), th);
                        sb.append("modifyRes failed. catch: ");
                        sb.append(th.getMessage());
                        return 300;
                    } finally {
                        if (zipFile != null) {
                            C10894mj.m53188vf(zipFile);
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29454vf(File file, HashSet<String> hashSet, InterfaceC7189y interfaceC7189y) throws Throwable {
        MappedByteBuffer mappedByteBufferM29456vf = m29456vf(file);
        int iM29452vf = m29452vf(mappedByteBufferM29456vf);
        if (iM29452vf == -1) {
            throw new Throwable("endOfCentralPosition == -1");
        }
        int i = mappedByteBufferM29456vf.getInt(iM29452vf + 12);
        int i2 = mappedByteBufferM29456vf.getInt(iM29452vf + 16);
        int i3 = i + i2;
        while (i2 < i3) {
            if (mappedByteBufferM29456vf.getInt(i2) != 33639248) {
                throw new RuntimeException("Expected: 0x02014b50, got: " + mappedByteBufferM29456vf.getInt(i2));
            }
            int i4 = mappedByteBufferM29456vf.getShort(i2 + 28);
            short s = mappedByteBufferM29456vf.getShort(i2 + 30);
            byte[] bArr = new byte[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                bArr[i5] = mappedByteBufferM29456vf.get(i2 + 46 + i5);
            }
            String str = new String(bArr);
            int i6 = mappedByteBufferM29456vf.getInt(i2 + 20);
            int i7 = mappedByteBufferM29456vf.getInt(i2 + 24);
            if (hashSet.contains(str)) {
                if (i6 != i7) {
                    throw new Throwable(str + " is compressed.");
                }
                C10891i<Integer, byte[]> c10891iM29453vf = m29453vf(mappedByteBufferM29456vf, mappedByteBufferM29456vf.getInt(i2 + 42), str);
                try {
                    C7190z.m29477vf(str, c10891iM29453vf.f49486a, interfaceC7189y);
                    for (int i8 = 0; i8 < c10891iM29453vf.f49486a.length; i8++) {
                        mappedByteBufferM29456vf.put(c10891iM29453vf.f49487vf.intValue() + i8, c10891iM29453vf.f49486a[i8]);
                    }
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
            i2 += i4 + 46 + s;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static C10891i<Integer, byte[]> m29453vf(MappedByteBuffer mappedByteBuffer, int i, String str) {
        if (mappedByteBuffer.getInt(i) != 67324752) {
            throw new RuntimeException("Expected: 0x04034b50, got: " + mappedByteBuffer.getInt(i) + " FileName:" + str);
        }
        int i2 = mappedByteBuffer.getInt(i + 18);
        int i3 = mappedByteBuffer.getInt(i + 22);
        if (i2 != i3) {
            throw new RuntimeException(str + " is compressed. compressSize:" + i2 + " size:" + i3);
        }
        byte[] bArr = new byte[i3];
        int i4 = i + 30 + mappedByteBuffer.getShort(i + 26) + mappedByteBuffer.getShort(i + 28);
        for (int i5 = 0; i5 < i3; i5++) {
            bArr[i5] = mappedByteBuffer.get(i4 + i5);
        }
        return new C10891i<>(Integer.valueOf(i4), bArr);
    }

    /* JADX INFO: renamed from: vf */
    private int m29452vf(ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity();
        if (iCapacity < 22) {
            return -1;
        }
        int i = iCapacity - 22;
        int iMin = Math.min(i, 65535);
        for (int i2 = 0; i2 < iMin; i2++) {
            int i3 = i - i2;
            if (byteBuffer.getInt(i3) == 101010256 && byteBuffer.getShort(i3 + 20) == i2) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public MappedByteBuffer m29456vf(File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            ZeusLogger.m55328d("temp-pxr", "mappedByteBuffer " + file.canWrite());
            if (!file.canWrite()) {
                file.setWritable(true);
            }
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (Throwable th) {
            th = th;
        }
        try {
            FileChannel channel = randomAccessFile.getChannel();
            long size = channel.size();
            MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, size);
            byte[] bArr = new byte[4194304];
            long j = size / 4194304;
            int i = (int) (size % 4194304);
            for (int i2 = 0; i2 < j; i2++) {
                map.get(bArr);
            }
            if (i > 0) {
                map.get(new byte[i]);
            }
            map.order(ByteOrder.LITTLE_ENDIAN);
            randomAccessFile.close();
            return map;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            throw th;
        }
    }
}
