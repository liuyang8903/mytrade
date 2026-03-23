package defpackage;

import android.os.Build;
import defpackage.s50;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class l23 {
    private final List a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements lr0 {
        public static final a n = new a();

        a() {
            super(1);
        }

        @Override // defpackage.lr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence g(i50 i50Var) {
            v11.e(i50Var, "it");
            String simpleName = i50Var.getClass().getSimpleName();
            v11.d(simpleName, "it.javaClass.simpleName");
            return simpleName;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b implements vn0 {
        final /* synthetic */ vn0[] m;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static final class a extends z41 implements jr0 {
            final /* synthetic */ vn0[] n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(vn0[] vn0VarArr) {
                super(0);
                this.n = vn0VarArr;
            }

            @Override // defpackage.jr0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object[] b() {
                return new s50[this.n.length];
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: l23$b$b, reason: collision with other inner class name */
        public static final class C0108b extends mk2 implements bs0 {
            int q;
            private /* synthetic */ Object r;
            /* synthetic */ Object s;

            public C0108b(n70 n70Var) {
                super(3, n70Var);
            }

            @Override // defpackage.bs0
            /* renamed from: B, reason: merged with bridge method [inline-methods] */
            public final Object f(wn0 wn0Var, Object[] objArr, n70 n70Var) {
                C0108b c0108b = new C0108b(n70Var);
                c0108b.r = wn0Var;
                c0108b.s = objArr;
                return c0108b.x(qu2.a);
            }

            @Override // defpackage.cc
            public final Object x(Object obj) {
                s50 s50Var;
                Object c = w11.c();
                int i = this.q;
                if (i == 0) {
                    g52.b(obj);
                    wn0 wn0Var = (wn0) this.r;
                    s50[] s50VarArr = (s50[]) ((Object[]) this.s);
                    int length = s50VarArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            s50Var = null;
                            break;
                        }
                        s50Var = s50VarArr[i2];
                        if (!v11.a(s50Var, s50.a.a)) {
                            break;
                        }
                        i2++;
                    }
                    if (s50Var == null) {
                        s50Var = s50.a.a;
                    }
                    this.q = 1;
                    if (wn0Var.a(s50Var, this) == c) {
                        return c;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g52.b(obj);
                }
                return qu2.a;
            }
        }

        public b(vn0[] vn0VarArr) {
            this.m = vn0VarArr;
        }

        @Override // defpackage.vn0
        public Object b(wn0 wn0Var, n70 n70Var) {
            vn0[] vn0VarArr = this.m;
            Object a2 = a20.a(wn0Var, vn0VarArr, new a(vn0VarArr), new C0108b(null), n70Var);
            return a2 == w11.c() ? a2 : qu2.a;
        }
    }

    public l23(List list) {
        v11.e(list, "controllers");
        this.a = list;
    }

    public final boolean a(a43 a43Var) {
        String str;
        v11.e(a43Var, "workSpec");
        List list = this.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((i50) obj).a(a43Var)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            e91 e = e91.e();
            str = m23.a;
            e.a(str, "Work " + a43Var.a + " constrained by " + j10.X(arrayList, null, null, null, 0, null, a.n, 31, null));
        }
        return arrayList.isEmpty();
    }

    public final vn0 b(a43 a43Var) {
        v11.e(a43Var, "spec");
        List list = this.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((i50) obj).c(a43Var)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j10.q(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((i50) obj2).b(a43Var.j));
        }
        return bo0.k(new b((vn0[]) j10.o0(arrayList2).toArray(new vn0[0])));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l23(br2 br2Var) {
        this(j10.l(new uc(br2Var.a()), new xc(br2Var.b()), new mi2(br2Var.e()), new rm1(br2Var.d()), new nn1(br2Var.d()), new wm1(br2Var.d()), new vm1(br2Var.d()), Build.VERSION.SDK_INT >= 28 ? m23.a(br2Var.c()) : null));
        v11.e(br2Var, "trackers");
    }
}
