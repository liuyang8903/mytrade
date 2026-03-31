package defpackage;

import android.content.Context;
import defpackage.n52;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class dq2 {
    private static final Set a = new LinkedHashSet();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements dw0 {
        int n;
        /* synthetic */ Object o;
        /* synthetic */ Object p;

        a(s80 s80Var) {
            super(3, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            fq2 fq2Var = (fq2) this.o;
            n52 n52Var = (n52) this.p;
            Set keySet = n52Var.a().keySet();
            ArrayList arrayList = new ArrayList(j20.t(keySet, 10));
            Iterator it = keySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((n52.a) it.next()).a());
            }
            Map a = fq2Var.a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : a.entrySet()) {
                if (!arrayList.contains((String) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            jo1 c = n52Var.c();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (value instanceof Boolean) {
                    c.i(r52.a(str), value);
                } else if (value instanceof Float) {
                    c.i(r52.d(str), value);
                } else if (value instanceof Integer) {
                    c.i(r52.e(str), value);
                } else if (value instanceof Long) {
                    c.i(r52.f(str), value);
                } else if (value instanceof String) {
                    c.i(r52.g(str), value);
                } else if (value instanceof Set) {
                    n52.a h = r52.h(str);
                    k61.c(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    c.i(h, (Set) value);
                }
            }
            return c.d();
        }

        @Override // defpackage.dw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object b(fq2 fq2Var, n52 n52Var, s80 s80Var) {
            a aVar = new a(s80Var);
            aVar.o = fq2Var;
            aVar.p = n52Var;
            return aVar.invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;
        /* synthetic */ Object o;
        final /* synthetic */ Set p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Set set, s80 s80Var) {
            super(2, s80Var);
            this.p = set;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            b bVar = new b(this.p, s80Var);
            bVar.o = obj;
            return bVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            l61.e();
            if (this.n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            Set keySet = ((n52) this.o).a().keySet();
            ArrayList arrayList = new ArrayList(j20.t(keySet, 10));
            Iterator it = keySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((n52.a) it.next()).a());
            }
            boolean z = true;
            if (this.p != dq2.c()) {
                Set set = this.p;
                if (!dy1.a(set) || !set.isEmpty()) {
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (!arrayList.contains((String) it2.next())) {
                            break;
                        }
                    }
                }
                z = false;
            }
            return qg.a(z);
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n52 n52Var, s80 s80Var) {
            return ((b) create(n52Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public static final cq2 a(Context context, String str, Set set) {
        k61.e(context, "context");
        k61.e(str, "sharedPreferencesName");
        k61.e(set, "keysToMigrate");
        if (set != a) {
            return new cq2(context, str, set, e(set), d());
        }
        return new cq2(context, str, null, e(set), d(), 4, null);
    }

    public static /* synthetic */ cq2 b(Context context, String str, Set set, int i, Object obj) {
        if ((i & 4) != 0) {
            set = a;
        }
        return a(context, str, set);
    }

    public static final Set c() {
        return a;
    }

    private static final dw0 d() {
        return new a(null);
    }

    private static final bw0 e(Set set) {
        return new b(set, null);
    }
}
