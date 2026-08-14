package com.bykv.p828vk.component.ttvideo.player;

import android.annotation.TargetApi;
import com.byazt.p505ln.C8826qa;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@TargetApi(16)
public class AJMediaCodecFrame implements Cloneable {

    @Keep
    public ByteBuffer data;

    @Keep
    public int flags;

    @Keep
    public int index;

    @Keep
    public long pts = -269488145;

    @Keep
    public int size;

    @Keep
    public AJMediaCodecFrame() {
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AJMediaCodecFrame m87014clone() {
        try {
            return (AJMediaCodecFrame) super.clone();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }
}
