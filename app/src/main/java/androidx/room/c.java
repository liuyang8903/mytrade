package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.room.c;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.e53;
import defpackage.i12;
import defpackage.j20;
import defpackage.k61;
import defpackage.l61;
import defpackage.lh1;
import defpackage.lv0;
import defpackage.ng2;
import defpackage.nr0;
import defpackage.nv0;
import defpackage.nw2;
import defpackage.ow0;
import defpackage.qc0;
import defpackage.s80;
import defpackage.s9;
import defpackage.sf2;
import defpackage.tr0;
import defpackage.u61;
import defpackage.vg2;
import defpackage.w90;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class c {
    public static final a o = new a(null);
    private final sf2 a;
    private final Map b;
    private final Map c;
    private final String[] d;
    private final e53 e;
    private final Map f;
    private final ReentrantLock g;
    private s9 h;
    private final lv0 i;
    private final lv0 j;
    private final u61 k;
    private Intent l;
    private androidx.room.d m;
    private final Object n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class b {
        private final String[] a;

        public b(String[] strArr) {
            k61.e(strArr, "tables");
            this.a = strArr;
        }

        public final String[] a() {
            return this.a;
        }

        public abstract boolean b();

        public abstract void c(Set set);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: androidx.room.c$c, reason: collision with other inner class name */
    /* synthetic */ class C0039c extends ow0 implements nv0 {
        C0039c(Object obj) {
            super(1, obj, c.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0);
        }

        @Override // defpackage.nv0
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            k((Set) obj);
            return b83.a;
        }

        public final void k(Set set) {
            k61.e(set, "p0");
            ((c) this.n).p(set);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class d extends nw2 implements bw0 {
        int n;

        d(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return c.this.new d(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                e53 e53Var = c.this.e;
                this.n = 1;
                if (e53Var.x(this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((d) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* synthetic */ class e extends ow0 implements lv0 {
        e(Object obj) {
            super(0, obj, c.class, "onAutoCloseCallback", "onAutoCloseCallback()V", 0);
        }

        @Override // defpackage.lv0
        public /* bridge */ /* synthetic */ Object invoke() {
            k();
            return b83.a;
        }

        public final void k() {
            ((c) this.n).r();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class f extends nw2 implements bw0 {
        int n;

        f(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return c.this.new f(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                c cVar = c.this;
                this.n = 1;
                if (cVar.A(this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((f) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public c(sf2 sf2Var, Map map, Map map2, String... strArr) {
        k61.e(sf2Var, "database");
        k61.e(map, "shadowTablesMap");
        k61.e(map2, "viewTables");
        k61.e(strArr, "tableNames");
        this.a = sf2Var;
        this.b = map;
        this.c = map2;
        this.d = strArr;
        e53 e53Var = new e53(sf2Var, map, map2, strArr, sf2Var.D(), new C0039c(this));
        this.e = e53Var;
        this.f = new LinkedHashMap();
        this.g = new ReentrantLock();
        this.i = new lv0() { // from class: v61
            @Override // defpackage.lv0
            public final Object invoke() {
                b83 t;
                t = c.t(c.this);
                return t;
            }
        };
        this.j = new lv0() { // from class: w61
            @Override // defpackage.lv0
            public final Object invoke() {
                b83 s;
                s = c.s(c.this);
                return s;
            }
        };
        this.k = new u61(sf2Var);
        this.n = new Object();
        e53Var.u(new lv0() { // from class: x61
            @Override // defpackage.lv0
            public final Object invoke() {
                boolean d2;
                d2 = c.d(c.this);
                return Boolean.valueOf(d2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(c cVar) {
        return !cVar.a.E() || cVar.a.L();
    }

    private final boolean h(b bVar) {
        i12 y = this.e.y(bVar.a());
        String[] strArr = (String[]) y.a();
        int[] iArr = (int[]) y.b();
        androidx.room.e eVar = new androidx.room.e(bVar, iArr, strArr);
        ReentrantLock reentrantLock = this.g;
        reentrantLock.lock();
        try {
            androidx.room.e eVar2 = this.f.containsKey(bVar) ? (androidx.room.e) lh1.i(this.f, bVar) : (androidx.room.e) this.f.put(bVar, eVar);
            reentrantLock.unlock();
            return eVar2 == null && this.e.p(iArr);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    private final List k() {
        ReentrantLock reentrantLock = this.g;
        reentrantLock.lock();
        try {
            return j20.v0(this.f.keySet());
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(Set set) {
        ReentrantLock reentrantLock = this.g;
        reentrantLock.lock();
        try {
            List v0 = j20.v0(this.f.values());
            reentrantLock.unlock();
            Iterator it = v0.iterator();
            while (it.hasNext()) {
                ((androidx.room.e) it.next()).c(set);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r() {
        synchronized (this.n) {
            try {
                androidx.room.d dVar = this.m;
                if (dVar != null) {
                    List k = k();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : k) {
                        if (!((b) obj).b()) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        dVar.l();
                    }
                }
                this.e.s();
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 s(c cVar) {
        s9 s9Var = cVar.h;
        if (s9Var != null) {
            s9Var.g();
        }
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 t(c cVar) {
        s9 s9Var = cVar.h;
        if (s9Var != null) {
            s9Var.j();
        }
        return b83.a;
    }

    private final boolean x(b bVar) {
        ReentrantLock reentrantLock = this.g;
        reentrantLock.lock();
        try {
            androidx.room.e eVar = (androidx.room.e) this.f.remove(bVar);
            return eVar != null && this.e.q(eVar.b());
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Object A(s80 s80Var) {
        if (this.a.E() && !this.a.L()) {
            return b83.a;
        }
        Object x = this.e.x(s80Var);
        return x == l61.e() ? x : b83.a;
    }

    public final void B() {
        ng2.a(new f(null));
    }

    public final void i(b bVar) {
        k61.e(bVar, "observer");
        if (!bVar.b()) {
            throw new IllegalStateException("isRemote was false of observer argument");
        }
        h(bVar);
    }

    public final nr0 j(String[] strArr, boolean z) {
        k61.e(strArr, "tables");
        i12 y = this.e.y(strArr);
        String[] strArr2 = (String[]) y.a();
        nr0 m = this.e.m(strArr2, (int[]) y.b(), z);
        androidx.room.d dVar = this.m;
        nr0 h = dVar != null ? dVar.h(strArr2) : null;
        return h != null ? tr0.C(m, h) : m;
    }

    public final sf2 l() {
        return this.a;
    }

    public final String[] m() {
        return this.d;
    }

    public final void n(Context context, String str, Intent intent) {
        k61.e(context, "context");
        k61.e(str, "name");
        k61.e(intent, "serviceIntent");
        this.l = intent;
        this.m = new androidx.room.d(context, str, this);
    }

    public final void o(vg2 vg2Var) {
        k61.e(vg2Var, "connection");
        this.e.l(vg2Var);
        synchronized (this.n) {
            try {
                androidx.room.d dVar = this.m;
                if (dVar != null) {
                    Intent intent = this.l;
                    if (intent == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    dVar.k(intent);
                    b83 b83Var = b83.a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q(Set set) {
        k61.e(set, "tables");
        ReentrantLock reentrantLock = this.g;
        reentrantLock.lock();
        try {
            List<androidx.room.e> v0 = j20.v0(this.f.values());
            reentrantLock.unlock();
            for (androidx.room.e eVar : v0) {
                if (!eVar.a().b()) {
                    eVar.d(set);
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void u() {
        this.e.r(this.i, this.j);
    }

    public void v() {
        this.e.r(this.i, this.j);
    }

    public void w(b bVar) {
        k61.e(bVar, "observer");
        if (x(bVar)) {
            ng2.a(new d(null));
        }
    }

    public final void y(s9 s9Var) {
        k61.e(s9Var, "autoCloser");
        this.h = s9Var;
        s9Var.m(new e(this));
    }

    public final void z() {
        androidx.room.d dVar = this.m;
        if (dVar != null) {
            dVar.l();
        }
    }
}
