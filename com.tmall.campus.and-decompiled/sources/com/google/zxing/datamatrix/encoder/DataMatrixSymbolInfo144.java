package com.google.zxing.datamatrix.encoder;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
public final class DataMatrixSymbolInfo144 extends SymbolInfo {
    @Override // com.google.zxing.datamatrix.encoder.SymbolInfo
    public int getDataLengthForInterleavedBlock(int i) {
        return i <= 8 ? 156 : 155;
    }

    @Override // com.google.zxing.datamatrix.encoder.SymbolInfo
    public int getInterleavedBlockCount() {
        return 10;
    }

    public DataMatrixSymbolInfo144() {
        super(false, 1558, MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_CREATE_TIME, 22, 22, 36, -1, 62);
    }
}
