package net.metaquotes.channels;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import defpackage.ae0;
import defpackage.bb0;
import defpackage.bt1;
import defpackage.cb0;
import defpackage.d21;
import defpackage.dp2;
import defpackage.dt1;
import defpackage.dx;
import defpackage.fb;
import defpackage.ff0;
import defpackage.ft1;
import defpackage.gi1;
import defpackage.if0;
import defpackage.jd0;
import defpackage.jk0;
import defpackage.jr0;
import defpackage.k9;
import defpackage.l80;
import defpackage.lr0;
import defpackage.mm;
import defpackage.ob1;
import defpackage.oe0;
import defpackage.p61;
import defpackage.pi0;
import defpackage.qr2;
import defpackage.qw;
import defpackage.rw;
import defpackage.t92;
import defpackage.tx2;
import defpackage.ty1;
import defpackage.vs1;
import defpackage.ws1;
import defpackage.x12;
import defpackage.xs1;
import defpackage.yx2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.channels.v0;
import net.metaquotes.channels.w0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class v0 extends tx2 implements cb0 {
    private final d2 n;
    private final rw o;
    private final dp2 p;
    private final if0 q;
    private final t92 r;
    private d21 w;
    private androidx.lifecycle.q x;
    private long y;
    private ChatDialog z;
    private final gi1 s = new gi1();
    private final gi1 t = new gi1();
    private final gi1 u = new gi1();
    private final gi1 v = new gi1();
    private final Runnable A = new Runnable() { // from class: tw
        @Override // java.lang.Runnable
        public final void run() {
            v0.this.W();
        }
    };
    private final Runnable B = new Runnable() { // from class: uw
        @Override // java.lang.Runnable
        public final void run() {
            v0.this.X();
        }
    };
    private final ty1 C = new ty1() { // from class: vw
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            v0.this.Y(i, i2, obj);
        }
    };
    private final ty1 D = new ty1() { // from class: ww
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            v0.this.Z(i, i2, obj);
        }
    };
    private final ty1 E = new ty1() { // from class: xw
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            v0.this.a0(i, i2, obj);
        }
    };

    public v0(d2 d2Var, rw rwVar, if0 if0Var, dp2 dp2Var, t92 t92Var) {
        this.n = d2Var;
        this.o = rwVar;
        this.q = if0Var;
        this.p = dp2Var;
        this.r = t92Var;
    }

    private void A(int i) {
        this.s.q(w0.b(w0.a.FILE_UPLOAD_ERROR, Integer.valueOf(i)));
    }

    private ff0 K() {
        if (this.q.a(this.y) == null) {
            this.q.c(new ff0(this.y, (String) this.u.f(), (List) this.t.f()));
        }
        return this.q.a(this.y);
    }

    private int O(List list, k9 k9Var) {
        if (list == null || k9Var == null) {
            return -1;
        }
        for (int i = 0; i < list.size(); i++) {
            if (((k9) list.get(i)).b() == k9Var.b()) {
                return i;
            }
        }
        return -1;
    }

    private void P() {
        ff0 a = this.q.a(this.y);
        if (a != null) {
            e0(a.a());
            String c = a.c();
            if (c != null) {
                this.u.q(c);
            }
            pi0 d = a.d();
            if (d != null) {
                this.v.q(d);
            }
        }
    }

    private void Q() {
        this.w = new d21(new jr0() { // from class: yw
            @Override // defpackage.jr0
            public final Object b() {
                ft1 U;
                U = v0.this.U();
                return U;
            }
        });
        int i = this.r.a() ? 2 : 1;
        int i2 = i * 10;
        vs1 vs1Var = new vs1(new ws1(i2, i2, false, Math.max(30, H() + 10) * i), null, this.w);
        l80 a = yx2.a(this);
        androidx.lifecycle.q b = dt1.b(vs1Var);
        dt1.a(b, a);
        androidx.lifecycle.q b2 = qr2.b(b, new lr0() { // from class: zw
            @Override // defpackage.lr0
            public final Object g(Object obj) {
                xs1 V;
                V = v0.this.V((xs1) obj);
                return V;
            }
        });
        this.x = b2;
        dt1.a(b2, a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ft1 U() {
        return new qw(this.o, this.p, this.y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ xs1 V(xs1 xs1Var) {
        return bt1.a(xs1Var, jk0.a(ae0.b()), this.o.a(this.y));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W() {
        g0();
        q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X() {
        g0();
        r0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(int i, int i2, Object obj) {
        if (i == 39) {
            if (obj instanceof Long) {
                o0((Long) obj);
                return;
            }
            return;
        }
        if (i == 1) {
            boolean z = obj instanceof Long;
            if (z && ((Long) obj).longValue() == this.y) {
                s0();
            }
            if (i2 == 30) {
                l0();
                return;
            } else {
                if (i2 == 31 && z) {
                    t0((Long) obj);
                    return;
                }
                return;
            }
        }
        if (i == 34) {
            if (obj instanceof Long) {
                p0((Long) obj);
                return;
            }
            return;
        }
        if (i == 23) {
            if ((obj instanceof Long) && ((Long) obj).longValue() == this.y) {
                if (i2 == 1) {
                    ob1.a().d(this.B, 2000);
                    return;
                } else {
                    r0(false);
                    return;
                }
            }
            return;
        }
        if (i == 24) {
            n0(!(i2 == -9));
            return;
        }
        if (i == 14) {
            k0(!(i2 < 0));
        } else if (i == 17) {
            if (i2 < 0) {
                A(i2);
            } else {
                m0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(int i, int i2, Object obj) {
        q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a0(int i, int i2, Object obj) {
        ob1.a().e(this.A);
        ob1.a().d(this.A, 2000);
    }

    private void e0(List list) {
        this.t.q(list);
    }

    private void k0(boolean z) {
        this.s.q(w0.b(w0.a.CHAT_DELETE, Boolean.valueOf(z)));
    }

    private void m0() {
        this.s.q(w0.a(w0.a.ATTACHMENT));
    }

    private void n0(boolean z) {
        this.s.q(w0.b(w0.a.MESSAGE_DELETE, Boolean.valueOf(z)));
    }

    private void r0(boolean z) {
        this.s.q(w0.b(w0.a.UPDATE_SUBSCRIBE_STATE, Boolean.valueOf(z)));
        l0();
    }

    private void u(k9 k9Var) {
        ff0 K = K();
        if (K != null) {
            K.a().add(k9Var);
            e0(K.a());
        }
    }

    public void B(long j) {
        ChatDialog D = D();
        ChatMessage k0 = this.n.k0(j);
        if (D == null || k0 == null) {
            return;
        }
        this.n.X(D, k0);
    }

    public androidx.lifecycle.q C() {
        return this.t;
    }

    public ChatDialog D() {
        ChatDialog J = this.n.J(this.y);
        if (J != null) {
            this.z = J;
        }
        return this.z;
    }

    public String E(Context context) {
        ChatDialog D = D();
        if (D == null) {
            return "";
        }
        short s = D.type;
        return (s == 3 || s == 2) ? context.getString(x12.z0, String.valueOf(D.totalUsers)) : this.n.M(D.id);
    }

    public String F() {
        return jd0.a(D());
    }

    public long G() {
        ChatDialog D = D();
        if (D == null || D.isPreSubscribe()) {
            return -1L;
        }
        return this.n.i0(this.y);
    }

    public int H() {
        ChatDialog D = D();
        if (D == null || D.isPreSubscribe()) {
            return -1;
        }
        return this.n.j0(this.y);
    }

    public androidx.lifecycle.q I() {
        return this.u;
    }

    public androidx.lifecycle.q J() {
        return this.x;
    }

    public androidx.lifecycle.q L() {
        return this.v;
    }

    public fb M(Context context) {
        if (context == null) {
            return null;
        }
        fb a = mm.a(context, this.n, D());
        a.b();
        return a;
    }

    public androidx.lifecycle.q N() {
        return this.s;
    }

    public void R() {
        this.w.a();
    }

    public boolean S() {
        ChatDialog D = D();
        return D != null && D.isVerified();
    }

    public boolean T() {
        ChatDialog D = D();
        return D != null && D.isPreSubscribe();
    }

    public void b0() {
        ChatDialog D;
        ff0 a = this.q.a(this.y);
        if (a == null || (D = D()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = a.a().iterator();
        while (it.hasNext()) {
            arrayList.add(Uri.parse(((k9) it.next()).c()));
        }
        String trim = a.c() != null ? a.c().trim() : "";
        if (arrayList.isEmpty() && TextUtils.isEmpty(trim)) {
            return;
        }
        this.n.V0(D, trim, arrayList, a.d() != null ? Long.valueOf(a.d().getId()) : null);
        this.q.b(this.y);
        e0(new ArrayList());
        y();
        this.u.q("");
    }

    @Override // defpackage.cb0
    public void c(p61 p61Var) {
        bb0.f(this, p61Var);
        Publisher.unsubscribe(1020, this.C);
        Publisher.unsubscribe(1008, this.D);
        Publisher.unsubscribe(1040, this.E);
    }

    public void c0(Uri uri) {
        ChatDialog D = D();
        if (D == null || uri == null) {
            return;
        }
        this.n.T0(D, uri);
    }

    @Override // defpackage.cb0
    public void d(p61 p61Var) {
        bb0.e(this, p61Var);
        Publisher.subscribe(1020, this.C);
        Publisher.subscribe(1008, this.D);
        Publisher.subscribe(1040, this.E);
        s0();
    }

    public void d0(String str) {
        ChatDialog D = D();
        if (D == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.n.V0(D, str, null, null);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void e(p61 p61Var) {
        bb0.c(this, p61Var);
    }

    public v0 f0(long j) {
        this.y = j;
        this.z = this.n.J(j);
        P();
        Q();
        return this;
    }

    @Override // defpackage.cb0
    public /* synthetic */ void g(p61 p61Var) {
        bb0.b(this, p61Var);
    }

    public void g0() {
        this.n.K(D());
    }

    public void h0(String str) {
        ff0 K = K();
        if (K != null) {
            K.e(str);
            this.u.q(str);
        }
    }

    public void i0(pi0 pi0Var) {
        ff0 K = K();
        if (K != null) {
            K.f(pi0Var);
            this.v.q(pi0Var);
        }
    }

    @Override // defpackage.cb0
    public /* synthetic */ void j(p61 p61Var) {
        bb0.d(this, p61Var);
    }

    public void j0() {
        this.n.i1(D());
    }

    public void l0() {
        this.s.q(w0.a(w0.a.UPDATE_CONTROL_STATE));
    }

    @Override // defpackage.cb0
    public /* synthetic */ void n(p61 p61Var) {
        bb0.a(this, p61Var);
    }

    public void o0(Long l) {
        this.s.q(w0.b(w0.a.ENRICH_IMAGE, l));
    }

    public void p0(Long l) {
        this.s.q(w0.b(w0.a.MESSAGE_SEEN, l));
    }

    public void q0() {
        this.s.q(w0.a(w0.a.UPDATE_MESSAGES));
    }

    public void s0() {
        this.s.n(w0.a(w0.a.UPDATE_TOOLBAR));
    }

    public void t0(Long l) {
        this.s.q(w0.b(w0.a.CHAT_USER, l));
    }

    public void v(Uri uri, oe0 oe0Var) {
        String c;
        u(new k9(uri.toString(), (oe0Var == null || ((c = oe0Var.c()) != null && c.contains("image"))) ? null : oe0Var.b()));
    }

    public void w(Uri uri) {
        u(new k9(uri.toString(), null));
    }

    public boolean x() {
        return dx.a(D());
    }

    public void y() {
        ff0 K = K();
        if (K != null) {
            K.f(null);
            this.v.q(null);
        }
    }

    public void z(k9 k9Var) {
        int O;
        ff0 K = K();
        if (K == null || (O = O(K.a(), k9Var)) < 0) {
            return;
        }
        K.a().remove(O);
        e0(K.a());
    }
}
