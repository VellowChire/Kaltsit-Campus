package com.kwad.framework.filedownloader.message;

import com.kwad.framework.filedownloader.p1068f.C14294f;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.a */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC14305a {
    /* JADX INFO: renamed from: CJ */
    MessageSnapshot mo65975CJ();

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.message.a$a */
    public static class a extends MessageSnapshot implements InterfaceC14305a {
        private final MessageSnapshot aCs;

        @Override // com.kwad.framework.filedownloader.message.InterfaceC14307c
        /* JADX INFO: renamed from: AH */
        public final byte mo65974AH() {
            return (byte) 4;
        }

        public a(MessageSnapshot messageSnapshot) {
            super(messageSnapshot.getId());
            if (messageSnapshot.mo65974AH() != -3) {
                throw new IllegalArgumentException(C14294f.m65906c("can't create the block complete message for id[%d], status[%d]", Integer.valueOf(messageSnapshot.getId()), Byte.valueOf(messageSnapshot.mo65974AH())));
            }
            this.aCs = messageSnapshot;
        }

        @Override // com.kwad.framework.filedownloader.message.InterfaceC14305a
        /* JADX INFO: renamed from: CJ */
        public final MessageSnapshot mo65975CJ() {
            return this.aCs;
        }
    }
}
