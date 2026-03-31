package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import defpackage.v5;
import defpackage.yx0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rm3 implements yx0.a, yx0.b {
    private final v5.f f;
    private final d6 g;
    private final em3 h;
    private final int k;
    private final kn3 l;
    private boolean m;
    final /* synthetic */ zx0 q;
    private final Queue e = new LinkedList();
    private final Set i = new HashSet();
    private final Map j = new HashMap();
    private final List n = new ArrayList();
    private ConnectionResult o = null;
    private int p = 0;

    public rm3(zx0 zx0Var, sx0 sx0Var) {
        this.q = zx0Var;
        v5.f m = sx0Var.m(zx0Var.n.getLooper(), this);
        this.f = m;
        this.g = sx0Var.g();
        this.h = new em3();
        this.k = sx0Var.l();
        if (m.n()) {
            this.l = sx0Var.n(zx0Var.e, zx0Var.n);
        } else {
            this.l = null;
        }
    }

    static /* bridge */ /* synthetic */ void B(rm3 rm3Var, tm3 tm3Var) {
        if (rm3Var.n.contains(tm3Var) && !rm3Var.m) {
            if (rm3Var.f.i()) {
                rm3Var.j();
            } else {
                rm3Var.E();
            }
        }
    }

    static /* bridge */ /* synthetic */ void C(rm3 rm3Var, tm3 tm3Var) {
        Feature feature;
        Feature[] g;
        if (rm3Var.n.remove(tm3Var)) {
            rm3Var.q.n.removeMessages(15, tm3Var);
            rm3Var.q.n.removeMessages(16, tm3Var);
            feature = tm3Var.b;
            ArrayList arrayList = new ArrayList(rm3Var.e.size());
            for (ho3 ho3Var : rm3Var.e) {
                if ((ho3Var instanceof dn3) && (g = ((dn3) ho3Var).g(rm3Var)) != null && e8.c(g, feature)) {
                    arrayList.add(ho3Var);
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ho3 ho3Var2 = (ho3) arrayList.get(i);
                rm3Var.e.remove(ho3Var2);
                ho3Var2.b(new p83(feature));
            }
        }
    }

    private final Feature c(Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            Feature[] l = this.f.l();
            if (l == null) {
                l = new Feature[0];
            }
            z7 z7Var = new z7(l.length);
            for (Feature feature : l) {
                z7Var.put(feature.m0(), Long.valueOf(feature.n0()));
            }
            for (Feature feature2 : featureArr) {
                Long l2 = (Long) z7Var.get(feature2.m0());
                if (l2 == null || l2.longValue() < feature2.n0()) {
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
        he3.a(it.next());
        if (rx1.a(connectionResult, ConnectionResult.q)) {
            this.f.f();
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Status status) {
        x42.d(this.q.n);
        i(status, null, false);
    }

    private final void i(Status status, Exception exc, boolean z) {
        x42.d(this.q.n);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ho3 ho3Var = (ho3) it.next();
            if (!z || ho3Var.a == 2) {
                if (status != null) {
                    ho3Var.a(status);
                } else {
                    ho3Var.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void j() {
        ArrayList arrayList = new ArrayList(this.e);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ho3 ho3Var = (ho3) arrayList.get(i);
            if (!this.f.i()) {
                return;
            }
            if (p(ho3Var)) {
                this.e.remove(ho3Var);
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
            he3.a(it.next());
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
        d6 d6Var = this.g;
        zx0 zx0Var = this.q;
        zx0Var.n.sendMessageDelayed(Message.obtain(zx0Var.n, 9, d6Var), 5000L);
        d6 d6Var2 = this.g;
        zx0 zx0Var2 = this.q;
        zx0Var2.n.sendMessageDelayed(Message.obtain(zx0Var2.n, 11, d6Var2), 120000L);
        this.q.g.c();
        Iterator it = this.j.values().iterator();
        if (it.hasNext()) {
            he3.a(it.next());
            throw null;
        }
    }

    private final void m() {
        this.q.n.removeMessages(12, this.g);
        d6 d6Var = this.g;
        zx0 zx0Var = this.q;
        zx0Var.n.sendMessageDelayed(zx0Var.n.obtainMessage(12, d6Var), this.q.a);
    }

    private final void n(ho3 ho3Var) {
        ho3Var.d(this.h, a());
        try {
            ho3Var.c(this);
        } catch (DeadObjectException unused) {
            e(1);
            this.f.d("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void o() {
        if (this.m) {
            zx0 zx0Var = this.q;
            zx0Var.n.removeMessages(11, this.g);
            zx0 zx0Var2 = this.q;
            zx0Var2.n.removeMessages(9, this.g);
            this.m = false;
        }
    }

    private final boolean p(ho3 ho3Var) {
        if (!(ho3Var instanceof dn3)) {
            n(ho3Var);
            return true;
        }
        dn3 dn3Var = (dn3) ho3Var;
        Feature c = c(dn3Var.g(this));
        if (c == null) {
            n(ho3Var);
            return true;
        }
        Log.w("GoogleApiManager", this.f.getClass().getName() + " could not execute call because it requires feature (" + c.m0() + ", " + c.n0() + ").");
        if (!this.q.o || !dn3Var.f(this)) {
            dn3Var.b(new p83(c));
            return true;
        }
        tm3 tm3Var = new tm3(this.g, c, null);
        int indexOf = this.n.indexOf(tm3Var);
        if (indexOf >= 0) {
            tm3 tm3Var2 = (tm3) this.n.get(indexOf);
            this.q.n.removeMessages(15, tm3Var2);
            zx0 zx0Var = this.q;
            zx0Var.n.sendMessageDelayed(Message.obtain(zx0Var.n, 15, tm3Var2), 5000L);
            return false;
        }
        this.n.add(tm3Var);
        zx0 zx0Var2 = this.q;
        zx0Var2.n.sendMessageDelayed(Message.obtain(zx0Var2.n, 15, tm3Var), 5000L);
        zx0 zx0Var3 = this.q;
        zx0Var3.n.sendMessageDelayed(Message.obtain(zx0Var3.n, 16, tm3Var), 120000L);
        ConnectionResult connectionResult = new ConnectionResult(2, null);
        if (q(connectionResult)) {
            return false;
        }
        this.q.f(connectionResult, this.k);
        return false;
    }

    private final boolean q(ConnectionResult connectionResult) {
        synchronized (zx0.r) {
            try {
                zx0 zx0Var = this.q;
                if (zx0Var.k == null || !zx0Var.l.contains(this.g)) {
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
        x42.d(this.q.n);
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
        x42.d(this.q.n);
        this.o = null;
    }

    public final void E() {
        x42.d(this.q.n);
        if (this.f.i() || this.f.e()) {
            return;
        }
        try {
            zx0 zx0Var = this.q;
            int b = zx0Var.g.b(zx0Var.e, this.f);
            if (b == 0) {
                zx0 zx0Var2 = this.q;
                v5.f fVar = this.f;
                vm3 vm3Var = new vm3(zx0Var2, fVar, this.g);
                if (fVar.n()) {
                    ((kn3) x42.l(this.l)).Y(vm3Var);
                }
                try {
                    this.f.g(vm3Var);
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

    public final void F(ho3 ho3Var) {
        x42.d(this.q.n);
        if (this.f.i()) {
            if (p(ho3Var)) {
                m();
                return;
            } else {
                this.e.add(ho3Var);
                return;
            }
        }
        this.e.add(ho3Var);
        ConnectionResult connectionResult = this.o;
        if (connectionResult == null || !connectionResult.p0()) {
            E();
        } else {
            H(this.o, null);
        }
    }

    final void G() {
        this.p++;
    }

    public final void H(ConnectionResult connectionResult, Exception exc) {
        x42.d(this.q.n);
        kn3 kn3Var = this.l;
        if (kn3Var != null) {
            kn3Var.Z();
        }
        D();
        this.q.g.c();
        d(connectionResult);
        if ((this.f instanceof wo3) && connectionResult.m0() != 24) {
            this.q.b = true;
            zx0 zx0Var = this.q;
            zx0Var.n.sendMessageDelayed(zx0Var.n.obtainMessage(19), 300000L);
        }
        if (connectionResult.m0() == 4) {
            f(zx0.q);
            return;
        }
        if (this.e.isEmpty()) {
            this.o = connectionResult;
            return;
        }
        if (exc != null) {
            x42.d(this.q.n);
            i(null, exc, false);
            return;
        }
        if (!this.q.o) {
            f(zx0.g(this.g, connectionResult));
            return;
        }
        i(zx0.g(this.g, connectionResult), null, true);
        if (this.e.isEmpty() || q(connectionResult) || this.q.f(connectionResult, this.k)) {
            return;
        }
        if (connectionResult.m0() == 18) {
            this.m = true;
        }
        if (!this.m) {
            f(zx0.g(this.g, connectionResult));
            return;
        }
        zx0 zx0Var2 = this.q;
        zx0Var2.n.sendMessageDelayed(Message.obtain(zx0Var2.n, 9, this.g), 5000L);
    }

    public final void I(ConnectionResult connectionResult) {
        x42.d(this.q.n);
        v5.f fVar = this.f;
        fVar.d("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(connectionResult));
        H(connectionResult, null);
    }

    public final void J() {
        x42.d(this.q.n);
        if (this.m) {
            E();
        }
    }

    public final void K() {
        x42.d(this.q.n);
        f(zx0.p);
        this.h.f();
        for (uc1 uc1Var : (uc1[]) this.j.keySet().toArray(new uc1[0])) {
            F(new fo3(null, new iz2()));
        }
        d(new ConnectionResult(4));
        if (this.f.i()) {
            this.f.h(new qm3(this));
        }
    }

    public final void L() {
        x42.d(this.q.n);
        if (this.m) {
            o();
            zx0 zx0Var = this.q;
            f(zx0Var.f.g(zx0Var.e) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f.d("Timing out connection while resuming.");
        }
    }

    public final boolean a() {
        return this.f.n();
    }

    public final boolean b() {
        return r(true);
    }

    @Override // defpackage.z50
    public final void e(int i) {
        if (Looper.myLooper() == this.q.n.getLooper()) {
            l(i);
        } else {
            this.q.n.post(new om3(this, i));
        }
    }

    @Override // defpackage.ly1
    public final void g(ConnectionResult connectionResult) {
        H(connectionResult, null);
    }

    @Override // defpackage.z50
    public final void h(Bundle bundle) {
        if (Looper.myLooper() == this.q.n.getLooper()) {
            k();
        } else {
            this.q.n.post(new nm3(this));
        }
    }

    public final int s() {
        return this.k;
    }

    final int t() {
        return this.p;
    }

    public final v5.f v() {
        return this.f;
    }

    public final Map x() {
        return this.j;
    }
}
