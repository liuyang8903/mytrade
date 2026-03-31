package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.util.Log;
import defpackage.hw2;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class sf2 {
    public static final c m = new c(null);
    private w90 a;
    private f90 b;
    private Executor c;
    private Executor d;
    private of2 e;
    private androidx.room.c f;
    private boolean h;
    private s9 i;
    private final m10 g = new m10(new g(this));
    private final ThreadLocal j = new ThreadLocal();
    private final Map k = new LinkedHashMap();
    private boolean l = true;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a {
        private boolean A;
        private final w81 a;
        private final Context b;
        private final String c;
        private final lv0 d;
        private final List e;
        private final List f;
        private Executor g;
        private Executor h;
        private hw2.c i;
        private boolean j;
        private d k;
        private Intent l;
        private long m;
        private TimeUnit n;
        private final e o;
        private Set p;
        private final Set q;
        private final List r;
        private boolean s;
        private boolean t;
        private boolean u;
        private String v;
        private File w;
        private Callable x;
        private xg2 y;
        private f90 z;

        public a(Context context, Class cls, String str) {
            k61.e(context, "context");
            k61.e(cls, "klass");
            this.e = new ArrayList();
            this.f = new ArrayList();
            this.k = d.m;
            this.m = -1L;
            this.o = new e();
            this.p = new LinkedHashSet();
            this.q = new LinkedHashSet();
            this.r = new ArrayList();
            this.s = true;
            this.A = true;
            this.a = t81.c(cls);
            this.b = context;
            this.c = str;
            this.d = null;
        }

        public a a(b bVar) {
            k61.e(bVar, "callback");
            this.e.add(bVar);
            return this;
        }

        public a b(pl1... pl1VarArr) {
            k61.e(pl1VarArr, "migrations");
            for (pl1 pl1Var : pl1VarArr) {
                this.q.add(Integer.valueOf(pl1Var.a));
                this.q.add(Integer.valueOf(pl1Var.b));
            }
            this.o.b((pl1[]) Arrays.copyOf(pl1VarArr, pl1VarArr.length));
            return this;
        }

        public a c() {
            this.j = true;
            return this;
        }

        public sf2 d() {
            hw2.c cVar;
            hw2.c cVar2;
            sf2 sf2Var;
            Executor executor = this.g;
            if (executor == null && this.h == null) {
                Executor f = r7.f();
                this.h = f;
                this.g = f;
            } else if (executor != null && this.h == null) {
                this.h = executor;
            } else if (executor == null) {
                this.g = this.h;
            }
            tf2.b(this.q, this.p);
            xg2 xg2Var = this.y;
            if (xg2Var == null && this.i == null) {
                cVar = new ev0();
            } else if (xg2Var == null) {
                cVar = this.i;
            } else {
                if (this.i != null) {
                    throw new IllegalArgumentException("A RoomDatabase cannot be configured with both a SQLiteDriver and a SupportOpenHelper.Factory.");
                }
                cVar = null;
            }
            boolean z = this.m > 0;
            boolean z2 = (this.v == null && this.w == null && this.x == null) ? false : true;
            if (cVar != null) {
                if (z) {
                    if (this.c == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j = this.m;
                    TimeUnit timeUnit = this.n;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    cVar = new ba(cVar, new s9(j, timeUnit, null, 4, null));
                }
                if (z2) {
                    if (this.c == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    String str = this.v;
                    int i = str == null ? 0 : 1;
                    File file = this.w;
                    int i2 = file == null ? 0 : 1;
                    Callable callable = this.x;
                    if (i + i2 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    cVar = new j42(str, file, callable, cVar);
                }
                cVar2 = cVar;
            } else {
                cVar2 = null;
            }
            if (cVar2 == null) {
                if (z) {
                    throw new IllegalArgumentException("Auto Closing Database is not supported when an SQLiteDriver is configured.");
                }
                if (z2) {
                    throw new IllegalArgumentException("Pre-Package Database is not supported when an SQLiteDriver is configured.");
                }
            }
            Context context = this.b;
            String str2 = this.c;
            e eVar = this.o;
            List list = this.e;
            boolean z3 = this.j;
            d e = this.k.e(context);
            Executor executor2 = this.g;
            if (executor2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor3 = this.h;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            zb0 zb0Var = new zb0(context, str2, cVar2, eVar, list, z3, e, executor2, executor3, this.l, this.s, this.t, this.p, this.v, this.w, this.x, null, this.f, this.r, this.u, this.y, this.z);
            zb0Var.f(this.A);
            lv0 lv0Var = this.d;
            if (lv0Var == null || (sf2Var = (sf2) lv0Var.invoke()) == null) {
                sf2Var = (sf2) x81.b(t81.a(this.a), null, 2, null);
            }
            sf2Var.G(zb0Var);
            return sf2Var;
        }

        public final a e(boolean z) {
            this.s = false;
            this.t = true;
            this.u = z;
            return this;
        }

        public a f(hw2.c cVar) {
            this.i = cVar;
            return this;
        }

        public a g(Executor executor) {
            k61.e(executor, "executor");
            if (this.z != null) {
                throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
            }
            this.g = executor;
            return this;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class b {
        public void a(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            if (vg2Var instanceof cw2) {
                b(((cw2) vg2Var).b());
            }
        }

        public void b(fw2 fw2Var) {
            k61.e(fw2Var, "db");
        }

        public void c(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            if (vg2Var instanceof cw2) {
                d(((cw2) vg2Var).b());
            }
        }

        public void d(fw2 fw2Var) {
            k61.e(fw2Var, "db");
        }

        public void e(vg2 vg2Var) {
            k61.e(vg2Var, "connection");
            if (vg2Var instanceof cw2) {
                f(((cw2) vg2Var).b());
            }
        }

        public void f(fw2 fw2Var) {
            k61.e(fw2Var, "db");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c {
        public /* synthetic */ c(qc0 qc0Var) {
            this();
        }

        private c() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d {
        public static final d m = new d("AUTOMATIC", 0);
        public static final d n = new d("TRUNCATE", 1);
        public static final d o = new d("WRITE_AHEAD_LOGGING", 2);
        private static final /* synthetic */ d[] p;
        private static final /* synthetic */ ll0 q;

        static {
            d[] d = d();
            p = d;
            q = ml0.a(d);
        }

        private d(String str, int i) {
        }

        private static final /* synthetic */ d[] d() {
            return new d[]{m, n, o};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) p.clone();
        }

        public final d e(Context context) {
            k61.e(context, "context");
            if (this != m) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || activityManager.isLowRamDevice()) ? n : o;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class e {
        private final Map a = new LinkedHashMap();

        public final void a(pl1 pl1Var) {
            k61.e(pl1Var, "migration");
            int i = pl1Var.a;
            int i2 = pl1Var.b;
            Map map = this.a;
            Integer valueOf = Integer.valueOf(i);
            Object obj = map.get(valueOf);
            if (obj == null) {
                obj = new TreeMap();
                map.put(valueOf, obj);
            }
            TreeMap treeMap = (TreeMap) obj;
            if (treeMap.containsKey(Integer.valueOf(i2))) {
                Log.w("ROOM", "Overriding migration " + treeMap.get(Integer.valueOf(i2)) + " with " + pl1Var);
            }
            treeMap.put(Integer.valueOf(i2), pl1Var);
        }

        public void b(pl1... pl1VarArr) {
            k61.e(pl1VarArr, "migrations");
            for (pl1 pl1Var : pl1VarArr) {
                a(pl1Var);
            }
        }

        public final boolean c(int i, int i2) {
            return ql1.a(this, i, i2);
        }

        public Map d() {
            return this.a;
        }

        public final i12 e(int i) {
            TreeMap treeMap = (TreeMap) this.a.get(Integer.valueOf(i));
            if (treeMap == null) {
                return null;
            }
            return f53.a(treeMap, treeMap.descendingKeySet());
        }

        public final i12 f(int i) {
            TreeMap treeMap = (TreeMap) this.a.get(Integer.valueOf(i));
            if (treeMap == null) {
                return null;
            }
            return f53.a(treeMap, treeMap.keySet());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class f {
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* synthetic */ class g extends ow0 implements lv0 {
        g(Object obj) {
            super(0, obj, sf2.class, "onClosed", "onClosed()V", 0);
        }

        @Override // defpackage.lv0
        public /* bridge */ /* synthetic */ Object invoke() {
            k();
            return b83.a;
        }

        public final void k() {
            ((sf2) this.n).M();
        }
    }

    private final void H() {
        f();
        fw2 O = v().O();
        if (!O.a0()) {
            u().B();
        }
        if (O.e0()) {
            O.L();
        } else {
            O.i();
        }
    }

    private final void I() {
        v().O().P();
        if (F()) {
            return;
        }
        u().v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M() {
        w90 w90Var = this.a;
        of2 of2Var = null;
        if (w90Var == null) {
            k61.r("coroutineScope");
            w90Var = null;
        }
        x90.c(w90Var, null, 1, null);
        u().z();
        of2 of2Var2 = this.e;
        if (of2Var2 == null) {
            k61.r("connectionManager");
        } else {
            of2Var = of2Var2;
        }
        of2Var.F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 i(sf2 sf2Var, fw2 fw2Var) {
        k61.e(fw2Var, "it");
        sf2Var.H();
        return b83.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hw2 k(sf2 sf2Var, zb0 zb0Var) {
        k61.e(zb0Var, "config");
        return sf2Var.o(zb0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 q(sf2 sf2Var, fw2 fw2Var) {
        k61.e(fw2Var, "it");
        sf2Var.I();
        return b83.a;
    }

    public final Map A() {
        return z();
    }

    protected Map B() {
        return lh1.h();
    }

    public final f90 C() {
        f90 f90Var = this.b;
        if (f90Var != null) {
            return f90Var;
        }
        k61.r("transactionContext");
        return null;
    }

    public final boolean D() {
        return this.l;
    }

    public final boolean E() {
        of2 of2Var = this.e;
        if (of2Var == null) {
            k61.r("connectionManager");
            of2Var = null;
        }
        return of2Var.G() != null;
    }

    public boolean F() {
        return L() && v().O().a0();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0160 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010d A[LOOP:0: B:45:0x010d->B:49:0x0116, LOOP_START, PHI: r0
      0x010d: PHI (r0v29 hw2) = (r0v28 hw2), (r0v31 hw2) binds: [B:26:0x0109, B:49:0x0116] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void G(defpackage.zb0 r8) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf2.G(zb0):void");
    }

    protected final void J(vg2 vg2Var) {
        k61.e(vg2Var, "connection");
        u().o(vg2Var);
    }

    public final boolean K() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public final boolean L() {
        of2 of2Var = this.e;
        if (of2Var == null) {
            k61.r("connectionManager");
            of2Var = null;
        }
        return of2Var.J();
    }

    public Object N(Callable callable) {
        k61.e(callable, "body");
        h();
        try {
            Object call = callable.call();
            P();
            return call;
        } finally {
            p();
        }
    }

    public void O(Runnable runnable) {
        k61.e(runnable, "body");
        h();
        try {
            runnable.run();
            P();
        } finally {
            p();
        }
    }

    public void P() {
        v().O().J();
    }

    public final Object Q(boolean z, bw0 bw0Var, s80 s80Var) {
        of2 of2Var = this.e;
        if (of2Var == null) {
            k61.r("connectionManager");
            of2Var = null;
        }
        return of2Var.K(z, bw0Var, s80Var);
    }

    public final void e(w81 w81Var, Object obj) {
        k61.e(w81Var, "kclass");
        k61.e(obj, "converter");
        this.k.put(w81Var, obj);
    }

    public void f() {
        if (!this.h && K()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void g() {
        if (E() && !F() && this.j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void h() {
        f();
        s9 s9Var = this.i;
        if (s9Var == null) {
            H();
        } else {
            s9Var.h(new nv0() { // from class: qf2
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    b83 i;
                    i = sf2.i(sf2.this, (fw2) obj);
                    return i;
                }
            });
        }
    }

    public List j(Map map) {
        k61.e(map, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(lh1.e(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(t81.a((w81) entry.getKey()), entry.getValue());
        }
        return r(linkedHashMap);
    }

    public final of2 l(zb0 zb0Var) {
        wf2 wf2Var;
        k61.e(zb0Var, "configuration");
        try {
            xf2 n = n();
            k61.c(n, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            wf2Var = (wf2) n;
        } catch (fw1 unused) {
            wf2Var = null;
        }
        return wf2Var == null ? new of2(zb0Var, new nv0() { // from class: rf2
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                hw2 k;
                k = sf2.k(sf2.this, (zb0) obj);
                return k;
            }
        }) : new of2(zb0Var, wf2Var);
    }

    protected abstract androidx.room.c m();

    protected xf2 n() {
        throw new fw1(null, 1, null);
    }

    protected hw2 o(zb0 zb0Var) {
        k61.e(zb0Var, "config");
        throw new fw1(null, 1, null);
    }

    public void p() {
        s9 s9Var = this.i;
        if (s9Var == null) {
            I();
        } else {
            s9Var.h(new nv0() { // from class: pf2
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    b83 q;
                    q = sf2.q(sf2.this, (fw2) obj);
                    return q;
                }
            });
        }
    }

    public List r(Map map) {
        k61.e(map, "autoMigrationSpecs");
        return j20.j();
    }

    public final m10 s() {
        return this.g;
    }

    public final w90 t() {
        w90 w90Var = this.a;
        if (w90Var != null) {
            return w90Var;
        }
        k61.r("coroutineScope");
        return null;
    }

    public androidx.room.c u() {
        androidx.room.c cVar = this.f;
        if (cVar != null) {
            return cVar;
        }
        k61.r("internalTracker");
        return null;
    }

    public hw2 v() {
        of2 of2Var = this.e;
        if (of2Var == null) {
            k61.r("connectionManager");
            of2Var = null;
        }
        hw2 G = of2Var.G();
        if (G != null) {
            return G;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    public final f90 w() {
        w90 w90Var = this.a;
        if (w90Var == null) {
            k61.r("coroutineScope");
            w90Var = null;
        }
        return w90Var.E();
    }

    public Set x() {
        Set y = y();
        ArrayList arrayList = new ArrayList(j20.t(y, 10));
        Iterator it = y.iterator();
        while (it.hasNext()) {
            arrayList.add(t81.c((Class) it.next()));
        }
        return j20.A0(arrayList);
    }

    public Set y() {
        return uo2.d();
    }

    protected Map z() {
        Set<Map.Entry> entrySet = B().entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(jc2.a(lh1.e(j20.t(entrySet, 10)), 16));
        for (Map.Entry entry : entrySet) {
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            w81 c2 = t81.c(cls);
            ArrayList arrayList = new ArrayList(j20.t(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(t81.c((Class) it.next()));
            }
            i12 a2 = f53.a(c2, arrayList);
            linkedHashMap.put(a2.c(), a2.d());
        }
        return linkedHashMap;
    }
}
