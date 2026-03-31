package defpackage;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.h50;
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

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class h50 implements r40, y40 {
    private static final z72 i = new z72() { // from class: d50
        @Override // defpackage.z72
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };
    private final Map a;
    private final Map b;
    private final Map c;
    private final List d;
    private Set e;
    private final vl0 f;
    private final AtomicReference g;
    private final c50 h;

    public static /* synthetic */ Object h(h50 h50Var, l40 l40Var) {
        h50Var.getClass();
        return l40Var.h().a(new te2(l40Var, h50Var));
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
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((z72) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.h.a(componentRegistrar));
                        it.remove();
                    }
                } catch (q61 e) {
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
                Object[] array = ((l40) it2.next()).j().toArray();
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
                db0.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.a.keySet());
                arrayList2.addAll(list);
                db0.a(arrayList2);
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                final l40 l40Var = (l40) it3.next();
                this.a.put(l40Var, new sa1(new z72() { // from class: e50
                    @Override // defpackage.z72
                    public final Object get() {
                        return h50.h(h50.this, l40Var);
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
            l40 l40Var = (l40) entry.getKey();
            z72 z72Var = (z72) entry.getValue();
            if (l40Var.n() || (l40Var.o() && z)) {
                z72Var.get();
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
        for (l40 l40Var : this.a.keySet()) {
            for (ie0 ie0Var : l40Var.g()) {
                if (ie0Var.f() && !this.c.containsKey(ie0Var.b())) {
                    this.c.put(ie0Var.b(), ya1.b(Collections.EMPTY_SET));
                } else if (this.b.containsKey(ie0Var.b())) {
                    continue;
                } else {
                    if (ie0Var.e()) {
                        throw new gm1(String.format("Unsatisfied dependency for component %s: %s", l40Var, ie0Var.b()));
                    }
                    if (!ie0Var.f()) {
                        this.b.put(ie0Var.b(), zz1.c());
                    }
                }
            }
        }
    }

    private List r(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            l40 l40Var = (l40) it.next();
            if (l40Var.p()) {
                final z72 z72Var = (z72) this.a.get(l40Var);
                for (c92 c92Var : l40Var.j()) {
                    if (this.b.containsKey(c92Var)) {
                        final zz1 zz1Var = (zz1) ((z72) this.b.get(c92Var));
                        arrayList.add(new Runnable() { // from class: f50
                            @Override // java.lang.Runnable
                            public final void run() {
                                zz1.this.d(z72Var);
                            }
                        });
                    } else {
                        this.b.put(c92Var, z72Var);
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
            l40 l40Var = (l40) entry.getKey();
            if (!l40Var.p()) {
                z72 z72Var = (z72) entry.getValue();
                for (c92 c92Var : l40Var.j()) {
                    if (!hashMap.containsKey(c92Var)) {
                        hashMap.put(c92Var, new HashSet());
                    }
                    ((Set) hashMap.get(c92Var)).add(z72Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (this.c.containsKey(entry2.getKey())) {
                final ya1 ya1Var = (ya1) this.c.get(entry2.getKey());
                for (final z72 z72Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: g50
                        @Override // java.lang.Runnable
                        public final void run() {
                            ya1.this.a(z72Var2);
                        }
                    });
                }
            } else {
                this.c.put((c92) entry2.getKey(), ya1.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // defpackage.r40
    public /* synthetic */ Object a(Class cls) {
        return q40.b(this, cls);
    }

    @Override // defpackage.r40
    public /* synthetic */ Set b(c92 c92Var) {
        return q40.d(this, c92Var);
    }

    @Override // defpackage.r40
    public /* synthetic */ z72 c(Class cls) {
        return q40.c(this, cls);
    }

    @Override // defpackage.r40
    public synchronized z72 d(c92 c92Var) {
        ya1 ya1Var = (ya1) this.c.get(c92Var);
        if (ya1Var != null) {
            return ya1Var;
        }
        return i;
    }

    @Override // defpackage.r40
    public /* synthetic */ Set e(Class cls) {
        return q40.e(this, cls);
    }

    @Override // defpackage.r40
    public synchronized z72 f(c92 c92Var) {
        y42.c(c92Var, "Null interface requested.");
        return (z72) this.b.get(c92Var);
    }

    @Override // defpackage.r40
    public /* synthetic */ Object g(c92 c92Var) {
        return q40.a(this, c92Var);
    }

    public void n(boolean z) {
        HashMap hashMap;
        if (y8.a(this.g, null, Boolean.valueOf(z))) {
            synchronized (this) {
                hashMap = new HashMap(this.a);
            }
            m(hashMap, z);
        }
    }

    private h50(Executor executor, Iterable iterable, Collection collection, c50 c50Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.e = new HashSet();
        this.g = new AtomicReference();
        vl0 vl0Var = new vl0(executor);
        this.f = vl0Var;
        this.h = c50Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(l40.q(vl0Var, vl0.class, qv2.class, g82.class));
        arrayList.add(l40.q(this, y40.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            l40 l40Var = (l40) it.next();
            if (l40Var != null) {
                arrayList.add(l40Var);
            }
        }
        this.d = o(iterable);
        l(arrayList);
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        private final Executor a;
        private final List b = new ArrayList();
        private final List c = new ArrayList();
        private c50 d = c50.a;

        b(Executor executor) {
            this.a = executor;
        }

        public b b(l40 l40Var) {
            this.c.add(l40Var);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.b.add(new z72() { // from class: i50
                @Override // defpackage.z72
                public final Object get() {
                    return h50.b.a(ComponentRegistrar.this);
                }
            });
            return this;
        }

        public b d(Collection collection) {
            this.b.addAll(collection);
            return this;
        }

        public h50 e() {
            return new h50(this.a, this.b, this.c, this.d);
        }

        public b f(c50 c50Var) {
            this.d = c50Var;
            return this;
        }

        public static /* synthetic */ ComponentRegistrar a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
