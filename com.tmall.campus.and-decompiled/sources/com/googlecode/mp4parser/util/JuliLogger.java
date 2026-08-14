package com.googlecode.mp4parser.util;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public class JuliLogger extends Logger {
    public java.util.logging.Logger logger;

    public JuliLogger(String str) {
        this.logger = java.util.logging.Logger.getLogger(str);
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void logDebug(String str) {
        this.logger.log(Level.FINE, str);
    }
}
