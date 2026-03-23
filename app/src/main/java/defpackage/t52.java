package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import defpackage.ik2;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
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
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class t52 {
    public static final c o = new c(null);
    protected volatile hk2 a;
    private Executor b;
    private Executor c;
    private ik2 d;
    private boolean f;
    private boolean g;
    protected List h;
    private v9 k;
    private final Map m;
    private final Map n;
    private final androidx.room.d e = g();
    private Map i = new LinkedHashMap();
    private final ReentrantReadWriteLock j = new ReentrantReadWriteLock();
    private final ThreadLocal l = new ThreadLocal();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a {
        private final Context a;
        private final Class b;
        private final String c;
        private final List d;
        private final List e;
        private List f;
        private Executor g;
        private Executor h;
        private ik2.c i;
        private boolean j;
        private d k;
        private Intent l;
        private boolean m;
        private boolean n;
        private long o;
        private TimeUnit p;
        private final e q;
        private Set r;
        private Set s;
        private String t;
        private File u;
        private Callable v;

        public a(Context context, Class cls, String str) {
            v11.e(context, "context");
            v11.e(cls, "klass");
            this.a = context;
            this.b = cls;
            this.c = str;
            this.d = new ArrayList();
            this.e = new ArrayList();
            this.f = new ArrayList();
            this.k = d.AUTOMATIC;
            this.m = true;
            this.o = -1L;
            this.q = new e();
            this.r = new LinkedHashSet();
        }

        public a a(b bVar) {
            v11.e(bVar, "callback");
            this.d.add(bVar);
            return this;
        }

        public a b(rf1... rf1VarArr) {
            v11.e(rf1VarArr, "migrations");
            if (this.s == null) {
                this.s = new HashSet();
            }
            for (rf1 rf1Var : rf1VarArr) {
                Set set = this.s;
                v11.b(set);
                set.add(Integer.valueOf(rf1Var.a));
                Set set2 = this.s;
                v11.b(set2);
                set2.add(Integer.valueOf(rf1Var.b));
            }
            this.q.b((rf1[]) Arrays.copyOf(rf1VarArr, rf1VarArr.length));
            return this;
        }

        public a c() {
            this.j = true;
            return this;
        }

        public t52 d() {
            Executor executor = this.g;
            if (executor == null && this.h == null) {
                Executor f = u7.f();
                this.h = f;
                this.g = f;
            } else if (executor != null && this.h == null) {
                this.h = executor;
            } else if (executor == null) {
                this.g = this.h;
            }
            Set set = this.s;
            if (set != null) {
                v11.b(set);
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    int intValue = ((Number) it.next()).intValue();
                    if (this.r.contains(Integer.valueOf(intValue))) {
                        throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + intValue).toString());
                    }
                }
            }
            ik2.c cVar = this.i;
            if (cVar == null) {
                cVar = new cr0();
            }
            if (cVar != null) {
                if (this.o > 0) {
                    if (this.c == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j = this.o;
                    TimeUnit timeUnit = this.p;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    Executor executor2 = this.g;
                    if (executor2 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    cVar = new x9(cVar, new v9(j, timeUnit, executor2));
                }
                String str = this.t;
                if (str != null || this.u != null || this.v != null) {
                    if (this.c == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    int i = str == null ? 0 : 1;
                    File file = this.u;
                    int i2 = file == null ? 0 : 1;
                    Callable callable = this.v;
                    if (i + i2 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    cVar = new o62(str, file, callable, cVar);
                }
            } else {
                cVar = null;
            }
            ik2.c cVar2 = cVar;
            if (cVar2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Context context = this.a;
            String str2 = this.c;
            e eVar = this.q;
            List list = this.d;
            boolean z = this.j;
            d c = this.k.c(context);
            Executor executor3 = this.g;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor4 = this.h;
            if (executor4 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            ba0 ba0Var = new ba0(context, str2, cVar2, eVar, list, z, c, executor3, executor4, this.l, this.m, this.n, this.r, this.t, this.u, this.v, null, this.e, this.f);
            t52 t52Var = (t52) s52.b(this.b, "_Impl");
            t52Var.t(ba0Var);
            return t52Var;
        }

        public a e() {
            this.m = false;
            this.n = true;
            return this;
        }

        public a f(ik2.c cVar) {
            this.i = cVar;
            return this;
        }

        public a g(Executor executor) {
            v11.e(executor, "executor");
            this.g = executor;
            return this;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class b {
        public void a(hk2 hk2Var) {
            v11.e(hk2Var, "db");
        }

        public void b(hk2 hk2Var) {
            v11.e(hk2Var, "db");
        }

        public void c(hk2 hk2Var) {
            v11.e(hk2Var, "db");
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c {
        public /* synthetic */ c(sa0 sa0Var) {
            this();
        }

        private c() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum d {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private final boolean b(ActivityManager activityManager) {
            return dk2.b(activityManager);
        }

        public final d c(Context context) {
            v11.e(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || b(activityManager)) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class e {
        private final Map a = new LinkedHashMap();

        private final void a(rf1 rf1Var) {
            int i = rf1Var.a;
            int i2 = rf1Var.b;
            Map map = this.a;
            Integer valueOf = Integer.valueOf(i);
            Object obj = map.get(valueOf);
            if (obj == null) {
                obj = new TreeMap();
                map.put(valueOf, obj);
            }
            TreeMap treeMap = (TreeMap) obj;
            if (treeMap.containsKey(Integer.valueOf(i2))) {
                Log.w("ROOM", "Overriding migration " + treeMap.get(Integer.valueOf(i2)) + " with " + rf1Var);
            }
            treeMap.put(Integer.valueOf(i2), rf1Var);
        }

        private final List e(List list, boolean z, int i, int i2) {
            boolean z2;
            do {
                if (z) {
                    if (i >= i2) {
                        return list;
                    }
                } else if (i <= i2) {
                    return list;
                }
                TreeMap treeMap = (TreeMap) this.a.get(Integer.valueOf(i));
                if (treeMap == null) {
                    return null;
                }
                for (Integer num : z ? treeMap.descendingKeySet() : treeMap.keySet()) {
                    if (z) {
                        int i3 = i + 1;
                        v11.d(num, "targetVersion");
                        int intValue = num.intValue();
                        if (i3 <= intValue && intValue <= i2) {
                            Object obj = treeMap.get(num);
                            v11.b(obj);
                            list.add(obj);
                            i = num.intValue();
                            z2 = true;
                            break;
                        }
                    } else {
                        v11.d(num, "targetVersion");
                        int intValue2 = num.intValue();
                        if (i2 <= intValue2 && intValue2 < i) {
                            Object obj2 = treeMap.get(num);
                            v11.b(obj2);
                            list.add(obj2);
                            i = num.intValue();
                            z2 = true;
                            break;
                            break;
                        }
                    }
                }
                z2 = false;
            } while (z2);
            return null;
        }

        public void b(rf1... rf1VarArr) {
            v11.e(rf1VarArr, "migrations");
            for (rf1 rf1Var : rf1VarArr) {
                a(rf1Var);
            }
        }

        public final boolean c(int i, int i2) {
            Map f = f();
            if (!f.containsKey(Integer.valueOf(i))) {
                return false;
            }
            Map map = (Map) f.get(Integer.valueOf(i));
            if (map == null) {
                map = dc1.h();
            }
            return map.containsKey(Integer.valueOf(i2));
        }

        public List d(int i, int i2) {
            if (i == i2) {
                return j10.h();
            }
            return e(new ArrayList(), i2 > i, i, i2);
        }

        public Map f() {
            return this.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class f {
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class g extends z41 implements lr0 {
        g() {
            super(1);
        }

        @Override // defpackage.lr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object g(hk2 hk2Var) {
            v11.e(hk2Var, "it");
            t52.this.u();
            return null;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class h extends z41 implements lr0 {
        h() {
            super(1);
        }

        @Override // defpackage.lr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object g(hk2 hk2Var) {
            v11.e(hk2Var, "it");
            t52.this.v();
            return null;
        }
    }

    public t52() {
        Map synchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        v11.d(synchronizedMap, "synchronizedMap(mutableMapOf())");
        this.m = synchronizedMap;
        this.n = new LinkedHashMap();
    }

    public static /* synthetic */ Cursor A(t52 t52Var, kk2 kk2Var, CancellationSignal cancellationSignal, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i & 2) != 0) {
            cancellationSignal = null;
        }
        return t52Var.z(kk2Var, cancellationSignal);
    }

    private final Object E(Class cls, ik2 ik2Var) {
        if (cls.isInstance(ik2Var)) {
            return ik2Var;
        }
        if (ik2Var instanceof ic0) {
            return E(cls, ((ic0) ik2Var).a());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        c();
        hk2 H = n().H();
        m().u(H);
        if (H.Y()) {
            H.E();
        } else {
            H.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v() {
        n().H().K();
        if (s()) {
            return;
        }
        m().m();
    }

    public Object B(Callable callable) {
        v11.e(callable, "body");
        e();
        try {
            Object call = callable.call();
            D();
            return call;
        } finally {
            i();
        }
    }

    public void C(Runnable runnable) {
        v11.e(runnable, "body");
        e();
        try {
            runnable.run();
            D();
        } finally {
            i();
        }
    }

    public void D() {
        n().H().B();
    }

    public void c() {
        if (!this.f && x()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void d() {
        if (!s() && this.l.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void e() {
        c();
        v9 v9Var = this.k;
        if (v9Var == null) {
            u();
        } else {
            v9Var.g(new g());
        }
    }

    public lk2 f(String str) {
        v11.e(str, "sql");
        c();
        d();
        return n().H().u(str);
    }

    protected abstract androidx.room.d g();

    protected abstract ik2 h(ba0 ba0Var);

    public void i() {
        v9 v9Var = this.k;
        if (v9Var == null) {
            v();
        } else {
            v9Var.g(new h());
        }
    }

    public List j(Map map) {
        v11.e(map, "autoMigrationSpecs");
        return j10.h();
    }

    public final Map k() {
        return this.m;
    }

    public final Lock l() {
        ReentrantReadWriteLock.ReadLock readLock = this.j.readLock();
        v11.d(readLock, "readWriteLock.readLock()");
        return readLock;
    }

    public androidx.room.d m() {
        return this.e;
    }

    public ik2 n() {
        ik2 ik2Var = this.d;
        if (ik2Var != null) {
            return ik2Var;
        }
        v11.r("internalOpenHelper");
        return null;
    }

    public Executor o() {
        Executor executor = this.b;
        if (executor != null) {
            return executor;
        }
        v11.r("internalQueryExecutor");
        return null;
    }

    public Set p() {
        return sd2.d();
    }

    protected Map q() {
        return dc1.h();
    }

    public Executor r() {
        Executor executor = this.c;
        if (executor != null) {
            return executor;
        }
        v11.r("internalTransactionExecutor");
        return null;
    }

    public boolean s() {
        return n().H().U();
    }

    public void t(ba0 ba0Var) {
        v11.e(ba0Var, "configuration");
        this.d = h(ba0Var);
        Set p = p();
        BitSet bitSet = new BitSet();
        Iterator it = p.iterator();
        while (true) {
            int i = -1;
            if (it.hasNext()) {
                Class cls = (Class) it.next();
                int size = ba0Var.r.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i2 = size - 1;
                        if (cls.isAssignableFrom(ba0Var.r.get(size).getClass())) {
                            bitSet.set(size);
                            i = size;
                            break;
                        } else if (i2 < 0) {
                            break;
                        } else {
                            size = i2;
                        }
                    }
                }
                if (i < 0) {
                    throw new IllegalArgumentException(("A required auto migration spec (" + cls.getCanonicalName() + ") is missing in the database configuration.").toString());
                }
                this.i.put(cls, ba0Var.r.get(i));
            } else {
                int size2 = ba0Var.r.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i3 = size2 - 1;
                        if (!bitSet.get(size2)) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i3 < 0) {
                            break;
                        } else {
                            size2 = i3;
                        }
                    }
                }
                Iterator it2 = j(this.i).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    rf1 rf1Var = (rf1) it2.next();
                    if (!ba0Var.d.c(rf1Var.a, rf1Var.b)) {
                        ba0Var.d.b(rf1Var);
                    }
                }
                n62 n62Var = (n62) E(n62.class, n());
                if (n62Var != null) {
                    n62Var.d(ba0Var);
                }
                w9 w9Var = (w9) E(w9.class, n());
                if (w9Var != null) {
                    this.k = w9Var.n;
                    m().p(w9Var.n);
                }
                boolean z = ba0Var.g == d.WRITE_AHEAD_LOGGING;
                n().setWriteAheadLoggingEnabled(z);
                this.h = ba0Var.e;
                this.b = ba0Var.h;
                this.c = new mr2(ba0Var.i);
                this.f = ba0Var.f;
                this.g = z;
                if (ba0Var.j != null) {
                    if (ba0Var.b == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    m().q(ba0Var.a, ba0Var.b, ba0Var.j);
                }
                Map q = q();
                BitSet bitSet2 = new BitSet();
                for (Map.Entry entry : q.entrySet()) {
                    Class cls2 = (Class) entry.getKey();
                    for (Class cls3 : (List) entry.getValue()) {
                        int size3 = ba0Var.q.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                int i4 = size3 - 1;
                                if (cls3.isAssignableFrom(ba0Var.q.get(size3).getClass())) {
                                    bitSet2.set(size3);
                                    break;
                                } else if (i4 < 0) {
                                    break;
                                } else {
                                    size3 = i4;
                                }
                            }
                        }
                        size3 = -1;
                        if (size3 < 0) {
                            throw new IllegalArgumentException(("A required type converter (" + cls3 + ") for " + cls2.getCanonicalName() + " is missing in the database configuration.").toString());
                        }
                        this.n.put(cls3, ba0Var.q.get(size3));
                    }
                }
                int size4 = ba0Var.q.size() - 1;
                if (size4 < 0) {
                    return;
                }
                while (true) {
                    int i5 = size4 - 1;
                    if (!bitSet2.get(size4)) {
                        throw new IllegalArgumentException("Unexpected type converter " + ba0Var.q.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                    }
                    if (i5 < 0) {
                        return;
                    } else {
                        size4 = i5;
                    }
                }
            }
        }
    }

    protected void w(hk2 hk2Var) {
        v11.e(hk2Var, "db");
        m().j(hk2Var);
    }

    public final boolean x() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public final boolean y() {
        hk2 hk2Var = this.a;
        return hk2Var != null && hk2Var.isOpen();
    }

    public Cursor z(kk2 kk2Var, CancellationSignal cancellationSignal) {
        v11.e(kk2Var, "query");
        c();
        d();
        return cancellationSignal != null ? n().H().C(kk2Var, cancellationSignal) : n().H().i(kk2Var);
    }
}
