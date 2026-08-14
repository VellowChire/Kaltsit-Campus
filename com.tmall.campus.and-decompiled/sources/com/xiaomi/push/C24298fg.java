package com.xiaomi.push;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.xiaomi.push.fg */
/* JADX INFO: loaded from: classes8.dex */
public final class C24298fg extends C24292fa {
    public C24298fg() {
        m84827a("PING", (String) null);
        m84826a("0");
        m84824a(0);
    }

    @Override // com.xiaomi.push.C24292fa
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo84822a(ByteBuffer byteBuffer) {
        return m84831a().length == 0 ? byteBuffer : super.mo84822a(byteBuffer);
    }

    @Override // com.xiaomi.push.C24292fa
    /* JADX INFO: renamed from: c */
    public int mo84836c() {
        if (m84831a().length == 0) {
            return 0;
        }
        return super.mo84836c();
    }
}
