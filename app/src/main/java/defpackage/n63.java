package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import defpackage.u5;
import defpackage.ut0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class n63 implements ut0.a, ut0.b {
    private final u5.f f;
    private final c6 g;
    private final a63 h;
    private final int k;
    private final g73 l;
    private boolean m;
    final /* synthetic */ vt0 q;
    private final Queue e = new LinkedList();
    private final Set i = new HashSet();
    private final Map j = new HashMap();
    private final List n = new ArrayList();
    private ConnectionResult o = null;
    private int p = 0;

    public n63(vt0 vt0Var, ot0 ot0Var) {
        this.q = vt0Var;
        u5.f m = ot0Var.m(vt0Var.n.getLooper(), this);
        this.f = m;
        this.g = ot0Var.g();
        this.h = new a63();
        this.k = ot0Var.l();
        if (m.n()) {
            this.l = ot0Var.n(vt0Var.e, vt0Var.n);
        } else {
            this.l = null;
        }
    }

    static /* bridge */ /* synthetic */ void B(n63 n63Var, p63 p63Var) {
        if (n63Var.n.contains(p63Var) && !n63Var.m) {
            if (n63Var.f.i()) {
                n63Var.j();
            } else {
                n63Var.E();
            }
        }
    }

    static /* bridge */ /* synthetic */ void C(n63 n63Var, p63 p63Var) {
        Feature feature;
        Feature[] g;
        if (n63Var.n.remove(p63Var)) {
            n63Var.q.n.removeMessages(15, p63Var);
            n63Var.q.n.removeMessages(16, p63Var);
            feature = p63Var.b;
            ArrayList arrayList = new ArrayList(n63Var.e.size());
            for (d83 d83Var : n63Var.e) {
                if ((d83Var instanceof z63) && (g = ((z63) d83Var).g(n63Var)) != null && h8.c(g, feature)) {
                    arrayList.add(d83Var);
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                d83 d83Var2 = (d83) arrayList.get(i);
                n63Var.e.remove(d83Var2);
                d83Var2.b(new av2(feature));
            }
        }
    }

    private final Feature c(Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            Feature[] l = this.f.l();
            if (l == null) {
                l = new Feature[0];
            }
            c8 c8Var = new c8(l.length);
            for (Feature feature : l) {
                c8Var.put(feature.c0(), Long.valueOf(feature.d0()));
            }
            for (Feature feature2 : featureArr) {
                Long l2 = (Long) c8Var.get(feature2.c0());
                if (l2 == null || l2.longValue() < feature2.d0()) {
                    return feature2;
                }
            }
        }
        return null;
    }

    private final void d(ConnectionResult connectionResult) {
        Iterator it = this.i.iterator();
        if (!it.hasNext()) {
            this.i.clear();
            return;
        }
        g03.a(it.next());
        if (sp1.a(connectionResult, ConnectionResult.q)) {
            this.f.f();
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Status status) {
        kw1.d(this.q.n);
        i(status, null, false);
    }

    private final void i(Status status, Exception exc, boolean z) {
        kw1.d(this.q.n);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            d83 d83Var = (d83) it.next();
            if (!z || d83Var.a == 2) {
                if (status != null) {
                    d83Var.a(status);
                } else {
                    d83Var.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void j() {
        ArrayList arrayList = new ArrayList(this.e);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            d83 d83Var = (d83) arrayList.get(i);
            if (!this.f.i()) {
                return;
            }
            if (p(d83Var)) {
                this.e.remove(d83Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        D();
        d(ConnectionResult.q);
        o();
        Iterator it = this.j.values().iterator();
        if (it.hasNext()) {
            g03.a(it.next());
            throw null;
        }
        j();
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(int i) {
        D();
        this.m = true;
        this.h.e(i, this.f.m());
        c6 c6Var = this.g;
        vt0 vt0Var = this.q;
        vt0Var.n.sendMessageDelayed(Message.obtain(vt0Var.n, 9, c6Var), 5000L);
        c6 c6Var2 = this.g;
        vt0 vt0Var2 = this.q;
        vt0Var2.n.sendMessageDelayed(Message.obtain(vt0Var2.n, 11, c6Var2), 120000L);
        this.q.g.c();
        Iterator it = this.j.values().iterator();
        if (it.hasNext()) {
            g03.a(it.next());
            throw null;
        }
    }

    private final void m() {
        this.q.n.removeMessages(12, this.g);
        c6 c6Var = this.g;
        vt0 vt0Var = this.q;
        vt0Var.n.sendMessageDelayed(vt0Var.n.obtainMessage(12, c6Var), this.q.a);
    }

    private final void n(d83 d83Var) {
        d83Var.d(this.h, a());
        try {
            d83Var.c(this);
        } catch (DeadObjectException unused) {
            e(1);
            this.f.d("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void o() {
        if (this.m) {
            vt0 vt0Var = this.q;
            vt0Var.n.removeMessages(11, this.g);
            vt0 vt0Var2 = this.q;
            vt0Var2.n.removeMessages(9, this.g);
            this.m = false;
        }
    }

    private final boolean p(d83 d83Var) {
        if (!(d83Var instanceof z63)) {
            n(d83Var);
            return true;
        }
        z63 z63Var = (z63) d83Var;
        Feature c = c(z63Var.g(this));
        if (c == null) {
            n(d83Var);
            return true;
        }
        Log.w("GoogleApiManager", this.f.getClass().getName() + " could not execute call because it requires feature (" + c.c0() + ", " + c.d0() + ").");
        if (!this.q.o || !z63Var.f(this)) {
            z63Var.b(new av2(c));
            return true;
        }
        p63 p63Var = new p63(this.g, c, null);
        int indexOf = this.n.indexOf(p63Var);
        if (indexOf >= 0) {
            p63 p63Var2 = (p63) this.n.get(indexOf);
            this.q.n.removeMessages(15, p63Var2);
            vt0 vt0Var = this.q;
            vt0Var.n.sendMessageDelayed(Message.obtain(vt0Var.n, 15, p63Var2), 5000L);
            return false;
        }
        this.n.add(p63Var);
        vt0 vt0Var2 = this.q;
        vt0Var2.n.sendMessageDelayed(Message.obtain(vt0Var2.n, 15, p63Var), 5000L);
        vt0 vt0Var3 = this.q;
        vt0Var3.n.sendMessageDelayed(Message.obtain(vt0Var3.n, 16, p63Var), 120000L);
        ConnectionResult connectionResult = new ConnectionResult(2, null);
        if (q(connectionResult)) {
            return false;
        }
        this.q.f(connectionResult, this.k);
        return false;
    }

    private final boolean q(ConnectionResult connectionResult) {
        synchronized (vt0.r) {
            try {
                vt0 vt0Var = this.q;
                if (vt0Var.k == null || !vt0Var.l.contains(this.g)) {
                    return false;
                }
                this.q.k.s(connectionResult, this.k);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean r(boolean z) {
        kw1.d(this.q.n);
        if (!this.f.i() || !this.j.isEmpty()) {
            return false;
        }
        if (!this.h.g()) {
            this.f.d("Timing out service connection.");
            return true;
        }
        if (!z) {
            return false;
        }
        m();
        return false;
    }

    public final void D() {
        kw1.d(this.q.n);
        this.o = null;
    }

    public final void E() {
        kw1.d(this.q.n);
        if (this.f.i() || this.f.e()) {
            return;
        }
        try {
            vt0 vt0Var = this.q;
            int b = vt0Var.g.b(vt0Var.e, this.f);
            if (b == 0) {
                vt0 vt0Var2 = this.q;
                u5.f fVar = this.f;
                r63 r63Var = new r63(vt0Var2, fVar, this.g);
                if (fVar.n()) {
                    ((g73) kw1.l(this.l)).Y(r63Var);
                }
                try {
                    this.f.g(r63Var);
                    return;
                } catch (SecurityException e) {
                    H(new ConnectionResult(10), e);
                    return;
                }
            }
            ConnectionResult connectionResult = new ConnectionResult(b, null);
            Log.w("GoogleApiManager", "The service for " + this.f.getClass().getName() + " is not available: " + connectionResult.toString());
            H(connectionResult, null);
        } catch (IllegalStateException e2) {
            H(new ConnectionResult(10), e2);
        }
    }

    public final void F(d83 d83Var) {
        kw1.d(this.q.n);
        if (this.f.i()) {
            if (p(d83Var)) {
                m();
                return;
            } else {
                this.e.add(d83Var);
                return;
            }
        }
        this.e.add(d83Var);
        ConnectionResult connectionResult = this.o;
        if (connectionResult == null || !connectionResult.h0()) {
            E();
        } else {
            H(this.o, null);
        }
    }

    final void G() {
        this.p++;
    }

    public final void H(ConnectionResult connectionResult, Exception exc) {
        kw1.d(this.q.n);
        g73 g73Var = this.l;
        if (g73Var != null) {
            g73Var.Z();
        }
        D();
        this.q.g.c();
        d(connectionResult);
        if ((this.f instanceof s83) && connectionResult.c0() != 24) {
            this.q.b = true;
            vt0 vt0Var = this.q;
            vt0Var.n.sendMessageDelayed(vt0Var.n.obtainMessage(19), 300000L);
        }
        if (connectionResult.c0() == 4) {
            f(vt0.q);
            return;
        }
        if (this.e.isEmpty()) {
            this.o = connectionResult;
            return;
        }
        if (exc != null) {
            kw1.d(this.q.n);
            i(null, exc, false);
            return;
        }
        if (!this.q.o) {
            f(vt0.g(this.g, connectionResult));
            return;
        }
        i(vt0.g(this.g, connectionResult), null, true);
        if (this.e.isEmpty() || q(connectionResult) || this.q.f(connectionResult, this.k)) {
            return;
        }
        if (connectionResult.c0() == 18) {
            this.m = true;
        }
        if (!this.m) {
            f(vt0.g(this.g, connectionResult));
            return;
        }
        vt0 vt0Var2 = this.q;
        vt0Var2.n.sendMessageDelayed(Message.obtain(vt0Var2.n, 9, this.g), 5000L);
    }

    public final void I(ConnectionResult connectionResult) {
        kw1.d(this.q.n);
        u5.f fVar = this.f;
        fVar.d("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(connectionResult));
        H(connectionResult, null);
    }

    public final void J() {
        kw1.d(this.q.n);
        if (this.m) {
            E();
        }
    }

    public final void K() {
        kw1.d(this.q.n);
        f(vt0.p);
        this.h.f();
        for (r71 r71Var : (r71[]) this.j.keySet().toArray(new r71[0])) {
            F(new b83(null, new dn2()));
        }
        d(new ConnectionResult(4));
        if (this.f.i()) {
            this.f.h(new m63(this));
        }
    }

    public final void L() {
        kw1.d(this.q.n);
        if (this.m) {
            o();
            vt0 vt0Var = this.q;
            f(vt0Var.f.g(vt0Var.e) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f.d("Timing out connection while resuming.");
        }
    }

    public final boolean a() {
        return this.f.n();
    }

    public final boolean b() {
        return r(true);
    }

    @Override // defpackage.b50
    public final void e(int i) {
        if (Looper.myLooper() == this.q.n.getLooper()) {
            l(i);
        } else {
            this.q.n.post(new k63(this, i));
        }
    }

    @Override // defpackage.kq1
    public final void g(ConnectionResult connectionResult) {
        H(connectionResult, null);
    }

    @Override // defpackage.b50
    public final void h(Bundle bundle) {
        if (Looper.myLooper() == this.q.n.getLooper()) {
            k();
        } else {
            this.q.n.post(new j63(this));
        }
    }

    public final int s() {
        return this.k;
    }

    final int t() {
        return this.p;
    }

    public final u5.f v() {
        return this.f;
    }

    public final Map x() {
        return this.j;
    }
}
