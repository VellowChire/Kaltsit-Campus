package com.taobao.android.riverlogger.inspector;

import com.alipay.android.phone.mobilesdk.socketcraft.WebSocket;
import com.alipay.android.phone.mobilesdk.socketcraft.WebSocketAdapter;
import com.alipay.android.phone.mobilesdk.socketcraft.WebSocketImpl;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_17;
import com.alipay.android.phone.mobilesdk.socketcraft.handshake.HandshakeImpl1Client;
import com.alipay.android.phone.mobilesdk.socketcraft.handshake.Handshakedata;
import com.alipay.android.phone.mobilesdk.socketcraft.platform.ssl.SSLExtensionsFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
class RVLWebSocketClient extends WebSocketAdapter implements Runnable {
    private static final int connectTimeout = 5000;
    private static final Draft draft = new Draft_17();
    private static final AtomicInteger globalClientId = new AtomicInteger();
    private static SSLSocketFactory globalSSLSocketFactory;
    private final WebSocketCallback callback;
    private final WebSocketImpl engine;
    private OutputStream ostream;
    private Socket socket;
    private final SSLSocketFactory sslSocketFactory;
    private final URI uri;
    private final Thread writeThread;
    private final ConcurrentLinkedQueue<String> pendingMessages = new ConcurrentLinkedQueue<>();
    private final ConcurrentLinkedQueue<String> lowPriorityMessages = new ConcurrentLinkedQueue<>();

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.WebSocketListener
    public void onWebsocketCloseInitiated(WebSocket webSocket, int i, String str) {
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.WebSocketListener
    public void onWebsocketClosing(WebSocket webSocket, int i, String str, boolean z) {
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.WebSocketListener
    public void onWebsocketMessage(WebSocket webSocket, ByteBuffer byteBuffer) {
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.WebSocketListener
    public void onWriteDemand(WebSocket webSocket) {
    }

    public RVLWebSocketClient(URI uri, WebSocketCallback webSocketCallback) {
        this.uri = uri;
        this.callback = webSocketCallback;
        if ("wss".equals(uri.getScheme())) {
            this.sslSocketFactory = getSSLSocketFactory();
        } else {
            this.sslSocketFactory = null;
        }
        WebSocketImpl.DEBUG = false;
        this.engine = new WebSocketImpl(this, draft);
        int iIncrementAndGet = globalClientId.incrementAndGet();
        new Thread(this, "RVLWebSocket.Read_" + iIncrementAndGet).start();
        Thread thread = new Thread(new Runnable() { // from class: com.taobao.android.riverlogger.inspector.RVLWebSocketClient.1
            @Override // java.lang.Runnable
            public void run() {
                while (!Thread.interrupted()) {
                    try {
                        ByteBuffer byteBufferPoll = RVLWebSocketClient.this.engine.outQueue.poll();
                        if (byteBufferPoll == null) {
                            RVLWebSocketClient.this.sendLowPriorityMessage();
                            byteBufferPoll = RVLWebSocketClient.this.engine.outQueue.take();
                        }
                        RVLWebSocketClient.this.ostream.write(byteBufferPoll.array(), 0, byteBufferPoll.limit());
                        RVLWebSocketClient.this.ostream.flush();
                    } catch (IOException unused) {
                        RVLWebSocketClient.this.engine.eot();
                        return;
                    } catch (InterruptedException unused2) {
                        return;
                    }
                }
            }
        }, "RVLWebSocket.Write_" + iIncrementAndGet);
        this.writeThread = thread;
        thread.start();
    }

    private static SSLSocketFactory getSSLSocketFactory() {
        if (globalSSLSocketFactory == null) {
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        SSLContext sSLContext = SSLContext.getInstance("SSL");
                        sSLContext.init(null, new TrustManager[]{(X509TrustManager) trustManager}, null);
                        globalSSLSocketFactory = sSLContext.getSocketFactory();
                    }
                }
                throw new IllegalStateException("Unexpected default trust managers: " + Arrays.toString(trustManagers));
            } catch (KeyManagementException e) {
                e = e;
                e.printStackTrace();
            } catch (KeyStoreException e2) {
                e = e2;
                e.printStackTrace();
            } catch (NoSuchAlgorithmException e3) {
                e = e3;
                e.printStackTrace();
            }
        }
        return globalSSLSocketFactory;
    }

    public void close() {
        if (this.writeThread != null) {
            this.engine.close(1000);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        try {
            Socket socket = this.socket;
            if (socket == null) {
                this.socket = new Socket();
            } else if (socket.isClosed()) {
                throw new SocketException("Socket is closed");
            }
            if (!this.socket.isBound()) {
                connectNetwork();
            }
            InputStream inputStream = this.socket.getInputStream();
            this.ostream = this.socket.getOutputStream();
            sendHandshake();
            byte[] bArr = new byte[WebSocketImpl.RCVBUF];
            while (!this.engine.isClosed() && !this.engine.isClosing() && (i = inputStream.read(bArr)) != -1) {
                try {
                    this.engine.decode(ByteBuffer.wrap(bArr, 0, i));
                } catch (IOException unused) {
                    this.engine.eot();
                    return;
                } catch (RuntimeException e) {
                    onWebsocketError(null, e);
                    this.engine.closeConnection(1006, e.getMessage());
                    return;
                }
            }
            this.engine.eot();
        } catch (Exception e2) {
            onWebsocketError(this.engine, e2);
            this.engine.closeConnection(-1, e2.getMessage());
        }
    }

    private void connectNetwork() throws IOException {
        InetAddress[] allByName = InetAddress.getAllByName(this.uri.getHost());
        if (allByName == null || allByName.length <= 0) {
            throw new UnknownHostException("Unknown host : " + this.uri.getHost());
        }
        this.socket.connect(new InetSocketAddress(allByName[0], getPort()), 5000);
        SSLSocketFactory sSLSocketFactory = this.sslSocketFactory;
        if (sSLSocketFactory != null) {
            SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(this.socket, this.uri.getHost(), getPort(), true);
            SSLExtensionsFactory.getInstance().enableTlsExtensions(sSLSocket, this.uri.getHost());
            sSLSocket.startHandshake();
            this.socket = sSLSocket;
        }
    }

    private int getPort() {
        int port = this.uri.getPort();
        if (port != -1) {
            return port;
        }
        String scheme = this.uri.getScheme();
        if (scheme.equals("wss")) {
            return 443;
        }
        if (scheme.equals("ws")) {
            return 80;
        }
        throw new RuntimeException("Unkonow scheme" + scheme);
    }

    private void sendHandshake() {
        String str;
        String path = this.uri.getPath();
        String query = this.uri.getQuery();
        if (path == null || path.length() == 0) {
            path = "/";
        }
        if (query != null) {
            path = path + "?" + query;
        }
        int port = getPort();
        StringBuilder sb = new StringBuilder();
        sb.append(this.uri.getHost());
        if (port != 80) {
            str = SymbolExpUtil.SYMBOL_COLON + port;
        } else {
            str = "";
        }
        sb.append(str);
        String string = sb.toString();
        HandshakeImpl1Client handshakeImpl1Client = new HandshakeImpl1Client();
        handshakeImpl1Client.setResourceDescriptor(path);
        handshakeImpl1Client.put("Host", string);
        this.engine.startHandshake(handshakeImpl1Client);
    }

    public void send(String str, MessagePriority messagePriority) {
        if (messagePriority == MessagePriority.Normal) {
            if (this.engine.isOpen()) {
                this.engine.send(str);
                return;
            } else {
                this.pendingMessages.add(str);
                return;
            }
        }
        this.lowPriorityMessages.add(str);
        if (this.engine.isOpen()) {
            sendLowPriorityMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendLowPriorityMessage() {
        String strPoll;
        if (this.engine.outQueue.size() > 0 || !this.engine.isOpen() || (strPoll = this.lowPriorityMessages.poll()) == null) {
            return;
        }
        this.engine.send(strPoll);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.WebSocketListener
    public void onWebsocketMessage(WebSocket webSocket, String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        this.callback.onSocketMessage(str);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.WebSocketListener
    public void onWebsocketOpen(WebSocket webSocket, Handshakedata handshakedata) {
        while (true) {
            String strPoll = this.pendingMessages.poll();
            if (strPoll != null) {
                this.engine.send(strPoll);
            } else {
                sendLowPriorityMessage();
                this.callback.onSocketOpen();
                return;
            }
        }
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.WebSocketListener
    public void onWebsocketClose(WebSocket webSocket, int i, String str, boolean z) {
        this.writeThread.interrupt();
        try {
            Socket socket = this.socket;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e) {
            onWebsocketError(webSocket, e);
        }
        this.callback.onSocketClose(i, str);
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.WebSocketListener
    public void onWebsocketError(WebSocket webSocket, Exception exc) {
        this.callback.onSocketError(exc.getMessage());
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.WebSocketListener
    public InetSocketAddress getLocalSocketAddress(WebSocket webSocket) {
        Socket socket = this.socket;
        if (socket != null) {
            return (InetSocketAddress) socket.getLocalSocketAddress();
        }
        return null;
    }

    @Override // com.alipay.android.phone.mobilesdk.socketcraft.WebSocketListener
    public InetSocketAddress getRemoteSocketAddress(WebSocket webSocket) {
        Socket socket = this.socket;
        if (socket != null) {
            return (InetSocketAddress) socket.getRemoteSocketAddress();
        }
        return null;
    }
}
