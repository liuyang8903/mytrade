package defpackage;

import android.os.Build;
import defpackage.z60;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rg3 {
    private final List a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements nr0 {
        final /* synthetic */ nr0[] m;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: rg3$a$a, reason: collision with other inner class name */
        public static final class C0173a implements lv0 {
            final /* synthetic */ nr0[] m;

            public C0173a(nr0[] nr0VarArr) {
                this.m = nr0VarArr;
            }

            @Override // defpackage.lv0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object[] invoke() {
                return new z60[this.m.length];
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static final class b extends nw2 implements dw0 {
            int n;
            private /* synthetic */ Object o;
            /* synthetic */ Object p;

            public b(s80 s80Var) {
                super(3, s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                z60 z60Var;
                Object e = l61.e();
                int i = this.n;
                if (i == 0) {
                    bf2.b(obj);
                    or0 or0Var = (or0) this.o;
                    z60[] z60VarArr = (z60[]) ((Object[]) this.p);
                    int length = z60VarArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z60Var = null;
                            break;
                        }
                        z60Var = z60VarArr[i2];
                        if (!k61.a(z60Var, z60.a.a)) {
                            break;
                        }
                        i2++;
                    }
                    if (z60Var == null) {
                        z60Var = z60.a.a;
                    }
                    this.n = 1;
                    if (or0Var.a(z60Var, this) == e) {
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

            @Override // defpackage.dw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object b(or0 or0Var, Object[] objArr, s80 s80Var) {
                b bVar = new b(s80Var);
                bVar.o = or0Var;
                bVar.p = objArr;
                return bVar.invokeSuspend(b83.a);
            }
        }

        public a(nr0[] nr0VarArr) {
            this.m = nr0VarArr;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            nr0[] nr0VarArr = this.m;
            Object a = a30.a(or0Var, nr0VarArr, new C0173a(nr0VarArr), new b(null), s80Var);
            return a == l61.e() ? a : b83.a;
        }
    }

    public rg3(List list) {
        k61.e(list, "controllers");
        this.a = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence c(p60 p60Var) {
        k61.e(p60Var, "it");
        String simpleName = p60Var.getClass().getSimpleName();
        k61.d(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final boolean b(aj3 aj3Var) {
        String str;
        k61.e(aj3Var, "workSpec");
        List list = this.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((p60) obj).a(aj3Var)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            ge1 e = ge1.e();
            str = sg3.a;
            e.a(str, "Work " + aj3Var.a + " constrained by " + j20.c0(arrayList, null, null, null, 0, null, new nv0() { // from class: qg3
                @Override // defpackage.nv0
                public final Object invoke(Object obj2) {
                    CharSequence c;
                    c = rg3.c((p60) obj2);
                    return c;
                }
            }, 31, null));
        }
        return arrayList.isEmpty();
    }

    public final nr0 d(aj3 aj3Var) {
        k61.e(aj3Var, "spec");
        List list = this.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((p60) obj).c(aj3Var)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j20.t(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((p60) obj2).b(aj3Var.j));
        }
        return tr0.k(new a((nr0[]) j20.v0(arrayList2).toArray(new nr0[0])));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public rg3(n33 n33Var) {
        this(j20.n(new cd(n33Var.a()), new fd(n33Var.b()), new ju2(n33Var.e()), new bt1(n33Var.d()), new zt1(n33Var.d()), new gt1(n33Var.d()), new ft1(n33Var.d()), Build.VERSION.SDK_INT >= 28 ? sg3.a(n33Var.c()) : null));
        k61.e(n33Var, "trackers");
    }
}
