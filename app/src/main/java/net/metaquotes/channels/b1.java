package net.metaquotes.channels;

import android.text.TextUtils;
import android.util.Log;
import defpackage.bu0;
import defpackage.f20;
import defpackage.f52;
import defpackage.g20;
import defpackage.gn1;
import defpackage.ly;
import defpackage.n31;
import defpackage.om;
import defpackage.pb2;
import defpackage.ve0;
import defpackage.wt0;
import defpackage.zt;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.metaquotes.channels.SocketChatEngine;
import net.metaquotes.channels.b1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class b1 {
    private final om b;
    private Thread c;
    private final n31 e;
    private final z1 h;
    private final gn1 i;
    private final d1 j;
    private final List d = new ArrayList();
    private volatile boolean f = false;
    private final List g = new ArrayList();
    private final Map a = new HashMap();

    public b1(Set set, om omVar, n31 n31Var, z1 z1Var, gn1 gn1Var, d1 d1Var) {
        this.b = omVar;
        this.e = n31Var;
        this.h = z1Var;
        this.i = gn1Var;
        this.j = d1Var;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            g20 g20Var = (g20) it.next();
            this.a.put(g20Var.b(), g20Var);
        }
    }

    private void c() {
        f20 f20Var;
        boolean a = this.i.a();
        long j = 0;
        while (this.f) {
            if (System.currentTimeMillis() > j) {
                if (!this.j.g(new Runnable() { // from class: i20
                    @Override // java.lang.Runnable
                    public final void run() {
                        b1.this.i();
                    }
                })) {
                    j = this.j.d();
                }
                if (!this.i.a()) {
                    a = false;
                } else if (!a) {
                    a = true;
                    j = 0;
                }
            }
            synchronized (this.d) {
                try {
                    if (this.d.isEmpty()) {
                        f20Var = !this.g.isEmpty() ? (f20) this.g.remove(0) : null;
                    } else {
                        int i = Integer.MAX_VALUE;
                        int i2 = 0;
                        for (int i3 = 0; i3 < this.d.size(); i3++) {
                            int d = d((f20) this.d.get(i2));
                            if (d < i) {
                                i2 = i3;
                                i = d;
                            }
                        }
                        f20Var = (f20) this.d.remove(i2);
                        this.b.nativeTick();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (f20Var == null) {
                synchronized (this.d) {
                    try {
                        this.d.wait(1000L);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                if (!this.j.i(false)) {
                    this.b.nativeTick();
                }
            } else if (!e(f20Var)) {
                b(f20Var);
            }
        }
    }

    private int d(f20 f20Var) {
        return f20Var instanceof ve0 ? 1 : 0;
    }

    private boolean e(f20 f20Var) {
        int i;
        if (ConnectionState.getState() == 0 && (i = f20Var.a) != 9 && i != 26 && !(f20Var instanceof zt) && !(f20Var instanceof ly) && !(f20Var instanceof wt0) && !(f20Var instanceof bu0) && !(f20Var instanceof pb2)) {
            return false;
        }
        if (ConnectionState.getState() == 1 && f20Var.a != 9) {
            return false;
        }
        g20 g20Var = (g20) this.a.get(f20Var.getClass());
        if (g20Var != null) {
            g20Var.a(f20Var);
        } else if (f20Var instanceof SocketChatEngine.e) {
            SocketChatEngine.e eVar = (SocketChatEngine.e) f20Var;
            f52 a = eVar.a();
            if (a != null) {
                try {
                    a.a(this.b.nativeGetRecommendedChannels(eVar.b()));
                } catch (Exception e) {
                    a.b(e);
                }
            }
        } else if (f20Var instanceof SocketChatEngine.f) {
            SocketChatEngine.f fVar = (SocketChatEngine.f) f20Var;
            f52 a2 = fVar.a();
            if (a2 != null) {
                try {
                    ArrayList arrayList = new ArrayList();
                    this.b.nativeSearchChannels(fVar.b(), arrayList);
                    a2.a(arrayList);
                } catch (Exception e2) {
                    a2.b(e2);
                }
            }
        } else if (f20Var instanceof SocketChatEngine.g) {
            SocketChatEngine.g gVar = (SocketChatEngine.g) f20Var;
            long b = gVar.b();
            boolean c = gVar.c();
            f52 a3 = gVar.a();
            if (a3 != null) {
                try {
                    a3.a(Boolean.valueOf(this.b.nativeSetUserBanned(b, c)));
                } catch (Exception e3) {
                    a3.b(e3);
                }
            }
        } else if (f20Var instanceof SocketChatEngine.c) {
            SocketChatEngine.c cVar = (SocketChatEngine.c) f20Var;
            long b2 = cVar.b();
            long c2 = cVar.c();
            int d = cVar.d();
            f52 a4 = cVar.a();
            if (a4 != null) {
                try {
                    List nativeLoadHistoryMessages = this.b.nativeLoadHistoryMessages(b2, c2, d);
                    if (nativeLoadHistoryMessages == null) {
                        nativeLoadHistoryMessages = new ArrayList();
                    }
                    a4.a(nativeLoadHistoryMessages);
                } catch (Exception e4) {
                    a4.b(e4);
                }
            }
        } else if (f20Var instanceof SocketChatEngine.d) {
            SocketChatEngine.d dVar = (SocketChatEngine.d) f20Var;
            long b3 = dVar.b();
            long c3 = dVar.c();
            f52 a5 = dVar.a();
            if (a5 != null) {
                try {
                    List nativeLoadNewMessages = this.b.nativeLoadNewMessages(b3, c3);
                    if (nativeLoadNewMessages == null) {
                        nativeLoadNewMessages = new ArrayList();
                    }
                    a5.a(nativeLoadNewMessages);
                } catch (Exception e5) {
                    a5.b(e5);
                }
            }
        } else {
            int i2 = f20Var.a;
            if (i2 == 9) {
                this.b.nativeLogout();
                Publisher.publish(1020, 9, 0, null);
                this.h.c();
            } else if (i2 == 3) {
                this.b.nativeSync();
                Publisher.publish(1008, 0, 0, null);
                Publisher.publish(1020, 0, 0, null);
            } else if (i2 == 6) {
                this.b.nativeSendMessages();
            } else if (i2 == 4) {
                this.b.nativeLoadMessages(f20Var.b, true);
            } else if (i2 == 5) {
                this.b.nativeLoadMessages(f20Var.b, false);
            } else if (i2 == 13) {
                long newPrivateChat = this.b.newPrivateChat(f20Var.d);
                if (newPrivateChat <= 0) {
                    Publisher.publish(1020, 13, (int) newPrivateChat, null);
                    return true;
                }
                Publisher.publish(1020, 13, 0, this.b.dialogById(newPrivateChat));
            } else if (i2 == 20) {
                this.b.nativeDialogSyncUsers(f20Var.b, true);
            } else if (i2 == 16) {
                this.b.inviteAccessUserToGroup(f20Var.b, f20Var.d, f20Var.e);
            } else if (i2 == 21) {
                if (!this.b.nativeAccessSet(f20Var.b, f20Var.d, f20Var.e)) {
                    this.e.a("Chat", "unable to change user permissions");
                }
            } else if (i2 == 14) {
                long j = f20Var.b;
                if (j > 0) {
                    ChatDialog dialogById = this.b.dialogById(j);
                    long j2 = f20Var.d;
                    if (j2 == 0) {
                        Publisher.publish(1020, 14, this.b.nativeDeleteChat(f20Var.b), dialogById);
                    } else {
                        this.b.nativeDeleteChatUser(f20Var.b, j2);
                        Publisher.publish(1020, 38, 0, dialogById);
                        Publisher.publish(1020, 1, 0, dialogById);
                    }
                }
            } else if (i2 == 26) {
                long j3 = f20Var.b;
                if (j3 > 0) {
                    this.b.nativeDialogMute(j3, f20Var.e != 0);
                    Publisher.publish(1020, 26, f20Var.e, this.b.dialogById(f20Var.b));
                }
            } else if (i2 == 27) {
                this.b.nativeInvalidateChat();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Publisher.publish(1020, 0, 0, null);
        Publisher.publish(1020, 4, 0, null);
        synchronized (this.d) {
            try {
                if (!this.b.hasToken() && this.d.isEmpty()) {
                    Publisher.publish(1028, 2, 0);
                    this.d.wait();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        c();
        this.e.a("Chat", "chat thread was stopped");
        this.b.disconnect();
    }

    public void b(f20 f20Var) {
        if (f20Var == null) {
            return;
        }
        synchronized (this.d) {
            try {
                if (this.d.contains(f20Var)) {
                    return;
                }
                int i = f20Var.a;
                int i2 = 0;
                if (i == 2) {
                    while (i2 < this.g.size()) {
                        f20 f20Var2 = (f20) this.g.get(i2);
                        if (f20Var2.a == f20Var.a && f20Var2.b == f20Var.b && TextUtils.equals(f20Var2.c, f20Var.c)) {
                            this.g.set(i2, f20Var);
                            return;
                        }
                        i2++;
                    }
                } else if (i == 4) {
                    while (i2 < this.d.size()) {
                        f20 f20Var3 = (f20) this.d.get(i2);
                        if (f20Var3.a == f20Var.a && f20Var3.b == f20Var.b) {
                            this.d.set(i2, f20Var);
                            return;
                        }
                        i2++;
                    }
                } else if (i == 26) {
                    while (i2 < this.d.size()) {
                        f20 f20Var4 = (f20) this.d.get(i2);
                        if (f20Var4.a == f20Var.a && f20Var4.b == f20Var.b) {
                            this.d.set(i2, f20Var);
                            return;
                        }
                        i2++;
                    }
                }
                if (f20Var.a != 2 && !(f20Var instanceof ve0)) {
                    this.d.add(f20Var);
                    this.d.notify();
                }
                this.g.add(f20Var);
                this.d.notify();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f() {
        this.f = true;
        Thread thread = this.c;
        if (thread != null && thread.getState() == Thread.State.TERMINATED) {
            this.c = null;
        }
        if (this.c == null) {
            Thread thread2 = new Thread(new Runnable() { // from class: h20
                @Override // java.lang.Runnable
                public final void run() {
                    b1.this.g();
                }
            });
            this.c = thread2;
            thread2.setName("Chat");
            this.c.start();
        }
    }

    public void h() {
        this.f = false;
        Thread thread = this.c;
        if (thread == null) {
            return;
        }
        try {
            thread.join(500L);
        } catch (InterruptedException e) {
            Log.e("Command Processor", "Can't join Command Dispatcher.", e);
        } finally {
            this.c = null;
        }
    }

    public boolean i() {
        if (!this.b.hasToken()) {
            return false;
        }
        f20 f20Var = new f20();
        f20Var.a = 3;
        b(f20Var);
        return true;
    }
}
