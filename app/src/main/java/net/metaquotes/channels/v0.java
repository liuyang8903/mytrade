package net.metaquotes.channels;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import defpackage.b12;
import defpackage.cl0;
import defpackage.d12;
import defpackage.dg0;
import defpackage.e82;
import defpackage.en;
import defpackage.f12;
import defpackage.h43;
import defpackage.h9;
import defpackage.hb2;
import defpackage.ho1;
import defpackage.ix;
import defpackage.jb;
import defpackage.jx;
import defpackage.lb3;
import defpackage.lf0;
import defpackage.lh0;
import defpackage.lv0;
import defpackage.m13;
import defpackage.nv0;
import defpackage.oh0;
import defpackage.pk2;
import defpackage.qb3;
import defpackage.qg1;
import defpackage.t61;
import defpackage.tg0;
import defpackage.v02;
import defpackage.vx;
import defpackage.w02;
import defpackage.w90;
import defpackage.x02;
import defpackage.ym0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.metaquotes.channels.v0;
import net.metaquotes.channels.w0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class v0 extends lb3 {
    private final e2 b;
    private final jx c;
    private final m13 d;
    private final oh0 e;
    private final pk2 f;
    private t61 k;
    private androidx.lifecycle.q l;
    private long m;
    private ChatDialog n;
    private final ho1 g = new ho1();
    private final ho1 h = new ho1();
    private final ho1 i = new ho1();
    private final ho1 j = new ho1();
    private final Runnable o = new Runnable() { // from class: lx
        @Override // java.lang.Runnable
        public final void run() {
            v0.this.P();
        }
    };
    private final Runnable p = new Runnable() { // from class: mx
        @Override // java.lang.Runnable
        public final void run() {
            v0.this.Q();
        }
    };
    private final e82 q = new e82() { // from class: nx
        @Override // defpackage.e82
        public final void a(int i, int i2, Object obj) {
            v0.this.R(i, i2, obj);
        }
    };
    private final e82 r = new e82() { // from class: ox
        @Override // defpackage.e82
        public final void a(int i, int i2, Object obj) {
            v0.this.S(i, i2, obj);
        }
    };
    private final e82 s = new e82() { // from class: px
        @Override // defpackage.e82
        public final void a(int i, int i2, Object obj) {
            v0.this.T(i, i2, obj);
        }
    };

    public v0(e2 e2Var, jx jxVar, oh0 oh0Var, m13 m13Var, pk2 pk2Var) {
        this.b = e2Var;
        this.c = jxVar;
        this.e = oh0Var;
        this.d = m13Var;
        this.f = pk2Var;
    }

    private lh0 D() {
        if (this.e.a(this.m) == null) {
            this.e.c(new lh0(this.m, (String) this.i.f(), (List) this.h.f()));
        }
        return this.e.a(this.m);
    }

    private int H(List list, h9 h9Var) {
        if (list == null || h9Var == null) {
            return -1;
        }
        for (int i = 0; i < list.size(); i++) {
            if (((h9) list.get(i)).b() == h9Var.b()) {
                return i;
            }
        }
        return -1;
    }

    private void I() {
        lh0 a = this.e.a(this.m);
        if (a != null) {
            X(a.a());
            String c = a.c();
            if (c != null) {
                this.i.q(c);
            }
            cl0 d = a.d();
            if (d != null) {
                this.j.q(d);
            }
        }
    }

    private void J() {
        this.k = new t61(new lv0() { // from class: qx
            @Override // defpackage.lv0
            public final Object invoke() {
                f12 N;
                N = v0.this.N();
                return N;
            }
        });
        int i = this.f.a() ? 2 : 1;
        int i2 = i * 10;
        v02 v02Var = new v02(new w02(i2, i2, false, Math.max(30, A() + 10) * i), null, this.k);
        w90 a = qb3.a(this);
        androidx.lifecycle.q b = d12.b(v02Var);
        d12.a(b, a);
        androidx.lifecycle.q b2 = h43.b(b, new nv0() { // from class: rx
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                x02 O;
                O = v0.this.O((x02) obj);
                return O;
            }
        });
        this.l = b2;
        d12.a(b2, a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ f12 N() {
        return new ix(this.c, this.d, this.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ x02 O(x02 x02Var) {
        return b12.a(x02Var, ym0.a(dg0.b()), this.c.a(this.m));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() {
        Z();
        l0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() {
        Z();
        m0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(int i, int i2, Object obj) {
        if (i == 39) {
            if (obj instanceof Long) {
                j0((Long) obj);
                return;
            }
            return;
        }
        if (i == 1) {
            boolean z = obj instanceof Long;
            if (z && ((Long) obj).longValue() == this.m) {
                n0();
            }
            if (i2 == 30) {
                g0();
                return;
            } else {
                if (i2 == 31 && z) {
                    o0((Long) obj);
                    return;
                }
                return;
            }
        }
        if (i == 34) {
            if (obj instanceof Long) {
                k0((Long) obj);
                return;
            }
            return;
        }
        if (i == 23) {
            if ((obj instanceof Long) && ((Long) obj).longValue() == this.m) {
                if (i2 == 1) {
                    qg1.a().d(this.p, 2000);
                    return;
                } else {
                    m0(false);
                    return;
                }
            }
            return;
        }
        if (i == 24) {
            i0(!(i2 == -9));
            return;
        }
        if (i == 14) {
            f0(!(i2 < 0));
        } else if (i == 17) {
            if (i2 < 0) {
                t(i2);
            } else {
                h0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(int i, int i2, Object obj) {
        l0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(int i, int i2, Object obj) {
        qg1.a().e(this.o);
        qg1.a().d(this.o, 2000);
    }

    private void X(List list) {
        this.h.q(list);
    }

    private void f0(boolean z) {
        this.g.q(w0.b(w0.a.CHAT_DELETE, Boolean.valueOf(z)));
    }

    private void h0() {
        this.g.q(w0.a(w0.a.ATTACHMENT));
    }

    private void i0(boolean z) {
        this.g.q(w0.b(w0.a.MESSAGE_DELETE, Boolean.valueOf(z)));
    }

    private void m0(boolean z) {
        this.g.q(w0.b(w0.a.UPDATE_SUBSCRIBE_STATE, Boolean.valueOf(z)));
        g0();
    }

    private void n(h9 h9Var) {
        lh0 D = D();
        if (D != null) {
            D.a().add(h9Var);
            X(D.a());
        }
    }

    private void t(int i) {
        this.g.q(w0.b(w0.a.FILE_UPLOAD_ERROR, Integer.valueOf(i)));
    }

    public int A() {
        ChatDialog w = w();
        if (w == null || w.isPreSubscribe()) {
            return -1;
        }
        return this.b.j0(this.m);
    }

    public androidx.lifecycle.q B() {
        return this.i;
    }

    public androidx.lifecycle.q C() {
        return this.l;
    }

    public androidx.lifecycle.q E() {
        return this.j;
    }

    public jb F(Context context) {
        if (context == null) {
            return null;
        }
        jb a = en.a(context, this.b, w());
        a.b();
        return a;
    }

    public androidx.lifecycle.q G() {
        return this.g;
    }

    public void K() {
        this.k.a();
    }

    public boolean L() {
        ChatDialog w = w();
        return w != null && w.isVerified();
    }

    public boolean M() {
        ChatDialog w = w();
        return w != null && w.isPreSubscribe();
    }

    public void U() {
        ChatDialog w;
        lh0 a = this.e.a(this.m);
        if (a == null || (w = w()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = a.a().iterator();
        while (it.hasNext()) {
            arrayList.add(Uri.parse(((h9) it.next()).c()));
        }
        String trim = a.c() != null ? a.c().trim() : "";
        if (arrayList.isEmpty() && TextUtils.isEmpty(trim)) {
            return;
        }
        this.b.V0(w, trim, arrayList, a.d() != null ? Long.valueOf(a.d().getId()) : null);
        this.e.b(this.m);
        X(new ArrayList());
        r();
        this.i.q("");
    }

    public void V(Uri uri) {
        ChatDialog w = w();
        if (w == null || uri == null) {
            return;
        }
        this.b.T0(w, uri);
    }

    public void W(String str) {
        ChatDialog w = w();
        if (w == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.b.V0(w, str, null, null);
    }

    public v0 Y(long j) {
        this.m = j;
        this.n = this.b.J(j);
        I();
        J();
        return this;
    }

    public void Z() {
        this.b.K(w());
    }

    public void a0(String str) {
        lh0 D = D();
        if (D != null) {
            D.e(str);
            this.i.q(str);
        }
    }

    public void b0(cl0 cl0Var) {
        lh0 D = D();
        if (D != null) {
            D.f(cl0Var);
            this.j.q(cl0Var);
        }
    }

    public void c0() {
        Publisher.subscribe(1020, this.q);
        Publisher.subscribe(1008, this.r);
        Publisher.subscribe(1040, this.s);
    }

    public void d0() {
        this.b.i1(w());
    }

    public void e0() {
        Publisher.unsubscribe(1020, this.q);
        Publisher.unsubscribe(1008, this.r);
        Publisher.unsubscribe(1040, this.s);
    }

    public void g0() {
        this.g.q(w0.a(w0.a.UPDATE_CONTROL_STATE));
    }

    public void j0(Long l) {
        this.g.q(w0.b(w0.a.ENRICH_IMAGE, l));
    }

    public void k0(Long l) {
        this.g.q(w0.b(w0.a.MESSAGE_SEEN, l));
    }

    public void l0() {
        this.g.q(w0.a(w0.a.UPDATE_MESSAGES));
    }

    public void n0() {
        this.g.n(w0.a(w0.a.UPDATE_TOOLBAR));
    }

    public void o(Uri uri, tg0 tg0Var) {
        String c;
        n(new h9(uri.toString(), (tg0Var == null || ((c = tg0Var.c()) != null && c.contains("image"))) ? null : tg0Var.b()));
    }

    public void o0(Long l) {
        this.g.q(w0.b(w0.a.CHAT_USER, l));
    }

    public void p(Uri uri) {
        n(new h9(uri.toString(), null));
    }

    public boolean q() {
        return vx.a(w());
    }

    public void r() {
        lh0 D = D();
        if (D != null) {
            D.f(null);
            this.j.q(null);
        }
    }

    public void s(h9 h9Var) {
        int H;
        lh0 D = D();
        if (D == null || (H = H(D.a(), h9Var)) < 0) {
            return;
        }
        D.a().remove(H);
        X(D.a());
    }

    public void u(long j) {
        ChatDialog w = w();
        ChatMessage k0 = this.b.k0(j);
        if (w == null || k0 == null) {
            return;
        }
        this.b.X(w, k0);
    }

    public androidx.lifecycle.q v() {
        return this.h;
    }

    public ChatDialog w() {
        ChatDialog J = this.b.J(this.m);
        if (J != null) {
            this.n = J;
        }
        return this.n;
    }

    public String x(Context context) {
        ChatDialog w = w();
        if (w == null) {
            return "";
        }
        short s = w.type;
        return (s == 3 || s == 2) ? context.getString(hb2.z0, String.valueOf(w.totalUsers)) : this.b.M(w.id);
    }

    public String y() {
        return lf0.a(w());
    }

    public long z() {
        ChatDialog w = w();
        if (w == null || w.isPreSubscribe()) {
            return -1L;
        }
        return this.b.i0(this.m);
    }
}
