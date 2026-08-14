package com.byazt.ydj;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.byazt.ydj.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1917, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10898y {
    /* JADX INFO: renamed from: vf */
    public static void m53200vf(String str, String str2) throws IOException {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (file.exists() && file.isFile() && file.canRead()) {
            if (file2.getParentFile() != null && !file2.getParentFile().exists()) {
                file2.getParentFile().mkdirs();
            }
            FileInputStream fileInputStream = new FileInputStream(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            FileChannel channel = fileInputStream.getChannel();
            FileChannel channel2 = fileOutputStream.getChannel();
            channel2.write(channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size()));
            channel.close();
            channel2.close();
            fileInputStream.close();
            fileOutputStream.close();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m53198vf(InputStream inputStream, OutputStream outputStream) throws IOException {
        m53199vf(inputStream, outputStream, 4096);
    }

    /* JADX INFO: renamed from: vf */
    private static void m53199vf(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        if (inputStream == null || outputStream == null) {
            return;
        }
        ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStream);
        WritableByteChannel writableByteChannelNewChannel = Channels.newChannel(outputStream);
        m53201vf(readableByteChannelNewChannel, writableByteChannelNewChannel, i);
        readableByteChannelNewChannel.close();
        writableByteChannelNewChannel.close();
    }

    /* JADX INFO: renamed from: vf */
    public static String m53197vf(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        FileChannel channel = fileInputStream.getChannel();
        String string = Charset.defaultCharset().newDecoder().decode(channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size()).asReadOnlyBuffer()).toString();
        channel.close();
        fileInputStream.close();
        return string;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m53202vf(String str, File file, StringBuilder sb) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            FileChannel channel = fileOutputStream.getChannel();
            channel.write(ByteBuffer.wrap(str.getBytes()));
            channel.close();
            fileOutputStream.close();
            return true;
        } catch (IOException e) {
            sb.append(e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m53201vf(ReadableByteChannel readableByteChannel, WritableByteChannel writableByteChannel, int i) throws IOException {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
        while (readableByteChannel.read(byteBufferAllocateDirect) != -1) {
            byteBufferAllocateDirect.flip();
            while (byteBufferAllocateDirect.hasRemaining()) {
                writableByteChannel.write(byteBufferAllocateDirect);
            }
            byteBufferAllocateDirect.clear();
        }
    }
}
