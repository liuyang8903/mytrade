package defpackage;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.j40;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class j40 implements t30, a40 {
    private static final oy1 i = new oy1() { // from class: f40
        @Override // defpackage.oy1
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };
    private final Map a;
    private final Map b;
    private final Map c;
    private final List d;
    private Set e;
    private final ij0 f;
    private final AtomicReference g;
    private final e40 h;

    public static /* synthetic */ Object h(j40 j40Var, n30 n30Var) {
        j40Var.getClass();
        return n30Var.h().a(new z42(n30Var, j40Var));
    }

    public static b k(Executor executor) {
        return new b(executor);
    }

    private void l(List list) {
        int i2;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((oy1) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.h.a(componentRegistrar));
                        it.remove();
                    }
                } catch (a21 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = list.iterator();
            while (true) {
                i2 = 0;
                if (!it2.hasNext()) {
                    break;
                }
                Object[] array = ((n30) it2.next()).j().toArray();
                int length = array.length;
                while (true) {
                    if (i2 < length) {
                        Object obj = array[i2];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.e.contains(obj.toString())) {
                                it2.remove();
                                break;
                            }
                            this.e.add(obj.toString());
                        }
                        i2++;
                    }
                }
            }
            if (this.a.isEmpty()) {
                q90.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.a.keySet());
                arrayList2.addAll(list);
                q90.a(arrayList2);
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                final n30 n30Var = (n30) it3.next();
                this.a.put(n30Var, new u51(new oy1() { // from class: g40
                    @Override // defpackage.oy1
                    public final Object get() {
                        return j40.h(j40.this, n30Var);
                    }
                }));
            }
            arrayList.addAll(r(list));
            arrayList.addAll(s());
            q();
        }
        int size = arrayList.size();
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ((Runnable) obj2).run();
        }
        p();
    }

    private void m(Map map, boolean z) {
        for (Map.Entry entry : map.entrySet()) {
            n30 n30Var = (n30) entry.getKey();
            oy1 oy1Var = (oy1) entry.getValue();
            if (n30Var.n() || (n30Var.o() && z)) {
                oy1Var.get();
            }
        }
        this.f.d();
    }

    private static List o(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private void p() {
        Boolean bool = (Boolean) this.g.get();
        if (bool != null) {
            m(this.a, bool.booleanValue());
        }
    }

    private void q() {
        for (n30 n30Var : this.a.keySet()) {
            for (mc0 mc0Var : n30Var.g()) {
                if (mc0Var.f() && !this.c.containsKey(mc0Var.b())) {
                    this.c.put(mc0Var.b(), z51.b(Collections.EMPTY_SET));
                } else if (this.b.containsKey(mc0Var.b())) {
                    continue;
                } else {
                    if (mc0Var.e()) {
                        throw new hg1(String.format("Unsatisfied dependency for component %s: %s", n30Var, mc0Var.b()));
                    }
                    if (!mc0Var.f()) {
                        this.b.put(mc0Var.b(), zr1.c());
                    }
                }
            }
        }
    }

    private List r(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n30 n30Var = (n30) it.next();
            if (n30Var.p()) {
                final oy1 oy1Var = (oy1) this.a.get(n30Var);
                for (sz1 sz1Var : n30Var.j()) {
                    if (this.b.containsKey(sz1Var)) {
                        final zr1 zr1Var = (zr1) ((oy1) this.b.get(sz1Var));
                        arrayList.add(new Runnable() { // from class: h40
                            @Override // java.lang.Runnable
                            public final void run() {
                                zr1.this.d(oy1Var);
                            }
                        });
                    } else {
                        this.b.put(sz1Var, oy1Var);
                    }
                }
            }
        }
        return arrayList;
    }

    private List s() {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.a.entrySet()) {
            n30 n30Var = (n30) entry.getKey();
            if (!n30Var.p()) {
                oy1 oy1Var = (oy1) entry.getValue();
                for (sz1 sz1Var : n30Var.j()) {
                    if (!hashMap.containsKey(sz1Var)) {
                        hashMap.put(sz1Var, new HashSet());
                    }
                    ((Set) hashMap.get(sz1Var)).add(oy1Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (this.c.containsKey(entry2.getKey())) {
                final z51 z51Var = (z51) this.c.get(entry2.getKey());
                for (final oy1 oy1Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: i40
                        @Override // java.lang.Runnable
                        public final void run() {
                            z51.this.a(oy1Var2);
                        }
                    });
                }
            } else {
                this.c.put((sz1) entry2.getKey(), z51.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // defpackage.t30
    public /* synthetic */ Object a(Class cls) {
        return s30.b(this, cls);
    }

    @Override // defpackage.t30
    public /* synthetic */ Set b(sz1 sz1Var) {
        return s30.d(this, sz1Var);
    }

    @Override // defpackage.t30
    public /* synthetic */ oy1 c(Class cls) {
        return s30.c(this, cls);
    }

    @Override // defpackage.t30
    public synchronized oy1 d(sz1 sz1Var) {
        z51 z51Var = (z51) this.c.get(sz1Var);
        if (z51Var != null) {
            return z51Var;
        }
        return i;
    }

    @Override // defpackage.t30
    public /* synthetic */ Set e(Class cls) {
        return s30.e(this, cls);
    }

    @Override // defpackage.t30
    public synchronized oy1 f(sz1 sz1Var) {
        lw1.c(sz1Var, "Null interface requested.");
        return (oy1) this.b.get(sz1Var);
    }

    @Override // defpackage.t30
    public /* synthetic */ Object g(sz1 sz1Var) {
        return s30.a(this, sz1Var);
    }

    public void n(boolean z) {
        HashMap hashMap;
        if (b9.a(this.g, null, Boolean.valueOf(z))) {
            synchronized (this) {
                hashMap = new HashMap(this.a);
            }
            m(hashMap, z);
        }
    }

    private j40(Executor executor, Iterable iterable, Collection collection, e40 e40Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.e = new HashSet();
        this.g = new AtomicReference();
        ij0 ij0Var = new ij0(executor);
        this.f = ij0Var;
        this.h = e40Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(n30.q(ij0Var, ij0.class, rj2.class, vy1.class));
        arrayList.add(n30.q(this, a40.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            n30 n30Var = (n30) it.next();
            if (n30Var != null) {
                arrayList.add(n30Var);
            }
        }
        this.d = o(iterable);
        l(arrayList);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        private final Executor a;
        private final List b = new ArrayList();
        private final List c = new ArrayList();
        private e40 d = e40.a;

        b(Executor executor) {
            this.a = executor;
        }

        public b b(n30 n30Var) {
            this.c.add(n30Var);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.b.add(new oy1() { // from class: k40
                @Override // defpackage.oy1
                public final Object get() {
                    return j40.b.a(ComponentRegistrar.this);
                }
            });
            return this;
        }

        public b d(Collection collection) {
            this.b.addAll(collection);
            return this;
        }

        public j40 e() {
            return new j40(this.a, this.b, this.c, this.d);
        }

        public b f(e40 e40Var) {
            this.d = e40Var;
            return this;
        }

        public static /* synthetic */ ComponentRegistrar a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
