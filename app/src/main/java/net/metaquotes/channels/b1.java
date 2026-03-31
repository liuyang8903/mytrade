package net.metaquotes.channels;

import android.text.TextUtils;
import android.util.Log;
import defpackage.af2;
import defpackage.ay0;
import defpackage.bh0;
import defpackage.dz;
import defpackage.f30;
import defpackage.fy0;
import defpackage.g30;
import defpackage.gn;
import defpackage.h81;
import defpackage.om2;
import defpackage.ru;
import defpackage.st1;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.metaquotes.channels.SocketChatEngine;
import net.metaquotes.channels.b1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class b1 {
    private final gn b;
    private Thread c;
    private final h81 e;
    private final a2 h;
    private final st1 i;
    private final d1 j;
    private final List d = new ArrayList();
    private volatile boolean f = false;
    private final List g = new ArrayList();
    private final Map a = new HashMap();

    public b1(Set set, gn gnVar, h81 h81Var, a2 a2Var, st1 st1Var, d1 d1Var) {
        this.b = gnVar;
        this.e = h81Var;
        this.h = a2Var;
        this.i = st1Var;
        this.j = d1Var;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            g30 g30Var = (g30) it.next();
            this.a.put(g30Var.b(), g30Var);
        }
    }

    private void c() {
        f30 f30Var;
        boolean a = this.i.a();
        long j = 0;
        while (this.f) {
            if (System.currentTimeMillis() > j) {
                if (!this.j.g(new Runnable() { // from class: i30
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
                        f30Var = !this.g.isEmpty() ? (f30) this.g.remove(0) : null;
                    } else {
                        int i = Integer.MAX_VALUE;
                        int i2 = 0;
                        for (int i3 = 0; i3 < this.d.size(); i3++) {
                            int d = d((f30) this.d.get(i2));
                            if (d < i) {
                                i2 = i3;
                                i = d;
                            }
                        }
                        f30Var = (f30) this.d.remove(i2);
                        this.b.nativeTick();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (f30Var == null) {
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
            } else if (!e(f30Var)) {
                b(f30Var);
            }
        }
    }

    private int d(f30 f30Var) {
        return f30Var instanceof bh0 ? 1 : 0;
    }

    private boolean e(f30 f30Var) {
        int i;
        if (ConnectionState.getState() == 0 && (i = f30Var.a) != 9 && i != 26 && !(f30Var instanceof ru) && !(f30Var instanceof dz) && !(f30Var instanceof ay0) && !(f30Var instanceof fy0) && !(f30Var instanceof om2)) {
            return false;
        }
        if (ConnectionState.getState() == 1 && f30Var.a != 9) {
            return false;
        }
        g30 g30Var = (g30) this.a.get(f30Var.getClass());
        if (g30Var != null) {
            g30Var.a(f30Var);
        } else if (f30Var instanceof SocketChatEngine.e) {
            SocketChatEngine.e eVar = (SocketChatEngine.e) f30Var;
            af2 a = eVar.a();
            if (a != null) {
                try {
                    a.a(this.b.nativeGetRecommendedChannels(eVar.b()));
                } catch (Exception e) {
                    a.b(e);
                }
            }
        } else if (f30Var instanceof SocketChatEngine.f) {
            SocketChatEngine.f fVar = (SocketChatEngine.f) f30Var;
            af2 a2 = fVar.a();
            if (a2 != null) {
                try {
                    ArrayList arrayList = new ArrayList();
                    this.b.nativeSearchChannels(fVar.b(), arrayList);
                    a2.a(arrayList);
                } catch (Exception e2) {
                    a2.b(e2);
                }
            }
        } else if (f30Var instanceof SocketChatEngine.g) {
            SocketChatEngine.g gVar = (SocketChatEngine.g) f30Var;
            long b = gVar.b();
            boolean c = gVar.c();
            af2 a3 = gVar.a();
            if (a3 != null) {
                try {
                    a3.a(Boolean.valueOf(this.b.nativeSetUserBanned(b, c)));
                } catch (Exception e3) {
                    a3.b(e3);
                }
            }
        } else if (f30Var instanceof SocketChatEngine.c) {
            SocketChatEngine.c cVar = (SocketChatEngine.c) f30Var;
            long b2 = cVar.b();
            long c2 = cVar.c();
            int d = cVar.d();
            af2 a4 = cVar.a();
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
        } else if (f30Var instanceof SocketChatEngine.d) {
            SocketChatEngine.d dVar = (SocketChatEngine.d) f30Var;
            long b3 = dVar.b();
            long c3 = dVar.c();
            af2 a5 = dVar.a();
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
            int i2 = f30Var.a;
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
                this.b.nativeLoadMessages(f30Var.b, true);
            } else if (i2 == 5) {
                this.b.nativeLoadMessages(f30Var.b, false);
            } else if (i2 == 13) {
                long newPrivateChat = this.b.newPrivateChat(f30Var.d);
                if (newPrivateChat <= 0) {
                    Publisher.publish(1020, 13, (int) newPrivateChat, null);
                    return true;
                }
                Publisher.publish(1020, 13, 0, this.b.dialogById(newPrivateChat));
            } else if (i2 == 20) {
                this.b.nativeDialogSyncUsers(f30Var.b, true);
            } else if (i2 == 16) {
                this.b.inviteAccessUserToGroup(f30Var.b, f30Var.d, f30Var.e);
            } else if (i2 == 21) {
                if (!this.b.nativeAccessSet(f30Var.b, f30Var.d, f30Var.e)) {
                    this.e.a("Chat", "unable to change user permissions");
                }
            } else if (i2 == 14) {
                long j = f30Var.b;
                if (j > 0) {
                    ChatDialog dialogById = this.b.dialogById(j);
                    long j2 = f30Var.d;
                    if (j2 == 0) {
                        Publisher.publish(1020, 14, this.b.nativeDeleteChat(f30Var.b), dialogById);
                    } else {
                        this.b.nativeDeleteChatUser(f30Var.b, j2);
                        Publisher.publish(1020, 38, 0, dialogById);
                        Publisher.publish(1020, 1, 0, dialogById);
                    }
                }
            } else if (i2 == 26) {
                long j3 = f30Var.b;
                if (j3 > 0) {
                    this.b.nativeDialogMute(j3, f30Var.e != 0);
                    Publisher.publish(1020, 26, f30Var.e, this.b.dialogById(f30Var.b));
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

    public void b(f30 f30Var) {
        if (f30Var == null) {
            return;
        }
        synchronized (this.d) {
            try {
                if (this.d.contains(f30Var)) {
                    return;
                }
                int i = f30Var.a;
                int i2 = 0;
                if (i == 2) {
                    while (i2 < this.g.size()) {
                        f30 f30Var2 = (f30) this.g.get(i2);
                        if (f30Var2.a == f30Var.a && f30Var2.b == f30Var.b && TextUtils.equals(f30Var2.c, f30Var.c)) {
                            this.g.set(i2, f30Var);
                            return;
                        }
                        i2++;
                    }
                } else if (i == 4) {
                    while (i2 < this.d.size()) {
                        f30 f30Var3 = (f30) this.d.get(i2);
                        if (f30Var3.a == f30Var.a && f30Var3.b == f30Var.b) {
                            this.d.set(i2, f30Var);
                            return;
                        }
                        i2++;
                    }
                } else if (i == 26) {
                    while (i2 < this.d.size()) {
                        f30 f30Var4 = (f30) this.d.get(i2);
                        if (f30Var4.a == f30Var.a && f30Var4.b == f30Var.b) {
                            this.d.set(i2, f30Var);
                            return;
                        }
                        i2++;
                    }
                }
                if (f30Var.a != 2 && !(f30Var instanceof bh0)) {
                    this.d.add(f30Var);
                    this.d.notify();
                }
                this.g.add(f30Var);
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
            Thread thread2 = new Thread(new Runnable() { // from class: h30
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
        f30 f30Var = new f30();
        f30Var.a = 3;
        b(f30Var);
        return true;
    }
}
