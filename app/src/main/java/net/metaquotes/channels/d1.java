package net.metaquotes.channels;

import android.os.Build;
import android.text.TextUtils;
import defpackage.gn;
import defpackage.h81;
import defpackage.m11;
import defpackage.mm;
import defpackage.n9;
import defpackage.st1;
import defpackage.y73;
import defpackage.ym1;
import defpackage.yo2;
import java.util.Collections;
import java.util.Comparator;
import java.util.Vector;
import net.metaquotes.channels.SocketChatEngine;
import net.metaquotes.channels.d1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class d1 {
    private long a;
    private volatile Thread b = null;
    private volatile boolean c = false;
    private volatile boolean d = false;
    private final Object e = new Object();
    private int f = 0;
    private int g = 0;
    private final st1 h;
    private final gn i;
    private final n9 j;
    private final h81 k;
    private final ym1 l;
    private final y73 m;
    private final m11 n;
    private final yo2 o;

    public d1(gn gnVar, st1 st1Var, n9 n9Var, h81 h81Var, ym1 ym1Var, y73 y73Var, m11 m11Var, yo2 yo2Var) {
        this.h = st1Var;
        this.i = gnVar;
        this.j = n9Var;
        this.k = h81Var;
        this.l = ym1Var;
        this.m = y73Var;
        this.n = m11Var;
        this.o = yo2Var;
        this.a = yo2Var.getLong("Chat.LastScan", 0L);
    }

    public static /* synthetic */ int a(SocketChatEngine.Server server, SocketChatEngine.Server server2) {
        long j = server.ping;
        long j2 = server2.ping;
        if (j > j2) {
            return 1;
        }
        return j < j2 ? -1 : 0;
    }

    private long c(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        return Long.parseLong(str, 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        h();
        this.b = null;
    }

    private void f(SocketChatEngine.Server server) {
        if (this.h.a()) {
            synchronized (this.e) {
                try {
                    Vector vector = (Vector) this.o.a("Chat.Servers");
                    if (vector != null && server != null) {
                        int i = 0;
                        while (true) {
                            if (i < vector.size()) {
                                SocketChatEngine.Server server2 = (SocketChatEngine.Server) vector.get(i);
                                if (server2 != null && server2.id == server.id) {
                                    vector.remove(i);
                                    vector.add(server2);
                                    break;
                                }
                                i++;
                            } else {
                                break;
                            }
                        }
                        this.o.b("Chat.Servers", vector);
                    }
                } finally {
                }
            }
        }
    }

    private void h() {
        this.k.a("Chat", "start rescan");
        Vector vector = new Vector();
        vector.setSize(4);
        int i = 0;
        while (i < vector.size()) {
            SocketChatEngine.Server server = new SocketChatEngine.Server();
            int i2 = i + 1;
            server.id = i2;
            server.ping = this.i.pingToServer(server.toString());
            vector.set(i, server);
            i = i2;
        }
        Collections.sort(vector, new Comparator() { // from class: net.metaquotes.channels.c1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return d1.a((SocketChatEngine.Server) obj, (SocketChatEngine.Server) obj2);
            }
        });
        boolean z = false;
        for (int i3 = 0; i3 < vector.size(); i3++) {
            if (((SocketChatEngine.Server) vector.get(i3)).ping < 2147483647L) {
                z = true;
            }
        }
        if (!z && !this.d) {
            this.c = true;
            this.k.a("Chat", "rescan canceled[doze]");
            return;
        }
        synchronized (this.e) {
            this.a = System.currentTimeMillis();
            this.o.b("Chat.Servers", vector);
            this.o.putLong("Chat.LastScan", this.a);
        }
        this.k.a("Chat", "rescan finished");
    }

    private SocketChatEngine.Server j() {
        synchronized (this.e) {
            try {
                int a = new mm(this.o).a() - 1;
                Vector vector = (Vector) this.o.a("Chat.Servers");
                if (a >= 0 && vector != null && a < vector.size()) {
                    return (SocketChatEngine.Server) vector.get(a);
                }
                if (vector == null || vector.isEmpty()) {
                    return new SocketChatEngine.Server();
                }
                return (SocketChatEngine.Server) vector.get(0);
            } catch (ClassCastException unused) {
                return new SocketChatEngine.Server();
            }
        }
    }

    public long d() {
        return System.currentTimeMillis() + (Math.min(this.g, 30) * 1000);
    }

    public boolean g(Runnable runnable) {
        String a;
        boolean z;
        this.g++;
        if (this.c) {
            return false;
        }
        int state = ConnectionState.getState();
        if (state == 0) {
            if (!this.i.hasToken() && TextUtils.isEmpty(this.j.a())) {
                Publisher.publish(1028, 2, 0);
                return true;
            }
            if (!this.d) {
                this.c = true;
                return false;
            }
            SocketChatEngine.Server j = j();
            if (this.i.connect(j == null ? null : j.toString()) == 0) {
                int i = this.f + 1;
                this.f = i;
                if (i >= 2) {
                    f(j);
                    this.f = 0;
                }
                return false;
            }
        }
        if (state == 2) {
            if (this.i.hasToken()) {
                a = SocketChatEngine.nativeToken();
                z = false;
            } else {
                a = this.j.a();
                if (TextUtils.isEmpty(a)) {
                    Publisher.publish(1028, 2, 0);
                    return true;
                }
                this.j.b(null);
                z = true;
            }
            long c = c(this.l.get());
            long currentUserId = this.i.currentUserId();
            String str = Build.VERSION.RELEASE;
            int parseInt = str.contains(".") ? Integer.parseInt(str.substring(0, str.indexOf(46))) : Integer.parseInt(str);
            int i2 = Build.VERSION.SDK_INT;
            String a2 = this.m.a();
            this.i.nativeSetClientInfo(c, currentUserId, parseInt, i2, TextUtils.isEmpty(a2) ? 0L : Long.parseLong(a2), this.n.c(), this.n.a());
            int nativeAuthorize = this.i.nativeAuthorize(a);
            if (nativeAuthorize < 0) {
                if (nativeAuthorize == -2 || nativeAuthorize == -5) {
                    Publisher.publish(1020, 8, 0, Integer.valueOf(nativeAuthorize));
                }
                return false;
            }
            if (z && runnable != null) {
                runnable.run();
            }
            this.f = 0;
            this.g = 0;
            Publisher.publish(1028, 1, 0);
        }
        return true;
    }

    public boolean i(boolean z) {
        if ((!z && this.a + 86400000 > System.currentTimeMillis()) || this.b != null || this.c || !this.h.a() || this.i.connectionState() != 3) {
            return false;
        }
        Thread thread = new Thread(new Runnable() { // from class: b60
            @Override // java.lang.Runnable
            public final void run() {
                d1.this.e();
            }
        });
        this.b = thread;
        thread.setName("Chat ping");
        thread.start();
        return true;
    }

    public void k(boolean z) {
        this.d = z;
        if (z) {
            this.c = false;
        }
    }
}
