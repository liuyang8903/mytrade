package defpackage;

import android.os.Bundle;
import defpackage.fm1;
import defpackage.sk1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@fm1.b("navigation")
/* loaded from: classes.dex */
public class dl1 extends fm1 {
    public static final a e = new a(null);
    private final hm1 d;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl1(hm1 hm1Var) {
        super("navigation");
        v11.e(hm1Var, "navigatorProvider");
        this.d = hm1Var;
    }

    private final void r(ui1 ui1Var, jl1 jl1Var, fm1.a aVar) {
        it1[] it1VarArr;
        sk1 e2 = ui1Var.e();
        v11.c(e2, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        zk1 zk1Var = (zk1) e2;
        final p32 p32Var = new p32();
        p32Var.m = ui1Var.c();
        int R = zk1Var.R();
        String T = zk1Var.T();
        if (R == 0 && T == null) {
            throw new IllegalStateException(("no start destination defined via app:startDestination for " + zk1Var.r()).toString());
        }
        sk1 M = T != null ? zk1Var.M(T, false) : (sk1) zk1Var.P().g(R);
        if (M == null) {
            throw new IllegalArgumentException("navigation destination " + zk1Var.Q() + " is not a direct child of this NavGraph");
        }
        if (T != null) {
            if (!v11.a(T, M.w())) {
                sk1.b A = M.A(T);
                Bundle c = A != null ? A.c() : null;
                if (c != null && !l82.v(l82.a(c))) {
                    Map h = dc1.h();
                    if (h.isEmpty()) {
                        it1VarArr = new it1[0];
                    } else {
                        ArrayList arrayList = new ArrayList(h.size());
                        for (Map.Entry entry : h.entrySet()) {
                            arrayList.add(ms2.a((String) entry.getKey(), entry.getValue()));
                        }
                        it1VarArr = (it1[]) arrayList.toArray(new it1[0]);
                    }
                    Bundle a2 = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
                    Bundle a3 = w82.a(a2);
                    w82.b(a3, c);
                    Bundle bundle = (Bundle) p32Var.m;
                    if (bundle != null) {
                        w82.b(a3, bundle);
                    }
                    p32Var.m = a2;
                }
            }
            if (!M.o().isEmpty()) {
                List a4 = si1.a(M.o(), new lr0() { // from class: cl1
                    @Override // defpackage.lr0
                    public final Object g(Object obj) {
                        boolean s;
                        s = dl1.s(p32.this, (String) obj);
                        return Boolean.valueOf(s);
                    }
                });
                if (!a4.isEmpty()) {
                    throw new IllegalArgumentException(("Cannot navigate to startDestination " + M + ". Missing required arguments [" + a4 + ']').toString());
                }
            }
        }
        this.d.d(M.u()).g(j10.d(d().b(M, M.i((Bundle) p32Var.m))), jl1Var, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(p32 p32Var, String str) {
        v11.e(str, "key");
        Object obj = p32Var.m;
        return obj == null || !l82.b(l82.a((Bundle) obj), str);
    }

    @Override // defpackage.fm1
    public void g(List list, jl1 jl1Var, fm1.a aVar) {
        v11.e(list, "entries");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r((ui1) it.next(), jl1Var, aVar);
        }
    }

    @Override // defpackage.fm1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public zk1 c() {
        return new zk1(this);
    }
}
