package defpackage;

import android.os.Bundle;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class rs1 {
    private final String a;
    private us1 b;
    private boolean c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface a {
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface b {
        String value();
    }

    public rs1() {
        this.a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final cp1 h(rs1 rs1Var, rr1 rr1Var, a aVar, cp1 cp1Var) {
        ar1 f;
        k61.e(cp1Var, "backStackEntry");
        ar1 e = cp1Var.e();
        if (!dy1.a(e)) {
            e = null;
        }
        if (e == null || (f = rs1Var.f(e, cp1Var.c(), rr1Var, aVar)) == null) {
            return null;
        }
        return k61.a(f, e) ? cp1Var : rs1Var.d().b(f, f.h(cp1Var.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b83 k(sr1 sr1Var) {
        k61.e(sr1Var, "$this$navOptions");
        sr1Var.d(true);
        return b83.a;
    }

    public abstract ar1 c();

    protected final us1 d() {
        us1 us1Var = this.b;
        if (us1Var != null) {
            return us1Var;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    public final boolean e() {
        return this.c;
    }

    public ar1 f(ar1 ar1Var, Bundle bundle, rr1 rr1Var, a aVar) {
        k61.e(ar1Var, "destination");
        return ar1Var;
    }

    public void g(List list, final rr1 rr1Var, final a aVar) {
        k61.e(list, "entries");
        Iterator it = xm2.l(xm2.t(j20.P(list), new nv0(rr1Var, aVar) { // from class: ps1
            public final /* synthetic */ rr1 n;

            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                cp1 h;
                h = rs1.h(rs1.this, this.n, null, (cp1) obj);
                return h;
            }
        })).iterator();
        while (it.hasNext()) {
            d().l((cp1) it.next());
        }
    }

    public void i(us1 us1Var) {
        k61.e(us1Var, "state");
        this.b = us1Var;
        this.c = true;
    }

    public void j(cp1 cp1Var) {
        k61.e(cp1Var, "backStackEntry");
        ar1 e = cp1Var.e();
        if (!dy1.a(e)) {
            e = null;
        }
        if (e == null) {
            return;
        }
        f(e, null, tr1.a(new nv0() { // from class: qs1
            @Override // defpackage.nv0
            public final Object invoke(Object obj) {
                b83 k;
                k = rs1.k((sr1) obj);
                return k;
            }
        }), null);
        d().g(cp1Var);
    }

    public void l(Bundle bundle) {
        k61.e(bundle, "savedState");
    }

    public Bundle m() {
        return null;
    }

    public void n(cp1 cp1Var, boolean z) {
        k61.e(cp1Var, "popUpTo");
        List list = (List) d().c().getValue();
        if (!list.contains(cp1Var)) {
            throw new IllegalStateException(("popBackStack was called with " + cp1Var + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        cp1 cp1Var2 = null;
        while (o()) {
            cp1Var2 = (cp1) listIterator.previous();
            if (k61.a(cp1Var2, cp1Var)) {
                break;
            }
        }
        if (cp1Var2 != null) {
            d().i(cp1Var2, z);
        }
    }

    public boolean o() {
        return true;
    }

    public rs1(String str) {
        k61.e(str, "name");
        this.a = str;
    }
}
